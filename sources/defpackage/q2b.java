package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class q2b implements RequestDelegate {
    public final byte a;
    public final s2b b;

    public q2b(s2b s2bVar, byte b) {
        this.a = b;
        this.b = s2bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final s2b s2bVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        s2b s2bVar2 = s2bVar;
                        switch (b2) {
                            case 0:
                                long j = s2bVar2.b;
                                int i = s2bVar2.a;
                                ArrayList arrayList = s2bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    s2bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (s2bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            t2b t2bVar = new t2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            t2bVar.c = true;
                                            t2bVar.d = i3;
                                            s2bVar2.h.put(Integer.valueOf(i3), t2bVar);
                                        }
                                    }
                                    s2bVar2.d = true;
                                    s2bVar2.c = false;
                                    es7.f(i).k(233, Long.valueOf(j), s2bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    s2bVar2.j();
                                    s2bVar2.d = true;
                                    s2bVar2.c = false;
                                    es7.f(i).k(233, Long.valueOf(j), s2bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = s2bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        s2bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = s2bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        s2bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                s2bVar2.getClass();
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
                        s2b s2bVar2 = s2bVar;
                        switch (b2) {
                            case 0:
                                long j = s2bVar2.b;
                                int i = s2bVar2.a;
                                ArrayList arrayList = s2bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    s2bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (s2bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            t2b t2bVar = new t2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            t2bVar.c = true;
                                            t2bVar.d = i3;
                                            s2bVar2.h.put(Integer.valueOf(i3), t2bVar);
                                        }
                                    }
                                    s2bVar2.d = true;
                                    s2bVar2.c = false;
                                    es7.f(i).k(233, Long.valueOf(j), s2bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    s2bVar2.j();
                                    s2bVar2.d = true;
                                    s2bVar2.c = false;
                                    es7.f(i).k(233, Long.valueOf(j), s2bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = s2bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        s2bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = s2bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        s2bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                s2bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                s2bVar.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        s2b s2bVar2 = s2bVar;
                        switch (b2) {
                            case 0:
                                long j = s2bVar2.b;
                                int i = s2bVar2.a;
                                ArrayList arrayList = s2bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    s2bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (s2bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            t2b t2bVar = new t2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            t2bVar.c = true;
                                            t2bVar.d = i3;
                                            s2bVar2.h.put(Integer.valueOf(i3), t2bVar);
                                        }
                                    }
                                    s2bVar2.d = true;
                                    s2bVar2.c = false;
                                    es7.f(i).k(233, Long.valueOf(j), s2bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    s2bVar2.j();
                                    s2bVar2.d = true;
                                    s2bVar2.c = false;
                                    es7.f(i).k(233, Long.valueOf(j), s2bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = s2bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        s2bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = s2bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        s2bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                s2bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
