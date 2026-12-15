package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class p9a extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = bf6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final q9a U;

    public p9a(q9a q9aVar) {
        this.U = q9aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p9a.a(android.graphics.Canvas, long, int, int, float):void");
    }

    @Override
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                x9a x9aVar = (x9a) arrayList.get(i);
                if (!x9aVar.b) {
                    if (x9aVar.a) {
                        x9aVar.F.setBounds(x9aVar.G);
                        x9aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = x9aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, x9aVar.f[this.L]);
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        float f2;
        int i;
        Drawable drawable;
        int i2;
        paa paaVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                x9a x9aVar = (x9a) this.P.get(i4);
                if (!x9aVar.b) {
                    float scaleX = x9aVar.getScaleX();
                    int i5 = paaVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = x9aVar.O;
                    if (f4 != 0.0f || (x9aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = x9aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (paaVar.R1 > 0 && SystemClock.elapsedRealtime() - paaVar.R1 < paaVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && paaVar.P1 >= 0 && paaVar.Q1 >= 0 && paaVar.R1 > 0) {
                        int T = RecyclerView.T(x9aVar);
                        int i6 = paaVar.P1;
                        int i7 = T - i6;
                        int i8 = paaVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = q4f.a(((float) (SystemClock.elapsedRealtime() - paaVar.R1)) / ((float) paaVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = bm.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= x9aVar.getAlpha();
                    }
                    Rect rect = bm.Q;
                    rect.set(x9aVar.getPaddingLeft() + ((int) x9aVar.getX()), x9aVar.getPaddingTop(), (x9aVar.getWidth() + ((int) x9aVar.getX())) - x9aVar.getPaddingRight(), x9aVar.getHeight() - x9aVar.getPaddingBottom());
                    if (!paaVar.y1 && i == 0) {
                        rect.offset(i3, (int) x9aVar.getTranslationY());
                    }
                    if (x9aVar.a) {
                        drawable = paaVar.getPremiumStar();
                        int i9 = paaVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!x9aVar.s && !x9aVar.R) {
                        if ((x9aVar.e != null || paaVar.a0 == 13) && !x9aVar.b && (drawable = x9aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = x9aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = paaVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = x9aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    x9aVar.P = f8;
                    x9aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, x9aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = x9aVar.T;
                        if (f9 > 1.0f && (i2 = paaVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f9);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = paaVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            x9aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, x9aVar, f3);
                        canvas.restore();
                    }
                }
                i4++;
                i3 = 0;
            }
            canvas.restore();
        }
    }

    @Override
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                xt5 xt5Var = ((x9a) arrayList.get(i)).f[this.L];
                if (xt5Var != null) {
                    xt5Var.c();
                }
                i++;
            } else {
                this.U.n3.i0.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p9a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, x9a x9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((x9aVar.s || x9aVar.R) && x9aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = x9aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), x9aVar.h.x());
            x9aVar.h.setAlpha(f);
            x9aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
