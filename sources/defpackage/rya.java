package defpackage;

import android.view.View;
public final class rya implements View.OnClickListener {
    public final byte a;
    public final p0b b;

    public rya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.Y1();
                return;
            case 1:
                p0bVar.onBackPressed();
                return;
            case 2:
                p0bVar.O1(false);
                return;
            case 3:
                p0bVar.a2();
                return;
            case 4:
                p0bVar.onBackPressed();
                return;
            default:
                p0bVar.S1();
                return;
        }
    }
}
