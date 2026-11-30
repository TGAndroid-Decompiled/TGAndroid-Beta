package defpackage;

import android.view.View;
public final class uwa implements View.OnClickListener {
    public final byte a;
    public final sya b;

    public uwa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.e2();
                return;
            case 1:
                syaVar.onBackPressed();
                return;
            case 2:
                syaVar.U1(false);
                return;
            case 3:
                syaVar.g2();
                return;
            case 4:
                syaVar.onBackPressed();
                return;
            default:
                syaVar.Y1();
                return;
        }
    }
}
