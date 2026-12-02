package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jk6 implements RequestDelegate {
    public final byte a;
    public final vk6 b;
    public final TLRPC.TL_auth_signIn c;

    public jk6(vk6 vk6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = vk6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final vk6 vk6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn2 = tL_auth_signIn;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final vk6 vk6Var2 = vk6Var;
                        switch (b) {
                            case 0:
                                byte b2 = vk6Var2.i0;
                                sl6 sl6Var = vk6Var2.v0;
                                vk6Var2.y(false);
                                if (tL_error2 == null) {
                                    vk6Var2.g0 = false;
                                    sl6Var.K1(false, true);
                                    vk6Var2.t();
                                    vk6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            sl6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vk6Var2.d);
                                        bundle.putString("phoneHash", vk6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        vk6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                vk6 vk6Var3 = vk6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        vk6Var3.v0.J1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        vk6Var3.v0.J1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        vk6Var2.o(new x96(vk6Var2, tLObject2, (byte) 20));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    vk6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) sl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new jk6(vk6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        vk6Var2.t();
                                        vk6Var2.s();
                                    } else {
                                        vk6Var2.g0 = false;
                                        sl6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = vk6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = vk6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = vk6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            vk6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            es7.e().a(vk6Var2, 261);
                                        } else if (b2 == 2) {
                                            ol.z3(true);
                                            es7.e().a(vk6Var2, 261);
                                        } else if (b2 == 3) {
                                            ol.y3(true);
                                            es7.e().a(vk6Var2, 262);
                                            ol.d3(new go3((byte) 29));
                                        }
                                        vk6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    vk6Var2.c(true);
                                                    sl6Var.J1(0, true, null, true);
                                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                vk6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ql2 ql2Var = vk6Var2.f;
                                                em2[] em2VarArr = ql2Var.f;
                                                if (i5 < em2VarArr.length) {
                                                    em2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    ql2Var.e = false;
                                                    em2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    return;
                                }
                                return;
                            default:
                                vk6Var2.g0 = false;
                                sl6 sl6Var2 = vk6Var2.v0;
                                sl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(sl6Var2.getParentActivity(), pf6.M0(2131743461, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vk6Var2.d);
                                    bundle2.putString("phoneHash", vk6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    vk6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            vk6 vk6Var3 = vk6Var2;
                                            switch (b3) {
                                                case 0:
                                                    vk6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    vk6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final vk6 vk6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b = r5;
                        TLRPC.TL_auth_signIn tL_auth_signIn22 = tL_auth_signIn2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final vk6 vk6Var22 = vk6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = vk6Var22.i0;
                                sl6 sl6Var = vk6Var22.v0;
                                vk6Var22.y(false);
                                if (tL_error2 == null) {
                                    vk6Var22.g0 = false;
                                    sl6Var.K1(false, true);
                                    vk6Var22.t();
                                    vk6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            sl6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vk6Var22.d);
                                        bundle.putString("phoneHash", vk6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        vk6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                vk6 vk6Var3 = vk6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        vk6Var3.v0.J1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        vk6Var3.v0.J1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        vk6Var22.o(new x96(vk6Var22, tLObject2, (byte) 20));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    vk6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) sl6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new jk6(vk6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        vk6Var22.t();
                                        vk6Var22.s();
                                    } else {
                                        vk6Var22.g0 = false;
                                        sl6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = vk6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = vk6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = vk6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            vk6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            es7.e().a(vk6Var22, 261);
                                        } else if (b2 == 2) {
                                            ol.z3(true);
                                            es7.e().a(vk6Var22, 261);
                                        } else if (b2 == 3) {
                                            ol.y3(true);
                                            es7.e().a(vk6Var22, 262);
                                            ol.d3(new go3((byte) 29));
                                        }
                                        vk6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    vk6Var22.c(true);
                                                    sl6Var.J1(0, true, null, true);
                                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                vk6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ql2 ql2Var = vk6Var22.f;
                                                em2[] em2VarArr = ql2Var.f;
                                                if (i5 < em2VarArr.length) {
                                                    em2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    ql2Var.e = false;
                                                    em2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    ol.U();
                                    ol.y3(false);
                                    return;
                                }
                                return;
                            default:
                                vk6Var22.g0 = false;
                                sl6 sl6Var2 = vk6Var22.v0;
                                sl6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        qj.u0(sl6Var2.getParentActivity(), pf6.M0(2131743461, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vk6Var22.d);
                                    bundle2.putString("phoneHash", vk6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    vk6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            vk6 vk6Var3 = vk6Var22;
                                            switch (b3) {
                                                case 0:
                                                    vk6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    vk6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
