package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class qt6 implements RequestDelegate {
    public final byte a = 0;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final a38 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public qt6(cu6 cu6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, orc orcVar) {
        this.e = cu6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = orcVar;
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
                cu6 cu6Var = (cu6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z2 = this.c;
                String str3 = (String) this.d;
                orc orcVar = (orc) this.h;
                xu6 xu6Var = cu6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) xu6Var).currentAccount;
                    c4b n = c4b.n(i3);
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                        i4 = inputsimstatus.matched_subscription_id;
                    } else if (inputsiminfo != null && (inputsiminfo.flags & 1) != 0) {
                        i4 = inputsiminfo.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    str = str2;
                    Utilities.d.b(new ixa(n, i4, updates, str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) xu6Var).currentAccount;
                        Utilities.d.b(new kta((byte) 8, c4b.n(i), tL_error, str));
                    }
                }
                if (z2 && tL_error != null && "SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    i2 = ((e) xu6Var).currentAccount;
                    c4b.n(i2).u(null);
                    an.i3(new j75(cu6Var, str3, inputsiminfo, inputsimstatus, str, (byte) 20), 2000L);
                    return;
                }
                an.h3(new rt6(cu6Var, tL_error, orcVar, (byte) 2));
                return;
            case 1:
                an.h3(new q37((ue7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (at7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                wpa wpaVar = (wpa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                ipa ipaVar = (ipa) this.h;
                boolean z3 = this.c;
                if (tL_error != null && jl4.r(tL_error.text)) {
                    int c = jl4.c(tL_error.text);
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
                        wpaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, ipaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (ipaVar != null) {
                        if (c >= 0 && (zArr = ipaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = ipaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                ipaVar.r = true;
                            } else {
                                boolean[] zArr2 = ipaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[ipaVar.x.size()];
                                    ipaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            an.h3(new fe5(wpaVar, tLMethod, c, ipaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                an.h3(new hoa(wpaVar, tL_error, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public qt6(ue7 ue7Var, String str, boolean z, TLRPC.User user, String str2, at7 at7Var, String str3) {
        this.e = ue7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = at7Var;
        this.h = str3;
    }

    public qt6(wpa wpaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, ipa ipaVar, boolean z) {
        this.e = wpaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = ipaVar;
        this.c = z;
    }
}
