package defpackage;

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kj6 implements RequestDelegate {
    public final byte a;
    public final nj6 b;

    public kj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nj6 nj6Var2 = nj6Var;
                        switch (b2) {
                            case 0:
                                if (jxbVar2 == null) {
                                    nj6Var2.n = (led) tLObject2;
                                    nj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                tl6 tl6Var = nj6Var2.H;
                                tl6Var.O1(false, true);
                                if (jxbVar2 == null) {
                                    mgd mgdVar = (mgd) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                        String str = mgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new rte(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(rf6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = rf6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(nj6Var2, mgdVar, (byte) 29));
                                        Dialog showDialog = tl6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.A(jxbVar2.text).intValue();
                                    if (intValue < 60) {
                                        G = rf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    tl6Var.P1(rf6.M0(2131742169, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                    return;
                                }
                            default:
                                tl6 tl6Var2 = nj6Var2.H;
                                nj6Var2.h = false;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kj6(nj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof fgd) {
                                    tl6Var2.b2(false, true);
                                    nj6Var2.postDelayed(new b36(nj6Var2, tLObject2, (byte) 29), 150L);
                                    return;
                                } else {
                                    tl6Var2.O1(false, true);
                                    if (jxbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (tl6Var2.getParentActivity() != null) {
                                            nj6Var2.a.setText("");
                                            tl6.U1(nj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.A(jxbVar2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = rf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = rf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nj6 nj6Var2 = nj6Var;
                        switch (b2) {
                            case 0:
                                if (jxbVar2 == null) {
                                    nj6Var2.n = (led) tLObject2;
                                    nj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                tl6 tl6Var = nj6Var2.H;
                                tl6Var.O1(false, true);
                                if (jxbVar2 == null) {
                                    mgd mgdVar = (mgd) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                        String str = mgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new rte(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(rf6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = rf6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(nj6Var2, mgdVar, (byte) 29));
                                        Dialog showDialog = tl6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.A(jxbVar2.text).intValue();
                                    if (intValue < 60) {
                                        G = rf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    tl6Var.P1(rf6.M0(2131742169, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                    return;
                                }
                            default:
                                tl6 tl6Var2 = nj6Var2.H;
                                nj6Var2.h = false;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kj6(nj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof fgd) {
                                    tl6Var2.b2(false, true);
                                    nj6Var2.postDelayed(new b36(nj6Var2, tLObject2, (byte) 29), 150L);
                                    return;
                                } else {
                                    tl6Var2.O1(false, true);
                                    if (jxbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (tl6Var2.getParentActivity() != null) {
                                            nj6Var2.a.setText("");
                                            tl6.U1(nj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.A(jxbVar2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = rf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = rf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                        return;
                                    }
                                }
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        String G;
                        String G2;
                        int i;
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nj6 nj6Var2 = nj6Var;
                        switch (b2) {
                            case 0:
                                if (jxbVar2 == null) {
                                    nj6Var2.n = (led) tLObject2;
                                    nj6Var2.h(null);
                                    return;
                                }
                                return;
                            case 1:
                                tl6 tl6Var = nj6Var2.H;
                                tl6Var.O1(false, true);
                                if (jxbVar2 == null) {
                                    mgd mgdVar = (mgd) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                        String str = mgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ?? obj = new Object();
                                            obj.a |= 256;
                                            obj.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            obj.c = i2;
                                            valueOf.setSpan(new rte(obj, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(rf6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = rf6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(nj6Var2, mgdVar, (byte) 29));
                                        Dialog showDialog = tl6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                    int intValue = Utilities.A(jxbVar2.text).intValue();
                                    if (intValue < 60) {
                                        G = rf6.G(intValue, "Seconds", new Object[0]);
                                    } else {
                                        G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                                    }
                                    tl6Var.P1(rf6.M0(2131742169, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
                                    return;
                                } else {
                                    tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                    return;
                                }
                            default:
                                tl6 tl6Var2 = nj6Var2.H;
                                nj6Var2.h = false;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new kj6(nj6Var2, (byte) 0), 8);
                                    return;
                                } else if (tLObject2 instanceof fgd) {
                                    tl6Var2.b2(false, true);
                                    nj6Var2.postDelayed(new b36(nj6Var2, tLObject2, (byte) 29), 150L);
                                    return;
                                } else {
                                    tl6Var2.O1(false, true);
                                    if (jxbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (tl6Var2.getParentActivity() != null) {
                                            nj6Var2.a.setText("");
                                            tl6.U1(nj6Var2.y, true);
                                            return;
                                        }
                                        return;
                                    } else if (jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                        int intValue2 = Utilities.A(jxbVar2.text).intValue();
                                        if (intValue2 < 60) {
                                            G2 = rf6.G(intValue2, "Seconds", new Object[0]);
                                        } else {
                                            G2 = rf6.G(intValue2 / 60, "Minutes", new Object[0]);
                                        }
                                        tl6Var2.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, G2));
                                        return;
                                    } else {
                                        tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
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
