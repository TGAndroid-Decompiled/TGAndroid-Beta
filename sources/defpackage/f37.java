package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f37 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final kp7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public f37(p37 p37Var, String str, boolean z, TLRPC.User user, String str2, nh7 nh7Var, String str3) {
        this.c = p37Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = nh7Var;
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
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                hm.c3(new ms6((p37) kp7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (nh7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                jaa jaaVar = (jaa) kp7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                v9a v9aVar = (v9a) obj2;
                boolean z2 = this.b;
                if (tL_error != null && ae4.r(tL_error.text)) {
                    int c = ae4.c(tL_error.text);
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
                        jaaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, v9aVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (v9aVar != null) {
                        if (c >= 0 && (zArr = v9aVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = v9aVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                v9aVar.r = true;
                            } else {
                                boolean[] zArr2 = v9aVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[v9aVar.x.size()];
                                    v9aVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            hm.c3(new j45(jaaVar, tLObject2, c, v9aVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                hm.c3(new v8a(jaaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public f37(jaa jaaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, v9a v9aVar, boolean z) {
        this.c = jaaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = v9aVar;
        this.b = z;
    }
}
