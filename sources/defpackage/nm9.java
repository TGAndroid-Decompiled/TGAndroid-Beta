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
public abstract class nm9 {
    public int A;
    public final ImageReceiver B;
    public final rn C;
    public int D;
    public final b33 E;
    public final jp F;
    public final jp G;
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
    public cf0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final h8c W;
    public final v71 X;
    public final ojb Y;
    public final vj9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public rn f0;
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
    public final pm9 r;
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

    public nm9(nm9 nm9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, h8c h8cVar) {
        ojb ojbVar;
        vj9 vj9Var;
        lp lpVar = new lp(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new v71(view);
        this.W = h8cVar;
        this.R = z;
        if (nm9Var != null) {
            this.E = nm9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new b33(null, view, false);
        }
        if (this.F == null) {
            jp jpVar = new jp(true, true, true);
            this.F = jpVar;
            jpVar.L = true;
            jpVar.n(0.4f, 320L, m93.h);
            jpVar.w(cn.M(13.0f));
            jpVar.setCallback(lpVar);
            jpVar.x(cn.o());
            jpVar.N = cn.q.x;
        }
        if (this.G == null) {
            jp jpVar2 = new jp(false, false, false, true, false);
            this.G = jpVar2;
            jpVar2.w(cn.M(12.0f));
            jpVar2.setCallback(lpVar);
            jpVar2.x(cn.o());
            jpVar2.N = cn.q.x;
            jpVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        pm9 d = pm9.d(reaction);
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
            jr4.h("unsupported");
            throw null;
        }
        this.B.o0(view);
        this.P = reactionCount.chosen;
        b33 b33Var = this.E;
        b33Var.E = false;
        b33Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (ol6.e(8200)) {
                    if (nm9Var != null && (vj9Var = nm9Var.Z) != null) {
                        this.Z = vj9Var;
                    } else {
                        vj9Var = new vj9(2131624230, cn.M(40.0f), cn.M(40.0f));
                        this.Z = vj9Var;
                    }
                    this.B.f0(vj9Var);
                } else {
                    this.B.f0(a.b.getResources().getDrawable(2131232790).mutate());
                }
                if (nm9Var == null || (ojbVar = nm9Var.Y) == null) {
                    ojbVar = new ojb(1, yxa.o() == 2 ? 18 : 8);
                }
                this.Y = ojbVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.c0(xz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", hw3.f(tL_availableReaction.static_icon, l8c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new rn(i(), i, d.g);
            }
        }
        this.E.d(cn.M(26.0f), cn.M(100.0f));
        this.E.e = qm9.W;
        if (z) {
            String M1 = pq7.v1(i).M1(reaction);
            this.u = M1;
            this.t = !TextUtils.isEmpty(M1);
        }
        boolean z2 = this.t;
        jp jpVar3 = this.F;
        if (z2) {
            jpVar3.t(u24.m(this.u, jpVar3.a.getFontMetricsInt(), false, null, 0), !xo6.a0, true);
            boolean z3 = this instanceof sea;
            b33 b33Var2 = this.E;
            if (z3) {
                b33Var2.c(this.v, false);
            } else {
                b33Var2.c(0, false);
            }
        } else {
            if (jpVar3 != null) {
                jpVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        b33 b33Var3 = this.E;
        b33Var3.G = (byte) 2;
        b33Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        cf0 cf0Var = this.S;
        if (cf0Var != null) {
            cf0Var.e();
        }
        rn rnVar = this.C;
        if (rnVar != null) {
            rnVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        cf0 cf0Var = this.S;
        if (cf0Var != null) {
            cf0Var.f();
        }
        rn rnVar = this.C;
        if (rnVar != null) {
            rnVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver != null || this.f0 != null) {
            if (imageReceiver != null) {
                imageReceiver.J();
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

    public final void d(android.graphics.Canvas r31, float r32, float r33, float r34, float r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        ojb ojbVar = this.Y;
        if (ojbVar != null) {
            RectF rectF = ojbVar.c;
            if (ol6.e(8200) && ol6.e(131072)) {
                RectF rectF2 = cn.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-cn.M(4.0f), -cn.M(4.0f));
                ojbVar.g(rectF);
                boolean d = ojbVar.d();
                ojbVar.a(canvas, or2.f(j(), or2.p(this.I, 255), or2.f(0.4f, this.L, or2.p(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    ojbVar.a(canvas, this.J);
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
                qm9.h(rectF2, this.b0, this.c0);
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

    public ora l() {
        return null;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public final void p(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, qm9.a0);
            if (this.S == null) {
                cf0 cf0Var = new cf0(this.V, false);
                this.S = cf0Var;
                cf0Var.v = (short) 250;
                m93 m93Var = gf2.V;
                cf0Var.s = cn.M(20.0f);
                this.S.p = cn.M(100.0f);
                cf0 cf0Var2 = this.S;
                cf0Var2.o = this.A;
                cf0Var2.h(cn.M(22.0f));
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

    public final void q() {
        ImageReceiver imageReceiver;
        rn rnVar = this.C;
        if (rnVar == null || (imageReceiver = rnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            vj9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            ho l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        rn rnVar = this.C;
        if (rnVar == null || (imageReceiver = rnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            vj9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            ho l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = or2.f(f, this.h, or2.f(j(), this.J, this.L));
        int f2 = or2.f(f, this.f, or2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (cn.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = or2.f(f, i2, i);
    }

    public void o() {
    }
}
