package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class h71 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public h71(gw6 gw6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = gw6Var;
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
                ((x71) this.d).q0(this.c, this.b, (n71) this.e);
                return;
            case 1:
                c75 c75Var = (c75) this.d;
                long j = this.b;
                boolean z = this.c;
                wl3 wl3Var = (wl3) this.e;
                c75Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        c75Var.f = null;
                    } catch (Exception e) {
                        c75Var.m(e);
                        if (e instanceof a75) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (l65 l65Var : linkedHashMap.values()) {
                            l65Var.close();
                        }
                    }
                    try {
                        synchronized (c75.g) {
                            try {
                                c75Var.c(j);
                                b75 s = c75Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !c75.i(c75Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        c75Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, c75Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), c75Var.j(s, (String) entry.getKey(), (l65) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (c75.g) {
                                        c75Var.c(j);
                                        c75Var.w(s, linkedHashMap);
                                        c75Var.d(s);
                                    }
                                }
                                for (l65 l65Var2 : linkedHashMap.values()) {
                                    l65Var2.close();
                                }
                                c75Var.e(arrayList);
                                ol.d3(new ee7(c75Var, wl3Var, j, groupCallParticipant, (byte) 9));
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
                    for (l65 l65Var3 : linkedHashMap.values()) {
                        l65Var3.close();
                    }
                    c75Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                rc6 rc6Var = (rc6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (rc6Var.x.d) {
                    hb5 hb5Var = rc6Var.x.a;
                    int i = rc6Var.a;
                    dd5 dd5Var = hb5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = dd5Var.q2;
                        if (peer != null) {
                            dd5Var.g3.a(dd5Var.j1.a, s87.B1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    le2 le2Var = dd5Var.P2;
                    if (le2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) le2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        dd5Var.g3.a(dd5Var.j1.a, s87.B1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gw6 gw6Var = (gw6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    gw6Var.q0[z3 ? 1 : 0] = j3;
                }
                gw6Var.x0[z3 ? 1 : 0] = false;
                gw6Var.N0(z3, false);
                return;
            case 4:
                gw6 gw6Var2 = (gw6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    gw6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    ol.d3(new vt6(gw6Var2, z4, currentTimeMillis, (byte) 1));
                    gw6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    gw6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                yg7 yg7Var = (yg7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    yg7Var.b4(arrayList3, false);
                    ag7 ag7Var = new ag7();
                    ag7Var.a = z5;
                    ag7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        ag7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!yg7Var.getUserConfig().p()) {
                        boolean z6 = d21.a;
                    }
                    yg7Var.O4.put(Long.valueOf(j5), ag7Var);
                    yg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    yg7Var.i4(arrayList4, false);
                    ag7 ag7Var2 = new ag7();
                    ag7Var2.a = z5;
                    ag7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        ag7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!yg7Var.getUserConfig().p()) {
                        boolean z7 = d21.a;
                    }
                    yg7Var.O4.put(Long.valueOf(j5), ag7Var2);
                    yg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else {
                    return;
                }
            case 6:
                yg7 yg7Var2 = (yg7) this.d;
                long j6 = this.b;
                boolean z8 = this.c;
                yg7Var2.q1.k(j6, (zl6) this.e);
                if (z8) {
                    yg7Var2.r1.delete(j6);
                    yg7Var2.a3(j6, false);
                    yg7Var2.getNotificationCenter().k(110, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                yg7 yg7Var3 = (yg7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    yg7Var3.getNotificationCenter().k(2, 64);
                }
                yg7Var3.y5(0, j7, arrayList5);
                yg7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((oj7) this.d).getMessagesController().K4(null, (qtb) this.e, this.c, this.b);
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

    public h71(og0 og0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = og0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public h71(byte b, long j, zr7 zr7Var, Object obj, boolean z) {
        this.a = b;
        this.d = zr7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public h71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public h71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
