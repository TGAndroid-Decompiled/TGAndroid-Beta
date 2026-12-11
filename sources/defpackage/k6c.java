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
public final class k6c {
    public final int a;
    public final View b;
    public final ewb c;
    public final boolean d;
    public ysb e;
    public final ImageReceiver g;
    public pm h;
    public yr4 i;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public final Paint o;
    private final Path p;
    public final RectF q;
    public final e61 r;
    public Runnable s;
    public long t;
    public final zc0 f = new zc0((ewb) null);
    private final Path j = new Path();

    public k6c(int i, View view, ewb ewbVar, boolean z) {
        Paint paint = new Paint(1);
        this.o = paint;
        Path path = new Path();
        this.p = path;
        this.q = new RectF();
        this.a = i;
        this.b = view;
        this.c = ewbVar;
        this.d = z;
        this.r = new e61(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-am.M(1.75f), -am.M(4.0f));
        path.lineTo(am.M(1.75f), 0.0f);
        path.lineTo(-am.M(1.75f), am.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        pm pmVar = this.h;
        if (pmVar != null) {
            pmVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        pm pmVar = this.h;
        if (pmVar != null) {
            pmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        ysb ysbVar = this.e;
        if (ysbVar != null) {
            ysbVar.p = i - am.M(144.66f);
            float j = this.e.j() + am.M(48.66f);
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
                RectF rectF = am.P;
                rectF.set(f8, am.M(4.5f), f8 + j, am.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, am.M(12.0f), am.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - am.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = am.P;
                        rectF2.set(M - am.M(3.66f), am.M(15.5f), M, am.M(17.5f));
                        this.j.addRoundRect(rectF2, am.M(1.0f), am.M(1.0f), Path.Direction.CW);
                        M -= am.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = am.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = am.P;
                        rectF3.set(f9, am.M(15.5f), am.M(3.66f) + f9, am.M(17.5f));
                        this.j.addRoundRect(rectF3, am.M(1.0f), am.M(1.0f), Path.Direction.CW);
                        M2 = am.M(8.33f);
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
            ewb ewbVar = this.c;
            Paint V0 = jwb.V0("paintChatActionBackground", ewbVar);
            int alpha = V0.getAlpha();
            V0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, V0);
            V0.setAlpha(alpha);
            if (ewbVar != null ? ewbVar.h() : jwb.d1()) {
                Paint V02 = jwb.V0("paintChatActionBackgroundDarken", ewbVar);
                int alpha2 = V02.getAlpha();
                V02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, V02);
                V02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - am.M(4.0f), f2 - am.M(4.0f), am.M(4.0f) + f14, am.M(32.0f) + f2);
            if (z) {
                pm pmVar = this.h;
                if (pmVar != null) {
                    pmVar.setBounds((int) (am.M(2.66f) + f13), (int) (am.M(6.5f) + f2), (int) (am.M(22.66f) + f13), (int) (am.M(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    yr4 yr4Var = this.i;
                    if (yr4Var != null) {
                        yr4Var.a(jwb.w0(jwb.v8, ewbVar));
                    }
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(am.M(2.66f) + f13, am.M(6.5f) + f2, am.M(20.0f), am.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (jwb.i1(ewbVar)) {
                    i2 = jwb.za;
                } else {
                    i2 = jwb.Zc;
                }
                int w0 = jwb.w0(i2, ewbVar);
                this.e.c(f13 + am.M(27.66f), am.M(16.5f) + f2, f4, w0, canvas);
                canvas.save();
                canvas.translate(f14 - am.M(11.25f), am.M(16.5f) + f2);
                int r1 = jwb.r1(0.75f * f4, w0);
                Paint paint = this.o;
                paint.setColor(r1);
                paint.setStrokeWidth(am.M(1.66f));
                canvas.drawPath(this.p, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(ca7 ca7Var) {
        pm pmVar = this.h;
        View view = this.b;
        ysb ysbVar = null;
        if (pmVar != null) {
            pmVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (ca7Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = ve2.p0(li7.s1(i).M0(Long.valueOf(-ca7.B0(ca7Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(am.M(10.0f));
                long v1 = ca7.v1(ca7Var.k);
                TLObject b2 = li7.s1(i).b2(v1);
                this.t = v1;
                if (b2 == null) {
                    this.e = null;
                    return false;
                }
                zc0 zc0Var = this.f;
                zc0Var.k(b2);
                imageReceiver.U(b2, zc0Var, null);
                ysbVar = new ysb(fi3.l(b2), 14.0f, am.o());
                this.e = ysbVar;
            } else {
                imageReceiver.q0(0);
                long Z1 = ca7Var.Z1();
                this.t = Z1;
                TLRPC.TL_forumTopic f = li7.s1(i).j4.f(-ca7.B0(ca7Var.k), Z1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Z1 == 1) {
                    yr4 d = zr4.d(view.getContext(), 0.75f, jwb.w0(jwb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new pm(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(zr4.f(f));
                }
                ysbVar = new ysb(f.title, 14.0f, am.o());
                this.e = ysbVar;
            }
        }
        if (ysbVar == null) {
            return false;
        }
        return true;
    }
}
