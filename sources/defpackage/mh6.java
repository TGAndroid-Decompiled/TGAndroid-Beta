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
public final class mh6 implements RequestDelegate {
    public final byte a;
    public final yh6 b;
    public final TLRPC.TL_auth_signIn c;

    public mh6(yh6 yh6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = yh6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final yh6 yh6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                gl.d3(new Runnable() {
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
                        final yh6 yh6Var2 = yh6Var;
                        switch (b) {
                            case 0:
                                byte b2 = yh6Var2.i0;
                                vi6 vi6Var = yh6Var2.v0;
                                yh6Var2.y(false);
                                if (tL_error2 == null) {
                                    yh6Var2.g0 = false;
                                    vi6Var.J1(false, true);
                                    yh6Var2.t();
                                    yh6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vi6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", yh6Var2.d);
                                        bundle.putString("phoneHash", yh6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        yh6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                yh6 yh6Var3 = yh6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        yh6Var3.v0.I1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        yh6Var3.v0.I1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        yh6Var2.o(new c76(yh6Var2, tLObject2, (byte) 20));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    yh6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) vi6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new mh6(yh6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        yh6Var2.t();
                                        yh6Var2.s();
                                    } else {
                                        yh6Var2.g0 = false;
                                        vi6Var.J1(false, true);
                                        if ((b2 == 3 && ((i3 = yh6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = yh6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = yh6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            yh6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            ep7.e().a(yh6Var2, 261);
                                        } else if (b2 == 2) {
                                            gl.z3(true);
                                            ep7.e().a(yh6Var2, 261);
                                        } else if (b2 == 3) {
                                            gl.y3(true);
                                            ep7.e().a(yh6Var2, 262);
                                            gl.d3(new tm3((byte) 29));
                                        }
                                        yh6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    yh6Var2.c(true);
                                                    vi6Var.I1(0, true, null, true);
                                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                yh6Var2.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                jk2 jk2Var = yh6Var2.f;
                                                xk2[] xk2VarArr = jk2Var.f;
                                                if (i5 < xk2VarArr.length) {
                                                    xk2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    jk2Var.e = false;
                                                    xk2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    gl.U();
                                    gl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                yh6Var2.g0 = false;
                                vi6 vi6Var2 = yh6Var2.v0;
                                vi6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.Z(password, true)) {
                                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", yh6Var2.d);
                                    bundle2.putString("phoneHash", yh6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    yh6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            yh6 yh6Var3 = yh6Var2;
                                            switch (b3) {
                                                case 0:
                                                    yh6Var3.v0.I1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    yh6Var3.v0.I1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final yh6 yh6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                gl.d3(new Runnable() {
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
                        final yh6 yh6Var22 = yh6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = yh6Var22.i0;
                                vi6 vi6Var = yh6Var22.v0;
                                yh6Var22.y(false);
                                if (tL_error2 == null) {
                                    yh6Var22.g0 = false;
                                    vi6Var.J1(false, true);
                                    yh6Var22.t();
                                    yh6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            vi6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", yh6Var22.d);
                                        bundle.putString("phoneHash", yh6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        yh6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                yh6 yh6Var3 = yh6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        yh6Var3.v0.I1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        yh6Var3.v0.I1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        yh6Var22.o(new c76(yh6Var22, tLObject2, (byte) 20));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    yh6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) vi6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new mh6(yh6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        yh6Var22.t();
                                        yh6Var22.s();
                                    } else {
                                        yh6Var22.g0 = false;
                                        vi6Var.J1(false, true);
                                        if ((b2 == 3 && ((i3 = yh6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = yh6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = yh6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            yh6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            ep7.e().a(yh6Var22, 261);
                                        } else if (b2 == 2) {
                                            gl.z3(true);
                                            ep7.e().a(yh6Var22, 261);
                                        } else if (b2 == 3) {
                                            gl.y3(true);
                                            ep7.e().a(yh6Var22, 262);
                                            gl.d3(new tm3((byte) 29));
                                        }
                                        yh6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    yh6Var22.c(true);
                                                    vi6Var.I1(0, true, null, true);
                                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                                                } else {
                                                    vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751062, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                yh6Var22.w();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                jk2 jk2Var = yh6Var22.f;
                                                xk2[] xk2VarArr = jk2Var.f;
                                                if (i5 < xk2VarArr.length) {
                                                    xk2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    jk2Var.e = false;
                                                    xk2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    gl.U();
                                    gl.y3(false);
                                    return;
                                }
                                return;
                            default:
                                yh6Var22.g0 = false;
                                vi6 vi6Var2 = yh6Var22.v0;
                                vi6Var2.J1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.Z(password, true)) {
                                        ij.u0(vi6Var2.getParentActivity(), sc6.M0(2131743467, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", yh6Var22.d);
                                    bundle2.putString("phoneHash", yh6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    yh6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            yh6 yh6Var3 = yh6Var22;
                                            switch (b3) {
                                                case 0:
                                                    yh6Var3.v0.I1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    yh6Var3.v0.I1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
