package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class j79 {
    public int A;
    public final ImageReceiver B;
    public final wm C;
    public int D;
    public final jz2 E;
    public final io F;
    public final io G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final boolean P;
    public boolean Q;
    public boolean R;
    public id0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final wqb W;
    public final v51 X;
    public final s2b Y;
    public final q49 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public wm f0;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final boolean l;
    public boolean m;
    public final String n;
    public boolean o;
    public boolean p;
    public final TLRPC.Reaction q;
    public final l79 r;
    public boolean t;
    public final String u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public boolean k = true;
    public final Rect s = new Rect();
    public final RectF a0 = new RectF();
    public final RectF b0 = new RectF();
    private final Path c0 = new Path();

    public j79(j79 j79Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, wqb wqbVar) {
        s2b s2bVar;
        q49 q49Var;
        ko koVar = new ko(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new v51(view);
        this.W = wqbVar;
        this.R = z;
        if (j79Var != null) {
            this.E = j79Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new jz2(view, false, null);
        }
        if (this.F == null) {
            io ioVar = new io(true, true, true);
            this.F = ioVar;
            ioVar.L = true;
            ioVar.n(0.4f, 320L, r53.h);
            ioVar.w(hm.L(13.0f));
            ioVar.setCallback(koVar);
            ioVar.x(hm.o());
            ioVar.N = hm.q.x;
        }
        if (this.G == null) {
            io ioVar2 = new io(false, false, false, true, false);
            this.G = ioVar2;
            ioVar2.w(hm.L(12.0f));
            ioVar2.setCallback(koVar);
            ioVar2.x(hm.o());
            ioVar2.N = hm.q.x;
            ioVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        l79 d = l79.d(reaction);
        this.r = d;
        int i2 = reactionCount.count;
        this.v = i2;
        this.o = reactionCount.chosen;
        this.i = i2;
        this.j = reactionCount.chosen_order;
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            this.n = "stars";
        } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
            this.n = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
        } else if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        } else {
            qj4.k("unsupported");
            throw null;
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        jz2 jz2Var = this.E;
        jz2Var.F = false;
        jz2Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (ga6.e(8200)) {
                    if (j79Var != null && (q49Var = j79Var.Z) != null) {
                        this.Z = q49Var;
                    } else {
                        q49Var = new q49(2131624213, hm.L(40.0f), hm.L(40.0f));
                        this.Z = q49Var;
                    }
                    this.B.g0(q49Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(2131232775).mutate());
                }
                if (j79Var == null || (s2bVar = j79Var.Y) == null) {
                    s2bVar = new s2b(1, rha.o() == 2 ? 18 : 8);
                }
                this.Y = s2bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sq3.f(tL_availableReaction.static_icon, brb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new wm(i(), i, d.g);
            }
        }
        this.E.d(hm.L(26.0f), hm.L(100.0f));
        this.E.e = m79.V;
        if (z) {
            String K1 = ye7.t1(i).K1(reaction);
            this.u = K1;
            this.t = !TextUtils.isEmpty(K1);
        }
        boolean z2 = this.t;
        io ioVar3 = this.F;
        if (z2) {
            ioVar3.t(uw3.m(this.u, ioVar3.a.getFontMetricsInt(), false, null, 0), !nd6.a0, true);
            boolean z3 = this instanceof gz9;
            jz2 jz2Var2 = this.E;
            if (z3) {
                jz2Var2.c(this.v, false);
            } else {
                jz2Var2.c(0, false);
            }
        } else {
            if (ioVar3 != null) {
                ioVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        jz2 jz2Var3 = this.E;
        jz2Var3.H = (byte) 2;
        jz2Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        id0 id0Var = this.S;
        if (id0Var != null) {
            id0Var.e();
        }
        wm wmVar = this.C;
        if (wmVar != null) {
            wmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        id0 id0Var = this.S;
        if (id0Var != null) {
            id0Var.f();
        }
        wm wmVar = this.C;
        if (wmVar != null) {
            wmVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver != null || this.f0 != null) {
            if (imageReceiver != null) {
                imageReceiver.K();
                this.e0 = null;
            } else if (this.f0 != null) {
                View view = this.V;
                if (view != null && (view.getParent() instanceof View)) {
                    view = (View) view.getParent();
                }
                this.f0.o(view);
                this.f0 = null;
            }
        }
    }

    public final void d(android.graphics.Canvas r34, float r35, float r36, float r37, float r38, boolean r39, boolean r40, float r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j79.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.l != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        s2b s2bVar = this.Y;
        if (s2bVar != null) {
            RectF rectF = s2bVar.c;
            if (ga6.e(8200) && ga6.e(131072)) {
                RectF rectF2 = hm.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-hm.L(4.0f), -hm.L(4.0f));
                s2bVar.g(rectF);
                boolean d = s2bVar.d();
                s2bVar.a(canvas, co2.f(j(), co2.p(this.I, 255), co2.f(0.4f, this.L, co2.p(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    s2bVar.a(canvas, this.J);
                    canvas.restore();
                }
                return d;
            }
            return false;
        }
        return false;
    }

    public final void g(Canvas canvas, RectF rectF, float f, Paint paint) {
        if (this.R) {
            RectF rectF2 = this.a0;
            if (rectF2.left != rectF.left || rectF2.top != rectF.top || rectF2.right != rectF.right || rectF2.bottom != rectF.bottom) {
                rectF2.set(rectF);
                m79.h(rectF2, this.b0, this.c0);
            }
            canvas.drawPath(this.c0, paint);
            return;
        }
        canvas.drawRoundRect(rectF, f, f, paint);
    }

    public boolean h() {
        return true;
    }

    public int i() {
        if (this.R) {
            return 18;
        }
        return 3;
    }

    public float j() {
        return 0.0f;
    }

    public ImageReceiver k() {
        return null;
    }

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public final void o(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, m79.Z);
            if (this.S == null) {
                id0 id0Var = new id0(this.V, false);
                this.S = id0Var;
                id0Var.v = (short) 250;
                r53 r53Var = fc2.V;
                id0Var.s = hm.L(20.0f);
                this.S.p = hm.L(100.0f);
                id0 id0Var2 = this.S;
                id0Var2.o = this.A;
                id0Var2.h(hm.L(22.0f));
            }
            if (this.d0) {
                this.S.e();
            }
            for (int i = 0; i < arrayList.size() && i != 3; i++) {
                this.S.j(i, this.U, (TLObject) arrayList.get(i));
            }
            this.S.a(false, true);
        }
    }

    public final void p() {
        ImageReceiver imageReceiver;
        wm wmVar = this.C;
        if (wmVar == null || (imageReceiver = wmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            q49 y = imageReceiver.y();
            if (y != null) {
                y.C(true);
                return;
            }
            ln m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        wm wmVar = this.C;
        if (wmVar == null || (imageReceiver = wmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            q49 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            ln m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        int i;
        this.M = co2.f(f, this.h, co2.f(j(), this.J, this.L));
        int f2 = co2.f(f, this.f, co2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (hm.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = co2.f(f, i2, i);
    }

    public void n() {
    }
}
