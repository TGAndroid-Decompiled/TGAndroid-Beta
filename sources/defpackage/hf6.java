package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class hf6 extends RelativeLayout {
    public b36 a;
    public boolean b;
    public final LaunchActivity c;

    public hf6(LaunchActivity launchActivity, LaunchActivity launchActivity2) {
        super(launchActivity2);
        this.c = launchActivity;
        this.a = b36.e;
        g75 g75Var = new g75(this, (byte) 27);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(this, g75Var);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ActionBarLayout actionBarLayout = this.c.t0;
        if (actionBarLayout != null) {
            actionBarLayout.P(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        LaunchActivity launchActivity = this.c;
        if (!launchActivity.Q0) {
            b36 b36Var = this.a;
            int o1 = cn.o1(measuredWidth, b36Var.a, b36Var.c);
            launchActivity.s0.getView().layout(0, 0, launchActivity.s0.getView().getMeasuredWidth(), launchActivity.s0.getView().getMeasuredHeight());
            launchActivity.u0.getView().layout(o1, 0, launchActivity.u0.getView().getMeasuredWidth() + o1, launchActivity.u0.getView().getMeasuredHeight());
        } else {
            launchActivity.s0.getView().layout(0, 0, launchActivity.s0.getView().getMeasuredWidth(), launchActivity.s0.getView().getMeasuredHeight());
        }
        int measuredWidth2 = (measuredWidth - launchActivity.t0.getView().getMeasuredWidth()) / 2;
        int M = cn.M(8.0f) + this.a.b;
        launchActivity.t0.getView().layout(measuredWidth2, M, launchActivity.t0.getView().getMeasuredWidth() + measuredWidth2, launchActivity.t0.getView().getMeasuredHeight() + M);
        ac1 ac1Var = launchActivity.x0;
        ac1Var.layout(0, 0, ac1Var.getMeasuredWidth(), launchActivity.x0.getMeasuredHeight());
        FrameLayout frameLayout = launchActivity.w0;
        frameLayout.layout(0, 0, frameLayout.getMeasuredWidth(), launchActivity.w0.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        this.b = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        String str = LaunchActivity.J1;
        boolean z2 = cn.E;
        LaunchActivity launchActivity = this.c;
        if (!z2 && (!cn.R1() || launchActivity.getResources().getConfiguration().orientation == 2)) {
            z = true;
        } else {
            z = false;
        }
        if (z == launchActivity.Q0 && !launchActivity.R0) {
            launchActivity.R0 = true;
            cn.g3(new u46(this, (byte) 7));
        }
        if (!launchActivity.Q0) {
            b36 b36Var = this.a;
            int o1 = cn.o1(size, b36Var.a, b36Var.c);
            launchActivity.s0.getView().measure(View.MeasureSpec.makeMeasureSpec(o1, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            launchActivity.u0.getView().measure(View.MeasureSpec.makeMeasureSpec(size - o1, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        } else {
            launchActivity.s0.getView().measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        launchActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        launchActivity.w0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ViewGroup view = launchActivity.t0.getView();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(500.0f), size - cn.M(16.0f)), 1073741824);
        b36 b36Var2 = this.a;
        view.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((size2 - b36Var2.b) - b36Var2.d) - cn.M(16.0f), 1073741824));
        this.b = false;
    }

    @Override
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
