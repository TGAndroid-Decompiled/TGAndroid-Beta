package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eab implements RequestDelegate {
    public final byte a;
    public final abb b;

    public eab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final abb abbVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        abb abbVar2 = abbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = abbVar2.L;
                                int i = abbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blocked.users, false);
                                    fg7.s1(i).c4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    abbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    abbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blockedSlice.users, false);
                                    fg7.s1(i).c4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    abbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < abbVar2.N) {
                                        z = false;
                                    }
                                    abbVar2.O = z;
                                } else {
                                    return;
                                }
                                kr7.f(i).k(198, new Object[0]);
                                abbVar2.P = false;
                                abbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = abbVar2.a;
                                ArrayList arrayList3 = abbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    fg7.s1(i4).c4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(fg7.l1(chat));
                                    }
                                }
                                abbVar2.U = false;
                                abbVar2.V = true;
                                kr7.f(i4).k(200, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        abb abbVar2 = abbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = abbVar2.L;
                                int i = abbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blocked.users, false);
                                    fg7.s1(i).c4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    abbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    abbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blockedSlice.users, false);
                                    fg7.s1(i).c4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    abbVar2.N = tL_contacts_blockedSlice.count;
                                    if (hashSet.size() < abbVar2.N) {
                                        z = false;
                                    }
                                    abbVar2.O = z;
                                } else {
                                    return;
                                }
                                kr7.f(i).k(198, new Object[0]);
                                abbVar2.P = false;
                                abbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = abbVar2.a;
                                ArrayList arrayList3 = abbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    fg7.s1(i4).c4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(fg7.l1(chat));
                                    }
                                }
                                abbVar2.U = false;
                                abbVar2.V = true;
                                kr7.f(i4).k(200, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                abbVar.getClass();
                gl.d3(new dab(abbVar, (byte) 1));
                return;
            case 3:
                abbVar.getClass();
                if (tL_error == null) {
                    gl.d3(new dab(abbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    fg7.s1(abbVar.a).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    gl.d3(new dab(abbVar, (byte) 0));
                    return;
                }
                return;
            default:
                gl.d3(new mxa(abbVar, tLObject, tL_error, (byte) 13));
                return;
        }
    }
}
