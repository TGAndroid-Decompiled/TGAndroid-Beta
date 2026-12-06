package defpackage;

import android.view.View;
public final class o0b implements View.OnClickListener {
    public final byte a;
    public final m2b b;

    public o0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.Y1();
                return;
            case 1:
                m2bVar.onBackPressed();
                return;
            case 2:
                m2bVar.O1(false);
                return;
            case 3:
                m2bVar.a2();
                return;
            case 4:
                m2bVar.onBackPressed();
                return;
            default:
                m2bVar.S1();
                return;
        }
    }
}
