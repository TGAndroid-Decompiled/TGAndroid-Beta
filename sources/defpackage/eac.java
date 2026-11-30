package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class eac extends ViewGroup {
    public final m08 a;
    public final gac b;

    public eac(gac gacVar, Context context, m08 m08Var) {
        super(context);
        this.b = gacVar;
        this.a = m08Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        a aVar2;
        a aVar3;
        gac gacVar = this.b;
        aVar = ((e) gacVar).actionBar;
        aVar2 = ((e) gacVar).actionBar;
        int measuredWidth = aVar2.getMeasuredWidth();
        aVar3 = ((e) gacVar).actionBar;
        aVar.layout(0, 0, measuredWidth, aVar3.getMeasuredHeight());
        b81 b81Var = gacVar.E;
        b81Var.layout(0, 0, b81Var.getMeasuredWidth(), gacVar.E.getMeasuredHeight());
        m08 m08Var = this.a;
        m08Var.layout(0, 0, m08Var.getMeasuredWidth(), m08Var.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gac gacVar = this.b;
        aVar = ((e) gacVar).actionBar;
        aVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        b81 b81Var = gacVar.E;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        aVar2 = ((e) gacVar).actionBar;
        b81Var.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(gl.M(3.0f) + aVar2.getMeasuredHeight(), 1073741824));
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
        setMeasuredDimension(size, size2);
    }
}
