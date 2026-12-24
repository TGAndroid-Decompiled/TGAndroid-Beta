package defpackage;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vs6 implements RequestDelegate {
    public final byte a;
    public final ys6 b;

    public vs6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ys6 ys6Var2 = ys6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    ys6Var2.n = (TL_account.Password) tLObject2;
                                    ys6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                ev6 ev6Var = ys6Var2.H;
                                ev6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ev6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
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
                                            valueOf.setSpan(new d7c(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cn.n0(xo6.M0(2131745638, null), valueOf);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = n0;
                                        efVar.V = xo6.M0(2131745636, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xo6.M0(2131751694, null), new x44(ys6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = ev6Var.showDialog(efVar);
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
                                        G = xo6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = xo6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    ev6Var.P1(xo6.M0(2131742203, null), xo6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    ev6Var.P1(xo6.M0(2131745629, null), tL_error2.text);
                                    return;
                                }
                            default:
                                ev6 ev6Var2 = ys6Var2.H;
                                ys6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) ev6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new vs6(ys6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    ev6Var2.b2(false, true);
                                    ys6Var2.postDelayed(new pc6(ys6Var2, tLObject2, (byte) 27), 150L);
                                    return;
                                } else {
                                    ev6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (ev6Var2.getParentActivity() != null) {
                                            ys6Var2.a.setText("");
                                            ev6.U1(ys6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = xo6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = xo6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        ev6Var2.P1(xo6.M0(2131745629, null), xo6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ys6 ys6Var2 = ys6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    ys6Var2.n = (TL_account.Password) tLObject2;
                                    ys6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                ev6 ev6Var = ys6Var2.H;
                                ev6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ev6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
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
                                            valueOf.setSpan(new d7c(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cn.n0(xo6.M0(2131745638, null), valueOf);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = n0;
                                        efVar.V = xo6.M0(2131745636, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xo6.M0(2131751694, null), new x44(ys6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = ev6Var.showDialog(efVar);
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
                                        G = xo6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = xo6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    ev6Var.P1(xo6.M0(2131742203, null), xo6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    ev6Var.P1(xo6.M0(2131745629, null), tL_error2.text);
                                    return;
                                }
                            default:
                                ev6 ev6Var2 = ys6Var2.H;
                                ys6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) ev6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new vs6(ys6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    ev6Var2.b2(false, true);
                                    ys6Var2.postDelayed(new pc6(ys6Var2, tLObject2, (byte) 27), 150L);
                                    return;
                                } else {
                                    ev6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (ev6Var2.getParentActivity() != null) {
                                            ys6Var2.a.setText("");
                                            ev6.U1(ys6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = xo6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = xo6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        ev6Var2.P1(xo6.M0(2131745629, null), xo6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ys6 ys6Var2 = ys6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    ys6Var2.n = (TL_account.Password) tLObject2;
                                    ys6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                ev6 ev6Var = ys6Var2.H;
                                ev6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ev6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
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
                                            valueOf.setSpan(new d7c(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cn.n0(xo6.M0(2131745638, null), valueOf);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = n0;
                                        efVar.V = xo6.M0(2131745636, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xo6.M0(2131751694, null), new x44(ys6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = ev6Var.showDialog(efVar);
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
                                        G = xo6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = xo6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    ev6Var.P1(xo6.M0(2131742203, null), xo6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    ev6Var.P1(xo6.M0(2131745629, null), tL_error2.text);
                                    return;
                                }
                            default:
                                ev6 ev6Var2 = ys6Var2.H;
                                ys6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) ev6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new vs6(ys6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    ev6Var2.b2(false, true);
                                    ys6Var2.postDelayed(new pc6(ys6Var2, tLObject2, (byte) 27), 150L);
                                    return;
                                } else {
                                    ev6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (ev6Var2.getParentActivity() != null) {
                                            ys6Var2.a.setText("");
                                            ev6.U1(ys6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = xo6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = xo6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        ev6Var2.P1(xo6.M0(2131745629, null), xo6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        ev6Var2.P1(xo6.M0(2131745629, null), tL_error2.text);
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
