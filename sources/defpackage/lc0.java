package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class lc0 extends View {
    public jc0 a;
    public final mn b;
    public boolean c;
    public boolean d;
    public final g35 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final oc0 x;

    public lc0(oc0 oc0Var, Context context) {
        super(context);
        this.x = oc0Var;
        mn mnVar = new mn(400L, hm.H);
        this.b = mnVar;
        this.e = new g35();
        mnVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }
}
