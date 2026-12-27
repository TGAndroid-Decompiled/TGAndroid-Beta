package defpackage;

import android.view.View;
public final class dga implements View.OnClickListener {
    public final byte a;
    public final iga b;

    public dga(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                if (igaVar.d0 == null) {
                    igaVar.dismiss();
                    return;
                }
                return;
            default:
                igaVar.dismiss();
                return;
        }
    }
}
