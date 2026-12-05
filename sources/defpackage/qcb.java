package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qcb implements RequestDelegate {
    public final byte a;
    public final mdb b;

    public qcb(mdb mdbVar, byte b) {
        this.a = b;
        this.b = mdbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mdb mdbVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        mdb mdbVar2 = mdbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = mdbVar2.L;
                                int i = mdbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    kh7.s1(i).k4(tL_contacts_blocked.users, false);
                                    kh7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    mdbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    mdbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    kh7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    kh7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    mdbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < mdbVar2.N) {
                                        z = false;
                                    }
                                    mdbVar2.O = z;
                                } else {
                                    return;
                                }
                                rt7.f(i).k(200, new Object[0]);
                                mdbVar2.P = false;
                                mdbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = mdbVar2.a;
                                ArrayList arrayList3 = mdbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    kh7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(kh7.l1(chat));
                                    }
                                }
                                mdbVar2.U = false;
                                mdbVar2.V = true;
                                rt7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        mdb mdbVar2 = mdbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = mdbVar2.L;
                                int i = mdbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    kh7.s1(i).k4(tL_contacts_blocked.users, false);
                                    kh7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    mdbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    mdbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    kh7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    kh7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    mdbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < mdbVar2.N) {
                                        z = false;
                                    }
                                    mdbVar2.O = z;
                                } else {
                                    return;
                                }
                                rt7.f(i).k(200, new Object[0]);
                                mdbVar2.P = false;
                                mdbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = mdbVar2.a;
                                ArrayList arrayList3 = mdbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    kh7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(kh7.l1(chat));
                                    }
                                }
                                mdbVar2.U = false;
                                mdbVar2.V = true;
                                rt7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                mdbVar.getClass();
                pl.e3(new pcb(mdbVar, (byte) 1));
                return;
            case 3:
                mdbVar.getClass();
                if (tL_error == null) {
                    pl.e3(new pcb(mdbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    kh7.s1(mdbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    pl.e3(new pcb(mdbVar, (byte) 0));
                    return;
                }
                return;
            default:
                pl.e3(new mza(mdbVar, tLObject, tL_error, (byte) 16));
                return;
        }
    }
}
