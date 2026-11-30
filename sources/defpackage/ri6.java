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
public final class ri6 implements RequestDelegate {
    public final byte a;
    public final dj6 b;
    public final TLRPC.TL_auth_signIn c;

    public ri6(dj6 dj6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final dj6 dj6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                hl.d3(new Runnable() {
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
                        final dj6 dj6Var2 = dj6Var;
                        switch (b) {
                            case 0:
                                byte b2 = dj6Var2.i0;
                                ak6 ak6Var = dj6Var2.v0;
                                dj6Var2.y(false);
                                if (tL_error2 == null) {
                                    dj6Var2.g0 = false;
                                    ak6Var.J1(false, true);
                                    dj6Var2.t();
                                    dj6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ak6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", dj6Var2.d);
                                        bundle.putString("phoneHash", dj6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        dj6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                dj6 dj6Var3 = dj6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        dj6Var3.v0.I1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        dj6Var3.v0.I1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        dj6Var2.o(new f66(dj6Var2, tLObject2, (byte) 21));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    dj6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) ak6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ri6(dj6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        dj6Var2.t();
                                        dj6Var2.s();
                                    } else {
                                        dj6Var2.g0 = false;
                                        ak6Var.J1(false, true);
                                        if ((b2 == 3 && ((i3 = dj6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = dj6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = dj6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            dj6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            lq7.e().a(dj6Var2, 261);
                                        } else if (b2 == 2) {
                                            hl.z3(true);
                                            lq7.e().a(dj6Var2, 261);
                                        } else if (b2 == 3) {
                                            hl.y3(true);
                                            lq7.e().a(dj6Var2, 262);
                                            hl.d3(new wm3((byte) 29));
                                        }
                                        dj6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    dj6Var2.c(true);
                                                    ak6Var.I1(0, true, null, true);
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                dj6Var2.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                kk2 kk2Var = dj6Var2.f;
                                                yk2[] yk2VarArr = kk2Var.f;
                                                if (i5 < yk2VarArr.length) {
                                                    yk2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    kk2Var.e = false;
                                                    yk2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    hl.U();
                                    hl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                dj6Var2.g0 = false;
                                ak6 ak6Var2 = dj6Var2.v0;
                                ak6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.a0(password, true)) {
                                        jj.u0(ak6Var2.getParentActivity(), xd6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", dj6Var2.d);
                                    bundle2.putString("phoneHash", dj6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    dj6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            dj6 dj6Var3 = dj6Var2;
                                            switch (b3) {
                                                case 0:
                                                    dj6Var3.v0.I1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    dj6Var3.v0.I1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final dj6 dj6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                hl.d3(new Runnable() {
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
                        final dj6 dj6Var22 = dj6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = dj6Var22.i0;
                                ak6 ak6Var = dj6Var22.v0;
                                dj6Var22.y(false);
                                if (tL_error2 == null) {
                                    dj6Var22.g0 = false;
                                    ak6Var.J1(false, true);
                                    dj6Var22.t();
                                    dj6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            ak6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", dj6Var22.d);
                                        bundle.putString("phoneHash", dj6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        dj6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                dj6 dj6Var3 = dj6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        dj6Var3.v0.I1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        dj6Var3.v0.I1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        dj6Var22.o(new f66(dj6Var22, tLObject2, (byte) 21));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    dj6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) ak6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ri6(dj6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        dj6Var22.t();
                                        dj6Var22.s();
                                    } else {
                                        dj6Var22.g0 = false;
                                        ak6Var.J1(false, true);
                                        if ((b2 == 3 && ((i3 = dj6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = dj6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = dj6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            dj6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            lq7.e().a(dj6Var22, 261);
                                        } else if (b2 == 2) {
                                            hl.z3(true);
                                            lq7.e().a(dj6Var22, 261);
                                        } else if (b2 == 3) {
                                            hl.y3(true);
                                            lq7.e().a(dj6Var22, 262);
                                            hl.d3(new wm3((byte) 29));
                                        }
                                        dj6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    dj6Var22.c(true);
                                                    ak6Var.I1(0, true, null, true);
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    ak6Var.y1(xd6.M0(2131745790, null), xd6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                dj6Var22.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                kk2 kk2Var = dj6Var22.f;
                                                yk2[] yk2VarArr = kk2Var.f;
                                                if (i5 < yk2VarArr.length) {
                                                    yk2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    kk2Var.e = false;
                                                    yk2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    hl.U();
                                    hl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                dj6Var22.g0 = false;
                                ak6 ak6Var2 = dj6Var22.v0;
                                ak6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.a0(password, true)) {
                                        jj.u0(ak6Var2.getParentActivity(), xd6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", dj6Var22.d);
                                    bundle2.putString("phoneHash", dj6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    dj6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            dj6 dj6Var3 = dj6Var22;
                                            switch (b3) {
                                                case 0:
                                                    dj6Var3.v0.I1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    dj6Var3.v0.I1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
