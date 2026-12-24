package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class chb implements RequestDelegate {
    public final byte a;
    public final yhb b;

    public chb(yhb yhbVar, byte b) {
        this.a = b;
        this.b = yhbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yhb yhbVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        yhb yhbVar2 = yhbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = yhbVar2.L;
                                int i = yhbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    pk7.u1(i).m4(tL_contacts_blocked.users, false);
                                    pk7.u1(i).f4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(qi3.n(tL_peerBlocked.peer_id)));
                                    }
                                    yhbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    yhbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    pk7.u1(i).m4(tL_contacts_blockedSlice.users, false);
                                    pk7.u1(i).f4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(qi3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    yhbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < yhbVar2.N) {
                                        z = false;
                                    }
                                    yhbVar2.O = z;
                                } else {
                                    return;
                                }
                                xw7.f(i).k(200, new Object[0]);
                                yhbVar2.P = false;
                                yhbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = yhbVar2.a;
                                ArrayList arrayList3 = yhbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    pk7.u1(i4).f4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(pk7.n1(chat));
                                    }
                                }
                                yhbVar2.U = false;
                                yhbVar2.V = true;
                                xw7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        yhb yhbVar2 = yhbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = yhbVar2.L;
                                int i = yhbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    pk7.u1(i).m4(tL_contacts_blocked.users, false);
                                    pk7.u1(i).f4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(qi3.n(tL_peerBlocked.peer_id)));
                                    }
                                    yhbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    yhbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    pk7.u1(i).m4(tL_contacts_blockedSlice.users, false);
                                    pk7.u1(i).f4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(qi3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    yhbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < yhbVar2.N) {
                                        z = false;
                                    }
                                    yhbVar2.O = z;
                                } else {
                                    return;
                                }
                                xw7.f(i).k(200, new Object[0]);
                                yhbVar2.P = false;
                                yhbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = yhbVar2.a;
                                ArrayList arrayList3 = yhbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    pk7.u1(i4).f4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(pk7.n1(chat));
                                    }
                                }
                                yhbVar2.U = false;
                                yhbVar2.V = true;
                                xw7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                yhbVar.getClass();
                bm.g3(new bhb(yhbVar, (byte) 1));
                return;
            case 3:
                yhbVar.getClass();
                if (tL_error == null) {
                    bm.g3(new bhb(yhbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    pk7.u1(yhbVar.a).a4(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.g3(new bhb(yhbVar, (byte) 0));
                    return;
                }
                return;
            default:
                bm.g3(new dra(yhbVar, tLObject, tL_error, (byte) 27));
                return;
        }
    }
}
