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
public final class bl9 extends FrameLayout implements ptb, yrb {
    public final stb a;
    public final yv8 b;
    public final AnimatedArrowDrawable c;
    public final nl9 d;
    public final Paint e;
    public kl0 f;
    public gn9 h;
    public boolean n;

    public bl9(Context context, stb stbVar) {
        super(context);
        this.e = new Paint();
        this.a = stbVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(wtb.v0(wtb.ul, stbVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new wn(this, (byte) 9));
        yv8 yv8Var = new yv8((byte) 1, context, this);
        this.b = yv8Var;
        yv8Var.setOnClickListener(new xs8(this, (byte) 9));
        addView(yv8Var, sye.e(53, -1, 51));
        nl9 nl9Var = new nl9(context, stbVar);
        this.d = nl9Var;
        nl9Var.setAllowNewlines(false);
        nl9Var.setTextSize(1, mka.R0);
        nl9Var.setHint(qf6.M0(2131754003, null));
        nl9Var.setPadding(0, pl.M(14.0f), 0, pl.M(12.66f));
        nl9Var.setListener(new yk9(this));
        nl9Var.setDelegate(new jk9(this, (byte) 1));
        addView(nl9Var, sye.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.ul));
        hashSet.add(Integer.valueOf(wtb.wl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zrb zrbVar;
        gn9 gn9Var = this.h;
        if (gn9Var != null) {
            zrbVar = gn9Var.a.getTextSelectionHelper();
        } else {
            zrbVar = null;
        }
        if (zrbVar != null) {
            nl9 nl9Var = this.d;
            if (nl9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(nl9Var.getPaddingLeft() + nl9Var.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop());
                zrbVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public nl9 getEditText() {
        return this.d;
    }

    public kl0 getRow() {
        return this.f;
    }

    @Override
    public final void k(ArrayList arrayList) {
        nl9 nl9Var = this.d;
        Layout layout = nl9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new zk9(this, layout, nl9Var.getPaddingLeft() + nl9Var.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop()));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kl0 kl0Var = this.f;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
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
        stb stbVar = this.a;
        int v0 = wtb.v0(i, stbVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(v0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(wtb.v0(wtb.wl, stbVar));
    }
}
