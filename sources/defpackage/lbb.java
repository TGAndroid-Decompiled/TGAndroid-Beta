package defpackage;

import android.view.View;
public final class lbb implements View.OnClickListener {
    public final byte a;
    public final qbb b;

    public lbb(qbb qbbVar, byte b) {
        this.a = b;
        this.b = qbbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                qbbVar.V0();
                return;
            default:
                qbbVar.Y0();
                return;
        }
    }
}
