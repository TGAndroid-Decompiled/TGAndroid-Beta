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
public final class bjc {
    public final int a;
    public final View b;
    public final h8c c;
    public final ora d;
    public final boolean e;
    public z4c f;
    public final ImageReceiver h;
    public rn i;
    public ox4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final v71 s;
    public Runnable t;
    public long u;
    public final le0 g = new le0((h8c) null);
    private final Path k = new Path();

    public bjc(int i, View view, h8c h8cVar, ora oraVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = h8cVar;
        this.d = oraVar;
        this.e = z;
        this.s = new v71(view);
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
        z4c z4cVar = this.f;
        if (z4cVar != null) {
            z4cVar.p = i - cn.M(144.66f);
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
                h8c h8cVar = this.c;
                if (rnVar != null) {
                    rnVar.setBounds((int) (cn.M(2.66f) + f13), (int) (cn.M(6.5f) + f2), (int) (cn.M(22.66f) + f13), (int) (cn.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    ox4 ox4Var = this.j;
                    if (ox4Var != null) {
                        ox4Var.a(l8c.u0(l8c.p8, h8cVar));
                    }
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.h0(cn.M(2.66f) + f13, cn.M(6.5f) + f2, cn.M(20.0f), cn.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas);
                }
                if (l8c.h1(h8cVar)) {
                    i2 = l8c.ta;
                } else {
                    i2 = l8c.Tc;
                }
                int u0 = l8c.u0(i2, h8cVar);
                this.f.c(f13 + cn.M(27.66f), cn.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - cn.M(11.25f), cn.M(16.5f) + f2);
                int q1 = l8c.q1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(q1);
                paint.setStrokeWidth(cn.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjc.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(fi7 fi7Var) {
        rn rnVar = this.i;
        View view = this.b;
        z4c z4cVar = null;
        if (rnVar != null) {
            rnVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (fi7Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = hh2.p0(pq7.v1(i).N0(Long.valueOf(-fi7.E0(fi7Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.p0(cn.M(10.0f));
                long y1 = fi7.y1(fi7Var.k);
                TLObject e2 = pq7.v1(i).e2(y1);
                this.u = y1;
                if (e2 == null) {
                    this.f = null;
                    return false;
                }
                le0 le0Var = this.g;
                le0Var.k(e2);
                imageReceiver.T(e2, le0Var, null);
                z4cVar = new z4c(km3.l(e2), 14.0f, cn.o());
                this.f = z4cVar;
            } else {
                imageReceiver.p0(0);
                long f2 = fi7Var.f2();
                this.u = f2;
                TLRPC.TL_forumTopic g = pq7.v1(i).m4.g(-fi7.E0(fi7Var.k), f2);
                if (g == null) {
                    this.f = null;
                    return false;
                }
                if (f2 == 1) {
                    ox4 c = px4.c(view.getContext(), 0.75f, l8c.u0(l8c.p8, this.c), false);
                    this.j = c;
                    imageReceiver.f0(c);
                } else if (g.icon_emoji_id != 0) {
                    this.i = new rn(0, i, g.icon_emoji_id);
                    imageReceiver.J();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.f0(px4.e(g));
                }
                z4cVar = new z4c(g.title, 14.0f, cn.o());
                this.f = z4cVar;
            }
        }
        if (z4cVar == null) {
            return false;
        }
        return true;
    }
}
