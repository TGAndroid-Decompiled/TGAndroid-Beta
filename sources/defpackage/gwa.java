package defpackage;

import android.view.View;
public final class gwa implements View.OnClickListener {
    public final byte a;
    public final wza b;
    public final int c;

    public gwa(wza wzaVar, int i, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.L2 = i2;
                fya fyaVar = wzaVar.Q1;
                int currentPosition = fyaVar.getCurrentPosition();
                if (i2 > wzaVar.r1()) {
                    i = 1;
                }
                fyaVar.E(currentPosition + i);
                return;
            case 1:
                wzaVar.L2 = i2;
                fya fyaVar2 = wzaVar.Q1;
                int currentPosition2 = fyaVar2.getCurrentPosition();
                if (i2 > wzaVar.r1()) {
                    i = 1;
                }
                fyaVar2.E(currentPosition2 + i);
                return;
            case 2:
                wzaVar.L2 = i2;
                fya fyaVar3 = wzaVar.Q1;
                int currentPosition3 = fyaVar3.getCurrentPosition();
                if (i2 > wzaVar.r1()) {
                    i = 1;
                }
                fyaVar3.E(currentPosition3 + i);
                return;
            default:
                wzaVar.L2 = i2;
                fya fyaVar4 = wzaVar.Q1;
                int currentPosition4 = fyaVar4.getCurrentPosition();
                if (i2 > wzaVar.r1()) {
                    i = 1;
                }
                fyaVar4.E(currentPosition4 + i);
                return;
        }
    }
}
