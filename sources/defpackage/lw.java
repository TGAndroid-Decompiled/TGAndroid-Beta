package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.o;
public final class lw extends View implements Drawable.Callback, ppd {
    public final zu5 a;
    public final bz b;
    public yx c;
    public int d;
    public int e;
    public final AnimatedArrowDrawable f;
    public TL_iv.pageBlockDetails h;

    public lw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
        this.f = new AnimatedArrowDrawable(ord.v0(null, ord.s6, false), true);
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h == null) {
            return;
        }
        canvas.save();
        zu5 zu5Var = this.a;
        zu5Var.getClass();
        canvas.translate(an.M(18.0f), ((getMeasuredHeight() - an.M(13.0f)) - 1) / 2);
        this.f.draw(canvas);
        canvas.restore();
        if (this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(zu5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        float measuredHeight = getMeasuredHeight() - 1;
        canvas.drawLine(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight, o.w1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        CharSequence g;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        yx yxVar = this.c;
        if (yxVar != null && (g = o.g(this.a, this.b, yxVar)) != null) {
            spannableStringBuilder.append(g).append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) qo6.M0(2131754864, null)).append((CharSequence) ", ");
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        if (pageblockdetails != null && pageblockdetails.open) {
            i = 2131754861;
        } else {
            i = 2131754865;
        }
        spannableStringBuilder.append((CharSequence) qo6.M0(i, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lw lwVar;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(39.0f);
        this.d = an.M(50.0f);
        this.e = an.M(11.0f) + 1;
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        if (pageblockdetails != null) {
            TL_iv.RichText richText = pageblockdetails.title;
            zu5 zu5Var = this.a;
            int i3 = g19.i(zu5Var, 54.0f, size);
            TL_iv.pageBlockDetails pageblockdetails2 = this.h;
            bz bzVar = this.b;
            if (bzVar != null && bzVar.K) {
                alignment = xjb.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            lwVar = this;
            yx n = o.n(zu5Var, lwVar, null, richText, i3, 0, pageblockdetails2, alignment, 0, this.b);
            lwVar.c = n;
            if (n != null) {
                M = Math.max(M, lwVar.c.d.getHeight() + an.M(21.0f));
                int M2 = ((an.M(21.0f) + lwVar.c.d.getHeight()) - lwVar.c.d.getHeight()) / 2;
                lwVar.e = M2;
                yx yxVar = lwVar.c;
                yxVar.s = lwVar.d;
                yxVar.w = M2;
            }
        } else {
            lwVar = this;
        }
        lwVar.setMeasuredDimension(size, M + 1);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockDetails pageblockdetails) {
        float f;
        this.h = pageblockdetails;
        if (pageblockdetails.open) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        AnimatedArrowDrawable animatedArrowDrawable = this.f;
        animatedArrowDrawable.setAnimationProgress(f);
        animatedArrowDrawable.setCallback(this);
        requestLayout();
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
