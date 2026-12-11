package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o67 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final nu7 c;
    public final Serializable d;
    public final Object e;
    public final Serializable f;
    public final Object g;
    public final Object h;

    public o67(y67 y67Var, String str, boolean z, TLRPC.User user, String str2, zk7 zk7Var, String str3) {
        this.c = y67Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = zk7Var;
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
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                am.f3(new vv6((y67) nu7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj3, (String) obj4, (zk7) obj2, (String) serializable, (byte) 4));
                return;
            default:
                ifa ifaVar = (ifa) nu7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj4;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj3;
                uea ueaVar = (uea) obj2;
                boolean z2 = this.b;
                if (tL_error != null && hg4.r(tL_error.text)) {
                    int c = hg4.c(tL_error.text);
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
                        ifaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, ueaVar, Boolean.valueOf(z2)}, arrayList4);
                        return;
                    } else if (ueaVar != null) {
                        if (c >= 0 && (zArr = ueaVar.s) != null && c < zArr.length) {
                            z = zArr[c];
                        } else {
                            z = ueaVar.r;
                        }
                        if (!z) {
                            if (c < 0) {
                                ueaVar.r = true;
                            } else {
                                boolean[] zArr2 = ueaVar.s;
                                if (zArr2 == null) {
                                    zArr2 = new boolean[ueaVar.x.size()];
                                    ueaVar.s = zArr2;
                                }
                                zArr2[c] = true;
                            }
                            am.f3(new u75(ifaVar, tLObject2, c, ueaVar, arrayList2, z2, (byte) 4));
                            return;
                        }
                    }
                }
                am.f3(new uda(ifaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLObject2));
                return;
        }
    }

    public o67(ifa ifaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, uea ueaVar, boolean z) {
        this.c = ifaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = ueaVar;
        this.b = z;
    }
}
