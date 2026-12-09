package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class g5b implements RequestDelegate {
    public final byte a;
    public final i5b b;

    public g5b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i5b i5bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        i5b i5bVar2 = i5bVar;
                        switch (b2) {
                            case 0:
                                long j = i5bVar2.b;
                                int i = i5bVar2.a;
                                ArrayList arrayList = i5bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    i5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (i5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            j5b j5bVar = new j5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            j5bVar.c = true;
                                            j5bVar.d = i3;
                                            i5bVar2.h.put(Integer.valueOf(i3), j5bVar);
                                        }
                                    }
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(235, Long.valueOf(j), i5bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    i5bVar2.j();
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(235, Long.valueOf(j), i5bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = i5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        i5bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = i5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        i5bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                i5bVar2.getClass();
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
                        i5b i5bVar2 = i5bVar;
                        switch (b2) {
                            case 0:
                                long j = i5bVar2.b;
                                int i = i5bVar2.a;
                                ArrayList arrayList = i5bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    i5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (i5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            j5b j5bVar = new j5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            j5bVar.c = true;
                                            j5bVar.d = i3;
                                            i5bVar2.h.put(Integer.valueOf(i3), j5bVar);
                                        }
                                    }
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(235, Long.valueOf(j), i5bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    i5bVar2.j();
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(235, Long.valueOf(j), i5bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = i5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        i5bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = i5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        i5bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                i5bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                i5bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        i5b i5bVar2 = i5bVar;
                        switch (b2) {
                            case 0:
                                long j = i5bVar2.b;
                                int i = i5bVar2.a;
                                ArrayList arrayList = i5bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    i5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (i5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            j5b j5bVar = new j5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            j5bVar.c = true;
                                            j5bVar.d = i3;
                                            i5bVar2.h.put(Integer.valueOf(i3), j5bVar);
                                        }
                                    }
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(235, Long.valueOf(j), i5bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    i5bVar2.j();
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(235, Long.valueOf(j), i5bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = i5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        i5bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = i5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        i5bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                i5bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
