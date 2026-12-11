package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.RadioButton;
public final class mc2 extends FrameLayout {
    public final byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    public mc2(p16 p16Var, Context context, boolean z) {
        super(context);
        float f;
        int M;
        this.a = (byte) 2;
        this.e = p16Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(awb.f(jwb.Di, 4.0f));
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 16.0f;
        }
        addView(view, b1f.d(-1, -1.0f, 0, 16.0f, f, 16.0f, 16.0f));
        for (int i = 0; i < 2; i++) {
            ((TextView[]) this.b)[i] = new TextView(context);
            ((TextView[]) this.b)[i].setFocusable(false);
            ((TextView[]) this.b)[i].setLines(1);
            ((TextView[]) this.b)[i].setSingleLine(true);
            ((TextView[]) this.b)[i].setGravity(1);
            ((TextView[]) this.b)[i].setEllipsize(TextUtils.TruncateAt.END);
            ((TextView[]) this.b)[i].setGravity(17);
            boolean z2 = this.c;
            TextView[] textViewArr = (TextView[]) this.b;
            if (z2) {
                hxb.X(textViewArr[i], jwb.Hi, null);
                ((TextView[]) this.b)[i].setTypeface(am.o());
            } else {
                hxb.X(textViewArr[i], jwb.Di, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            TextView textView = ((TextView[]) this.b)[i];
            if (this.c) {
                M = 0;
            } else {
                M = am.M(13.0f);
            }
            textView.setPadding(0, 0, 0, M);
            addView(((TextView[]) this.b)[i], b1f.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
            if (i == 1) {
                ((TextView[]) this.b)[i].setAlpha(0.0f);
            }
        }
    }

    public final void a(String str, boolean z) {
        TextView[] textViewArr = (TextView[]) this.b;
        if (!z) {
            textViewArr[0].setText(str);
            return;
        }
        textViewArr[1].setText(str);
        ((p16) this.e).w1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(r63.g);
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textViewArr[0], property, 1.0f, 0.0f);
        TextView textView = textViewArr[0];
        float[] fArr = {0.0f, -am.M(10.0f)};
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(textView, property2, fArr), ObjectAnimator.ofFloat(textViewArr[1], property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, am.M(10.0f), 0.0f));
        animatorSet.addListener(new ax4(this, (byte) 14));
        animatorSet.start();
    }

    public final void b() {
        int i;
        boolean z = this.c;
        TextView textView = (TextView) this.b;
        ((TextView) this.e).setVisibility(8);
        if (z) {
            i = -1;
        } else {
            i = -15095832;
        }
        textView.setTextColor(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 4:
                nzc nzcVar = (nzc) this.e;
                jzc jzcVar = nzcVar.b;
                if (jzcVar != null) {
                    jzcVar.e(canvas, (float[]) nzcVar.h.b);
                }
                if (this.c) {
                    int save = canvas.save();
                    canvas.concat((Matrix) this.d);
                    super.dispatchDraw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc2.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((lc2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                if (this.c) {
                    i = 2131752182;
                } else {
                    i = 2131752183;
                }
                accessibilityNodeInfo.setContentDescription(jh6.M0(i, null));
                return;
            case 1:
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                accessibilityNodeInfo.setClickable(true);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                mk4 mk4Var = (mk4) this.e;
                if (motionEvent.getAction() == 0 && mk4Var.n1 != 0 && motionEvent.getY() < mk4Var.n1) {
                    mk4Var.dismiss();
                    return true;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                ((mk4) this.e).A0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        switch (this.a) {
            case 1:
                int size = View.MeasureSpec.getSize(i2);
                mk4 mk4Var = (mk4) this.e;
                bv bvVar = mk4Var.i1;
                boolean z = true;
                mk4Var.o1 = true;
                int i4 = mk4Var.s0;
                setPadding(i4, am.m, i4, 0);
                mk4Var.o1 = false;
                int M = am.M(48.0f);
                int M2 = am.M(48.0f);
                int i5 = mk4Var.r0;
                int b = (mk4Var.j1.b() * M2) + M + i5 + am.m;
                int i6 = size / 5;
                if (b < i6 * 3.2d) {
                    i3 = 0;
                } else {
                    i3 = i6 << 1;
                }
                if (i3 != 0 && b < size) {
                    i3 -= size - b;
                }
                if (i3 != 0) {
                    i5 = i3;
                }
                if (bvVar.getPaddingTop() != i5) {
                    mk4Var.o1 = true;
                    bvVar.setPadding(am.M(10.0f), i5, am.M(10.0f), 0);
                    mk4Var.o1 = false;
                }
                if (b < size) {
                    z = false;
                }
                this.c = z;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(b, size), 1073741824));
                return;
            case 2:
                if (this.c) {
                    f = 80.0f;
                } else {
                    f = 50.0f;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onSizeChanged(i, i2, i3, i4);
                nzc nzcVar = (nzc) this.e;
                nzcVar.j0 = -1;
                nzcVar.b(nzcVar.d0, nzcVar.g0);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (!((mk4) this.e).I && super.onTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!((mk4) this.e).o1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public mc2(mk4 mk4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = mk4Var;
        this.b = new RectF();
    }

    public mc2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                this.c = true;
                setBackgroundColor(-15066598);
                TextView textView = new TextView(context);
                this.d = textView;
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(-1);
                textView.setGravity(17);
                textView.setBackground(jwb.f0(-12763843, 0, -1));
                textView.setPadding(am.M(20.0f), 0, am.M(20.0f), 0);
                textView.setText(jh6.M0(2131752564, null).toUpperCase());
                textView.setTypeface(am.o());
                addView(textView, b1f.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(jwb.f0(-12763843, 0, -1));
                textView2.setPadding(am.M(20.0f), 0, am.M(20.0f), 0);
                textView2.setText(jh6.M0(2131745290, null).toUpperCase());
                textView2.setTypeface(am.o());
                addView(textView2, b1f.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(am.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(2131232559);
                textView3.setMinWidth(am.M(23.0f));
                textView3.setPadding(am.M(8.0f), 0, am.M(8.0f), am.M(1.0f));
                addView(textView3, b1f.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                return;
            default:
                return;
        }
    }

    public mc2(nzc nzcVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.e = nzcVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
