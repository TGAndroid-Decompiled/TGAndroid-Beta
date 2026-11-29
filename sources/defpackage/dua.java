package defpackage;

import android.view.View;
public final class dua implements View.OnClickListener {
    public final byte a;
    public final sxa b;
    public final int c;

    public dua(sxa sxaVar, int i, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.P2 = i2;
                awa awaVar = sxaVar.U1;
                int currentPosition = awaVar.getCurrentPosition();
                if (i2 > sxaVar.x1()) {
                    i = 1;
                }
                awaVar.F(currentPosition + i);
                return;
            case 1:
                sxaVar.P2 = i2;
                awa awaVar2 = sxaVar.U1;
                int currentPosition2 = awaVar2.getCurrentPosition();
                if (i2 > sxaVar.x1()) {
                    i = 1;
                }
                awaVar2.F(currentPosition2 + i);
                return;
            case 2:
                sxaVar.P2 = i2;
                awa awaVar3 = sxaVar.U1;
                int currentPosition3 = awaVar3.getCurrentPosition();
                if (i2 > sxaVar.x1()) {
                    i = 1;
                }
                awaVar3.F(currentPosition3 + i);
                return;
            default:
                sxaVar.P2 = i2;
                awa awaVar4 = sxaVar.U1;
                int currentPosition4 = awaVar4.getCurrentPosition();
                if (i2 > sxaVar.x1()) {
                    i = 1;
                }
                awaVar4.F(currentPosition4 + i);
                return;
        }
    }
}
