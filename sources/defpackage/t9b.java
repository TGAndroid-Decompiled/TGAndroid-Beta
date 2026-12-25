package defpackage;

import android.view.View;
public final class t9b implements View.OnClickListener {
    public final byte a;
    public final ndb b;
    public final int c;

    public t9b(ndb ndbVar, int i, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.T2 = i2;
                ubb ubbVar = ndbVar.T1;
                int currentPosition = ubbVar.getCurrentPosition();
                if (i2 > ndbVar.v1()) {
                    i = 1;
                }
                ubbVar.E(currentPosition + i);
                return;
            case 1:
                ndbVar.T2 = i2;
                ubb ubbVar2 = ndbVar.T1;
                int currentPosition2 = ubbVar2.getCurrentPosition();
                if (i2 > ndbVar.v1()) {
                    i = 1;
                }
                ubbVar2.E(currentPosition2 + i);
                return;
            case 2:
                ndbVar.T2 = i2;
                ubb ubbVar3 = ndbVar.T1;
                int currentPosition3 = ubbVar3.getCurrentPosition();
                if (i2 > ndbVar.v1()) {
                    i = 1;
                }
                ubbVar3.E(currentPosition3 + i);
                return;
            default:
                ndbVar.T2 = i2;
                ubb ubbVar4 = ndbVar.T1;
                int currentPosition4 = ubbVar4.getCurrentPosition();
                if (i2 > ndbVar.v1()) {
                    i = 1;
                }
                ubbVar4.E(currentPosition4 + i);
                return;
        }
    }
}
