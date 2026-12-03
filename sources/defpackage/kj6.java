package defpackage;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kj6 implements RequestDelegate {
    public final byte a;
    public final mj6 b;

    public kj6(mj6 mj6Var, byte b) {
        this.a = b;
        this.b = mj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mj6 mj6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    mj6Var2.n = (TL_account.Password) tLObject2;
                                    mj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                rl6 rl6Var = mj6Var2.E;
                                rl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (rl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new psb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(of6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = of6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(of6.M0(2131751728, null), new x54(mj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = rl6Var.showDialog(pdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.z(tL_error2.text).intValue();
                                    if (intValue < 60) {
                                        G = of6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = of6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    rl6Var.z1(of6.M0(2131742404, null), of6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    rl6Var.z1(of6.M0(2131745785, null), tL_error2.text);
                                    return;
                                }
                            default:
                                rl6 rl6Var2 = mj6Var2.E;
                                mj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) rl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new kj6(mj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    rl6Var2.K1(false, true);
                                    mj6Var2.postDelayed(new w96(mj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    rl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (rl6Var2.getParentActivity() != null) {
                                            mj6Var2.a.setText("");
                                            rl6.E1(mj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = of6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = of6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        rl6Var2.z1(of6.M0(2131745785, null), of6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    mj6Var2.n = (TL_account.Password) tLObject2;
                                    mj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                rl6 rl6Var = mj6Var2.E;
                                rl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (rl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new psb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(of6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = of6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(of6.M0(2131751728, null), new x54(mj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = rl6Var.showDialog(pdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.z(tL_error2.text).intValue();
                                    if (intValue < 60) {
                                        G = of6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = of6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    rl6Var.z1(of6.M0(2131742404, null), of6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    rl6Var.z1(of6.M0(2131745785, null), tL_error2.text);
                                    return;
                                }
                            default:
                                rl6 rl6Var2 = mj6Var2.E;
                                mj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) rl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new kj6(mj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    rl6Var2.K1(false, true);
                                    mj6Var2.postDelayed(new w96(mj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    rl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (rl6Var2.getParentActivity() != null) {
                                            mj6Var2.a.setText("");
                                            rl6.E1(mj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = of6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = of6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        rl6Var2.z1(of6.M0(2131745785, null), of6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mj6 mj6Var2 = mj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    mj6Var2.n = (TL_account.Password) tLObject2;
                                    mj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                rl6 rl6Var = mj6Var2.E;
                                rl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (rl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new psb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(of6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = of6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(of6.M0(2131751728, null), new x54(mj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = rl6Var.showDialog(pdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.z(tL_error2.text).intValue();
                                    if (intValue < 60) {
                                        G = of6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = of6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    rl6Var.z1(of6.M0(2131742404, null), of6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    rl6Var.z1(of6.M0(2131745785, null), tL_error2.text);
                                    return;
                                }
                            default:
                                rl6 rl6Var2 = mj6Var2.E;
                                mj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) rl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new kj6(mj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    rl6Var2.K1(false, true);
                                    mj6Var2.postDelayed(new w96(mj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    rl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (rl6Var2.getParentActivity() != null) {
                                            mj6Var2.a.setText("");
                                            rl6.E1(mj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = of6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = of6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        rl6Var2.z1(of6.M0(2131745785, null), of6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
        }
    }
}
