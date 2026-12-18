package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class fd0 extends View {
    public dd0 a;
    public final hn b;
    public boolean c;
    public boolean d;
    public final ac5 e;
    public Drawable f;
    public Drawable h;
    public boolean n;
    public Paint r;
    public Paint s;
    public boolean w;
    public final id0 x;

    public fd0(id0 id0Var, Context context) {
        super(context);
        this.x = id0Var;
        hn hnVar = new hn(400L, cm.H);
        this.b = hnVar;
        this.e = new ac5();
        hnVar.a = this;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd0.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.x.S, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }
}
