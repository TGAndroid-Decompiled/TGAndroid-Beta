package defpackage;

import java.util.ArrayList;
public final class aoc extends doc {
    public boolean a = false;
    public int b = 0;
    public final boc c;

    public aoc(boc bocVar) {
        this.c = bocVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            doc docVar = (doc) this.c.e;
            if (docVar != null) {
                docVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        boc bocVar = this.c;
        if (i == ((ArrayList) bocVar.c).size()) {
            doc docVar = (doc) bocVar.e;
            if (docVar != null) {
                docVar.c();
            }
            this.b = 0;
            this.a = false;
            bocVar.b = false;
        }
    }
}
