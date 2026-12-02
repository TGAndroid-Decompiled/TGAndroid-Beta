package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ndc extends ViewGroup {
    public final n38 a;
    public final pdc b;

    public ndc(pdc pdcVar, Context context, n38 n38Var) {
        super(context);
        this.b = pdcVar;
        this.a = n38Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        pdc pdcVar = this.b;
        aVar = ((e) pdcVar).actionBar;
        aVar2 = ((e) pdcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) pdcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        y81 y81Var = pdcVar.E;
        y81Var.layout(0, 0, y81Var.getMeasuredWidth(), pdcVar.E.getMeasuredHeight());
        n38 n38Var = this.a;
        n38Var.layout(0, 0, n38Var.getMeasuredWidth(), n38Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        pdc pdcVar = this.b;
        aVar = ((e) pdcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        y81 y81Var = pdcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) pdcVar).actionBar;
        y81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
