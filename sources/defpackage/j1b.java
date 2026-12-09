package defpackage;

import android.view.View;
public final class j1b implements View.OnClickListener {
    public final byte a;
    public final h3b b;

    public j1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.Y1();
                return;
            case 1:
                h3bVar.Y1();
                return;
            case 2:
                h3bVar.onBackPressed();
                return;
            case 3:
                h3bVar.O1(false);
                return;
            case 4:
                h3bVar.a2();
                return;
            case 5:
                h3bVar.onBackPressed();
                return;
            default:
                h3bVar.S1();
                return;
        }
    }
}
