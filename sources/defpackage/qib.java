package defpackage;

import android.view.View;
public final class qib implements View.OnClickListener {
    public final byte a;
    public final vib b;

    public qib(vib vibVar, byte b) {
        this.a = b;
        this.b = vibVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vib vibVar = this.b;
        switch (b) {
            case 0:
                vibVar.U0();
                return;
            default:
                vibVar.X0();
                return;
        }
    }
}
