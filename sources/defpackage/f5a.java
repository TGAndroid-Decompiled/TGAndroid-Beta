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
public final class f5a extends ms3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = mb6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final g5a U;

    public f5a(g5a g5aVar) {
        this.U = g5aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f5a.a(android.graphics.Canvas, long, int, int, float):void");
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
                n5a n5aVar = (n5a) arrayList.get(i);
                if (!n5aVar.b) {
                    if (n5aVar.a) {
                        n5aVar.F.setBounds(n5aVar.G);
                        n5aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = n5aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, n5aVar.f[this.L]);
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
        e6a e6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                n5a n5aVar = (n5a) this.P.get(i4);
                if (!n5aVar.b) {
                    float scaleX = n5aVar.getScaleX();
                    int i5 = e6aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = n5aVar.O;
                    if (f4 != 0.0f || (n5aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = n5aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (e6aVar.R1 > 0 && SystemClock.elapsedRealtime() - e6aVar.R1 < e6aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && e6aVar.P1 >= 0 && e6aVar.Q1 >= 0 && e6aVar.R1 > 0) {
                        int S = RecyclerView.S(n5aVar);
                        int i6 = e6aVar.P1;
                        int i7 = S - i6;
                        int i8 = e6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = xye.a(((float) (SystemClock.elapsedRealtime() - e6aVar.R1)) / ((float) e6aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = gl.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(gl.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= n5aVar.getAlpha();
                    }
                    Rect rect = gl.Q;
                    rect.set(n5aVar.getPaddingLeft() + ((int) n5aVar.getX()), n5aVar.getPaddingTop(), (n5aVar.getWidth() + ((int) n5aVar.getX())) - n5aVar.getPaddingRight(), n5aVar.getHeight() - n5aVar.getPaddingBottom());
                    if (!e6aVar.y1 && i == 0) {
                        rect.offset(i3, (int) n5aVar.getTranslationY());
                    }
                    if (n5aVar.a) {
                        drawable = e6aVar.getPremiumStar();
                        int i9 = e6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!n5aVar.s && !n5aVar.R) {
                        if ((n5aVar.e != null || e6aVar.a0 == 13) && !n5aVar.b && (drawable = n5aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = n5aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = e6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = n5aVar.F;
                        if (drawable2 instanceof vl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    n5aVar.P = f8;
                    n5aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, n5aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = n5aVar.T;
                        if (f9 > 1.0f && (i2 = e6aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float S1 = gl.S1(1.0f, 0.85f, f9);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = e6aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            n5aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, n5aVar, f3);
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
                kq5 kq5Var = ((n5a) arrayList.get(i)).f[this.L];
                if (kq5Var != null) {
                    kq5Var.c();
                }
                i++;
            } else {
                this.U.m3.i0.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f5a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, n5a n5aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((n5aVar.s || n5aVar.R) && n5aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = n5aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), n5aVar.h.x());
            n5aVar.h.setAlpha(f);
            n5aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
