package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class r6b implements RequestDelegate {
    public final byte a;
    public final t6b b;

    public r6b(t6b t6bVar, byte b) {
        this.a = b;
        this.b = t6bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final t6b t6bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        t6b t6bVar2 = t6bVar;
                        switch (b2) {
                            case 0:
                                long j = t6bVar2.b;
                                int i = t6bVar2.a;
                                ArrayList arrayList = t6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            u6b u6bVar = new u6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            u6bVar.c = true;
                                            u6bVar.d = i3;
                                            t6bVar2.h.put(Integer.valueOf(i3), u6bVar);
                                        }
                                    }
                                    t6bVar2.d = true;
                                    t6bVar2.c = false;
                                    rv7.f(i).k(235, Long.valueOf(j), t6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    t6bVar2.j();
                                    t6bVar2.d = true;
                                    t6bVar2.c = false;
                                    rv7.f(i).k(235, Long.valueOf(j), t6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                t6bVar2.getClass();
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
                        t6b t6bVar2 = t6bVar;
                        switch (b2) {
                            case 0:
                                long j = t6bVar2.b;
                                int i = t6bVar2.a;
                                ArrayList arrayList = t6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            u6b u6bVar = new u6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            u6bVar.c = true;
                                            u6bVar.d = i3;
                                            t6bVar2.h.put(Integer.valueOf(i3), u6bVar);
                                        }
                                    }
                                    t6bVar2.d = true;
                                    t6bVar2.c = false;
                                    rv7.f(i).k(235, Long.valueOf(j), t6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    t6bVar2.j();
                                    t6bVar2.d = true;
                                    t6bVar2.c = false;
                                    rv7.f(i).k(235, Long.valueOf(j), t6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                t6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                t6bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        t6b t6bVar2 = t6bVar;
                        switch (b2) {
                            case 0:
                                long j = t6bVar2.b;
                                int i = t6bVar2.a;
                                ArrayList arrayList = t6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            u6b u6bVar = new u6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            u6bVar.c = true;
                                            u6bVar.d = i3;
                                            t6bVar2.h.put(Integer.valueOf(i3), u6bVar);
                                        }
                                    }
                                    t6bVar2.d = true;
                                    t6bVar2.c = false;
                                    rv7.f(i).k(235, Long.valueOf(j), t6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    t6bVar2.j();
                                    t6bVar2.d = true;
                                    t6bVar2.c = false;
                                    rv7.f(i).k(235, Long.valueOf(j), t6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                t6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
