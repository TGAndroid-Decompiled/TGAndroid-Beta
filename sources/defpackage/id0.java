package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class id0 extends View {
    public gd0 a;
    public final un b;
    public boolean c;
    public boolean d;
    public final g65 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final ld0 x;

    public id0(ld0 ld0Var, Context context) {
        super(context);
        this.x = ld0Var;
        un unVar = new un(400L, pm.H);
        this.b = unVar;
        this.e = new g65();
        unVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.S, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }
}
