package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c4b implements RequestDelegate {
    public final byte a;
    public final e4b b;

    public c4b(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final e4b e4bVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        e4b e4bVar2 = e4bVar;
                        switch (b2) {
                            case 0:
                                long j = e4bVar2.b;
                                int i = e4bVar2.a;
                                ArrayList arrayList = e4bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f4b f4bVar = new f4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f4bVar.c = true;
                                            f4bVar.d = i3;
                                            e4bVar2.h.put(Integer.valueOf(i3), f4bVar);
                                        }
                                    }
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(235, Long.valueOf(j), e4bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    e4bVar2.j();
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(235, Long.valueOf(j), e4bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e4bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e4bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                e4bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        e4b e4bVar2 = e4bVar;
                        switch (b2) {
                            case 0:
                                long j = e4bVar2.b;
                                int i = e4bVar2.a;
                                ArrayList arrayList = e4bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f4b f4bVar = new f4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f4bVar.c = true;
                                            f4bVar.d = i3;
                                            e4bVar2.h.put(Integer.valueOf(i3), f4bVar);
                                        }
                                    }
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(235, Long.valueOf(j), e4bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    e4bVar2.j();
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(235, Long.valueOf(j), e4bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e4bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e4bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                e4bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                e4bVar.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        e4b e4bVar2 = e4bVar;
                        switch (b2) {
                            case 0:
                                long j = e4bVar2.b;
                                int i = e4bVar2.a;
                                ArrayList arrayList = e4bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f4b f4bVar = new f4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f4bVar.c = true;
                                            f4bVar.d = i3;
                                            e4bVar2.h.put(Integer.valueOf(i3), f4bVar);
                                        }
                                    }
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(235, Long.valueOf(j), e4bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    e4bVar2.j();
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(235, Long.valueOf(j), e4bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e4bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e4bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                e4bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
