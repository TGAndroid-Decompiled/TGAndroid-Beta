package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class ic0 extends View {
    public gc0 a;
    public final tm b;
    public boolean c;
    public boolean d;
    public final y45 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final lc0 x;

    public ic0(lc0 lc0Var, Context context) {
        super(context);
        this.x = lc0Var;
        tm tmVar = new tm(400L, ol.H);
        this.b = tmVar;
        this.e = new y45();
        tmVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }
}
