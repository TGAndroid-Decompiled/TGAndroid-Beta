package defpackage;

import android.view.View;
public final class lda implements View.OnClickListener {
    public final byte a;
    public final pda b;

    public lda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                pdaVar.V1.clear();
                pdaVar.P1.d.b(true);
                pdaVar.e1(true, false);
                return;
            default:
                pdaVar.Z0(false);
                return;
        }
    }
}
