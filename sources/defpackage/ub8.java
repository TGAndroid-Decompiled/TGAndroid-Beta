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
public final class ub8 extends FrameLayout {
    public final jd0 a;
    public final yg0 b;
    public final TextView[] c;
    public f79 d;
    public final wb8 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public ub8(Context context, wb8 wb8Var) {
        super(context);
        this.c = new TextView[2];
        this.e = wb8Var;
        jd0 jd0Var = new jd0((byte) 9, context, this);
        this.a = jd0Var;
        jd0Var.setRoundRadius(pm.M(16.0f));
        addView(jd0Var, g2i.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        yg0 yg0Var = new yg0(context, (byte) 3);
        this.b = yg0Var;
        yg0Var.setTextSize(14);
        yg0Var.setTypeface(pm.o());
        yg0Var.setMaxLines(1);
        yg0Var.setEllipsizeByGradient(pm.M(4.0f));
        yg0Var.setPivotX(0.0f);
        ws7.i(yg0Var);
        addView(yg0Var, g2i.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(pm.M(3.0f), 0, pm.M(3.0f), pm.M(1.0f));
            addView(this.c[i], g2i.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        float i;
        s8b s8bVar;
        wb8 wb8Var = this.e;
        if ((wb8Var != null && wb8Var.b != null) || this.h != 0.0f) {
            if (wb8Var != null && (s8bVar = wb8Var.b) != null && !s8bVar.M) {
                this.h = 1.0f;
                f2 = s8bVar.h;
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
                    this.h = Utilities.i(this.h - ((1000.0f / pm.r) / 300.0f), 1.0f, 0.0f);
                }
                z2 = true;
                f2 = 1.0f;
            }
            f79 f79Var = this.d;
            jd0 jd0Var = this.a;
            if (f79Var == null) {
                f79 f79Var2 = new f79(jd0Var);
                this.d = f79Var2;
                f79Var2.d(null, true, false);
            }
            this.d.q = 0;
            ImageReceiver imageReceiver = jd0Var.getImageReceiver();
            float u = dd8.u(1.0f, this.h, pm.M(6.0f), pm.M(3.0f));
            this.d.f((int) (rectF.left - u), (int) (rectF.top - u), (int) (rectF.right + u), (int) (rectF.bottom + u));
            f79 f79Var3 = this.d;
            if (z2) {
                i = 1.0f;
            } else {
                i = Utilities.i(f2, 1.0f, 0.0f);
            }
            f79Var3.e(true, i);
            if (this.r && z2 && this.d.f >= 0.9f) {
                this.h = Utilities.i(this.h - ((1000.0f / pm.r) / 300.0f), 1.0f, 0.0f);
            }
            if (z) {
                if (f != 1.0f) {
                    Paint t = h9b.t(imageReceiver, false);
                    t.setAlpha((int) (this.h * 255.0f));
                    f79 f79Var4 = this.d;
                    f79Var4.r = t;
                    f79Var4.a(canvas);
                }
                if (this.f == null) {
                    Paint paint = new Paint(1);
                    this.f = paint;
                    paint.setColor(-1);
                    this.f.setStrokeWidth(pm.M(2.0f));
                    this.f.setStyle(Paint.Style.STROKE);
                    this.f.setStrokeCap(Paint.Cap.ROUND);
                }
                this.f.setAlpha((int) (255.0f * f * this.h));
                f79 f79Var5 = this.d;
                f79Var5.r = this.f;
                f79Var5.a(canvas);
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
            textViewArr[0].setTranslationY(-pm.M(4.0f));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new c76(this, (byte) 15));
            this.s.addListener(new eu7(this, (byte) 10));
            this.s.setInterpolator(t43.h);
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
        rq9 d0;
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
            d0 = ave.d0(822083583, 7, -1);
        }
        textView2.setBackground(d0);
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
