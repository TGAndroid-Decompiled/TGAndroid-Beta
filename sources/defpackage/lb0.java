package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class lb0 extends View {
    public jb0 a;
    public final lm b;
    public boolean c;
    public boolean d;
    public final l25 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final ob0 x;

    public lb0(ob0 ob0Var, Context context) {
        super(context);
        this.x = ob0Var;
        lm lmVar = new lm(400L, gl.H);
        this.b = lmVar;
        this.e = new l25();
        lmVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.Q, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }
}
