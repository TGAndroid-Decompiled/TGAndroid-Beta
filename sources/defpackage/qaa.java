package defpackage;

import android.view.View;
public final class qaa implements View.OnClickListener {
    public final byte a;
    public final waa b;

    public qaa(waa waaVar, byte b) {
        this.a = b;
        this.b = waaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                waaVar.Y1.clear();
                waaVar.S1.d.b(true);
                waaVar.e1(true, false);
                return;
            default:
                waaVar.Z0(false);
                return;
        }
    }
}
