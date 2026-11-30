package defpackage;

import android.view.View;
public final class cbb implements View.OnClickListener {
    public final byte a;
    public final hbb b;

    public cbb(hbb hbbVar, byte b) {
        this.a = b;
        this.b = hbbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hbb hbbVar = this.b;
        switch (b) {
            case 0:
                hbbVar.a1();
                return;
            default:
                hbbVar.d1();
                return;
        }
    }
}
