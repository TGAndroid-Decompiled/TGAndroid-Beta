package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class i16 extends FrameLayout implements otb {
    public final tra a;
    public final gd0 b;
    public boolean c;
    public int d;
    public final j16 e;

    public i16(j16 j16Var, Context context) {
        super(context);
        this.e = j16Var;
        int i = wtb.i6;
        this.d = wtb.w0(null, i, false);
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setTextSize(16);
        traVar.setEllipsizeByGradient(true);
        traVar.setRightPadding(ol.M(68.0f));
        uub.W(traVar, wtb.j5, null);
        addView(traVar, sye.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        gd0 gd0Var = new gd0(context, false);
        this.b = gd0Var;
        gd0Var.a.a = true;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(22.0f));
        addView(gd0Var, sye.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(wtb.Y(wtb.w0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        tra traVar = this.a;
        traVar.setVisibility(8);
        super.onMeasure(i, i2);
        traVar.setVisibility(0);
        traVar.getLayoutParams().width = getMeasuredWidth();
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
            int w0 = wtb.w0(null, wtb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                wtb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
