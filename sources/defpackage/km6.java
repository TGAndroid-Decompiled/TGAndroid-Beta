package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class km6 implements RequestDelegate {
    public final byte a;
    public final qm6 b;
    public final apd c;

    public km6(qm6 qm6Var, apd apdVar, byte b) {
        this.a = b;
        this.b = qm6Var;
        this.c = apdVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final qm6 qm6Var = this.b;
                final apd apdVar = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        apd apdVar2 = apdVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qm6 qm6Var2 = qm6Var;
                        switch (b) {
                            case 0:
                                byte b2 = qm6Var2.a;
                                l7 l7Var = qm6Var2.c;
                                po6 po6Var = qm6Var2.e0;
                                po6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    qm6Var2.V = false;
                                    po6Var.b2(false, true);
                                    qm6Var2.r();
                                    if (tLObject2 instanceof k5d) {
                                        k5d k5dVar = (k5d) tLObject2;
                                        po6Var.v0 = k5dVar.sim_check_required;
                                        o9d o9dVar = k5dVar.terms_of_service;
                                        if (o9dVar != null) {
                                            po6Var.y0 = o9dVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", qm6Var2.K);
                                        bundle.putString("phoneHash", qm6Var2.L);
                                        bundle.putString("code", apdVar2.phone_code);
                                        po6Var.a2(5, true, bundle, false);
                                    } else {
                                        po6Var.S1((j5d) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) po6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new km6(qm6Var2, apdVar2, (byte) 1), 10);
                                    qm6Var2.r();
                                } else {
                                    qm6Var2.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                qm6Var2.c(true);
                                                po6Var.a2(0, true, null, true);
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = ki6.M0(2131745632, null);
                                                po6Var.P1(M0, ki6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            qm6Var2.s(false);
                                            l7Var.post(new nm6(qm6Var2, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    return;
                                }
                                return;
                            default:
                                qm6Var2.V = false;
                                po6 po6Var2 = qm6Var2.e0;
                                po6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    p3d p3dVar = (p3d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                                    p3dVar.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", qm6Var2.K);
                                    bundle2.putString("phoneHash", qm6Var2.L);
                                    bundle2.putString("code", apdVar2.phone_code);
                                    po6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final qm6 qm6Var2 = this.b;
                final apd apdVar2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b = r5;
                        apd apdVar22 = apdVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qm6 qm6Var22 = qm6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = qm6Var22.a;
                                l7 l7Var = qm6Var22.c;
                                po6 po6Var = qm6Var22.e0;
                                po6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    qm6Var22.V = false;
                                    po6Var.b2(false, true);
                                    qm6Var22.r();
                                    if (tLObject2 instanceof k5d) {
                                        k5d k5dVar = (k5d) tLObject2;
                                        po6Var.v0 = k5dVar.sim_check_required;
                                        o9d o9dVar = k5dVar.terms_of_service;
                                        if (o9dVar != null) {
                                            po6Var.y0 = o9dVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", qm6Var22.K);
                                        bundle.putString("phoneHash", qm6Var22.L);
                                        bundle.putString("code", apdVar22.phone_code);
                                        po6Var.a2(5, true, bundle, false);
                                    } else {
                                        po6Var.S1((j5d) tLObject2, false);
                                    }
                                } else if (tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) po6Var).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new km6(qm6Var22, apdVar22, (byte) 1), 10);
                                    qm6Var22.r();
                                } else {
                                    qm6Var22.V = false;
                                    if (b2 != 3) {
                                        if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                            if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                qm6Var22.c(true);
                                                po6Var.a2(0, true, null, true);
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                                            } else {
                                                String M0 = ki6.M0(2131745632, null);
                                                po6Var.P1(M0, ki6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                        } else {
                                            qm6Var22.s(false);
                                            l7Var.post(new nm6(qm6Var22, (byte) 0));
                                            return;
                                        }
                                        l7Var.setText("");
                                        l7Var.requestFocus();
                                        return;
                                    }
                                    return;
                                }
                                if (b2 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    return;
                                }
                                return;
                            default:
                                qm6Var22.V = false;
                                po6 po6Var2 = qm6Var22.e0;
                                po6Var2.b2(false, true);
                                if (tL_error2 == null) {
                                    p3d p3dVar = (p3d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                                    p3dVar.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", qm6Var22.K);
                                    bundle2.putString("phoneHash", qm6Var22.L);
                                    bundle2.putString("code", apdVar22.phone_code);
                                    po6Var2.a2(6, true, bundle2, false);
                                    return;
                                }
                                po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
