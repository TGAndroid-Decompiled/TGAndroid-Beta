package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class gm8 extends FrameLayout {
    public final ge0 a;
    public final ai0 b;
    public final TextView[] c;
    public aj9 d;
    public final im8 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public gm8(Context context, im8 im8Var) {
        super(context);
        this.c = new TextView[2];
        this.e = im8Var;
        ge0 ge0Var = new ge0((byte) 8, context, this);
        this.a = ge0Var;
        ge0Var.setRoundRadius(cn.M(16.0f));
        addView(ge0Var, eff.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        ai0 ai0Var = new ai0(context, (byte) 3);
        this.b = ai0Var;
        ai0Var.setTextSize(14);
        ai0Var.setTypeface(cn.o());
        ai0Var.setMaxLines(1);
        ai0Var.setEllipsizeByGradient(cn.M(4.0f));
        ai0Var.setPivotX(0.0f);
        v28.i(ai0Var);
        addView(ai0Var, eff.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(cn.M(3.0f), 0, cn.M(3.0f), cn.M(1.0f));
            addView(this.c[i], eff.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        float i;
        tob tobVar;
        im8 im8Var = this.e;
        if ((im8Var != null && im8Var.b != null) || this.h != 0.0f) {
            if (im8Var != null && (tobVar = im8Var.b) != null && !tobVar.M) {
                this.h = 1.0f;
                f2 = tobVar.h;
                if (!this.n) {
                    this.n = true;
                }
                z2 = false;
            } else {
                if (this.n) {
                    this.n = false;
                    if (this.d.f < 0.2f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.r = z3;
                }
                if (!this.r) {
                    this.h = Utilities.i(this.h - ((1000.0f / cn.r) / 300.0f), 1.0f, 0.0f);
                }
                z2 = true;
                f2 = 1.0f;
            }
            aj9 aj9Var = this.d;
            ge0 ge0Var = this.a;
            if (aj9Var == null) {
                aj9 aj9Var2 = new aj9(ge0Var);
                this.d = aj9Var2;
                aj9Var2.d(null, true, false);
            }
            this.d.q = 0;
            ImageReceiver imageReceiver = ge0Var.getImageReceiver();
            float d = hd9.d(1.0f, this.h, cn.M(6.0f), cn.M(3.0f));
            this.d.f((int) (rectF.left - d), (int) (rectF.top - d), (int) (rectF.right + d), (int) (rectF.bottom + d));
            aj9 aj9Var3 = this.d;
            if (z2) {
                i = 1.0f;
            } else {
                i = Utilities.i(f2, 1.0f, 0.0f);
            }
            aj9Var3.e(true, i);
            if (this.r && z2 && this.d.f >= 0.9f) {
                this.h = Utilities.i(this.h - ((1000.0f / cn.r) / 300.0f), 1.0f, 0.0f);
            }
            if (z) {
                if (f != 1.0f) {
                    Paint t = lpb.t(imageReceiver, false);
                    t.setAlpha((int) (this.h * 255.0f));
                    aj9 aj9Var4 = this.d;
                    aj9Var4.r = t;
                    aj9Var4.a(canvas);
                }
                if (this.f == null) {
                    Paint paint = new Paint(1);
                    this.f = paint;
                    paint.setColor(-1);
                    this.f.setStrokeWidth(cn.M(2.0f));
                    this.f.setStyle(Paint.Style.STROKE);
                    this.f.setStrokeCap(Paint.Cap.ROUND);
                }
                this.f.setAlpha((int) (255.0f * f * this.h));
                aj9 aj9Var5 = this.d;
                aj9Var5.r = this.f;
                aj9Var5.a(canvas);
            }
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
        TextView[] textViewArr = this.c;
        if (z) {
            textViewArr[1].setOnClickListener(null);
            textViewArr[1].setText(textViewArr[0].getText());
            textViewArr[1].setVisibility(0);
            textViewArr[1].setAlpha(1.0f);
            textViewArr[1].setTranslationY(0.0f);
            textViewArr[0].setText(charSequence);
            textViewArr[0].setVisibility(0);
            textViewArr[0].setAlpha(0.0f);
            textViewArr[0].setTranslationY(-cn.M(4.0f));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new qg6(this, (byte) 15));
            this.s.addListener(new a58(this, (byte) 9));
            this.s.setInterpolator(k93.h);
            this.s.setDuration(340L);
            this.s.start();
            return;
        }
        textViewArr[0].setVisibility(0);
        textViewArr[0].setAlpha(1.0f);
        textViewArr[0].setText(charSequence);
        textViewArr[1].setVisibility(8);
        textViewArr[1].setAlpha(0.0f);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setOnSubtitleClick(View.OnClickListener onClickListener) {
        boolean z;
        k3a d0;
        TextView[] textViewArr = this.c;
        textViewArr[0].setOnClickListener(onClickListener);
        TextView textView = textViewArr[0];
        if (onClickListener != null) {
            z = true;
        } else {
            z = false;
        }
        textView.setClickable(z);
        TextView textView2 = textViewArr[0];
        if (onClickListener == null) {
            d0 = null;
        } else {
            d0 = d7c.d0(822083583, 7, -1);
        }
        textView2.setBackground(d0);
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
