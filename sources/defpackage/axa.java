package defpackage;

import android.view.View;
public final class axa implements View.OnClickListener {
    public final byte a;
    public final q0b b;
    public final int c;

    public axa(q0b q0bVar, int i, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.L2 = i2;
                zya zyaVar = q0bVar.Q1;
                int currentPosition = zyaVar.getCurrentPosition();
                if (i2 > q0bVar.r1()) {
                    i = 1;
                }
                zyaVar.D(currentPosition + i);
                return;
            case 1:
                q0bVar.L2 = i2;
                zya zyaVar2 = q0bVar.Q1;
                int currentPosition2 = zyaVar2.getCurrentPosition();
                if (i2 > q0bVar.r1()) {
                    i = 1;
                }
                zyaVar2.D(currentPosition2 + i);
                return;
            case 2:
                q0bVar.L2 = i2;
                zya zyaVar3 = q0bVar.Q1;
                int currentPosition3 = zyaVar3.getCurrentPosition();
                if (i2 > q0bVar.r1()) {
                    i = 1;
                }
                zyaVar3.D(currentPosition3 + i);
                return;
            default:
                q0bVar.L2 = i2;
                zya zyaVar4 = q0bVar.Q1;
                int currentPosition4 = zyaVar4.getCurrentPosition();
                if (i2 > q0bVar.r1()) {
                    i = 1;
                }
                zyaVar4.D(currentPosition4 + i);
                return;
        }
    }
}
