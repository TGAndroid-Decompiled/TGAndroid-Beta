package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
public final class rj6 implements Runnable {
    public final byte a = 1;
    public final vj6 b;
    public final jxb c;
    public final Bundle d;
    public final TLObject e;

    public rj6(vj6 vj6Var, jxb jxbVar, Bundle bundle, TLObject tLObject) {
        this.b = vj6Var;
        this.c = jxbVar;
        this.d = bundle;
        this.e = tLObject;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        jxb jxbVar = this.c;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                tl6 tl6Var = vj6Var.e0;
                vj6Var.Q = false;
                vj6Var.w.invalidate();
                if (tLObject != null) {
                    vj6Var.W = bundle;
                    ahd ahdVar = (ahd) tLObject;
                    vj6Var.a0 = ahdVar;
                    tl6Var.F1(bundle, ahdVar, true);
                    return;
                } else if (jxbVar != null && (str = jxbVar.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, null));
                        return;
                    } else if (!jxbVar.text.contains("PHONE_CODE_EMPTY") && !jxbVar.text.contains("PHONE_CODE_INVALID")) {
                        if (jxbVar.text.contains("PHONE_CODE_EXPIRED")) {
                            vj6Var.c(true);
                            tl6Var.a2(0, true, null, true);
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                            return;
                        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, null));
                            return;
                        } else if (jxbVar.code != -1000) {
                            String M0 = rf6.M0(2131745599, null);
                            tl6Var.P1(M0, rf6.M0(2131751028, null) + "\n" + jxbVar.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                tl6 tl6Var2 = vj6Var.e0;
                vj6Var.V = false;
                if (jxbVar == null) {
                    tl6Var2.F1(bundle, (ahd) tLObject, true);
                } else {
                    String str2 = jxbVar.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, null));
                        } else if (!jxbVar.text.contains("PHONE_CODE_EMPTY") && !jxbVar.text.contains("PHONE_CODE_INVALID")) {
                            if (jxbVar.text.contains("PHONE_CODE_EXPIRED")) {
                                vj6Var.c(true);
                                tl6Var2.a2(0, true, null, true);
                                tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, null));
                            } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                                tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, null));
                            } else if (jxbVar.code != -1000) {
                                String M02 = rf6.M0(2131745599, null);
                                tl6Var2.P1(M02, rf6.M0(2131751028, null) + "\n" + jxbVar.text);
                            }
                        } else {
                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.M0(2131748825, null));
                        }
                    }
                }
                tl6Var2.O1(false, true);
                return;
        }
    }

    public rj6(vj6 vj6Var, TLObject tLObject, Bundle bundle, jxb jxbVar) {
        this.b = vj6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = jxbVar;
    }
}
