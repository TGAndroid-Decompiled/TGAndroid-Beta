package defpackage;

import android.view.View;
public final class sua implements View.OnClickListener {
    public final byte a;
    public final zxa b;
    public final int c;

    public sua(zxa zxaVar, int i, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.T2 = i2;
                tr1 tr1Var = zxaVar.T1;
                int currentPosition = tr1Var.getCurrentPosition();
                if (i2 > zxaVar.w1()) {
                    i = 1;
                }
                tr1Var.C(currentPosition + i);
                return;
            case 1:
                zxaVar.T2 = i2;
                tr1 tr1Var2 = zxaVar.T1;
                int currentPosition2 = tr1Var2.getCurrentPosition();
                if (i2 > zxaVar.w1()) {
                    i = 1;
                }
                tr1Var2.C(currentPosition2 + i);
                return;
            case 2:
                zxaVar.T2 = i2;
                tr1 tr1Var3 = zxaVar.T1;
                int currentPosition3 = tr1Var3.getCurrentPosition();
                if (i2 > zxaVar.w1()) {
                    i = 1;
                }
                tr1Var3.C(currentPosition3 + i);
                return;
            default:
                zxaVar.T2 = i2;
                tr1 tr1Var4 = zxaVar.T1;
                int currentPosition4 = tr1Var4.getCurrentPosition();
                if (i2 > zxaVar.w1()) {
                    i = 1;
                }
                tr1Var4.C(currentPosition4 + i);
                return;
        }
    }
}
