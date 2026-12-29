package defpackage;

import android.view.View;
public final class cja implements View.OnClickListener {
    public final byte a;
    public final isb b;
    public final fja c;

    public cja(fja fjaVar, isb isbVar, byte b) {
        this.a = b;
        this.c = fjaVar;
        this.b = isbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        isb isbVar = this.b;
        fja fjaVar = this.c;
        switch (b) {
            case 0:
                fjaVar.z0(isbVar.country);
                return;
            default:
                fjaVar.z0(isbVar.ip);
                return;
        }
    }
}
