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
public final class b4c {
    public final int a;
    public final View b;
    public final stb c;
    public final boolean d;
    public nqb e;
    public final ImageReceiver g;
    public dm h;
    public jr4 i;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public final Paint o;
    private final Path p;
    public final RectF q;
    public final t51 r;
    public Runnable s;
    public long t;
    public final oc0 f = new oc0((stb) null);
    private final Path j = new Path();

    public b4c(int i, View view, stb stbVar, boolean z) {
        Paint paint = new Paint(1);
        this.o = paint;
        Path path = new Path();
        this.p = path;
        this.q = new RectF();
        this.a = i;
        this.b = view;
        this.c = stbVar;
        this.d = z;
        this.r = new t51(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-ol.M(1.75f), -ol.M(4.0f));
        path.lineTo(ol.M(1.75f), 0.0f);
        path.lineTo(-ol.M(1.75f), ol.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        dm dmVar = this.h;
        if (dmVar != null) {
            dmVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        dm dmVar = this.h;
        if (dmVar != null) {
            dmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        nqb nqbVar = this.e;
        if (nqbVar != null) {
            nqbVar.p = i - ol.M(144.66f);
            float j = this.e.j() + ol.M(48.66f);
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
                RectF rectF = ol.P;
                rectF.set(f8, ol.M(4.5f), f8 + j, ol.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - ol.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = ol.P;
                        rectF2.set(M - ol.M(3.66f), ol.M(15.5f), M, ol.M(17.5f));
                        this.j.addRoundRect(rectF2, ol.M(1.0f), ol.M(1.0f), Path.Direction.CW);
                        M -= ol.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = ol.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = ol.P;
                        rectF3.set(f9, ol.M(15.5f), ol.M(3.66f) + f9, ol.M(17.5f));
                        this.j.addRoundRect(rectF3, ol.M(1.0f), ol.M(1.0f), Path.Direction.CW);
                        M2 = ol.M(8.33f);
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
            stb stbVar = this.c;
            Paint U0 = xtb.U0("paintChatActionBackground", stbVar);
            int alpha = U0.getAlpha();
            U0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, U0);
            U0.setAlpha(alpha);
            if (stbVar != null ? stbVar.h() : xtb.b1()) {
                Paint U02 = xtb.U0("paintChatActionBackgroundDarken", stbVar);
                int alpha2 = U02.getAlpha();
                U02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, U02);
                U02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - ol.M(4.0f), f2 - ol.M(4.0f), ol.M(4.0f) + f14, ol.M(32.0f) + f2);
            if (z) {
                dm dmVar = this.h;
                if (dmVar != null) {
                    dmVar.setBounds((int) (ol.M(2.66f) + f13), (int) (ol.M(6.5f) + f2), (int) (ol.M(22.66f) + f13), (int) (ol.M(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    jr4 jr4Var = this.i;
                    if (jr4Var != null) {
                        jr4Var.a(xtb.v0(xtb.v8, stbVar));
                    }
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(ol.M(2.66f) + f13, ol.M(6.5f) + f2, ol.M(20.0f), ol.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (xtb.g1(stbVar)) {
                    i2 = xtb.za;
                } else {
                    i2 = xtb.Zc;
                }
                int v0 = xtb.v0(i2, stbVar);
                this.e.c(f13 + ol.M(27.66f), ol.M(16.5f) + f2, f4, v0, canvas);
                canvas.save();
                canvas.translate(f14 - ol.M(11.25f), ol.M(16.5f) + f2);
                int p1 = xtb.p1(0.75f * f4, v0);
                Paint paint = this.o;
                paint.setColor(p1);
                paint.setStrokeWidth(ol.M(1.66f));
                canvas.drawPath(this.p, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(t87 t87Var) {
        dm dmVar = this.h;
        View view = this.b;
        nqb nqbVar = null;
        if (dmVar != null) {
            dmVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (t87Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = ne2.p0(zg7.s1(i).M0(Long.valueOf(-t87.B0(t87Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(ol.M(10.0f));
                long u1 = t87.u1(t87Var.k);
                TLObject b2 = zg7.s1(i).b2(u1);
                this.t = u1;
                if (b2 == null) {
                    this.e = null;
                    return false;
                }
                oc0 oc0Var = this.f;
                oc0Var.k(b2);
                imageReceiver.U(b2, oc0Var, null);
                nqbVar = new nqb(uh3.l(b2), 14.0f, ol.o());
                this.e = nqbVar;
            } else {
                imageReceiver.q0(0);
                long Y1 = t87Var.Y1();
                this.t = Y1;
                TLRPC.TL_forumTopic f = zg7.s1(i).h4.f(-t87.B0(t87Var.k), Y1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Y1 == 1) {
                    jr4 d = kr4.d(view.getContext(), 0.75f, xtb.v0(xtb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new dm(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(kr4.f(f));
                }
                nqbVar = new nqb(f.title, 14.0f, ol.o());
                this.e = nqbVar;
            }
        }
        if (nqbVar == null) {
            return false;
        }
        return true;
    }
}
