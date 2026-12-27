package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qob implements RequestDelegate {
    public final byte a;
    public final npb b;

    public qob(npb npbVar, byte b) {
        this.a = b;
        this.b = npbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final npb npbVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        npb npbVar2 = npbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = npbVar2.L;
                                int i = npbVar2.a;
                                if (tLObject2 instanceof bjc) {
                                    bjc bjcVar = (bjc) tLObject2;
                                    kq7.w1(i).q4(bjcVar.users, false);
                                    kq7.w1(i).j4(bjcVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<t6c> arrayList = bjcVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        t6c t6cVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar.peer_id)));
                                    }
                                    npbVar2.N = Math.max(hashSet.size(), bjcVar.count);
                                    npbVar2.O = true;
                                } else if (tLObject2 instanceof cjc) {
                                    cjc cjcVar = (cjc) tLObject2;
                                    kq7.w1(i).q4(cjcVar.users, false);
                                    kq7.w1(i).j4(cjcVar.chats, false);
                                    ArrayList<t6c> arrayList2 = cjcVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        t6c t6cVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar2.peer_id)));
                                    }
                                    npbVar2.N = cjcVar.count;
                                    if (hashSet.size() < npbVar2.N) {
                                        z = false;
                                    }
                                    npbVar2.O = z;
                                } else {
                                    return;
                                }
                                e38.f(i).k(200, new Object[0]);
                                npbVar2.P = false;
                                npbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = npbVar2.a;
                                ArrayList arrayList3 = npbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof hlc) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((hlc) tLObject2).chats;
                                    kq7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(kq7.p1(chat));
                                    }
                                }
                                npbVar2.U = false;
                                npbVar2.V = true;
                                e38.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        npb npbVar2 = npbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = npbVar2.L;
                                int i = npbVar2.a;
                                if (tLObject2 instanceof bjc) {
                                    bjc bjcVar = (bjc) tLObject2;
                                    kq7.w1(i).q4(bjcVar.users, false);
                                    kq7.w1(i).j4(bjcVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<t6c> arrayList = bjcVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        t6c t6cVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar.peer_id)));
                                    }
                                    npbVar2.N = Math.max(hashSet.size(), bjcVar.count);
                                    npbVar2.O = true;
                                } else if (tLObject2 instanceof cjc) {
                                    cjc cjcVar = (cjc) tLObject2;
                                    kq7.w1(i).q4(cjcVar.users, false);
                                    kq7.w1(i).j4(cjcVar.chats, false);
                                    ArrayList<t6c> arrayList2 = cjcVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        t6c t6cVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar2.peer_id)));
                                    }
                                    npbVar2.N = cjcVar.count;
                                    if (hashSet.size() < npbVar2.N) {
                                        z = false;
                                    }
                                    npbVar2.O = z;
                                } else {
                                    return;
                                }
                                e38.f(i).k(200, new Object[0]);
                                npbVar2.P = false;
                                npbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = npbVar2.a;
                                ArrayList arrayList3 = npbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof hlc) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((hlc) tLObject2).chats;
                                    kq7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(kq7.p1(chat));
                                    }
                                }
                                npbVar2.U = false;
                                npbVar2.V = true;
                                e38.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                npbVar.getClass();
                an.h3(new pob(npbVar, (byte) 1));
                return;
            case 3:
                npbVar.getClass();
                if (tL_error == null) {
                    an.h3(new pob(npbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    kq7.w1(npbVar.a).e4(updates.updates, updates.users, updates.chats, false, updates.date);
                    an.h3(new pob(npbVar, (byte) 0));
                    return;
                }
                return;
            default:
                an.h3(new kta(npbVar, tLObject, tL_error, (byte) 29));
                return;
        }
    }
}
