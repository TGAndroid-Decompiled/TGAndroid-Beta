package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class tc0 extends View {
    public rc0 a;
    public final gn b;
    public boolean c;
    public boolean d;
    public final r65 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final wc0 x;

    public tc0(wc0 wc0Var, Context context) {
        super(context);
        this.x = wc0Var;
        gn gnVar = new gn(400L, bm.H);
        this.b = gnVar;
        this.e = new r65();
        gnVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
