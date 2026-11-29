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
public final class ii6 implements RequestDelegate {
    public final byte a;
    public final vi6 b;
    public final TLRPC.TL_auth_signIn c;

    public ii6(vi6 vi6Var, TLRPC.TL_auth_signIn tL_auth_signIn, byte b) {
        this.a = b;
        this.b = vi6Var;
        this.c = tL_auth_signIn;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final vi6 vi6Var = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn = this.c;
                hm.c3(new Runnable() {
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
                        final vi6 vi6Var2 = vi6Var;
                        switch (b) {
                            case 0:
                                byte b2 = vi6Var2.i0;
                                rj6 rj6Var = vi6Var2.v0;
                                vi6Var2.y(false);
                                if (tL_error2 == null) {
                                    vi6Var2.g0 = false;
                                    rj6Var.K1(false, true);
                                    vi6Var2.t();
                                    vi6Var2.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rj6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vi6Var2.d);
                                        bundle.putString("phoneHash", vi6Var2.c);
                                        bundle.putString("code", tL_auth_signIn2.phone_code);
                                        vi6Var2.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle2 = bundle;
                                                vi6 vi6Var3 = vi6Var2;
                                                switch (b3) {
                                                    case 0:
                                                        vi6Var3.v0.J1(5, true, bundle2, false);
                                                        return;
                                                    default:
                                                        vi6Var3.v0.J1(6, true, bundle2, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        vi6Var2.o(new x56(vi6Var2, tLObject2, (byte) 21));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    vi6Var2.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) rj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ii6(vi6Var2, tL_auth_signIn2, (byte) 1), 10);
                                        vi6Var2.t();
                                        vi6Var2.s();
                                    } else {
                                        vi6Var2.g0 = false;
                                        rj6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = vi6Var2.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = vi6Var2.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = vi6Var2.j0) == 2 || i == 17 || i == 16)))) {
                                            vi6Var2.r();
                                        }
                                        if (b2 == 15) {
                                            op7.e().a(vi6Var2, 261);
                                        } else if (b2 == 2) {
                                            hm.y3(true);
                                            op7.e().a(vi6Var2, 261);
                                        } else if (b2 == 3) {
                                            hm.x3(true);
                                            op7.e().a(vi6Var2, 262);
                                            hm.c3(new qn3((byte) 29));
                                        }
                                        vi6Var2.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    vi6Var2.c(true);
                                                    rj6Var.J1(0, true, null, true);
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                                                } else {
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                vi6Var2.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                il2 il2Var = vi6Var2.f;
                                                vl2[] vl2VarArr = il2Var.f;
                                                if (i5 < vl2VarArr.length) {
                                                    vl2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    il2Var.e = false;
                                                    vl2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    hm.T();
                                    hm.x3(false);
                                    return;
                                }
                                return;
                            default:
                                vi6Var2.g0 = false;
                                rj6 rj6Var2 = vi6Var2.v0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vi6Var2.d);
                                    bundle2.putString("phoneHash", vi6Var2.c);
                                    bundle2.putString("code", tL_auth_signIn2.phone_code);
                                    vi6Var2.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            vi6 vi6Var3 = vi6Var2;
                                            switch (b3) {
                                                case 0:
                                                    vi6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    vi6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
            default:
                final vi6 vi6Var2 = this.b;
                final TLRPC.TL_auth_signIn tL_auth_signIn2 = this.c;
                hm.c3(new Runnable() {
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
                        final vi6 vi6Var22 = vi6Var2;
                        switch (b) {
                            case 0:
                                byte b2 = vi6Var22.i0;
                                rj6 rj6Var = vi6Var22.v0;
                                vi6Var22.y(false);
                                if (tL_error2 == null) {
                                    vi6Var22.g0 = false;
                                    rj6Var.K1(false, true);
                                    vi6Var22.t();
                                    vi6Var22.s();
                                    if (tLObject2 instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
                                        TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) tLObject2).terms_of_service;
                                        if (tL_help_termsOfService != null) {
                                            rj6Var.s0 = tL_help_termsOfService;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", vi6Var22.d);
                                        bundle.putString("phoneHash", vi6Var22.c);
                                        bundle.putString("code", tL_auth_signIn22.phone_code);
                                        vi6Var22.o(new Runnable() {
                                            @Override
                                            public final void run() {
                                                byte b3 = r3;
                                                Bundle bundle22 = bundle;
                                                vi6 vi6Var3 = vi6Var22;
                                                switch (b3) {
                                                    case 0:
                                                        vi6Var3.v0.J1(5, true, bundle22, false);
                                                        return;
                                                    default:
                                                        vi6Var3.v0.J1(6, true, bundle22, false);
                                                        return;
                                                }
                                            }
                                        });
                                    } else {
                                        vi6Var22.o(new x56(vi6Var22, tLObject2, (byte) 21));
                                    }
                                } else {
                                    String str = tL_error2.text;
                                    vi6Var22.h0 = str;
                                    if (str.contains("SESSION_PASSWORD_NEEDED")) {
                                        TL_account.getPassword getpassword = new TL_account.getPassword();
                                        i4 = ((e) rj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(getpassword, new ii6(vi6Var22, tL_auth_signIn22, (byte) 1), 10);
                                        vi6Var22.t();
                                        vi6Var22.s();
                                    } else {
                                        vi6Var22.g0 = false;
                                        rj6Var.K1(false, true);
                                        if ((b2 == 3 && ((i3 = vi6Var22.j0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b2 == 2 && ((i2 = vi6Var22.j0) == 4 || i2 == 3)) || (b2 == 4 && ((i = vi6Var22.j0) == 2 || i == 17 || i == 16)))) {
                                            vi6Var22.r();
                                        }
                                        if (b2 == 15) {
                                            op7.e().a(vi6Var22, 261);
                                        } else if (b2 == 2) {
                                            hm.y3(true);
                                            op7.e().a(vi6Var22, 261);
                                        } else if (b2 == 3) {
                                            hm.x3(true);
                                            op7.e().a(vi6Var22, 262);
                                            hm.c3(new qn3((byte) 29));
                                        }
                                        vi6Var22.f0 = true;
                                        if (b2 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, "InvalidPhoneNumber"));
                                            } else if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    vi6Var22.c(true);
                                                    rj6Var.J1(0, true, null, true);
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                                                } else {
                                                    rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, "ErrorOccurred") + "\n" + tL_error2.text);
                                                }
                                            } else {
                                                vi6Var22.x();
                                                return;
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                il2 il2Var = vi6Var22.f;
                                                vl2[] vl2VarArr = il2Var.f;
                                                if (i5 < vl2VarArr.length) {
                                                    vl2VarArr[i5].setText("");
                                                    i5++;
                                                } else {
                                                    il2Var.e = false;
                                                    vl2VarArr[0].requestFocus();
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                if (b2 == 3) {
                                    hm.T();
                                    hm.x3(false);
                                    return;
                                }
                                return;
                            default:
                                vi6Var22.g0 = false;
                                rj6 rj6Var2 = vi6Var22.v0;
                                rj6Var2.K1(false, true);
                                if (tL_error2 == null) {
                                    TL_account.Password password = (TL_account.Password) tLObject2;
                                    if (!TwoStepVerificationActivity.b0(password, true)) {
                                        jk.u0(rj6Var2.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                                        return;
                                    }
                                    final Bundle bundle2 = new Bundle();
                                    SerializedData serializedData = new SerializedData(password.getObjectSize());
                                    password.serializeToStream(serializedData);
                                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                    bundle2.putString("phoneFormated", vi6Var22.d);
                                    bundle2.putString("phoneHash", vi6Var22.c);
                                    bundle2.putString("code", tL_auth_signIn22.phone_code);
                                    vi6Var22.o(new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b3 = r3;
                                            Bundle bundle22 = bundle2;
                                            vi6 vi6Var3 = vi6Var22;
                                            switch (b3) {
                                                case 0:
                                                    vi6Var3.v0.J1(5, true, bundle22, false);
                                                    return;
                                                default:
                                                    vi6Var3.v0.J1(6, true, bundle22, false);
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                }
                                rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
