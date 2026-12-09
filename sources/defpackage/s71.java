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

    public s71(dy6 dy6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = dy6Var;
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
                ((i81) this.d).q0(this.c, this.b, (y71) this.e);
                return;
            case 1:
                x85 x85Var = (x85) this.d;
                long j = this.b;
                boolean z = this.c;
                gm3 gm3Var = (gm3) this.e;
                x85Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        x85Var.f = null;
                    } catch (Exception e) {
                        x85Var.m(e);
                        if (e instanceof v85) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (h85 h85Var : linkedHashMap.values()) {
                            h85Var.close();
                        }
                    }
                    try {
                        synchronized (x85.g) {
                            try {
                                x85Var.c(j);
                                w85 s = x85Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !x85.i(x85Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        x85Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, x85Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), x85Var.j(s, (String) entry.getKey(), (h85) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (x85.g) {
                                        x85Var.c(j);
                                        x85Var.w(s, linkedHashMap);
                                        x85Var.d(s);
                                    }
                                }
                                for (h85 h85Var2 : linkedHashMap.values()) {
                                    h85Var2.close();
                                }
                                x85Var.e(arrayList);
                                bm.f3(new eg7(x85Var, gm3Var, j, groupCallParticipant, (byte) 9));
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
                    for (h85 h85Var3 : linkedHashMap.values()) {
                        h85Var3.close();
                    }
                    x85Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                me6 me6Var = (me6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (me6Var.x.d) {
                    cd5 cd5Var = me6Var.x.a;
                    int i = me6Var.a;
                    xe5 xe5Var = cd5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = xe5Var.q2;
                        if (peer != null) {
                            xe5Var.g3.a(xe5Var.j1.a, pa7.C1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    ue2 ue2Var = xe5Var.P2;
                    if (ue2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) ue2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        xe5Var.g3.a(xe5Var.j1.a, pa7.C1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dy6 dy6Var = (dy6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    dy6Var.q0[z3 ? 1 : 0] = j3;
                }
                dy6Var.x0[z3 ? 1 : 0] = false;
                dy6Var.N0(z3, false);
                return;
            case 4:
                dy6 dy6Var2 = (dy6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    dy6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    bm.f3(new sv6(dy6Var2, z4, currentTimeMillis, (byte) 1));
                    dy6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    dy6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                xi7 xi7Var = (xi7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                xi7Var.s1.k(j5, (wn6) this.e);
                if (z5) {
                    xi7Var.t1.delete(j5);
                    xi7Var.b3(j5, false);
                    xi7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                xi7 xi7Var2 = (xi7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    xi7Var2.d4(arrayList3, false);
                    zh7 zh7Var = new zh7();
                    zh7Var.a = z6;
                    zh7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        zh7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!xi7Var2.getUserConfig().p()) {
                        boolean z7 = o21.a;
                    }
                    xi7Var2.S4.put(Long.valueOf(j6), zh7Var);
                    xi7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    xi7Var2.k4(arrayList4, false);
                    zh7 zh7Var2 = new zh7();
                    zh7Var2.a = z6;
                    zh7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        zh7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!xi7Var2.getUserConfig().p()) {
                        boolean z8 = o21.a;
                    }
                    xi7Var2.S4.put(Long.valueOf(j6), zh7Var2);
                    xi7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                xi7 xi7Var3 = (xi7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    xi7Var3.getNotificationCenter().k(2, 64);
                }
                xi7Var3.A5(0, j7, arrayList5);
                xi7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((ml7) this.d).getMessagesController().M4(null, (hwb) this.e, this.c, this.b);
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

    public s71(zg0 zg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public s71(byte b, long j, zu7 zu7Var, Object obj, boolean z) {
        this.a = b;
        this.d = zu7Var;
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
