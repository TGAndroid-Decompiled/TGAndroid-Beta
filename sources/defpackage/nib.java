package defpackage;

import android.view.View;
public final class nib implements View.OnClickListener {
    public final byte a;
    public final sib b;

    public nib(sib sibVar, byte b) {
        this.a = b;
        this.b = sibVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sib sibVar = this.b;
        switch (b) {
            case 0:
                sibVar.U0();
                return;
            default:
                sibVar.X0();
                return;
        }
    }
}
