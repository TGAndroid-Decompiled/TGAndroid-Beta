package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p22 extends kc9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public m22 M;
    public int N;
    public int O;
    public int P;
    public final w22 Q;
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
    public final SparseIntArray L = new SparseIntArray();

    public p22(w22 w22Var, Context context) {
        this.Q = w22Var;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return false;
    }

    public final int E(int i) {
        int i2;
        int i3;
        if (i >= 0 && i < (i2 = this.P)) {
            int i4 = this.N;
            if (i == i2 - 1) {
                i3 = this.O;
            } else {
                i3 = 0;
            }
            return i4 + i3;
        }
        return this.N;
    }

    @Override
    public final int b() {
        int i = this.K;
        w22 w22Var = this.Q;
        if (w22Var.L2 == null && (w22Var.k1 instanceof bw1) && !w22Var.I0) {
            return gw6.d0(w22Var.N2).k1.size() + i;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        if (i >= this.K) {
            return 1;
        }
        if (i >= this.e && i < this.f) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        TLRPC.Chat chat;
        int i = 0;
        this.K = 0;
        this.d = -1;
        this.n = -1;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
        this.I = -1;
        this.J = -1;
        this.H = -1;
        this.e = -1;
        this.f = -1;
        this.r = -1;
        w22 w22Var = this.Q;
        boolean z = true;
        if (w22Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = w22Var.J0;
            if (i2 == 0 || a0e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || a0e.a(i4, 8192)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || a0e.a(i6, 16384)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || a0e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || a0e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || a0e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = w22Var.k1;
            if (!(eVar instanceof bw1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (w22Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (w22Var.L2 != null) {
                int i14 = w22Var.K2;
                if (i14 == -1) {
                    this.d = 0;
                    this.n = 1;
                    this.K = 3;
                    this.s = 2;
                } else {
                    if (i14 == 0) {
                        this.K = 1;
                        this.d = 0;
                        i = 1;
                    }
                    if (i14 == 1) {
                        int i15 = i + 1;
                        this.K = i15;
                        this.n = i;
                        i = i15;
                    }
                    if (i14 == 2) {
                        this.K = i + 1;
                        this.s = i;
                    }
                }
            } else {
                TLRPC.User i16 = ((bw1) eVar).i();
                e eVar2 = this.Q.k1;
                if (eVar2 instanceof bw1) {
                    chat = ((bw1) eVar2).e;
                } else {
                    chat = null;
                }
                if (i16 == null || ((bw1) eVar2).getMessagesController().M1(i16.id) <= 0) {
                    z = false;
                }
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (yg7.s1(this.Q.N2).l4.w0.f && ((bw1) this.Q.k1).g4 == 0 && w22.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                w22 w22Var2 = this.Q;
                if (w22Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    yg7.s1(w22Var2.N2);
                    boolean z2 = d21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                w22 w22Var3 = this.Q;
                if (w22Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (w22Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (w22Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = w22Var3.k1;
                if ((eVar3 instanceof bw1) && ((bw1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !k69.f(w22Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                w22 w22Var4 = this.Q;
                if ((w22Var4.P2 || w22Var4.Q2) && !z && (chat == null || !ne2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof bw1) && !((bw1) eVar4).W7() && !((bw1) this.Q.k1).y()) {
                        bw1 bw1Var = (bw1) this.Q.k1;
                        if (bw1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = gw6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = bw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = bw1Var.i();
                                    }
                                    if (gw6.v(tL_attachMenuBot2, tLObject)) {
                                        this.h.add(tL_attachMenuBot2);
                                    }
                                }
                            }
                            int size2 = this.h.size() + this.K;
                            this.K = size2;
                            this.f = size2;
                        }
                    }
                }
            }
        }
        this.L.clear();
        super.f();
    }

    @Override
    public final void t(defpackage.od9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p22.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View m22Var;
        Context context = this.c;
        w22 w22Var = this.Q;
        if (i != 0) {
            m22Var = new l22(w22Var, context);
        } else {
            m22Var = new m22(w22Var, context);
        }
        m22Var.setImportantForAccessibility(1);
        m22Var.setFocusable(true);
        m22Var.setLayoutParams(new ad9(-2, -1));
        return new od9(m22Var);
    }

    @Override
    public final void y(od9 od9Var) {
    }
}
