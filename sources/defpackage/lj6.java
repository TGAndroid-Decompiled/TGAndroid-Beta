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
public final class lj6 implements RequestDelegate {
    public final byte a;
    public final nj6 b;

    public lj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nj6 nj6Var = this.b;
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
                        nj6 nj6Var2 = nj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    nj6Var2.n = (TL_account.Password) tLObject2;
                                    nj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                sl6 sl6Var = nj6Var2.E;
                                sl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (sl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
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
                                            valueOf.setSpan(new qsb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(pf6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = pf6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(nj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = sl6Var.showDialog(pdVar);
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
                                        G = pf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = pf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    sl6Var.z1(pf6.M0(2131742404, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    sl6Var.z1(pf6.M0(2131745785, null), tL_error2.text);
                                    return;
                                }
                            default:
                                sl6 sl6Var2 = nj6Var2.E;
                                nj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) sl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(nj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    sl6Var2.K1(false, true);
                                    nj6Var2.postDelayed(new x96(nj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    sl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (sl6Var2.getParentActivity() != null) {
                                            nj6Var2.a.setText("");
                                            sl6.E1(nj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = pf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = pf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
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
                        nj6 nj6Var2 = nj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    nj6Var2.n = (TL_account.Password) tLObject2;
                                    nj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                sl6 sl6Var = nj6Var2.E;
                                sl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (sl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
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
                                            valueOf.setSpan(new qsb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(pf6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = pf6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(nj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = sl6Var.showDialog(pdVar);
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
                                        G = pf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = pf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    sl6Var.z1(pf6.M0(2131742404, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    sl6Var.z1(pf6.M0(2131745785, null), tL_error2.text);
                                    return;
                                }
                            default:
                                sl6 sl6Var2 = nj6Var2.E;
                                nj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) sl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(nj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    sl6Var2.K1(false, true);
                                    nj6Var2.postDelayed(new x96(nj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    sl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (sl6Var2.getParentActivity() != null) {
                                            nj6Var2.a.setText("");
                                            sl6.E1(nj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = pf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = pf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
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
                        nj6 nj6Var2 = nj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    nj6Var2.n = (TL_account.Password) tLObject2;
                                    nj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                sl6 sl6Var = nj6Var2.E;
                                sl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (sl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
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
                                            valueOf.setSpan(new qsb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(pf6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = pf6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(nj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = sl6Var.showDialog(pdVar);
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
                                        G = pf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = pf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    sl6Var.z1(pf6.M0(2131742404, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    sl6Var.z1(pf6.M0(2131745785, null), tL_error2.text);
                                    return;
                                }
                            default:
                                sl6 sl6Var2 = nj6Var2.E;
                                nj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) sl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(nj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    sl6Var2.K1(false, true);
                                    nj6Var2.postDelayed(new x96(nj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    sl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (sl6Var2.getParentActivity() != null) {
                                            nj6Var2.a.setText("");
                                            sl6.E1(nj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = pf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = pf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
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
