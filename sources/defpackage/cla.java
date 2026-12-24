package defpackage;

import android.view.View;
public final class cla implements View.OnClickListener {
    public final byte a;
    public final gla b;

    public cla(gla glaVar, byte b) {
        this.a = b;
        this.b = glaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                glaVar.Y1.clear();
                glaVar.S1.d.b(true);
                glaVar.e1(true, false);
                return;
            default:
                glaVar.Z0(false);
                return;
        }
    }
}
