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
public final class m8c {
    public final int a;
    public final View b;
    public final ayb c;
    public final yha d;
    public final boolean e;
    public vub f;
    public final ImageReceiver h;
    public qm i;
    public os4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final e61 s;
    public Runnable t;
    public long u;
    public final ad0 g = new ad0((ayb) null);
    private final Path k = new Path();

    public m8c(int i, View view, ayb aybVar, yha yhaVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = aybVar;
        this.d = yhaVar;
        this.e = z;
        this.s = new e61(view);
        this.h = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-bm.M(1.75f), -bm.M(4.0f));
        path.lineTo(bm.M(1.75f), 0.0f);
        path.lineTo(-bm.M(1.75f), bm.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.h.I();
        qm qmVar = this.i;
        if (qmVar != null) {
            qmVar.b(this.b);
        }
    }

    public final void b() {
        this.h.K();
        qm qmVar = this.i;
        if (qmVar != null) {
            qmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        vub vubVar = this.f;
        if (vubVar != null) {
            vubVar.p = i - bm.M(144.66f);
            float j = this.f.j() + bm.M(48.66f);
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
                RectF rectF = bm.P;
                rectF.set(f8, bm.M(4.5f), f8 + j, bm.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.k.addRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), Path.Direction.CW);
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
                        this.k.addRoundRect(rectF2, bm.M(1.0f), bm.M(1.0f), Path.Direction.CW);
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
                        this.k.addRoundRect(rectF3, bm.M(1.0f), bm.M(1.0f), Path.Direction.CW);
                        M2 = bm.M(8.33f);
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
            this.r.set(f13 - bm.M(4.0f), f2 - bm.M(4.0f), bm.M(4.0f) + f14, bm.M(32.0f) + f2);
            if (z) {
                qm qmVar = this.i;
                ayb aybVar = this.c;
                if (qmVar != null) {
                    qmVar.setBounds((int) (bm.M(2.66f) + f13), (int) (bm.M(6.5f) + f2), (int) (bm.M(22.66f) + f13), (int) (bm.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    os4 os4Var = this.j;
                    if (os4Var != null) {
                        os4Var.a(eyb.u0(eyb.p8, aybVar));
                    }
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.i0(bm.M(2.66f) + f13, bm.M(6.5f) + f2, bm.M(20.0f), bm.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (eyb.g1(aybVar)) {
                    i2 = eyb.ta;
                } else {
                    i2 = eyb.Tc;
                }
                int u0 = eyb.u0(i2, aybVar);
                this.f.c(f13 + bm.M(27.66f), bm.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - bm.M(11.25f), bm.M(16.5f) + f2);
                int p1 = eyb.p1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(p1);
                paint.setStrokeWidth(bm.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(bb7 bb7Var) {
        qm qmVar = this.i;
        View view = this.b;
        vub vubVar = null;
        if (qmVar != null) {
            qmVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (bb7Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = bf2.p0(mj7.s1(i).M0(Long.valueOf(-bb7.B0(bb7Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.q0(bm.M(10.0f));
                long v1 = bb7.v1(bb7Var.k);
                TLObject b2 = mj7.s1(i).b2(v1);
                this.u = v1;
                if (b2 == null) {
                    this.f = null;
                    return false;
                }
                ad0 ad0Var = this.g;
                ad0Var.k(b2);
                imageReceiver.U(b2, ad0Var, null);
                vubVar = new vub(si3.l(b2), 14.0f, bm.o());
                this.f = vubVar;
            } else {
                imageReceiver.q0(0);
                long Z1 = bb7Var.Z1();
                this.u = Z1;
                TLRPC.TL_forumTopic f = mj7.s1(i).j4.f(-bb7.B0(bb7Var.k), Z1);
                if (f == null) {
                    this.f = null;
                    return false;
                }
                if (Z1 == 1) {
                    os4 c = ps4.c(view.getContext(), 0.75f, eyb.u0(eyb.p8, this.c), false);
                    this.j = c;
                    imageReceiver.g0(c);
                } else if (f.icon_emoji_id != 0) {
                    this.i = new qm(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(ps4.e(f));
                }
                vubVar = new vub(f.title, 14.0f, bm.o());
                this.f = vubVar;
            }
        }
        if (vubVar == null) {
            return false;
        }
        return true;
    }
}
