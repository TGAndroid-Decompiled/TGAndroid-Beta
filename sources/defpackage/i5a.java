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
public final class i5a extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = mb6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final j5a U;

    public i5a(j5a j5aVar) {
        this.U = j5aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5a.a(android.graphics.Canvas, long, int, int, float):void");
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
                q5a q5aVar = (q5a) arrayList.get(i);
                if (!q5aVar.b) {
                    if (q5aVar.a) {
                        q5aVar.F.setBounds(q5aVar.G);
                        q5aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = q5aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, q5aVar.f[this.L]);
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
        h6a h6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                q5a q5aVar = (q5a) this.P.get(i4);
                if (!q5aVar.b) {
                    float scaleX = q5aVar.getScaleX();
                    int i5 = h6aVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = q5aVar.O;
                    if (f4 != 0.0f || (q5aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = q5aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (h6aVar.R1 > 0 && SystemClock.elapsedRealtime() - h6aVar.R1 < h6aVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && h6aVar.P1 >= 0 && h6aVar.Q1 >= 0 && h6aVar.R1 > 0) {
                        int S = RecyclerView.S(q5aVar);
                        int i6 = h6aVar.P1;
                        int i7 = S - i6;
                        int i8 = h6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = aze.a(((float) (SystemClock.elapsedRealtime() - h6aVar.R1)) / ((float) h6aVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = gl.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(gl.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= q5aVar.getAlpha();
                    }
                    Rect rect = gl.Q;
                    rect.set(q5aVar.getPaddingLeft() + ((int) q5aVar.getX()), q5aVar.getPaddingTop(), (q5aVar.getWidth() + ((int) q5aVar.getX())) - q5aVar.getPaddingRight(), q5aVar.getHeight() - q5aVar.getPaddingBottom());
                    if (!h6aVar.y1 && i == 0) {
                        rect.offset(i3, (int) q5aVar.getTranslationY());
                    }
                    if (q5aVar.a) {
                        drawable = h6aVar.getPremiumStar();
                        int i9 = h6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!q5aVar.s && !q5aVar.R) {
                        if ((q5aVar.e != null || h6aVar.a0 == 13) && !q5aVar.b && (drawable = q5aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = q5aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = h6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = q5aVar.F;
                        if (drawable2 instanceof vl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    q5aVar.P = f8;
                    q5aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, q5aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = q5aVar.T;
                        if (f9 > 1.0f && (i2 = h6aVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float S1 = gl.S1(1.0f, 0.85f, f9);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = h6aVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            q5aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, q5aVar, f3);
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
                lq5 lq5Var = ((q5a) arrayList.get(i)).f[this.L];
                if (lq5Var != null) {
                    lq5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, q5a q5aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((q5aVar.s || q5aVar.R) && q5aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = q5aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), q5aVar.h.x());
            q5aVar.h.setAlpha(f);
            q5aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
