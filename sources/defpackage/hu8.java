package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class hu8 implements yjf {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final ss7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public hu8(q5a q5aVar, boolean z, LinkedHashSet linkedHashSet, String str, HashMap hashMap, ArrayList arrayList) {
        this.d = q5aVar;
        this.b = z;
        this.e = linkedHashSet;
        this.c = str;
        this.f = hashMap;
        this.g = arrayList;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) ss7Var;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                s8d s8dVar = (s8d) obj4;
                ksb ksbVar = (ksb) obj3;
                String str = (String) obj2;
                Integer num = (Integer) obj;
                RectF rectF = ProfileActivity.o7;
                boolean z2 = this.b;
                if (channelParticipant != null) {
                    profileActivity.B3(num.intValue(), s8dVar, ksbVar, channelParticipant.admin_rights, channelParticipant.banned_rights, channelParticipant.rank, z2);
                    return;
                } else {
                    profileActivity.B3(num.intValue(), s8dVar, ksbVar, null, null, str, z2);
                    return;
                }
            case 1:
                q5a q5aVar = (q5a) ss7Var;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj5;
                String str2 = (String) obj2;
                HashMap hashMap = (HashMap) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                Runnable runnable = (Runnable) obj;
                int i = q5aVar.c0;
                if (this.b) {
                    ArrayList u0 = cw6.e0(i).u0(5);
                    for (int i2 = 0; i2 < u0.size(); i2++) {
                        if (((dpd) u0.get(i2)).documents != null && (arrayList2 = ((dpd) u0.get(i2)).documents) != null) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                String W = z77.W(arrayList2.get(i3), null, null);
                                long j = arrayList2.get(i3).id;
                                if (W != null && !linkedHashSet.contains(Long.valueOf(j)) && str2.contains(W.toLowerCase())) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                        }
                    }
                    ArrayList arrayList4 = cw6.e0(i).w0[1];
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        if ((arrayList4.get(i4) instanceof uzc) && ((uzc) arrayList4.get(i4)).keywords != null && (arrayList = ((uzc) arrayList4.get(i4)).documents) != null) {
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                String W2 = z77.W(arrayList.get(i5), null, null);
                                long j2 = arrayList.get(i5).id;
                                if (W2 != null && !linkedHashSet.contains(Long.valueOf(j2)) && str2.contains(W2)) {
                                    linkedHashSet.add(Long.valueOf(j2));
                                }
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                cw6 e0 = cw6.e0(i);
                String[] strArr = q5a.f2;
                si siVar = new si(q5aVar, linkedHashSet, hashMap, arrayList3, runnable);
                if (q5aVar.d0 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                e0.Y(strArr, str2, false, siVar, true, z, false, false, 30);
                return;
            default:
                ((hba) ss7Var).O((TLMethod) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (waa) obj2, this.b);
                return;
        }
    }

    public hu8(hba hbaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, waa waaVar, boolean z) {
        this.d = hbaVar;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.c = waaVar;
        this.b = z;
    }

    public hu8(ProfileActivity profileActivity, TLRPC.ChannelParticipant channelParticipant, s8d s8dVar, ksb ksbVar, boolean z, String str) {
        this.d = profileActivity;
        this.e = channelParticipant;
        this.f = s8dVar;
        this.g = ksbVar;
        this.b = z;
        this.c = str;
    }
}
