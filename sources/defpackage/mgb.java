package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class mgb implements RequestDelegate {
    public final byte a;
    public final ogb b;

    public mgb(ogb ogbVar, byte b) {
        this.a = b;
        this.b = ogbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ogb ogbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ogb ogbVar2 = ogbVar;
                        switch (b2) {
                            case 0:
                                long j = ogbVar2.b;
                                int i = ogbVar2.a;
                                ArrayList arrayList = ogbVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    ogbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (ogbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            pgb pgbVar = new pgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            pgbVar.c = true;
                                            pgbVar.d = i3;
                                            ogbVar2.h.put(Integer.valueOf(i3), pgbVar);
                                        }
                                    }
                                    ogbVar2.d = true;
                                    ogbVar2.c = false;
                                    j38.f(i).k(238, Long.valueOf(j), ogbVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    ogbVar2.j();
                                    ogbVar2.d = true;
                                    ogbVar2.c = false;
                                    j38.f(i).k(238, Long.valueOf(j), ogbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = ogbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        ogbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = ogbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        ogbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                ogbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ogb ogbVar2 = ogbVar;
                        switch (b2) {
                            case 0:
                                long j = ogbVar2.b;
                                int i = ogbVar2.a;
                                ArrayList arrayList = ogbVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    ogbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (ogbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            pgb pgbVar = new pgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            pgbVar.c = true;
                                            pgbVar.d = i3;
                                            ogbVar2.h.put(Integer.valueOf(i3), pgbVar);
                                        }
                                    }
                                    ogbVar2.d = true;
                                    ogbVar2.c = false;
                                    j38.f(i).k(238, Long.valueOf(j), ogbVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    ogbVar2.j();
                                    ogbVar2.d = true;
                                    ogbVar2.c = false;
                                    j38.f(i).k(238, Long.valueOf(j), ogbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = ogbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        ogbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = ogbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        ogbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                ogbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                ogbVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        ogb ogbVar2 = ogbVar;
                        switch (b2) {
                            case 0:
                                long j = ogbVar2.b;
                                int i = ogbVar2.a;
                                ArrayList arrayList = ogbVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    ogbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (ogbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            pgb pgbVar = new pgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            pgbVar.c = true;
                                            pgbVar.d = i3;
                                            ogbVar2.h.put(Integer.valueOf(i3), pgbVar);
                                        }
                                    }
                                    ogbVar2.d = true;
                                    ogbVar2.c = false;
                                    j38.f(i).k(238, Long.valueOf(j), ogbVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    ogbVar2.j();
                                    ogbVar2.d = true;
                                    ogbVar2.c = false;
                                    j38.f(i).k(238, Long.valueOf(j), ogbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = ogbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        ogbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = ogbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        ogbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                ogbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
