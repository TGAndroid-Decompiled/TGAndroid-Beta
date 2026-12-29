package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v6b implements RequestDelegate {
    public final byte a;
    public final x6b b;

    public v6b(x6b x6bVar, byte b) {
        this.a = b;
        this.b = x6bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final x6b x6bVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        x6b x6bVar2 = x6bVar;
                        switch (b2) {
                            case 0:
                                long j = x6bVar2.b;
                                int i = x6bVar2.a;
                                ArrayList arrayList = x6bVar2.e;
                                if (tLObject2 instanceof jid) {
                                    arrayList.clear();
                                    arrayList.addAll(((jid) tLObject2).collections);
                                    x6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        atc atcVar = (atc) obj;
                                        if (x6bVar2.e(atcVar.collection_id) == null) {
                                            y6b y6bVar = new y6b(i, j, false);
                                            int i3 = atcVar.collection_id;
                                            y6bVar.c = true;
                                            y6bVar.d = i3;
                                            x6bVar2.h.put(Integer.valueOf(i3), y6bVar);
                                        }
                                    }
                                    x6bVar2.d = true;
                                    x6bVar2.c = false;
                                    ex7.f(i).k(238, Long.valueOf(j), x6bVar2);
                                    return;
                                } else if (tLObject2 instanceof kid) {
                                    x6bVar2.j();
                                    x6bVar2.d = true;
                                    x6bVar2.c = false;
                                    ex7.f(i).k(238, Long.valueOf(j), x6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof atc) {
                                    atc atcVar2 = (atc) tLObject2;
                                    int f = x6bVar2.f(atcVar2.collection_id);
                                    if (f >= 0) {
                                        x6bVar2.e.set(f, atcVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof atc) {
                                    atc atcVar3 = (atc) tLObject2;
                                    int f2 = x6bVar2.f(atcVar3.collection_id);
                                    if (f2 >= 0) {
                                        x6bVar2.e.set(f2, atcVar3);
                                        return;
                                    }
                                    return;
                                }
                                x6bVar2.getClass();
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
                        TLObject tLObject2 = tLObject;
                        x6b x6bVar2 = x6bVar;
                        switch (b2) {
                            case 0:
                                long j = x6bVar2.b;
                                int i = x6bVar2.a;
                                ArrayList arrayList = x6bVar2.e;
                                if (tLObject2 instanceof jid) {
                                    arrayList.clear();
                                    arrayList.addAll(((jid) tLObject2).collections);
                                    x6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        atc atcVar = (atc) obj;
                                        if (x6bVar2.e(atcVar.collection_id) == null) {
                                            y6b y6bVar = new y6b(i, j, false);
                                            int i3 = atcVar.collection_id;
                                            y6bVar.c = true;
                                            y6bVar.d = i3;
                                            x6bVar2.h.put(Integer.valueOf(i3), y6bVar);
                                        }
                                    }
                                    x6bVar2.d = true;
                                    x6bVar2.c = false;
                                    ex7.f(i).k(238, Long.valueOf(j), x6bVar2);
                                    return;
                                } else if (tLObject2 instanceof kid) {
                                    x6bVar2.j();
                                    x6bVar2.d = true;
                                    x6bVar2.c = false;
                                    ex7.f(i).k(238, Long.valueOf(j), x6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof atc) {
                                    atc atcVar2 = (atc) tLObject2;
                                    int f = x6bVar2.f(atcVar2.collection_id);
                                    if (f >= 0) {
                                        x6bVar2.e.set(f, atcVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof atc) {
                                    atc atcVar3 = (atc) tLObject2;
                                    int f2 = x6bVar2.f(atcVar3.collection_id);
                                    if (f2 >= 0) {
                                        x6bVar2.e.set(f2, atcVar3);
                                        return;
                                    }
                                    return;
                                }
                                x6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                x6bVar.getClass();
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        x6b x6bVar2 = x6bVar;
                        switch (b2) {
                            case 0:
                                long j = x6bVar2.b;
                                int i = x6bVar2.a;
                                ArrayList arrayList = x6bVar2.e;
                                if (tLObject2 instanceof jid) {
                                    arrayList.clear();
                                    arrayList.addAll(((jid) tLObject2).collections);
                                    x6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        atc atcVar = (atc) obj;
                                        if (x6bVar2.e(atcVar.collection_id) == null) {
                                            y6b y6bVar = new y6b(i, j, false);
                                            int i3 = atcVar.collection_id;
                                            y6bVar.c = true;
                                            y6bVar.d = i3;
                                            x6bVar2.h.put(Integer.valueOf(i3), y6bVar);
                                        }
                                    }
                                    x6bVar2.d = true;
                                    x6bVar2.c = false;
                                    ex7.f(i).k(238, Long.valueOf(j), x6bVar2);
                                    return;
                                } else if (tLObject2 instanceof kid) {
                                    x6bVar2.j();
                                    x6bVar2.d = true;
                                    x6bVar2.c = false;
                                    ex7.f(i).k(238, Long.valueOf(j), x6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof atc) {
                                    atc atcVar2 = (atc) tLObject2;
                                    int f = x6bVar2.f(atcVar2.collection_id);
                                    if (f >= 0) {
                                        x6bVar2.e.set(f, atcVar2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof atc) {
                                    atc atcVar3 = (atc) tLObject2;
                                    int f2 = x6bVar2.f(atcVar3.collection_id);
                                    if (f2 >= 0) {
                                        x6bVar2.e.set(f2, atcVar3);
                                        return;
                                    }
                                    return;
                                }
                                x6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
