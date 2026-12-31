package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class hv2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public hv2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                uv2 uv2Var = (uv2) obj;
                ArrayList arrayList = uv2Var.x;
                if (jxbVar == null) {
                    cid cidVar = (cid) tLObject;
                    if (j != 0 && (cidVar instanceof eid)) {
                        uv2Var.h = true;
                        if (!arrayList.isEmpty() && uv2Var.r) {
                            uv2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        uv2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        uv2Var.getUserConfig().u(false);
                        pm.h3(new yu2(uv2Var, (byte) 7));
                        if (n21.a) {
                            qe4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    uv2Var.getUserConfig().h = cidVar.saved_count;
                    uv2Var.getUserConfig().u(false);
                    pm.h3(new jv2(uv2Var, cidVar.users, 0, cidVar.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                wd4 wd4Var = (wd4) obj;
                if (jxbVar != null) {
                    wd4Var.j(0, false);
                    return;
                } else if (tLObject instanceof Vector) {
                    wd4Var.B0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (wd4Var.p0 == null) {
                            wd4Var.p0 = new HashMap();
                        }
                        for (int i = 0; i < vector.objects.size(); i++) {
                            cyb cybVar = (cyb) vector.objects.get(i);
                            wd4Var.p0.put(Long.valueOf(cybVar.offset), cybVar);
                        }
                    }
                    HashMap hashMap = wd4Var.p0;
                    if (hashMap != null && hashMap.containsKey(Long.valueOf(j))) {
                        for (int i2 = 0; i2 < wd4Var.F0.size(); i2++) {
                            vd4 vd4Var = (vd4) wd4Var.F0.get(i2);
                            if (wd4Var.M != null || wd4Var.Z == vd4Var.e) {
                                wd4Var.F0.remove(i2);
                                if (!wd4Var.n(vd4Var, null)) {
                                    eud eudVar = vd4Var.f;
                                    if (eudVar != null) {
                                        eudVar.disableFree = false;
                                        eudVar.freeResources();
                                        return;
                                    }
                                    gud gudVar = vd4Var.g;
                                    if (gudVar != null) {
                                        gudVar.disableFree = false;
                                        gudVar.freeResources();
                                        return;
                                    }
                                    bud budVar = vd4Var.h;
                                    if (budVar != null) {
                                        budVar.disableFree = false;
                                        budVar.freeResources();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    wd4Var.j(0, false);
                    return;
                } else {
                    return;
                }
            case 2:
                vg6 vg6Var = (vg6) obj;
                if (tLObject != null) {
                    pm.h3(new ag6(vg6Var, tLObject, this.b, (byte) 0));
                    return;
                }
                return;
            case 3:
                ih6 ih6Var = (ih6) obj;
                if (jxbVar == null) {
                    pm.h3(new bf2(ih6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 4:
                pm.h3(new ag6((kh9) obj, this.b, tLObject, (byte) 26));
                return;
            case 5:
                pm.h3(new nx9((px9) obj, tLObject, this.b, (byte) 0));
                return;
            case 6:
                t1a t1aVar = (t1a) obj;
                if (j != 0) {
                    t1aVar.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 7:
                hba hbaVar = (hba) obj;
                if (jxbVar == null) {
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    hbaVar.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 8:
                pm.h3(new nx9((t8b) obj, this.b, tLObject, (byte) 6));
                return;
            default:
                r5f r5fVar = (r5f) obj;
                r5fVar.getClass();
                pm.h3(new nx9(r5fVar, this.b, tLObject, (byte) 12));
                return;
        }
    }
}
