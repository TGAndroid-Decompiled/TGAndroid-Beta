package defpackage;

import android.view.View;
public final class vfb implements View.OnClickListener {
    public final byte a;
    public final agb b;

    public vfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                agbVar.U0();
                return;
            default:
                agbVar.X0();
                return;
        }
    }
}
