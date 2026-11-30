package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kza implements RequestDelegate {
    public final byte a;
    public final mza b;

    public kza(mza mzaVar, byte b) {
        this.a = b;
        this.b = mzaVar;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mza mzaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        mza mzaVar2 = mzaVar;
                        switch (b2) {
                            case 0:
                                long j = mzaVar2.b;
                                int i = mzaVar2.a;
                                ArrayList arrayList = mzaVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    mzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (mzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            nza nzaVar = new nza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            nzaVar.c = true;
                                            nzaVar.d = i3;
                                            mzaVar2.h.put(Integer.valueOf(i3), nzaVar);
                                        }
                                    }
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(234, Long.valueOf(j), mzaVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    mzaVar2.j();
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(234, Long.valueOf(j), mzaVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = mzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        mzaVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = mzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        mzaVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                mzaVar2.getClass();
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
                        mza mzaVar2 = mzaVar;
                        switch (b2) {
                            case 0:
                                long j = mzaVar2.b;
                                int i = mzaVar2.a;
                                ArrayList arrayList = mzaVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    mzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (mzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            nza nzaVar = new nza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            nzaVar.c = true;
                                            nzaVar.d = i3;
                                            mzaVar2.h.put(Integer.valueOf(i3), nzaVar);
                                        }
                                    }
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(234, Long.valueOf(j), mzaVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    mzaVar2.j();
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(234, Long.valueOf(j), mzaVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = mzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        mzaVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = mzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        mzaVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                mzaVar2.getClass();
                                return;
                        }
                    }
                });
                return;
            default:
                mzaVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        mza mzaVar2 = mzaVar;
                        switch (b2) {
                            case 0:
                                long j = mzaVar2.b;
                                int i = mzaVar2.a;
                                ArrayList arrayList = mzaVar2.e;
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollections) {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    mzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (mzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            nza nzaVar = new nza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            nzaVar.c = true;
                                            nzaVar.d = i3;
                                            mzaVar2.h.put(Integer.valueOf(i3), nzaVar);
                                        }
                                    }
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(234, Long.valueOf(j), mzaVar2);
                                    return;
                                } else if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                    mzaVar2.j();
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(234, Long.valueOf(j), mzaVar2);
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = mzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        mzaVar2.e.set(f, tL_starGiftCollection2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = mzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        mzaVar2.e.set(f2, tL_starGiftCollection3);
                                        return;
                                    }
                                    return;
                                }
                                mzaVar2.getClass();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
