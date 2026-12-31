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
public final class i0f implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public i0f(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        w9g w9gVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                l0f l0fVar = (l0f) this.c;
                int i = this.b;
                wu1 wu1Var = ((zl1) this.d).b;
                int i2 = wu1.Yd;
                wu1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                l0fVar.b(z);
                return;
            case 1:
                z77 z77Var = (z77) this.c;
                ac2 ac2Var = (ac2) this.d;
                int i3 = this.b;
                HashMap hashMap = k9f.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(k9f.v(z77Var)));
                }
                if (ac2Var != null) {
                    ac2Var.W(3);
                }
                ws7.f(i3).k(118, z77Var);
                ws7.f(i3).k(122, new Object[0]);
                return;
            case 2:
                int i4 = this.b;
                CharSequence charSequence = (CharSequence) this.d;
                paf pafVar = ((caf) this.c).b;
                int i5 = pafVar.R1;
                aa6 aa6Var = pafVar.y1;
                if (i4 == i5 && pafVar.isShowing()) {
                    aa6Var.setText(charSequence);
                    aa6Var.setMinHeight(pafVar.Q1.getHeight());
                    pafVar.S0();
                    return;
                }
                return;
            case 3:
                yq yqVar = (yq) this.c;
                int i6 = this.b;
                ((HashMap) yqVar.d).remove((String) this.d);
                ConnectionsManager.getInstance(yqVar.b).cancelRequest(i6, true);
                return;
            case 4:
                int i7 = this.b;
                long j2 = ((s8d) this.d).id;
                String d = cjf.d(i7, (String) this.c);
                cjf.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i7).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                return;
            case 5:
                fx1 fx1Var = (fx1) this.c;
                String str = (String) this.d;
                int i8 = this.b;
                fx1Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    qe4.g(e, true);
                    j = 0;
                }
                pm.h3(new bb7(fx1Var, i8, mediaMetadataRetriever, j));
                return;
            case 6:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod(), new mc((byte) 0), new f2g((oyf) this.c, (c) this.d, connectionsManager));
                return;
            case 7:
                Context context = (Context) this.c;
                int i9 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = (String) gg7.w1(i9).r4.Y1.g;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = c50.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    j4h.w(context, l.toString(), false);
                    return;
                }
                return;
            case 8:
                yzf yzfVar = (yzf) this.c;
                int i10 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (yzfVar.f0 == i10) {
                    yzfVar.i(bitmapArr);
                    yzfVar.a.run();
                    return;
                }
                return;
            case 9:
                int i11 = this.b;
                d4g d4gVar = (d4g) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList = ((c2g) this.c).w;
                if (i12 < arrayList.size()) {
                    ((d4g) arrayList.get(i12)).a.requestFocus();
                    return;
                } else {
                    pm.x1(d4gVar);
                    return;
                }
            case 10:
                int i13 = this.b;
                d4g d4gVar2 = (d4g) this.d;
                int i14 = i13 + 1;
                ArrayList arrayList2 = ((x3g) this.c).d;
                if (i14 < arrayList2.size()) {
                    ((d4g) arrayList2.get(i14)).a.requestFocus();
                    return;
                } else {
                    pm.x1(d4gVar2);
                    return;
                }
            case 11:
                int i15 = this.b;
                String str4 = (String) this.c;
                yjf yjfVar = (yjf) this.d;
                q4g[] q4gVarArr = q4g.f;
                q4g q4gVar = q4gVarArr[i15];
                if (q4gVar == null) {
                    q4gVar = new q4g(i15);
                    q4gVarArr[i15] = q4gVar;
                }
                q4gVar.d(str4, true, null, null, yjfVar);
                return;
            case 12:
                i5g i5gVar = (i5g) this.c;
                int i16 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = i5gVar.e;
                WallpapersListActivity wallpapersListActivity = i5gVar.I;
                ArrayList arrayList3 = i5gVar.d;
                if (i16 == i5gVar.w) {
                    i5gVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        kld kldVar = (kld) tLObject;
                        i5gVar.r = kldVar.next_offset;
                        int size2 = kldVar.results.size();
                        for (int i17 = 0; i17 < size2; i17++) {
                            pmb pmbVar = kldVar.results.get(i17);
                            if ("photo".equals(pmbVar.type) && !hashMap2.containsKey(pmbVar.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = pmbVar.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = le4.y(pmbVar.photo.sizes, 320, false, null, false);
                                    if (y != null) {
                                        obj.E = y.w;
                                        obj.F = y.h;
                                        obj.L = y;
                                        obj.K = pmbVar.photo;
                                        obj.G = y.size;
                                        obj.M = y2;
                                        obj.B = pmbVar.id;
                                        obj.H = false;
                                        arrayList3.add(obj);
                                        hashMap2.put(obj.B, obj);
                                    }
                                } else if (pmbVar.content != null) {
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 < pmbVar.content.attributes.size()) {
                                            jvb jvbVar = pmbVar.content.attributes.get(i18);
                                            if (jvbVar instanceof ovb) {
                                                obj.E = jvbVar.w;
                                                obj.F = jvbVar.h;
                                            } else {
                                                i18++;
                                            }
                                        }
                                    }
                                    ocd ocdVar = pmbVar.thumb;
                                    if (ocdVar != null) {
                                        obj.D = ocdVar.url;
                                    } else {
                                        obj.D = null;
                                    }
                                    ocd ocdVar2 = pmbVar.content;
                                    obj.C = ocdVar2.url;
                                    obj.G = ocdVar2.size;
                                    obj.B = pmbVar.id;
                                    obj.H = false;
                                    arrayList3.add(obj);
                                    hashMap2.put(obj.B, obj);
                                }
                            }
                        }
                        i5gVar.f = (size == arrayList3.size() || i5gVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i19 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i19 != 0) {
                            i5gVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (w9gVar = zVar.R) != null) {
                    if (i20 == 13) {
                        if (w9gVar.d != null && !TextUtils.isEmpty(str5)) {
                            pm.g(str5);
                            if (pm.H3()) {
                                eVar = LaunchActivity.T();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str5.length() > 80) {
                                    str5 = str5.substring(0, 80).concat("…");
                                }
                                j41.b0(eVar).Q(2131623994, 36, rf6.a0(null, null, 2131742175, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (w9gVar.z != equals) {
                        w9gVar.z = equals;
                        rhf rhfVar = w9gVar.d;
                        if (rhfVar != null) {
                            rhfVar.getClass();
                            q9g.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public i0f(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public i0f(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
