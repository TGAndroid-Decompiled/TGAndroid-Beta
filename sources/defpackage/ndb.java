package defpackage;

import android.view.View;
public final class ndb implements View.OnClickListener {
    public final byte a;
    public final tdb b;

    public ndb(tdb tdbVar, byte b) {
        this.a = b;
        this.b = tdbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        tdb tdbVar = this.b;
        switch (b) {
            case 0:
                tdbVar.U0();
                return;
            default:
                tdbVar.X0();
                return;
        }
    }
}
