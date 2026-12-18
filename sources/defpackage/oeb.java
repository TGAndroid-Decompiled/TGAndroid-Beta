package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class oeb implements RequestDelegate {
    public final byte a;
    public final qeb b;

    public oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qeb qebVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qeb qebVar2 = qebVar;
                        switch (b2) {
                            case 0:
                                long j = qebVar2.b;
                                int i = qebVar2.a;
                                ArrayList arrayList = qebVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    qebVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (qebVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            reb rebVar = new reb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            rebVar.c = true;
                                            rebVar.d = i3;
                                            qebVar2.h.put(Integer.valueOf(i3), rebVar);
                                        }
                                    }
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(235, Long.valueOf(j), qebVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    qebVar2.j();
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(235, Long.valueOf(j), qebVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = qebVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        qebVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = qebVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        qebVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                qebVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            case 1:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qeb qebVar2 = qebVar;
                        switch (b2) {
                            case 0:
                                long j = qebVar2.b;
                                int i = qebVar2.a;
                                ArrayList arrayList = qebVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    qebVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (qebVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            reb rebVar = new reb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            rebVar.c = true;
                                            rebVar.d = i3;
                                            qebVar2.h.put(Integer.valueOf(i3), rebVar);
                                        }
                                    }
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(235, Long.valueOf(j), qebVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    qebVar2.j();
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(235, Long.valueOf(j), qebVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = qebVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        qebVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = qebVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        qebVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                qebVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                qebVar.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        qeb qebVar2 = qebVar;
                        switch (b2) {
                            case 0:
                                long j = qebVar2.b;
                                int i = qebVar2.a;
                                ArrayList arrayList = qebVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    qebVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (qebVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            reb rebVar = new reb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            rebVar.c = true;
                                            rebVar.d = i3;
                                            qebVar2.h.put(Integer.valueOf(i3), rebVar);
                                        }
                                    }
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(235, Long.valueOf(j), qebVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    qebVar2.j();
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(235, Long.valueOf(j), qebVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = qebVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        qebVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = qebVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        qebVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                qebVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
