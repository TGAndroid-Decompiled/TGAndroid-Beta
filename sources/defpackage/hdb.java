package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hdb implements RequestDelegate {
    public final byte a;
    public final deb b;

    public hdb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final deb debVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        deb debVar2 = debVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = debVar2.L;
                                int i = debVar2.a;
                                if (tLObject2 instanceof d7d) {
                                    d7d d7dVar = (d7d) tLObject2;
                                    gj7.w1(i).q4(d7dVar.users, false);
                                    gj7.w1(i).j4(d7dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<dic> arrayList = d7dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        dic dicVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar.peer_id)));
                                    }
                                    debVar2.N = Math.max(hashSet.size(), d7dVar.count);
                                    debVar2.O = true;
                                } else if (tLObject2 instanceof e7d) {
                                    e7d e7dVar = (e7d) tLObject2;
                                    gj7.w1(i).q4(e7dVar.users, false);
                                    gj7.w1(i).j4(e7dVar.chats, false);
                                    ArrayList<dic> arrayList2 = e7dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        dic dicVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar2.peer_id)));
                                    }
                                    debVar2.N = e7dVar.count;
                                    if (hashSet.size() < debVar2.N) {
                                        z = false;
                                    }
                                    debVar2.O = z;
                                } else {
                                    return;
                                }
                                yv7.f(i).k(200, new Object[0]);
                                debVar2.P = false;
                                debVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = debVar2.a;
                                ArrayList arrayList3 = debVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLObject());
                                if (tLObject2 instanceof vad) {
                                    ArrayList<tub> arrayList4 = ((vad) tLObject2).chats;
                                    gj7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        tub tubVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(gj7.o1(tubVar));
                                    }
                                }
                                debVar2.U = false;
                                debVar2.V = true;
                                yv7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        deb debVar2 = debVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = debVar2.L;
                                int i = debVar2.a;
                                if (tLObject2 instanceof d7d) {
                                    d7d d7dVar = (d7d) tLObject2;
                                    gj7.w1(i).q4(d7dVar.users, false);
                                    gj7.w1(i).j4(d7dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<dic> arrayList = d7dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        dic dicVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar.peer_id)));
                                    }
                                    debVar2.N = Math.max(hashSet.size(), d7dVar.count);
                                    debVar2.O = true;
                                } else if (tLObject2 instanceof e7d) {
                                    e7d e7dVar = (e7d) tLObject2;
                                    gj7.w1(i).q4(e7dVar.users, false);
                                    gj7.w1(i).j4(e7dVar.chats, false);
                                    ArrayList<dic> arrayList2 = e7dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        dic dicVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar2.peer_id)));
                                    }
                                    debVar2.N = e7dVar.count;
                                    if (hashSet.size() < debVar2.N) {
                                        z = false;
                                    }
                                    debVar2.O = z;
                                } else {
                                    return;
                                }
                                yv7.f(i).k(200, new Object[0]);
                                debVar2.P = false;
                                debVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = debVar2.a;
                                ArrayList arrayList3 = debVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLObject());
                                if (tLObject2 instanceof vad) {
                                    ArrayList<tub> arrayList4 = ((vad) tLObject2).chats;
                                    gj7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        tub tubVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(gj7.o1(tubVar));
                                    }
                                }
                                debVar2.U = false;
                                debVar2.V = true;
                                yv7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                debVar.getClass();
                nm.h3(new gdb(debVar, (byte) 1));
                return;
            case 3:
                debVar.getClass();
                if (tL_error == null) {
                    nm.h3(new gdb(debVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                ezc ezcVar = (ezc) tLObject;
                if (ezcVar != null) {
                    gj7.w1(debVar.a).e4(ezcVar.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                    nm.h3(new gdb(debVar, (byte) 0));
                    return;
                }
                return;
            default:
                nm.h3(new xna(debVar, tLObject, tL_error, (byte) 28));
                return;
        }
    }
}
