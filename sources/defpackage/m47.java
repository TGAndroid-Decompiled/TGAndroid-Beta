package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m47 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final jr7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public m47(w47 w47Var, String str, boolean z, TLRPC.User user, String str2, vi7 vi7Var, String str3) {
        this.c = w47Var;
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
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new st6((w47) jr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (vi7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                nca ncaVar = (nca) jr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                yba ybaVar = (yba) obj2;
                boolean z2 = this.b;
                if (tL_error != null && ve4.r(tL_error.text)) {
                    int c = ve4.c(tL_error.text);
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
                        ncaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, ybaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (ybaVar != null) {
                        if (c >= 0 && (zArr = ybaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = ybaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                ybaVar.r = true;
                            } else {
                                boolean[] zArr2 = ybaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[ybaVar.x.size()];
                                    ybaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            gl.d3(new g55(ncaVar, tLObject2, c, ybaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                gl.d3(new yaa(ncaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public m47(nca ncaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, yba ybaVar, boolean z) {
        this.c = ncaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = ybaVar;
        this.b = z;
    }
}
