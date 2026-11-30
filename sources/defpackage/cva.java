package defpackage;

import android.view.View;
public final class cva implements View.OnClickListener {
    public final byte a;
    public final sya b;
    public final int c;

    public cva(sya syaVar, int i, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.P2 = i2;
                bxa bxaVar = syaVar.U1;
                int currentPosition = bxaVar.getCurrentPosition();
                if (i2 > syaVar.x1()) {
                    i = 1;
                }
                bxaVar.F(currentPosition + i);
                return;
            case 1:
                syaVar.P2 = i2;
                bxa bxaVar2 = syaVar.U1;
                int currentPosition2 = bxaVar2.getCurrentPosition();
                if (i2 > syaVar.x1()) {
                    i = 1;
                }
                bxaVar2.F(currentPosition2 + i);
                return;
            case 2:
                syaVar.P2 = i2;
                bxa bxaVar3 = syaVar.U1;
                int currentPosition3 = bxaVar3.getCurrentPosition();
                if (i2 > syaVar.x1()) {
                    i = 1;
                }
                bxaVar3.F(currentPosition3 + i);
                return;
            default:
                syaVar.P2 = i2;
                bxa bxaVar4 = syaVar.U1;
                int currentPosition4 = bxaVar4.getCurrentPosition();
                if (i2 > syaVar.x1()) {
                    i = 1;
                }
                bxaVar4.F(currentPosition4 + i);
                return;
        }
    }
}
