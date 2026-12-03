package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class mdc extends ViewGroup {
    public final m38 a;
    public final odc b;

    public mdc(odc odcVar, Context context, m38 m38Var) {
        super(context);
        this.b = odcVar;
        this.a = m38Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        odc odcVar = this.b;
        aVar = ((e) odcVar).actionBar;
        aVar2 = ((e) odcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) odcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        y81 y81Var = odcVar.E;
        y81Var.layout(0, 0, y81Var.getMeasuredWidth(), odcVar.E.getMeasuredHeight());
        m38 m38Var = this.a;
        m38Var.layout(0, 0, m38Var.getMeasuredWidth(), m38Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        odc odcVar = this.b;
        aVar = ((e) odcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        y81 y81Var = odcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) odcVar).actionBar;
        y81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
