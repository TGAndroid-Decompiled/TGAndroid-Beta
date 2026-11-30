package defpackage;

import android.view.View;
public final class jcb implements View.OnClickListener {
    public final byte a;
    public final ocb b;

    public jcb(ocb ocbVar, byte b) {
        this.a = b;
        this.b = ocbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ocb ocbVar = this.b;
        switch (b) {
            case 0:
                ocbVar.a1();
                return;
            default:
                ocbVar.d1();
                return;
        }
    }
}
