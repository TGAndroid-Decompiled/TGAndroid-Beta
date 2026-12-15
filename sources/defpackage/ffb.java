package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ffb implements RequestDelegate {
    public final byte a;
    public final bgb b;

    public ffb(bgb bgbVar, byte b) {
        this.a = b;
        this.b = bgbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bgb bgbVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        bgb bgbVar2 = bgbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = bgbVar2.L;
                                int i = bgbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    lj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    lj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    bgbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    bgbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    lj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    lj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    bgbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < bgbVar2.N) {
                                        z = false;
                                    }
                                    bgbVar2.O = z;
                                } else {
                                    return;
                                }
                                rv7.f(i).k(200, new Object[0]);
                                bgbVar2.P = false;
                                bgbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = bgbVar2.a;
                                ArrayList arrayList3 = bgbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    lj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(lj7.l1(chat));
                                    }
                                }
                                bgbVar2.U = false;
                                bgbVar2.V = true;
                                rv7.f(i4).k(202, new Object[0]);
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
                        bgb bgbVar2 = bgbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = bgbVar2.L;
                                int i = bgbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    lj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    lj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    bgbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    bgbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    lj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    lj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    bgbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < bgbVar2.N) {
                                        z = false;
                                    }
                                    bgbVar2.O = z;
                                } else {
                                    return;
                                }
                                rv7.f(i).k(200, new Object[0]);
                                bgbVar2.P = false;
                                bgbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = bgbVar2.a;
                                ArrayList arrayList3 = bgbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    lj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(lj7.l1(chat));
                                    }
                                }
                                bgbVar2.U = false;
                                bgbVar2.V = true;
                                rv7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                bgbVar.getClass();
                bm.f3(new efb(bgbVar, (byte) 1));
                return;
            case 3:
                bgbVar.getClass();
                if (tL_error == null) {
                    bm.f3(new efb(bgbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    lj7.s1(bgbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.f3(new efb(bgbVar, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new jza(bgbVar, tLObject, tL_error, (byte) 19));
                return;
        }
    }
}
