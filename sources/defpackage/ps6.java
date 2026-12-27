package defpackage;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ps6 implements RequestDelegate {
    public final byte a;
    public final rs6 b;

    public ps6(rs6 rs6Var, byte b) {
        this.a = b;
        this.b = rs6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final rs6 rs6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rs6 rs6Var2 = rs6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    rs6Var2.n = (TL_account.Password) tLObject2;
                                    rs6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                xu6 xu6Var = rs6Var2.H;
                                xu6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    kic kicVar = (kic) tLObject2;
                                    if (xu6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                                        String str = kicVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new hqd(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = an.n0(qo6.M0(2131745641, null), valueOf);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.X = n0;
                                        dfVar.V = qo6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qo6.M0(2131751694, null), new j04(rs6Var2, kicVar, (byte) 28));
                                        Dialog showDialog = xu6Var.showDialog(dfVar);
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
                                        G = qo6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    xu6Var.P1(qo6.M0(2131742206, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    xu6Var.P1(qo6.M0(2131745632, null), tL_error2.text);
                                    return;
                                }
                            default:
                                xu6 xu6Var2 = rs6Var2.H;
                                rs6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) xu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ps6(rs6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    xu6Var2.b2(false, true);
                                    rs6Var2.postDelayed(new hc6(rs6Var2, tLObject2, (byte) 27), 150L);
                                    return;
                                } else {
                                    xu6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (xu6Var2.getParentActivity() != null) {
                                            rs6Var2.a.setText("");
                                            xu6.U1(rs6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = qo6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = qo6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        xu6Var2.P1(qo6.M0(2131745632, null), qo6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rs6 rs6Var2 = rs6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    rs6Var2.n = (TL_account.Password) tLObject2;
                                    rs6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                xu6 xu6Var = rs6Var2.H;
                                xu6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    kic kicVar = (kic) tLObject2;
                                    if (xu6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                                        String str = kicVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new hqd(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = an.n0(qo6.M0(2131745641, null), valueOf);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.X = n0;
                                        dfVar.V = qo6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qo6.M0(2131751694, null), new j04(rs6Var2, kicVar, (byte) 28));
                                        Dialog showDialog = xu6Var.showDialog(dfVar);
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
                                        G = qo6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    xu6Var.P1(qo6.M0(2131742206, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    xu6Var.P1(qo6.M0(2131745632, null), tL_error2.text);
                                    return;
                                }
                            default:
                                xu6 xu6Var2 = rs6Var2.H;
                                rs6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) xu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ps6(rs6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    xu6Var2.b2(false, true);
                                    rs6Var2.postDelayed(new hc6(rs6Var2, tLObject2, (byte) 27), 150L);
                                    return;
                                } else {
                                    xu6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (xu6Var2.getParentActivity() != null) {
                                            rs6Var2.a.setText("");
                                            xu6.U1(rs6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = qo6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = qo6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        xu6Var2.P1(qo6.M0(2131745632, null), qo6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        rs6 rs6Var2 = rs6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    rs6Var2.n = (TL_account.Password) tLObject2;
                                    rs6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                xu6 xu6Var = rs6Var2.H;
                                xu6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    kic kicVar = (kic) tLObject2;
                                    if (xu6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                                        String str = kicVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new hqd(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = an.n0(qo6.M0(2131745641, null), valueOf);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.X = n0;
                                        dfVar.V = qo6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qo6.M0(2131751694, null), new j04(rs6Var2, kicVar, (byte) 28));
                                        Dialog showDialog = xu6Var.showDialog(dfVar);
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
                                        G = qo6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    xu6Var.P1(qo6.M0(2131742206, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    xu6Var.P1(qo6.M0(2131745632, null), tL_error2.text);
                                    return;
                                }
                            default:
                                xu6 xu6Var2 = rs6Var2.H;
                                rs6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) xu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ps6(rs6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    xu6Var2.b2(false, true);
                                    rs6Var2.postDelayed(new hc6(rs6Var2, tLObject2, (byte) 27), 150L);
                                    return;
                                } else {
                                    xu6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (xu6Var2.getParentActivity() != null) {
                                            rs6Var2.a.setText("");
                                            xu6.U1(rs6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = qo6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = qo6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        xu6Var2.P1(qo6.M0(2131745632, null), qo6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        xu6Var2.P1(qo6.M0(2131745632, null), tL_error2.text);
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
