package defpackage;

import android.view.View;
public final class shc implements View.OnClickListener {
    public final lic a;

    public shc(lic licVar) {
        this.a = licVar;
    }

    @Override
    public final void onClick(View view) {
        lic licVar = this.a;
        if (licVar.Q) {
            ek.g0(licVar, -licVar.a, null, licVar.e(), null, false, licVar.N, new gh1(this, (byte) 7), licVar.getResourceProvider());
            return;
        }
        licVar.getMessagesController().k(licVar.a, licVar.getUserConfig().f(), null, licVar, false, new jw4(licVar, (byte) 3), new mhc(licVar));
        v18.e().k(v18.N4, new Object[0]);
        licVar.a1(false);
    }
}
