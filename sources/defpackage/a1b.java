package defpackage;

import android.view.View;
public final class a1b implements View.OnClickListener {
    public final byte a;
    public final t4b b;
    public final int c;

    public a1b(t4b t4bVar, int i, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.P2 = i2;
                a3b a3bVar = t4bVar.Q1;
                int currentPosition = a3bVar.getCurrentPosition();
                if (i2 > t4bVar.s1()) {
                    i = 1;
                }
                a3bVar.E(currentPosition + i);
                return;
            case 1:
                t4bVar.P2 = i2;
                a3b a3bVar2 = t4bVar.Q1;
                int currentPosition2 = a3bVar2.getCurrentPosition();
                if (i2 > t4bVar.s1()) {
                    i = 1;
                }
                a3bVar2.E(currentPosition2 + i);
                return;
            case 2:
                t4bVar.P2 = i2;
                a3b a3bVar3 = t4bVar.Q1;
                int currentPosition3 = a3bVar3.getCurrentPosition();
                if (i2 > t4bVar.s1()) {
                    i = 1;
                }
                a3bVar3.E(currentPosition3 + i);
                return;
            default:
                t4bVar.P2 = i2;
                a3b a3bVar4 = t4bVar.Q1;
                int currentPosition4 = a3bVar4.getCurrentPosition();
                if (i2 > t4bVar.s1()) {
                    i = 1;
                }
                a3bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
