package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bfb implements RequestDelegate {
    public final byte a;
    public final yfb b;

    public bfb(yfb yfbVar, byte b) {
        this.a = b;
        this.b = yfbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yfb yfbVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        yfb yfbVar2 = yfbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = yfbVar2.L;
                                int i = yfbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ij7.s1(i).k4(tL_contacts_blocked.users, false);
                                    ij7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(ri3.n(tL_peerBlocked.peer_id)));
                                    }
                                    yfbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    yfbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ij7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ij7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(ri3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    yfbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < yfbVar2.N) {
                                        z = false;
                                    }
                                    yfbVar2.O = z;
                                } else {
                                    return;
                                }
                                ov7.f(i).k(200, new Object[0]);
                                yfbVar2.P = false;
                                yfbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = yfbVar2.a;
                                ArrayList arrayList3 = yfbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ij7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ij7.l1(chat));
                                    }
                                }
                                yfbVar2.U = false;
                                yfbVar2.V = true;
                                ov7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        yfb yfbVar2 = yfbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = yfbVar2.L;
                                int i = yfbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ij7.s1(i).k4(tL_contacts_blocked.users, false);
                                    ij7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(ri3.n(tL_peerBlocked.peer_id)));
                                    }
                                    yfbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    yfbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ij7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ij7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(ri3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    yfbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < yfbVar2.N) {
                                        z = false;
                                    }
                                    yfbVar2.O = z;
                                } else {
                                    return;
                                }
                                ov7.f(i).k(200, new Object[0]);
                                yfbVar2.P = false;
                                yfbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = yfbVar2.a;
                                ArrayList arrayList3 = yfbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ij7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ij7.l1(chat));
                                    }
                                }
                                yfbVar2.U = false;
                                yfbVar2.V = true;
                                ov7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                yfbVar.getClass();
                bm.f3(new afb(yfbVar, (byte) 1));
                return;
            case 3:
                yfbVar.getClass();
                if (tL_error == null) {
                    bm.f3(new afb(yfbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    ij7.s1(yfbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.f3(new afb(yfbVar, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new gza(yfbVar, tLObject, tL_error, (byte) 19));
                return;
        }
    }
}
