package defpackage;

import android.view.View;
public final class dwa implements View.OnClickListener {
    public final byte a;
    public final tza b;
    public final int c;

    public dwa(tza tzaVar, int i, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.L2 = i2;
                cya cyaVar = tzaVar.Q1;
                int currentPosition = cyaVar.getCurrentPosition();
                if (i2 > tzaVar.r1()) {
                    i = 1;
                }
                cyaVar.E(currentPosition + i);
                return;
            case 1:
                tzaVar.L2 = i2;
                cya cyaVar2 = tzaVar.Q1;
                int currentPosition2 = cyaVar2.getCurrentPosition();
                if (i2 > tzaVar.r1()) {
                    i = 1;
                }
                cyaVar2.E(currentPosition2 + i);
                return;
            case 2:
                tzaVar.L2 = i2;
                cya cyaVar3 = tzaVar.Q1;
                int currentPosition3 = cyaVar3.getCurrentPosition();
                if (i2 > tzaVar.r1()) {
                    i = 1;
                }
                cyaVar3.E(currentPosition3 + i);
                return;
            default:
                tzaVar.L2 = i2;
                cya cyaVar4 = tzaVar.Q1;
                int currentPosition4 = cyaVar4.getCurrentPosition();
                if (i2 > tzaVar.r1()) {
                    i = 1;
                }
                cyaVar4.E(currentPosition4 + i);
                return;
        }
    }
}
