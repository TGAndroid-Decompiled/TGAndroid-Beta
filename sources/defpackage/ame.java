package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;
public final class ame implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ame(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        lyf lyfVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                nm.h3(new yma((bme) this.c, (gg2) this.d, this.b, mob.c(nm.p, 2131623998, nm.M(120.0f), nm.M(140.0f), -16777216, 1), (byte) 14));
                return;
            case 1:
                ((ine) this.c).b((short[]) this.d, this.b);
                return;
            case 2:
                ooe ooeVar = (ooe) this.c;
                int i = this.b;
                yv1 yv1Var = ((rm1) this.d).b;
                int i2 = yv1.Yd;
                yv1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                ooeVar.b(z);
                return;
            case 3:
                xa7 xa7Var = (xa7) this.c;
                hd2 hd2Var = (hd2) this.d;
                int i3 = this.b;
                HashMap hashMap = xxe.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(xxe.v(xa7Var)));
                }
                if (hd2Var != null) {
                    hd2Var.X(3);
                }
                yv7.f(i3).k(118, xa7Var);
                yv7.f(i3).k(122, new Object[0]);
                return;
            case 4:
                m6f m6fVar = (m6f) this.c;
                int i4 = this.b;
                m6fVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(m6fVar.a).cancelRequest(i4, true);
                return;
            case 5:
                int i5 = this.b;
                long j2 = ((qzc) this.d).id;
                String d = h7f.d(i5, (String) this.c);
                h7f.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                return;
            case 6:
                fy1 fy1Var = (fy1) this.c;
                String str = (String) this.d;
                int i6 = this.b;
                fy1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    tg4.g(e, true);
                    j = 0;
                }
                nm.h3(new xd7(fy1Var, i6, mediaMetadataRetriever, j));
                return;
            case 7:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod(), new lc((byte) 0), new oqf((rmf) this.c, (c) this.d, connectionsManager));
                return;
            case 8:
                Context context = (Context) this.c;
                int i7 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = (String) gj7.w1(i7).r4.W1.g;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = h50.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    e21.w(context, l.toString(), false);
                    return;
                }
                return;
            case 9:
                eof eofVar = (eof) this.c;
                int i8 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (eofVar.f0 == i8) {
                    eofVar.i(bitmapArr);
                    eofVar.a.run();
                    return;
                }
                return;
            case 10:
                int i9 = this.b;
                psf psfVar = (psf) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList = ((lqf) this.c).w;
                if (i10 < arrayList.size()) {
                    ((psf) arrayList.get(i10)).a.requestFocus();
                    return;
                } else {
                    nm.x1(psfVar);
                    return;
                }
            case 11:
                int i11 = this.b;
                psf psfVar2 = (psf) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList2 = ((jsf) this.c).d;
                if (i12 < arrayList2.size()) {
                    ((psf) arrayList2.get(i12)).a.requestFocus();
                    return;
                } else {
                    nm.x1(psfVar2);
                    return;
                }
            case 12:
                int i13 = this.b;
                String str4 = (String) this.c;
                d8f d8fVar = (d8f) this.d;
                ctf[] ctfVarArr = ctf.f;
                ctf ctfVar = ctfVarArr[i13];
                if (ctfVar == null) {
                    ctfVar = new ctf(i13);
                    ctfVarArr[i13] = ctfVar;
                }
                ctfVar.d(str4, true, null, null, d8fVar);
                return;
            case 13:
                ttf ttfVar = (ttf) this.c;
                int i14 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = ttfVar.e;
                WallpapersListActivity wallpapersListActivity = ttfVar.I;
                ArrayList arrayList3 = ttfVar.d;
                if (i14 == ttfVar.w) {
                    ttfVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        kad kadVar = (kad) tLObject;
                        ttfVar.r = kadVar.next_offset;
                        int size2 = kadVar.results.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            frb frbVar = kadVar.results.get(i15);
                            if ("photo".equals(frbVar.type) && !hashMap2.containsKey(frbVar.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = frbVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = og4.y(frbVar.photo.sizes, 320, false, null, false);
                                    if (y != null) {
                                        obj.E = y.w;
                                        obj.F = y.h;
                                        obj.L = y;
                                        obj.K = frbVar.photo;
                                        obj.G = y.size;
                                        obj.M = y2;
                                        obj.B = frbVar.id;
                                        obj.H = false;
                                        arrayList3.add(obj);
                                        hashMap2.put(obj.B, obj);
                                    }
                                } else if (frbVar.content != null) {
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < frbVar.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = frbVar.content.attributes.get(i16);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i16++;
                                            }
                                        }
                                    }
                                    f2d f2dVar = frbVar.thumb;
                                    if (f2dVar != null) {
                                        obj.D = f2dVar.url;
                                    } else {
                                        obj.D = null;
                                    }
                                    f2d f2dVar2 = frbVar.content;
                                    obj.C = f2dVar2.url;
                                    obj.G = f2dVar2.size;
                                    obj.B = frbVar.id;
                                    obj.H = false;
                                    arrayList3.add(obj);
                                    hashMap2.put(obj.B, obj);
                                }
                            }
                        }
                        ttfVar.f = (size == arrayList3.size() || ttfVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i17 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i17 != 0) {
                            ttfVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i18 = this.b;
                String str5 = (String) this.d;
                if (!zVar.A && (lyfVar = zVar.R) != null) {
                    if (i18 == 13) {
                        if (lyfVar.d != null && !TextUtils.isEmpty(str5)) {
                            nm.g(str5);
                            if (nm.H3()) {
                                eVar = LaunchActivity.T();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str5.length() > 80) {
                                    str5 = str5.substring(0, 80).concat("…");
                                }
                                u41.b0(eVar).Q(2131623994, 36, ki6.a0(null, null, 2131742212, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (lyfVar.z != equals) {
                        lyfVar.z = equals;
                        byf byfVar = lyfVar.d;
                        if (byfVar != null) {
                            byfVar.getClass();
                            fyf.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ame(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ame(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
