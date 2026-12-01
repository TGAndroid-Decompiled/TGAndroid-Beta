package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ncc extends ViewGroup {
    public final t28 a;
    public final pcc b;

    public ncc(pcc pccVar, Context context, t28 t28Var) {
        super(context);
        this.b = pccVar;
        this.a = t28Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        pcc pccVar = this.b;
        aVar = ((e) pccVar).actionBar;
        aVar2 = ((e) pccVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) pccVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        m81 m81Var = pccVar.E;
        m81Var.layout(0, 0, m81Var.getMeasuredWidth(), pccVar.E.getMeasuredHeight());
        t28 t28Var = this.a;
        t28Var.layout(0, 0, t28Var.getMeasuredWidth(), t28Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        pcc pccVar = this.b;
        aVar = ((e) pccVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        m81 m81Var = pccVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) pccVar).actionBar;
        m81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
