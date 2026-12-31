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
public abstract class n99 {
    public int A;
    public final ImageReceiver B;
    public final en C;
    public int D;
    public final ly2 E;
    public final wo F;
    public final wo G;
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
    public final wue W;
    public final a61 X;
    public final y2b Y;
    public final a79 Z;
    public final rqc a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public en f0;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final boolean l;
    public boolean m;
    public final String n;
    public boolean o;
    public boolean p;
    public final qqc q;
    public final p99 r;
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

    public n99(n99 n99Var, int i, View view, rqc rqcVar, boolean z, wue wueVar) {
        y2b y2bVar;
        a79 a79Var;
        yo yoVar = new yo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new a61(view);
        this.W = wueVar;
        this.R = z;
        if (n99Var != null) {
            this.E = n99Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new ly2(null, view, false);
        }
        if (this.F == null) {
            wo woVar = new wo(true, true, true);
            this.F = woVar;
            woVar.L = true;
            woVar.n(0.4f, 320L, t43.h);
            woVar.w(pm.M(13.0f));
            woVar.setCallback(yoVar);
            woVar.x(pm.o());
            woVar.N = pm.q.x;
        }
        if (this.G == null) {
            wo woVar2 = new wo(false, false, false, true, false);
            this.G = woVar2;
            woVar2.w(pm.M(12.0f));
            woVar2.setCallback(yoVar);
            woVar2.x(pm.o());
            woVar2.N = pm.q.x;
            woVar2.B = 0.35f;
        }
        this.a = rqcVar;
        qqc qqcVar = rqcVar.reaction;
        this.q = qqcVar;
        p99 e = p99.e(qqcVar);
        this.r = e;
        int i2 = rqcVar.count;
        this.v = i2;
        this.o = rqcVar.chosen;
        this.i = i2;
        this.j = rqcVar.chosen_order;
        if (qqcVar instanceof xqc) {
            this.n = "stars";
        } else if (qqcVar instanceof vqc) {
            this.n = ((vqc) qqcVar).emoticon;
        } else if (qqcVar instanceof uqc) {
            this.n = Long.toString(((uqc) qqcVar).document_id);
        } else {
            tk4.h("unsupported");
            throw null;
        }
        this.B.n0(view);
        this.P = rqcVar.chosen;
        ly2 ly2Var = this.E;
        ly2Var.E = false;
        ly2Var.a = true;
        if (qqcVar != null) {
            if (e.a) {
                this.l = true;
                if (a3i.e(8200)) {
                    if (n99Var != null && (a79Var = n99Var.Z) != null) {
                        this.Z = a79Var;
                    } else {
                        a79Var = new a79(2131624230, pm.M(40.0f), pm.M(40.0f));
                        this.Z = a79Var;
                    }
                    this.B.e0(a79Var);
                } else {
                    this.B.e0(a.b.getResources().getDrawable(2131232790).mutate());
                }
                if (n99Var == null || (y2bVar = n99Var.Y) == null) {
                    y2bVar = new y2b(1, oia.o() == 2 ? 18 : 8);
                }
                this.Y = y2bVar;
            } else if (e.f != null) {
                blb blbVar = (blb) cw6.e0(i).r.get(e.f);
                if (blbVar != null) {
                    this.B.b0(tq5.c(blbVar.center_icon), "40_40_lastreactframe", lr3.f(blbVar.static_icon, ave.U6, 1.0f, null), "webp", blbVar, 1);
                }
            } else if (e.g != 0) {
                this.C = new en(i(), i, e.g);
            }
        }
        this.E.d(pm.M(26.0f), pm.M(100.0f));
        this.E.e = q99.W;
        if (z) {
            String N1 = gg7.w1(i).N1(qqcVar);
            this.u = N1;
            this.t = !TextUtils.isEmpty(N1);
        }
        boolean z2 = this.t;
        wo woVar3 = this.F;
        if (z2) {
            woVar3.t(wx3.m(this.u, woVar3.a.getFontMetricsInt(), false, null, 0), !rf6.a0, true);
            boolean z3 = this instanceof l0a;
            ly2 ly2Var2 = this.E;
            if (z3) {
                ly2Var2.c(this.v, false);
            } else {
                ly2Var2.c(0, false);
            }
        } else {
            if (woVar3 != null) {
                woVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        ly2 ly2Var3 = this.E;
        ly2Var3.G = (byte) 2;
        ly2Var3.y = 3;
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
        en enVar = this.C;
        if (enVar != null) {
            enVar.b(this.V);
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
        en enVar = this.C;
        if (enVar != null) {
            enVar.o(this.V);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n99.d(android.graphics.Canvas, float, float, float, float, boolean, boolean, float):void");
    }

    public boolean e() {
        int i = this.v;
        if ((i != 0 && (!this.R || this.t || i != 1)) || this.E.k != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        y2b y2bVar = this.Y;
        if (y2bVar != null) {
            RectF rectF = y2bVar.c;
            if (a3i.e(8200) && a3i.e(131072)) {
                RectF rectF2 = pm.P;
                rectF2.set(f, f2, this.z + f, this.A + f2);
                float f3 = this.A / 2.0f;
                rectF.set(rectF2);
                rectF.inset(-pm.M(4.0f), -pm.M(4.0f));
                y2bVar.g(rectF);
                boolean d = y2bVar.d();
                y2bVar.a(canvas, en2.f(j(), en2.p(this.I, 255), en2.f(0.4f, this.L, en2.p(this.I, 255))));
                if (this.P) {
                    this.c0.rewind();
                    this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.c0);
                    y2bVar.a(canvas, this.J);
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
                q99.h(rectF2, this.b0, this.c0);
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

    public qca l() {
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
            Collections.sort(arrayList, q99.a0);
            if (this.S == null) {
                ce0 ce0Var = new ce0(this.V, false);
                this.S = ce0Var;
                ce0Var.v = (short) 250;
                t43 t43Var = jb2.V;
                ce0Var.s = pm.M(20.0f);
                this.S.p = pm.M(100.0f);
                ce0 ce0Var2 = this.S;
                ce0Var2.o = this.A;
                ce0Var2.h(pm.M(22.0f));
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
        en enVar = this.C;
        if (enVar == null || (imageReceiver = enVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            a79 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            tn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        en enVar = this.C;
        if (enVar == null || (imageReceiver = enVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            a79 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            tn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        int i;
        this.M = en2.f(f, this.h, en2.f(j(), this.J, this.L));
        int f2 = en2.f(f, this.f, en2.f(j(), this.I, this.K));
        this.N = f2;
        int i2 = this.g;
        if (pm.B(f2) > 0.8f) {
            i = 0;
        } else {
            i = 1526726655;
        }
        this.O = en2.f(f, i2, i);
    }

    public void o() {
    }
}
