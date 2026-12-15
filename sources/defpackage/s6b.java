package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class s6b implements RequestDelegate {
    public final byte a;
    public final u6b b;

    public s6b(u6b u6bVar, byte b) {
        this.a = b;
        this.b = u6bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final u6b u6bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        u6b u6bVar2 = u6bVar;
                        switch (b2) {
                            case 0:
                                long j = u6bVar2.b;
                                int i = u6bVar2.a;
                                ArrayList arrayList = u6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    u6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (u6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v6b v6bVar = new v6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v6bVar.c = true;
                                            v6bVar.d = i3;
                                            u6bVar2.h.put(Integer.valueOf(i3), v6bVar);
                                        }
                                    }
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(235, Long.valueOf(j), u6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    u6bVar2.j();
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(235, Long.valueOf(j), u6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = u6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        u6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = u6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        u6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                u6bVar2.getClass();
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
                        TLObject tLObject2 = tLObject;
                        u6b u6bVar2 = u6bVar;
                        switch (b2) {
                            case 0:
                                long j = u6bVar2.b;
                                int i = u6bVar2.a;
                                ArrayList arrayList = u6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    u6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (u6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v6b v6bVar = new v6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v6bVar.c = true;
                                            v6bVar.d = i3;
                                            u6bVar2.h.put(Integer.valueOf(i3), v6bVar);
                                        }
                                    }
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(235, Long.valueOf(j), u6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    u6bVar2.j();
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(235, Long.valueOf(j), u6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = u6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        u6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = u6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        u6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                u6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                u6bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        u6b u6bVar2 = u6bVar;
                        switch (b2) {
                            case 0:
                                long j = u6bVar2.b;
                                int i = u6bVar2.a;
                                ArrayList arrayList = u6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    u6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (u6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v6b v6bVar = new v6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v6bVar.c = true;
                                            v6bVar.d = i3;
                                            u6bVar2.h.put(Integer.valueOf(i3), v6bVar);
                                        }
                                    }
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(235, Long.valueOf(j), u6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    u6bVar2.j();
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(235, Long.valueOf(j), u6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = u6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        u6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = u6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        u6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                u6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
