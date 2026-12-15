package defpackage;

import android.view.View;
public final class gib implements View.OnClickListener {
    public final byte a;
    public final lib b;

    public gib(lib libVar, byte b) {
        this.a = b;
        this.b = libVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lib libVar = this.b;
        switch (b) {
            case 0:
                libVar.U0();
                return;
            default:
                libVar.X0();
                return;
        }
    }
}
