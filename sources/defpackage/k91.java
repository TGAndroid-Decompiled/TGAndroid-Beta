package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class k91 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public k91(i57 i57Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = i57Var;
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
                ((ba1) this.d).y0(this.c, this.b, (q91) this.e);
                return;
            case 1:
                lf5 lf5Var = (lf5) this.d;
                long j = this.b;
                boolean z = this.c;
                jq3 jq3Var = (jq3) this.e;
                lf5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        lf5Var.f = null;
                    } catch (Exception e) {
                        lf5Var.m(e);
                        if (e instanceof jf5) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (ue5 ue5Var : linkedHashMap.values()) {
                            ue5Var.close();
                        }
                    }
                    try {
                        synchronized (lf5.g) {
                            try {
                                lf5Var.c(j);
                                kf5 s = lf5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !lf5.i(lf5Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        lf5Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, lf5Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), lf5Var.j(s, (String) entry.getKey(), (ue5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (lf5.g) {
                                        lf5Var.c(j);
                                        lf5Var.w(s, linkedHashMap);
                                        lf5Var.d(s);
                                    }
                                }
                                for (ue5 ue5Var2 : linkedHashMap.values()) {
                                    ue5Var2.close();
                                }
                                lf5Var.e(arrayList);
                                cn.g3(new bn7(lf5Var, jq3Var, j, groupCallParticipant, (byte) 9));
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
                    for (ue5 ue5Var3 : linkedHashMap.values()) {
                        ue5Var3.close();
                    }
                    lf5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                xl6 xl6Var = (xl6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (xl6Var.x.d) {
                    yj5 yj5Var = xl6Var.x.a;
                    int i = xl6Var.a;
                    ul5 ul5Var = yj5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = ul5Var.t2;
                        if (peer != null) {
                            ul5Var.j3.a(ul5Var.m1.a, qh7.F1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    dh2 dh2Var = ul5Var.S2;
                    if (dh2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) dh2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        ul5Var.j3.a(ul5Var.m1.a, qh7.F1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                i57 i57Var = (i57) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    i57Var.t0[z3 ? 1 : 0] = j3;
                }
                i57Var.A0[z3 ? 1 : 0] = false;
                i57Var.O0(z3, false);
                return;
            case 4:
                i57 i57Var2 = (i57) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    i57Var2.w1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    cn.g3(new w27(i57Var2, z4, currentTimeMillis, (byte) 1));
                    i57Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    i57Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                cq7 cq7Var = (cq7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                cq7Var.v1.k(j5, (jv6) this.e);
                if (z5) {
                    cq7Var.w1.delete(j5);
                    cq7Var.f3(j5, false);
                    cq7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                cq7 cq7Var2 = (cq7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    cq7Var2.i4(arrayList3, false);
                    dp7 dp7Var = new dp7();
                    dp7Var.a = z6;
                    dp7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        dp7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!cq7Var2.getUserConfig().p()) {
                        boolean z7 = e41.a;
                    }
                    cq7Var2.W4.put(Long.valueOf(j6), dp7Var);
                    cq7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    cq7Var2.p4(arrayList4, false);
                    dp7 dp7Var2 = new dp7();
                    dp7Var2.a = z6;
                    dp7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        dp7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!cq7Var2.getUserConfig().p()) {
                        boolean z8 = e41.a;
                    }
                    cq7Var2.W4.put(Long.valueOf(j6), dp7Var2);
                    cq7Var2.getNotificationCenter().k(208, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                cq7 cq7Var3 = (cq7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    cq7Var3.getNotificationCenter().k(2, 64);
                }
                cq7Var3.F5(0, j7, arrayList5);
                cq7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((qs7) this.d).getMessagesController().R4(null, (y6c) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.d).getMessagesController().S1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public k91(li0 li0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public k91(byte b, long j, r28 r28Var, Object obj, boolean z) {
        this.a = b;
        this.d = r28Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public k91(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public k91(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
