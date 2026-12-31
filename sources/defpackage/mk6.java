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
public final class mk6 implements RequestDelegate {
    public final byte a;
    public final yk6 b;
    public final x0e c;

    public mk6(yk6 yk6Var, x0e x0eVar, byte b) {
        this.a = b;
        this.b = yk6Var;
        this.c = x0eVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final yk6 yk6Var = this.b;
                final x0e x0eVar = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        x0e x0eVar2 = x0eVar;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        final yk6 yk6Var2 = yk6Var;
                        switch (b) {
                            case 0:
                                byte b2 = yk6Var2.l0;
                                tl6 tl6Var = yk6Var2.y0;
                                yk6Var2.y(false);
                                if (jxbVar2 == null) {
                                    yk6Var2.j0 = false;
                                    tl6Var.b2(false, true);
                                    yk6Var2.t();
                                    yk6Var2.s();
                                    if (tLObject2 instanceof ggd) {
                                        ggd ggdVar = (ggd) tLObject2;
                                        tl6Var.v0 = ggdVar.sim_check_required;
                                        okd okdVar = ggdVar.terms_of_service;
                                        if (okdVar != null) {
                                            tl6Var.y0 = okdVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", yk6Var2.d);
                                        bundle.putString("phoneHash", yk6Var2.c);
                                        bundle.putString("code", x0eVar2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", x0eVar2.auto_code_entry);
                                        yk6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                yk6 yk6Var3 = yk6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        yk6Var3.y0.a2(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        yk6Var3.y0.a2(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        yk6Var2.o(new mj6(yk6Var2, tLObject2, (byte) 4));
                                    }
                                } else {
                                    String str = jxbVar2.text;
                                    yk6Var2.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod<?> tLMethod = new TLMethod<>();
                                        i4 = ((e) tl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new mk6(yk6Var2, x0eVar2, (byte) 1), 10);
                                        yk6Var2.t();
                                        yk6Var2.s();
                                    } else {
                                        yk6Var2.j0 = false;
                                        tl6Var.b2(false, true);
                                        if ((b2 == 3 && ((i3 = yk6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = yk6Var2.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = yk6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            yk6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            ws7.e().a(yk6Var2, 267);
                                        } else if (b2 == 2) {
                                            pm.D3(true);
                                            ws7.e().a(yk6Var2, 267);
                                        } else if (b2 == 3) {
                                            pm.C3(true);
                                            ws7.e().a(yk6Var2, 268);
                                            pm.h3(new uj6((byte) 1));
                                        }
                                        yk6Var2.i0 = true;
                                        if (b2 != 3) {
                                            if (jxbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (!jxbVar2.text.contains("PHONE_CODE_EMPTY") && !jxbVar2.text.contains("PHONE_CODE_INVALID")) {
                                                if (jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    yk6Var2.c(true);
                                                    tl6Var.a2(0, true, null, true);
                                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                                } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                                                } else {
                                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, "ErrorOccurred") + "\n" + jxbVar2.text);
                                                }
                                            } else {
                                                yk6Var2.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ik2 ik2Var = yk6Var2.f;
                                                vk2[] vk2VarArr = ik2Var.f;
                                                if (i5 < vk2VarArr.length) {
                                                    vk2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    ik2Var.e = false;
                                                    vk2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    return;
                                }
                                return;
                            default:
                                yk6Var2.j0 = false;
                                tl6 tl6Var2 = yk6Var2.y0;
                                tl6Var2.b2(false, true);
                                if (jxbVar2 == null) {
                                    led ledVar = (led) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(ledVar, true)) {
                                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                                    ledVar.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", yk6Var2.d);
                                    bundle2.putString("phoneHash", yk6Var2.c);
                                    bundle2.putString("code", x0eVar2.phone_code);
                                    yk6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            yk6 yk6Var3 = yk6Var2;
                                            switch (b3) {
                                                case 0:
                                                    yk6Var3.y0.a2(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    yk6Var3.y0.a2(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final yk6 yk6Var2 = this.b;
                final x0e x0eVar2 = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        x0e x0eVar22 = x0eVar2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        final yk6 yk6Var22 = yk6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = yk6Var22.l0;
                                tl6 tl6Var = yk6Var22.y0;
                                yk6Var22.y(false);
                                if (jxbVar2 == null) {
                                    yk6Var22.j0 = false;
                                    tl6Var.b2(false, true);
                                    yk6Var22.t();
                                    yk6Var22.s();
                                    if (tLObject2 instanceof ggd) {
                                        ggd ggdVar = (ggd) tLObject2;
                                        tl6Var.v0 = ggdVar.sim_check_required;
                                        okd okdVar = ggdVar.terms_of_service;
                                        if (okdVar != null) {
                                            tl6Var.y0 = okdVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", yk6Var22.d);
                                        bundle.putString("phoneHash", yk6Var22.c);
                                        bundle.putString("code", x0eVar22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", x0eVar22.auto_code_entry);
                                        yk6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                yk6 yk6Var3 = yk6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        yk6Var3.y0.a2(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        yk6Var3.y0.a2(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        yk6Var22.o(new mj6(yk6Var22, tLObject2, (byte) 4));
                                    }
                                } else {
                                    String str = jxbVar2.text;
                                    yk6Var22.k0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TLMethod<?> tLMethod = new TLMethod<>();
                                        i4 = ((e) tl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new mk6(yk6Var22, x0eVar22, (byte) 1), 10);
                                        yk6Var22.t();
                                        yk6Var22.s();
                                    } else {
                                        yk6Var22.j0 = false;
                                        tl6Var.b2(false, true);
                                        if ((b2 == 3 && ((i3 = yk6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = yk6Var22.m0) == 4 || i2 == 3)) || (b2 == 4 && ((i = yk6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            yk6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            ws7.e().a(yk6Var22, 267);
                                        } else if (b2 == 2) {
                                            pm.D3(true);
                                            ws7.e().a(yk6Var22, 267);
                                        } else if (b2 == 3) {
                                            pm.C3(true);
                                            ws7.e().a(yk6Var22, 268);
                                            pm.h3(new uj6((byte) 1));
                                        }
                                        yk6Var22.i0 = true;
                                        if (b2 != 3) {
                                            if (jxbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                                tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (!jxbVar2.text.contains("PHONE_CODE_EMPTY") && !jxbVar2.text.contains("PHONE_CODE_INVALID")) {
                                                if (jxbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    yk6Var22.c(true);
                                                    tl6Var.a2(0, true, null, true);
                                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751944, "CodeExpired"));
                                                } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131750605, "FloodWait"));
                                                } else {
                                                    tl6Var.P1(rf6.M0(2131745599, null), rf6.M0(2131751028, "ErrorOccurred") + "\n" + jxbVar2.text);
                                                }
                                            } else {
                                                yk6Var22.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ik2 ik2Var = yk6Var22.f;
                                                vk2[] vk2VarArr = ik2Var.f;
                                                if (i5 < vk2VarArr.length) {
                                                    vk2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    ik2Var.e = false;
                                                    vk2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    return;
                                }
                                return;
                            default:
                                yk6Var22.j0 = false;
                                tl6 tl6Var2 = yk6Var22.y0;
                                tl6Var2.b2(false, true);
                                if (jxbVar2 == null) {
                                    led ledVar = (led) tLObject2;
                                    if (!TwoStepVerificationActivity.i0(ledVar, true)) {
                                        sk.u0(tl6Var2.getParentActivity(), rf6.M0(2131743233, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(ledVar.getObjectSize());
                                    ledVar.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", yk6Var22.d);
                                    bundle2.putString("phoneHash", yk6Var22.c);
                                    bundle2.putString("code", x0eVar22.phone_code);
                                    yk6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            yk6 yk6Var3 = yk6Var22;
                                            switch (b3) {
                                                case 0:
                                                    yk6Var3.y0.a2(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    yk6Var3.y0.a2(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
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
