package defpackage;

import android.view.View;
public final class e1b implements View.OnClickListener {
    public final byte a;
    public final v4b b;
    public final int c;

    public e1b(v4b v4bVar, int i, byte b) {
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
                v4bVar.T2 = i2;
                d3b d3bVar = v4bVar.T1;
                int currentPosition = d3bVar.getCurrentPosition();
                if (i2 > v4bVar.v1()) {
                    i = 1;
                }
                d3bVar.E(currentPosition + i);
                return;
            case 1:
                v4bVar.T2 = i2;
                d3b d3bVar2 = v4bVar.T1;
                int currentPosition2 = d3bVar2.getCurrentPosition();
                if (i2 > v4bVar.v1()) {
                    i = 1;
                }
                d3bVar2.E(currentPosition2 + i);
                return;
            case 2:
                v4bVar.T2 = i2;
                d3b d3bVar3 = v4bVar.T1;
                int currentPosition3 = d3bVar3.getCurrentPosition();
                if (i2 > v4bVar.v1()) {
                    i = 1;
                }
                d3bVar3.E(currentPosition3 + i);
                return;
            default:
                v4bVar.T2 = i2;
                d3b d3bVar4 = v4bVar.T1;
                int currentPosition4 = d3bVar4.getCurrentPosition();
                if (i2 > v4bVar.v1()) {
                    i = 1;
                }
                d3bVar4.E(currentPosition4 + i);
                return;
        }
    }
}
