package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class u6b implements RequestDelegate {
    public final byte a;
    public final w6b b;

    public u6b(w6b w6bVar, byte b) {
        this.a = b;
        this.b = w6bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w6b w6bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        w6b w6bVar2 = w6bVar;
                        switch (b2) {
                            case 0:
                                long j = w6bVar2.b;
                                int i = w6bVar2.a;
                                ArrayList arrayList = w6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    w6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (w6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            x6b x6bVar = new x6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            x6bVar.c = true;
                                            x6bVar.d = i3;
                                            w6bVar2.h.put(Integer.valueOf(i3), x6bVar);
                                        }
                                    }
                                    w6bVar2.d = true;
                                    w6bVar2.c = false;
                                    uv7.f(i).k(235, Long.valueOf(j), w6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    w6bVar2.j();
                                    w6bVar2.d = true;
                                    w6bVar2.c = false;
                                    uv7.f(i).k(235, Long.valueOf(j), w6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = w6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        w6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = w6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        w6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                w6bVar2.getClass();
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
                        w6b w6bVar2 = w6bVar;
                        switch (b2) {
                            case 0:
                                long j = w6bVar2.b;
                                int i = w6bVar2.a;
                                ArrayList arrayList = w6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    w6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (w6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            x6b x6bVar = new x6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            x6bVar.c = true;
                                            x6bVar.d = i3;
                                            w6bVar2.h.put(Integer.valueOf(i3), x6bVar);
                                        }
                                    }
                                    w6bVar2.d = true;
                                    w6bVar2.c = false;
                                    uv7.f(i).k(235, Long.valueOf(j), w6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    w6bVar2.j();
                                    w6bVar2.d = true;
                                    w6bVar2.c = false;
                                    uv7.f(i).k(235, Long.valueOf(j), w6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = w6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        w6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = w6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        w6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                w6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                w6bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        w6b w6bVar2 = w6bVar;
                        switch (b2) {
                            case 0:
                                long j = w6bVar2.b;
                                int i = w6bVar2.a;
                                ArrayList arrayList = w6bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    w6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (w6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            x6b x6bVar = new x6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            x6bVar.c = true;
                                            x6bVar.d = i3;
                                            w6bVar2.h.put(Integer.valueOf(i3), x6bVar);
                                        }
                                    }
                                    w6bVar2.d = true;
                                    w6bVar2.c = false;
                                    uv7.f(i).k(235, Long.valueOf(j), w6bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    w6bVar2.j();
                                    w6bVar2.d = true;
                                    w6bVar2.c = false;
                                    uv7.f(i).k(235, Long.valueOf(j), w6bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = w6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        w6bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = w6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        w6bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                w6bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
