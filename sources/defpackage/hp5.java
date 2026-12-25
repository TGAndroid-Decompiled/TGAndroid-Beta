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
public final class hp5 extends View implements w6c {
    public static final TextPaint P = new TextPaint(1);
    public static final Paint Q = new Paint(1);
    public boolean H;
    public long I;
    public final int[] J;
    public final z6c K;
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
    public final le0 r;
    public final e03 s;
    public final int w;
    public final float x;
    public float y;

    public hp5(android.content.Context r35, java.lang.Object r36, defpackage.e03 r37, boolean r38, defpackage.z6c r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp5.<init>(android.content.Context, java.lang.Object, e03, boolean, z6c):void");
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
        int i = d7c.A6;
        z6c z6cVar = this.K;
        int q1 = d7c.q1(0.05f, d7c.u0(i, z6cVar));
        int u0 = d7c.u0(d7c.Mi, z6cVar);
        int red = Color.red(q1);
        int[] iArr = this.J;
        iArr[0] = red;
        iArr[1] = Color.red(b);
        iArr[2] = Color.green(q1);
        iArr[3] = Color.green(b);
        iArr[4] = Color.blue(q1);
        iArr[5] = Color.blue(b);
        iArr[6] = Color.alpha(q1);
        iArr[7] = Color.alpha(b);
        if (!this.N || u0 != this.O) {
            this.N = true;
            this.O = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        }
        Q.setColor(q1);
    }

    public e03 getContact() {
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
        rectF.set(0.0f, 0.0f, measuredWidth, cn.M(f));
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
        float M = cn.M(f2);
        if (z3) {
            f3 = 14.0f;
        } else {
            f3 = 16.0f;
        }
        canvas.drawRoundRect(rectF, M, cn.M(f3), paint);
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
            float M2 = cn.M(f5);
            if (z3) {
                f6 = 14.0f;
            } else {
                f6 = 16.0f;
            }
            float M3 = cn.M(f6);
            if (!z3) {
                f15 = 16.0f;
            }
            canvas.drawCircle(M2, M3, cn.M(f15), paint);
            canvas.save();
            canvas.rotate((1.0f - this.y) * 45.0f, cn.M(16.0f), cn.M(16.0f));
            float f16 = 11.0f;
            if (z3) {
                f7 = 9.0f;
            } else {
                f7 = 11.0f;
            }
            int M4 = cn.M(f7);
            if (z3) {
                f16 = 9.0f;
            }
            int M5 = cn.M(f16);
            float f17 = 21.0f;
            if (z3) {
                f8 = 19.0f;
            } else {
                f8 = 21.0f;
            }
            int M6 = cn.M(f8);
            if (z3) {
                f17 = 19.0f;
            }
            int M7 = cn.M(f17);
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
        float M8 = this.x + cn.M(i4 + 9);
        if (z3) {
            f4 = 6.0f;
        } else {
            f4 = 8.0f;
        }
        canvas.translate(M8, cn.M(f4));
        int i6 = d7c.Ki;
        z6c z6cVar = this.K;
        P.setColor(mr2.f(this.y, d7c.u0(i6, z6cVar), d7c.u0(d7c.D7, z6cVar)));
        this.n.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.n.getText());
        if (this.H) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), uo6.M0(2131751521, null)));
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
        int M = cn.M(i3 + 25) + this.w;
        if (z) {
            f = 28.0f;
        } else {
            f = 32.0f;
        }
        setMeasuredDimension(M, cn.M(f));
    }

    @Override
    public final void updateColors() {
        try {
            le0 le0Var = this.r;
            if (le0Var != null) {
                byte b = this.M;
                z6c z6cVar = this.K;
                if (b == 1) {
                    le0Var.g(d7c.u0(d7c.zk, z6cVar));
                } else if (b == 2) {
                    le0Var.h(d7c.u0(d7c.N7, z6cVar), d7c.u0(d7c.U7, z6cVar));
                } else if (b == 3) {
                    le0Var.g(d7c.q1(0.7f, d7c.u0(d7c.j7, z6cVar)));
                }
            }
            c();
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public hp5(Context context, Object obj) {
        this(context, obj, null, false, null);
    }
}
