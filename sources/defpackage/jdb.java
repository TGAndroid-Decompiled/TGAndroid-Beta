package defpackage;

import android.view.View;
public final class jdb implements View.OnClickListener {
    public final byte a;
    public final odb b;

    public jdb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        odb odbVar = this.b;
        switch (b) {
            case 0:
                odbVar.U0();
                return;
            default:
                odbVar.X0();
                return;
        }
    }
}
