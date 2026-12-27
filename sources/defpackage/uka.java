package defpackage;

import android.view.View;
public final class uka implements View.OnClickListener {
    public final byte a;
    public final yka b;

    public uka(yka ykaVar, byte b) {
        this.a = b;
        this.b = ykaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                ykaVar.Y1.clear();
                ykaVar.S1.d.b(true);
                ykaVar.e1(true, false);
                return;
            default:
                ykaVar.Z0(false);
                return;
        }
    }
}
