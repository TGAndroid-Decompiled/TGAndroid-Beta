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
public final class lo9 extends FrameLayout implements vxb, ewb {
    public final yxb a;
    public final pz8 b;
    public final AnimatedArrowDrawable c;
    public final yo9 d;
    public final Paint e;
    public wl0 f;
    public sq9 h;
    public boolean n;

    public lo9(Context context, yxb yxbVar) {
        super(context);
        this.e = new Paint();
        this.a = yxbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(cyb.u0(cyb.ml, yxbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        pz8 pz8Var = new pz8((byte) 2, context, this);
        this.b = pz8Var;
        pz8Var.setOnClickListener(new pu8(this, (byte) 12));
        addView(pz8Var, h3f.e(53, -1, 51));
        yo9 yo9Var = new yo9(context, yxbVar);
        this.d = yo9Var;
        yo9Var.setAllowNewlines(false);
        yo9Var.setTextSize(1, goa.S0);
        yo9Var.setHint(hi6.M0(2131754003, null));
        yo9Var.setPadding(0, bm.M(14.0f), 0, bm.M(12.66f));
        yo9Var.setListener(new io9(this));
        yo9Var.setDelegate(new tn9(this, (byte) 1));
        addView(yo9Var, h3f.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ml));
        hashSet.add(Integer.valueOf(cyb.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fwb fwbVar;
        sq9 sq9Var = this.h;
        if (sq9Var != null) {
            fwbVar = sq9Var.a.getTextSelectionHelper();
        } else {
            fwbVar = null;
        }
        if (fwbVar != null) {
            yo9 yo9Var = this.d;
            if (yo9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(yo9Var.getPaddingLeft() + yo9Var.getLeft(), yo9Var.getPaddingTop() + yo9Var.getTop());
                fwbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public yo9 getEditText() {
        return this.d;
    }

    public wl0 getRow() {
        return this.f;
    }

    @Override
    public final void j(ArrayList arrayList) {
        yo9 yo9Var = this.d;
        Layout layout = yo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new jo9(this, layout, yo9Var.getPaddingLeft() + yo9Var.getLeft(), yo9Var.getPaddingTop() + yo9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        wl0 wl0Var = this.f;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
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
        int i = cyb.ml;
        yxb yxbVar = this.a;
        int u0 = cyb.u0(i, yxbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(cyb.u0(cyb.ol, yxbVar));
    }
}
