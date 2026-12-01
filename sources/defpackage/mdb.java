package defpackage;

import android.view.View;
public final class mdb implements View.OnClickListener {
    public final byte a;
    public final rdb b;

    public mdb(rdb rdbVar, byte b) {
        this.a = b;
        this.b = rdbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rdb rdbVar = this.b;
        switch (b) {
            case 0:
                rdbVar.U0();
                return;
            default:
                rdbVar.X0();
                return;
        }
    }
}
