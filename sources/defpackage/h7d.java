package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
public class h7d extends FrameLayout {
    public int H;
    public String I;
    public int J;
    public boolean K;
    public int L;
    public final Paint M;
    public final Paint N;
    public float O;
    public boolean P;
    public float Q;
    public w2a R;
    public boolean S;
    public boolean T;
    public float U;
    public int V;
    public int W;
    public final Paint a;
    public final float a0;
    public boolean b;
    public ValueAnimator b0;
    public boolean c;
    public ValueAnimator c0;
    public boolean d;
    public float d0;
    public final Drawable[] e;
    public final FrameLayout f;
    public final TextView[] h;
    public int n;
    public int r;
    public float s;
    public ValueAnimator w;
    public int x;
    public int y;

    public h7d(Context context, float f) {
        super(context);
        this.a = new Paint(1);
        this.b = true;
        this.c = true;
        this.e = new Drawable[2];
        this.h = new TextView[2];
        this.M = new Paint(1);
        this.N = new Paint(1);
        this.d0 = 1.0f;
        this.a0 = f;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout);
        for (int i = 0; i < 2; i++) {
            TextView textView = new TextView(context);
            textView.setGravity(1);
            textView.setTextSize(1, 11.0f);
            textView.setTextColor(-1);
            textView.setImportantForAccessibility(2);
            this.f.addView(textView, zdf.d(-1, -2.0f, 0, 0.0f, f + 6.0f, 0.0f, 0.0f));
            this.h[i] = textView;
        }
        this.h[1].setVisibility(8);
        this.N.setColor(-16777216);
        this.N.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.N.setStrokeWidth(cm.M(3.0f));
        this.M.setStrokeWidth(cm.M(2.0f));
        this.M.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a(int i, int i2) {
        this.V = i;
        this.W = i2;
        this.n = lq2.f(this.U, i, i2);
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        if (this.T != z) {
            this.T = z;
            if (this.S) {
                float f = 0.0f;
                if (z2) {
                    ValueAnimator valueAnimator = this.b0;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        this.b0.cancel();
                    }
                    float f2 = this.U;
                    if (this.T) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    this.b0 = ofFloat;
                    ofFloat.addUpdateListener(new g7d(this, (byte) 0));
                    this.b0.addListener(new ckb(this, (byte) 29));
                    this.b0.setDuration(150L);
                    this.b0.start();
                    return;
                }
                if (z) {
                    f = 1.0f;
                }
                this.U = f;
                a(this.V, this.W);
            }
        }
    }

    public final void c(int i, int i2, int i3, float f, boolean z, String str, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        float f2;
        String str2;
        if (getVisibility() != 0) {
            setVisibility(0);
            z3 = false;
        }
        if (this.x == i && this.y == i2 && ((this.S || this.H == i3) && (str2 = this.I) != null && str2.equals(str) && z2 == this.P)) {
            return;
        }
        if (this.R == null || z) {
            int alpha = Color.alpha(i3);
            float f3 = this.a0;
            if (alpha == 255 && cm.B(i3) > 0.5d) {
                w2a f0 = j6c.f0(cm.M(f3), 0, lq2.o(-16777216, (int) (f * 25.5f)));
                this.R = f0;
                f0.setCallback(this);
            } else {
                w2a f02 = j6c.f0(cm.M(f3), 0, lq2.o(-1, (int) (f * 76.5f)));
                this.R = f02;
                f02.setCallback(this);
            }
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.H != i3) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.d = z4;
        if (this.x == i) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.K = z5;
        if (z5) {
            this.L = this.y;
        }
        this.x = i;
        this.y = i2;
        this.H = i3;
        this.I = str;
        this.P = z2;
        Drawable[] drawableArr = this.e;
        TextView[] textViewArr = this.h;
        if (!z3) {
            if (i != 0) {
                Drawable mutate = getContext().getDrawable(i).mutate();
                drawableArr[0] = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
            }
            this.M.setColor(i2);
            if (!this.S) {
                this.n = i3;
            }
            textViewArr[0].setText(str);
            if (this.P) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.O = f2;
            this.K = false;
            this.s = 0.0f;
            invalidate();
            return;
        }
        if (!z5 && i != 0) {
            Drawable mutate2 = getContext().getDrawable(i).mutate();
            drawableArr[1] = mutate2;
            mutate2.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        }
        if (!this.S) {
            this.r = i3;
        }
        boolean equals = textViewArr[0].getText().toString().equals(str);
        boolean z6 = !equals;
        if (equals) {
            textViewArr[0].setText(str);
        } else {
            textViewArr[1].setText(str);
            textViewArr[1].setVisibility(0);
            textViewArr[1].setAlpha(0.0f);
            textViewArr[1].setScaleX(0.0f);
            textViewArr[1].setScaleY(0.0f);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.w = ofFloat;
        ofFloat.addUpdateListener(new u30((byte) 11, this, z6));
        this.w.addListener(new tsa((byte) 13, this, z6));
        this.w.setDuration(150L).start();
        invalidate();
    }

    public final void d(boolean z, boolean z2) {
        float f = 0.0f;
        FrameLayout frameLayout = this.f;
        if (z2) {
            if (z) {
                f = 1.0f;
            }
            if (frameLayout.getAlpha() != f) {
                frameLayout.animate().alpha(f).start();
                return;
            }
            return;
        }
        frameLayout.animate().cancel();
        if (z) {
            f = 1.0f;
        }
        frameLayout.setAlpha(f);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w2a w2aVar = this.R;
        if (w2aVar != null) {
            w2aVar.setState(getDrawableState());
        }
    }

    public View getTextView() {
        return this.h[0];
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        w2a w2aVar = this.R;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h7d.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(this.I);
        if (this.S) {
            accessibilityNodeInfo.setClassName(ToggleButton.class.getName());
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.T);
            return;
        }
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    public void setCheckable(boolean z) {
        this.S = z;
    }

    public void setCrossOffset(float f) {
        this.Q = f;
    }

    public void setDrawBackground(boolean z) {
        this.b = z;
    }

    public void setDrawRipple(boolean z) {
        this.c = z;
    }

    public void setPressedBtn(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.d0;
        if (z) {
            f = 0.8f;
        } else {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.c0 = ofFloat;
        ofFloat.addUpdateListener(new g7d(this, (byte) 1));
        this.c0.setDuration(150L);
        this.c0.start();
    }

    public void setTextSize(int i) {
        for (int i2 = 0; i2 < 2; i2++) {
            this.h[i2].setTextSize(1, i);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.R != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
