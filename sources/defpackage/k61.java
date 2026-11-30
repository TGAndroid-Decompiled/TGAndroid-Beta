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

    public k61(ot6 ot6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = ot6Var;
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
                ((a71) this.d).o0(this.c, this.b, (q61) this.e);
                return;
            case 1:
                h45 h45Var = (h45) this.d;
                long j = this.b;
                boolean z = this.c;
                ik3 ik3Var = (ik3) this.e;
                h45Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        h45Var.f = null;
                    } catch (Exception e) {
                        h45Var.m(e);
                        if (e instanceof f45) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (z35 z35Var : linkedHashMap.values()) {
                            z35Var.close();
                        }
                    }
                    try {
                        synchronized (h45.g) {
                            try {
                                h45Var.c(j);
                                g45 s = h45Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !h45.i(h45Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        h45Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, h45Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), h45Var.j(s, (String) entry.getKey(), (z35) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (h45.g) {
                                        h45Var.c(j);
                                        h45Var.w(s, linkedHashMap);
                                        h45Var.d(s);
                                    }
                                }
                                for (z35 z35Var2 : linkedHashMap.values()) {
                                    z35Var2.close();
                                }
                                h45Var.e(arrayList);
                                gl.d3(new jb7(h45Var, ik3Var, j, groupCallParticipant, (byte) 9));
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
                    for (z35 z35Var3 : linkedHashMap.values()) {
                        z35Var3.close();
                    }
                    h45Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                w96 w96Var = (w96) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (w96Var.x.d) {
                    m85 m85Var = w96Var.x.a;
                    int i = w96Var.a;
                    ha5 ha5Var = m85Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = ha5Var.u2;
                        if (peer != null) {
                            ha5Var.k3.a(ha5Var.n1.a, y57.B1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    dd2 dd2Var = ha5Var.T2;
                    if (dd2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) dd2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        ha5Var.k3.a(ha5Var.n1.a, y57.B1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ot6 ot6Var = (ot6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    ot6Var.q0[z3 ? 1 : 0] = j3;
                }
                ot6Var.x0[z3 ? 1 : 0] = false;
                ot6Var.N0(z3, false);
                return;
            case 4:
                ot6 ot6Var2 = (ot6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    ot6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    gl.d3(new cr6(ot6Var2, z4, currentTimeMillis, (byte) 1));
                    ot6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    ot6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                ce7 ce7Var = (ce7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    ce7Var.c4(arrayList3, false);
                    ed7 ed7Var = new ed7();
                    ed7Var.a = z5;
                    ed7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        ed7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!ce7Var.getUserConfig().p()) {
                        boolean z6 = g11.a;
                    }
                    ce7Var.O4.put(Long.valueOf(j5), ed7Var);
                    ce7Var.getNotificationCenter().k(204, Long.valueOf(j5));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    ce7Var.j4(arrayList4, false);
                    ed7 ed7Var2 = new ed7();
                    ed7Var2.a = z5;
                    ed7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        ed7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!ce7Var.getUserConfig().p()) {
                        boolean z7 = g11.a;
                    }
                    ce7Var.O4.put(Long.valueOf(j5), ed7Var2);
                    ce7Var.getNotificationCenter().k(204, Long.valueOf(j5));
                    return;
                } else {
                    return;
                }
            case 6:
                ce7 ce7Var2 = (ce7) this.d;
                long j6 = this.b;
                boolean z8 = this.c;
                ce7Var2.q1.k(j6, (ej6) this.e);
                if (z8) {
                    ce7Var2.r1.delete(j6);
                    ce7Var2.b3(j6, false);
                    ce7Var2.getNotificationCenter().k(110, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                ce7 ce7Var3 = (ce7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    ce7Var3.getNotificationCenter().k(2, 64);
                }
                ce7Var3.z5(0, j7, arrayList5);
                ce7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((rg7) this.d).getMessagesController().L4(null, (jqb) this.e, this.c, this.b);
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

    public k61(byte b, long j, ap7 ap7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ap7Var;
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
