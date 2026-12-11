package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c5b implements RequestDelegate {
    public final byte a;
    public final e5b b;

    public c5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final e5b e5bVar = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        e5b e5bVar2 = e5bVar;
                        switch (b2) {
                            case 0:
                                long j = e5bVar2.b;
                                int i = e5bVar2.a;
                                ArrayList arrayList = e5bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f5b f5bVar = new f5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f5bVar.c = true;
                                            f5bVar.d = i3;
                                            e5bVar2.h.put(Integer.valueOf(i3), f5bVar);
                                        }
                                    }
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    ru7.f(i).k(235, Long.valueOf(j), e5bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    e5bVar2.j();
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    ru7.f(i).k(235, Long.valueOf(j), e5bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e5bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e5bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                e5bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        e5b e5bVar2 = e5bVar;
                        switch (b2) {
                            case 0:
                                long j = e5bVar2.b;
                                int i = e5bVar2.a;
                                ArrayList arrayList = e5bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f5b f5bVar = new f5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f5bVar.c = true;
                                            f5bVar.d = i3;
                                            e5bVar2.h.put(Integer.valueOf(i3), f5bVar);
                                        }
                                    }
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    ru7.f(i).k(235, Long.valueOf(j), e5bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    e5bVar2.j();
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    ru7.f(i).k(235, Long.valueOf(j), e5bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e5bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e5bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                e5bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                e5bVar.getClass();
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        e5b e5bVar2 = e5bVar;
                        switch (b2) {
                            case 0:
                                long j = e5bVar2.b;
                                int i = e5bVar2.a;
                                ArrayList arrayList = e5bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f5b f5bVar = new f5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f5bVar.c = true;
                                            f5bVar.d = i3;
                                            e5bVar2.h.put(Integer.valueOf(i3), f5bVar);
                                        }
                                    }
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    ru7.f(i).k(235, Long.valueOf(j), e5bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    e5bVar2.j();
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    ru7.f(i).k(235, Long.valueOf(j), e5bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e5bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e5bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                e5bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
