package defpackage;

import android.view.View;
public final class sab implements View.OnClickListener {
    public final byte a;
    public final meb b;
    public final int c;

    public sab(meb mebVar, int i, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.T2 = i2;
                scb scbVar = mebVar.T1;
                int currentPosition = scbVar.getCurrentPosition();
                if (i2 > mebVar.v1()) {
                    i = 1;
                }
                scbVar.E(currentPosition + i);
                return;
            case 1:
                mebVar.T2 = i2;
                scb scbVar2 = mebVar.T1;
                int currentPosition2 = scbVar2.getCurrentPosition();
                if (i2 > mebVar.v1()) {
                    i = 1;
                }
                scbVar2.E(currentPosition2 + i);
                return;
            case 2:
                mebVar.T2 = i2;
                scb scbVar3 = mebVar.T1;
                int currentPosition3 = scbVar3.getCurrentPosition();
                if (i2 > mebVar.v1()) {
                    i = 1;
                }
                scbVar3.E(currentPosition3 + i);
                return;
            default:
                mebVar.T2 = i2;
                scb scbVar4 = mebVar.T1;
                int currentPosition4 = scbVar4.getCurrentPosition();
                if (i2 > mebVar.v1()) {
                    i = 1;
                }
                scbVar4.E(currentPosition4 + i);
                return;
        }
    }
}
