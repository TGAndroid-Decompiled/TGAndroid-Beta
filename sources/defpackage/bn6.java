package defpackage;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class bn6 implements RequestDelegate {
    public final byte a;
    public final en6 b;

    public bn6(en6 en6Var, byte b) {
        this.a = b;
        this.b = en6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final en6 en6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        en6 en6Var2 = en6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    en6Var2.n = (j6d) tLObject2;
                                    en6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                kp6 kp6Var = en6Var2.H;
                                kp6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    k8d k8dVar = (k8d) tLObject2;
                                    if (kp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                        String str = k8dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new pke(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(fj6.M0(2131745608, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = fj6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(en6Var2, k8dVar, (byte) 29));
                                        Dialog showDialog = kp6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.A(tL_error2.text).intValue();
                                    if (intValue < 60) {
                                        G = fj6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    kp6Var.P1(fj6.M0(2131742171, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    return;
                                }
                            default:
                                kp6 kp6Var2 = en6Var2.H;
                                en6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new bn6(en6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof d8d) {
                                    kp6Var2.b2(false, true);
                                    en6Var2.postDelayed(new m66(en6Var2, tLObject2, (byte) 29), 150L);
                                    return;
                                } else {
                                    kp6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (kp6Var2.getParentActivity() != null) {
                                            en6Var2.a.setText("");
                                            kp6.U1(en6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.A(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fj6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fj6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        kp6Var2.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        en6 en6Var2 = en6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    en6Var2.n = (j6d) tLObject2;
                                    en6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                kp6 kp6Var = en6Var2.H;
                                kp6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    k8d k8dVar = (k8d) tLObject2;
                                    if (kp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                        String str = k8dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new pke(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(fj6.M0(2131745608, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = fj6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(en6Var2, k8dVar, (byte) 29));
                                        Dialog showDialog = kp6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.A(tL_error2.text).intValue();
                                    if (intValue < 60) {
                                        G = fj6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    kp6Var.P1(fj6.M0(2131742171, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    return;
                                }
                            default:
                                kp6 kp6Var2 = en6Var2.H;
                                en6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new bn6(en6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof d8d) {
                                    kp6Var2.b2(false, true);
                                    en6Var2.postDelayed(new m66(en6Var2, tLObject2, (byte) 29), 150L);
                                    return;
                                } else {
                                    kp6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (kp6Var2.getParentActivity() != null) {
                                            en6Var2.a.setText("");
                                            kp6.U1(en6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.A(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fj6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fj6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        kp6Var2.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        en6 en6Var2 = en6Var;
                        switch (b2) {
                            case 0:
                                if (tL_error2 == null) {
                                    en6Var2.n = (j6d) tLObject2;
                                    en6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                kp6 kp6Var = en6Var2.H;
                                kp6Var.O1(false, true);
                                if (tL_error2 == null) {
                                    k8d k8dVar = (k8d) tLObject2;
                                    if (kp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                        String str = k8dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new pke(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(fj6.M0(2131745608, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = fj6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(en6Var2, k8dVar, (byte) 29));
                                        Dialog showDialog = kp6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.A(tL_error2.text).intValue();
                                    if (intValue < 60) {
                                        G = fj6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    kp6Var.P1(fj6.M0(2131742171, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    return;
                                }
                            default:
                                kp6 kp6Var2 = en6Var2.H;
                                en6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new bn6(en6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof d8d) {
                                    kp6Var2.b2(false, true);
                                    en6Var2.postDelayed(new m66(en6Var2, tLObject2, (byte) 29), 150L);
                                    return;
                                } else {
                                    kp6Var2.O1(false, true);
                                    if (tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (kp6Var2.getParentActivity() != null) {
                                            en6Var2.a.setText("");
                                            kp6.U1(en6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.A(tL_error2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = fj6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = fj6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        kp6Var2.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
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
