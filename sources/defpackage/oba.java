package defpackage;

import android.view.View;
public final class oba implements View.OnClickListener {
    public final byte a;
    public final sba b;

    public oba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                sbaVar.V1.clear();
                sbaVar.P1.d.b(true);
                sbaVar.d1(true, false);
                return;
            default:
                sbaVar.Y0(false);
                return;
        }
    }
}
