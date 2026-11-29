package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class pac extends ViewGroup {
    public final x08 a;
    public final rac b;

    public pac(rac racVar, Context context, x08 x08Var) {
        super(context);
        this.b = racVar;
        this.a = x08Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        rac racVar = this.b;
        aVar = ((e) racVar).actionBar;
        aVar2 = ((e) racVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) racVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        b91 b91Var = racVar.E;
        b91Var.layout(0, 0, b91Var.getMeasuredWidth(), racVar.E.getMeasuredHeight());
        x08 x08Var = this.a;
        x08Var.layout(0, 0, x08Var.getMeasuredWidth(), x08Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        rac racVar = this.b;
        aVar = ((e) racVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        b91 b91Var = racVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) racVar).actionBar;
        b91Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hm.L(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
