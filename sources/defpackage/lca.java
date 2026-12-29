package defpackage;

import android.view.View;
public final class lca implements View.OnClickListener {
    public final byte a;
    public final qca b;

    public lca(qca qcaVar, byte b) {
        this.a = b;
        this.b = qcaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                qcaVar.Y1.clear();
                qcaVar.S1.d.b(true);
                qcaVar.e1(true, false);
                return;
            default:
                qcaVar.Z0(false);
                return;
        }
    }
}
