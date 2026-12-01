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
public final class ri6 implements RequestDelegate {
    public final byte a;
    public final ti6 b;

    public ri6(ti6 ti6Var, byte b) {
        this.a = b;
        this.b = ti6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ti6 ti6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ti6 ti6Var2 = ti6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    ti6Var2.n = (TL_account.Password) tLObject2;
                                    ti6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                yk6 yk6Var = ti6Var2.E;
                                yk6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (yk6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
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
                                            valueOf.setSpan(new vrb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(ve6.M0(2131745799, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = ve6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ve6.M0(2131751728, null), new d54(ti6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = yk6Var.showDialog(hdVar);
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
                                        G = ve6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = ve6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    yk6Var.y1(ve6.M0(2131742410, null), ve6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    yk6Var.y1(ve6.M0(2131745790, null), tL_error2.text);
                                    return;
                                }
                            default:
                                yk6 yk6Var2 = ti6Var2.E;
                                ti6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) yk6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ri6(ti6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    yk6Var2.J1(false, true);
                                    ti6Var2.postDelayed(new d96(ti6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    yk6Var2.x1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (yk6Var2.getParentActivity() != null) {
                                            ti6Var2.a.setText("");
                                            yk6.D1(ti6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = ve6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = ve6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        yk6Var2.y1(ve6.M0(2131745790, null), ve6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        yk6Var2.y1(ve6.M0(2131745790, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ti6 ti6Var2 = ti6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    ti6Var2.n = (TL_account.Password) tLObject2;
                                    ti6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                yk6 yk6Var = ti6Var2.E;
                                yk6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (yk6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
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
                                            valueOf.setSpan(new vrb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(ve6.M0(2131745799, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = ve6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ve6.M0(2131751728, null), new d54(ti6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = yk6Var.showDialog(hdVar);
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
                                        G = ve6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = ve6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    yk6Var.y1(ve6.M0(2131742410, null), ve6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    yk6Var.y1(ve6.M0(2131745790, null), tL_error2.text);
                                    return;
                                }
                            default:
                                yk6 yk6Var2 = ti6Var2.E;
                                ti6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) yk6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ri6(ti6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    yk6Var2.J1(false, true);
                                    ti6Var2.postDelayed(new d96(ti6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    yk6Var2.x1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (yk6Var2.getParentActivity() != null) {
                                            ti6Var2.a.setText("");
                                            yk6.D1(ti6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = ve6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = ve6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        yk6Var2.y1(ve6.M0(2131745790, null), ve6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        yk6Var2.y1(ve6.M0(2131745790, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ti6 ti6Var2 = ti6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    ti6Var2.n = (TL_account.Password) tLObject2;
                                    ti6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                yk6 yk6Var = ti6Var2.E;
                                yk6Var.x1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (yk6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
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
                                            valueOf.setSpan(new vrb(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(ve6.M0(2131745799, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = ve6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ve6.M0(2131751728, null), new d54(ti6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = yk6Var.showDialog(hdVar);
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
                                        G = ve6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = ve6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    yk6Var.y1(ve6.M0(2131742410, null), ve6.a0("FloodWaitTime", null, 2131750638, G));
                                    return;
                                } else {
                                    yk6Var.y1(ve6.M0(2131745790, null), tL_error2.text);
                                    return;
                                }
                            default:
                                yk6 yk6Var2 = ti6Var2.E;
                                ti6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) yk6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new ri6(ti6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    yk6Var2.J1(false, true);
                                    ti6Var2.postDelayed(new d96(ti6Var2, tLObject2, (byte) 13), 150L);
                                    return;
                                } else {
                                    yk6Var2.x1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (yk6Var2.getParentActivity() != null) {
                                            ti6Var2.a.setText("");
                                            yk6.D1(ti6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = ve6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = ve6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        yk6Var2.y1(ve6.M0(2131745790, null), ve6.a0("FloodWaitTime", null, 2131750638, G2));
                                        return;
                                    } else {
                                        yk6Var2.y1(ve6.M0(2131745790, null), tL_error2.text);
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
