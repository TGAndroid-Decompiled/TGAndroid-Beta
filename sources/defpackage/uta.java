package defpackage;

import android.view.View;
public final class uta implements View.OnClickListener {
    public final byte a;
    public final kxa b;
    public final int c;

    public uta(kxa kxaVar, int i, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.P2 = i2;
                tva tvaVar = kxaVar.U1;
                int currentPosition = tvaVar.getCurrentPosition();
                if (i2 > kxaVar.x1()) {
                    i = 1;
                }
                tvaVar.F(currentPosition + i);
                return;
            case 1:
                kxaVar.P2 = i2;
                tva tvaVar2 = kxaVar.U1;
                int currentPosition2 = tvaVar2.getCurrentPosition();
                if (i2 > kxaVar.x1()) {
                    i = 1;
                }
                tvaVar2.F(currentPosition2 + i);
                return;
            case 2:
                kxaVar.P2 = i2;
                tva tvaVar3 = kxaVar.U1;
                int currentPosition3 = tvaVar3.getCurrentPosition();
                if (i2 > kxaVar.x1()) {
                    i = 1;
                }
                tvaVar3.F(currentPosition3 + i);
                return;
            default:
                kxaVar.P2 = i2;
                tva tvaVar4 = kxaVar.U1;
                int currentPosition4 = tvaVar4.getCurrentPosition();
                if (i2 > kxaVar.x1()) {
                    i = 1;
                }
                tvaVar4.F(currentPosition4 + i);
                return;
        }
    }
}
