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
public abstract class hm9 {
    public int A;
    public final ImageReceiver B;
    public final pn C;
    public int D;
    public final t23 E;
    public final hp F;
    public final hp G;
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
    public af0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final krd W;
    public final p71 X;
    public final hjb Y;
    public final qj9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public pn f0;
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
    public final jm9 r;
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

    public hm9(hm9 hm9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, krd krdVar) {
        hjb hjbVar;
        qj9 qj9Var;
        jp jpVar = new jp(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new p71(view);
        this.W = krdVar;
        this.R = z;
        if (hm9Var != null) {
            this.E = hm9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new t23(null, view, false);
        }
        if (this.F == null) {
            hp hpVar = new hp(true, true, true);
            this.F = hpVar;
            hpVar.L = true;
            hpVar.n(0.4f, 320L, d93.h);
            hpVar.w(an.M(13.0f));
            hpVar.setCallback(jpVar);
            hpVar.x(an.o());
            hpVar.N = an.q.x;
        }
        if (this.G == null) {
            hp hpVar2 = new hp(false, false, false, true, false);
            this.G = hpVar2;
            hpVar2.w(an.M(12.0f));
            hpVar2.setCallback(jpVar);
            hpVar2.x(an.o());
            hpVar2.N = an.q.x;
            hpVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        jm9 d = jm9.d(reaction);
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
            ar4.i("unsupported");
            throw null;
        }
        this.B.o0(view);
        this.P = reactionCount.chosen;
        t23 t23Var = this.E;
        t23Var.E = false;
        t23Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (il6.e(8200)) {
                    if (hm9Var != null && (qj9Var = hm9Var.Z) != null) {
                        this.Z = qj9Var;
                    } else {
                        qj9Var = new qj9(2131624230, an.M(40.0f), an.M(40.0f));
                        this.Z = qj9Var;
                    }
                    this.B.f0(qj9Var);
                } else {
                    this.B.f0(a.b.getResources().getDrawable(2131232790).mutate());
                }
                if (hm9Var == null || (hjbVar = hm9Var.Y) == null) {
                    hjbVar = new hjb(1, pxa.o() == 2 ? 18 : 8);
                }
                this.Y = hjbVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.c0(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", bw3.f(tL_availableReaction.static_icon, ord.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new pn(i(), i, d.g);
            }
        }
        this.E.d(an.M(26.0f), an.M(100.0f));
        this.E.e = km9.W;
        if (z) {
            String N1 = kq7.w1(i).N1(reaction);
            this.u = N1;
            this.t = !TextUtils.isEmpty(N1);
        }
        boolean z2 = this.t;
        hp hpVar3 = this.F;
        if (z2) {
            hpVar3.t(p24.m(this.u, hpVar3.a.getFontMetricsInt(), false, null, 0), !qo6.a0, true);
            boolean z3 = this instanceof kea;
            t23 t23Var2 = this.E;
            if (z3) {
                t23Var2.c(this.v, false);
            } else {
                t23Var2.c(0, false);
            }
        } else {
            if (hpVar3 != null) {
                hpVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        t23 t23Var3 = this.E;
        t23Var3.G = (byte) 2;
        t23Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        af0 af0Var = this.S;
        if (af0Var != null) {
            af0Var.e();
        }
        pn pnVar = this.C;
        if (pnVar != null) {
            pnVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        af0 af0Var = this.S;
        if (af0Var != null) {
            af0Var.f();
        }
        pn pnVar = this.C;
        if (pnVar != null) {
            pnVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hm9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        hjb hjbVar = this.Y;
        if (hjbVar != null) {
            RectF rectF = hjbVar.c;
            if (il6.e(8200) && il6.e(131072)) {
                RectF rectF2 = an.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-an.M(4.0f), -an.M(4.0f));
                hjbVar.g(rectF);
                boolean d = hjbVar.d();
                hjbVar.a(canvas, gr2.f(j(), gr2.p(this.I, 255), gr2.f(0.4f, this.L, gr2.p(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    hjbVar.a(canvas, this.J);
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
                km9.h(rectF2, this.b0, this.c0);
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

    public gra l() {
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
            Collections.sort(arrayList, km9.a0);
            if (this.S == null) {
                af0 af0Var = new af0(this.V, false);
                this.S = af0Var;
                af0Var.v = (short) 250;
                d93 d93Var = ye2.V;
                af0Var.s = an.M(20.0f);
                this.S.p = an.M(100.0f);
                af0 af0Var2 = this.S;
                af0Var2.o = this.A;
                af0Var2.h(an.M(22.0f));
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
        pn pnVar = this.C;
        if (pnVar == null || (imageReceiver = pnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            qj9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            fo l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        pn pnVar = this.C;
        if (pnVar == null || (imageReceiver = pnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            qj9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            fo l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = gr2.f(f, this.h, gr2.f(j(), this.J, this.L));
        int f2 = gr2.f(f, this.f, gr2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (an.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = gr2.f(f, i2, i);
    }

    public void o() {
    }
}
