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
public final class th6 implements RequestDelegate {
    public final byte a;
    public final vh6 b;

    public th6(vh6 vh6Var, byte b) {
        this.a = b;
        this.b = vh6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vh6 vh6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh6 vh6Var2 = vh6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    vh6Var2.n = (TL_account.Password) tLObject2;
                                    vh6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                ak6 ak6Var = vh6Var2.E;
                                ak6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ak6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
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
                                            valueOf.setSpan(new qqb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = hl.n0(xd6.M0(2131745799, null), valueOf);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.U = n0;
                                        idVar.S = xd6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(vh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = ak6Var.showDialog(idVar);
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
                                        G = xd6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = xd6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    ak6Var.y1(xd6.M0(2131742410, null), xd6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    ak6Var.y1(xd6.M0(2131745790, null), tL_error2.text);
                                    return;
                                }
                            default:
                                ak6 ak6Var2 = vh6Var2.E;
                                vh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new th6(vh6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    ak6Var2.J1(false, true);
                                    vh6Var2.postDelayed(new f66(vh6Var2, tLObject2, (byte) 14), 150L);
                                    return;
                                } else {
                                    ak6Var2.x1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (ak6Var2.getParentActivity() != null) {
                                            vh6Var2.a.setText("");
                                            ak6.D1(vh6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = xd6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = xd6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh6 vh6Var2 = vh6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    vh6Var2.n = (TL_account.Password) tLObject2;
                                    vh6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                ak6 ak6Var = vh6Var2.E;
                                ak6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ak6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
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
                                            valueOf.setSpan(new qqb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = hl.n0(xd6.M0(2131745799, null), valueOf);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.U = n0;
                                        idVar.S = xd6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(vh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = ak6Var.showDialog(idVar);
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
                                        G = xd6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = xd6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    ak6Var.y1(xd6.M0(2131742410, null), xd6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    ak6Var.y1(xd6.M0(2131745790, null), tL_error2.text);
                                    return;
                                }
                            default:
                                ak6 ak6Var2 = vh6Var2.E;
                                vh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new th6(vh6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    ak6Var2.J1(false, true);
                                    vh6Var2.postDelayed(new f66(vh6Var2, tLObject2, (byte) 14), 150L);
                                    return;
                                } else {
                                    ak6Var2.x1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (ak6Var2.getParentActivity() != null) {
                                            vh6Var2.a.setText("");
                                            ak6.D1(vh6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = xd6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = xd6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh6 vh6Var2 = vh6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    vh6Var2.n = (TL_account.Password) tLObject2;
                                    vh6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                ak6 ak6Var = vh6Var2.E;
                                ak6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ak6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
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
                                            valueOf.setSpan(new qqb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = hl.n0(xd6.M0(2131745799, null), valueOf);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.U = n0;
                                        idVar.S = xd6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(vh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = ak6Var.showDialog(idVar);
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
                                        G = xd6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = xd6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    ak6Var.y1(xd6.M0(2131742410, null), xd6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    ak6Var.y1(xd6.M0(2131745790, null), tL_error2.text);
                                    return;
                                }
                            default:
                                ak6 ak6Var2 = vh6Var2.E;
                                vh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new th6(vh6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    ak6Var2.J1(false, true);
                                    vh6Var2.postDelayed(new f66(vh6Var2, tLObject2, (byte) 14), 150L);
                                    return;
                                } else {
                                    ak6Var2.x1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (ak6Var2.getParentActivity() != null) {
                                            vh6Var2.a.setText("");
                                            ak6.D1(vh6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = xd6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = xd6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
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
