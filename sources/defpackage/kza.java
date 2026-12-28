package defpackage;

import android.view.View;
public final class kza implements View.OnClickListener {
    public final byte a;
    public final c3b b;
    public final int c;

    public kza(c3b c3bVar, int i, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.T2 = i2;
                k1b k1bVar = c3bVar.T1;
                int currentPosition = k1bVar.getCurrentPosition();
                if (i2 > c3bVar.v1()) {
                    i = 1;
                }
                k1bVar.E(currentPosition + i);
                return;
            case 1:
                c3bVar.T2 = i2;
                k1b k1bVar2 = c3bVar.T1;
                int currentPosition2 = k1bVar2.getCurrentPosition();
                if (i2 > c3bVar.v1()) {
                    i = 1;
                }
                k1bVar2.E(currentPosition2 + i);
                return;
            case 2:
                c3bVar.T2 = i2;
                k1b k1bVar3 = c3bVar.T1;
                int currentPosition3 = k1bVar3.getCurrentPosition();
                if (i2 > c3bVar.v1()) {
                    i = 1;
                }
                k1bVar3.E(currentPosition3 + i);
                return;
            default:
                c3bVar.T2 = i2;
                k1b k1bVar4 = c3bVar.T1;
                int currentPosition4 = k1bVar4.getCurrentPosition();
                if (i2 > c3bVar.v1()) {
                    i = 1;
                }
                k1bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
