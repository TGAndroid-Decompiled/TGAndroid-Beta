package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class oj6 implements RequestDelegate {
    public final byte a;
    public final vj6 b;
    public final x0e c;

    public oj6(vj6 vj6Var, x0e x0eVar, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = x0eVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final vj6 vj6Var = this.b;
                final x0e x0eVar = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        x0e x0eVar2 = x0eVar;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        vj6 vj6Var2 = vj6Var;
                        switch (b) {
                            case 0:
                                byte b2 = vj6Var2.a;
                                n7 n7Var = vj6Var2.c;
                                tl6 tl6Var = vj6Var2.e0;
                                tl6Var.O1(false, true);
                                if (jxbVar2 == null) {
                                    vj6Var2.V = false;
                                    tl6Var.b2(false, true);
                                    vj6Var2.q();
                                    if (tLObject2 instanceof ggd) {
                                        ggd ggdVar = (ggd) tLObject2;
                                        tl6Var.v0 = ggdVar.sim_check_required;
                                        okd okdVar = ggdVar.terms_of_service;
                                        if (okdVar != null) {
                                            tl6Var.y0 = okdVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vj6Var2.K);
                                        bundle.putString("phoneHash", vj6Var2.L);
                                        bundle.putString("code", x0eVar2.phone_code);
                                        tl6Var.a2(5, true, bundle, false);
                                    } else {
                                        tl6Var.S1((fgd) tLObject2, false);
                                    }
                                } else if (jxbVar2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) tl6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new oj6(vj6Var2, x0eVar2, (byte) 1), 10);
                                    vj6Var2.q();
                                } else {
                                    vj6Var2.V = false;
                                    if (b2 != 3) {
                                        if (jxbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!jxbVar2.text.contains("PHONE_CODE_EMPTY") && !jxbVar2.text.contains("PHONE_CODE_INVALID")) {
                                            if (jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                vj6Var2.c(true);
                                                tl6Var.a2(0, true, null, true);
                                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                            } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = rf6.M0(2131745599, null);
                                                tl6Var.P1(M0, rf6.M0(2131751028, "ErrorOccurred") + "\n" + jxbVar2.text);
                                            }
                                        } else {
                                            vj6Var2.r(false);
                                            n7Var.post(new sj6(vj6Var2, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    return;
                                }
                                return;
                            default:
                                vj6Var2.V = false;
                                tl6 tl6Var2 = vj6Var2.e0;
                                tl6Var2.b2(false, true);
                                if (jxbVar2 == null) {
                                    led ledVar = (led) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(ledVar, true)) {
                                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                                    ledVar.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vj6Var2.K);
                                    bundle2.putString("phoneHash", vj6Var2.L);
                                    bundle2.putString("code", x0eVar2.phone_code);
                                    tl6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final vj6 vj6Var2 = this.b;
                final x0e x0eVar2 = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        x0e x0eVar22 = x0eVar2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        vj6 vj6Var22 = vj6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = vj6Var22.a;
                                n7 n7Var = vj6Var22.c;
                                tl6 tl6Var = vj6Var22.e0;
                                tl6Var.O1(false, true);
                                if (jxbVar2 == null) {
                                    vj6Var22.V = false;
                                    tl6Var.b2(false, true);
                                    vj6Var22.q();
                                    if (tLObject2 instanceof ggd) {
                                        ggd ggdVar = (ggd) tLObject2;
                                        tl6Var.v0 = ggdVar.sim_check_required;
                                        okd okdVar = ggdVar.terms_of_service;
                                        if (okdVar != null) {
                                            tl6Var.y0 = okdVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vj6Var22.K);
                                        bundle.putString("phoneHash", vj6Var22.L);
                                        bundle.putString("code", x0eVar22.phone_code);
                                        tl6Var.a2(5, true, bundle, false);
                                    } else {
                                        tl6Var.S1((fgd) tLObject2, false);
                                    }
                                } else if (jxbVar2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) tl6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new oj6(vj6Var22, x0eVar22, (byte) 1), 10);
                                    vj6Var22.q();
                                } else {
                                    vj6Var22.V = false;
                                    if (b2 != 3) {
                                        if (jxbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                            tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!jxbVar2.text.contains("PHONE_CODE_EMPTY") && !jxbVar2.text.contains("PHONE_CODE_INVALID")) {
                                            if (jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                vj6Var22.c(true);
                                                tl6Var.a2(0, true, null, true);
                                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                            } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = rf6.M0(2131745599, null);
                                                tl6Var.P1(M0, rf6.M0(2131751028, "ErrorOccurred") + "\n" + jxbVar2.text);
                                            }
                                        } else {
                                            vj6Var22.r(false);
                                            n7Var.post(new sj6(vj6Var22, (byte) 0));
                                            return;
                                        }
                                        n7Var.setText("");
                                        n7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    return;
                                }
                                return;
                            default:
                                vj6Var22.V = false;
                                tl6 tl6Var2 = vj6Var22.e0;
                                tl6Var2.b2(false, true);
                                if (jxbVar2 == null) {
                                    led ledVar = (led) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(ledVar, true)) {
                                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                                    ledVar.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vj6Var22.K);
                                    bundle2.putString("phoneHash", vj6Var22.L);
                                    bundle2.putString("code", x0eVar22.phone_code);
                                    tl6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
