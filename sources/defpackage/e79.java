package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class e79 implements kyc {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final f38 d;
    public final Object e;
    public final Object f;
    public final Object g;

    public e79(xja xjaVar, boolean z, LinkedHashSet linkedHashSet, String str, HashMap hashMap, ArrayList arrayList) {
        this.d = xjaVar;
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
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) f38Var;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj3;
                String str = (String) obj2;
                Integer num = (Integer) obj;
                RectF rectF = ProfileActivity.o7;
                boolean z2 = this.b;
                if (channelParticipant != null) {
                    profileActivity.B3(num.intValue(), user, chatParticipant, channelParticipant.admin_rights, channelParticipant.banned_rights, channelParticipant.rank, z2);
                    return;
                } else {
                    profileActivity.B3(num.intValue(), user, chatParticipant, null, null, str, z2);
                    return;
                }
            case 1:
                xja xjaVar = (xja) f38Var;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj5;
                String str2 = (String) obj2;
                HashMap hashMap = (HashMap) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                Runnable runnable = (Runnable) obj;
                int i = xjaVar.c0;
                if (this.b) {
                    ArrayList u0 = x57.e0(i).u0(5);
                    for (int i2 = 0; i2 < u0.size(); i2++) {
                        if (((TLRPC.TL_messages_stickerSet) u0.get(i2)).documents != null && (arrayList2 = ((TLRPC.TL_messages_stickerSet) u0.get(i2)).documents) != null) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                String W = fi7.W(arrayList2.get(i3), null, null);
                                long j = arrayList2.get(i3).id;
                                if (W != null && !linkedHashSet.contains(Long.valueOf(j)) && str2.contains(W.toLowerCase())) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                        }
                    }
                    ArrayList arrayList4 = x57.e0(i).w0[1];
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        if ((arrayList4.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList4.get(i4)).keywords != null && (arrayList = ((TLRPC.TL_stickerSetFullCovered) arrayList4.get(i4)).documents) != null) {
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                String W2 = fi7.W(arrayList.get(i5), null, null);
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
                x57 e0 = x57.e0(i);
                String[] strArr = xja.f2;
                si siVar = new si(xjaVar, linkedHashSet, hashMap, arrayList3, runnable);
                if (xjaVar.d0 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                e0.Y(strArr, str2, false, siVar, true, z, false, false, 30);
                return;
            default:
                ((eqa) f38Var).O((TLMethod) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (qpa) obj2, this.b);
                return;
        }
    }

    public e79(eqa eqaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, qpa qpaVar, boolean z) {
        this.d = eqaVar;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.c = qpaVar;
        this.b = z;
    }

    public e79(ProfileActivity profileActivity, TLRPC.ChannelParticipant channelParticipant, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, boolean z, String str) {
        this.d = profileActivity;
        this.e = channelParticipant;
        this.f = user;
        this.g = chatParticipant;
        this.b = z;
        this.c = str;
    }
}
