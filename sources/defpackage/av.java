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
public final class av extends View implements Drawable.Callback, yrb {
    public final sm5 a;
    public final px b;
    public nw c;
    public int d;
    public int e;
    public final AnimatedArrowDrawable f;
    public TL_iv.pageBlockDetails h;

    public av(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
        this.f = new AnimatedArrowDrawable(xtb.w0(null, xtb.y6, false), true);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h == null) {
            return;
        }
        canvas.save();
        sm5 sm5Var = this.a;
        sm5Var.getClass();
        canvas.translate(ol.M(18.0f), ((getMeasuredHeight() - ol.M(13.0f)) - 1) / 2);
        this.f.draw(canvas);
        canvas.restore();
        if (this.c != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(sm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        float measuredHeight = getMeasuredHeight() - 1;
        canvas.drawLine(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight, o.t1);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        CharSequence g;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        nw nwVar = this.c;
        if (nwVar != null && (g = o.g(this.a, this.b, nwVar)) != null) {
            spannableStringBuilder.append(g).append((CharSequence) ", ");
        }
        spannableStringBuilder.append((CharSequence) pf6.M0(2131754864, null)).append((CharSequence) ", ");
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        if (pageblockdetails != null && pageblockdetails.open) {
            i = 2131754861;
        } else {
            i = 2131754865;
        }
        spannableStringBuilder.append((CharSequence) pf6.M0(i, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        av avVar;
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(39.0f);
        this.d = ol.M(50.0f);
        this.e = ol.M(11.0f) + 1;
        TL_iv.pageBlockDetails pageblockdetails = this.h;
        if (pageblockdetails != null) {
            TL_iv.RichText richText = pageblockdetails.title;
            sm5 sm5Var = this.a;
            int h = op8.h(sm5Var, 54.0f, size);
            TL_iv.pageBlockDetails pageblockdetails2 = this.h;
            px pxVar = this.b;
            if (pxVar != null && pxVar.H) {
                alignment = g6b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            avVar = this;
            nw n = o.n(sm5Var, avVar, null, richText, h, 0, pageblockdetails2, alignment, 0, this.b);
            avVar.c = n;
            if (n != null) {
                M = Math.max(M, avVar.c.d.getHeight() + ol.M(21.0f));
                int M2 = ((ol.M(21.0f) + avVar.c.d.getHeight()) - avVar.c.d.getHeight()) / 2;
                avVar.e = M2;
                nw nwVar = avVar.c;
                nwVar.s = avVar.d;
                nwVar.w = M2;
            }
        } else {
            avVar = this;
        }
        avVar.setMeasuredDimension(size, M + 1);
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
