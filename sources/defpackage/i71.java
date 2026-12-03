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

    public i71(iw6 iw6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = iw6Var;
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
                e75 e75Var = (e75) this.d;
                long j = this.b;
                boolean z = this.c;
                xl3 xl3Var = (xl3) this.e;
                e75Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        e75Var.f = null;
                    } catch (Exception e) {
                        e75Var.m(e);
                        if (e instanceof c75) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (n65 n65Var : linkedHashMap.values()) {
                            n65Var.close();
                        }
                    }
                    try {
                        synchronized (e75.g) {
                            try {
                                e75Var.c(j);
                                d75 s = e75Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !e75.i(e75Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        e75Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, e75Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), e75Var.j(s, (String) entry.getKey(), (n65) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (e75.g) {
                                        e75Var.c(j);
                                        e75Var.w(s, linkedHashMap);
                                        e75Var.d(s);
                                    }
                                }
                                for (n65 n65Var2 : linkedHashMap.values()) {
                                    n65Var2.close();
                                }
                                e75Var.e(arrayList);
                                pl.e3(new ae7(e75Var, xl3Var, j, groupCallParticipant, (byte) 9));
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
                    for (n65 n65Var3 : linkedHashMap.values()) {
                        n65Var3.close();
                    }
                    e75Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                tc6 tc6Var = (tc6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (tc6Var.x.d) {
                    jb5 jb5Var = tc6Var.x.a;
                    int i = tc6Var.a;
                    fd5 fd5Var = jb5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = fd5Var.q2;
                        if (peer != null) {
                            fd5Var.g3.a(fd5Var.j1.a, u87.C1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    me2 me2Var = fd5Var.P2;
                    if (me2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) me2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        fd5Var.g3.a(fd5Var.j1.a, u87.C1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                iw6 iw6Var = (iw6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    iw6Var.q0[z3 ? 1 : 0] = j3;
                }
                iw6Var.x0[z3 ? 1 : 0] = false;
                iw6Var.N0(z3, false);
                return;
            case 4:
                iw6 iw6Var2 = (iw6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    iw6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    pl.e3(new xt6(iw6Var2, z4, currentTimeMillis, (byte) 1));
                    iw6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    iw6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                ah7 ah7Var = (ah7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    ah7Var.d4(arrayList3, false);
                    cg7 cg7Var = new cg7();
                    cg7Var.a = z5;
                    cg7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        cg7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!ah7Var.getUserConfig().p()) {
                        boolean z6 = e21.a;
                    }
                    ah7Var.Q4.put(Long.valueOf(j5), cg7Var);
                    ah7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    ah7Var.k4(arrayList4, false);
                    cg7 cg7Var2 = new cg7();
                    cg7Var2.a = z5;
                    cg7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        cg7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!ah7Var.getUserConfig().p()) {
                        boolean z7 = e21.a;
                    }
                    ah7Var.Q4.put(Long.valueOf(j5), cg7Var2);
                    ah7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else {
                    return;
                }
            case 6:
                ah7 ah7Var2 = (ah7) this.d;
                long j6 = this.b;
                boolean z8 = this.c;
                ah7Var2.s1.k(j6, (bm6) this.e);
                if (z8) {
                    ah7Var2.t1.delete(j6);
                    ah7Var2.b3(j6, false);
                    ah7Var2.getNotificationCenter().k(110, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                ah7 ah7Var3 = (ah7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    ah7Var3.getNotificationCenter().k(2, 64);
                }
                ah7Var3.A5(0, j7, arrayList5);
                ah7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((pj7) this.d).getMessagesController().M4(null, (rtb) this.e, this.c, this.b);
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

    public i71(byte b, long j, as7 as7Var, Object obj, boolean z) {
        this.a = b;
        this.d = as7Var;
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
