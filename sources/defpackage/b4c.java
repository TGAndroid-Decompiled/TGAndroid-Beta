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
    public em h;
    public kr4 i;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public final Paint o;
    private final Path p;
    public final RectF q;
    public final u51 r;
    public Runnable s;
    public long t;
    public final pc0 f = new pc0((stb) null);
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
        this.r = new u51(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-pl.M(1.75f), -pl.M(4.0f));
        path.lineTo(pl.M(1.75f), 0.0f);
        path.lineTo(-pl.M(1.75f), pl.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        em emVar = this.h;
        if (emVar != null) {
            emVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        em emVar = this.h;
        if (emVar != null) {
            emVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        nqb nqbVar = this.e;
        if (nqbVar != null) {
            nqbVar.p = i - pl.M(144.66f);
            float j = this.e.j() + pl.M(48.66f);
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
                RectF rectF = pl.P;
                rectF.set(f8, pl.M(4.5f), f8 + j, pl.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - pl.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = pl.P;
                        rectF2.set(M - pl.M(3.66f), pl.M(15.5f), M, pl.M(17.5f));
                        this.j.addRoundRect(rectF2, pl.M(1.0f), pl.M(1.0f), Path.Direction.CW);
                        M -= pl.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = pl.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = pl.P;
                        rectF3.set(f9, pl.M(15.5f), pl.M(3.66f) + f9, pl.M(17.5f));
                        this.j.addRoundRect(rectF3, pl.M(1.0f), pl.M(1.0f), Path.Direction.CW);
                        M2 = pl.M(8.33f);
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
            Paint U0 = wtb.U0("paintChatActionBackground", stbVar);
            int alpha = U0.getAlpha();
            U0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, U0);
            U0.setAlpha(alpha);
            if (stbVar != null ? stbVar.h() : wtb.b1()) {
                Paint U02 = wtb.U0("paintChatActionBackgroundDarken", stbVar);
                int alpha2 = U02.getAlpha();
                U02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, U02);
                U02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - pl.M(4.0f), f2 - pl.M(4.0f), pl.M(4.0f) + f14, pl.M(32.0f) + f2);
            if (z) {
                em emVar = this.h;
                if (emVar != null) {
                    emVar.setBounds((int) (pl.M(2.66f) + f13), (int) (pl.M(6.5f) + f2), (int) (pl.M(22.66f) + f13), (int) (pl.M(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    kr4 kr4Var = this.i;
                    if (kr4Var != null) {
                        kr4Var.a(wtb.v0(wtb.v8, stbVar));
                    }
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(pl.M(2.66f) + f13, pl.M(6.5f) + f2, pl.M(20.0f), pl.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (wtb.g1(stbVar)) {
                    i2 = wtb.za;
                } else {
                    i2 = wtb.Zc;
                }
                int v0 = wtb.v0(i2, stbVar);
                this.e.c(f13 + pl.M(27.66f), pl.M(16.5f) + f2, f4, v0, canvas);
                canvas.save();
                canvas.translate(f14 - pl.M(11.25f), pl.M(16.5f) + f2);
                int p1 = wtb.p1(0.75f * f4, v0);
                Paint paint = this.o;
                paint.setColor(p1);
                paint.setStrokeWidth(pl.M(1.66f));
                canvas.drawPath(this.p, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(u87 u87Var) {
        em emVar = this.h;
        View view = this.b;
        nqb nqbVar = null;
        if (emVar != null) {
            emVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (u87Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = oe2.p0(ah7.s1(i).M0(Long.valueOf(-u87.B0(u87Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(pl.M(10.0f));
                long v1 = u87.v1(u87Var.k);
                TLObject b2 = ah7.s1(i).b2(v1);
                this.t = v1;
                if (b2 == null) {
                    this.e = null;
                    return false;
                }
                pc0 pc0Var = this.f;
                pc0Var.k(b2);
                imageReceiver.U(b2, pc0Var, null);
                nqbVar = new nqb(vh3.l(b2), 14.0f, pl.o());
                this.e = nqbVar;
            } else {
                imageReceiver.q0(0);
                long Z1 = u87Var.Z1();
                this.t = Z1;
                TLRPC.TL_forumTopic f = ah7.s1(i).j4.f(-u87.B0(u87Var.k), Z1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Z1 == 1) {
                    kr4 d = lr4.d(view.getContext(), 0.75f, wtb.v0(wtb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new em(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(lr4.f(f));
                }
                nqbVar = new nqb(f.title, 14.0f, pl.o());
                this.e = nqbVar;
            }
        }
        if (nqbVar == null) {
            return false;
        }
        return true;
    }
}
