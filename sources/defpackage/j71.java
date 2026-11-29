package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class j71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public j71(iu6 iu6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = iu6Var;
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
                ((z71) this.d).q0(this.c, this.b, (p71) this.e);
                return;
            case 1:
                d55 d55Var = (d55) this.d;
                long j = this.b;
                boolean z = this.c;
                gl3 gl3Var = (gl3) this.e;
                d55Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        d55Var.f = null;
                    } catch (Exception e) {
                        d55Var.m(e);
                        if (e instanceof b55) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (v45 v45Var : linkedHashMap.values()) {
                            v45Var.close();
                        }
                    }
                    try {
                        synchronized (d55.g) {
                            try {
                                d55Var.c(j);
                                c55 s = d55Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !d55.i(d55Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        d55Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, d55Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), d55Var.j(s, (String) entry.getKey(), (v45) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (d55.g) {
                                        d55Var.c(j);
                                        d55Var.w(s, linkedHashMap);
                                        d55Var.d(s);
                                    }
                                }
                                for (v45 v45Var2 : linkedHashMap.values()) {
                                    v45Var2.close();
                                }
                                d55Var.e(arrayList);
                                hm.c3(new gc7(d55Var, gl3Var, j, groupCallParticipant, (byte) 9));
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
                    for (v45 v45Var3 : linkedHashMap.values()) {
                        v45Var3.close();
                    }
                    d55Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                ra6 ra6Var = (ra6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (ra6Var.x.d) {
                    h95 h95Var = ra6Var.x.a;
                    int i = ra6Var.a;
                    db5 db5Var = h95Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = db5Var.u2;
                        if (peer != null) {
                            db5Var.k3.a(db5Var.n1.a, s67.B1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    be2 be2Var = db5Var.T2;
                    if (be2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) be2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        db5Var.k3.a(db5Var.n1.a, s67.B1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                iu6 iu6Var = (iu6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    iu6Var.q0[z3 ? 1 : 0] = j3;
                }
                iu6Var.x0[z3 ? 1 : 0] = false;
                iu6Var.N0(z3, false);
                return;
            case 4:
                iu6 iu6Var2 = (iu6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    iu6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    hm.c3(new xr6(iu6Var2, z4, currentTimeMillis, (byte) 1));
                    iu6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    iu6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                ye7 ye7Var = (ye7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    ye7Var.d4(arrayList3, false);
                    ae7 ae7Var = new ae7();
                    ae7Var.a = z5;
                    ae7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        ae7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!ye7Var.getUserConfig().p()) {
                        boolean z6 = f21.a;
                    }
                    ye7Var.P4.put(Long.valueOf(j5), ae7Var);
                    ye7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    ye7Var.k4(arrayList4, false);
                    ae7 ae7Var2 = new ae7();
                    ae7Var2.a = z5;
                    ae7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        ae7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!ye7Var.getUserConfig().p()) {
                        boolean z7 = f21.a;
                    }
                    ye7Var.P4.put(Long.valueOf(j5), ae7Var2);
                    ye7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else {
                    return;
                }
            case 6:
                ye7 ye7Var2 = (ye7) this.d;
                long j6 = this.b;
                boolean z8 = this.c;
                ye7Var2.q1.k(j6, (zj6) this.e);
                if (z8) {
                    ye7Var2.r1.delete(j6);
                    ye7Var2.c3(j6, false);
                    ye7Var2.getNotificationCenter().k(110, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                ye7 ye7Var3 = (ye7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    ye7Var3.getNotificationCenter().k(2, 64);
                }
                ye7Var3.A5(0, j7, arrayList5);
                ye7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((nh7) this.d).getMessagesController().M4(null, (vqb) this.e, this.c, this.b);
                return;
            case 9:
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) this.d).getMessagesController().P1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public j71(rg0 rg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = rg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public j71(byte b, long j, kp7 kp7Var, Object obj, boolean z) {
        this.a = b;
        this.d = kp7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public j71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public j71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
