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
public final class fl6 implements RequestDelegate {
    public final byte a;
    public final hl6 b;

    public fl6(hl6 hl6Var, byte b) {
        this.a = b;
        this.b = hl6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hl6 hl6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hl6 hl6Var2 = hl6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    hl6Var2.n = (TL_account.Password) tLObject2;
                                    hl6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                nn6 nn6Var = hl6Var2.E;
                                nn6Var.z1(false, true);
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
                                            valueOf.setSpan(new cvb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = am.n0(jh6.M0(2131745735, null), valueOf);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.U = n0;
                                        ceVar.S = jh6.M0(2131745733, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(jh6.M0(2131751730, null), new e64(hl6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = nn6Var.showDialog(ceVar);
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
                                        G = jh6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    nn6Var.A1(jh6.M0(2131742337, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                                    return;
                                } else {
                                    nn6Var.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    return;
                                }
                            default:
                                nn6 nn6Var2 = hl6Var2.E;
                                hl6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new fl6(hl6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    nn6Var2.M1(false, true);
                                    hl6Var2.postDelayed(new b76(hl6Var2, tLObject2, (byte) 19), 150L);
                                    return;
                                } else {
                                    nn6Var2.z1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (nn6Var2.getParentActivity() != null) {
                                            hl6Var2.a.setText("");
                                            nn6.F1(hl6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = jh6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = jh6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.a0("FloodWaitTime", null, 2131750640, G2));
                                        return;
                                    } else {
                                        nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hl6 hl6Var2 = hl6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    hl6Var2.n = (TL_account.Password) tLObject2;
                                    hl6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                nn6 nn6Var = hl6Var2.E;
                                nn6Var.z1(false, true);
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
                                            valueOf.setSpan(new cvb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = am.n0(jh6.M0(2131745735, null), valueOf);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.U = n0;
                                        ceVar.S = jh6.M0(2131745733, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(jh6.M0(2131751730, null), new e64(hl6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = nn6Var.showDialog(ceVar);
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
                                        G = jh6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    nn6Var.A1(jh6.M0(2131742337, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                                    return;
                                } else {
                                    nn6Var.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    return;
                                }
                            default:
                                nn6 nn6Var2 = hl6Var2.E;
                                hl6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new fl6(hl6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    nn6Var2.M1(false, true);
                                    hl6Var2.postDelayed(new b76(hl6Var2, tLObject2, (byte) 19), 150L);
                                    return;
                                } else {
                                    nn6Var2.z1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (nn6Var2.getParentActivity() != null) {
                                            hl6Var2.a.setText("");
                                            nn6.F1(hl6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = jh6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = jh6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.a0("FloodWaitTime", null, 2131750640, G2));
                                        return;
                                    } else {
                                        nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hl6 hl6Var2 = hl6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    hl6Var2.n = (TL_account.Password) tLObject2;
                                    hl6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                nn6 nn6Var = hl6Var2.E;
                                nn6Var.z1(false, true);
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
                                            valueOf.setSpan(new cvb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = am.n0(jh6.M0(2131745735, null), valueOf);
                                        ce ceVar = alertDialog$Builder.a;
                                        ceVar.U = n0;
                                        ceVar.S = jh6.M0(2131745733, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(jh6.M0(2131751730, null), new e64(hl6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = nn6Var.showDialog(ceVar);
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
                                        G = jh6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    nn6Var.A1(jh6.M0(2131742337, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                                    return;
                                } else {
                                    nn6Var.A1(jh6.M0(2131745726, null), tL_error2.text);
                                    return;
                                }
                            default:
                                nn6 nn6Var2 = hl6Var2.E;
                                hl6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new fl6(hl6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    nn6Var2.M1(false, true);
                                    hl6Var2.postDelayed(new b76(hl6Var2, tLObject2, (byte) 19), 150L);
                                    return;
                                } else {
                                    nn6Var2.z1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (nn6Var2.getParentActivity() != null) {
                                            hl6Var2.a.setText("");
                                            nn6.F1(hl6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = jh6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = jh6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.a0("FloodWaitTime", null, 2131750640, G2));
                                        return;
                                    } else {
                                        nn6Var2.A1(jh6.M0(2131745726, null), tL_error2.text);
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
