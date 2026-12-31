package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class l12 extends qb9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public i12 P;
    public int Q;
    public int R;
    public int S;
    public final s12 T;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;
    public final ArrayList h = new ArrayList();
    public final SparseIntArray O = new SparseIntArray();

    public l12(s12 s12Var, Context context) {
        this.T = s12Var;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        int i3;
        if (i >= 0 && i < (i2 = this.S)) {
            int i4 = this.Q;
            if (i == i2 - 1) {
                i3 = this.R;
            } else {
                i3 = 0;
            }
            return i4 + i3;
        }
        return this.Q;
    }

    @Override
    public final int b() {
        int i = this.N;
        s12 s12Var = this.T;
        if (s12Var.O2 == null && (s12Var.n1 instanceof wu1) && !s12Var.L0) {
            return cw6.e0(s12Var.Q2).n1.size() + i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i >= this.N) {
            return 1;
        }
        if (i >= this.e && i < this.f) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        iqb iqbVar;
        int i = 0;
        this.N = 0;
        this.d = -1;
        this.n = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
        this.L = -1;
        this.M = -1;
        this.K = -1;
        this.e = -1;
        this.f = -1;
        this.r = -1;
        s12 s12Var = this.T;
        boolean z = true;
        if (s12Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = s12Var.M0;
            if (i2 == 0 || o3h.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || o3h.a(i4, 8192)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || o3h.a(i6, 16384)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || o3h.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || o3h.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || o3h.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = s12Var.n1;
            if (!(eVar instanceof wu1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (s12Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (s12Var.O2 != null) {
                int i14 = s12Var.N2;
                if (i14 == -1) {
                    this.d = 0;
                    this.n = 1;
                    this.N = 3;
                    this.s = 2;
                } else {
                    if (i14 == 0) {
                        this.N = 1;
                        this.d = 0;
                        i = 1;
                    }
                    if (i14 == 1) {
                        int i15 = i + 1;
                        this.N = i15;
                        this.n = i;
                        i = i15;
                    }
                    if (i14 == 2) {
                        this.N = i + 1;
                        this.s = i;
                    }
                }
            } else {
                s8d h = ((wu1) eVar).h();
                e eVar2 = this.T.n1;
                if (eVar2 instanceof wu1) {
                    iqbVar = ((wu1) eVar2).e;
                } else {
                    iqbVar = null;
                }
                if (h == null || ((wu1) eVar2).getMessagesController().Q1(h.id) <= 0) {
                    z = false;
                }
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (gg7.w1(this.T.Q2).r4.D0.f && ((wu1) this.T.n1).k4 == 0 && s12.y0(h)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                s12 s12Var2 = this.T;
                if (s12Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    gg7.w1(s12Var2.Q2);
                    boolean z2 = n21.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                s12 s12Var3 = this.T;
                if (s12Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (s12Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (s12Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = s12Var3.n1;
                if ((eVar3 instanceof wu1) && ((wu1) eVar3).k4 == 0 && h != null && !z && !h.bot && !c69.f(s12Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                s12 s12Var4 = this.T;
                if ((s12Var4.S2 || s12Var4.T2) && !z && (iqbVar == null || !gd2.p0(iqbVar))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof wu1) && !((wu1) eVar4).f8() && !((wu1) this.T.n1).B()) {
                        wu1 wu1Var = (wu1) this.T.n1;
                        if (wu1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<mkb> arrayList = cw6.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                mkb mkbVar = arrayList.get(i);
                                i++;
                                mkb mkbVar2 = mkbVar;
                                if (mkbVar2.show_in_attach_menu) {
                                    TLObject tLObject = wu1Var.e;
                                    if (tLObject == null) {
                                        tLObject = wu1Var.h();
                                    }
                                    if (cw6.w(mkbVar2, tLObject)) {
                                        this.h.add(mkbVar2);
                                    }
                                }
                            }
                            int size2 = this.h.size() + this.N;
                            this.N = size2;
                            this.f = size2;
                        }
                    }
                }
            }
        }
        this.O.clear();
        super.f();
    }

    @Override
    public final void t(defpackage.rc9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l12.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View i12Var;
        Context context = this.c;
        s12 s12Var = this.T;
        if (i != 0) {
            i12Var = new h12(s12Var, context);
        } else {
            i12Var = new i12(s12Var, context);
        }
        i12Var.setImportantForAccessibility(1);
        i12Var.setFocusable(true);
        i12Var.setLayoutParams(new dc9(-2, -1));
        return new rc9(i12Var);
    }

    @Override
    public final void y(rc9 rc9Var) {
    }
}
