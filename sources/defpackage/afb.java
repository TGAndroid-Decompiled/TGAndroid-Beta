package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class afb implements RequestDelegate {
    public final byte a;
    public final xfb b;

    public afb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xfb xfbVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        boolean z = true;
                        TLObject tLObject2 = tLObject;
                        xfb xfbVar2 = xfbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = xfbVar2.L;
                                int i = xfbVar2.a;
                                if (tLObject2 instanceof x9d) {
                                    x9d x9dVar = (x9d) tLObject2;
                                    mk7.w1(i).o4(x9dVar.users, false);
                                    mk7.w1(i).h4(x9dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<vkc> arrayList = x9dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        vkc vkcVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar.peer_id)));
                                    }
                                    xfbVar2.N = Math.max(hashSet.size(), x9dVar.count);
                                    xfbVar2.O = true;
                                } else if (tLObject2 instanceof y9d) {
                                    y9d y9dVar = (y9d) tLObject2;
                                    mk7.w1(i).o4(y9dVar.users, false);
                                    mk7.w1(i).h4(y9dVar.chats, false);
                                    ArrayList<vkc> arrayList2 = y9dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        vkc vkcVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar2.peer_id)));
                                    }
                                    xfbVar2.N = y9dVar.count;
                                    if (hashSet.size() < xfbVar2.N) {
                                        z = false;
                                    }
                                    xfbVar2.O = z;
                                } else {
                                    return;
                                }
                                ex7.f(i).k(200, new Object[0]);
                                xfbVar2.P = false;
                                xfbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = xfbVar2.a;
                                ArrayList arrayList3 = xfbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLObject());
                                if (tLObject2 instanceof pdd) {
                                    ArrayList<bxb> arrayList4 = ((pdd) tLObject2).chats;
                                    mk7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        bxb bxbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(mk7.o1(bxbVar));
                                    }
                                }
                                xfbVar2.U = false;
                                xfbVar2.V = true;
                                ex7.f(i4).k(202, new Object[0]);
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
                        xfb xfbVar2 = xfbVar;
                        switch (b2) {
                            case 0:
                                HashSet hashSet = xfbVar2.L;
                                int i = xfbVar2.a;
                                if (tLObject2 instanceof x9d) {
                                    x9d x9dVar = (x9d) tLObject2;
                                    mk7.w1(i).o4(x9dVar.users, false);
                                    mk7.w1(i).h4(x9dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<vkc> arrayList = x9dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        vkc vkcVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar.peer_id)));
                                    }
                                    xfbVar2.N = Math.max(hashSet.size(), x9dVar.count);
                                    xfbVar2.O = true;
                                } else if (tLObject2 instanceof y9d) {
                                    y9d y9dVar = (y9d) tLObject2;
                                    mk7.w1(i).o4(y9dVar.users, false);
                                    mk7.w1(i).h4(y9dVar.chats, false);
                                    ArrayList<vkc> arrayList2 = y9dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        vkc vkcVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar2.peer_id)));
                                    }
                                    xfbVar2.N = y9dVar.count;
                                    if (hashSet.size() < xfbVar2.N) {
                                        z = false;
                                    }
                                    xfbVar2.O = z;
                                } else {
                                    return;
                                }
                                ex7.f(i).k(200, new Object[0]);
                                xfbVar2.P = false;
                                xfbVar2.Q = System.currentTimeMillis();
                                return;
                            default:
                                int i4 = xfbVar2.a;
                                ArrayList arrayList3 = xfbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLObject());
                                if (tLObject2 instanceof pdd) {
                                    ArrayList<bxb> arrayList4 = ((pdd) tLObject2).chats;
                                    mk7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        bxb bxbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(mk7.o1(bxbVar));
                                    }
                                }
                                xfbVar2.U = false;
                                xfbVar2.V = true;
                                ex7.f(i4).k(202, new Object[0]);
                                return;
                        }
                    }
                });
                return;
            case 2:
                xfbVar.getClass();
                nm.h3(new zeb(xfbVar, (byte) 1));
                return;
            case 3:
                xfbVar.getClass();
                if (tL_error == null) {
                    nm.h3(new zeb(xfbVar, (byte) 1));
                    return;
                }
                return;
            case 4:
                y1d y1dVar = (y1d) tLObject;
                if (y1dVar != null) {
                    mk7.w1(xfbVar.a).c4(y1dVar.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                    nm.h3(new zeb(xfbVar, (byte) 0));
                    return;
                }
                return;
            default:
                nm.h3(new bfb(xfbVar, tLObject, tL_error, (byte) 0));
                return;
        }
    }
}
