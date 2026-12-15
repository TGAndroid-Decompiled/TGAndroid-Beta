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
public final class n9a extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = ze6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final o9a U;

    public n9a(o9a o9aVar) {
        this.U = o9aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9a.a(android.graphics.Canvas, long, int, int, float):void");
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
                v9a v9aVar = (v9a) arrayList.get(i);
                if (!v9aVar.b) {
                    if (v9aVar.a) {
                        v9aVar.F.setBounds(v9aVar.G);
                        v9aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = v9aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, v9aVar.f[this.L]);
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
        naa naaVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                v9a v9aVar = (v9a) this.P.get(i4);
                if (!v9aVar.b) {
                    float scaleX = v9aVar.getScaleX();
                    int i5 = naaVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = v9aVar.O;
                    if (f4 != 0.0f || (v9aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = v9aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (naaVar.R1 > 0 && SystemClock.elapsedRealtime() - naaVar.R1 < naaVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && naaVar.P1 >= 0 && naaVar.Q1 >= 0 && naaVar.R1 > 0) {
                        int T = RecyclerView.T(v9aVar);
                        int i6 = naaVar.P1;
                        int i7 = T - i6;
                        int i8 = naaVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = o4f.a(((float) (SystemClock.elapsedRealtime() - naaVar.R1)) / ((float) naaVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = bm.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= v9aVar.getAlpha();
                    }
                    Rect rect = bm.Q;
                    rect.set(v9aVar.getPaddingLeft() + ((int) v9aVar.getX()), v9aVar.getPaddingTop(), (v9aVar.getWidth() + ((int) v9aVar.getX())) - v9aVar.getPaddingRight(), v9aVar.getHeight() - v9aVar.getPaddingBottom());
                    if (!naaVar.y1 && i == 0) {
                        rect.offset(i3, (int) v9aVar.getTranslationY());
                    }
                    if (v9aVar.a) {
                        drawable = naaVar.getPremiumStar();
                        int i9 = naaVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!v9aVar.s && !v9aVar.R) {
                        if ((v9aVar.e != null || naaVar.a0 == 13) && !v9aVar.b && (drawable = v9aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = v9aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = naaVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = v9aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    v9aVar.P = f8;
                    v9aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, v9aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = v9aVar.T;
                        if (f9 > 1.0f && (i2 = naaVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f9);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = naaVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            v9aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, v9aVar, f3);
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
                vt5 vt5Var = ((v9a) arrayList.get(i)).f[this.L];
                if (vt5Var != null) {
                    vt5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, v9a v9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((v9aVar.s || v9aVar.R) && v9aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = v9aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), v9aVar.h.x());
            v9aVar.h.setAlpha(f);
            v9aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
