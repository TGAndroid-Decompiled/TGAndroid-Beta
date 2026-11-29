package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class l22 extends t99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public final o22 L;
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

    public l22(o22 o22Var, Context context) {
        this.L = o22Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final int b() {
        int i = this.K;
        o22 o22Var = this.L;
        if (o22Var.E3 == null && (o22Var.Z1 instanceof zv1) && !o22Var.B1) {
            return iu6.d0(o22Var.G3).k1.size() + i;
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
        o22 o22Var = this.L;
        boolean z = true;
        if (o22Var.B1) {
            this.K = 1;
            this.d = 0;
            int i2 = o22Var.C1;
            if (i2 == 0 || nwd.a(i2, 16)) {
                int i3 = this.K;
                this.K = i3 + 1;
                this.n = i3;
            }
            int i4 = this.L.C1;
            if (i4 == 0 || nwd.a(i4, 8192)) {
                int i5 = this.K;
                this.K = i5 + 1;
                this.G = i5;
            }
            int i6 = this.L.C1;
            if (i6 == 0 || nwd.a(i6, 16384)) {
                int i7 = this.K;
                this.K = i7 + 1;
                this.H = i7;
            }
            int i8 = this.L.C1;
            if (i8 == 0 || nwd.a(i8, 8)) {
                int i9 = this.K;
                this.K = i9 + 1;
                this.s = i9;
            }
            int i10 = this.L.C1;
            if (i10 == 0 || nwd.a(i10, 64)) {
                int i11 = this.K;
                this.K = i11 + 1;
                this.F = i11;
            }
            int i12 = this.L.C1;
            if (i12 == 0 || nwd.a(i12, 32768)) {
                int i13 = this.K;
                this.K = i13 + 1;
                this.I = i13;
            }
        } else {
            e eVar = o22Var.Z1;
            if (!(eVar instanceof zv1)) {
                this.d = 0;
                this.K = 2;
                this.n = 1;
                if (o22Var.Q1) {
                    this.K = 3;
                    this.s = 2;
                }
            } else if (o22Var.E3 != null) {
                int i14 = o22Var.D3;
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
                TLRPC.User i16 = ((zv1) eVar).i();
                e eVar2 = this.L.Z1;
                if (eVar2 instanceof zv1) {
                    chat = ((zv1) eVar2).e;
                } else {
                    chat = null;
                }
                if (i16 == null || ((zv1) eVar2).getMessagesController().N1(i16.id) <= 0) {
                    z = false;
                }
                int i17 = this.K;
                this.d = i17;
                this.K = i17 + 2;
                this.n = i17 + 1;
                if (ye7.t1(this.L.G3).m4.v0.f && ((zv1) this.L.Z1).g4 == 0 && o22.c1(i16)) {
                    int i18 = this.K;
                    this.K = i18 + 1;
                    this.r = i18;
                }
                o22 o22Var2 = this.L;
                if (o22Var2.N3) {
                    int i19 = this.K;
                    this.K = i19 + 1;
                    this.F = i19;
                    ye7.t1(o22Var2.G3);
                    boolean z2 = f21.a;
                    int i20 = this.K;
                    this.K = i20 + 1;
                    this.J = i20;
                }
                o22 o22Var3 = this.L;
                if (o22Var3.L3) {
                    int i21 = this.K;
                    this.K = i21 + 1;
                    this.w = i21;
                }
                if (o22Var3.N3) {
                    int i22 = this.K;
                    this.K = i22 + 1;
                    this.y = i22;
                }
                int i23 = this.K;
                int i24 = i23 + 1;
                this.K = i24;
                this.s = i23;
                if (o22Var3.M3) {
                    this.K = i23 + 2;
                    this.x = i24;
                }
                e eVar3 = o22Var3.Z1;
                if ((eVar3 instanceof zv1) && ((zv1) eVar3).g4 == 0 && i16 != null && !z && !i16.bot && !q39.f(o22Var3.G3).b.isEmpty()) {
                    int i25 = this.K;
                    this.K = i25 + 1;
                    this.E = i25;
                }
                o22 o22Var4 = this.L;
                if ((o22Var4.I3 || o22Var4.J3) && !z && (chat == null || !de2.p0(chat))) {
                    e eVar4 = this.L.Z1;
                    if ((eVar4 instanceof zv1) && !((zv1) eVar4).X7() && !((zv1) this.L.Z1).x()) {
                        zv1 zv1Var = (zv1) this.L.Z1;
                        if (zv1Var.g4 != 5) {
                            this.e = this.K;
                            this.h.clear();
                            ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(this.L.G3).b.bots;
                            int size = arrayList.size();
                            while (i < size) {
                                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i);
                                i++;
                                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                                if (tL_attachMenuBot2.show_in_attach_menu) {
                                    TLObject tLObject = zv1Var.e;
                                    if (tLObject == null) {
                                        tLObject = zv1Var.i();
                                    }
                                    if (iu6.v(tL_attachMenuBot2, tLObject)) {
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
    public final void t(defpackage.xa9 r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l22.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View i22Var;
        Context context = this.c;
        o22 o22Var = this.L;
        if (i != 0) {
            i22Var = new h22(o22Var, context);
        } else {
            i22Var = new i22(o22Var, context);
        }
        i22Var.setImportantForAccessibility(1);
        i22Var.setFocusable(true);
        i22Var.setLayoutParams(new ja9(-2, -1));
        return new xa9(i22Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
    }
}
