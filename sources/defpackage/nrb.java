package defpackage;

import android.view.View;
public final class nrb implements View.OnClickListener {
    public final byte a;
    public final srb b;

    public nrb(srb srbVar, byte b) {
        this.a = b;
        this.b = srbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        srb srbVar = this.b;
        switch (b) {
            case 0:
                srbVar.V0();
                return;
            default:
                srbVar.Y0();
                return;
        }
    }
}
