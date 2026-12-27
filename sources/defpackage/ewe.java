package defpackage;

import android.text.TextUtils;
public final class ewe implements qhe {
    public final byte a;
    public final z71 b;
    public final d01 c;
    public final krd d;

    public ewe(z71 z71Var, d01 d01Var, krd krdVar, byte b) {
        this.a = b;
        this.b = z71Var;
        this.c = d01Var;
        this.d = krdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        krd krdVar = this.d;
        d01 d01Var = this.c;
        z71 z71Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                z71Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new x51(d01Var.H, krdVar).f0(str, false);
                    return;
                } else {
                    d01Var.dismiss();
                    return;
                }
            default:
                z71Var.setLoading(false);
                if (str != null) {
                    new x51(d01Var.H, krdVar).f0(str, false);
                    return;
                } else {
                    d01Var.dismiss();
                    return;
                }
        }
    }
}
