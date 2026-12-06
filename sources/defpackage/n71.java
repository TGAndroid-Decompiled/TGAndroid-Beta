package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class n71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public n71(yw6 yw6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = yw6Var;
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
                ((d81) this.d).q0(this.c, this.b, (t71) this.e);
                return;
            case 1:
                s75 s75Var = (s75) this.d;
                long j = this.b;
                boolean z = this.c;
                cm3 cm3Var = (cm3) this.e;
                s75Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        s75Var.f = null;
                    } catch (Exception e) {
                        s75Var.m(e);
                        if (e instanceof q75) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (b75 b75Var : linkedHashMap.values()) {
                            b75Var.close();
                        }
                    }
                    try {
                        synchronized (s75.g) {
                            try {
                                s75Var.c(j);
                                r75 s = s75Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !s75.i(s75Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        s75Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, s75Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), s75Var.j(s, (String) entry.getKey(), (b75) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (s75.g) {
                                        s75Var.c(j);
                                        s75Var.w(s, linkedHashMap);
                                        s75Var.d(s);
                                    }
                                }
                                for (b75 b75Var2 : linkedHashMap.values()) {
                                    b75Var2.close();
                                }
                                s75Var.e(arrayList);
                                ul.e3(new ye7(s75Var, cm3Var, j, groupCallParticipant, (byte) 9));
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
                    for (b75 b75Var3 : linkedHashMap.values()) {
                        b75Var3.close();
                    }
                    s75Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                hd6 hd6Var = (hd6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (hd6Var.x.d) {
                    xb5 xb5Var = hd6Var.x.a;
                    int i = hd6Var.a;
                    td5 td5Var = xb5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = td5Var.q2;
                        if (peer != null) {
                            td5Var.g3.a(td5Var.j1.a, k97.C1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    qe2 qe2Var = td5Var.P2;
                    if (qe2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) qe2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        td5Var.g3.a(td5Var.j1.a, k97.C1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                yw6 yw6Var = (yw6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    yw6Var.q0[z3 ? 1 : 0] = j3;
                }
                yw6Var.x0[z3 ? 1 : 0] = false;
                yw6Var.N0(z3, false);
                return;
            case 4:
                yw6 yw6Var2 = (yw6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    yw6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    ul.e3(new nu6(yw6Var2, z4, currentTimeMillis, (byte) 1));
                    yw6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    yw6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                qh7 qh7Var = (qh7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                qh7Var.s1.k(j5, (qm6) this.e);
                if (z5) {
                    qh7Var.t1.delete(j5);
                    qh7Var.b3(j5, false);
                    qh7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                qh7 qh7Var2 = (qh7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    qh7Var2.d4(arrayList3, false);
                    sg7 sg7Var = new sg7();
                    sg7Var.a = z6;
                    sg7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        sg7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!qh7Var2.getUserConfig().p()) {
                        boolean z7 = j21.a;
                    }
                    qh7Var2.S4.put(Long.valueOf(j6), sg7Var);
                    qh7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    qh7Var2.k4(arrayList4, false);
                    sg7 sg7Var2 = new sg7();
                    sg7Var2.a = z6;
                    sg7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        sg7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!qh7Var2.getUserConfig().p()) {
                        boolean z8 = j21.a;
                    }
                    qh7Var2.S4.put(Long.valueOf(j6), sg7Var2);
                    qh7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                qh7 qh7Var3 = (qh7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    qh7Var3.getNotificationCenter().k(2, 64);
                }
                qh7Var3.A5(0, j7, arrayList5);
                qh7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((gk7) this.d).getMessagesController().M4(null, (mvb) this.e, this.c, this.b);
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

    public n71(ug0 ug0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = ug0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public n71(byte b, long j, ut7 ut7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ut7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public n71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public n71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
