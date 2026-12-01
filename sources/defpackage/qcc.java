package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class qcc extends ViewGroup {
    public final w28 a;
    public final scc b;

    public qcc(scc sccVar, Context context, w28 w28Var) {
        super(context);
        this.b = sccVar;
        this.a = w28Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        scc sccVar = this.b;
        aVar = ((e) sccVar).actionBar;
        aVar2 = ((e) sccVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) sccVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        m81 m81Var = sccVar.E;
        m81Var.layout(0, 0, m81Var.getMeasuredWidth(), sccVar.E.getMeasuredHeight());
        w28 w28Var = this.a;
        w28Var.layout(0, 0, w28Var.getMeasuredWidth(), w28Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        scc sccVar = this.b;
        aVar = ((e) sccVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        m81 m81Var = sccVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) sccVar).actionBar;
        m81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
