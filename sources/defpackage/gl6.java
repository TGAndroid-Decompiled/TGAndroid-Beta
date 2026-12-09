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
public final class gl6 implements RequestDelegate {
    public final byte a;
    public final il6 b;

    public gl6(il6 il6Var, byte b) {
        this.a = b;
        this.b = il6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final il6 il6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        il6 il6Var2 = il6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    il6Var2.n = (TL_account.Password) tLObject2;
                                    il6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                nn6 nn6Var = il6Var2.E;
                                nn6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (nn6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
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
                                            valueOf.setSpan(new gvb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(kh6.M0(2131745743, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = kh6.M0(2131745741, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(kh6.M0(2131751729, null), new g64(il6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = nn6Var.showDialog(deVar);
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
                                        G = kh6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    nn6Var.z1(kh6.M0(2131742351, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
                                    return;
                                } else {
                                    nn6Var.z1(kh6.M0(2131745734, null), tL_error2.text);
                                    return;
                                }
                            default:
                                nn6 nn6Var2 = il6Var2.E;
                                il6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new gl6(il6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    nn6Var2.L1(false, true);
                                    il6Var2.postDelayed(new g76(il6Var2, tLObject2, (byte) 18), 150L);
                                    return;
                                } else {
                                    nn6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (nn6Var2.getParentActivity() != null) {
                                            il6Var2.a.setText("");
                                            nn6.E1(il6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = kh6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = kh6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.a0("FloodWaitTime", null, 2131750639, G2));
                                        return;
                                    } else {
                                        nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        il6 il6Var2 = il6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    il6Var2.n = (TL_account.Password) tLObject2;
                                    il6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                nn6 nn6Var = il6Var2.E;
                                nn6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (nn6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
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
                                            valueOf.setSpan(new gvb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(kh6.M0(2131745743, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = kh6.M0(2131745741, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(kh6.M0(2131751729, null), new g64(il6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = nn6Var.showDialog(deVar);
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
                                        G = kh6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    nn6Var.z1(kh6.M0(2131742351, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
                                    return;
                                } else {
                                    nn6Var.z1(kh6.M0(2131745734, null), tL_error2.text);
                                    return;
                                }
                            default:
                                nn6 nn6Var2 = il6Var2.E;
                                il6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new gl6(il6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    nn6Var2.L1(false, true);
                                    il6Var2.postDelayed(new g76(il6Var2, tLObject2, (byte) 18), 150L);
                                    return;
                                } else {
                                    nn6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (nn6Var2.getParentActivity() != null) {
                                            il6Var2.a.setText("");
                                            nn6.E1(il6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = kh6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = kh6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.a0("FloodWaitTime", null, 2131750639, G2));
                                        return;
                                    } else {
                                        nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        il6 il6Var2 = il6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    il6Var2.n = (TL_account.Password) tLObject2;
                                    il6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                nn6 nn6Var = il6Var2.E;
                                nn6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (nn6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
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
                                            valueOf.setSpan(new gvb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(kh6.M0(2131745743, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = kh6.M0(2131745741, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(kh6.M0(2131751729, null), new g64(il6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = nn6Var.showDialog(deVar);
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
                                        G = kh6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    nn6Var.z1(kh6.M0(2131742351, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
                                    return;
                                } else {
                                    nn6Var.z1(kh6.M0(2131745734, null), tL_error2.text);
                                    return;
                                }
                            default:
                                nn6 nn6Var2 = il6Var2.E;
                                il6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new gl6(il6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    nn6Var2.L1(false, true);
                                    il6Var2.postDelayed(new g76(il6Var2, tLObject2, (byte) 18), 150L);
                                    return;
                                } else {
                                    nn6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (nn6Var2.getParentActivity() != null) {
                                            il6Var2.a.setText("");
                                            nn6.E1(il6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = kh6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = kh6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.a0("FloodWaitTime", null, 2131750639, G2));
                                        return;
                                    } else {
                                        nn6Var2.z1(kh6.M0(2131745734, null), tL_error2.text);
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
