package defpackage;

import android.content.Context;
public final class fla extends ola {
    public final gla O;

    public fla(gla glaVar, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.O = glaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        gla glaVar = this.O;
        glaVar.j2 = cn.M(78.0f) + measuredHeight;
        glaVar.i2.G();
    }
}
