package defpackage;

import android.view.View;
public final class lab implements View.OnClickListener {
    public final byte a;
    public final geb b;
    public final int c;

    public lab(geb gebVar, int i, byte b) {
        this.a = b;
        this.b = gebVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.T2 = i2;
                lcb lcbVar = gebVar.T1;
                int currentPosition = lcbVar.getCurrentPosition();
                if (i2 > gebVar.v1()) {
                    i = 1;
                }
                lcbVar.E(currentPosition + i);
                return;
            case 1:
                gebVar.T2 = i2;
                lcb lcbVar2 = gebVar.T1;
                int currentPosition2 = lcbVar2.getCurrentPosition();
                if (i2 > gebVar.v1()) {
                    i = 1;
                }
                lcbVar2.E(currentPosition2 + i);
                return;
            case 2:
                gebVar.T2 = i2;
                lcb lcbVar3 = gebVar.T1;
                int currentPosition3 = lcbVar3.getCurrentPosition();
                if (i2 > gebVar.v1()) {
                    i = 1;
                }
                lcbVar3.E(currentPosition3 + i);
                return;
            default:
                gebVar.T2 = i2;
                lcb lcbVar4 = gebVar.T1;
                int currentPosition4 = lcbVar4.getCurrentPosition();
                if (i2 > gebVar.v1()) {
                    i = 1;
                }
                lcbVar4.E(currentPosition4 + i);
                return;
        }
    }
}
