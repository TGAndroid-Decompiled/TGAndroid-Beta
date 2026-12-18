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
public abstract class tk9 {
    public int A;
    public final ImageReceiver B;
    public final rm C;
    public int D;
    public final z13 E;
    public final jo F;
    public final jo G;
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
    public ce0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final f6c W;
    public final v61 X;
    public final qhb Y;
    public final bi9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public rm f0;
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
    public final vk9 r;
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

    public tk9(tk9 tk9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, f6c f6cVar) {
        qhb qhbVar;
        bi9 bi9Var;
        lo loVar = new lo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new v61(view);
        this.W = f6cVar;
        this.R = z;
        if (tk9Var != null) {
            this.E = tk9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new z13(null, view, false);
        }
        if (this.F == null) {
            jo joVar = new jo(true, true, true);
            this.F = joVar;
            joVar.L = true;
            joVar.n(0.4f, 320L, i83.h);
            joVar.w(cm.M(13.0f));
            joVar.setCallback(loVar);
            joVar.x(cm.o());
            joVar.N = cm.q.x;
        }
        if (this.G == null) {
            jo joVar2 = new jo(false, false, false, true, false);
            this.G = joVar2;
            joVar2.w(cm.M(12.0f));
            joVar2.setCallback(loVar);
            joVar2.x(cm.o());
            joVar2.N = cm.q.x;
            joVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        vk9 d = vk9.d(reaction);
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
            cq4.i("unsupported");
            throw null;
        }
        this.B.o0(view);
        this.P = reactionCount.chosen;
        z13 z13Var = this.E;
        z13Var.E = false;
        z13Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (fk6.e(8200)) {
                    if (tk9Var != null && (bi9Var = tk9Var.Z) != null) {
                        this.Z = bi9Var;
                    } else {
                        bi9Var = new bi9(2131624229, cm.M(40.0f), cm.M(40.0f));
                        this.Z = bi9Var;
                    }
                    this.B.f0(bi9Var);
                } else {
                    this.B.f0(a.b.getResources().getDrawable(2131232789).mutate());
                }
                if (tk9Var == null || (qhbVar = tk9Var.Y) == null) {
                    qhbVar = new qhb(1, hwa.o() == 2 ? 18 : 8);
                }
                this.Y = qhbVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.c0(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", av3.f(tL_availableReaction.static_icon, j6c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new rm(i(), i, d.g);
            }
        }
        this.E.d(cm.M(26.0f), cm.M(100.0f));
        this.E.e = wk9.W;
        if (z) {
            String J1 = ep7.s1(i).J1(reaction);
            this.u = J1;
            this.t = !TextUtils.isEmpty(J1);
        }
        boolean z2 = this.t;
        jo joVar3 = this.F;
        if (z2) {
            joVar3.t(m14.m(this.u, joVar3.a.getFontMetricsInt(), false, null, 0), !on6.a0, true);
            boolean z3 = this instanceof dda;
            z13 z13Var2 = this.E;
            if (z3) {
                z13Var2.c(this.v, false);
            } else {
                z13Var2.c(0, false);
            }
        } else {
            if (joVar3 != null) {
                joVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        z13 z13Var3 = this.E;
        z13Var3.G = (byte) 2;
        z13Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        ce0 ce0Var = this.S;
        if (ce0Var != null) {
            ce0Var.e();
        }
        rm rmVar = this.C;
        if (rmVar != null) {
            rmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        ce0 ce0Var = this.S;
        if (ce0Var != null) {
            ce0Var.f();
        }
        rm rmVar = this.C;
        if (rmVar != null) {
            rmVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk9.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        qhb qhbVar = this.Y;
        if (qhbVar != null) {
            RectF rectF = qhbVar.c;
            if (fk6.e(8200) && fk6.e(131072)) {
                RectF rectF2 = cm.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-cm.M(4.0f), -cm.M(4.0f));
                qhbVar.g(rectF);
                boolean d = qhbVar.d();
                qhbVar.a(canvas, lq2.f(j(), lq2.o(this.I, 255), lq2.f(0.4f, this.L, lq2.o(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    qhbVar.a(canvas, this.J);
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
                wk9.h(rectF2, this.b0, this.c0);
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

    public xpa l() {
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
            Collections.sort(arrayList, wk9.a0);
            if (this.S == null) {
                ce0 ce0Var = new ce0(this.V, false);
                this.S = ce0Var;
                ce0Var.v = (short) 250;
                i83 i83Var = fe2.V;
                ce0Var.s = cm.M(20.0f);
                this.S.p = cm.M(100.0f);
                ce0 ce0Var2 = this.S;
                ce0Var2.o = this.A;
                ce0Var2.h(cm.M(22.0f));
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
        rm rmVar = this.C;
        if (rmVar == null || (imageReceiver = rmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            bi9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            gn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        rm rmVar = this.C;
        if (rmVar == null || (imageReceiver = rmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            bi9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            gn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = lq2.f(f, this.h, lq2.f(j(), this.J, this.L));
        int f2 = lq2.f(f, this.f, lq2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (cm.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = lq2.f(f, i2, i);
    }

    public void o() {
    }
}
