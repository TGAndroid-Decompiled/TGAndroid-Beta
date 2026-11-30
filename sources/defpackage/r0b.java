package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class r0b implements RequestDelegate {
    public final byte a;
    public final t0b b;

    public r0b(t0b t0bVar, byte b) {
        this.a = b;
        this.b = t0bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final t0b t0bVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        t0b t0bVar2 = t0bVar;
                        switch (b2) {
                            case 0:
                                long j = t0bVar2.b;
                                int i = t0bVar2.a;
                                ArrayList arrayList = t0bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t0bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v0b v0bVar = new v0b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v0bVar.c = true;
                                            v0bVar.d = i3;
                                            t0bVar2.h.put(Integer.valueOf(i3), v0bVar);
                                        }
                                    }
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(233, Long.valueOf(j), t0bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    t0bVar2.j();
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(233, Long.valueOf(j), t0bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t0bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t0bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t0bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t0bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                t0bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        t0b t0bVar2 = t0bVar;
                        switch (b2) {
                            case 0:
                                long j = t0bVar2.b;
                                int i = t0bVar2.a;
                                ArrayList arrayList = t0bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t0bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v0b v0bVar = new v0b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v0bVar.c = true;
                                            v0bVar.d = i3;
                                            t0bVar2.h.put(Integer.valueOf(i3), v0bVar);
                                        }
                                    }
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(233, Long.valueOf(j), t0bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    t0bVar2.j();
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(233, Long.valueOf(j), t0bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t0bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t0bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t0bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t0bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                t0bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                t0bVar.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        t0b t0bVar2 = t0bVar;
                        switch (b2) {
                            case 0:
                                long j = t0bVar2.b;
                                int i = t0bVar2.a;
                                ArrayList arrayList = t0bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t0bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v0b v0bVar = new v0b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v0bVar.c = true;
                                            v0bVar.d = i3;
                                            t0bVar2.h.put(Integer.valueOf(i3), v0bVar);
                                        }
                                    }
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(233, Long.valueOf(j), t0bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    t0bVar2.j();
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(233, Long.valueOf(j), t0bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t0bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t0bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t0bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t0bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                t0bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
