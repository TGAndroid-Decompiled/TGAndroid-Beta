package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class eo5 extends View implements c6c {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final f6c K;
    public final boolean L;
    public final byte M;
    public boolean N;
    public int O;
    public final String a;
    public final long b;
    public final String c;
    public final boolean d;
    public final Drawable e;
    public final RectF f;
    public final ImageReceiver h;
    public final StaticLayout n;
    public final ld0 r;
    public final dz2 s;
    public final int w;
    public final float x;
    public float y;

    public eo5(android.content.Context r24, java.lang.Object r25, defpackage.dz2 r26, boolean r27, defpackage.f6c r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo5.<init>(android.content.Context, java.lang.Object, dz2, boolean, f6c):void");
    }

    public final void a() {
        if (!this.H) {
            return;
        }
        this.H = false;
        this.I = System.currentTimeMillis();
        invalidate();
    }

    public final void b() {
        if (this.H) {
            return;
        }
        this.H = true;
        this.I = System.currentTimeMillis();
        invalidate();
    }

    public final void c() {
        int b = this.r.b();
        int i = j6c.A6;
        f6c f6cVar = this.K;
        int p1 = j6c.p1(0.05f, j6c.u0(i, f6cVar));
        int u0 = j6c.u0(j6c.Mi, f6cVar);
        int red = Color.red(p1);
        int[] iArr = this.J;
        iArr[0] = red;
        iArr[1] = Color.red(b);
        iArr[2] = Color.green(p1);
        iArr[3] = Color.green(b);
        iArr[4] = Color.blue(p1);
        iArr[5] = Color.blue(b);
        iArr[6] = Color.alpha(p1);
        iArr[7] = Color.alpha(b);
        if (!this.N || u0 != this.O) {
            this.N = true;
            this.O = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        Q.setColor(p1);
    }

    public dz2 getContact() {
        return this.s;
    }

    public String getCountryIso2() {
        return this.a;
    }

    public String getKey() {
        return this.c;
    }

    public long getUid() {
        return this.b;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        int i3;
        float f2;
        float f3;
        int i4;
        float f4;
        int b;
        float f5;
        float f6;
        float f7;
        float f8;
        boolean z = this.H;
        float f9 = this.y;
        if (!z ? f9 != 0.0f : f9 != 1.0f) {
            long currentTimeMillis = System.currentTimeMillis() - this.I;
            if (currentTimeMillis < 0 || currentTimeMillis > 17) {
                currentTimeMillis = 17;
            }
            boolean z2 = this.H;
            float f10 = this.y;
            float f11 = ((float) currentTimeMillis) / 120.0f;
            if (z2) {
                float f12 = f11 + f10;
                this.y = f12;
                if (f12 >= 1.0f) {
                    this.y = 1.0f;
                }
            } else {
                float f13 = f10 - f11;
                this.y = f13;
                if (f13 < 0.0f) {
                    this.y = 0.0f;
                }
            }
            invalidate();
        }
        canvas.save();
        float measuredWidth = getMeasuredWidth();
        boolean z3 = this.L;
        if (z3) {
            f = 28.0f;
        } else {
            f = 32.0f;
        }
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, measuredWidth, cm.M(f));
        int[] iArr = this.J;
        int i5 = iArr[6];
        float f14 = this.y;
        int argb = Color.argb(i5 + ((int) ((iArr[7] - i5) * f14)), iArr[0] + ((int) ((iArr[1] - i) * f14)), iArr[2] + ((int) ((iArr[3] - i2) * f14)), iArr[4] + ((int) ((iArr[5] - i3) * f14)));
        Paint paint = Q;
        paint.setColor(argb);
        float f15 = 14.0f;
        if (z3) {
            f2 = 14.0f;
        } else {
            f2 = 16.0f;
        }
        float M = cm.M(f2);
        if (z3) {
            f3 = 14.0f;
        } else {
            f3 = 16.0f;
        }
        canvas.drawRoundRect(rectF, M, cm.M(f3), paint);
        if (this.y != 1.0f) {
            this.h.g(canvas);
        }
        if (this.y != 0.0f) {
            paint.setColor(this.r.b());
            paint.setAlpha((int) (this.y * 255.0f * (Color.alpha(b) / 255.0f)));
            if (z3) {
                f5 = 14.0f;
            } else {
                f5 = 16.0f;
            }
            float M2 = cm.M(f5);
            if (z3) {
                f6 = 14.0f;
            } else {
                f6 = 16.0f;
            }
            float M3 = cm.M(f6);
            if (!z3) {
                f15 = 16.0f;
            }
            canvas.drawCircle(M2, M3, cm.M(f15), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, cm.M(16.0f), cm.M(16.0f));
            float f16 = 11.0f;
            if (z3) {
                f7 = 9.0f;
            } else {
                f7 = 11.0f;
            }
            int M4 = cm.M(f7);
            if (z3) {
                f16 = 9.0f;
            }
            int M5 = cm.M(f16);
            float f17 = 21.0f;
            if (z3) {
                f8 = 19.0f;
            } else {
                f8 = 21.0f;
            }
            int M6 = cm.M(f8);
            if (z3) {
                f17 = 19.0f;
            }
            int M7 = cm.M(f17);
            Drawable drawable = this.e;
            drawable.setBounds(M4, M5, M6, M7);
            drawable.setAlpha((int) (this.y * 255.0f));
            drawable.draw(canvas);
            canvas.restore();
        }
        if (z3) {
            i4 = 26;
        } else {
            i4 = 32;
        }
        float M8 = this.x + cm.M(i4 + 9);
        if (z3) {
            f4 = 6.0f;
        } else {
            f4 = 8.0f;
        }
        canvas.translate(M8, cm.M(f4));
        int i6 = j6c.Ki;
        f6c f6cVar = this.K;
        P.setColor(lq2.f(this.y, j6c.u0(i6, f6cVar), j6c.u0(j6c.D7, f6cVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), on6.M0(2131751557, null)));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        boolean z = this.L;
        if (z) {
            i3 = 20;
        } else {
            i3 = 32;
        }
        int M = cm.M(i3 + 25) + this.w;
        if (z) {
            f = 28.0f;
        } else {
            f = 32.0f;
        }
        setMeasuredDimension(M, cm.M(f));
    }

    @Override
    public final void updateColors() {
        try {
            ld0 ld0Var = this.r;
            if (ld0Var != null) {
                byte b = this.M;
                f6c f6cVar = this.K;
                if (b == 1) {
                    ld0Var.g(j6c.u0(j6c.zk, f6cVar));
                } else if (b == 2) {
                    ld0Var.h(j6c.u0(j6c.N7, f6cVar), j6c.u0(j6c.U7, f6cVar));
                } else if (b == 3) {
                    ld0Var.g(j6c.p1(0.7f, j6c.u0(j6c.j7, f6cVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public eo5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
