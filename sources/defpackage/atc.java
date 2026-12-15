package defpackage;

import java.util.ArrayList;
public final class atc extends dtc {
    public boolean a = false;
    public int b = 0;
    public final btc c;

    public atc(btc btcVar) {
        this.c = btcVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            dtc dtcVar = (dtc) this.c.e;
            if (dtcVar != null) {
                dtcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        btc btcVar = this.c;
        if (i == ((ArrayList) btcVar.c).size()) {
            dtc dtcVar = (dtc) btcVar.e;
            if (dtcVar != null) {
                dtcVar.c();
            }
            this.b = 0;
            this.a = false;
            btcVar.b = false;
        }
    }
}
