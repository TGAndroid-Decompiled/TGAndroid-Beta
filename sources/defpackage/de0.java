package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class de0 extends View {
    public be0 a;
    public final go b;
    public boolean c;
    public boolean d;
    public final dd5 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final ge0 x;

    public de0(ge0 ge0Var, Context context) {
        super(context);
        this.x = ge0Var;
        go goVar = new go(400L, an.H);
        this.b = goVar;
        this.e = new dd5();
        goVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.S, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
    }
}
