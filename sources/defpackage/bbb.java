package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bbb implements RequestDelegate {
    public final byte a;
    public final xbb b;

    public bbb(xbb xbbVar, byte b) {
        this.a = b;
        this.b = xbbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xbb xbbVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        xbb xbbVar2 = xbbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = xbbVar2.L;
                                int i = xbbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    zg7.s1(i).i4(tL_contacts_blocked.users, false);
                                    zg7.s1(i).b4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    xbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    xbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    zg7.s1(i).i4(tL_contacts_blockedSlice.users, false);
                                    zg7.s1(i).b4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    xbbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < xbbVar2.N) {
                                        z = false;
                                    }
                                    xbbVar2.O = z;
                                } else {
                                    return;
                                }
                                es7.f(i).k(198, new Object[0]);
                                xbbVar2.P = false;
                                xbbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = xbbVar2.a;
                                ArrayList arrayList3 = xbbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    zg7.s1(i4).b4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(zg7.l1(chat));
                                    }
                                }
                                xbbVar2.U = false;
                                xbbVar2.V = true;
                                es7.f(i4).k(200, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        xbb xbbVar2 = xbbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = xbbVar2.L;
                                int i = xbbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    zg7.s1(i).i4(tL_contacts_blocked.users, false);
                                    zg7.s1(i).b4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    xbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    xbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    zg7.s1(i).i4(tL_contacts_blockedSlice.users, false);
                                    zg7.s1(i).b4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    xbbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < xbbVar2.N) {
                                        z = false;
                                    }
                                    xbbVar2.O = z;
                                } else {
                                    return;
                                }
                                es7.f(i).k(198, new Object[0]);
                                xbbVar2.P = false;
                                xbbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = xbbVar2.a;
                                ArrayList arrayList3 = xbbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    zg7.s1(i4).b4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(zg7.l1(chat));
                                    }
                                }
                                xbbVar2.U = false;
                                xbbVar2.V = true;
                                es7.f(i4).k(200, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                xbbVar.getClass();
                ol.d3(new abb(xbbVar, (byte) 1));
                return;
            case 3:
                xbbVar.getClass();
                if (tL_error == null) {
                    ol.d3(new abb(xbbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    zg7.s1(xbbVar.a).W3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ol.d3(new abb(xbbVar, (byte) 0));
                    return;
                }
                return;
            default:
                ol.d3(new jya(xbbVar, tLObject, tL_error, (byte) 14));
                return;
        }
    }
}
