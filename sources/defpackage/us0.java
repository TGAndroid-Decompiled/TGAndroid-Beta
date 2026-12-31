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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class us0 extends FrameLayout implements tue, ss7 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final wue c;
    public final long d;
    public final f8b e;
    public final ArrayList f;
    public final ArrayList h;
    public final hs0 n;
    public final trf r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public us0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = pm.q.y;
        this.H = Utilities.j(oia.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        wue resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(ave.s(ave.u0(ave.X5, resourceProvider), ave.q1(0.04f, ave.u0(ave.A6, resourceProvider))));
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
        f8b f8bVar = (f8b) longSparseArray2.get(j);
        if (f8bVar == null) {
            f8b f8bVar2 = new f8b(currentAccount, j, "", null);
            longSparseArray2.put(j, f8bVar2);
            f8bVar = f8bVar2;
        }
        this.e = f8bVar;
        rja rjaVar = (rja) this;
        hs0 hs0Var = new hs0(rjaVar, context);
        this.n = hs0Var;
        hs0Var.setAllowDisallowInterceptTouch(true);
        hs0Var.setAdapter(new to0((byte) 1, context, rjaVar));
        addView(hs0Var, g2i.e(-1, -1, 119));
        trf k = hs0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new uf0(rjaVar, (byte) 12));
        addView(k, g2i.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            s12 s12Var = new s12(eVar.getParentActivity(), eVar, false, false, false, this.c);
            s12Var.X0(1, false);
            s12Var.f2 = true;
            s12Var.e2 = false;
            s12Var.y2.setText(rf6.M0(2131752044, null));
            s12Var.s1.getClass();
            ChatAttachAlertPhotoLayout.C0();
            s12Var.g3 = new f17(this, s12Var, str, (byte) 12);
            s12Var.u0();
            s12Var.show();
        }
    }

    public final void b(String str) {
        f8b f8bVar;
        mfc mfcVar;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.G.remove(str);
        this.h.remove(str);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                f8bVar = (f8b) arrayList.get(i);
                if (f8bVar != null && TextUtils.equals(f8bVar.E, str)) {
                    break;
                }
                i++;
            } else {
                f8bVar = null;
                break;
            }
        }
        if (f8bVar != null) {
            ArrayList arrayList2 = f8bVar.i;
            f1e f1eVar = new f1e();
            int i2 = this.b;
            f1eVar.bot = gg7.w1(i2).s1(this.d);
            f1eVar.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                e0d e0dVar = ((z77) arrayList2.get(i3)).l;
                if (e0dVar != null && (mfcVar = e0dVar.media) != null) {
                    f1eVar.media.add(gg7.s5(mfcVar));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(f1eVar, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(z77 z77Var);

    public final boolean d() {
        f8b f8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof qs0) && (f8bVar = ((qs0) currentView).a) != null) {
            ArrayList arrayList = f8bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((z77) arrayList.get(i))) {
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
        int i3 = ws7.G5;
        hs0 hs0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            f8b f8bVar = this.e;
            if (obj == f8bVar) {
                i(true);
                View[] viewPages2 = hs0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof qs0) {
                        qs0 qs0Var = (qs0) view;
                        if (qs0Var.a == f8bVar) {
                            qs0Var.n.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : hs0Var.getViewPages()) {
                    if (view2 instanceof qs0) {
                        qs0 qs0Var2 = (qs0) view2;
                        if (qs0Var2.a == objArr[0]) {
                            qs0Var2.n.f();
                        }
                    }
                }
            }
        } else if (i == ws7.E5) {
            i(true);
            View[] viewPages3 = hs0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof qs0) {
                    ((qs0) view3).n.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(z77 z77Var);

    public final void f() {
        f8b f8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof qs0) && (f8bVar = ((qs0) currentView).a) != null) {
            ArrayList arrayList = f8bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((z77) arrayList.get(i))) {
                    e((z77) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(z77 z77Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        mfc mfcVar;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof qs0) {
            f8b f8bVar = ((qs0) currentView).a;
            if (f8bVar != null) {
                ArrayList arrayList = f8bVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    z77 z77Var = (z77) arrayList.get(i3);
                    e0d e0dVar = z77Var.l;
                    if (e0dVar != null && (mfcVar = e0dVar.media) != null) {
                        if (z77.Y4(mfcVar.document)) {
                            i2++;
                        } else if (z77Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return rf6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(rf6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(rf6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        f8b f8bVar;
        hs0 hs0Var = this.n;
        View[] viewPages = hs0Var.getViewPages();
        if (Math.abs(hs0Var.getCurrentPosition() - hs0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof qs0) && (f8bVar = ((qs0) view).a) != null) {
            return f8bVar.E;
        }
        return null;
    }

    public f8b getCurrentList() {
        f8b f8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof qs0) && (f8bVar = ((qs0) currentView).a) != null) {
            return f8bVar;
        }
        return null;
    }

    public rb9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof qs0) {
            return ((qs0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        f8b f8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof qs0) && (f8bVar = ((qs0) currentView).a) != null) {
            return f8bVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        f8b f8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof qs0) && (f8bVar = ((qs0) currentView).a) != null) {
            ArrayList arrayList = f8bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((z77) arrayList.get(i))) {
                    g((z77) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        f8b f8bVar;
        bbb bbbVar;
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
        t8b S1 = gg7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                s8b s8bVar = (s8b) obj2;
                if (s8bVar != null && (bbbVar = s8bVar.c) != null && bbbVar.J0 == j && !TextUtils.isEmpty(bbbVar.K0) && !arrayList.contains(bbbVar.K0)) {
                    arrayList.add(bbbVar.K0);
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
                    if (TextUtils.equals(((f8b) arrayList4.get(i4)).E, str2)) {
                        f8bVar = (f8b) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    f8bVar = null;
                    break;
                }
            }
            if (f8bVar == null) {
                f8b f8bVar2 = new f8b(this.b, this.d, str2, null);
                f8bVar2.H(null);
                f8bVar = f8bVar2;
            }
            arrayList3.add(f8bVar);
        }
        hs0 hs0Var = this.n;
        hs0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(rf6.M0(2131746242, null)));
        fn2 fn2Var = new fn2(2131232165, 0);
        fn2Var.L = 0.9f;
        fn2Var.M = 0.9f;
        fn2Var.K = 0.85f;
        spannableString.setSpan(fn2Var, 0, 1, 33);
        trf trfVar = this.r;
        trfVar.a(-1, spannableString);
        trfVar.b();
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
            trfVar.setTranslationY(pm.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            hs0Var.setTranslationY(pm.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new f0(this, (byte) 19));
        this.y.addListener(new a8(this, z2, (byte) 6));
        this.y.setDuration(320L);
        this.y.setInterpolator(t43.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof qs0) {
            qs0 qs0Var = (qs0) currentView;
            ks0 ks0Var = qs0Var.c;
            for (int i = 0; i < ks0Var.getChildCount(); i++) {
                View childAt = ks0Var.getChildAt(i);
                if (childAt instanceof wla) {
                    wla wlaVar = (wla) childAt;
                    wlaVar.j(qs0Var.J.c(wlaVar.getMessageObject()), true);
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
        ws7.f(i).b(this, ws7.G5);
        ws7.f(i).b(this, ws7.E5);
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
        ws7.f(i).n(this, ws7.G5);
        ws7.f(i).n(this, ws7.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof qs0) {
                    ((qs0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        wue wueVar = this.c;
        try {
            setBackgroundColor(ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.04f, ave.u0(ave.A6, wueVar))));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
