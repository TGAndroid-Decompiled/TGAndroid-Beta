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
public abstract class qc9 {
    public int A;
    public final ImageReceiver B;
    public final pm C;
    public int D;
    public final h03 E;
    public final ho F;
    public final ho G;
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
    public qd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final ewb W;
    public final e61 X;
    public final e8b Y;
    public final z99 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public pm f0;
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
    public final sc9 r;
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

    public qc9(qc9 qc9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, ewb ewbVar) {
        e8b e8bVar;
        z99 z99Var;
        jo joVar = new jo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new e61(view);
        this.W = ewbVar;
        this.R = z;
        if (qc9Var != null) {
            this.E = qc9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new h03(view, false, null);
        }
        if (this.F == null) {
            ho hoVar = new ho(true, true, true);
            this.F = hoVar;
            hoVar.L = true;
            hoVar.n(0.4f, 320L, r63.h);
            hoVar.w(am.M(13.0f));
            hoVar.setCallback(joVar);
            hoVar.x(am.o());
            hoVar.N = am.q.x;
        }
        if (this.G == null) {
            ho hoVar2 = new ho(false, false, false, true, false);
            this.G = hoVar2;
            hoVar2.w(am.M(12.0f));
            hoVar2.setCallback(joVar);
            hoVar2.x(am.o());
            hoVar2.N = am.q.x;
            hoVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        sc9 d = sc9.d(reaction);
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
            ul4.i("unsupported");
            throw null;
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        h03 h03Var = this.E;
        h03Var.F = false;
        h03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (ae6.e(8200)) {
                    if (qc9Var != null && (z99Var = qc9Var.Z) != null) {
                        this.Z = z99Var;
                    } else {
                        z99Var = new z99(2131624216, am.M(40.0f), am.M(40.0f));
                        this.Z = z99Var;
                    }
                    this.B.g0(z99Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(2131232785).mutate());
                }
                if (qc9Var == null || (e8bVar = qc9Var.Y) == null) {
                    e8bVar = new e8b(1, uma.o() == 2 ? 18 : 8);
                }
                this.Y = e8bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(vs5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", ur3.f(tL_availableReaction.static_icon, jwb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new pm(i(), i, d.g);
            }
        }
        this.E.d(am.M(26.0f), am.M(100.0f));
        this.E.e = tc9.V;
        if (z) {
            String J1 = li7.s1(i).J1(reaction);
            this.u = J1;
            this.t = !TextUtils.isEmpty(J1);
        }
        boolean z2 = this.t;
        ho hoVar3 = this.F;
        if (z2) {
            hoVar3.t(ay3.m(this.u, hoVar3.a.getFontMetricsInt(), false, null, 0), !jh6.a0, true);
            boolean z3 = this instanceof b4a;
            h03 h03Var2 = this.E;
            if (z3) {
                h03Var2.c(this.v, false);
            } else {
                h03Var2.c(0, false);
            }
        } else {
            if (hoVar3 != null) {
                hoVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        h03 h03Var3 = this.E;
        h03Var3.H = (byte) 2;
        h03Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        qd0 qd0Var = this.S;
        if (qd0Var != null) {
            qd0Var.e();
        }
        pm pmVar = this.C;
        if (pmVar != null) {
            pmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        qd0 qd0Var = this.S;
        if (qd0Var != null) {
            qd0Var.f();
        }
        pm pmVar = this.C;
        if (pmVar != null) {
            pmVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.l != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        e8b e8bVar = this.Y;
        if (e8bVar != null) {
            RectF rectF = e8bVar.c;
            if (ae6.e(8200) && ae6.e(131072)) {
                RectF rectF2 = am.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-am.M(4.0f), -am.M(4.0f));
                e8bVar.g(rectF);
                boolean d = e8bVar.d();
                e8bVar.a(canvas, vo2.f(j(), vo2.o(this.I, 255), vo2.f(0.4f, this.L, vo2.o(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    e8bVar.a(canvas, this.J);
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
                tc9.h(rectF2, this.b0, this.c0);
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
            Collections.sort(arrayList, tc9.Z);
            if (this.S == null) {
                qd0 qd0Var = new qd0(this.V, false);
                this.S = qd0Var;
                qd0Var.v = (short) 250;
                r63 r63Var = xc2.V;
                qd0Var.s = am.M(20.0f);
                this.S.p = am.M(100.0f);
                qd0 qd0Var2 = this.S;
                qd0Var2.o = this.A;
                qd0Var2.h(am.M(22.0f));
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
        pm pmVar = this.C;
        if (pmVar == null || (imageReceiver = pmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            z99 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            en m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        pm pmVar = this.C;
        if (pmVar == null || (imageReceiver = pmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            z99 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            en m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        int i;
        this.M = vo2.f(f, this.h, vo2.f(j(), this.J, this.L));
        int f2 = vo2.f(f, this.f, vo2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (am.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = vo2.f(f, i2, i);
    }

    public void n() {
    }
}
