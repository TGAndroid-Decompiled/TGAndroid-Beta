package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class v1b implements RequestDelegate {
    public final byte a;
    public final x1b b;

    public v1b(x1b x1bVar, byte b) {
        this.a = b;
        this.b = x1bVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final x1b x1bVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        x1b x1bVar2 = x1bVar;
                        switch (b2) {
                            case 0:
                                long j = x1bVar2.b;
                                int i = x1bVar2.a;
                                ArrayList arrayList = x1bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    x1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (x1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            z1b z1bVar = new z1b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            z1bVar.c = true;
                                            z1bVar.d = i3;
                                            x1bVar2.h.put(Integer.valueOf(i3), z1bVar);
                                        }
                                    }
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(233, Long.valueOf(j), x1bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    x1bVar2.j();
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(233, Long.valueOf(j), x1bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = x1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        x1bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = x1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        x1bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                x1bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        x1b x1bVar2 = x1bVar;
                        switch (b2) {
                            case 0:
                                long j = x1bVar2.b;
                                int i = x1bVar2.a;
                                ArrayList arrayList = x1bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    x1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (x1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            z1b z1bVar = new z1b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            z1bVar.c = true;
                                            z1bVar.d = i3;
                                            x1bVar2.h.put(Integer.valueOf(i3), z1bVar);
                                        }
                                    }
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(233, Long.valueOf(j), x1bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    x1bVar2.j();
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(233, Long.valueOf(j), x1bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = x1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        x1bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = x1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        x1bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                x1bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                x1bVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        x1b x1bVar2 = x1bVar;
                        switch (b2) {
                            case 0:
                                long j = x1bVar2.b;
                                int i = x1bVar2.a;
                                ArrayList arrayList = x1bVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    x1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (x1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            z1b z1bVar = new z1b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            z1bVar.c = true;
                                            z1bVar.d = i3;
                                            x1bVar2.h.put(Integer.valueOf(i3), z1bVar);
                                        }
                                    }
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(233, Long.valueOf(j), x1bVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    x1bVar2.j();
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(233, Long.valueOf(j), x1bVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = x1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        x1bVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = x1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        x1bVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                x1bVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
