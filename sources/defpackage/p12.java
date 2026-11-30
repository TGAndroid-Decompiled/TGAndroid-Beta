package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p12 extends k99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public final s12 L;
    public final Context c;
    public int d;
    public int e;
    public int f;
    public final ArrayList h = new ArrayList();
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public p12(s12 s12Var, Context context) {
        this.L = s12Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        int i = this.K;
        s12 s12Var = this.L;
        if (s12Var.E3 == null && (s12Var.Z1 instanceof cv1) && !s12Var.B1) {
            return ot6.d0(s12Var.G3).k1.size() + i;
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
        s12 s12Var = this.L;
        boolean z = true;
        if (s12Var.B1) {
            this.K = 1;
            this.d = 0;
            int i2 = s12Var.C1;
            if (i2 == 0 || svd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.L.C1;
            if (i4 == 0 || svd.a(i4, 8192)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.L.C1;
            if (i6 == 0 || svd.a(i6, 16384)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.L.C1;
            if (i8 == 0 || svd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.L.C1;
            if (i10 == 0 || svd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.L.C1;
            if (i12 == 0 || svd.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = s12Var.Z1;
            if (!(eVar instanceof cv1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (s12Var.Q1) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (s12Var.E3 != null) {
                int i14 = s12Var.D3;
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
                TLRPC.User h = ((cv1) eVar).h();
                e eVar2 = this.L.Z1;
                if (eVar2 instanceof cv1) {
                    chat = ((cv1) eVar2).e;
                } else {
                    chat = null;
                }
                if (h == null || ((cv1) eVar2).getMessagesController().M1(h.id) <= 0) {
                    z = false;
                }
                int i16 = this.K;
                this.d = i16;
                this.K = i16 + 2;
                this.n = i16 + 1;
                if (ce7.s1(this.L.G3).l4.v0.f && ((cv1) this.L.Z1).g4 == 0 && s12.c1(h)) {
                    int i17 = this.K;
                    this.K = i17 + 1;
                    this.r = i17;
                }
                s12 s12Var2 = this.L;
                if (s12Var2.N3) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.F = i18;
                    ce7.s1(s12Var2.G3);
                    boolean z2 = g11.a;
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.J = i19;
                }
                s12 s12Var3 = this.L;
                if (s12Var3.L3) {
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.w = i20;
                }
                if (s12Var3.N3) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.y = i21;
                }
                int i22 = this.K;
                int i23 = i22 + 1;
                this.K = i23;
                this.s = i22;
                if (s12Var3.M3) {
                    this.K = i22 + 2;
                    this.x = i23;
                }
                e eVar3 = s12Var3.Z1;
                if ((eVar3 instanceof cv1) && ((cv1) eVar3).g4 == 0 && h != null && !z && !h.bot && !j39.f(s12Var3.G3).b.isEmpty()) {
                    int i24 = this.K;
                    this.K = i24 + 1;
                    this.E = i24;
                }
                s12 s12Var4 = this.L;
                if ((s12Var4.I3 || s12Var4.J3) && !z && (chat == null || !fd2.p0(chat))) {
                    e eVar4 = this.L.Z1;
                    if ((eVar4 instanceof cv1) && !((cv1) eVar4).W7() && !((cv1) this.L.Z1).y()) {
                        cv1 cv1Var = (cv1) this.L.Z1;
                        if (cv1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = ot6.d0(this.L.G3).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = cv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = cv1Var.h();
                                    }
                                    if (ot6.v(tL_attachMenuBot2, tLObject)) {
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
        super.f();
    }

    @Override
    public final void t(defpackage.na9 r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p12.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View m12Var;
        Context context = this.c;
        s12 s12Var = this.L;
        if (i != 0) {
            m12Var = new l12(s12Var, context);
        } else {
            m12Var = new m12(s12Var, context);
        }
        m12Var.setImportantForAccessibility(1);
        m12Var.setFocusable(true);
        m12Var.setLayoutParams(new z99(-2, -1));
        return new na9(m12Var);
    }

    @Override
    public final void y(na9 na9Var) {
    }
}
