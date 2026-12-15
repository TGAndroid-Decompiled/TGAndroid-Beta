package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ifb implements RequestDelegate {
    public final byte a;
    public final egb b;

    public ifb(egb egbVar, byte b) {
        this.a = b;
        this.b = egbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final egb egbVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        egb egbVar2 = egbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = egbVar2.L;
                                int i = egbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    oj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    egbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    egbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    oj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    egbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < egbVar2.N) {
                                        z = false;
                                    }
                                    egbVar2.O = z;
                                } else {
                                    return;
                                }
                                uv7.f(i).k(200, new Object[0]);
                                egbVar2.P = false;
                                egbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = egbVar2.a;
                                ArrayList arrayList3 = egbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    oj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(oj7.l1(chat));
                                    }
                                }
                                egbVar2.U = false;
                                egbVar2.V = true;
                                uv7.f(i4).k(202, new Object[0]);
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
                        egb egbVar2 = egbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = egbVar2.L;
                                int i = egbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    oj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    egbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    egbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    oj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    egbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < egbVar2.N) {
                                        z = false;
                                    }
                                    egbVar2.O = z;
                                } else {
                                    return;
                                }
                                uv7.f(i).k(200, new Object[0]);
                                egbVar2.P = false;
                                egbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = egbVar2.a;
                                ArrayList arrayList3 = egbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    oj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(oj7.l1(chat));
                                    }
                                }
                                egbVar2.U = false;
                                egbVar2.V = true;
                                uv7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                egbVar.getClass();
                bm.f3(new hfb(egbVar, (byte) 1));
                return;
            case 3:
                egbVar.getClass();
                if (tL_error == null) {
                    bm.f3(new hfb(egbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    oj7.s1(egbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.f3(new hfb(egbVar, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new mza(egbVar, tLObject, tL_error, (byte) 19));
                return;
        }
    }
}
