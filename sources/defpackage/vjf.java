package defpackage;

import java.util.ArrayList;
public final class vjf extends yjf {
    public boolean a = false;
    public int b = 0;
    public final wjf c;

    public vjf(wjf wjfVar) {
        this.c = wjfVar;
    }

    @Override
    public final void b() {
        if (!this.a) {
            this.a = true;
            yjf yjfVar = (yjf) this.c.e;
            if (yjfVar != null) {
                yjfVar.b();
            }
        }
    }

    @Override
    public final void c() {
        int i = this.b + 1;
        this.b = i;
        wjf wjfVar = this.c;
        if (i == ((ArrayList) wjfVar.c).size()) {
            yjf yjfVar = (yjf) wjfVar.e;
            if (yjfVar != null) {
                yjfVar.c();
            }
            this.b = 0;
            this.a = false;
            wjfVar.b = false;
        }
    }
}
