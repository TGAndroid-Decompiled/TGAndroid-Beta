package defpackage;

import android.view.View;
public final class egb implements View.OnClickListener {
    public final byte a;
    public final jgb b;

    public egb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                jgbVar.U0();
                return;
            default:
                jgbVar.X0();
                return;
        }
    }
}
