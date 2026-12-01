package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c22 extends tb9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public z12 M;
    public int N;
    public int O;
    public int P;
    public final j22 Q;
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

    public c22(j22 j22Var, Context context) {
        this.Q = j22Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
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
        j22 j22Var = this.Q;
        if (j22Var.L2 == null && (j22Var.k1 instanceof ov1) && !j22Var.I0) {
            return nv6.d0(j22Var.N2).k1.size() + i;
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
        j22 j22Var = this.Q;
        boolean z = true;
        if (j22Var.I0) {
            this.K = 1;
            this.d = 0;
            int i2 = j22Var.J0;
            if (i2 == 0 || bzd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.Q.J0;
            if (i4 == 0 || bzd.a(i4, 8192)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.Q.J0;
            if (i6 == 0 || bzd.a(i6, 16384)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.Q.J0;
            if (i8 == 0 || bzd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.Q.J0;
            if (i10 == 0 || bzd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.Q.J0;
            if (i12 == 0 || bzd.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = j22Var.k1;
            if (!(eVar instanceof ov1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (j22Var.X0) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (j22Var.L2 != null) {
                int i14 = j22Var.K2;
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
                TLRPC.User i16 = ((ov1) eVar).i();
                e eVar2 = this.Q.k1;
                if (eVar2 instanceof ov1) {
                    chat = ((ov1) eVar2).e;
                } else {
                    chat = null;
                }
                if (i16 == null || ((ov1) eVar2).getMessagesController().M1(i16.id) <= 0) {
                    z = false;
                }
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (fg7.s1(this.Q.N2).l4.v0.f && ((ov1) this.Q.k1).g4 == 0 && j22.z0(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                j22 j22Var2 = this.Q;
                if (j22Var2.U2) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    fg7.s1(j22Var2.N2);
                    boolean z2 = r11.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                j22 j22Var3 = this.Q;
                if (j22Var3.S2) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (j22Var3.U2) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (j22Var3.T2) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = j22Var3.k1;
                if ((eVar3 instanceof ov1) && ((ov1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !t59.f(j22Var3.N2).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                j22 j22Var4 = this.Q;
                if ((j22Var4.P2 || j22Var4.Q2) && !z && (chat == null || !ae2.p0(chat))) {
                    e eVar4 = this.Q.k1;
                    if ((eVar4 instanceof ov1) && !((ov1) eVar4).W7() && !((ov1) this.Q.k1).y()) {
                        ov1 ov1Var = (ov1) this.Q.k1;
                        if (ov1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = nv6.d0(this.Q.N2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = ov1Var.e;
                                    if (tLObject == null) {
                                        tLObject = ov1Var.i();
                                    }
                                    if (nv6.v(tL_attachMenuBot2, tLObject)) {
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
    public final void t(defpackage.zc9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c22.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View z12Var;
        Context context = this.c;
        j22 j22Var = this.Q;
        if (i != 0) {
            z12Var = new y12(j22Var, context);
        } else {
            z12Var = new z12(j22Var, context);
        }
        z12Var.setImportantForAccessibility(1);
        z12Var.setFocusable(true);
        z12Var.setLayoutParams(new lc9(-2, -1));
        return new zc9(z12Var);
    }

    @Override
    public final void y(zc9 zc9Var) {
    }
}
