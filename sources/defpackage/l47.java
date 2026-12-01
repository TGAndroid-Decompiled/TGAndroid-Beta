package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l47 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final kr7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public l47(v47 v47Var, String str, boolean z, TLRPC.User user, String str2, vi7 vi7Var, String str3) {
        this.c = v47Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = vi7Var;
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
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new rt6((v47) kr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (vi7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                oca ocaVar = (oca) kr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                aca acaVar = (aca) obj2;
                boolean z2 = this.b;
                if (tL_error != null && ue4.r(tL_error.text)) {
                    int c = ue4.c(tL_error.text);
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
                        ocaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, acaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (acaVar != null) {
                        if (c >= 0 && (zArr = acaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = acaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                acaVar.r = true;
                            } else {
                                boolean[] zArr2 = acaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[acaVar.x.size()];
                                    acaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            gl.d3(new f55(ocaVar, tLObject2, c, acaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                gl.d3(new zaa(ocaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public l47(oca ocaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, aca acaVar, boolean z) {
        this.c = ocaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = acaVar;
        this.b = z;
    }
}
