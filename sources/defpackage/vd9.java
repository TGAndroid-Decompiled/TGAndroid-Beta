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
public abstract class vd9 {
    public int A;
    public final ImageReceiver B;
    public final qm C;
    public int D;
    public final u03 E;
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
    public rd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final yxb W;
    public final e61 X;
    public final u9b Y;
    public final db9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public qm f0;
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
    public final xd9 r;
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

    public vd9(vd9 vd9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, yxb yxbVar) {
        u9b u9bVar;
        db9 db9Var;
        ko koVar = new ko(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new e61(view);
        this.W = yxbVar;
        this.R = z;
        if (vd9Var != null) {
            this.E = vd9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new u03(null, view, false);
        }
        if (this.F == null) {
            io ioVar = new io(true, true, true);
            this.F = ioVar;
            ioVar.L = true;
            ioVar.n(0.4f, 320L, f73.h);
            ioVar.w(bm.M(13.0f));
            ioVar.setCallback(koVar);
            ioVar.x(bm.o());
            ioVar.N = bm.q.x;
        }
        if (this.G == null) {
            io ioVar2 = new io(false, false, false, true, false);
            this.G = ioVar2;
            ioVar2.w(bm.M(12.0f));
            ioVar2.setCallback(koVar);
            ioVar2.x(bm.o());
            ioVar2.N = bm.q.x;
            ioVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        xd9 d = xd9.d(reaction);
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
            km4.j("unsupported");
            throw null;
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        u03 u03Var = this.E;
        u03Var.E = false;
        u03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (ye6.e(8200)) {
                    if (vd9Var != null && (db9Var = vd9Var.Z) != null) {
                        this.Z = db9Var;
                    } else {
                        db9Var = new db9(2131624216, bm.M(40.0f), bm.M(40.0f));
                        this.Z = db9Var;
                    }
                    this.B.g0(db9Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(2131232785).mutate());
                }
                if (vd9Var == null || (u9bVar = vd9Var.Y) == null) {
                    u9bVar = new u9b(1, goa.o() == 2 ? 18 : 8);
                }
                this.Y = u9bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) py6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(st5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", ks3.f(tL_availableReaction.static_icon, cyb.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new qm(i(), i, d.g);
            }
        }
        this.E.d(bm.M(26.0f), bm.M(100.0f));
        this.E.e = yd9.W;
        if (z) {
            String J1 = lj7.s1(i).J1(reaction);
            this.u = J1;
            this.t = !TextUtils.isEmpty(J1);
        }
        boolean z2 = this.t;
        io ioVar3 = this.F;
        if (z2) {
            ioVar3.t(qy3.m(this.u, ioVar3.a.getFontMetricsInt(), false, null, 0), !hi6.a0, true);
            boolean z3 = this instanceof j5a;
            u03 u03Var2 = this.E;
            if (z3) {
                u03Var2.c(this.v, false);
            } else {
                u03Var2.c(0, false);
            }
        } else {
            if (ioVar3 != null) {
                ioVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        u03 u03Var3 = this.E;
        u03Var3.G = (byte) 2;
        u03Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        rd0 rd0Var = this.S;
        if (rd0Var != null) {
            rd0Var.e();
        }
        qm qmVar = this.C;
        if (qmVar != null) {
            qmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        rd0 rd0Var = this.S;
        if (rd0Var != null) {
            rd0Var.f();
        }
        qm qmVar = this.C;
        if (qmVar != null) {
            qmVar.o(this.V);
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

    public final void d(android.graphics.Canvas r31, float r32, float r33, float r34, float r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        u9b u9bVar = this.Y;
        if (u9bVar != null) {
            RectF rectF = u9bVar.c;
            if (ye6.e(8200) && ye6.e(131072)) {
                RectF rectF2 = bm.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
                u9bVar.g(rectF);
                boolean d = u9bVar.d();
                u9bVar.a(canvas, hp2.f(j(), hp2.o(this.I, 255), hp2.f(0.4f, this.L, hp2.o(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    u9bVar.a(canvas, this.J);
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
                yd9.h(rectF2, this.b0, this.c0);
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

    public xha l() {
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
            Collections.sort(arrayList, yd9.a0);
            if (this.S == null) {
                rd0 rd0Var = new rd0(this.V, false);
                this.S = rd0Var;
                rd0Var.v = (short) 250;
                f73 f73Var = cd2.V;
                rd0Var.s = bm.M(20.0f);
                this.S.p = bm.M(100.0f);
                rd0 rd0Var2 = this.S;
                rd0Var2.o = this.A;
                rd0Var2.h(bm.M(22.0f));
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
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            db9 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            fn m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            db9 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            fn m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = hp2.f(f, this.h, hp2.f(j(), this.J, this.L));
        int f2 = hp2.f(f, this.f, hp2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (bm.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = hp2.f(f, i2, i);
    }

    public void o() {
    }
}
