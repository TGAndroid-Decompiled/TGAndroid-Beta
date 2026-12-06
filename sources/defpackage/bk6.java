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
public final class bk6 implements RequestDelegate {
    public final byte a;
    public final dk6 b;

    public bk6(dk6 dk6Var, byte b) {
        this.a = b;
        this.b = dk6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dk6 dk6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dk6 dk6Var2 = dk6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    dk6Var2.n = (TL_account.Password) tLObject2;
                                    dk6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                im6 im6Var = dk6Var2.E;
                                im6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (im6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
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
                                            valueOf.setSpan(new kub(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ul.n0(fg6.M0(2131745752, null), valueOf);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.U = n0;
                                        wdVar.S = fg6.M0(2131745750, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fg6.M0(2131751729, null), new c64(dk6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = im6Var.showDialog(wdVar);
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
                                        G = fg6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    im6Var.z1(fg6.M0(2131742360, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                                    return;
                                } else {
                                    im6Var.z1(fg6.M0(2131745743, null), tL_error2.text);
                                    return;
                                }
                            default:
                                im6 im6Var2 = dk6Var2.E;
                                dk6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) im6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bk6(dk6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    im6Var2.K1(false, true);
                                    dk6Var2.postDelayed(new j86(dk6Var2, tLObject2, (byte) 15), 150L);
                                    return;
                                } else {
                                    im6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (im6Var2.getParentActivity() != null) {
                                            dk6Var2.a.setText("");
                                            im6.E1(dk6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fg6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fg6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        im6Var2.z1(fg6.M0(2131745743, null), fg6.a0("FloodWaitTime", null, 2131750639, G2));
                                        return;
                                    } else {
                                        im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dk6 dk6Var2 = dk6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    dk6Var2.n = (TL_account.Password) tLObject2;
                                    dk6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                im6 im6Var = dk6Var2.E;
                                im6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (im6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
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
                                            valueOf.setSpan(new kub(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ul.n0(fg6.M0(2131745752, null), valueOf);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.U = n0;
                                        wdVar.S = fg6.M0(2131745750, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fg6.M0(2131751729, null), new c64(dk6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = im6Var.showDialog(wdVar);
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
                                        G = fg6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    im6Var.z1(fg6.M0(2131742360, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                                    return;
                                } else {
                                    im6Var.z1(fg6.M0(2131745743, null), tL_error2.text);
                                    return;
                                }
                            default:
                                im6 im6Var2 = dk6Var2.E;
                                dk6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) im6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bk6(dk6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    im6Var2.K1(false, true);
                                    dk6Var2.postDelayed(new j86(dk6Var2, tLObject2, (byte) 15), 150L);
                                    return;
                                } else {
                                    im6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (im6Var2.getParentActivity() != null) {
                                            dk6Var2.a.setText("");
                                            im6.E1(dk6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fg6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fg6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        im6Var2.z1(fg6.M0(2131745743, null), fg6.a0("FloodWaitTime", null, 2131750639, G2));
                                        return;
                                    } else {
                                        im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dk6 dk6Var2 = dk6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    dk6Var2.n = (TL_account.Password) tLObject2;
                                    dk6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                im6 im6Var = dk6Var2.E;
                                im6Var.y1(false, true);
                                if (tL_error2 == null) {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (im6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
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
                                            valueOf.setSpan(new kub(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ul.n0(fg6.M0(2131745752, null), valueOf);
                                        wd wdVar = alertDialog$Builder.a;
                                        wdVar.U = n0;
                                        wdVar.S = fg6.M0(2131745750, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fg6.M0(2131751729, null), new c64(dk6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = im6Var.showDialog(wdVar);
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
                                        G = fg6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    im6Var.z1(fg6.M0(2131742360, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                                    return;
                                } else {
                                    im6Var.z1(fg6.M0(2131745743, null), tL_error2.text);
                                    return;
                                }
                            default:
                                im6 im6Var2 = dk6Var2.E;
                                dk6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) im6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new bk6(dk6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_auth_authorization) {
                                    im6Var2.K1(false, true);
                                    dk6Var2.postDelayed(new j86(dk6Var2, tLObject2, (byte) 15), 150L);
                                    return;
                                } else {
                                    im6Var2.y1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (im6Var2.getParentActivity() != null) {
                                            dk6Var2.a.setText("");
                                            im6.E1(dk6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.z(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fg6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fg6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        im6Var2.z1(fg6.M0(2131745743, null), fg6.a0("FloodWaitTime", null, 2131750639, G2));
                                        return;
                                    } else {
                                        im6Var2.z1(fg6.M0(2131745743, null), tL_error2.text);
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
