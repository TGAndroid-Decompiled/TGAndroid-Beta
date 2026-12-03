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
public final class mj6 implements RequestDelegate {
    public final byte a;
    public final oj6 b;

    public mj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oj6 oj6Var2 = oj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    oj6Var2.n = (TL_account.Password) tLObject2;
                                    oj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                tl6 tl6Var = oj6Var2.E;
                                tl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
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
                                        SpannableStringBuilder n0 = pl.n0(qf6.M0(2131745791, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = qf6.M0(2131745789, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(oj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = tl6Var.showDialog(qdVar);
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
                                        G = qf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = qf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    tl6Var.z1(qf6.M0(2131742401, null), qf6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    tl6Var.z1(qf6.M0(2131745782, null), tL_error2.text);
                                    return;
                                }
                            default:
                                tl6 tl6Var2 = oj6Var2.E;
                                oj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(oj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    tl6Var2.K1(false, true);
                                    oj6Var2.postDelayed(new y96(oj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    tl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (tl6Var2.getParentActivity() != null) {
                                            oj6Var2.a.setText("");
                                            tl6.E1(oj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = qf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = qf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        tl6Var2.z1(qf6.M0(2131745782, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oj6 oj6Var2 = oj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    oj6Var2.n = (TL_account.Password) tLObject2;
                                    oj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                tl6 tl6Var = oj6Var2.E;
                                tl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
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
                                        SpannableStringBuilder n0 = pl.n0(qf6.M0(2131745791, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = qf6.M0(2131745789, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(oj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = tl6Var.showDialog(qdVar);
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
                                        G = qf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = qf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    tl6Var.z1(qf6.M0(2131742401, null), qf6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    tl6Var.z1(qf6.M0(2131745782, null), tL_error2.text);
                                    return;
                                }
                            default:
                                tl6 tl6Var2 = oj6Var2.E;
                                oj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(oj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    tl6Var2.K1(false, true);
                                    oj6Var2.postDelayed(new y96(oj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    tl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (tl6Var2.getParentActivity() != null) {
                                            oj6Var2.a.setText("");
                                            tl6.E1(oj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = qf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = qf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        tl6Var2.z1(qf6.M0(2131745782, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oj6 oj6Var2 = oj6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    oj6Var2.n = (TL_account.Password) tLObject2;
                                    oj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                tl6 tl6Var = oj6Var2.E;
                                tl6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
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
                                        SpannableStringBuilder n0 = pl.n0(qf6.M0(2131745791, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = qf6.M0(2131745789, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(oj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = tl6Var.showDialog(qdVar);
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
                                        G = qf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = qf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    tl6Var.z1(qf6.M0(2131742401, null), qf6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    tl6Var.z1(qf6.M0(2131745782, null), tL_error2.text);
                                    return;
                                }
                            default:
                                tl6 tl6Var2 = oj6Var2.E;
                                oj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(oj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    tl6Var2.K1(false, true);
                                    oj6Var2.postDelayed(new y96(oj6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    tl6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (tl6Var2.getParentActivity() != null) {
                                            oj6Var2.a.setText("");
                                            tl6.E1(oj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = qf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = qf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        tl6Var2.z1(qf6.M0(2131745782, null), tL_error2.text);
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
