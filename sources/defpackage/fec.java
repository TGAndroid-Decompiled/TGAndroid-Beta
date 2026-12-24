package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_getOnrampProviders;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;
public final class fec implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public fec(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        wod wodVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                kec kecVar = (kec) this.c;
                int i = this.b;
                yx1 yx1Var = ((io1) this.d).b;
                int i2 = yx1.Xd;
                yx1Var.ab(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                kecVar.b(z);
                return;
            case 1:
                fi7 fi7Var = (fi7) this.c;
                xf2 xf2Var = (xf2) this.d;
                int i3 = this.b;
                HashMap hashMap = rnc.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(rnc.v(fi7Var)));
                }
                if (xf2Var != null) {
                    xf2Var.W(3);
                }
                j38.f(i3).k(118, fi7Var);
                j38.f(i3).k(122, new Object[0]);
                return;
            case 2:
                twc twcVar = (twc) this.c;
                int i4 = this.b;
                twcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(twcVar.a).cancelRequest(i4, true);
                return;
            case 3:
                int i5 = this.b;
                long j2 = ((TLRPC.User) this.d).id;
                String d = oxc.d(i5, (String) this.c);
                oxc.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                return;
            case 4:
                h02 h02Var = (h02) this.c;
                String str = (String) this.d;
                int i6 = this.b;
                h02Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    tk4.g(e, true);
                    j = 0;
                }
                cn.g3(new ll7(h02Var, i6, mediaMetadataRetriever, j));
                return;
            case 5:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod_payments_getOnrampProviders(), new oc((byte) 0), new ddd((xcd) this.c, (c) this.d, connectionsManager));
                return;
            case 6:
                Context context = (Context) this.c;
                int i7 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = pq7.v1(i7).r4.V1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = y50.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    m31.w(context, l.toString(), false);
                    return;
                }
                return;
            case 7:
                ked kedVar = (ked) this.c;
                int i8 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (kedVar.f0 == i8) {
                    kedVar.i(bitmapArr);
                    kedVar.a.run();
                    return;
                }
                return;
            case 8:
                int i9 = this.b;
                wid widVar = (wid) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList = ((pgd) this.c).w;
                if (i10 < arrayList.size()) {
                    ((wid) arrayList.get(i10)).a.requestFocus();
                    return;
                } else {
                    cn.x1(widVar);
                    return;
                }
            case 9:
                int i11 = this.b;
                wid widVar2 = (wid) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList2 = ((pid) this.c).d;
                if (i12 < arrayList2.size()) {
                    ((wid) arrayList2.get(i12)).a.requestFocus();
                    return;
                } else {
                    cn.x1(widVar2);
                    return;
                }
            case 10:
                int i13 = this.b;
                String str4 = (String) this.c;
                kyc kycVar = (kyc) this.d;
                kjd[] kjdVarArr = kjd.f;
                kjd kjdVar = kjdVarArr[i13];
                if (kjdVar == null) {
                    kjdVar = new kjd(i13);
                    kjdVarArr[i13] = kjdVar;
                }
                kjdVar.d(str4, true, null, null, kycVar);
                return;
            case 11:
                ckd ckdVar = (ckd) this.c;
                int i14 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = ckdVar.e;
                WallpapersListActivity wallpapersListActivity = ckdVar.I;
                ArrayList arrayList3 = ckdVar.d;
                if (i14 == ckdVar.w) {
                    ckdVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        ckdVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i15);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = ok4.y(botInlineResult.photo.sizes, 320, false, null, false);
                                    if (y != null) {
                                        obj.E = y.w;
                                        obj.F = y.h;
                                        obj.L = y;
                                        obj.K = botInlineResult.photo;
                                        obj.G = y.size;
                                        obj.M = y2;
                                        obj.B = botInlineResult.id;
                                        obj.H = false;
                                        arrayList3.add(obj);
                                        hashMap2.put(obj.B, obj);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i16);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i16++;
                                            }
                                        }
                                    }
                                    TLRPC.WebDocument webDocument = botInlineResult.thumb;
                                    if (webDocument != null) {
                                        obj.D = webDocument.url;
                                    } else {
                                        obj.D = null;
                                    }
                                    TLRPC.WebDocument webDocument2 = botInlineResult.content;
                                    obj.C = webDocument2.url;
                                    obj.G = webDocument2.size;
                                    obj.B = botInlineResult.id;
                                    obj.H = false;
                                    arrayList3.add(obj);
                                    hashMap2.put(obj.B, obj);
                                }
                            }
                        }
                        ckdVar.f = (size == arrayList3.size() || ckdVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i17 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i17 != 0) {
                            ckdVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (wodVar = zVar.R) != null) {
                    if (i18 == 13) {
                        if (wodVar.d != null && !TextUtils.isEmpty(str5)) {
                            cn.g(str5);
                            if (cn.G3()) {
                                eVar = LaunchActivity.T();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str5.length() > 80) {
                                    str5 = str5.substring(0, 80).concat("…");
                                }
                                d61.b0(eVar).Q(2131623994, 36, xo6.a0(null, null, 2131742209, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (wodVar.z != equals) {
                        wodVar.z = equals;
                        kod kodVar = wodVar.d;
                        if (kodVar != null) {
                            kodVar.getClass();
                            ood.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fec(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public fec(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
