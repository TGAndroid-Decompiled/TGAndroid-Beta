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
public final class un6 implements RequestDelegate {
    public final byte a = 1;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final tw7 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public un6(fo6 fo6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind) {
        this.e = fo6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tLMethod_account_confirmSimBind;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean[] zArr;
        Object obj;
        switch (this.a) {
            case 0:
                fo6 fo6Var = (fo6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str = (String) this.b;
                boolean z2 = this.c;
                String str2 = (String) this.d;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) this.h;
                cp6 cp6Var = fo6Var.v0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) cp6Var).currentAccount;
                    swa n = swa.n(i3);
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (inputsimstatus != null && (inputsimstatus.flags & 2) != 0) {
                        i4 = inputsimstatus.matched_subscription_id;
                    } else if (inputsiminfo != null && (inputsiminfo.flags & 1) != 0) {
                        i4 = inputsiminfo.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    int i5 = i4;
                    wr3 wr3Var = Utilities.d;
                    aqa aqaVar = new aqa(n, i5, updates, str, (byte) 5);
                    str = str;
                    wr3Var.b(aqaVar);
                } else if (tL_error != null) {
                    i = ((e) cp6Var).currentAccount;
                    Utilities.d.b(new dra(swa.n(i), tL_error, str, (byte) 6));
                }
                if (z2 && tL_error != null && "SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    i2 = ((e) cp6Var).currentAccount;
                    swa.n(i2).u(null);
                    bm.h3(new n25(fo6Var, str2, inputsiminfo, inputsimstatus, str, (byte) 20), 2000L);
                    return;
                }
                bm.g3(new vn6(fo6Var, tL_error, tLMethod_account_confirmSimBind, (byte) 1));
                return;
            case 1:
                bm.g3(new vx6((b97) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (en7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                pia piaVar = (pia) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                bia biaVar = (bia) this.h;
                boolean z3 = this.c;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    int c = vg4.c(tL_error.text);
                    if (arrayList != null) {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                                if (c == i6) {
                                    obj = arrayList4.get(i6);
                                } else {
                                    obj = null;
                                }
                                arrayList4.set(i6, obj);
                            }
                        }
                        piaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, biaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (biaVar != null) {
                        if (c >= 0 && (zArr = biaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = biaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                biaVar.r = true;
                            } else {
                                boolean[] zArr2 = biaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[biaVar.x.size()];
                                    biaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            bm.g3(new x85(piaVar, tLMethod, c, biaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                bm.g3(new zga(piaVar, tL_error, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public un6(b97 b97Var, String str, boolean z, TLRPC.User user, String str2, en7 en7Var, String str3) {
        this.e = b97Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = en7Var;
        this.h = str3;
    }

    public un6(pia piaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, bia biaVar, boolean z) {
        this.e = piaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = biaVar;
        this.c = z;
    }
}
