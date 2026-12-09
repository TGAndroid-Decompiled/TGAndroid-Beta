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
public final class m8a extends qt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = be6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final n8a U;

    public m8a(n8a n8aVar) {
        this.U = n8aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8a.a(android.graphics.Canvas, long, int, int, float):void");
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
                u8a u8aVar = (u8a) arrayList.get(i);
                if (!u8aVar.b) {
                    if (u8aVar.a) {
                        u8aVar.F.setBounds(u8aVar.G);
                        u8aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = u8aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, u8aVar.f[this.L]);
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
        m9a m9aVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                u8a u8aVar = (u8a) this.P.get(i4);
                if (!u8aVar.b) {
                    float scaleX = u8aVar.getScaleX();
                    int i5 = m9aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = u8aVar.O;
                    if (f4 != 0.0f || (u8aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = u8aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (m9aVar.R1 > 0 && SystemClock.elapsedRealtime() - m9aVar.R1 < m9aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && m9aVar.P1 >= 0 && m9aVar.Q1 >= 0 && m9aVar.R1 > 0) {
                        int S = RecyclerView.S(u8aVar);
                        int i6 = m9aVar.P1;
                        int i7 = S - i6;
                        int i8 = m9aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = r2f.a(((float) (SystemClock.elapsedRealtime() - m9aVar.R1)) / ((float) m9aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = bm.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= u8aVar.getAlpha();
                    }
                    Rect rect = bm.Q;
                    rect.set(u8aVar.getPaddingLeft() + ((int) u8aVar.getX()), u8aVar.getPaddingTop(), (u8aVar.getWidth() + ((int) u8aVar.getX())) - u8aVar.getPaddingRight(), u8aVar.getHeight() - u8aVar.getPaddingBottom());
                    if (!m9aVar.y1 && i == 0) {
                        rect.offset(i3, (int) u8aVar.getTranslationY());
                    }
                    if (u8aVar.a) {
                        drawable = m9aVar.getPremiumStar();
                        int i9 = m9aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!u8aVar.s && !u8aVar.R) {
                        if ((u8aVar.e != null || m9aVar.a0 == 13) && !u8aVar.b && (drawable = u8aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = u8aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = m9aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = u8aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    u8aVar.P = f8;
                    u8aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, u8aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = u8aVar.T;
                        if (f9 > 1.0f && (i2 = m9aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f9);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = m9aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            u8aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, u8aVar, f3);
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
                ys5 ys5Var = ((u8a) arrayList.get(i)).f[this.L];
                if (ys5Var != null) {
                    ys5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m8a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, u8a u8aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((u8aVar.s || u8aVar.R) && u8aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = u8aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), u8aVar.h.x());
            u8aVar.h.setAlpha(f);
            u8aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
