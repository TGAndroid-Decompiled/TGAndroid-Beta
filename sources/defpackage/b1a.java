package defpackage;

import org.telegram.ui.ActionBar.e;
public final class b1a implements mkc {
    public final byte a;
    public final f1a b;

    public b1a(f1a f1aVar, byte b) {
        this.a = b;
        this.b = f1aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        f1a f1aVar = this.b;
        switch (b) {
            case 0:
                e1a e1aVar = (e1a) obj;
                f1aVar.I = null;
                f1aVar.F = e1aVar;
                if (e1aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                f1aVar.E = z;
                f1aVar.a();
                f1aVar.invalidate();
                thb thbVar = f1aVar.b;
                if (thbVar != null) {
                    thbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                e1a e1aVar2 = f1aVar.F;
                if (e1aVar2 != null || eVar == null) {
                    e1aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
