package defpackage;

import android.view.View;
public final class ugb implements View.OnClickListener {
    public final byte a;
    public final zgb b;

    public ugb(zgb zgbVar, byte b) {
        this.a = b;
        this.b = zgbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                zgbVar.V0();
                return;
            default:
                zgbVar.Y0();
                return;
        }
    }
}
