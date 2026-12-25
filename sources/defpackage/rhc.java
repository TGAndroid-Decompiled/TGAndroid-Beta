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
public final class rhc {
    public final int a;
    public final View b;
    public final z6c c;
    public final oqa d;
    public final boolean e;
    public t3c f;
    public final ImageReceiver h;
    public rn i;
    public mx4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final t71 s;
    public Runnable t;
    public long u;
    public final le0 g = new le0((z6c) null);
    private final Path k = new Path();

    public rhc(int i, View view, z6c z6cVar, oqa oqaVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = z6cVar;
        this.d = oqaVar;
        this.e = z;
        this.s = new t71(view);
        this.h = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-cn.M(1.75f), -cn.M(4.0f));
        path.lineTo(cn.M(1.75f), 0.0f);
        path.lineTo(-cn.M(1.75f), cn.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.h.H();
        rn rnVar = this.i;
        if (rnVar != null) {
            rnVar.b(this.b);
        }
    }

    public final void b() {
        this.h.J();
        rn rnVar = this.i;
        if (rnVar != null) {
            rnVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        t3c t3cVar = this.f;
        if (t3cVar != null) {
            t3cVar.p = i - cn.M(144.66f);
            float j = this.f.j() + cn.M(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i3 = this.m;
            int i4 = (int) j;
            boolean z2 = this.e;
            if (i3 == i4 && this.l == i && this.o == z && this.n == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.k.rewind();
                RectF rectF = cn.P;
                rectF.set(f8, cn.M(4.5f), f8 + j, cn.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.k.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - cn.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = cn.P;
                        rectF2.set(M - cn.M(3.66f), cn.M(15.5f), M, cn.M(17.5f));
                        this.k.addRoundRect(rectF2, cn.M(1.0f), cn.M(1.0f), Path.Direction.CW);
                        M -= cn.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = cn.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = cn.P;
                        rectF3.set(f9, cn.M(15.5f), cn.M(3.66f) + f9, cn.M(17.5f));
                        this.k.addRoundRect(rectF3, cn.M(1.0f), cn.M(1.0f), Path.Direction.CW);
                        M2 = cn.M(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.m = i4;
                this.l = i;
                this.n = z2;
                this.o = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            canvas.drawPath(this.k, this.d.b(f4 * f3, 1));
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.r.set(f13 - cn.M(4.0f), f2 - cn.M(4.0f), cn.M(4.0f) + f14, cn.M(32.0f) + f2);
            if (z) {
                rn rnVar = this.i;
                z6c z6cVar = this.c;
                if (rnVar != null) {
                    rnVar.setBounds((int) (cn.M(2.66f) + f13), (int) (cn.M(6.5f) + f2), (int) (cn.M(22.66f) + f13), (int) (cn.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    mx4 mx4Var = this.j;
                    if (mx4Var != null) {
                        mx4Var.a(d7c.u0(d7c.p8, z6cVar));
                    }
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.h0(cn.M(2.66f) + f13, cn.M(6.5f) + f2, cn.M(20.0f), cn.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas);
                }
                if (d7c.h1(z6cVar)) {
                    i2 = d7c.ta;
                } else {
                    i2 = d7c.Tc;
                }
                int u0 = d7c.u0(i2, z6cVar);
                this.f.c(f13 + cn.M(27.66f), cn.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - cn.M(11.25f), cn.M(16.5f) + f2);
                int q1 = d7c.q1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(q1);
                paint.setStrokeWidth(cn.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rhc.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(qh7 qh7Var) {
        rn rnVar = this.i;
        View view = this.b;
        t3c t3cVar = null;
        if (rnVar != null) {
            rnVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (qh7Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = fh2.p0(cq7.w1(i).O0(Long.valueOf(-qh7.E0(qh7Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.p0(cn.M(10.0f));
                long y1 = qh7.y1(qh7Var.k);
                TLObject f2 = cq7.w1(i).f2(y1);
                this.u = y1;
                if (f2 == null) {
                    this.f = null;
                    return false;
                }
                le0 le0Var = this.g;
                le0Var.k(f2);
                imageReceiver.T(f2, le0Var, null);
                t3cVar = new t3c(im3.l(f2), 14.0f, cn.o());
                this.f = t3cVar;
            } else {
                imageReceiver.p0(0);
                long f22 = qh7Var.f2();
                this.u = f22;
                TLRPC.TL_forumTopic g = cq7.w1(i).m4.g(-qh7.E0(qh7Var.k), f22);
                if (g == null) {
                    this.f = null;
                    return false;
                }
                if (f22 == 1) {
                    mx4 c = nx4.c(view.getContext(), 0.75f, d7c.u0(d7c.p8, this.c), false);
                    this.j = c;
                    imageReceiver.f0(c);
                } else if (g.icon_emoji_id != 0) {
                    this.i = new rn(0, i, g.icon_emoji_id);
                    imageReceiver.J();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.f0(nx4.e(g));
                }
                t3cVar = new t3c(g.title, 14.0f, cn.o());
                this.f = t3cVar;
            }
        }
        if (t3cVar == null) {
            return false;
        }
        return true;
    }
}
