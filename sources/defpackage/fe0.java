package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class fe0 extends View {
    public de0 a;
    public final io b;
    public boolean c;
    public boolean d;
    public final jd5 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final ie0 x;

    public fe0(ie0 ie0Var, Context context) {
        super(context);
        this.x = ie0Var;
        io ioVar = new io(400L, cn.H);
        this.b = ioVar;
        this.e = new jd5();
        ioVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.S, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }
}
