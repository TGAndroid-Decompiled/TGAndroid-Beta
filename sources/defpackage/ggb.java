package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class ggb implements RequestDelegate {
    public final byte a;
    public final igb b;

    public ggb(igb igbVar, byte b) {
        this.a = b;
        this.b = igbVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final igb igbVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        igb igbVar2 = igbVar;
                        switch (b2) {
                            case 0:
                                long j = igbVar2.b;
                                int i = igbVar2.a;
                                ArrayList arrayList = igbVar2.e;
                                if (tLObject2 instanceof ooc) {
                                    arrayList.clear();
                                    arrayList.addAll(((ooc) tLObject2).collections);
                                    igbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (igbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            jgb jgbVar = new jgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            jgbVar.c = true;
                                            jgbVar.d = i3;
                                            igbVar2.h.put(Integer.valueOf(i3), jgbVar);
                                        }
                                    }
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(238, Long.valueOf(j), igbVar2);
                                    return;
                                } else if (tLObject2 instanceof poc) {
                                    igbVar2.j();
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(238, Long.valueOf(j), igbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = igbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        igbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = igbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        igbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                igbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        igb igbVar2 = igbVar;
                        switch (b2) {
                            case 0:
                                long j = igbVar2.b;
                                int i = igbVar2.a;
                                ArrayList arrayList = igbVar2.e;
                                if (tLObject2 instanceof ooc) {
                                    arrayList.clear();
                                    arrayList.addAll(((ooc) tLObject2).collections);
                                    igbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (igbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            jgb jgbVar = new jgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            jgbVar.c = true;
                                            jgbVar.d = i3;
                                            igbVar2.h.put(Integer.valueOf(i3), jgbVar);
                                        }
                                    }
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(238, Long.valueOf(j), igbVar2);
                                    return;
                                } else if (tLObject2 instanceof poc) {
                                    igbVar2.j();
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(238, Long.valueOf(j), igbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = igbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        igbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = igbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        igbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                igbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                igbVar.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        igb igbVar2 = igbVar;
                        switch (b2) {
                            case 0:
                                long j = igbVar2.b;
                                int i = igbVar2.a;
                                ArrayList arrayList = igbVar2.e;
                                if (tLObject2 instanceof ooc) {
                                    arrayList.clear();
                                    arrayList.addAll(((ooc) tLObject2).collections);
                                    igbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (igbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            jgb jgbVar = new jgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            jgbVar.c = true;
                                            jgbVar.d = i3;
                                            igbVar2.h.put(Integer.valueOf(i3), jgbVar);
                                        }
                                    }
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(238, Long.valueOf(j), igbVar2);
                                    return;
                                } else if (tLObject2 instanceof poc) {
                                    igbVar2.j();
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(238, Long.valueOf(j), igbVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = igbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        igbVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = igbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        igbVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                igbVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
