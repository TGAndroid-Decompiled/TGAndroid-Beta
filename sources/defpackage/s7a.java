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
public final class s7a extends mt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = wc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final t7a U;

    public s7a(t7a t7aVar) {
        this.U = t7aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7a.a(android.graphics.Canvas, long, int, int, float):void");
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
                a8a a8aVar = (a8a) arrayList.get(i);
                if (!a8aVar.b) {
                    if (a8aVar.a) {
                        a8aVar.F.setBounds(a8aVar.G);
                        a8aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = a8aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, a8aVar.f[this.L]);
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
        r8a r8aVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                a8a a8aVar = (a8a) this.P.get(i4);
                if (!a8aVar.b) {
                    float scaleX = a8aVar.getScaleX();
                    int i5 = r8aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = a8aVar.O;
                    if (f4 != 0.0f || (a8aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = a8aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (r8aVar.R1 > 0 && SystemClock.elapsedRealtime() - r8aVar.R1 < r8aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && r8aVar.P1 >= 0 && r8aVar.Q1 >= 0 && r8aVar.R1 > 0) {
                        int S = RecyclerView.S(a8aVar);
                        int i6 = r8aVar.P1;
                        int i7 = S - i6;
                        int i8 = r8aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = t1f.a(((float) (SystemClock.elapsedRealtime() - r8aVar.R1)) / ((float) r8aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = ul.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(ul.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= a8aVar.getAlpha();
                    }
                    Rect rect = ul.Q;
                    rect.set(a8aVar.getPaddingLeft() + ((int) a8aVar.getX()), a8aVar.getPaddingTop(), (a8aVar.getWidth() + ((int) a8aVar.getX())) - a8aVar.getPaddingRight(), a8aVar.getHeight() - a8aVar.getPaddingBottom());
                    if (!r8aVar.y1 && i == 0) {
                        rect.offset(i3, (int) a8aVar.getTranslationY());
                    }
                    if (a8aVar.a) {
                        drawable = r8aVar.getPremiumStar();
                        int i9 = r8aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!a8aVar.s && !a8aVar.R) {
                        if ((a8aVar.e != null || r8aVar.a0 == 13) && !a8aVar.b && (drawable = a8aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = a8aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = r8aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = a8aVar.F;
                        if (drawable2 instanceof jm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    a8aVar.P = f8;
                    a8aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, a8aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = a8aVar.T;
                        if (f9 > 1.0f && (i2 = r8aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float T1 = ul.T1(1.0f, 0.85f, f9);
                            canvas.scale(T1, T1, rect.centerX(), rect.centerY());
                        }
                        int i10 = r8aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            a8aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, a8aVar, f3);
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
                ur5 ur5Var = ((a8a) arrayList.get(i)).f[this.L];
                if (ur5Var != null) {
                    ur5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s7a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, a8a a8aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((a8aVar.s || a8aVar.R) && a8aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = a8aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), a8aVar.h.x());
            a8aVar.h.setAlpha(f);
            a8aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
