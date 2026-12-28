package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class nd0 extends View {
    public ld0 a;
    public final sn b;
    public boolean c;
    public boolean d;
    public final a95 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final qd0 x;

    public nd0(qd0 qd0Var, Context context) {
        super(context);
        this.x = qd0Var;
        sn snVar = new sn(400L, nm.H);
        this.b = snVar;
        this.e = new a95();
        snVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.S, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }
}
