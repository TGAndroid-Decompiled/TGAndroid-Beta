package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class s71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public s71(uz6 uz6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = uz6Var;
        this.e = arrayList;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.GroupCallParticipant groupCallParticipant = null;
        switch (this.a) {
            case 0:
                ((i81) this.d).r0(this.c, this.b, (y71) this.e);
                return;
            case 1:
                y95 y95Var = (y95) this.d;
                long j = this.b;
                boolean z = this.c;
                zh3 zh3Var = (zh3) this.e;
                y95Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        y95Var.f = null;
                    } catch (Exception e) {
                        y95Var.m(e);
                        if (e instanceof w95) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (j95 j95Var : linkedHashMap.values()) {
                            j95Var.close();
                        }
                    }
                    try {
                        synchronized (y95.g) {
                            try {
                                y95Var.c(j);
                                x95 s = y95Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !y95.i(y95Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        y95Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, y95Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), y95Var.j(s, (String) entry.getKey(), (j95) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (y95.g) {
                                        y95Var.c(j);
                                        y95Var.w(s, linkedHashMap);
                                        y95Var.d(s);
                                    }
                                }
                                for (j95 j95Var2 : linkedHashMap.values()) {
                                    j95Var2.close();
                                }
                                y95Var.e(arrayList);
                                bm.g3(new ph7(y95Var, zh3Var, j, groupCallParticipant, (byte) 9));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    for (j95 j95Var3 : linkedHashMap.values()) {
                        j95Var3.close();
                    }
                    y95Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                yf6 yf6Var = (yf6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (yf6Var.x.d) {
                    me5 me5Var = yf6Var.x.a;
                    int i = yf6Var.a;
                    jg5 jg5Var = me5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = jg5Var.q2;
                        if (peer != null) {
                            jg5Var.g3.a(jg5Var.j1.a, fc7.F1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    ze2 ze2Var = jg5Var.P2;
                    if (ze2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        jg5Var.g3.a(jg5Var.j1.a, fc7.F1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                uz6 uz6Var = (uz6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    uz6Var.q0[z3 ? 1 : 0] = j3;
                }
                uz6Var.x0[z3 ? 1 : 0] = false;
                uz6Var.O0(z3, false);
                return;
            case 4:
                uz6 uz6Var2 = (uz6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    uz6Var2.w1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    bm.g3(new hx6(uz6Var2, z4, currentTimeMillis, (byte) 1));
                    uz6Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    uz6Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                pk7 pk7Var = (pk7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                pk7Var.s1.k(j5, (kp6) this.e);
                if (z5) {
                    pk7Var.t1.delete(j5);
                    pk7Var.c3(j5, false);
                    pk7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                pk7 pk7Var2 = (pk7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    pk7Var2.f4(arrayList3, false);
                    qj7 qj7Var = new qj7();
                    qj7Var.a = z6;
                    qj7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        qj7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!pk7Var2.getUserConfig().p()) {
                        boolean z7 = l21.a;
                    }
                    pk7Var2.S4.put(Long.valueOf(j6), qj7Var);
                    pk7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    pk7Var2.m4(arrayList4, false);
                    qj7 qj7Var2 = new qj7();
                    qj7Var2.a = z6;
                    qj7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        qj7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!pk7Var2.getUserConfig().p()) {
                        boolean z8 = l21.a;
                    }
                    pk7Var2.S4.put(Long.valueOf(j6), qj7Var2);
                    pk7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                pk7 pk7Var3 = (pk7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    pk7Var3.getNotificationCenter().k(2, 64);
                }
                pk7Var3.C5(0, j7, arrayList5);
                pk7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((en7) this.d).getMessagesController().O4(null, (j0c) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) this.d).getMessagesController().Q1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public s71(zg0 zg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public s71(byte b, long j, tw7 tw7Var, Object obj, boolean z) {
        this.a = b;
        this.d = tw7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public s71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public s71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
