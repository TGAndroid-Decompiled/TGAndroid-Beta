package defpackage;

import android.view.View;
public final class f0b implements View.OnClickListener {
    public final byte a;
    public final d2b b;

    public f0b(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.Y1();
                return;
            case 1:
                d2bVar.onBackPressed();
                return;
            case 2:
                d2bVar.O1(false);
                return;
            case 3:
                d2bVar.a2();
                return;
            case 4:
                d2bVar.onBackPressed();
                return;
            default:
                d2bVar.S1();
                return;
        }
    }
}
