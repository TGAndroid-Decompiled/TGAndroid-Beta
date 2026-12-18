package defpackage;

import android.view.View;
public final class jja implements View.OnClickListener {
    public final byte a;
    public final nja b;

    public jja(nja njaVar, byte b) {
        this.a = b;
        this.b = njaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                njaVar.Y1.clear();
                njaVar.S1.d.b(true);
                njaVar.d1(true, false);
                return;
            default:
                njaVar.Y0(false);
                return;
        }
    }
}
