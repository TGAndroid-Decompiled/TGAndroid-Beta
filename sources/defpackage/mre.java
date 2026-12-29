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
public final class mre implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public mre(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        f2g f2gVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                pre preVar = (pre) this.c;
                int i = this.b;
                yv1 yv1Var = ((sm1) this.d).b;
                int i2 = yv1.Yd;
                yv1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                preVar.b(z);
                return;
            case 1:
                dc7 dc7Var = (dc7) this.c;
                id2 id2Var = (id2) this.d;
                int i3 = this.b;
                HashMap hashMap = a1f.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(a1f.v(dc7Var)));
                }
                if (id2Var != null) {
                    id2Var.W(3);
                }
                ex7.f(i3).k(118, dc7Var);
                ex7.f(i3).k(122, new Object[0]);
                return;
            case 2:
                int i4 = this.b;
                CharSequence charSequence = (CharSequence) this.d;
                h2f h2fVar = ((s1f) this.c).b;
                int i5 = h2fVar.R1;
                od6 od6Var = h2fVar.y1;
                if (i4 == i5 && h2fVar.isShowing()) {
                    od6Var.setText(charSequence);
                    od6Var.setMinHeight(h2fVar.Q1.getHeight());
                    h2fVar.S0();
                    return;
                }
                return;
            case 3:
                eaf eafVar = (eaf) this.c;
                int i6 = this.b;
                eafVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(eafVar.a).cancelRequest(i6, true);
                return;
            case 4:
                int i7 = this.b;
                long j2 = ((k2d) this.d).id;
                String d = zaf.d(i7, (String) this.c);
                zaf.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i7).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                return;
            case 5:
                gy1 gy1Var = (gy1) this.c;
                String str = (String) this.d;
                int i8 = this.b;
                gy1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    ug4.g(e, true);
                    j = 0;
                }
                nm.h3(new ef7(gy1Var, i8, mediaMetadataRetriever, j));
                return;
            case 6:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod(), new lc((byte) 0), new huf((lqf) this.c, (c) this.d, connectionsManager));
                return;
            case 7:
                Context context = (Context) this.c;
                int i9 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = (String) mk7.w1(i9).r4.Y1.g;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = h50.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    f21.w(context, l.toString(), false);
                    return;
                }
                return;
            case 8:
                yrf yrfVar = (yrf) this.c;
                int i10 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (yrfVar.f0 == i10) {
                    yrfVar.i(bitmapArr);
                    yrfVar.a.run();
                    return;
                }
                return;
            case 9:
                int i11 = this.b;
                jwf jwfVar = (jwf) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList = ((euf) this.c).w;
                if (i12 < arrayList.size()) {
                    ((jwf) arrayList.get(i12)).a.requestFocus();
                    return;
                } else {
                    nm.x1(jwfVar);
                    return;
                }
            case 10:
                int i13 = this.b;
                jwf jwfVar2 = (jwf) this.d;
                int i14 = i13 + 1;
                ArrayList arrayList2 = ((dwf) this.c).d;
                if (i14 < arrayList2.size()) {
                    ((jwf) arrayList2.get(i14)).a.requestFocus();
                    return;
                } else {
                    nm.x1(jwfVar2);
                    return;
                }
            case 11:
                int i15 = this.b;
                String str4 = (String) this.c;
                ubf ubfVar = (ubf) this.d;
                wwf[] wwfVarArr = wwf.f;
                wwf wwfVar = wwfVarArr[i15];
                if (wwfVar == null) {
                    wwfVar = new wwf(i15);
                    wwfVarArr[i15] = wwfVar;
                }
                wwfVar.d(str4, true, null, null, ubfVar);
                return;
            case 12:
                pxf pxfVar = (pxf) this.c;
                int i16 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = pxfVar.e;
                WallpapersListActivity wallpapersListActivity = pxfVar.I;
                ArrayList arrayList3 = pxfVar.d;
                if (i16 == pxfVar.w) {
                    pxfVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        edd eddVar = (edd) tLObject;
                        pxfVar.r = eddVar.next_offset;
                        int size2 = eddVar.results.size();
                        for (int i17 = 0; i17 < size2; i17++) {
                            ntb ntbVar = eddVar.results.get(i17);
                            if ("photo".equals(ntbVar.type) && !hashMap2.containsKey(ntbVar.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = ntbVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = pg4.y(photo.sizes, nm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = pg4.y(ntbVar.photo.sizes, 320, false, null, false);
                                    if (y != null) {
                                        obj.E = y.w;
                                        obj.F = y.h;
                                        obj.L = y;
                                        obj.K = ntbVar.photo;
                                        obj.G = y.size;
                                        obj.M = y2;
                                        obj.B = ntbVar.id;
                                        obj.H = false;
                                        arrayList3.add(obj);
                                        hashMap2.put(obj.B, obj);
                                    }
                                } else if (ntbVar.content != null) {
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < ntbVar.content.attributes.size()) {
                                            u0c u0cVar = ntbVar.content.attributes.get(i18);
                                            if (u0cVar instanceof z0c) {
                                                obj.E = u0cVar.w;
                                                obj.F = u0cVar.h;
                                            } else {
                                                i18++;
                                            }
                                        }
                                    }
                                    z4d z4dVar = ntbVar.thumb;
                                    if (z4dVar != null) {
                                        obj.D = z4dVar.url;
                                    } else {
                                        obj.D = null;
                                    }
                                    z4d z4dVar2 = ntbVar.content;
                                    obj.C = z4dVar2.url;
                                    obj.G = z4dVar2.size;
                                    obj.B = ntbVar.id;
                                    obj.H = false;
                                    arrayList3.add(obj);
                                    hashMap2.put(obj.B, obj);
                                }
                            }
                        }
                        pxfVar.f = (size == arrayList3.size() || pxfVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i19 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i19 != 0) {
                            pxfVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
                        }
                        wallpapersListActivity.L.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.R)) - ceil);
                    }
                    wallpapersListActivity.O.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i20 = this.b;
                String str5 = (String) this.d;
                if (!zVar.A && (f2gVar = zVar.R) != null) {
                    if (i20 == 13) {
                        if (f2gVar.d != null && !TextUtils.isEmpty(str5)) {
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
                                v41.b0(eVar).Q(2131623994, 36, fj6.a0(null, null, 2131742177, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (f2gVar.z != equals) {
                        f2gVar.z = equals;
                        v1g v1gVar = f2gVar.d;
                        if (v1gVar != null) {
                            v1gVar.getClass();
                            z1g.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public mre(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public mre(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
