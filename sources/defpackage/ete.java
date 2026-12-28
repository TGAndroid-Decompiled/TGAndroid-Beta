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
public final class ete {
    public final int a;
    public final View b;
    public final wie c;
    public final dha d;
    public final boolean e;
    public qfe f;
    public final ImageReceiver h;
    public cn i;
    public jt4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final l61 s;
    public Runnable t;
    public long u;
    public final sd0 g = new sd0((wie) null);
    private final Path k = new Path();

    public ete(int i, View view, wie wieVar, dha dhaVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = wieVar;
        this.d = dhaVar;
        this.e = z;
        this.s = new l61(view);
        this.h = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-nm.M(1.75f), -nm.M(4.0f));
        path.lineTo(nm.M(1.75f), 0.0f);
        path.lineTo(-nm.M(1.75f), nm.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.h.H();
        cn cnVar = this.i;
        if (cnVar != null) {
            cnVar.b(this.b);
        }
    }

    public final void b() {
        this.h.J();
        cn cnVar = this.i;
        if (cnVar != null) {
            cnVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        qfe qfeVar = this.f;
        if (qfeVar != null) {
            qfeVar.p = i - nm.M(144.66f);
            float j = this.f.j() + nm.M(48.66f);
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
                RectF rectF = nm.P;
                rectF.set(f8, nm.M(4.5f), f8 + j, nm.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.k.addRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - nm.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = nm.P;
                        rectF2.set(M - nm.M(3.66f), nm.M(15.5f), M, nm.M(17.5f));
                        this.k.addRoundRect(rectF2, nm.M(1.0f), nm.M(1.0f), Path.Direction.CW);
                        M -= nm.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = nm.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = nm.P;
                        rectF3.set(f9, nm.M(15.5f), nm.M(3.66f) + f9, nm.M(17.5f));
                        this.k.addRoundRect(rectF3, nm.M(1.0f), nm.M(1.0f), Path.Direction.CW);
                        M2 = nm.M(8.33f);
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
            this.r.set(f13 - nm.M(4.0f), f2 - nm.M(4.0f), nm.M(4.0f) + f14, nm.M(32.0f) + f2);
            if (z) {
                cn cnVar = this.i;
                wie wieVar = this.c;
                if (cnVar != null) {
                    cnVar.setBounds((int) (nm.M(2.66f) + f13), (int) (nm.M(6.5f) + f2), (int) (nm.M(22.66f) + f13), (int) (nm.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    jt4 jt4Var = this.j;
                    if (jt4Var != null) {
                        jt4Var.a(aje.u0(aje.p8, wieVar));
                    }
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.g0(nm.M(2.66f) + f13, nm.M(6.5f) + f2, nm.M(20.0f), nm.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas);
                }
                if (aje.h1(wieVar)) {
                    i2 = aje.ta;
                } else {
                    i2 = aje.Tc;
                }
                int u0 = aje.u0(i2, wieVar);
                this.f.c(f13 + nm.M(27.66f), nm.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - nm.M(11.25f), nm.M(16.5f) + f2);
                int q1 = aje.q1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(q1);
                paint.setStrokeWidth(nm.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ete.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(xa7 xa7Var) {
        cn cnVar = this.i;
        View view = this.b;
        qfe qfeVar = null;
        if (cnVar != null) {
            cnVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (xa7Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = pe2.p0(gj7.w1(i).O0(Long.valueOf(-xa7.E0(xa7Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.o0(nm.M(10.0f));
                long z1 = xa7.z1(xa7Var.k);
                TLObject f2 = gj7.w1(i).f2(z1);
                this.u = z1;
                if (f2 == null) {
                    this.f = null;
                    return false;
                }
                sd0 sd0Var = this.g;
                sd0Var.n(f2);
                imageReceiver.S(f2, sd0Var, null);
                qfeVar = new qfe(fj3.l(f2), 14.0f, nm.o());
                this.f = qfeVar;
            } else {
                imageReceiver.o0(0);
                long g2 = xa7Var.g2();
                this.u = g2;
                TLRPC.TL_forumTopic g = gj7.w1(i).m4.g(-xa7.E0(xa7Var.k), g2);
                if (g == null) {
                    this.f = null;
                    return false;
                }
                if (g2 == 1) {
                    jt4 c = kt4.c(view.getContext(), 0.75f, aje.u0(aje.p8, this.c), false);
                    this.j = c;
                    imageReceiver.e0(c);
                } else if (g.icon_emoji_id != 0) {
                    this.i = new cn(0, i, g.icon_emoji_id);
                    imageReceiver.J();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.e0(kt4.e(g));
                }
                qfeVar = new qfe(g.title, 14.0f, nm.o());
                this.f = qfeVar;
            }
        }
        if (qfeVar == null) {
            return false;
        }
        return true;
    }
}
