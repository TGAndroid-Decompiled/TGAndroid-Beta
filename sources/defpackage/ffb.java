package defpackage;

import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
public final class ffb {
    public final byte a = 0;
    public final hfb b;
    public final Object c;
    public final r9c d;
    public Object e;

    public ffb(hfb hfbVar, eac eacVar) {
        this.b = hfbVar;
        this.d = eacVar;
        ?? tLObject = new TLObject();
        tLObject.c = eacVar.emoji;
        tLObject.d = (float) eacVar.temperature_c;
        gfb gfbVar = new gfb(this, a.b, pm.p);
        this.c = gfbVar;
        gfbVar.setMaxWidth(pm.q.x);
        gfbVar.setIsVideo(false);
        gfbVar.d(zhf.w0, tLObject.c);
        gfbVar.setText(tLObject.a());
        gfbVar.e(3, eacVar.color);
        gfbVar.f();
    }

    public final void a(boolean z) {
        switch (this.a) {
            case 0:
                ((l89) this.e).b(z);
                return;
            default:
                gfb gfbVar = (gfb) this.c;
                if (z) {
                    gfbVar.O = true;
                    if (gfbVar.P) {
                        gfbVar.s.H();
                        return;
                    } else {
                        gfbVar.r.H();
                        return;
                    }
                }
                gfbVar.O = false;
                gfbVar.r.J();
                gfbVar.s.J();
                return;
        }
    }

    public ffb(hfb hfbVar, bac bacVar) {
        this.b = hfbVar;
        vcb vcbVar = new vcb(null);
        this.c = vcbVar;
        l89 l89Var = new l89(null);
        this.e = l89Var;
        this.d = bacVar;
        if (bacVar.flipped) {
            vcbVar.b(true, false);
        }
        if (bacVar.dark) {
            vcbVar.a();
        }
        l89Var.i = true;
        l89Var.e(p99.e(bacVar.reaction));
    }
}
