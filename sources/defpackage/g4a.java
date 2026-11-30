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
public final class g4a extends sr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = oa6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final h4a U;

    public g4a(h4a h4aVar) {
        this.U = h4aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.a(android.graphics.Canvas, long, int, int, float):void");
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
                o4a o4aVar = (o4a) arrayList.get(i);
                if (!o4aVar.b) {
                    if (o4aVar.a) {
                        o4aVar.F.setBounds(o4aVar.G);
                        o4aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = o4aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, o4aVar.f[this.L]);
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
        f5a f5aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                o4a o4aVar = (o4a) this.P.get(i4);
                if (!o4aVar.b) {
                    float scaleX = o4aVar.getScaleX();
                    int i5 = f5aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = o4aVar.O;
                    if (f4 != 0.0f || (o4aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = o4aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (f5aVar.R1 > 0 && SystemClock.elapsedRealtime() - f5aVar.R1 < f5aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && f5aVar.P1 >= 0 && f5aVar.Q1 >= 0 && f5aVar.R1 > 0) {
                        int S = RecyclerView.S(o4aVar);
                        int i6 = f5aVar.P1;
                        int i7 = S - i6;
                        int i8 = f5aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = xxe.a(((float) (SystemClock.elapsedRealtime() - f5aVar.R1)) / ((float) f5aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = hl.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(hl.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= o4aVar.getAlpha();
                    }
                    Rect rect = hl.Q;
                    rect.set(o4aVar.getPaddingLeft() + ((int) o4aVar.getX()), o4aVar.getPaddingTop(), (o4aVar.getWidth() + ((int) o4aVar.getX())) - o4aVar.getPaddingRight(), o4aVar.getHeight() - o4aVar.getPaddingBottom());
                    if (!f5aVar.y1 && i == 0) {
                        rect.offset(i3, (int) o4aVar.getTranslationY());
                    }
                    if (o4aVar.a) {
                        drawable = f5aVar.getPremiumStar();
                        int i9 = f5aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!o4aVar.s && !o4aVar.R) {
                        if ((o4aVar.e != null || f5aVar.a0 == 13) && !o4aVar.b && (drawable = o4aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = o4aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = f5aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = o4aVar.F;
                        if (drawable2 instanceof wl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    o4aVar.P = f8;
                    o4aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, o4aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = o4aVar.T;
                        if (f9 > 1.0f && (i2 = f5aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float S1 = hl.S1(1.0f, 0.85f, f9);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = f5aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            o4aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, o4aVar, f3);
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
                op5 op5Var = ((o4a) arrayList.get(i)).f[this.L];
                if (op5Var != null) {
                    op5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g4a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, o4a o4aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((o4aVar.s || o4aVar.R) && o4aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = o4aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), o4aVar.h.x());
            o4aVar.h.setAlpha(f);
            o4aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
