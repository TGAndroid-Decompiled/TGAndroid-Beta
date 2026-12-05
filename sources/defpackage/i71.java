package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class i71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public i71(sw6 sw6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = sw6Var;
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
                ((y71) this.d).q0(this.c, this.b, (o71) this.e);
                return;
            case 1:
                m75 m75Var = (m75) this.d;
                long j = this.b;
                boolean z = this.c;
                wl3 wl3Var = (wl3) this.e;
                m75Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        m75Var.f = null;
                    } catch (Exception e) {
                        m75Var.m(e);
                        if (e instanceof k75) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (v65 v65Var : linkedHashMap.values()) {
                            v65Var.close();
                        }
                    }
                    try {
                        synchronized (m75.g) {
                            try {
                                m75Var.c(j);
                                l75 s = m75Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !m75.i(m75Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        m75Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, m75Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), m75Var.j(s, (String) entry.getKey(), (v65) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (m75.g) {
                                        m75Var.c(j);
                                        m75Var.w(s, linkedHashMap);
                                        m75Var.d(s);
                                    }
                                }
                                for (v65 v65Var2 : linkedHashMap.values()) {
                                    v65Var2.close();
                                }
                                m75Var.e(arrayList);
                                pl.e3(new ke7(m75Var, wl3Var, j, groupCallParticipant, (byte) 9));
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
                    for (v65 v65Var3 : linkedHashMap.values()) {
                        v65Var3.close();
                    }
                    m75Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                cd6 cd6Var = (cd6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (cd6Var.x.d) {
                    rb5 rb5Var = cd6Var.x.a;
                    int i = cd6Var.a;
                    nd5 nd5Var = rb5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = nd5Var.q2;
                        if (peer != null) {
                            nd5Var.g3.a(nd5Var.j1.a, e97.C1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    le2 le2Var = nd5Var.P2;
                    if (le2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        nd5Var.g3.a(nd5Var.j1.a, e97.C1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                sw6 sw6Var = (sw6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    sw6Var.q0[z3 ? 1 : 0] = j3;
                }
                sw6Var.x0[z3 ? 1 : 0] = false;
                sw6Var.N0(z3, false);
                return;
            case 4:
                sw6 sw6Var2 = (sw6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    sw6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    pl.e3(new hu6(sw6Var2, z4, currentTimeMillis, (byte) 1));
                    sw6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    sw6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                kh7 kh7Var = (kh7) this.d;
                long j5 = this.b;
                boolean z5 = this.c;
                kh7Var.s1.k(j5, (lm6) this.e);
                if (z5) {
                    kh7Var.t1.delete(j5);
                    kh7Var.b3(j5, false);
                    kh7Var.getNotificationCenter().k(112, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                kh7 kh7Var2 = (kh7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    kh7Var2.d4(arrayList3, false);
                    mg7 mg7Var = new mg7();
                    mg7Var.a = z6;
                    mg7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        mg7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!kh7Var2.getUserConfig().p()) {
                        boolean z7 = e21.a;
                    }
                    kh7Var2.Q4.put(Long.valueOf(j6), mg7Var);
                    kh7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    kh7Var2.k4(arrayList4, false);
                    mg7 mg7Var2 = new mg7();
                    mg7Var2.a = z6;
                    mg7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        mg7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!kh7Var2.getUserConfig().p()) {
                        boolean z8 = e21.a;
                    }
                    kh7Var2.Q4.put(Long.valueOf(j6), mg7Var2);
                    kh7Var2.getNotificationCenter().k(205, Long.valueOf(j6));
                    return;
                } else {
                    return;
                }
            case 7:
                kh7 kh7Var3 = (kh7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    kh7Var3.getNotificationCenter().k(2, 64);
                }
                kh7Var3.A5(0, j7, arrayList5);
                kh7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((ak7) this.d).getMessagesController().M4(null, (gvb) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) this.d).getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public i71(pg0 pg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = pg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public i71(byte b, long j, nt7 nt7Var, Object obj, boolean z) {
        this.a = b;
        this.d = nt7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public i71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public i71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
