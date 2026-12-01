package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class scc extends ViewGroup {
    public final x28 a;
    public final ucc b;

    public scc(ucc uccVar, Context context, x28 x28Var) {
        super(context);
        this.b = uccVar;
        this.a = x28Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        ucc uccVar = this.b;
        aVar = ((e) uccVar).actionBar;
        aVar2 = ((e) uccVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) uccVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        m81 m81Var = uccVar.E;
        m81Var.layout(0, 0, m81Var.getMeasuredWidth(), uccVar.E.getMeasuredHeight());
        x28 x28Var = this.a;
        x28Var.layout(0, 0, x28Var.getMeasuredWidth(), x28Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ucc uccVar = this.b;
        aVar = ((e) uccVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        m81 m81Var = uccVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) uccVar).actionBar;
        m81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
