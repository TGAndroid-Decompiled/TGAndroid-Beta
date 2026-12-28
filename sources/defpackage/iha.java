package defpackage;

import android.view.View;
public final class iha implements View.OnClickListener {
    public final byte a;
    public final aqb b;
    public final lha c;

    public iha(lha lhaVar, aqb aqbVar, byte b) {
        this.a = b;
        this.c = lhaVar;
        this.b = aqbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        aqb aqbVar = this.b;
        lha lhaVar = this.c;
        switch (b) {
            case 0:
                lhaVar.z0(aqbVar.country);
                return;
            default:
                lhaVar.z0(aqbVar.ip);
                return;
        }
    }
}
