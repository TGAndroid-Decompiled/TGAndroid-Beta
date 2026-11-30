package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class k61 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public k61(qu6 qu6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = qu6Var;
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
                ((a71) this.d).p0(this.c, this.b, (q61) this.e);
                return;
            case 1:
                l55 l55Var = (l55) this.d;
                long j = this.b;
                boolean z = this.c;
                lk3 lk3Var = (lk3) this.e;
                l55Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        l55Var.f = null;
                    } catch (Exception e) {
                        l55Var.m(e);
                        if (e instanceof j55) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (u45 u45Var : linkedHashMap.values()) {
                            u45Var.close();
                        }
                    }
                    try {
                        synchronized (l55.g) {
                            try {
                                l55Var.c(j);
                                k55 s = l55Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !l55.i(l55Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        l55Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, l55Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), l55Var.j(s, (String) entry.getKey(), (u45) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (l55.g) {
                                        l55Var.c(j);
                                        l55Var.w(s, linkedHashMap);
                                        l55Var.d(s);
                                    }
                                }
                                for (u45 u45Var2 : linkedHashMap.values()) {
                                    u45Var2.close();
                                }
                                l55Var.e(arrayList);
                                hl.d3(new lc7(l55Var, lk3Var, j, groupCallParticipant, (byte) 9));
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
                    for (u45 u45Var3 : linkedHashMap.values()) {
                        u45Var3.close();
                    }
                    l55Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                za6 za6Var = (za6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (za6Var.x.d) {
                    q95 q95Var = za6Var.x.a;
                    int i = za6Var.a;
                    lb5 lb5Var = q95Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = lb5Var.u2;
                        if (peer != null) {
                            lb5Var.k3.a(lb5Var.n1.a, a77.B1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    ed2 ed2Var = lb5Var.T2;
                    if (ed2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        lb5Var.k3.a(lb5Var.n1.a, a77.B1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                qu6 qu6Var = (qu6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    qu6Var.q0[z3 ? 1 : 0] = j3;
                }
                qu6Var.x0[z3 ? 1 : 0] = false;
                qu6Var.N0(z3, false);
                return;
            case 4:
                qu6 qu6Var2 = (qu6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    qu6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    hl.d3(new fs6(qu6Var2, z4, currentTimeMillis, (byte) 1));
                    qu6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    qu6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                ef7 ef7Var = (ef7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    ef7Var.c4(arrayList3, false);
                    ge7 ge7Var = new ge7();
                    ge7Var.a = z5;
                    ge7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        ge7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!ef7Var.getUserConfig().p()) {
                        boolean z6 = g11.a;
                    }
                    ef7Var.O4.put(Long.valueOf(j5), ge7Var);
                    ef7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    ef7Var.j4(arrayList4, false);
                    ge7 ge7Var2 = new ge7();
                    ge7Var2.a = z5;
                    ge7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        ge7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!ef7Var.getUserConfig().p()) {
                        boolean z7 = g11.a;
                    }
                    ef7Var.O4.put(Long.valueOf(j5), ge7Var2);
                    ef7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else {
                    return;
                }
            case 6:
                ef7 ef7Var2 = (ef7) this.d;
                long j6 = this.b;
                boolean z8 = this.c;
                ef7Var2.q1.k(j6, (ik6) this.e);
                if (z8) {
                    ef7Var2.r1.delete(j6);
                    ef7Var2.b3(j6, false);
                    ef7Var2.getNotificationCenter().k(110, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                ef7 ef7Var3 = (ef7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    ef7Var3.getNotificationCenter().k(2, 64);
                }
                ef7Var3.z5(0, j7, arrayList5);
                ef7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((uh7) this.d).getMessagesController().L4(null, (srb) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) this.d).getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public k61(rf0 rf0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = rf0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public k61(byte b, long j, hq7 hq7Var, Object obj, boolean z) {
        this.a = b;
        this.d = hq7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public k61(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public k61(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
