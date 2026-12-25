package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.ui.ActionBar.e;
public final class ut6 implements RequestDelegate {
    public final byte a = 2;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final r28 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ut6(fu6 fu6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind) {
        this.e = fu6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tLMethod_account_confirmSimBind;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean[] zArr;
        Object obj;
        switch (this.a) {
            case 0:
                fu6 fu6Var = (fu6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z2 = this.c;
                String str3 = (String) this.d;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) this.h;
                bv6 bv6Var = fu6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) bv6Var).currentAccount;
                    k3b n = k3b.n(i3);
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                        i4 = inputsimstatus.matched_subscription_id;
                    } else if (inputsiminfo != null && (inputsiminfo.flags & 1) != 0) {
                        i4 = inputsiminfo.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    str = str2;
                    Utilities.d.b(new qwa(n, i4, updates, str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) bv6Var).currentAccount;
                        Utilities.d.b(new pxa((Object) k3b.n(i), (Object) tL_error, str, (byte) 7));
                    }
                }
                if (z2 && tL_error != null && "SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    i2 = ((e) bv6Var).currentAccount;
                    k3b.n(i2).u(null);
                    cn.h3(new m75(fu6Var, str3, inputsiminfo, inputsimstatus, str, (byte) 20), 2000L);
                    return;
                }
                cn.g3(new vt6((Object) fu6Var, (Object) tL_error, (Object) tLMethod_account_confirmSimBind, (byte) 2));
                return;
            case 1:
                cn.g3(new j37((ne7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (qs7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                epa epaVar = (epa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                qoa qoaVar = (qoa) this.h;
                boolean z3 = this.c;
                if (tL_error != null && ol4.r(tL_error.text)) {
                    int c = ol4.c(tL_error.text);
                    if (arrayList != null) {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                if (c == i5) {
                                    obj = arrayList4.get(i5);
                                } else {
                                    obj = null;
                                }
                                arrayList4.set(i5, obj);
                            }
                        }
                        epaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, qoaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (qoaVar != null) {
                        if (c >= 0 && (zArr = qoaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = qoaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                qoaVar.r = true;
                            } else {
                                boolean[] zArr2 = qoaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[qoaVar.x.size()];
                                    qoaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            cn.g3(new ie5(epaVar, tLMethod, c, qoaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                cn.g3(new pna(epaVar, tL_error, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public ut6(ne7 ne7Var, String str, boolean z, TLRPC.User user, String str2, qs7 qs7Var, String str3) {
        this.e = ne7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = qs7Var;
        this.h = str3;
    }

    public ut6(epa epaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, qoa qoaVar, boolean z) {
        this.e = epaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = qoaVar;
        this.c = z;
    }
}
