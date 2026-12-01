package defpackage;

import android.view.View;
public final class hwa implements View.OnClickListener {
    public final byte a;
    public final xza b;
    public final int c;

    public hwa(xza xzaVar, int i, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.L2 = i2;
                gya gyaVar = xzaVar.Q1;
                int currentPosition = gyaVar.getCurrentPosition();
                if (i2 > xzaVar.r1()) {
                    i = 1;
                }
                gyaVar.E(currentPosition + i);
                return;
            case 1:
                xzaVar.L2 = i2;
                gya gyaVar2 = xzaVar.Q1;
                int currentPosition2 = gyaVar2.getCurrentPosition();
                if (i2 > xzaVar.r1()) {
                    i = 1;
                }
                gyaVar2.E(currentPosition2 + i);
                return;
            case 2:
                xzaVar.L2 = i2;
                gya gyaVar3 = xzaVar.Q1;
                int currentPosition3 = gyaVar3.getCurrentPosition();
                if (i2 > xzaVar.r1()) {
                    i = 1;
                }
                gyaVar3.E(currentPosition3 + i);
                return;
            default:
                xzaVar.L2 = i2;
                gya gyaVar4 = xzaVar.Q1;
                int currentPosition4 = gyaVar4.getCurrentPosition();
                if (i2 > xzaVar.r1()) {
                    i = 1;
                }
                gyaVar4.E(currentPosition4 + i);
                return;
        }
    }
}
