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
public abstract class ub9 {
    public int A;
    public final ImageReceiver B;
    public final jm C;
    public int D;
    public final f03 E;
    public final zn F;
    public final zn G;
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
    public ld0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final nvb W;
    public final z51 X;
    public final n7b Y;
    public final d99 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public jm f0;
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
    public final wb9 r;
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

    public ub9(ub9 ub9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, nvb nvbVar) {
        n7b n7bVar;
        d99 d99Var;
        bo boVar = new bo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new z51(view);
        this.W = nvbVar;
        this.R = z;
        if (ub9Var != null) {
            this.E = ub9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new f03(view, false, null);
        }
        if (this.F == null) {
            zn znVar = new zn(true, true, true);
            this.F = znVar;
            znVar.L = true;
            znVar.n(0.4f, 320L, n63.h);
            znVar.w(ul.M(13.0f));
            znVar.setCallback(boVar);
            znVar.x(ul.o());
            znVar.N = ul.q.x;
        }
        if (this.G == null) {
            zn znVar2 = new zn(false, false, false, true, false);
            this.G = znVar2;
            znVar2.w(ul.M(12.0f));
            znVar2.setCallback(boVar);
            znVar2.x(ul.o());
            znVar2.N = ul.q.x;
            znVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        wb9 d = wb9.d(reaction);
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
            ql4.i("unsupported");
            throw null;
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        f03 f03Var = this.E;
        f03Var.F = false;
        f03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (wc6.e(8200)) {
                    if (ub9Var != null && (d99Var = ub9Var.Z) != null) {
                        this.Z = d99Var;
                    } else {
                        d99Var = new d99(2131624216, ul.M(40.0f), ul.M(40.0f));
                        this.Z = d99Var;
                    }
                    this.B.g0(d99Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(2131232782).mutate());
                }
                if (ub9Var == null || (n7bVar = ub9Var.Y) == null) {
                    n7bVar = new n7b(1, fma.o() == 2 ? 18 : 8);
                }
                this.Y = n7bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sr3.f(tL_availableReaction.static_icon, svb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new jm(i(), i, d.g);
            }
        }
        this.E.d(ul.M(26.0f), ul.M(100.0f));
        this.E.e = xb9.V;
        if (z) {
            String J1 = qh7.s1(i).J1(reaction);
            this.u = J1;
            this.t = !TextUtils.isEmpty(J1);
        }
        boolean z2 = this.t;
        zn znVar3 = this.F;
        if (z2) {
            znVar3.t(yx3.m(this.u, znVar3.a.getFontMetricsInt(), false, null, 0), !fg6.a0, true);
            boolean z3 = this instanceof p3a;
            f03 f03Var2 = this.E;
            if (z3) {
                f03Var2.c(this.v, false);
            } else {
                f03Var2.c(0, false);
            }
        } else {
            if (znVar3 != null) {
                znVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        f03 f03Var3 = this.E;
        f03Var3.H = (byte) 2;
        f03Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        ld0 ld0Var = this.S;
        if (ld0Var != null) {
            ld0Var.e();
        }
        jm jmVar = this.C;
        if (jmVar != null) {
            jmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        ld0 ld0Var = this.S;
        if (ld0Var != null) {
            ld0Var.f();
        }
        jm jmVar = this.C;
        if (jmVar != null) {
            jmVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.l != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        n7b n7bVar = this.Y;
        if (n7bVar != null) {
            RectF rectF = n7bVar.c;
            if (wc6.e(8200) && wc6.e(131072)) {
                RectF rectF2 = ul.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-ul.M(4.0f), -ul.M(4.0f));
                n7bVar.g(rectF);
                boolean d = n7bVar.d();
                n7bVar.a(canvas, qo2.f(j(), qo2.o(this.I, 255), qo2.f(0.4f, this.L, qo2.o(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    n7bVar.a(canvas, this.J);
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
                xb9.h(rectF2, this.b0, this.c0);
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
            Collections.sort(arrayList, xb9.Z);
            if (this.S == null) {
                ld0 ld0Var = new ld0(this.V, false);
                this.S = ld0Var;
                ld0Var.v = (short) 250;
                n63 n63Var = uc2.V;
                ld0Var.s = ul.M(20.0f);
                this.S.p = ul.M(100.0f);
                ld0 ld0Var2 = this.S;
                ld0Var2.o = this.A;
                ld0Var2.h(ul.M(22.0f));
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
        jm jmVar = this.C;
        if (jmVar == null || (imageReceiver = jmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            d99 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            ym m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        jm jmVar = this.C;
        if (jmVar == null || (imageReceiver = jmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            d99 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            ym m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        int i;
        this.M = qo2.f(f, this.h, qo2.f(j(), this.J, this.L));
        int f2 = qo2.f(f, this.f, qo2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (ul.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = qo2.f(f, i2, i);
    }

    public void n() {
    }
}
