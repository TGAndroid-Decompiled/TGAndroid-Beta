package defpackage;

import android.view.View;
public final class vea implements View.OnClickListener {
    public final byte a;
    public final zea b;

    public vea(zea zeaVar, byte b) {
        this.a = b;
        this.b = zeaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zea zeaVar = this.b;
        switch (b) {
            case 0:
                if (zeaVar.d0 == null) {
                    zeaVar.dismiss();
                    return;
                }
                return;
            default:
                zeaVar.dismiss();
                return;
        }
    }
}
