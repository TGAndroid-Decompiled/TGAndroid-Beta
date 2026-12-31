package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class ue7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ue7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                String str = (String) obj;
                if (loa.d(flb.boolTrue, tLObject)) {
                    if (n21.a) {
                        qe4.b("account " + gg7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    gg7Var.getUserConfig().d = true;
                    oia.f = str;
                    oia.e = i2;
                    gg7Var.getUserConfig().u(false);
                }
                pm.h3(new xa7(gg7Var, (byte) 6));
                return;
            case 1:
                iqb iqbVar = (iqb) obj2;
                yjf yjfVar = (yjf) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        qpc qpcVar = (qpc) vector.objects.get(i);
                        arrayList.add(qpcVar);
                        String str2 = qpcVar.store_product;
                        if (str2 != null) {
                            ?? obj3 = new Object();
                            obj3.b = "inapp";
                            obj3.a = str2;
                            arrayList2.add(obj3.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && fp0.j()) {
                        wj0.h().o(arrayList2, new po(arrayList, iqbVar, i3, yjfVar));
                        return;
                    } else {
                        pm.h3(new yo0(iqbVar, i3, arrayList, yjfVar, (byte) 1));
                        return;
                    }
                }
                return;
            case 2:
                pm.h3(new jt6((e) ((fa1) obj2), tLObject, this.b, (Object) ((s8d) obj), (byte) 9));
                return;
            case 3:
                pm.h3(new ua7(tLObject, this.b, (HashSet) obj2, jxbVar, (e) obj, (byte) 6));
                return;
            case 4:
                in3 in3Var = (in3) obj2;
                in3Var.getClass();
                pm.h3(new jt6((qb9) in3Var, this.b, tLObject, (String) obj, (byte) 21));
                return;
            case 5:
                pm.h3(new pc4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, jxbVar);
                return;
            case 6:
                wd4 wd4Var = (wd4) obj2;
                vd4 vd4Var = (vd4) obj;
                wd4Var.y0 = false;
                if (tLObject instanceof Vector) {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (wd4Var.p0 == null) {
                            wd4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            cyb cybVar = (cyb) vector2.objects.get(i);
                            wd4Var.p0.put(Long.valueOf(cybVar.offset), cybVar);
                            i++;
                        }
                    }
                    wd4Var.s(i2);
                    return;
                } else if (jxbVar != null) {
                    if (!jxbVar.text.equals("FILE_TOKEN_INVALID") && !jxbVar.text.equals("REQUEST_TOKEN_INVALID")) {
                        wd4Var.j(0, false);
                        return;
                    }
                    wd4Var.t0 = false;
                    wd4Var.e(vd4Var, false, false);
                    wd4Var.s(i2);
                    return;
                } else {
                    return;
                }
            case 7:
                pm.h3(new jt6((e) obj2, tLObject, this.b, (Object) ((yjf) obj), (byte) 24));
                return;
            case 8:
                pm.h3(new jt6((qb9) ((c1a) obj2), this.b, tLObject, (String) obj, (byte) 28));
                return;
            case 9:
                cw6 cw6Var = (cw6) obj2;
                yjf yjfVar2 = (yjf) obj;
                boolean z = tLObject instanceof dpd;
                int i4 = this.b;
                if (z) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((dpd) tLObject);
                    cw6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), cw6.t(arrayList3), new ap0(yjfVar2, (byte) 7));
                    return;
                }
                cw6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new ap0(yjfVar2, (byte) 8));
                return;
            case 10:
                pm.h3(new l76((gg7) obj2, tLObject, this.b, (if7) obj, (byte) 11));
                return;
            case 11:
                pm.h3(new l76(tLObject, this.b, (j6e) obj2, (mr7) obj, (byte) 13));
                return;
            case 12:
                pm.h3(new mga((jia) obj2, this.b, tLObject, (String) obj, (byte) 1));
                return;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, jxbVar);
                return;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, jxbVar);
                return;
        }
    }

    public ue7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
