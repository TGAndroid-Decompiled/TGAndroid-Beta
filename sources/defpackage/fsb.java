package defpackage;

import android.view.View;
public final class fsb implements View.OnClickListener {
    public final byte a;
    public final ksb b;

    public fsb(ksb ksbVar, byte b) {
        this.a = b;
        this.b = ksbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ksb ksbVar = this.b;
        switch (b) {
            case 0:
                ksbVar.V0();
                return;
            default:
                ksbVar.Y0();
                return;
        }
    }
}
