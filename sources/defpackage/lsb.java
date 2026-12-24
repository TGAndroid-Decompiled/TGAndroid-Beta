package defpackage;

import android.view.View;
public final class lsb implements View.OnClickListener {
    public final byte a;
    public final qsb b;

    public lsb(qsb qsbVar, byte b) {
        this.a = b;
        this.b = qsbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qsb qsbVar = this.b;
        switch (b) {
            case 0:
                qsbVar.V0();
                return;
            default:
                qsbVar.Y0();
                return;
        }
    }
}
