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
public final class ji9 extends FrameLayout implements tqb, bpb {
    public final wqb a;
    public final fi9 b;
    public final AnimatedArrowDrawable c;
    public final vi9 d;
    public final Paint e;
    public ml0 f;
    public qk9 h;
    public boolean n;

    public ji9(Context context, wqb wqbVar) {
        super(context);
        this.e = new Paint();
        this.a = wqbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(brb.v0(brb.ul, wqbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new ko(this, (byte) 9));
        fi9 fi9Var = new fi9((byte) 0, context, this);
        this.b = fi9Var;
        fi9Var.setOnClickListener(new uo8(this, (byte) 12));
        addView(fi9Var, dve.e(53, -1, 51));
        vi9 vi9Var = new vi9(context, wqbVar);
        this.d = vi9Var;
        vi9Var.setAllowNewlines(false);
        vi9Var.setTextSize(1, rha.S0);
        vi9Var.setHint(nd6.M0(2131753979, null));
        vi9Var.setPadding(0, hm.L(14.0f), 0, hm.L(12.66f));
        vi9Var.setListener(new gi9(this));
        vi9Var.setDelegate(new y89(this, (byte) 4));
        addView(vi9Var, dve.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.ul));
        hashSet.add(Integer.valueOf(brb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        cpb cpbVar;
        qk9 qk9Var = this.h;
        if (qk9Var != null) {
            cpbVar = qk9Var.a.getTextSelectionHelper();
        } else {
            cpbVar = null;
        }
        if (cpbVar != null) {
            vi9 vi9Var = this.d;
            if (vi9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(vi9Var.getPaddingLeft() + vi9Var.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop());
                cpbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public vi9 getEditText() {
        return this.d;
    }

    public ml0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        vi9 vi9Var = this.d;
        Layout layout = vi9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new hi9(this, layout, vi9Var.getPaddingLeft() + vi9Var.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ml0 ml0Var = this.f;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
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
        int i = brb.ul;
        wqb wqbVar = this.a;
        int v0 = brb.v0(i, wqbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(brb.v0(brb.wl, wqbVar));
    }
}
