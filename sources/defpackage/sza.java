package defpackage;

import android.view.View;
public final class sza implements View.OnClickListener {
    public final byte a;
    public final h3b b;
    public final int c;

    public sza(h3b h3bVar, int i, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.M2 = i2;
                q1b q1bVar = h3bVar.Q1;
                int currentPosition = q1bVar.getCurrentPosition();
                if (i2 > h3bVar.r1()) {
                    i = 1;
                }
                q1bVar.E(currentPosition + i);
                return;
            case 1:
                h3bVar.M2 = i2;
                q1b q1bVar2 = h3bVar.Q1;
                int currentPosition2 = q1bVar2.getCurrentPosition();
                if (i2 > h3bVar.r1()) {
                    i = 1;
                }
                q1bVar2.E(currentPosition2 + i);
                return;
            case 2:
                h3bVar.M2 = i2;
                q1b q1bVar3 = h3bVar.Q1;
                int currentPosition3 = q1bVar3.getCurrentPosition();
                if (i2 > h3bVar.r1()) {
                    i = 1;
                }
                q1bVar3.E(currentPosition3 + i);
                return;
            default:
                h3bVar.M2 = i2;
                q1b q1bVar4 = h3bVar.Q1;
                int currentPosition4 = q1bVar4.getCurrentPosition();
                if (i2 > h3bVar.r1()) {
                    i = 1;
                }
                q1bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
