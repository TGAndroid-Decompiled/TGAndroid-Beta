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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class cu0 extends FrameLayout implements hrd, a38 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final krd c;
    public final long d;
    public final zob e;
    public final ArrayList f;
    public final ArrayList h;
    public final ot0 n;
    public final epe r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public cu0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = an.q.y;
        this.H = Utilities.j(pxa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        krd resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(ord.s(ord.u0(ord.X5, resourceProvider), ord.q1(0.04f, ord.u0(ord.A6, resourceProvider))));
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
        zob zobVar = (zob) longSparseArray2.get(j);
        if (zobVar == null) {
            zob zobVar2 = new zob(currentAccount, j, "", null);
            longSparseArray2.put(j, zobVar2);
            zobVar = zobVar2;
        }
        this.e = zobVar;
        tya tyaVar = (tya) this;
        ot0 ot0Var = new ot0(tyaVar, context);
        this.n = ot0Var;
        ot0Var.setAllowDisallowInterceptTouch(true);
        ot0Var.setAdapter(new wp0((byte) 1, context, tyaVar));
        addView(ot0Var, tzg.e(-1, -1, 119));
        epe k = ot0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new tg0(tyaVar, (byte) 12));
        addView(k, tzg.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            t42 t42Var = new t42(eVar.getParentActivity(), eVar, false, false, false, this.c);
            t42Var.X0(1, false);
            t42Var.f2 = true;
            t42Var.e2 = false;
            t42Var.y2.setText(qo6.M0(2131752044, null));
            t42Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            t42Var.g3 = new ta7(this, t42Var, str, (byte) 10);
            t42Var.v0();
            t42Var.show();
        }
    }

    public final void b(String str) {
        zob zobVar;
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
                zobVar = (zob) arrayList.get(i);
                if (zobVar != null && TextUtils.equals(zobVar.E, str)) {
                    break;
                }
                i++;
            } else {
                zobVar = null;
                break;
            }
        }
        if (zobVar != null) {
            ArrayList arrayList2 = zobVar.i;
            fxc fxcVar = new fxc();
            int i2 = this.b;
            fxcVar.bot = kq7.w1(i2).s1(this.d);
            fxcVar.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((vh7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    fxcVar.media.add(kq7.u5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(fxcVar, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(vh7 vh7Var);

    public final boolean d() {
        zob zobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof yt0) && (zobVar = ((yt0) currentView).a) != null) {
            ArrayList arrayList = zobVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((vh7) arrayList.get(i))) {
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
        int i3 = e38.G5;
        ot0 ot0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            zob zobVar = this.e;
            if (obj == zobVar) {
                i(true);
                View[] viewPages2 = ot0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof yt0) {
                        yt0 yt0Var = (yt0) view;
                        if (yt0Var.a == zobVar) {
                            yt0Var.n.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : ot0Var.getViewPages()) {
                    if (view2 instanceof yt0) {
                        yt0 yt0Var2 = (yt0) view2;
                        if (yt0Var2.a == objArr[0]) {
                            yt0Var2.n.f();
                        }
                    }
                }
            }
        } else if (i == e38.E5) {
            i(true);
            View[] viewPages3 = ot0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof yt0) {
                    ((yt0) view3).n.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(vh7 vh7Var);

    public final void f() {
        zob zobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof yt0) && (zobVar = ((yt0) currentView).a) != null) {
            ArrayList arrayList = zobVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((vh7) arrayList.get(i))) {
                    e((vh7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(vh7 vh7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof yt0) {
            zob zobVar = ((yt0) currentView).a;
            if (zobVar != null) {
                ArrayList arrayList = zobVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    vh7 vh7Var = (vh7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = vh7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (vh7.W4(messageMedia.document)) {
                            i2++;
                        } else if (vh7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return qo6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(qo6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qo6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        zob zobVar;
        ot0 ot0Var = this.n;
        View[] viewPages = ot0Var.getViewPages();
        if (Math.abs(ot0Var.getCurrentPosition() - ot0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof yt0) && (zobVar = ((yt0) view).a) != null) {
            return zobVar.E;
        }
        return null;
    }

    public zob getCurrentList() {
        zob zobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof yt0) && (zobVar = ((yt0) currentView).a) != null) {
            return zobVar;
        }
        return null;
    }

    public oo9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof yt0) {
            return ((yt0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        zob zobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof yt0) && (zobVar = ((yt0) currentView).a) != null) {
            return zobVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        zob zobVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof yt0) && (zobVar = ((yt0) currentView).a) != null) {
            ArrayList arrayList = zobVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((vh7) arrayList.get(i))) {
                    g((vh7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        zob zobVar;
        urb urbVar;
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
        npb S1 = kq7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                mpb mpbVar = (mpb) obj2;
                if (mpbVar != null && (urbVar = mpbVar.c) != null && urbVar.J0 == j && !TextUtils.isEmpty(urbVar.K0) && !arrayList.contains(urbVar.K0)) {
                    arrayList.add(urbVar.K0);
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
                    if (TextUtils.equals(((zob) arrayList4.get(i4)).E, str2)) {
                        zobVar = (zob) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    zobVar = null;
                    break;
                }
            }
            if (zobVar == null) {
                zob zobVar2 = new zob(this.b, this.d, str2, null);
                zobVar2.H(null);
                zobVar = zobVar2;
            }
            arrayList3.add(zobVar);
        }
        ot0 ot0Var = this.n;
        ot0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(qo6.M0(2131746275, null)));
        hr2 hr2Var = new hr2(2131232165, 0);
        hr2Var.L = 0.9f;
        hr2Var.M = 0.9f;
        hr2Var.K = 0.85f;
        spannableString.setSpan(hr2Var, 0, 1, 33);
        epe epeVar = this.r;
        epeVar.a(-1, spannableString);
        epeVar.b();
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
            epeVar.setTranslationY(an.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            ot0Var.setTranslationY(an.M(f3));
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
        this.y.setInterpolator(d93.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof yt0) {
            yt0 yt0Var = (yt0) currentView;
            st0 st0Var = yt0Var.c;
            for (int i = 0; i < st0Var.getChildCount(); i++) {
                View childAt = st0Var.getChildAt(i);
                if (childAt instanceof v1b) {
                    v1b v1bVar = (v1b) childAt;
                    v1bVar.j(yt0Var.J.c(v1bVar.getMessageObject()), true);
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
        e38.f(i).b(this, e38.G5);
        e38.f(i).b(this, e38.E5);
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
        e38.f(i).n(this, e38.G5);
        e38.f(i).n(this, e38.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof yt0) {
                    ((yt0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        krd krdVar = this.c;
        try {
            setBackgroundColor(ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.04f, ord.u0(ord.A6, krdVar))));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
