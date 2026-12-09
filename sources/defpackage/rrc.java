package defpackage;

import java.util.ArrayList;
public final class rrc extends urc {
    public boolean a = false;
    public int b = 0;
    public final src c;

    public rrc(src srcVar) {
        this.c = srcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            urc urcVar = (urc) this.c.e;
            if (urcVar != null) {
                urcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        src srcVar = this.c;
        if (i == ((ArrayList) srcVar.c).size()) {
            urc urcVar = (urc) srcVar.e;
            if (urcVar != null) {
                urcVar.c();
            }
            this.b = 0;
            this.a = false;
            srcVar.b = false;
        }
    }
}
