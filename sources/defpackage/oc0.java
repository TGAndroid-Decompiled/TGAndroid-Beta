package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class oc0 extends View {
    public mc0 a;
    public final zm b;
    public boolean c;
    public boolean d;
    public final n55 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final rc0 x;

    public oc0(rc0 rc0Var, Context context) {
        super(context);
        this.x = rc0Var;
        zm zmVar = new zm(400L, ul.H);
        this.b = zmVar;
        this.e = new n55();
        zmVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }
}
