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
public final class q6c {
    public final int a;
    public final View b;
    public final iwb c;
    public final boolean d;
    public dtb e;
    public final ImageReceiver g;
    public qm h;
    public as4 i;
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
    public final zc0 f = new zc0((iwb) null);
    private final Path j = new Path();

    public q6c(int i, View view, iwb iwbVar, boolean z) {
        Paint paint = new Paint(1);
        this.o = paint;
        Path path = new Path();
        this.p = path;
        this.q = new RectF();
        this.a = i;
        this.b = view;
        this.c = iwbVar;
        this.d = z;
        this.r = new e61(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-bm.M(1.75f), -bm.M(4.0f));
        path.lineTo(bm.M(1.75f), 0.0f);
        path.lineTo(-bm.M(1.75f), bm.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        qm qmVar = this.h;
        if (qmVar != null) {
            qmVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        qm qmVar = this.h;
        if (qmVar != null) {
            qmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        dtb dtbVar = this.e;
        if (dtbVar != null) {
            dtbVar.p = i - bm.M(144.66f);
            float j = this.e.j() + bm.M(48.66f);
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
                RectF rectF = bm.P;
                rectF.set(f8, bm.M(4.5f), f8 + j, bm.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - bm.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = bm.P;
                        rectF2.set(M - bm.M(3.66f), bm.M(15.5f), M, bm.M(17.5f));
                        this.j.addRoundRect(rectF2, bm.M(1.0f), bm.M(1.0f), Path.Direction.CW);
                        M -= bm.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = bm.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = bm.P;
                        rectF3.set(f9, bm.M(15.5f), bm.M(3.66f) + f9, bm.M(17.5f));
                        this.j.addRoundRect(rectF3, bm.M(1.0f), bm.M(1.0f), Path.Direction.CW);
                        M2 = bm.M(8.33f);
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
            iwb iwbVar = this.c;
            Paint V0 = nwb.V0("paintChatActionBackground", iwbVar);
            int alpha = V0.getAlpha();
            V0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, V0);
            V0.setAlpha(alpha);
            if (iwbVar != null ? iwbVar.h() : nwb.d1()) {
                Paint V02 = nwb.V0("paintChatActionBackgroundDarken", iwbVar);
                int alpha2 = V02.getAlpha();
                V02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, V02);
                V02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - bm.M(4.0f), f2 - bm.M(4.0f), bm.M(4.0f) + f14, bm.M(32.0f) + f2);
            if (z) {
                qm qmVar = this.h;
                if (qmVar != null) {
                    qmVar.setBounds((int) (bm.M(2.66f) + f13), (int) (bm.M(6.5f) + f2), (int) (bm.M(22.66f) + f13), (int) (bm.M(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    as4 as4Var = this.i;
                    if (as4Var != null) {
                        as4Var.a(nwb.w0(nwb.v8, iwbVar));
                    }
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(bm.M(2.66f) + f13, bm.M(6.5f) + f2, bm.M(20.0f), bm.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (nwb.i1(iwbVar)) {
                    i2 = nwb.za;
                } else {
                    i2 = nwb.Zc;
                }
                int w0 = nwb.w0(i2, iwbVar);
                this.e.c(f13 + bm.M(27.66f), bm.M(16.5f) + f2, f4, w0, canvas);
                canvas.save();
                canvas.translate(f14 - bm.M(11.25f), bm.M(16.5f) + f2);
                int r1 = nwb.r1(0.75f * f4, w0);
                Paint paint = this.o;
                paint.setColor(r1);
                paint.setStrokeWidth(bm.M(1.66f));
                canvas.drawPath(this.p, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(pa7 pa7Var) {
        qm qmVar = this.h;
        View view = this.b;
        dtb dtbVar = null;
        if (qmVar != null) {
            qmVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (pa7Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = we2.p0(xi7.s1(i).M0(Long.valueOf(-pa7.B0(pa7Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(bm.M(10.0f));
                long v1 = pa7.v1(pa7Var.k);
                TLObject b2 = xi7.s1(i).b2(v1);
                this.t = v1;
                if (b2 == null) {
                    this.e = null;
                    return false;
                }
                zc0 zc0Var = this.f;
                zc0Var.k(b2);
                imageReceiver.U(b2, zc0Var, null);
                dtbVar = new dtb(gi3.l(b2), 14.0f, bm.o());
                this.e = dtbVar;
            } else {
                imageReceiver.q0(0);
                long Z1 = pa7Var.Z1();
                this.t = Z1;
                TLRPC.TL_forumTopic f = xi7.s1(i).j4.f(-pa7.B0(pa7Var.k), Z1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Z1 == 1) {
                    as4 d = bs4.d(view.getContext(), 0.75f, nwb.w0(nwb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new qm(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(bs4.f(f));
                }
                dtbVar = new dtb(f.title, 14.0f, bm.o());
                this.e = dtbVar;
            }
        }
        if (dtbVar == null) {
            return false;
        }
        return true;
    }
}
