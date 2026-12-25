package defpackage;

import android.view.View;
public final class lfa implements View.OnClickListener {
    public final byte a;
    public final qfa b;

    public lfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                if (qfaVar.d0 == null) {
                    qfaVar.dismiss();
                    return;
                }
                return;
            default:
                qfaVar.dismiss();
                return;
        }
    }
}
