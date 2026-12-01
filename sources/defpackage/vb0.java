package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class vb0 extends View {
    public tb0 a;
    public final lm b;
    public boolean c;
    public boolean d;
    public final e45 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final yb0 x;

    public vb0(yb0 yb0Var, Context context) {
        super(context);
        this.x = yb0Var;
        lm lmVar = new lm(400L, gl.H);
        this.b = lmVar;
        this.e = new e45();
        lmVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }
}
