package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class m91 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public m91(x57 x57Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = x57Var;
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
                ((da1) this.d).y0(this.c, this.b, (s91) this.e);
                return;
            case 1:
                pf5 pf5Var = (pf5) this.d;
                long j = this.b;
                boolean z = this.c;
                lq3 lq3Var = (lq3) this.e;
                pf5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        pf5Var.f = null;
                    } catch (Exception e) {
                        pf5Var.m(e);
                        if (e instanceof nf5) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (ye5 ye5Var : linkedHashMap.values()) {
                            ye5Var.close();
                        }
                    }
                    try {
                        synchronized (pf5.g) {
                            try {
                                pf5Var.c(j);
                                of5 s = pf5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !pf5.i(pf5Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        pf5Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, pf5Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), pf5Var.j(s, (String) entry.getKey(), (ye5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (pf5.g) {
                                        pf5Var.c(j);
                                        pf5Var.w(s, linkedHashMap);
                                        pf5Var.d(s);
                                    }
                                }
                                for (ye5 ye5Var2 : linkedHashMap.values()) {
                                    ye5Var2.close();
                                }
                                pf5Var.e(arrayList);
                                cn.g3(new qn7(pf5Var, lq3Var, j, groupCallParticipant, (byte) 9));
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
                    for (ye5 ye5Var3 : linkedHashMap.values()) {
                        ye5Var3.close();
                    }
                    pf5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                zl6 zl6Var = (zl6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (zl6Var.x.d) {
                    ck5 ck5Var = zl6Var.x.a;
                    int i = zl6Var.a;
                    yl5 yl5Var = ck5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = yl5Var.t2;
                        if (peer != null) {
                            yl5Var.j3.a(yl5Var.m1.a, fi7.F1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    fh2 fh2Var = yl5Var.S2;
                    if (fh2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) fh2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        yl5Var.j3.a(yl5Var.m1.a, fi7.F1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                x57 x57Var = (x57) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    x57Var.t0[z3 ? 1 : 0] = j3;
                }
                x57Var.A0[z3 ? 1 : 0] = false;
                x57Var.O0(z3, false);
                return;
            case 4:
                x57 x57Var2 = (x57) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    x57Var2.w1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    cn.g3(new k37(x57Var2, z4, currentTimeMillis, (byte) 1));
                    x57Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    x57Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                pq7 pq7Var = (pq7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                pq7Var.v1.k(j5, (mv6) this.e);
                if (z5) {
                    pq7Var.w1.delete(j5);
                    pq7Var.e3(j5, false);
                    pq7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                pq7 pq7Var2 = (pq7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    pq7Var2.h4(arrayList3, false);
                    qp7 qp7Var = new qp7();
                    qp7Var.a = z6;
                    qp7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        qp7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!pq7Var2.getUserConfig().p()) {
                        boolean z7 = g41.a;
                    }
                    pq7Var2.W4.put(Long.valueOf(j6), qp7Var);
                    pq7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    pq7Var2.o4(arrayList4, false);
                    qp7 qp7Var2 = new qp7();
                    qp7Var2.a = z6;
                    qp7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        qp7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!pq7Var2.getUserConfig().p()) {
                        boolean z8 = g41.a;
                    }
                    pq7Var2.W4.put(Long.valueOf(j6), qp7Var2);
                    pq7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                pq7 pq7Var3 = (pq7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    pq7Var3.getNotificationCenter().k(2, 64);
                }
                pq7Var3.E5(0, j7, arrayList5);
                pq7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((et7) this.d).getMessagesController().Q4(null, (g8c) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.d).getMessagesController().R1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public m91(li0 li0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public m91(byte b, long j, f38 f38Var, Object obj, boolean z) {
        this.a = b;
        this.d = f38Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public m91(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public m91(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
