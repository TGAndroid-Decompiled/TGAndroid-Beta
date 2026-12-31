package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class pk6 implements RequestDelegate {
    public final byte a = 1;
    public final Serializable b;
    public final boolean c;
    public final Serializable d;
    public final ss7 e;
    public final Object f;
    public final Object g;
    public final Object h;

    public pk6(yk6 yk6Var, l6c l6cVar, j6c j6cVar, String str, boolean z, String str2, vvd vvdVar) {
        this.e = yk6Var;
        this.f = l6cVar;
        this.g = j6cVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = vvdVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean[] zArr;
        Object obj;
        switch (this.a) {
            case 0:
                yk6 yk6Var = (yk6) this.e;
                l6c l6cVar = (l6c) this.f;
                j6c j6cVar = (j6c) this.g;
                String str = (String) this.b;
                boolean z2 = this.c;
                String str2 = (String) this.d;
                vvd vvdVar = (vvd) this.h;
                tl6 tl6Var = yk6Var.y0;
                if (tLObject instanceof g8d) {
                    i3 = ((e) tl6Var).currentAccount;
                    hoa n = hoa.n(i3);
                    g8d g8dVar = (g8d) tLObject;
                    if (l6cVar != null && (l6cVar.flags & 2) != 0) {
                        i4 = l6cVar.matched_subscription_id;
                    } else if (j6cVar != null && (j6cVar.flags & 1) != 0) {
                        i4 = j6cVar.subscription_id;
                    } else {
                        i4 = -1;
                    }
                    int i5 = i4;
                    tq3 tq3Var = Utilities.d;
                    mga mgaVar = new mga(n, i5, g8dVar, str, (byte) 6);
                    str = str;
                    tq3Var.b(mgaVar);
                } else if (jxbVar != null) {
                    i = ((e) tl6Var).currentAccount;
                    Utilities.d.b(new lea(hoa.n(i), jxbVar, str, (byte) 9));
                }
                if (z2 && jxbVar != null && "SIM_BIND_STORE_FAILED".equals(jxbVar.text)) {
                    i2 = ((e) tl6Var).currentAccount;
                    hoa.n(i2).u(null);
                    pm.i3(new t05(yk6Var, str2, j6cVar, l6cVar, str, (byte) 20), 2000L);
                    return;
                }
                pm.h3(new dk6(yk6Var, jxbVar, vvdVar, (byte) 3));
                return;
            case 1:
                pm.h3(new eu6((d57) this.e, (String) this.b, this.c, tLObject, (s8d) this.f, (String) this.d, (wi7) this.g, (String) this.h, (byte) 4));
                return;
            default:
                hba hbaVar = (hba) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                waa waaVar = (waa) this.h;
                boolean z3 = this.c;
                if (jxbVar != null && nf4.r(jxbVar.text)) {
                    int c = nf4.c(jxbVar.text);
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
                        hbaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, waaVar, Boolean.valueOf(z3)}, arrayList4);
                        return;
                    } else if (waaVar != null) {
                        if (c >= 0 && (zArr = waaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = waaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                waaVar.r = true;
                            } else {
                                boolean[] zArr2 = waaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[waaVar.x.size()];
                                    waaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            pm.h3(new j75(hbaVar, tLMethod, c, waaVar, arrayList2, z3, (byte) 3));
                            return;
                        }
                    }
                }
                pm.h3(new eaa(hbaVar, jxbVar, tLObject, z3, arrayList2, arrayList3, tLMethod));
                return;
        }
    }

    public pk6(d57 d57Var, String str, boolean z, s8d s8dVar, String str2, wi7 wi7Var, String str3) {
        this.e = d57Var;
        this.b = str;
        this.c = z;
        this.f = s8dVar;
        this.d = str2;
        this.g = wi7Var;
        this.h = str3;
    }

    public pk6(hba hbaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, waa waaVar, boolean z) {
        this.e = hbaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = waaVar;
        this.c = z;
    }
}
