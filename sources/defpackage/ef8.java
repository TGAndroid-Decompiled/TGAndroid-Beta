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
public final class ef8 extends FrameLayout {
    public final vc0 a;
    public final og0 b;
    public final TextView[] c;
    public lb9 d;
    public final gf8 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public ef8(Context context, gf8 gf8Var) {
        super(context);
        this.c = new TextView[2];
        this.e = gf8Var;
        vc0 vc0Var = new vc0((byte) 8, context, this);
        this.a = vc0Var;
        vc0Var.setRoundRadius(bm.M(16.0f));
        addView(vc0Var, l3f.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        og0 og0Var = new og0(context, (byte) 3);
        this.b = og0Var;
        og0Var.setTextSize(14);
        og0Var.setTypeface(bm.o());
        og0Var.setMaxLines(1);
        og0Var.setEllipsizeByGradient(bm.M(4.0f));
        og0Var.setPivotX(0.0f);
        uv7.i(og0Var);
        addView(og0Var, l3f.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(bm.M(3.0f), 0, bm.M(3.0f), bm.M(1.0f));
            addView(this.c[i], l3f.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        boolean z3;
        float i;
        dgb dgbVar;
        gf8 gf8Var = this.e;
        if ((gf8Var != null && gf8Var.b != null) || this.h != 0.0f) {
            if (gf8Var != null && (dgbVar = gf8Var.b) != null && !dgbVar.J) {
                this.h = 1.0f;
                f2 = dgbVar.h;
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
                    this.h = Utilities.i(this.h - ((1000.0f / bm.r) / 300.0f), 1.0f, 0.0f);
                }
                z2 = true;
                f2 = 1.0f;
            }
            lb9 lb9Var = this.d;
            vc0 vc0Var = this.a;
            if (lb9Var == null) {
                lb9 lb9Var2 = new lb9(vc0Var);
                this.d = lb9Var2;
                lb9Var2.d(null, true, false);
            }
            this.d.q = 0;
            ImageReceiver imageReceiver = vc0Var.getImageReceiver();
            float z4 = g37.z(1.0f, this.h, bm.M(6.0f), bm.M(3.0f));
            this.d.f((int) (rectF.left - z4), (int) (rectF.top - z4), (int) (rectF.right + z4), (int) (rectF.bottom + z4));
            lb9 lb9Var3 = this.d;
            if (z2) {
                i = 1.0f;
            } else {
                i = Utilities.i(f2, 1.0f, 0.0f);
            }
            lb9Var3.e(true, i);
            if (this.r && z2 && this.d.f >= 0.9f) {
                this.h = Utilities.i(this.h - ((1000.0f / bm.r) / 300.0f), 1.0f, 0.0f);
            }
            if (z) {
                if (f != 1.0f) {
                    Paint t = ugb.t(imageReceiver, false);
                    t.setAlpha((int) (this.h * 255.0f));
                    lb9 lb9Var4 = this.d;
                    lb9Var4.r = t;
                    lb9Var4.a(canvas);
                }
                if (this.f == null) {
                    Paint paint = new Paint(1);
                    this.f = paint;
                    paint.setColor(-1);
                    this.f.setStrokeWidth(bm.M(2.0f));
                    this.f.setStyle(Paint.Style.STROKE);
                    this.f.setStrokeCap(Paint.Cap.ROUND);
                }
                this.f.setAlpha((int) (255.0f * f * this.h));
                lb9 lb9Var5 = this.d;
                lb9Var5.r = this.f;
                lb9Var5.a(canvas);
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
            textViewArr[0].setTranslationY(-bm.M(4.0f));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new vf6(this, (byte) 12));
            this.s.addListener(new e48(this, (byte) 7));
            this.s.setInterpolator(f73.h);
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
        zv9 c0;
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
            c0 = null;
        } else {
            c0 = gyb.c0(822083583, 7, -1);
        }
        textView2.setBackground(c0);
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
