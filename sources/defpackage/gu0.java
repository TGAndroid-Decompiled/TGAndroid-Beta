package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_bots_deletePreviewMedia;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class gu0 extends FrameLayout implements w6c, r28 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final z6c c;
    public final long d;
    public final hob e;
    public final ArrayList f;
    public final ArrayList h;
    public final st0 n;
    public final n4d r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public gu0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = cn.q.y;
        this.H = Utilities.j(xwa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        z6c resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(d7c.s(d7c.u0(d7c.X5, resourceProvider), d7c.q1(0.04f, d7c.u0(d7c.A6, resourceProvider))));
        LongSparseArray longSparseArray = J;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            J = longSparseArray;
        }
        long j2 = currentAccount;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j2);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = J;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j2, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        hob hobVar = (hob) longSparseArray2.get(j);
        if (hobVar == null) {
            hob hobVar2 = new hob(currentAccount, j, "", null);
            longSparseArray2.put(j, hobVar2);
            hobVar = hobVar2;
        }
        this.e = hobVar;
        cya cyaVar = (cya) this;
        st0 st0Var = new st0(cyaVar, context);
        this.n = st0Var;
        st0Var.setAllowDisallowInterceptTouch(true);
        st0Var.setAdapter(new zp0((byte) 1, context, cyaVar));
        addView(st0Var, eff.e(-1, -1, 119));
        n4d m = st0Var.m(9, true);
        this.r = m;
        m.r = 12;
        m.setPreTabClick(new wg0(cyaVar, (byte) 12));
        addView(m, eff.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            y42 y42Var = new y42(eVar.getParentActivity(), eVar, false, false, false, this.c);
            y42Var.X0(1, false);
            y42Var.f2 = true;
            y42Var.e2 = false;
            y42Var.y2.setText(uo6.M0(2131752044, null));
            y42Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            y42Var.g3 = new ma7(this, y42Var, str, (byte) 10);
            y42Var.v0();
            y42Var.show();
        }
    }

    public final void b(String str) {
        hob hobVar;
        TLRPC.MessageMedia messageMedia;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.G.remove(str);
        this.h.remove(str);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                hobVar = (hob) arrayList.get(i);
                if (hobVar != null && TextUtils.equals(hobVar.E, str)) {
                    break;
                }
                i++;
            } else {
                hobVar = null;
                break;
            }
        }
        if (hobVar != null) {
            ArrayList arrayList2 = hobVar.i;
            TLMethod_bots_deletePreviewMedia tLMethod_bots_deletePreviewMedia = new TLMethod_bots_deletePreviewMedia();
            int i2 = this.b;
            tLMethod_bots_deletePreviewMedia.bot = cq7.w1(i2).s1(this.d);
            tLMethod_bots_deletePreviewMedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((qh7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    tLMethod_bots_deletePreviewMedia.media.add(cq7.t5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_bots_deletePreviewMedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(qh7 qh7Var);

    public final boolean d() {
        hob hobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof cu0) && (hobVar = ((cu0) currentView).a) != null) {
            ArrayList arrayList = hobVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((qh7) arrayList.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = v28.G5;
        st0 st0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            hob hobVar = this.e;
            if (obj == hobVar) {
                i(true);
                View[] viewPages2 = st0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof cu0) {
                        cu0 cu0Var = (cu0) view;
                        if (cu0Var.a == hobVar) {
                            cu0Var.n.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : st0Var.getViewPages()) {
                    if (view2 instanceof cu0) {
                        cu0 cu0Var2 = (cu0) view2;
                        if (cu0Var2.a == objArr[0]) {
                            cu0Var2.n.f();
                        }
                    }
                }
            }
        } else if (i == v28.E5) {
            i(true);
            View[] viewPages3 = st0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof cu0) {
                    ((cu0) view3).n.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(qh7 qh7Var);

    public final void f() {
        hob hobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof cu0) && (hobVar = ((cu0) currentView).a) != null) {
            ArrayList arrayList = hobVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((qh7) arrayList.get(i))) {
                    e((qh7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(qh7 qh7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof cu0) {
            hob hobVar = ((cu0) currentView).a;
            if (hobVar != null) {
                ArrayList arrayList = hobVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    qh7 qh7Var = (qh7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = qh7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (qh7.W4(messageMedia.document)) {
                            i2++;
                        } else if (qh7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return uo6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(uo6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(uo6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        hob hobVar;
        st0 st0Var = this.n;
        View[] viewPages = st0Var.getViewPages();
        if (Math.abs(st0Var.getCurrentPosition() - st0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof cu0) && (hobVar = ((cu0) view).a) != null) {
            return hobVar.E;
        }
        return null;
    }

    public hob getCurrentList() {
        hob hobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof cu0) && (hobVar = ((cu0) currentView).a) != null) {
            return hobVar;
        }
        return null;
    }

    public un9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof cu0) {
            return ((cu0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        hob hobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof cu0) && (hobVar = ((cu0) currentView).a) != null) {
            return hobVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        hob hobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof cu0) && (hobVar = ((cu0) currentView).a) != null) {
            ArrayList arrayList = hobVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((qh7) arrayList.get(i))) {
                    g((qh7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        hob hobVar;
        crb crbVar;
        ArrayList arrayList = new ArrayList(this.e.G);
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        uob S1 = cq7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                tob tobVar = (tob) obj2;
                if (tobVar != null && (crbVar = tobVar.c) != null && crbVar.J0 == j && !TextUtils.isEmpty(crbVar.K0) && !arrayList.contains(crbVar.K0)) {
                    arrayList.add(crbVar.K0);
                }
            }
        }
        ArrayList arrayList3 = this.f;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            String str2 = (String) obj3;
            int i4 = 0;
            while (true) {
                if (i4 < arrayList4.size()) {
                    if (TextUtils.equals(((hob) arrayList4.get(i4)).E, str2)) {
                        hobVar = (hob) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    hobVar = null;
                    break;
                }
            }
            if (hobVar == null) {
                hob hobVar2 = new hob(this.b, this.d, str2, null);
                hobVar2.H(null);
                hobVar = hobVar2;
            }
            arrayList3.add(hobVar);
        }
        st0 st0Var = this.n;
        st0Var.n(true);
        SpannableString spannableString = new SpannableString("+ ".concat(uo6.M0(2131746275, null)));
        nr2 nr2Var = new nr2(2131232165, 0);
        nr2Var.L = 0.9f;
        nr2Var.M = 0.9f;
        nr2Var.K = 0.85f;
        spannableString.setSpan(nr2Var, 0, 1, 33);
        n4d n4dVar = this.r;
        n4dVar.a(-1, spannableString);
        n4dVar.b();
        if (arrayList3.size() + 1 > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s = Boolean.valueOf(z2);
        float f2 = 1.0f;
        float f3 = 0.0f;
        if (!z) {
            if (!z2) {
                f2 = 0.0f;
            }
            this.x = f2;
            if (z2) {
                f = 0.0f;
            } else {
                f = -42.0f;
            }
            n4dVar.setTranslationY(cn.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            st0Var.setTranslationY(cn.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new f0(this, (byte) 19));
        this.y.addListener(new a8((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(k93.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof cu0) {
            cu0 cu0Var = (cu0) currentView;
            wt0 wt0Var = cu0Var.c;
            for (int i = 0; i < wt0Var.getChildCount(); i++) {
                View childAt = wt0Var.getChildAt(i);
                if (childAt instanceof d1b) {
                    d1b d1bVar = (d1b) childAt;
                    d1bVar.j(cu0Var.J.c(d1bVar.getMessageObject()), true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LongSparseArray longSparseArray = I;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            I = longSparseArray;
        }
        int i = this.b;
        long j = i;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = I;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        longSparseArray2.put(this.d, this);
        v28.f(i).b(this, v28.G5);
        v28.f(i).b(this, v28.E5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray longSparseArray = I;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            I = longSparseArray;
        }
        int i = this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(i);
        if (longSparseArray2 != null) {
            longSparseArray2.remove(this.d);
        }
        v28.f(i).n(this, v28.G5);
        v28.f(i).n(this, v28.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof cu0) {
                    ((cu0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        z6c z6cVar = this.c;
        try {
            setBackgroundColor(d7c.s(d7c.u0(d7c.X5, z6cVar), d7c.q1(0.04f, d7c.u0(d7c.A6, z6cVar))));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
