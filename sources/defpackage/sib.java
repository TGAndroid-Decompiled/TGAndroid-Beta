package defpackage;

import android.view.View;
public final class sib implements View.OnClickListener {
    public final byte a;
    public final xib b;

    public sib(xib xibVar, byte b) {
        this.a = b;
        this.b = xibVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                xibVar.U0();
                return;
            default:
                xibVar.X0();
                return;
        }
    }
}
