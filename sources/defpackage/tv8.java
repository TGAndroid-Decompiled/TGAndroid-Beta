package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class tv8 implements fkc {
    public final byte a = 1;
    public final boolean b;
    public final Object c;
    public final nt7 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public tv8(g8a g8aVar, boolean z, LinkedHashSet linkedHashSet, String str, HashMap hashMap, ArrayList arrayList) {
        this.d = g8aVar;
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
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) nt7Var;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj3;
                String str = (String) obj2;
                Integer num = (Integer) obj;
                RectF rectF = ProfileActivity.a7;
                boolean z2 = this.b;
                if (channelParticipant != null) {
                    profileActivity.e3(num.intValue(), user, chatParticipant, channelParticipant.admin_rights, channelParticipant.banned_rights, channelParticipant.rank, z2);
                    return;
                } else {
                    profileActivity.e3(num.intValue(), user, chatParticipant, null, null, str, z2);
                    return;
                }
            case 1:
                g8a g8aVar = (g8a) nt7Var;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj5;
                String str2 = (String) obj2;
                HashMap hashMap = (HashMap) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                Runnable runnable = (Runnable) obj;
                int i = g8aVar.W;
                if (this.b) {
                    ArrayList t0 = sw6.d0(i).t0(5);
                    for (int i2 = 0; i2 < t0.size(); i2++) {
                        if (((TLRPC.TL_messages_stickerSet) t0.get(i2)).documents != null && (arrayList2 = ((TLRPC.TL_messages_stickerSet) t0.get(i2)).documents) != null) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                String V = e97.V(arrayList2.get(i3), null, null);
                                long j = arrayList2.get(i3).id;
                                if (V != null && !linkedHashSet.contains(Long.valueOf(j)) && str2.contains(V.toLowerCase())) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                        }
                    }
                    ArrayList arrayList4 = sw6.d0(i).t0[1];
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        if ((arrayList4.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList4.get(i4)).keywords != null && (arrayList = ((TLRPC.TL_stickerSetFullCovered) arrayList4.get(i4)).documents) != null) {
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                String V2 = e97.V(arrayList.get(i5), null, null);
                                long j2 = arrayList.get(i5).id;
                                if (V2 != null && !linkedHashSet.contains(Long.valueOf(j2)) && str2.contains(V2)) {
                                    linkedHashSet.add(Long.valueOf(j2));
                                }
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                sw6 d0 = sw6.d0(i);
                String[] strArr = g8a.c2;
                fh fhVar = new fh(g8aVar, linkedHashSet, hashMap, arrayList3, runnable);
                if (g8aVar.a0 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                d0.X(strArr, str2, false, fhVar, true, z, false, false, 30);
                return;
            default:
                ((kea) nt7Var).O((TLObject) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (wda) obj2, this.b);
                return;
        }
    }

    public tv8(kea keaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, wda wdaVar, boolean z) {
        this.d = keaVar;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.c = wdaVar;
        this.b = z;
    }

    public tv8(ProfileActivity profileActivity, TLRPC.ChannelParticipant channelParticipant, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, boolean z, String str) {
        this.d = profileActivity;
        this.e = channelParticipant;
        this.f = user;
        this.g = chatParticipant;
        this.b = z;
        this.c = str;
    }
}
