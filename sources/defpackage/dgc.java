package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class dgc extends ViewGroup {
    public final j68 a;
    public final fgc b;

    public dgc(fgc fgcVar, Context context, j68 j68Var) {
        super(context);
        this.b = fgcVar;
        this.a = j68Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        fgc fgcVar = this.b;
        aVar = ((e) fgcVar).actionBar;
        aVar2 = ((e) fgcVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) fgcVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        k91 k91Var = fgcVar.E;
        k91Var.layout(0, 0, k91Var.getMeasuredWidth(), fgcVar.E.getMeasuredHeight());
        j68 j68Var = this.a;
        j68Var.layout(0, 0, j68Var.getMeasuredWidth(), j68Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        fgc fgcVar = this.b;
        aVar = ((e) fgcVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        k91 k91Var = fgcVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) fgcVar).actionBar;
        k91Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
