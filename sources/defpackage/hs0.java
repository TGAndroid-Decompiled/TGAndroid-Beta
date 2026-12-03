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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class hs0 extends FrameLayout implements otb, zr7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final rtb c;
    public final long d;
    public final jbb e;
    public final ArrayList f;
    public final ArrayList h;
    public final rr0 n;
    public final uoc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public hs0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = ol.q.y;
        this.E = Utilities.j(lka.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        rtb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(wtb.v(wtb.v0(wtb.d6, resourceProvider), wtb.p1(0.04f, wtb.v0(wtb.G6, resourceProvider))));
        LongSparseArray longSparseArray = G;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            G = longSparseArray;
        }
        long j2 = currentAccount;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j2);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = G;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j2, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        jbb jbbVar = (jbb) longSparseArray2.get(j);
        if (jbbVar == null) {
            jbb jbbVar2 = new jbb(currentAccount, j, "", null);
            longSparseArray2.put(j, jbbVar2);
            jbbVar = jbbVar2;
        }
        this.e = jbbVar;
        pla plaVar = (pla) this;
        rr0 rr0Var = new rr0(plaVar, context);
        this.n = rr0Var;
        rr0Var.setAllowDisallowInterceptTouch(true);
        rr0Var.setAdapter(new yn0((byte) 1, context, plaVar));
        addView(rr0Var, sye.e(-1, -1, 119));
        uoc k = rr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new ah0(plaVar, (byte) 10));
        addView(k, sye.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            w22 w22Var = new w22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            w22Var.X0(1, false);
            w22Var.c2 = true;
            w22Var.b2 = false;
            w22Var.v2.setText(of6.M0(2131752078, null));
            w22Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            w22Var.d3 = new n17(this, w22Var, str, (byte) 10);
            w22Var.v0();
            w22Var.show();
        }
    }

    public final void b(String str) {
        jbb jbbVar;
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
                jbbVar = (jbb) arrayList.get(i);
                if (jbbVar != null && TextUtils.equals(jbbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                jbbVar = null;
                break;
            }
        }
        if (jbbVar != null) {
            ArrayList arrayList2 = jbbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = yg7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((s87) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(yg7.m5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(s87 s87Var);

    public final boolean d() {
        jbb jbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ds0) && (jbbVar = ((ds0) currentView).a) != null) {
            ArrayList arrayList = jbbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((s87) arrayList.get(i))) {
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
        int i3 = ds7.A5;
        rr0 rr0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            jbb jbbVar = this.e;
            if (obj == jbbVar) {
                i(true);
                View[] viewPages2 = rr0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof ds0) {
                        ds0 ds0Var = (ds0) view;
                        if (ds0Var.a == jbbVar) {
                            ds0Var.w.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : rr0Var.getViewPages()) {
                    if (view2 instanceof ds0) {
                        ds0 ds0Var2 = (ds0) view2;
                        if (ds0Var2.a == objArr[0]) {
                            ds0Var2.w.f();
                        }
                    }
                }
            }
        } else if (i == ds7.y5) {
            i(true);
            View[] viewPages3 = rr0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof ds0) {
                    ((ds0) view3).w.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(s87 s87Var);

    public final void f() {
        jbb jbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ds0) && (jbbVar = ((ds0) currentView).a) != null) {
            ArrayList arrayList = jbbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((s87) arrayList.get(i))) {
                    e((s87) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(s87 s87Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ds0) {
            jbb jbbVar = ((ds0) currentView).a;
            if (jbbVar != null) {
                ArrayList arrayList = jbbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    s87 s87Var = (s87) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = s87Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (s87.J4(messageMedia.document)) {
                            i2++;
                        } else if (s87Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return of6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(of6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(of6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        jbb jbbVar;
        rr0 rr0Var = this.n;
        View[] viewPages = rr0Var.getViewPages();
        if (Math.abs(rr0Var.getCurrentPosition() - rr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof ds0) && (jbbVar = ((ds0) view).a) != null) {
            return jbbVar.E;
        }
        return null;
    }

    public jbb getCurrentList() {
        jbb jbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ds0) && (jbbVar = ((ds0) currentView).a) != null) {
            return jbbVar;
        }
        return null;
    }

    public lc9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ds0) {
            return ((ds0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        jbb jbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ds0) && (jbbVar = ((ds0) currentView).a) != null) {
            return jbbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        jbb jbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ds0) && (jbbVar = ((ds0) currentView).a) != null) {
            ArrayList arrayList = jbbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((s87) arrayList.get(i))) {
                    g((s87) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        jbb jbbVar;
        vdb vdbVar;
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
        wbb O1 = yg7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                vbb vbbVar = (vbb) obj2;
                if (vbbVar != null && (vdbVar = vbbVar.c) != null && vdbVar.J0 == j && !TextUtils.isEmpty(vdbVar.K0) && !arrayList.contains(vdbVar.K0)) {
                    arrayList.add(vdbVar.K0);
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
                    if (TextUtils.equals(((jbb) arrayList4.get(i4)).E, str2)) {
                        jbbVar = (jbb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    jbbVar = null;
                    break;
                }
            }
            if (jbbVar == null) {
                jbb jbbVar2 = new jbb(this.b, this.d, str2, null);
                jbbVar2.H(null);
                jbbVar = jbbVar2;
            }
            arrayList3.add(jbbVar);
        }
        rr0 rr0Var = this.n;
        rr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(of6.M0(2131746425, null)));
        mo2 mo2Var = new mo2(2131232158, 0);
        mo2Var.I = 0.9f;
        mo2Var.J = 0.9f;
        mo2Var.H = 0.85f;
        spannableString.setSpan(mo2Var, 0, 1, 33);
        uoc uocVar = this.r;
        uocVar.a(-1, spannableString);
        uocVar.y.f();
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
            uocVar.setTranslationY(ol.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            rr0Var.setTranslationY(ol.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 18));
        this.y.addListener(new y7((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(j63.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ds0) {
            ds0 ds0Var = (ds0) currentView;
            vr0 vr0Var = ds0Var.f;
            for (int i = 0; i < vr0Var.getChildCount(); i++) {
                View childAt = vr0Var.getChildAt(i);
                if (childAt instanceof xoa) {
                    xoa xoaVar = (xoa) childAt;
                    xoaVar.i(ds0Var.a0.c(xoaVar.getMessageObject()), true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LongSparseArray longSparseArray = F;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            F = longSparseArray;
        }
        int i = this.b;
        long j = i;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = F;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        longSparseArray2.put(this.d, this);
        ds7.f(i).b(this, ds7.A5);
        ds7.f(i).b(this, ds7.y5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray longSparseArray = F;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            F = longSparseArray;
        }
        int i = this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(i);
        if (longSparseArray2 != null) {
            longSparseArray2.remove(this.d);
        }
        ds7.f(i).n(this, ds7.A5);
        ds7.f(i).n(this, ds7.y5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof ds0) {
                    ((ds0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        rtb rtbVar = this.c;
        try {
            setBackgroundColor(wtb.v(wtb.v0(wtb.d6, rtbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, rtbVar))));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
