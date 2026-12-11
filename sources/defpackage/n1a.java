package defpackage;

import org.telegram.ui.ActionBar.e;
public final class n1a implements xkc {
    public final byte a;
    public final r1a b;

    public n1a(r1a r1aVar, byte b) {
        this.a = b;
        this.b = r1aVar;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        r1a r1aVar = this.b;
        switch (b) {
            case 0:
                q1a q1aVar = (q1a) obj;
                r1aVar.I = null;
                r1aVar.F = q1aVar;
                if (q1aVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                r1aVar.E = z;
                r1aVar.a();
                r1aVar.invalidate();
                jib jibVar = r1aVar.b;
                if (jibVar != null) {
                    jibVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                q1a q1aVar2 = r1aVar.F;
                if (q1aVar2 != null || eVar == null) {
                    q1aVar2.c(eVar);
                    return;
                }
                return;
        }
    }
}
