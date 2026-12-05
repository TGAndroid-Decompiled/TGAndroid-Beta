package defpackage;

import android.view.View;
public final class oya implements View.OnClickListener {
    public final byte a;
    public final d2b b;
    public final int c;

    public oya(d2b d2bVar, int i, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.L2 = i2;
                m0b m0bVar = d2bVar.Q1;
                int currentPosition = m0bVar.getCurrentPosition();
                if (i2 > d2bVar.r1()) {
                    i = 1;
                }
                m0bVar.D(currentPosition + i);
                return;
            case 1:
                d2bVar.L2 = i2;
                m0b m0bVar2 = d2bVar.Q1;
                int currentPosition2 = m0bVar2.getCurrentPosition();
                if (i2 > d2bVar.r1()) {
                    i = 1;
                }
                m0bVar2.D(currentPosition2 + i);
                return;
            case 2:
                d2bVar.L2 = i2;
                m0b m0bVar3 = d2bVar.Q1;
                int currentPosition3 = m0bVar3.getCurrentPosition();
                if (i2 > d2bVar.r1()) {
                    i = 1;
                }
                m0bVar3.D(currentPosition3 + i);
                return;
            default:
                d2bVar.L2 = i2;
                m0b m0bVar4 = d2bVar.Q1;
                int currentPosition4 = m0bVar4.getCurrentPosition();
                if (i2 > d2bVar.r1()) {
                    i = 1;
                }
                m0bVar4.D(currentPosition4 + i);
                return;
        }
    }
}
