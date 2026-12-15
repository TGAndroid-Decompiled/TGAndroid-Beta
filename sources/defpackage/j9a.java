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
public final class j9a extends cu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = we6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final k9a U;

    public j9a(k9a k9aVar) {
        this.U = k9aVar;
    }

    @Override
    public final void a(android.graphics.Canvas r12, long r13, int r15, int r16, float r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9a.a(android.graphics.Canvas, long, int, int, float):void");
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
                r9a r9aVar = (r9a) arrayList.get(i);
                if (!r9aVar.b) {
                    if (r9aVar.a) {
                        r9aVar.F.setBounds(r9aVar.G);
                        r9aVar.F.draw(canvas);
                    } else {
                        ImageReceiver imageReceiver = r9aVar.r;
                        if (imageReceiver != null) {
                            imageReceiver.h(canvas, r9aVar.f[this.L]);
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
        jaa jaaVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f3 = f;
            int i4 = 0;
            while (i4 < this.P.size()) {
                r9a r9aVar = (r9a) this.P.get(i4);
                if (!r9aVar.b) {
                    float scaleX = r9aVar.getScaleX();
                    int i5 = jaaVar.a0;
                    if (i5 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f4 = r9aVar.O;
                    if (f4 != 0.0f || (r9aVar.T > 0.0f && i5 != 3 && i5 != 4)) {
                        if (i5 != 3 && i5 != 4) {
                            f2 = r9aVar.T * 0.7f;
                        } else {
                            f2 = 1.0f;
                        }
                        scaleX *= ((1.0f - Math.max(f2, f4)) * 0.2f) + 0.8f;
                    }
                    if (jaaVar.R1 > 0 && SystemClock.elapsedRealtime() - jaaVar.R1 < jaaVar.e()) {
                        i = 1;
                    } else {
                        i = i3;
                    }
                    if (i != 0 && jaaVar.P1 >= 0 && jaaVar.Q1 >= 0 && jaaVar.R1 > 0) {
                        int T = RecyclerView.T(r9aVar);
                        int i6 = jaaVar.P1;
                        int i7 = T - i6;
                        int i8 = jaaVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = c4f.a(((float) (SystemClock.elapsedRealtime() - jaaVar.R1)) / ((float) jaaVar.d()), 0.0f, 1.0f);
                            float f5 = i7;
                            float f6 = i8;
                            float f7 = f6 / 4.0f;
                            float s = bm.s(a, f5, f6, f7);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f5, f6, f7)) * 0.5f) + 0.5f;
                            f3 = s;
                        }
                    } else {
                        f3 *= r9aVar.getAlpha();
                    }
                    Rect rect = bm.Q;
                    rect.set(r9aVar.getPaddingLeft() + ((int) r9aVar.getX()), r9aVar.getPaddingTop(), (r9aVar.getWidth() + ((int) r9aVar.getX())) - r9aVar.getPaddingRight(), r9aVar.getHeight() - r9aVar.getPaddingBottom());
                    if (!jaaVar.y1 && i == 0) {
                        rect.offset(i3, (int) r9aVar.getTranslationY());
                    }
                    if (r9aVar.a) {
                        drawable = jaaVar.getPremiumStar();
                        int i9 = jaaVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(255);
                    } else if (!r9aVar.s && !r9aVar.R) {
                        if ((r9aVar.e != null || jaaVar.a0 == 13) && !r9aVar.b && (drawable = r9aVar.F) != null) {
                            drawable.setAlpha(255);
                            drawable.setBounds(rect);
                        }
                    } else {
                        ImageReceiver imageReceiver = r9aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = jaaVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = r9aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f8 = this.R;
                    r9aVar.P = f8;
                    r9aVar.Q = i4;
                    if (scaleX == 1.0f && f8 >= 1.0f) {
                        m(canvas, drawable, r9aVar, f3);
                    } else {
                        canvas.save();
                        float f9 = r9aVar.T;
                        if (f9 > 1.0f && (i2 = jaaVar.a0) != 3 && i2 != 4 && i2 != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f9);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = jaaVar.a0;
                        if (i10 != 6 && i10 != 13 && i10 != 14) {
                            r9aVar.getHeight();
                            float f10 = this.R;
                            if (f10 < 1.0f) {
                                canvas.scale(1.0f, f10, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i4 * 2.0f) / this.P.size())), 0.0f);
                            }
                        } else {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        }
                        m(canvas, drawable, r9aVar, f3);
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
                st5 st5Var = ((r9a) arrayList.get(i)).f[this.L];
                if (st5Var != null) {
                    st5Var.c();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j9a.i(long):void");
    }

    public final void m(Canvas canvas, Drawable drawable, r9a r9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((r9aVar.s || r9aVar.R) && r9aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = r9aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), r9aVar.h.x());
            r9aVar.h.setAlpha(f);
            r9aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
