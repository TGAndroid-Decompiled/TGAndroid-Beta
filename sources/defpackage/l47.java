package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l47 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final gr7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public l47(v47 v47Var, String str, boolean z, TLRPC.User user, String str2, ui7 ui7Var, String str3) {
        this.c = v47Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = ui7Var;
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
        gr7 gr7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new rt6((v47) gr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (ui7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                kca kcaVar = (kca) gr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                vba vbaVar = (vba) obj2;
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
                        kcaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, vbaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (vbaVar != null) {
                        if (c >= 0 && (zArr = vbaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = vbaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                vbaVar.r = true;
                            } else {
                                boolean[] zArr2 = vbaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[vbaVar.x.size()];
                                    vbaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            gl.d3(new f55(kcaVar, tLObject2, c, vbaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                gl.d3(new vaa(kcaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public l47(kca kcaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, vba vbaVar, boolean z) {
        this.c = kcaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = vbaVar;
        this.b = z;
    }
}
