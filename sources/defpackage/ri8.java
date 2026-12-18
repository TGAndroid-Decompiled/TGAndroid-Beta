package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ri8 implements rvc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final r18 d;
    public final Object e;
    public final Object f;

    public ri8(r18 r18Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = r18Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                ((qj8) r18Var).P0((boolean[]) obj4, this.b, this.c, (oi8) obj3, (sbb) obj, (k21) obj2);
                return;
            default:
                pcb pcbVar = (pcb) r18Var;
                e65 e65Var = (e65) obj3;
                String str = (String) obj2;
                ((k21) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    zab zabVar = pcbVar.O2;
                    if (zabVar != null) {
                        if (e65Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zabVar.a(this.b, this.c, z);
                    }
                    if (e65Var != null) {
                        cm.f3(new x55(e65Var, (byte) 3));
                        pcbVar.P0 = true;
                    }
                    pcbVar.dismiss();
                    return;
                }
                return;
        }
    }
}
