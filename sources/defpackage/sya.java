package defpackage;

import android.view.View;
public final class sya implements View.OnClickListener {
    public final byte a;
    public final q0b b;

    public sya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.Y1();
                return;
            case 1:
                q0bVar.onBackPressed();
                return;
            case 2:
                q0bVar.O1(false);
                return;
            case 3:
                q0bVar.a2();
                return;
            case 4:
                q0bVar.onBackPressed();
                return;
            default:
                q0bVar.S1();
                return;
        }
    }
}
