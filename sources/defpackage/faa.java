package defpackage;

import android.view.View;
public final class faa implements View.OnClickListener {
    public final byte a;
    public final jaa b;

    public faa(jaa jaaVar, byte b) {
        this.a = b;
        this.b = jaaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.V1.clear();
                jaaVar.P1.d.b(true);
                jaaVar.d1(true, false);
                return;
            default:
                jaaVar.Y0(false);
                return;
        }
    }
}
