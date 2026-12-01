package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class v61 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public v61(ov6 ov6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = ov6Var;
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
                ((l71) this.d).p0(this.c, this.b, (b71) this.e);
                return;
            case 1:
                j65 j65Var = (j65) this.d;
                long j = this.b;
                boolean z = this.c;
                dl3 dl3Var = (dl3) this.e;
                j65Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        j65Var.f = null;
                    } catch (Exception e) {
                        j65Var.m(e);
                        if (e instanceof h65) {
                            str = e.getMessage();
                        } else {
                            str = "STORAGE_BROKEN";
                        }
                        groupCallParticipant = str;
                        for (s55 s55Var : linkedHashMap.values()) {
                            s55Var.close();
                        }
                    }
                    try {
                        synchronized (j65.g) {
                            try {
                                j65Var.c(j);
                                i65 s = j65Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !j65.i(j65Var.a)) {
                                        throw new Exception("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        j65Var.b(j, false);
                                        for (String str2 : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str2, j65Var.h(s, str2, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), j65Var.j(s, (String) entry.getKey(), (s55) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (j65.g) {
                                        j65Var.c(j);
                                        j65Var.w(s, linkedHashMap);
                                        j65Var.d(s);
                                    }
                                }
                                for (s55 s55Var2 : linkedHashMap.values()) {
                                    s55Var2.close();
                                }
                                j65Var.e(arrayList);
                                gl.d3(new md7(j65Var, dl3Var, j, groupCallParticipant, (byte) 9));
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
                    for (s55 s55Var3 : linkedHashMap.values()) {
                        s55Var3.close();
                    }
                    j65Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                xb6 xb6Var = (xb6) this.d;
                long j2 = this.b;
                String str3 = (String) this.e;
                boolean z2 = this.c;
                if (xb6Var.x.d) {
                    oa5 oa5Var = xb6Var.x.a;
                    int i = xb6Var.a;
                    jc5 jc5Var = oa5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = jc5Var.q2;
                        if (peer != null) {
                            jc5Var.g3.a(jc5Var.j1.a, a87.B1(peer), j2, str3, z2);
                            return;
                        }
                        return;
                    }
                    yd2 yd2Var = jc5Var.P2;
                    if (yd2Var != null) {
                        groupCallParticipant = (TLRPC.GroupCallParticipant) yd2Var.p.get(i);
                    }
                    if (groupCallParticipant != null) {
                        jc5Var.g3.a(jc5Var.j1.a, a87.B1(groupCallParticipant.peer), j2, str3, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ov6 ov6Var = (ov6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    ov6Var.q0[z3 ? 1 : 0] = j3;
                }
                ov6Var.x0[z3 ? 1 : 0] = false;
                ov6Var.N0(z3, false);
                return;
            case 4:
                ov6 ov6Var2 = (ov6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    ov6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else if (tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified) {
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    gl.d3(new dt6(ov6Var2, z4, currentTimeMillis, (byte) 1));
                    ov6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                } else {
                    ov6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                    return;
                }
            case 5:
                fg7 fg7Var = (fg7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    fg7Var.c4(arrayList3, false);
                    hf7 hf7Var = new hf7();
                    hf7Var.a = z5;
                    hf7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        hf7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!fg7Var.getUserConfig().p()) {
                        boolean z6 = r11.a;
                    }
                    fg7Var.O4.put(Long.valueOf(j5), hf7Var);
                    fg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    fg7Var.j4(arrayList4, false);
                    hf7 hf7Var2 = new hf7();
                    hf7Var2.a = z5;
                    hf7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        hf7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!fg7Var.getUserConfig().p()) {
                        boolean z7 = r11.a;
                    }
                    fg7Var.O4.put(Long.valueOf(j5), hf7Var2);
                    fg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                } else {
                    return;
                }
            case 6:
                fg7 fg7Var2 = (fg7) this.d;
                long j6 = this.b;
                boolean z8 = this.c;
                fg7Var2.q1.k(j6, (gl6) this.e);
                if (z8) {
                    fg7Var2.r1.delete(j6);
                    fg7Var2.b3(j6, false);
                    fg7Var2.getNotificationCenter().k(110, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                fg7 fg7Var3 = (fg7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    fg7Var3.getNotificationCenter().k(2, 64);
                }
                fg7Var3.z5(0, j7, arrayList5);
                fg7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((vi7) this.d).getMessagesController().L4(null, (xsb) this.e, this.c, this.b);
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

    public v61(bg0 bg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = bg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public v61(byte b, long j, jr7 jr7Var, Object obj, boolean z) {
        this.a = b;
        this.d = jr7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public v61(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public v61(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
