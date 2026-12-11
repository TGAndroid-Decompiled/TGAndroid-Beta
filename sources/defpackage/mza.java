package defpackage;

import android.view.View;
public final class mza implements View.OnClickListener {
    public final byte a;
    public final d3b b;
    public final int c;

    public mza(d3b d3bVar, int i, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = -1;
        int i2 = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.P2 = i2;
                l1b l1bVar = d3bVar.Q1;
                int currentPosition = l1bVar.getCurrentPosition();
                if (i2 > d3bVar.s1()) {
                    i = 1;
                }
                l1bVar.C(currentPosition + i);
                return;
            case 1:
                d3bVar.P2 = i2;
                l1b l1bVar2 = d3bVar.Q1;
                int currentPosition2 = l1bVar2.getCurrentPosition();
                if (i2 > d3bVar.s1()) {
                    i = 1;
                }
                l1bVar2.C(currentPosition2 + i);
                return;
            case 2:
                d3bVar.P2 = i2;
                l1b l1bVar3 = d3bVar.Q1;
                int currentPosition3 = l1bVar3.getCurrentPosition();
                if (i2 > d3bVar.s1()) {
                    i = 1;
                }
                l1bVar3.C(currentPosition3 + i);
                return;
            default:
                d3bVar.P2 = i2;
                l1b l1bVar4 = d3bVar.Q1;
                int currentPosition4 = l1bVar4.getCurrentPosition();
                if (i2 > d3bVar.s1()) {
                    i = 1;
                }
                l1bVar4.C(currentPosition4 + i);
                return;
        }
    }
}
