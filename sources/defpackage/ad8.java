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
public final class ad8 extends FrameLayout {
    public final pc0 a;
    public final ig0 b;
    public final TextView[] c;
    public i99 d;
    public final cd8 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public ad8(Context context, cd8 cd8Var) {
        super(context);
        this.c = new TextView[2];
        this.e = cd8Var;
        pc0 pc0Var = new pc0((byte) 8, context, this);
        this.a = pc0Var;
        pc0Var.setRoundRadius(ul.M(16.0f));
        addView(pc0Var, n0f.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        ig0 ig0Var = new ig0(context, (byte) 3);
        this.b = ig0Var;
        ig0Var.setTextSize(14);
        ig0Var.setTypeface(ul.o());
        ig0Var.setMaxLines(1);
        ig0Var.setEllipsizeByGradient(ul.M(4.0f));
        ig0Var.setPivotX(0.0f);
        yt7.i(ig0Var);
        addView(ig0Var, n0f.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(ul.M(3.0f), 0, ul.M(3.0f), ul.M(1.0f));
            addView(this.c[i], n0f.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        float i;
        udb udbVar;
        cd8 cd8Var = this.e;
        if ((cd8Var != null && cd8Var.b != null) || this.h != 0.0f) {
            if (cd8Var != null && (udbVar = cd8Var.b) != null && !udbVar.J) {
                this.h = 1.0f;
                f2 = udbVar.h;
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
                    this.h = Utilities.i(this.h - ((1000.0f / ul.r) / 300.0f), 1.0f, 0.0f);
                }
                z2 = true;
                f2 = 1.0f;
            }
            i99 i99Var = this.d;
            pc0 pc0Var = this.a;
            if (i99Var == null) {
                i99 i99Var2 = new i99(pc0Var);
                this.d = i99Var2;
                i99Var2.d(null, true, false);
            }
            this.d.q = 0;
            ImageReceiver imageReceiver = pc0Var.getImageReceiver();
            float B = ez6.B(1.0f, this.h, ul.M(6.0f), ul.M(3.0f));
            this.d.f((int) (rectF.left - B), (int) (rectF.top - B), (int) (rectF.right + B), (int) (rectF.bottom + B));
            i99 i99Var3 = this.d;
            if (z2) {
                i = 1.0f;
            } else {
                i = Utilities.i(f2, 1.0f, 0.0f);
            }
            i99Var3.e(true, i);
            if (this.r && z2 && this.d.f >= 0.9f) {
                this.h = Utilities.i(this.h - ((1000.0f / ul.r) / 300.0f), 1.0f, 0.0f);
            }
            if (z) {
                if (f != 1.0f) {
                    Paint t = meb.t(imageReceiver, false);
                    t.setAlpha((int) (this.h * 255.0f));
                    i99 i99Var4 = this.d;
                    i99Var4.r = t;
                    i99Var4.a(canvas);
                }
                if (this.f == null) {
                    Paint paint = new Paint(1);
                    this.f = paint;
                    paint.setColor(-1);
                    this.f.setStrokeWidth(ul.M(2.0f));
                    this.f.setStyle(Paint.Style.STROKE);
                    this.f.setStrokeCap(Paint.Cap.ROUND);
                }
                this.f.setAlpha((int) (255.0f * f * this.h));
                i99 i99Var5 = this.d;
                i99Var5.r = this.f;
                i99Var5.a(canvas);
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
            textViewArr[0].setTranslationY(-ul.M(4.0f));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new ud6(this, (byte) 9));
            this.s.addListener(new m58(this, (byte) 4));
            this.s.setInterpolator(n63.h);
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
        kg0 f0;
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
            f0 = null;
        } else {
            f0 = svb.f0(822083583, 7, -1);
        }
        textView2.setBackground(f0);
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
