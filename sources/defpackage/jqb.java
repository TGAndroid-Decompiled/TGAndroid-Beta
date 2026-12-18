package defpackage;

import android.view.View;
public final class jqb implements View.OnClickListener {
    public final byte a;
    public final oqb b;

    public jqb(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                oqbVar.U0();
                return;
            default:
                oqbVar.X0();
                return;
        }
    }
}
