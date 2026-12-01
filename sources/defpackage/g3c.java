package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g3c {
    public final int a;
    public final View b;
    public final ysb c;
    public final boolean d;
    public spb e;
    public final ImageReceiver g;
    public vl h;
    public qq4 i;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public final Paint o;
    private final Path p;
    public final RectF q;
    public final h51 r;
    public Runnable s;
    public long t;
    public final bc0 f = new bc0((ysb) null);
    private final Path j = new Path();

    public g3c(int i, View view, ysb ysbVar, boolean z) {
        Paint paint = new Paint(1);
        this.o = paint;
        Path path = new Path();
        this.p = path;
        this.q = new RectF();
        this.a = i;
        this.b = view;
        this.c = ysbVar;
        this.d = z;
        this.r = new h51(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-gl.M(1.75f), -gl.M(4.0f));
        path.lineTo(gl.M(1.75f), 0.0f);
        path.lineTo(-gl.M(1.75f), gl.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        vl vlVar = this.h;
        if (vlVar != null) {
            vlVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        vl vlVar = this.h;
        if (vlVar != null) {
            vlVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        spb spbVar = this.e;
        if (spbVar != null) {
            spbVar.p = i - gl.M(144.66f);
            float j = this.e.j() + gl.M(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i3 = this.l;
            int i4 = (int) j;
            boolean z2 = this.d;
            if (i3 == i4 && this.k == i && this.n == z && this.m == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.j.rewind();
                RectF rectF = gl.P;
                rectF.set(f8, gl.M(4.5f), f8 + j, gl.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - gl.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = gl.P;
                        rectF2.set(M - gl.M(3.66f), gl.M(15.5f), M, gl.M(17.5f));
                        this.j.addRoundRect(rectF2, gl.M(1.0f), gl.M(1.0f), Path.Direction.CW);
                        M -= gl.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = gl.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = gl.P;
                        rectF3.set(f9, gl.M(15.5f), gl.M(3.66f) + f9, gl.M(17.5f));
                        this.j.addRoundRect(rectF3, gl.M(1.0f), gl.M(1.0f), Path.Direction.CW);
                        M2 = gl.M(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.l = i4;
                this.k = i;
                this.m = z2;
                this.n = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            ysb ysbVar = this.c;
            Paint U0 = ctb.U0("paintChatActionBackground", ysbVar);
            int alpha = U0.getAlpha();
            U0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, U0);
            U0.setAlpha(alpha);
            if (ysbVar != null ? ysbVar.h() : ctb.b1()) {
                Paint U02 = ctb.U0("paintChatActionBackgroundDarken", ysbVar);
                int alpha2 = U02.getAlpha();
                U02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, U02);
                U02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - gl.M(4.0f), f2 - gl.M(4.0f), gl.M(4.0f) + f14, gl.M(32.0f) + f2);
            if (z) {
                vl vlVar = this.h;
                if (vlVar != null) {
                    vlVar.setBounds((int) (gl.M(2.66f) + f13), (int) (gl.M(6.5f) + f2), (int) (gl.M(22.66f) + f13), (int) (gl.M(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    qq4 qq4Var = this.i;
                    if (qq4Var != null) {
                        qq4Var.a(ctb.v0(ctb.v8, ysbVar));
                    }
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(gl.M(2.66f) + f13, gl.M(6.5f) + f2, gl.M(20.0f), gl.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (ctb.g1(ysbVar)) {
                    i2 = ctb.za;
                } else {
                    i2 = ctb.Zc;
                }
                int v0 = ctb.v0(i2, ysbVar);
                this.e.c(f13 + gl.M(27.66f), gl.M(16.5f) + f2, f4, v0, canvas);
                canvas.save();
                canvas.translate(f14 - gl.M(11.25f), gl.M(16.5f) + f2);
                int p1 = ctb.p1(0.75f * f4, v0);
                Paint paint = this.o;
                paint.setColor(p1);
                paint.setStrokeWidth(gl.M(1.66f));
                canvas.drawPath(this.p, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g3c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(a87 a87Var) {
        vl vlVar = this.h;
        View view = this.b;
        spb spbVar = null;
        if (vlVar != null) {
            vlVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (a87Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = ae2.p0(fg7.s1(i).M0(Long.valueOf(-a87.B0(a87Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(gl.M(10.0f));
                long u1 = a87.u1(a87Var.k);
                TLObject b2 = fg7.s1(i).b2(u1);
                this.t = u1;
                if (b2 == null) {
                    this.e = null;
                    return false;
                }
                bc0 bc0Var = this.f;
                bc0Var.k(b2);
                imageReceiver.U(b2, bc0Var, null);
                spbVar = new spb(bh3.l(b2), 14.0f, gl.o());
                this.e = spbVar;
            } else {
                imageReceiver.q0(0);
                long Y1 = a87Var.Y1();
                this.t = Y1;
                TLRPC.TL_forumTopic f = fg7.s1(i).h4.f(-a87.B0(a87Var.k), Y1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Y1 == 1) {
                    qq4 d = rq4.d(view.getContext(), 0.75f, ctb.v0(ctb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new vl(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(rq4.f(f));
                }
                spbVar = new spb(f.title, 14.0f, gl.o());
                this.e = spbVar;
            }
        }
        if (spbVar == null) {
            return false;
        }
        return true;
    }
}
