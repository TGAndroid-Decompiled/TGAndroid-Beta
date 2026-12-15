package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class v71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public v71(my6 my6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = my6Var;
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
                ((l81) this.d).r0(this.c, this.b, (b81) this.e);
                return;
            case 1:
                n95 n95Var = (n95) this.d;
                long j = this.b;
                boolean z = this.c;
                sm3 sm3Var = (sm3) this.e;
                n95Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        n95Var.f = null;
                    } catch (Exception e) {
                        n95Var.m(e);
                        if (e instanceof l95) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (w85 w85Var : linkedHashMap.values()) {
                            w85Var.close();
                        }
                    }
                    try {
                        synchronized (n95.g) {
                            try {
                                n95Var.c(j);
                                m95 s = n95Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !n95.i(n95Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        n95Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, n95Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), n95Var.j(s, (String) entry.getKey(), (w85) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (n95.g) {
                                        n95Var.c(j);
                                        n95Var.w(s, linkedHashMap);
                                        n95Var.d(s);
                                    }
                                }
                                for (w85 w85Var2 : linkedHashMap.values()) {
                                    w85Var2.close();
                                }
                                n95Var.e(arrayList);
                                bm.f3(new og7(n95Var, sm3Var, j, groupCallParticipant, (byte) 9));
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
                    for (w85 w85Var3 : linkedHashMap.values()) {
                        w85Var3.close();
                    }
                    n95Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                hf6 hf6Var = (hf6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (hf6Var.x.d) {
                    xd5 xd5Var = hf6Var.x.a;
                    int i = hf6Var.a;
                    sf5 sf5Var = xd5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = sf5Var.q2;
                        if (peer != null) {
                            sf5Var.g3.a(sf5Var.j1.a, xa7.C1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    ze2 ze2Var = sf5Var.P2;
                    if (ze2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) ze2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        sf5Var.g3.a(sf5Var.j1.a, xa7.C1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                my6 my6Var = (my6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    my6Var.q0[z3 ? 1 : 0] = j3;
                }
                my6Var.x0[z3 ? 1 : 0] = false;
                my6Var.N0(z3, false);
                return;
            case 4:
                my6 my6Var2 = (my6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    my6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    bm.f3(new bw6(my6Var2, z4, currentTimeMillis, (byte) 1));
                    my6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    my6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                ij7 ij7Var = (ij7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                ij7Var.s1.k(j5, (ro6) this.e);
                if (z5) {
                    ij7Var.t1.delete(j5);
                    ij7Var.b3(j5, false);
                    ij7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                ij7 ij7Var2 = (ij7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    ij7Var2.d4(arrayList3, false);
                    ii7 ii7Var = new ii7();
                    ii7Var.a = z6;
                    ii7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        ii7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!ij7Var2.getUserConfig().p()) {
                        boolean z7 = o21.a;
                    }
                    ij7Var2.S4.put(Long.valueOf(j6), ii7Var);
                    ij7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    ij7Var2.k4(arrayList4, false);
                    ii7 ii7Var2 = new ii7();
                    ii7Var2.a = z6;
                    ii7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        ii7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!ij7Var2.getUserConfig().p()) {
                        boolean z8 = o21.a;
                    }
                    ij7Var2.S4.put(Long.valueOf(j6), ii7Var2);
                    ij7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                ij7 ij7Var3 = (ij7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    ij7Var3.getNotificationCenter().k(2, 64);
                }
                ij7Var3.A5(0, j7, arrayList5);
                ij7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((wl7) this.d).getMessagesController().M4(null, (qxb) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.d).getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public v71(zg0 zg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public v71(byte b, long j, kv7 kv7Var, Object obj, boolean z) {
        this.a = b;
        this.d = kv7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public v71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public v71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
