package defpackage;

import android.view.View;
public final class tva implements View.OnClickListener {
    public final byte a;
    public final sxa b;

    public tva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.e2();
                return;
            case 1:
                sxaVar.onBackPressed();
                return;
            case 2:
                sxaVar.U1(false);
                return;
            case 3:
                sxaVar.g2();
                return;
            case 4:
                sxaVar.onBackPressed();
                return;
            default:
                sxaVar.Y1();
                return;
        }
    }
}
