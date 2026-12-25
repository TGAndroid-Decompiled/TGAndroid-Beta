package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class nfb implements RequestDelegate {
    public final byte a;
    public final pfb b;

    public nfb(pfb pfbVar, byte b) {
        this.a = b;
        this.b = pfbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pfb pfbVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pfb pfbVar2 = pfbVar;
                        switch (b2) {
                            case 0:
                                long j = pfbVar2.b;
                                int i = pfbVar2.a;
                                ArrayList arrayList = pfbVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    pfbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (pfbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            qfb qfbVar = new qfb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            qfbVar.c = true;
                                            qfbVar.d = i3;
                                            pfbVar2.h.put(Integer.valueOf(i3), qfbVar);
                                        }
                                    }
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(238, Long.valueOf(j), pfbVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    pfbVar2.j();
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(238, Long.valueOf(j), pfbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = pfbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        pfbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = pfbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        pfbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                pfbVar2.getClass();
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
                        pfb pfbVar2 = pfbVar;
                        switch (b2) {
                            case 0:
                                long j = pfbVar2.b;
                                int i = pfbVar2.a;
                                ArrayList arrayList = pfbVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    pfbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (pfbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            qfb qfbVar = new qfb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            qfbVar.c = true;
                                            qfbVar.d = i3;
                                            pfbVar2.h.put(Integer.valueOf(i3), qfbVar);
                                        }
                                    }
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(238, Long.valueOf(j), pfbVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    pfbVar2.j();
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(238, Long.valueOf(j), pfbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = pfbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        pfbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = pfbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        pfbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                pfbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                pfbVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pfb pfbVar2 = pfbVar;
                        switch (b2) {
                            case 0:
                                long j = pfbVar2.b;
                                int i = pfbVar2.a;
                                ArrayList arrayList = pfbVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    pfbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (pfbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            qfb qfbVar = new qfb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            qfbVar.c = true;
                                            qfbVar.d = i3;
                                            pfbVar2.h.put(Integer.valueOf(i3), qfbVar);
                                        }
                                    }
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(238, Long.valueOf(j), pfbVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    pfbVar2.j();
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(238, Long.valueOf(j), pfbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = pfbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        pfbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = pfbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        pfbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                pfbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
