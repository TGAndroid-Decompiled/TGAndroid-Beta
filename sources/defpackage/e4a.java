package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class e4a extends FrameLayout implements uv7 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public tl4 M;
    public final nl4 N;
    public String O;
    public String P;
    public x3a Q;
    public final pe9 R;
    public boolean S;
    public boolean T;
    public final zab a;
    public final sc8 b;
    public final vc c;
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public e4a(int i, e eVar) {
        super(eVar.getParentActivity());
        vc vcVar = new vc(this, (byte) 16);
        this.c = vcVar;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.N = new nl4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        sc8 sc8Var = new sc8((byte) 2, getContext(), this);
        this.b = sc8Var;
        new m16(new t30(this, (byte) 6)).h(sc8Var);
        addView(sc8Var);
        eVar.getParentActivity();
        sc8Var.setLayoutManager(new lt((byte) 15));
        sc8Var.setAdapter(vcVar);
        sc8Var.setOnScrollListener(new rc7(this, (byte) 20));
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.m = false;
        sc8Var.setItemAnimator(qe3Var);
        sc8Var.setOnItemClickListener(new z3a(this, i, (byte) 0));
        sc8Var.setOnItemLongClickListener(new tb9(this, (byte) 25));
        this.R = new pe9(sc8Var, true);
        kp4 kp4Var = new kp4(getContext(), null);
        addView(kp4Var);
        kp4Var.setUseHeaderOffset(true);
        kp4Var.setViewType(3);
        kp4Var.setVisibility(8);
        zab zabVar = new zab(getContext(), kp4Var, 1, null);
        this.a = zabVar;
        addView(zabVar);
        sc8Var.setEmptyView(zabVar);
        og4.I(i).A(arrayList);
    }

    public final void a() {
        sc8 sc8Var;
        xa7 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!b6f.h(i).p() && (sc8Var = this.b) != null) {
            for (int i2 = 0; i2 < sc8Var.getChildCount(); i2++) {
                try {
                    View childAt = sc8Var.getChildAt(i2);
                    if ((childAt instanceof b4a) && (message = ((b4a) childAt).a.getMessage()) != null) {
                        int l = og4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = og4.I(i).n(message.W0());
                            if (n != 0) {
                                if (n == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c(true, z);
                            } else {
                                continue;
                            }
                        }
                        return;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        sc8 sc8Var = this.b;
        if (z) {
            sc8Var.y1(0, i, 0, i2);
        } else {
            sc8Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sc8Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        if (this.K != null && this.b.K) {
            long currentTimeMillis = System.currentTimeMillis();
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= gj7.w1(this.d).r4.z2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!b6f.h(this.d).p() && !gj7.w1(this.d).T3()) {
                    int i3 = this.d;
                    if (z) {
                        d = gj7.w1(i3).r4.F3.i;
                    } else {
                        d = gj7.w1(i3).r4.G3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        u41 b0 = u41.b0(this.K);
                        if (z) {
                            i = 2131743251;
                        } else {
                            i = 2131751271;
                        }
                        String M0 = ki6.M0(i, null);
                        if (z) {
                            i2 = 2131743250;
                        } else {
                            i2 = 2131751270;
                        }
                        n41 I = b0.I(2131624222, M0, nm.L2(nm.S2(ki6.M0(i2, null), -1, 2, new y3a(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        vc vcVar = this.c;
        vcVar.m(0, ((e4a) vcVar.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!au3.q(i).K.isEmpty() || !au3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                og4.I(this.d).A(arrayList);
                og4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                is3 is3Var = Utilities.g;
                x3a x3aVar = new x3a(this, arrayList, lowerCase, arrayList2);
                this.Q = x3aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                is3Var.c(x3aVar, j);
                this.n.clear();
                this.h.clear();
                if (!equals) {
                    this.a.e(true, true);
                    e(this.h, this.n, z);
                    return;
                }
                return;
            }
        }
        if (this.r == 0) {
            this.R.b(0);
        }
        if (this.S) {
            this.h.clear();
            this.n.clear();
        }
        og4.I(this.d).A(this.h);
        og4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((xa7) this.e.get(i2)).Z5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((xa7) this.f.get(i3)).Z5(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(ki6.M0(2131745370, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.k5) {
            if (getVisibility() == 0) {
                au3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == yv7.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        kg9 W;
        vc vcVar = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.H;
            int i6 = this.I;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            s2f.b(new a4a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(vcVar);
            int i8 = 0;
            while (true) {
                sc8 sc8Var = this.b;
                if (i8 < sc8Var.getChildCount()) {
                    View childAt = sc8Var.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = sc8Var.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof id5) {
                            vcVar.t(W, U);
                        } else if (childAt instanceof b4a) {
                            hna hnaVar = ((b4a) childAt).a;
                            hnaVar.f(true);
                            int j1 = hnaVar.getMessage().j1();
                            long E0 = xa7.E0(hnaVar.getMessage().k);
                            nl4 nl4Var = this.N;
                            nl4Var.a = E0;
                            nl4Var.b = j1;
                            hnaVar.b(this.M.b(nl4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            vcVar.f();
        }
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xa7 xa7Var = (xa7) obj;
            if (!xa7Var.t4() && !xa7.e5(xa7Var.k)) {
                arrayList3.add(xa7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            xa7 xa7Var2 = (xa7) obj2;
            if (!xa7Var2.t4() && !xa7.e5(xa7Var2.k)) {
                arrayList4.add(xa7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.L = false;
        if (!arrayList3.isEmpty()) {
            int i4 = this.r;
            int i5 = i4 + 1;
            this.r = i5;
            this.s = i4;
            this.w = i5;
            int size3 = arrayList3.size() + i5;
            this.r = size3;
            this.x = size3;
            while (true) {
                if (i >= arrayList3.size()) {
                    break;
                } else if (og4.I(this.d).V(((xa7) arrayList3.get(i)).W0())) {
                    this.L = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            int i6 = this.r;
            int i7 = i6 + 1;
            this.r = i7;
            this.y = i6;
            this.H = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.I = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.d).b(this, yv7.k5);
        yv7.f(this.d).b(this, yv7.z3);
        if (getVisibility() == 0) {
            au3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new y3a(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        yv7.f(i).n(this, yv7.k5);
        yv7.f(i).n(this, yv7.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(tl4 tl4Var) {
        this.M = tl4Var;
    }
}
