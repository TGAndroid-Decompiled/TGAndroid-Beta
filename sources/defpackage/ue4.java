package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ue4 {
    public final df4 a;
    public final int b;
    public final String c;
    public final ArrayList d = new ArrayList();
    public final xy3 e = new xy3(this, (byte) 22);

    public ue4(int i, String str) {
        this.b = i;
        this.c = ve4.i(i);
        this.a = new df4(new bs3((byte) 27), str, this);
    }

    public final void a() {
        LinkedHashMap linkedHashMap;
        HashMap hashMap;
        int i;
        int i2;
        long j;
        String str;
        nm.r(this.e);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        int i3 = 0;
        ve4.a(ve4.k.d(0, 0, elapsedRealtime, true));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            af4 af4Var = (af4) obj;
            g8c j2 = ve4.j(this.b, af4Var.c, 0L, af4Var.a, af4Var.b);
            if (j2 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(af4Var.c);
                if (j2 instanceof j8c) {
                    str = "/" + af4Var.a + ":" + af4Var.b;
                } else {
                    str = "";
                }
                sb.append(str);
                String sb2 = sb.toString();
                if (!linkedHashMap2.containsKey(sb2)) {
                    linkedHashMap2.put(sb2, new ArrayList());
                }
                ((ArrayList) linkedHashMap2.get(sb2)).add(af4Var);
                hashMap2.put(sb2, j2);
            }
        }
        arrayList.clear();
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            List list = (List) linkedHashMap2.get(str2);
            ArrayList arrayList2 = new ArrayList();
            int i5 = i3;
            while (i5 < list.size()) {
                int i6 = i5 + 100;
                arrayList2.add(list.subList(i5, Math.min(list.size(), i6)));
                i5 = i6;
            }
            int size2 = arrayList2.size();
            int i7 = i3;
            while (i7 < size2) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                ?? tLMethod = new TLMethod();
                tLMethod.metrics = new ArrayList<>();
                tLMethod.peer = (g8c) hashMap2.get(str2);
                tLMethod.metrics = new ArrayList<>();
                for (af4 af4Var2 : (List) obj2) {
                    ?? tLObject = new TLObject();
                    int i8 = af4Var2.e;
                    we4 we4Var = af4Var2.j;
                    tLObject.msg_id = i8;
                    Iterator it2 = it;
                    tLObject.view_id = af4Var2.d;
                    tLObject.time_in_view_ms = af4Var2.f;
                    tLObject.active_time_in_view_ms = af4Var2.g;
                    tLObject.height_to_viewport_ratio_permille = af4Var2.h;
                    tLObject.seen_range_ratio_permille = af4Var2.i;
                    tLObject.flags = 24;
                    tLObject.surface = af4Var2.k;
                    tLObject.event_time = af4Var2.l;
                    if (we4Var != null) {
                        String str3 = we4Var.c;
                        if (str3 != null) {
                            i = 4;
                        } else {
                            i = 0;
                        }
                        Long l = we4Var.a;
                        if (l != null) {
                            i2 = 3;
                        } else {
                            i2 = 0;
                        }
                        tLObject.flags = 24 | i | i2;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = 0;
                        }
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                        tLObject.recommendation_id = j;
                        tLObject.recommendation_rank = we4Var.b;
                        tLObject.recommendation_role = str3;
                    } else {
                        linkedHashMap = linkedHashMap2;
                        hashMap = hashMap2;
                    }
                    tLMethod.metrics.add(tLObject);
                    linkedHashMap2 = linkedHashMap;
                    hashMap2 = hashMap;
                    it = it2;
                }
                ve4.k(this.c, this.b, tLMethod, new bg1((byte) 2), elapsedRealtime + 3600);
                linkedHashMap2 = linkedHashMap2;
                hashMap2 = hashMap2;
                it = it;
            }
            i3 = 0;
        }
    }
}
