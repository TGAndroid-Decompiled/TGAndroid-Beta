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
public final class hk9 extends FrameLayout implements ssb, arb {
    public final vsb a;
    public final ev8 b;
    public final AnimatedArrowDrawable c;
    public final tk9 d;
    public final Paint e;
    public xk0 f;
    public nm9 h;
    public boolean n;

    public hk9(Context context, vsb vsbVar) {
        super(context);
        this.e = new Paint();
        this.a = vsbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(zsb.v0(zsb.ul, vsbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new in(this, (byte) 9));
        ev8 ev8Var = new ev8((byte) 1, context, this);
        this.b = ev8Var;
        ev8Var.setOnClickListener(new ds8(this, (byte) 9));
        addView(ev8Var, rxe.e(53, -1, 51));
        tk9 tk9Var = new tk9(context, vsbVar);
        this.d = tk9Var;
        tk9Var.setAllowNewlines(false);
        tk9Var.setTextSize(1, sja.S0);
        tk9Var.setHint(ue6.M0(2131754003, null));
        tk9Var.setPadding(0, gl.M(14.0f), 0, gl.M(12.66f));
        tk9Var.setListener(new ek9(this));
        tk9Var.setDelegate(new cg9(this, (byte) 2));
        addView(tk9Var, rxe.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.ul));
        hashSet.add(Integer.valueOf(zsb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        brb brbVar;
        nm9 nm9Var = this.h;
        if (nm9Var != null) {
            brbVar = nm9Var.a.getTextSelectionHelper();
        } else {
            brbVar = null;
        }
        if (brbVar != null) {
            tk9 tk9Var = this.d;
            if (tk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(tk9Var.getPaddingLeft() + tk9Var.getLeft(), tk9Var.getPaddingTop() + tk9Var.getTop());
                brbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public tk9 getEditText() {
        return this.d;
    }

    public xk0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        tk9 tk9Var = this.d;
        Layout layout = tk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new fk9(this, layout, tk9Var.getPaddingLeft() + tk9Var.getLeft(), tk9Var.getPaddingTop() + tk9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xk0 xk0Var = this.f;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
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
        int i = zsb.ul;
        vsb vsbVar = this.a;
        int v0 = zsb.v0(i, vsbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(zsb.v0(zsb.wl, vsbVar));
    }
}
