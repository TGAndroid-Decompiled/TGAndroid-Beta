package defpackage;

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class om6 implements Runnable {
    public final byte a = 0;
    public final vm6 b;
    public final TLRPC.TL_error c;
    public final TLObject d;
    public final String e;

    public om6(vm6 vm6Var, TLRPC.TL_error tL_error, String str, TLObject tLObject) {
        this.b = vm6Var;
        this.c = tL_error;
        this.e = str;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        final vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                tm6 tm6Var = vm6Var.a;
                kp6 kp6Var = vm6Var.d0;
                kp6Var.O1(false, true);
                if (tL_error == null) {
                    vm6Var.I = false;
                    kp6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", vm6Var.M);
                    bundle.putString("ephone", vm6Var.N);
                    bundle.putString("phoneFormated", vm6Var.P);
                    bundle.putString("phoneHash", vm6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof e8d) {
                        e8d e8dVar = (e8d) tLObject;
                        kp6Var.v0 = e8dVar.sim_check_required;
                        icd icdVar = e8dVar.terms_of_service;
                        if (icdVar != null) {
                            kp6Var.y0 = icdVar;
                        }
                        vm6Var.n(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                Bundle bundle2 = bundle;
                                vm6 vm6Var2 = vm6Var;
                                switch (b2) {
                                    case 0:
                                        vm6Var2.d0.a2(5, true, bundle2, false);
                                        return;
                                    default:
                                        vm6Var2.d0.a2(6, true, bundle2, false);
                                        return;
                                }
                            }
                        });
                    } else {
                        vm6Var.n(new hz5(vm6Var, tLObject, bundle, (byte) 29));
                    }
                } else if (tL_error.text.contains("SESSION_PASSWORD_NEEDED")) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    i = ((e) kp6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new mm6(vm6Var, str, (byte) 1), 10);
                } else {
                    vm6Var.I = false;
                    kp6Var.b2(false, true);
                    if (tL_error.text.contains("EMAIL_ADDRESS_INVALID")) {
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751127, null));
                    } else if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                        kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (!tL_error.text.contains("CODE_EMPTY") && !tL_error.text.contains("CODE_INVALID") && !tL_error.text.contains("EMAIL_CODE_INVALID") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("EMAIL_NOT_ALLOWED")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751123, null));
                        } else if (tL_error.text.contains("EMAIL_TOKEN_INVALID")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751120, null));
                        } else if (tL_error.text.contains("EMAIL_VERIFY_EXPIRED")) {
                            kp6Var.a2(0, true, null, true);
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                        } else {
                            kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                    } else {
                        pm6 pm6Var = vm6Var.W;
                        um6 um6Var = vm6Var.U;
                        try {
                            tm6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            im2[] im2VarArr = tm6Var.f;
                            if (i2 < im2VarArr.length) {
                                im2VarArr[i2].setText("");
                                tm6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (um6Var.getCurrentView() == vm6Var.e) {
                                    um6Var.showNext();
                                    nm.Y3(vm6Var.h, false, 1.0f, true, true);
                                }
                                tm6Var.f[0].requestFocus();
                                nm.F3(10.0f, tm6Var, new pm6(vm6Var, (byte) 3));
                                vm6Var.removeCallbacks(pm6Var);
                                vm6Var.postDelayed(pm6Var, 5000L);
                                vm6Var.V = true;
                            }
                        }
                    }
                    if (tm6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            im2[] im2VarArr2 = tm6Var.f;
                            if (i3 < im2VarArr2.length) {
                                im2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                im2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    tm6Var.e = false;
                }
                vm6Var.J = null;
                return;
            default:
                vm6Var.I = false;
                kp6 kp6Var2 = vm6Var.d0;
                kp6Var2.b2(false, true);
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject;
                    if (!TwoStepVerificationActivity.j0(j6dVar, true)) {
                        qk.u0(kp6Var2.getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                        return;
                    }
                    final Bundle bundle2 = new Bundle();
                    SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                    j6dVar.serializeToStream(serializedData);
                    bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                    bundle2.putString("phoneFormated", vm6Var.P);
                    bundle2.putString("phoneHash", vm6Var.Q);
                    bundle2.putString("code", str);
                    vm6Var.n(new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            Bundle bundle22 = bundle2;
                            vm6 vm6Var2 = vm6Var;
                            switch (b2) {
                                case 0:
                                    vm6Var2.d0.a2(5, true, bundle22, false);
                                    return;
                                default:
                                    vm6Var2.d0.a2(6, true, bundle22, false);
                                    return;
                            }
                        }
                    });
                    return;
                }
                kp6Var2.P1(fj6.M0(2131745599, null), tL_error.text);
                return;
        }
    }

    public om6(vm6 vm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.b = vm6Var;
        this.c = tL_error;
        this.d = tLObject;
        this.e = str;
    }
}
