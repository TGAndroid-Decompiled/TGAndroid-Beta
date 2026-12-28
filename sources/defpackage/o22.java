package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class o22 extends jf9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public l22 P;
    public int Q;
    public int R;
    public int S;
    public final v22 T;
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

    public o22(v22 v22Var, Context context) {
        this.T = v22Var;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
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
        v22 v22Var = this.T;
        if (v22Var.O2 == null && (v22Var.n1 instanceof yv1) && !v22Var.L0) {
            return sy6.e0(v22Var.Q2).n1.size() + i;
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
        tub tubVar;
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
        v22 v22Var = this.T;
        boolean z = true;
        if (v22Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = v22Var.M0;
            if (i2 == 0 || esg.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || esg.a(i4, 8192)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || esg.a(i6, 16384)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || esg.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || esg.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || esg.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = v22Var.n1;
            if (!(eVar instanceof yv1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (v22Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (v22Var.O2 != null) {
                int i14 = v22Var.N2;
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
                qzc i16 = ((yv1) eVar).i();
                e eVar2 = this.T.n1;
                if (eVar2 instanceof yv1) {
                    tubVar = ((yv1) eVar2).e;
                } else {
                    tubVar = null;
                }
                if (i16 == null || ((yv1) eVar2).getMessagesController().Q1(i16.id) <= 0) {
                    z = false;
                }
                int i17 = this.N;
                this.d = i17;
                this.N = i17 + 2;
                this.n = i17 + 1;
                if (gj7.w1(this.T.Q2).r4.C0.f && ((yv1) this.T.n1).k4 == 0 && v22.z0(i16)) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.r = i18;
                }
                v22 v22Var2 = this.T;
                if (v22Var2.X2) {
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.I = i19;
                    gj7.w1(v22Var2.Q2);
                    boolean z2 = y21.a;
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.M = i20;
                }
                v22 v22Var3 = this.T;
                if (v22Var3.V2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.w = i21;
                }
                if (v22Var3.X2) {
                    int i22 = this.N;
                    this.N = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.N;
                int i24 = i23 + 1;
                this.N = i24;
                this.s = i23;
                if (v22Var3.W2) {
                    this.N = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = v22Var3.n1;
                if ((eVar3 instanceof yv1) && ((yv1) eVar3).k4 == 0 && i16 != null && !z && !i16.bot && !q99.f(v22Var3.Q2).b.isEmpty()) {
                    int i25 = this.N;
                    this.N = i25 + 1;
                    this.H = i25;
                }
                v22 v22Var4 = this.T;
                if ((v22Var4.S2 || v22Var4.T2) && !z && (tubVar == null || !pe2.p0(tubVar))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof yv1) && !((yv1) eVar4).f8() && !((yv1) this.T.n1).C()) {
                        yv1 yv1Var = (yv1) this.T.n1;
                        if (yv1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<ppb> arrayList = sy6.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                ppb ppbVar = arrayList.get(i);
                                i++;
                                ppb ppbVar2 = ppbVar;
                                if (ppbVar2.show_in_attach_menu) {
                                    TLObject tLObject = yv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = yv1Var.i();
                                    }
                                    if (sy6.w(ppbVar2, tLObject)) {
                                        this.h.add(ppbVar2);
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
    public final void t(defpackage.kg9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o22.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View l22Var;
        Context context = this.c;
        v22 v22Var = this.T;
        if (i != 0) {
            l22Var = new k22(v22Var, context);
        } else {
            l22Var = new l22(v22Var, context);
        }
        l22Var.setImportantForAccessibility(1);
        l22Var.setFocusable(true);
        l22Var.setLayoutParams(new wf9(-2, -1));
        return new kg9(l22Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
    }
}
