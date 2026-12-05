package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class t16 extends FrameLayout implements evb {
    public final gta a;
    public final hd0 b;
    public boolean c;
    public int d;
    public final u16 e;

    public t16(u16 u16Var, Context context) {
        super(context);
        this.e = u16Var;
        int i = lvb.i6;
        this.d = lvb.w0(null, i, false);
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        gtaVar.setTextSize(16);
        gtaVar.setEllipsizeByGradient(true);
        gtaVar.setRightPadding(pl.M(68.0f));
        jwb.W(gtaVar, lvb.j5, null);
        addView(gtaVar, j0f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        hd0 hd0Var = new hd0(context, false);
        this.b = hd0Var;
        hd0Var.a.a = true;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(22.0f));
        addView(hd0Var, j0f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(lvb.Y(lvb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        gta gtaVar = this.a;
        gtaVar.setVisibility(8);
        super.onMeasure(i, i2);
        gtaVar.setVisibility(0);
        gtaVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int w0 = lvb.w0(null, lvb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                lvb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
