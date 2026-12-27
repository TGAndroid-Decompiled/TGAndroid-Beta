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
public final class ne2 extends FrameLayout {
    public final byte a;
    public Object b;
    public boolean c;
    public Object d;
    public Object e;

    public ne2(v86 v86Var, Context context, boolean z) {
        super(context);
        float f;
        int M;
        this.a = (byte) 2;
        this.e = v86Var;
        this.b = new TextView[2];
        this.c = !z;
        setBackground(null);
        View view = new View(context);
        this.d = view;
        if (!z) {
            view.setBackground(grd.f(ord.xi, 4.0f));
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 16.0f;
        }
        addView(view, tzg.d(-1, -1.0f, 0, 16.0f, f, 16.0f, 16.0f));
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
                qsd.X(textViewArr[i], ord.Bi, null);
                ((TextView[]) this.b)[i].setTypeface(an.o());
            } else {
                qsd.X(textViewArr[i], ord.xi, null);
            }
            ((TextView[]) this.b)[i].setImportantForAccessibility(2);
            ((TextView[]) this.b)[i].setTextSize(1, 14.0f);
            TextView textView = ((TextView[]) this.b)[i];
            if (this.c) {
                M = 0;
            } else {
                M = an.M(13.0f);
            }
            textView.setPadding(0, 0, 0, M);
            addView(((TextView[]) this.b)[i], tzg.d(-2, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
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
        ((v86) this.e).z1 = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(180L);
        animatorSet.setInterpolator(d93.g);
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textViewArr[0], property, 1.0f, 0.0f);
        TextView textView = textViewArr[0];
        float[] fArr = {0.0f, -an.M(10.0f)};
        Property property2 = View.TRANSLATION_Y;
        animatorSet.playTogether(ofFloat, ObjectAnimator.ofFloat(textView, property2, fArr), ObjectAnimator.ofFloat(textViewArr[1], property, 0.0f, 1.0f), ObjectAnimator.ofFloat(textViewArr[1], property2, an.M(10.0f), 0.0f));
        animatorSet.addListener(new jo4(this, (byte) 17));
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
                vxe vxeVar = (vxe) this.e;
                rxe rxeVar = vxeVar.b;
                if (rxeVar != null) {
                    rxeVar.e(canvas, (float[]) vxeVar.h.b);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne2.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(RadioButton.class.getName());
                accessibilityNodeInfo.setChecked(((me2) this.d).f);
                accessibilityNodeInfo.setCheckable(true);
                if (this.c) {
                    i = 2131752147;
                } else {
                    i = 2131752148;
                }
                accessibilityNodeInfo.setContentDescription(qo6.M0(i, null));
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
                qp4 qp4Var = (qp4) this.e;
                if (motionEvent.getAction() == 0 && qp4Var.q1 != 0 && motionEvent.getY() < qp4Var.q1) {
                    qp4Var.dismiss();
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
                ((qp4) this.e).B0();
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
                qp4 qp4Var = (qp4) this.e;
                cw cwVar = qp4Var.l1;
                boolean z = true;
                qp4Var.r1 = true;
                int i4 = qp4Var.v0;
                setPadding(i4, an.m, i4, 0);
                qp4Var.r1 = false;
                int M = an.M(48.0f);
                int M2 = an.M(48.0f);
                int i5 = qp4Var.u0;
                int b = (qp4Var.m1.b() * M2) + M + i5 + an.m;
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
                if (cwVar.getPaddingTop() != i5) {
                    qp4Var.r1 = true;
                    cwVar.setPadding(an.M(10.0f), i5, an.M(10.0f), 0);
                    qp4Var.r1 = false;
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(f), 1073741824));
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
                vxe vxeVar = (vxe) this.e;
                vxeVar.m0 = -1;
                vxeVar.b(vxeVar.g0, vxeVar.j0);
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
                if (!((qp4) this.e).L && super.onTouchEvent(motionEvent)) {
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
                if (!((qp4) this.e).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public ne2(qp4 qp4Var, Activity activity) {
        super(activity);
        this.a = (byte) 1;
        this.e = qp4Var;
        this.b = new RectF();
    }

    public ne2(Context context, byte b) {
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
                textView.setBackground(ord.d0(-12763843, 0, -1));
                textView.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
                textView.setText(qo6.M0(2131752532, null).toUpperCase());
                textView.setTypeface(an.o());
                addView(textView, tzg.e(-2, -1, 51));
                TextView textView2 = new TextView(context);
                this.b = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(-1);
                textView2.setGravity(17);
                textView2.setBackgroundDrawable(ord.d0(-12763843, 0, -1));
                textView2.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
                textView2.setText(qo6.M0(2131745196, null).toUpperCase());
                textView2.setTypeface(an.o());
                addView(textView2, tzg.e(-2, -1, 53));
                TextView textView3 = new TextView(context);
                this.e = textView3;
                textView3.setTypeface(an.o());
                textView3.setTextSize(1, 13.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(17);
                textView3.setBackgroundResource(2131232564);
                textView3.setMinWidth(an.M(23.0f));
                textView3.setPadding(an.M(8.0f), 0, an.M(8.0f), an.M(1.0f));
                addView(textView3, tzg.d(-2, 23.0f, 53, 0.0f, 0.0f, 7.0f, 0.0f));
                return;
            default:
                return;
        }
    }

    public ne2(vxe vxeVar, Context context) {
        super(context);
        this.a = (byte) 4;
        this.e = vxeVar;
        this.d = new Matrix();
        this.b = new float[8];
        setClipChildren(false);
        setClipToPadding(false);
    }
}
