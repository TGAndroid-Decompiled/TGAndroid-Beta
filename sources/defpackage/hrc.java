package defpackage;

import java.util.ArrayList;
public final class hrc extends krc {
    public boolean a = false;
    public int b = 0;
    public final irc c;

    public hrc(irc ircVar) {
        this.c = ircVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            krc krcVar = (krc) this.c.e;
            if (krcVar != null) {
                krcVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        irc ircVar = this.c;
        if (i == ((ArrayList) ircVar.c).size()) {
            krc krcVar = (krc) ircVar.e;
            if (krcVar != null) {
                krcVar.c();
            }
            this.b = 0;
            this.a = false;
            ircVar.b = false;
        }
    }
}
