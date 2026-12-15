package defpackage;

import android.view.View;
public final class c1b implements View.OnClickListener {
    public final byte a;
    public final v4b b;
    public final int c;

    public c1b(v4b v4bVar, int i, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.P2 = i2;
                c3b c3bVar = v4bVar.Q1;
                int currentPosition = c3bVar.getCurrentPosition();
                if (i2 > v4bVar.s1()) {
                    i = 1;
                }
                c3bVar.E(currentPosition + i);
                return;
            case 1:
                v4bVar.P2 = i2;
                c3b c3bVar2 = v4bVar.Q1;
                int currentPosition2 = c3bVar2.getCurrentPosition();
                if (i2 > v4bVar.s1()) {
                    i = 1;
                }
                c3bVar2.E(currentPosition2 + i);
                return;
            case 2:
                v4bVar.P2 = i2;
                c3b c3bVar3 = v4bVar.Q1;
                int currentPosition3 = c3bVar3.getCurrentPosition();
                if (i2 > v4bVar.s1()) {
                    i = 1;
                }
                c3bVar3.E(currentPosition3 + i);
                return;
            default:
                v4bVar.P2 = i2;
                c3b c3bVar4 = v4bVar.Q1;
                int currentPosition4 = c3bVar4.getCurrentPosition();
                if (i2 > v4bVar.s1()) {
                    i = 1;
                }
                c3bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
