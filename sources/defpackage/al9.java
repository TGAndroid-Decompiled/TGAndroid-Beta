package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class al9 extends FrameLayout implements otb, xrb {
    public final rtb a;
    public final xv8 b;
    public final AnimatedArrowDrawable c;
    public final ml9 d;
    public final Paint e;
    public jl0 f;
    public gn9 h;
    public boolean n;

    public al9(Context context, rtb rtbVar) {
        super(context);
        this.e = new Paint();
        this.a = rtbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(wtb.v0(wtb.ul, rtbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new vn(this, (byte) 9));
        xv8 xv8Var = new xv8((byte) 1, context, this);
        this.b = xv8Var;
        xv8Var.setOnClickListener(new ws8(this, (byte) 9));
        addView(xv8Var, sye.e(53, -1, 51));
        ml9 ml9Var = new ml9(context, rtbVar);
        this.d = ml9Var;
        ml9Var.setAllowNewlines(false);
        ml9Var.setTextSize(1, lka.R0);
        ml9Var.setHint(of6.M0(2131754003, null));
        ml9Var.setPadding(0, ol.M(14.0f), 0, ol.M(12.66f));
        ml9Var.setListener(new xk9(this));
        ml9Var.setDelegate(new ik9(this, (byte) 1));
        addView(ml9Var, sye.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.ul));
        hashSet.add(Integer.valueOf(wtb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yrb yrbVar;
        gn9 gn9Var = this.h;
        if (gn9Var != null) {
            yrbVar = gn9Var.a.getTextSelectionHelper();
        } else {
            yrbVar = null;
        }
        if (yrbVar != null) {
            ml9 ml9Var = this.d;
            if (ml9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(ml9Var.getPaddingLeft() + ml9Var.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop());
                yrbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public ml9 getEditText() {
        return this.d;
    }

    public jl0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        ml9 ml9Var = this.d;
        Layout layout = ml9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new yk9(this, layout, ml9Var.getPaddingLeft() + ml9Var.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        jl0 jl0Var = this.f;
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockDetails) && ((TL_iv.pageBlockDetails) pageBlock).open) {
                return;
            }
        }
        int measuredHeight = getMeasuredHeight();
        canvas.drawRect(0.0f, measuredHeight - 1, getMeasuredWidth(), measuredHeight, this.e);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setLocked(boolean z) {
        this.d.setLocked(z);
    }

    @Override
    public final void updateColors() {
        this.d.updateColors();
        int i = wtb.ul;
        rtb rtbVar = this.a;
        int v0 = wtb.v0(i, rtbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(wtb.v0(wtb.wl, rtbVar));
    }
}
