package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class cv extends View implements j4c, cx {
    public final bu5 a;
    public final dy b;
    public ax c;
    public ax d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public cv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        bu5 bu5Var = this.a;
        bu5Var.getClass();
        int M = cm.M(18.0f);
        ax axVar = this.c;
        if (axVar != null) {
            i = Math.min(Integer.MAX_VALUE, (axVar.m() + axVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            i = Math.min(i, (axVar2.m() + axVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return wz8.h(bu5Var, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        bu5 bu5Var = this.a;
        bu5Var.getClass();
        int M = cm.M(18.0f);
        ax axVar = this.c;
        if (axVar != null) {
            i = Math.max(Integer.MIN_VALUE, axVar.n() + axVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            i = Math.max(i, axVar2.n() + axVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return wz8.D(bu5Var, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        ax axVar = this.d;
        bu5 bu5Var = this.a;
        if (axVar != null) {
            int o = axVar.o() + axVar.s;
            bu5Var.getClass();
            return cm.M(18.0f) + o;
        }
        ax axVar2 = this.c;
        if (axVar2 != null) {
            int o2 = axVar2.o() + axVar2.s;
            bu5Var.getClass();
            return cm.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return wz8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.d;
        if (axVar2 != null) {
            axVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        ax axVar = this.c;
        bu5 bu5Var = this.a;
        int i = 0;
        if (axVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(bu5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(bu5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        dy dyVar = this.b;
        if (dyVar != null && dyVar.K) {
            int measuredWidth = getMeasuredWidth() - cm.M(20.0f);
            canvas.drawRect(measuredWidth, cm.M(6.0f), cm.M(2.0f) + measuredWidth, getMeasuredHeight() - cm.M(6.0f), o.v1);
        } else {
            bu5Var.getClass();
            bu5Var.getClass();
            canvas.drawRect(cm.M((this.n.level * 14) + 18), cm.M(6.0f), cm.M((this.n.level * 14) + 20), getMeasuredHeight() - cm.M(6.0f), o.v1);
        }
        o.r(canvas, bu5Var, this.n, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ax axVar = this.c;
        dy dyVar = this.b;
        bu5 bu5Var = this.a;
        if (axVar != null && (g2 = o.g(bu5Var, dyVar, axVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ax axVar2 = this.d;
        if (axVar2 != null && (g = o.g(bu5Var, dyVar, axVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) on6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cv cvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        bu5 bu5Var = this.a;
        bu5Var.getClass();
        this.h = cm.M(8.0f);
        if (this.n != null) {
            int h = wz8.h(bu5Var, 50.0f, size);
            int i4 = this.n.level;
            if (i4 > 0) {
                h -= cm.M(i4 * 14);
            }
            int i5 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            cvVar = this;
            ax m = o.m(this.a, cvVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            cvVar.c = m;
            if (m != null) {
                bu5Var.getClass();
                i3 = cvVar.c.d.getHeight() + cm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = cvVar.n.level;
            dy dyVar = cvVar.b;
            if (i6 > 0) {
                if (dyVar != null && dyVar.K) {
                    cvVar.f = cm.M((i6 * 14) + 14);
                } else {
                    cvVar.f = wz8.D(bu5Var, 32.0f, cm.M(i6 * 14));
                }
            } else if (dyVar != null && dyVar.K) {
                cvVar.f = cm.M(14.0f);
            } else {
                bu5Var.getClass();
                cvVar.f = cm.M(32.0f);
            }
            int D = wz8.D(bu5Var, 8.0f, i3);
            cvVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = cvVar.n;
            ax m2 = o.m(cvVar.a, cvVar, null, pageblockblockquote2.caption, i5, D, pageblockblockquote2, cvVar.b);
            cvVar.d = m2;
            if (m2 != null) {
                bu5Var.getClass();
                i3 += cvVar.d.d.getHeight() + cm.M(8.0f);
            }
            if (i3 != 0) {
                i3 = wz8.D(bu5Var, 8.0f, i3);
            }
            ax axVar = cvVar.c;
            if (axVar != null) {
                axVar.s = cvVar.f;
                axVar.w = cvVar.h;
            }
            ax axVar2 = cvVar.d;
            if (axVar2 != null) {
                axVar2.s = cvVar.f;
                axVar2.w = cvVar.e;
            }
        } else {
            cvVar = this;
            i3 = 1;
        }
        cvVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            if (!o.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockBlockquote pageblockblockquote) {
        this.n = pageblockblockquote;
        requestLayout();
    }
}
