package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u22 extends be9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public r22 M;
    public int N;
    public int O;
    public int P;
    public final b32 Q;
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

    public u22(b32 b32Var, Context context) {
        this.Q = b32Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
        b32 b32Var = this.Q;
        if (b32Var.L2 == null && (b32Var.k1 instanceof gw1) && !b32Var.I0) {
            return yw6.d0(b32Var.N2).k1.size() + i;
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
        b32 b32Var = this.Q;
        boolean z = true;
        if (b32Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = b32Var.J0;
            if (i2 == 0 || v1e.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || v1e.a(i4, 8192)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || v1e.a(i6, 16384)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || v1e.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || v1e.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || v1e.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = b32Var.k1;
            if (!(eVar instanceof gw1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (b32Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (b32Var.L2 != null) {
                int i14 = b32Var.K2;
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
                TLRPC.User i16 = ((gw1) eVar).i();
                e eVar2 = this.Q.k1;
                if (eVar2 instanceof gw1) {
                    chat = ((gw1) eVar2).e;
                } else {
                    chat = null;
                }
                if (i16 == null || ((gw1) eVar2).getMessagesController().M1(i16.id) <= 0) {
                    z = false;
                }
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (qh7.s1(this.Q.N2).n4.x0.f && ((gw1) this.Q.k1).g4 == 0 && b32.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                b32 b32Var2 = this.Q;
                if (b32Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    qh7.s1(b32Var2.N2);
                    boolean z2 = j21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                b32 b32Var3 = this.Q;
                if (b32Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (b32Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (b32Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = b32Var3.k1;
                if ((eVar3 instanceof gw1) && ((gw1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !d89.f(b32Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                b32 b32Var4 = this.Q;
                if ((b32Var4.P2 || b32Var4.Q2) && !z && (chat == null || !se2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof gw1) && !((gw1) eVar4).W7() && !((gw1) this.Q.k1).z()) {
                        gw1 gw1Var = (gw1) this.Q.k1;
                        if (gw1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = gw1Var.e;
                                    if (tLObject == null) {
                                        tLObject = gw1Var.i();
                                    }
                                    if (yw6.v(tL_attachMenuBot2, tLObject)) {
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
    public final void t(defpackage.ef9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u22.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View r22Var;
        Context context = this.c;
        b32 b32Var = this.Q;
        if (i != 0) {
            r22Var = new q22(b32Var, context);
        } else {
            r22Var = new r22(b32Var, context);
        }
        r22Var.setImportantForAccessibility(1);
        r22Var.setFocusable(true);
        r22Var.setLayoutParams(new qe9(-2, -1));
        return new ef9(r22Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
    }
}
