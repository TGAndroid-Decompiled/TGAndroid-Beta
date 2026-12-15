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
public final class bm6 implements RequestDelegate {
    public final byte a;
    public final dm6 b;

    public bm6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dm6 dm6Var = this.b;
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
                        dm6 dm6Var2 = dm6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    dm6Var2.n = (TL_account.Password) tLObject2;
                                    dm6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                io6 io6Var = dm6Var2.E;
                                io6Var.z1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (io6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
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
                                            valueOf.setSpan(new pwb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(fi6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = fi6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fi6.M0(2131751730, null), new s64(dm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = io6Var.showDialog(deVar);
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
                                        G = fi6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    io6Var.A1(fi6.M0(2131742317, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                                    return;
                                } else {
                                    io6Var.A1(fi6.M0(2131745710, null), tL_error2.text);
                                    return;
                                }
                            default:
                                io6 io6Var2 = dm6Var2.E;
                                dm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) io6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bm6(dm6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    io6Var2.M1(false, true);
                                    dm6Var2.postDelayed(new x76(dm6Var2, tLObject2, (byte) 18), 150L);
                                    return;
                                } else {
                                    io6Var2.z1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (io6Var2.getParentActivity() != null) {
                                            dm6Var2.a.setText("");
                                            io6.F1(dm6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fi6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fi6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        io6Var2.A1(fi6.M0(2131745710, null), fi6.a0("FloodWaitTime", null, 2131750640, G2));
                                        return;
                                    } else {
                                        io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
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
                        dm6 dm6Var2 = dm6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    dm6Var2.n = (TL_account.Password) tLObject2;
                                    dm6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                io6 io6Var = dm6Var2.E;
                                io6Var.z1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (io6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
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
                                            valueOf.setSpan(new pwb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(fi6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = fi6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fi6.M0(2131751730, null), new s64(dm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = io6Var.showDialog(deVar);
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
                                        G = fi6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    io6Var.A1(fi6.M0(2131742317, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                                    return;
                                } else {
                                    io6Var.A1(fi6.M0(2131745710, null), tL_error2.text);
                                    return;
                                }
                            default:
                                io6 io6Var2 = dm6Var2.E;
                                dm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) io6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bm6(dm6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    io6Var2.M1(false, true);
                                    dm6Var2.postDelayed(new x76(dm6Var2, tLObject2, (byte) 18), 150L);
                                    return;
                                } else {
                                    io6Var2.z1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (io6Var2.getParentActivity() != null) {
                                            dm6Var2.a.setText("");
                                            io6.F1(dm6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fi6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fi6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        io6Var2.A1(fi6.M0(2131745710, null), fi6.a0("FloodWaitTime", null, 2131750640, G2));
                                        return;
                                    } else {
                                        io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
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
                        dm6 dm6Var2 = dm6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    dm6Var2.n = (TL_account.Password) tLObject2;
                                    dm6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                io6 io6Var = dm6Var2.E;
                                io6Var.z1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (io6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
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
                                            valueOf.setSpan(new pwb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(fi6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = fi6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fi6.M0(2131751730, null), new s64(dm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = io6Var.showDialog(deVar);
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
                                        G = fi6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    io6Var.A1(fi6.M0(2131742317, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                                    return;
                                } else {
                                    io6Var.A1(fi6.M0(2131745710, null), tL_error2.text);
                                    return;
                                }
                            default:
                                io6 io6Var2 = dm6Var2.E;
                                dm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) io6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bm6(dm6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    io6Var2.M1(false, true);
                                    dm6Var2.postDelayed(new x76(dm6Var2, tLObject2, (byte) 18), 150L);
                                    return;
                                } else {
                                    io6Var2.z1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (io6Var2.getParentActivity() != null) {
                                            dm6Var2.a.setText("");
                                            io6.F1(dm6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fi6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fi6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        io6Var2.A1(fi6.M0(2131745710, null), fi6.a0("FloodWaitTime", null, 2131750640, G2));
                                        return;
                                    } else {
                                        io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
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
