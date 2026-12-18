package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class anb implements RequestDelegate {
    public final byte a;
    public final vnb b;

    public anb(vnb vnbVar, byte b) {
        this.a = b;
        this.b = vnbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vnb vnbVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        vnb vnbVar2 = vnbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = vnbVar2.L;
                                int i = vnbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ep7.s1(i).k4(tL_contacts_blocked.users, false);
                                    ep7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gl3.n(tL_peerBlocked.peer_id)));
                                    }
                                    vnbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    vnbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ep7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ep7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gl3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    vnbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < vnbVar2.N) {
                                        z = false;
                                    }
                                    vnbVar2.O = z;
                                } else {
                                    return;
                                }
                                v18.f(i).k(200, new Object[0]);
                                vnbVar2.P = false;
                                vnbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = vnbVar2.a;
                                ArrayList arrayList3 = vnbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ep7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ep7.l1(chat));
                                    }
                                }
                                vnbVar2.U = false;
                                vnbVar2.V = true;
                                v18.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        vnb vnbVar2 = vnbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = vnbVar2.L;
                                int i = vnbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ep7.s1(i).k4(tL_contacts_blocked.users, false);
                                    ep7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gl3.n(tL_peerBlocked.peer_id)));
                                    }
                                    vnbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    vnbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ep7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ep7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gl3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    vnbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < vnbVar2.N) {
                                        z = false;
                                    }
                                    vnbVar2.O = z;
                                } else {
                                    return;
                                }
                                v18.f(i).k(200, new Object[0]);
                                vnbVar2.P = false;
                                vnbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = vnbVar2.a;
                                ArrayList arrayList3 = vnbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ep7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ep7.l1(chat));
                                    }
                                }
                                vnbVar2.U = false;
                                vnbVar2.V = true;
                                v18.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                vnbVar.getClass();
                cm.f3(new zmb(vnbVar, (byte) 1));
                return;
            case 3:
                vnbVar.getClass();
                if (tL_error == null) {
                    cm.f3(new zmb(vnbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    ep7.s1(vnbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    cm.f3(new zmb(vnbVar, (byte) 0));
                    return;
                }
                return;
            default:
                cm.f3(new eza(vnbVar, tLObject, tL_error, (byte) 22));
                return;
        }
    }
}
