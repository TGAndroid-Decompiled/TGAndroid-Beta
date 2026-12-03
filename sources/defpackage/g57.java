package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g57 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final as7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public g57(q57 q57Var, String str, boolean z, TLRPC.User user, String str2, pj7 pj7Var, String str3) {
        this.c = q57Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = pj7Var;
        this.f = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        boolean[] zArr;
        Object obj;
        byte b = this.a;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Serializable serializable = this.f;
        Object obj4 = this.e;
        Serializable serializable2 = this.d;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                pl.e3(new mu6((q57) as7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (pj7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                dda ddaVar = (dda) as7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                pca pcaVar = (pca) obj2;
                boolean z2 = this.b;
                if (tL_error != null && rf4.r(tL_error.text)) {
                    int c = rf4.c(tL_error.text);
                    if (arrayList != null) {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            for (int i = 0; i < arrayList4.size(); i++) {
                                if (c == i) {
                                    obj = arrayList4.get(i);
                                } else {
                                    obj = null;
                                }
                                arrayList4.set(i, obj);
                            }
                        }
                        ddaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, pcaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (pcaVar != null) {
                        if (c >= 0 && (zArr = pcaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = pcaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                pcaVar.r = true;
                            } else {
                                boolean[] zArr2 = pcaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[pcaVar.x.size()];
                                    pcaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            pl.e3(new b65(ddaVar, tLObject2, c, pcaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                pl.e3(new oba(ddaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public g57(dda ddaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, pca pcaVar, boolean z) {
        this.c = ddaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = pcaVar;
        this.b = z;
    }
}
