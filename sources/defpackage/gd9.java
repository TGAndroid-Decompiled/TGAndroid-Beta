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
public abstract class gd9 {
    public int A;
    public final ImageReceiver B;
    public final cn C;
    public int D;
    public final yz2 E;
    public final uo F;
    public final uo G;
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
    public he0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final wie W;
    public final l61 X;
    public final d8b Y;
    public final pa9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public cn f0;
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
    public final id9 r;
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

    public gd9(gd9 gd9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, wie wieVar) {
        d8b d8bVar;
        pa9 pa9Var;
        wo woVar = new wo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new l61(view);
        this.W = wieVar;
        this.R = z;
        if (gd9Var != null) {
            this.E = gd9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new yz2(null, view, false);
        }
        if (this.F == null) {
            uo uoVar = new uo(true, true, true);
            this.F = uoVar;
            uoVar.L = true;
            uoVar.n(0.4f, 320L, h63.h);
            uoVar.w(nm.M(13.0f));
            uoVar.setCallback(woVar);
            uoVar.x(nm.o());
            uoVar.N = nm.q.x;
        }
        if (this.G == null) {
            uo uoVar2 = new uo(false, false, false, true, false);
            this.G = uoVar2;
            uoVar2.w(nm.M(12.0f));
            uoVar2.setCallback(woVar);
            uoVar2.x(nm.o());
            uoVar2.N = nm.q.x;
            uoVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        id9 e = id9.e(reaction);
        this.r = e;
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
            fn4.g("unsupported");
            throw null;
        }
        this.B.n0(view);
        this.P = reactionCount.chosen;
        yz2 yz2Var = this.E;
        yz2Var.E = false;
        yz2Var.a = true;
        if (reaction != null) {
            if (e.a) {
                this.l = true;
                if (crh.e(8200)) {
                    if (gd9Var != null && (pa9Var = gd9Var.Z) != null) {
                        this.Z = pa9Var;
                    } else {
                        pa9Var = new pa9(2131624230, nm.M(40.0f), nm.M(40.0f));
                        this.Z = pa9Var;
                    }
                    this.B.e0(pa9Var);
                } else {
                    this.B.e0(a.b.getResources().getDrawable(2131232790).mutate());
                }
                if (gd9Var == null || (d8bVar = gd9Var.Y) == null) {
                    d8bVar = new d8b(1, fna.o() == 2 ? 18 : 8);
                }
                this.Y = d8bVar;
            } else if (e.f != null) {
                dqb dqbVar = (dqb) sy6.e0(i).r.get(e.f);
                if (dqbVar != null) {
                    this.B.b0(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", at3.f(dqbVar.static_icon, aje.U6, 1.0f, null), "webp", dqbVar, 1);
                }
            } else if (e.g != 0) {
                this.C = new cn(i(), i, e.g);
            }
        }
        this.E.d(nm.M(26.0f), nm.M(100.0f));
        this.E.e = jd9.W;
        if (z) {
            String N1 = gj7.w1(i).N1(reaction);
            this.u = N1;
            this.t = !TextUtils.isEmpty(N1);
        }
        boolean z2 = this.t;
        uo uoVar3 = this.F;
        if (z2) {
            uoVar3.t(nz3.m(this.u, uoVar3.a.getFontMetricsInt(), false, null, 0), !ki6.a0, true);
            boolean z3 = this instanceof p4a;
            yz2 yz2Var2 = this.E;
            if (z3) {
                yz2Var2.c(this.v, false);
            } else {
                yz2Var2.c(0, false);
            }
        } else {
            if (uoVar3 != null) {
                uoVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        yz2 yz2Var3 = this.E;
        yz2Var3.G = (byte) 2;
        yz2Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        he0 he0Var = this.S;
        if (he0Var != null) {
            he0Var.e();
        }
        cn cnVar = this.C;
        if (cnVar != null) {
            cnVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        he0 he0Var = this.S;
        if (he0Var != null) {
            he0Var.f();
        }
        cn cnVar = this.C;
        if (cnVar != null) {
            cnVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        d8b d8bVar = this.Y;
        if (d8bVar != null) {
            RectF rectF = d8bVar.c;
            if (crh.e(8200) && crh.e(131072)) {
                RectF rectF2 = nm.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-nm.M(4.0f), -nm.M(4.0f));
                d8bVar.g(rectF);
                boolean d = d8bVar.d();
                d8bVar.a(canvas, ro2.f(j(), ro2.p(this.I, 255), ro2.f(0.4f, this.L, ro2.p(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    d8bVar.a(canvas, this.J);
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
                jd9.h(rectF2, this.b0, this.c0);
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

    public dha l() {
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
            Collections.sort(arrayList, jd9.a0);
            if (this.S == null) {
                he0 he0Var = new he0(this.V, false);
                this.S = he0Var;
                he0Var.v = (short) 250;
                h63 h63Var = qc2.V;
                he0Var.s = nm.M(20.0f);
                this.S.p = nm.M(100.0f);
                he0 he0Var2 = this.S;
                he0Var2.o = this.A;
                he0Var2.h(nm.M(22.0f));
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
        cn cnVar = this.C;
        if (cnVar == null || (imageReceiver = cnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            pa9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            rn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        cn cnVar = this.C;
        if (cnVar == null || (imageReceiver = cnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            pa9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            rn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = ro2.f(f, this.h, ro2.f(j(), this.J, this.L));
        int f2 = ro2.f(f, this.f, ro2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (nm.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = ro2.f(f, i2, i);
    }

    public void o() {
    }
}
