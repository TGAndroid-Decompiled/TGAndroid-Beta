package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t42 extends to9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public q42 P;
    public int Q;
    public int R;
    public int S;
    public final a52 T;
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

    public t42(a52 a52Var, Context context) {
        this.T = a52Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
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
        a52 a52Var = this.T;
        if (a52Var.O2 == null && (a52Var.n1 instanceof yx1) && !a52Var.L0) {
            return x57.e0(a52Var.Q2).n1.size() + i;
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
        TLRPC.Chat chat;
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
        a52 a52Var = this.T;
        boolean z = true;
        if (a52Var.L0) {
            this.N = 1;
            this.d = 0;
            int i2 = a52Var.M0;
            if (i2 == 0 || the.a(i2, 16)) {
                int i3 = this.N;
                this.N = i3 + 1;
                this.n = i3;
            }
            int i4 = this.T.M0;
            if (i4 == 0 || the.a(i4, 8192)) {
                int i5 = this.N;
                this.N = i5 + 1;
                this.J = i5;
            }
            int i6 = this.T.M0;
            if (i6 == 0 || the.a(i6, 16384)) {
                int i7 = this.N;
                this.N = i7 + 1;
                this.K = i7;
            }
            int i8 = this.T.M0;
            if (i8 == 0 || the.a(i8, 8)) {
                int i9 = this.N;
                this.N = i9 + 1;
                this.s = i9;
            }
            int i10 = this.T.M0;
            if (i10 == 0 || the.a(i10, 64)) {
                int i11 = this.N;
                this.N = i11 + 1;
                this.I = i11;
            }
            int i12 = this.T.M0;
            if (i12 == 0 || the.a(i12, 32768)) {
                int i13 = this.N;
                this.N = i13 + 1;
                this.L = i13;
            }
        } else {
            e eVar = a52Var.n1;
            if (!(eVar instanceof yx1)) {
                this.d = 0;
                this.N = 2;
                this.n = 1;
                if (a52Var.a1) {
                    this.N = 3;
                    this.s = 2;
                }
            } else if (a52Var.O2 != null) {
                int i14 = a52Var.N2;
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
                TLRPC.User j = ((yx1) eVar).j();
                e eVar2 = this.T.n1;
                if (eVar2 instanceof yx1) {
                    chat = ((yx1) eVar2).e;
                } else {
                    chat = null;
                }
                if (j == null || ((yx1) eVar2).getMessagesController().P1(j.id) <= 0) {
                    z = false;
                }
                int i16 = this.N;
                this.d = i16;
                this.N = i16 + 2;
                this.n = i16 + 1;
                if (pq7.v1(this.T.Q2).r4.B0.f && ((yx1) this.T.n1).k4 == 0 && a52.z0(j)) {
                    int i17 = this.N;
                    this.N = i17 + 1;
                    this.r = i17;
                }
                a52 a52Var2 = this.T;
                if (a52Var2.X2) {
                    int i18 = this.N;
                    this.N = i18 + 1;
                    this.I = i18;
                    pq7.v1(a52Var2.Q2);
                    boolean z2 = g41.a;
                    int i19 = this.N;
                    this.N = i19 + 1;
                    this.M = i19;
                }
                a52 a52Var3 = this.T;
                if (a52Var3.V2) {
                    int i20 = this.N;
                    this.N = i20 + 1;
                    this.w = i20;
                }
                if (a52Var3.X2) {
                    int i21 = this.N;
                    this.N = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.N;
                int i23 = i22 + 1;
                this.N = i23;
                this.s = i22;
                if (a52Var3.W2) {
                    this.N = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = a52Var3.n1;
                if ((eVar3 instanceof yx1) && ((yx1) eVar3).k4 == 0 && j != null && !z && !j.bot && !vi9.f(a52Var3.Q2).b.isEmpty()) {
                    int i24 = this.N;
                    this.N = i24 + 1;
                    this.H = i24;
                }
                a52 a52Var4 = this.T;
                if ((a52Var4.S2 || a52Var4.T2) && !z && (chat == null || !hh2.p0(chat))) {
                    e eVar4 = this.T.n1;
                    if ((eVar4 instanceof yx1) && !((yx1) eVar4).b8() && !((yx1) this.T.n1).B()) {
                        yx1 yx1Var = (yx1) this.T.n1;
                        if (yx1Var.k4 != 5) {
                            this.e = this.N;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(this.T.Q2).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = yx1Var.e;
                                    if (tLObject == null) {
                                        tLObject = yx1Var.j();
                                    }
                                    if (x57.w(tL_attachMenuBot2, tLObject)) {
                                        this.h.add(tL_attachMenuBot2);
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
    public final void t(defpackage.vp9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t42.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View q42Var;
        Context context = this.c;
        a52 a52Var = this.T;
        if (i != 0) {
            q42Var = new p42(a52Var, context);
        } else {
            q42Var = new q42(a52Var, context);
        }
        q42Var.setImportantForAccessibility(1);
        q42Var.setFocusable(true);
        q42Var.setLayoutParams(new hp9(-2, -1));
        return new vp9(q42Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
    }
}
