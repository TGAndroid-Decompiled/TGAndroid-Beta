package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;
public final class m68 implements Runnable {
    public final byte a;
    public final o68 b;
    public final jxb c;
    public final TLObject d;

    public m68(o68 o68Var, TLObject tLObject, jxb jxbVar) {
        this.a = (byte) 0;
        this.b = o68Var;
        this.d = tLObject;
        this.c = jxbVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                o68 o68Var = this.b;
                TLObject tLObject = this.d;
                jxb jxbVar = this.c;
                x68 x68Var = o68Var.e;
                if (tLObject instanceof Vector) {
                    x68Var.H = new tdd();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        x68Var.H.values.add((guc) vector.objects.get(i));
                    }
                    o68Var.a();
                    return;
                }
                if ("APP_VERSION_OUTDATED".equals(jxbVar.text)) {
                    sk.u0(x68Var.getParentActivity(), rf6.M0(2131743233, null), true);
                } else {
                    x68Var.X1(rf6.M0(2131689472, null), jxbVar.text);
                }
                x68Var.Y1(true, false);
                return;
            case 1:
                o68 o68Var2 = this.b;
                jxb jxbVar2 = this.c;
                TLObject tLObject2 = this.d;
                if (jxbVar2 == null) {
                    led ledVar = (led) tLObject2;
                    o68Var2.e.N = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    o68Var2.b();
                    return;
                }
                return;
            default:
                o68 o68Var3 = this.b;
                jxb jxbVar3 = this.c;
                TLObject tLObject3 = this.d;
                if (jxbVar3 == null) {
                    led ledVar2 = (led) tLObject3;
                    o68Var3.e.N = ledVar2;
                    TwoStepVerificationActivity.m0(ledVar2);
                    Utilities.e.b(new ky7(o68Var3, o68Var3.b, o68Var3.d, (byte) 6));
                    return;
                }
                return;
        }
    }

    public m68(o68 o68Var, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = o68Var;
        this.c = jxbVar;
        this.d = tLObject;
    }
}
