package defpackage;

import android.view.View;
public final class mva implements View.OnClickListener {
    public final byte a;
    public final kxa b;

    public mva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.e2();
                return;
            case 1:
                kxaVar.onBackPressed();
                return;
            case 2:
                kxaVar.U1(false);
                return;
            case 3:
                kxaVar.g2();
                return;
            case 4:
                kxaVar.onBackPressed();
                return;
            default:
                kxaVar.Y1();
                return;
        }
    }
}
