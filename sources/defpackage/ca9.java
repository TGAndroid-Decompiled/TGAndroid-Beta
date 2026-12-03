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
public abstract class ca9 {
    public int A;
    public final ImageReceiver B;
    public final dm C;
    public int D;
    public final a03 E;
    public final tn F;
    public final tn G;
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
    public fd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final rtb W;
    public final t51 X;
    public final p5b Y;
    public final k79 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public dm f0;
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
    public final ea9 r;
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

    public ca9(ca9 ca9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, rtb rtbVar) {
        p5b p5bVar;
        k79 k79Var;
        vn vnVar = new vn(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new t51(view);
        this.W = rtbVar;
        this.R = z;
        if (ca9Var != null) {
            this.E = ca9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new a03(view, false, null);
        }
        if (this.F == null) {
            tn tnVar = new tn(true, true, true);
            this.F = tnVar;
            tnVar.L = true;
            tnVar.n(0.4f, 320L, j63.h);
            tnVar.w(ol.M(13.0f));
            tnVar.setCallback(vnVar);
            tnVar.x(ol.o());
            tnVar.N = ol.q.x;
        }
        if (this.G == null) {
            tn tnVar2 = new tn(false, false, false, true, false);
            this.G = tnVar2;
            tnVar2.w(ol.M(12.0f));
            tnVar2.setCallback(vnVar);
            tnVar2.x(ol.o());
            tnVar2.N = ol.q.x;
            tnVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        ea9 d = ea9.d(reaction);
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
            dl4.i("unsupported");
            throw null;
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        a03 a03Var = this.E;
        a03Var.F = false;
        a03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (fc6.e(8200)) {
                    if (ca9Var != null && (k79Var = ca9Var.Z) != null) {
                        this.Z = k79Var;
                    } else {
                        k79Var = new k79(2131624215, ol.M(40.0f), ol.M(40.0f));
                        this.Z = k79Var;
                    }
                    this.B.g0(k79Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(2131232778).mutate());
                }
                if (ca9Var == null || (p5bVar = ca9Var.Y) == null) {
                    p5bVar = new p5b(1, lka.o() == 2 ? 18 : 8);
                }
                this.Y = p5bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", mr3.f(tL_availableReaction.static_icon, wtb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new dm(i(), i, d.g);
            }
        }
        this.E.d(ol.M(26.0f), ol.M(100.0f));
        this.E.e = fa9.V;
        if (z) {
            String J1 = yg7.s1(i).J1(reaction);
            this.u = J1;
            this.t = !TextUtils.isEmpty(J1);
        }
        boolean z2 = this.t;
        tn tnVar3 = this.F;
        if (z2) {
            tnVar3.t(sx3.m(this.u, tnVar3.a.getFontMetricsInt(), false, null, 0), !of6.a0, true);
            boolean z3 = this instanceof x1a;
            a03 a03Var2 = this.E;
            if (z3) {
                a03Var2.c(this.v, false);
            } else {
                a03Var2.c(0, false);
            }
        } else {
            if (tnVar3 != null) {
                tnVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        a03 a03Var3 = this.E;
        a03Var3.H = (byte) 2;
        a03Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        fd0 fd0Var = this.S;
        if (fd0Var != null) {
            fd0Var.e();
        }
        dm dmVar = this.C;
        if (dmVar != null) {
            dmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        fd0 fd0Var = this.S;
        if (fd0Var != null) {
            fd0Var.f();
        }
        dm dmVar = this.C;
        if (dmVar != null) {
            dmVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.l != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        p5b p5bVar = this.Y;
        if (p5bVar != null) {
            RectF rectF = p5bVar.c;
            if (fc6.e(8200) && fc6.e(131072)) {
                RectF rectF2 = ol.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-ol.M(4.0f), -ol.M(4.0f));
                p5bVar.g(rectF);
                boolean d = p5bVar.d();
                p5bVar.a(canvas, lo2.f(j(), lo2.o(this.I, 255), lo2.f(0.4f, this.L, lo2.o(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    p5bVar.a(canvas, this.J);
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
                fa9.h(rectF2, this.b0, this.c0);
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
            Collections.sort(arrayList, fa9.Z);
            if (this.S == null) {
                fd0 fd0Var = new fd0(this.V, false);
                this.S = fd0Var;
                fd0Var.v = (short) 250;
                j63 j63Var = pc2.V;
                fd0Var.s = ol.M(20.0f);
                this.S.p = ol.M(100.0f);
                fd0 fd0Var2 = this.S;
                fd0Var2.o = this.A;
                fd0Var2.h(ol.M(22.0f));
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
        dm dmVar = this.C;
        if (dmVar == null || (imageReceiver = dmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            k79 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            sm m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        dm dmVar = this.C;
        if (dmVar == null || (imageReceiver = dmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            k79 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            sm m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        int i;
        this.M = lo2.f(f, this.h, lo2.f(j(), this.J, this.L));
        int f2 = lo2.f(f, this.f, lo2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (ol.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = lo2.f(f, i2, i);
    }

    public void n() {
    }
}
