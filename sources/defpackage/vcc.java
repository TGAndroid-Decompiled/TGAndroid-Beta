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
public final class vcc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public vcc(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        mnd mndVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                adc adcVar = (adc) this.c;
                int i = this.b;
                wx1 wx1Var = ((go1) this.d).b;
                int i2 = wx1.Xd;
                wx1Var.bb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                adcVar.b(z);
                return;
            case 1:
                qh7 qh7Var = (qh7) this.c;
                wf2 wf2Var = (wf2) this.d;
                int i3 = this.b;
                HashMap hashMap = jmc.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(jmc.v(qh7Var)));
                }
                if (wf2Var != null) {
                    wf2Var.V(3);
                }
                v28.f(i3).k(118, qh7Var);
                v28.f(i3).k(122, new Object[0]);
                return;
            case 2:
                kvc kvcVar = (kvc) this.c;
                int i4 = this.b;
                kvcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(kvcVar.a).cancelRequest(i4, true);
                return;
            case 3:
                int i5 = this.b;
                long j2 = ((TLRPC.User) this.d).id;
                String d = gwc.d(i5, (String) this.c);
                gwc.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                return;
            case 4:
                f02 f02Var = (f02) this.c;
                String str = (String) this.d;
                int i6 = this.b;
                f02Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    rk4.g(e, true);
                    j = 0;
                }
                cn.g3(new vk7(f02Var, i6, mediaMetadataRetriever, j));
                return;
            case 5:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod_payments_getOnrampProviders(), new oc((byte) 0), new lfd((nbd) this.c, (c) this.d, connectionsManager));
                return;
            case 6:
                Context context = (Context) this.c;
                int i7 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = cq7.w1(i7).r4.V1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = y50.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    k31.w(context, l.toString(), false);
                    return;
                }
                return;
            case 7:
                add addVar = (add) this.c;
                int i8 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (addVar.f0 == i8) {
                    addVar.i(bitmapArr);
                    addVar.a.run();
                    return;
                }
                return;
            case 8:
                int i9 = this.b;
                nhd nhdVar = (nhd) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList = ((hfd) this.c).w;
                if (i10 < arrayList.size()) {
                    ((nhd) arrayList.get(i10)).a.requestFocus();
                    return;
                } else {
                    cn.x1(nhdVar);
                    return;
                }
            case 9:
                int i11 = this.b;
                nhd nhdVar2 = (nhd) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList2 = ((ghd) this.c).d;
                if (i12 < arrayList2.size()) {
                    ((nhd) arrayList2.get(i12)).a.requestFocus();
                    return;
                } else {
                    cn.x1(nhdVar2);
                    return;
                }
            case 10:
                int i13 = this.b;
                String str4 = (String) this.c;
                cxc cxcVar = (cxc) this.d;
                aid[] aidVarArr = aid.f;
                aid aidVar = aidVarArr[i13];
                if (aidVar == null) {
                    aidVar = new aid(i13);
                    aidVarArr[i13] = aidVar;
                }
                aidVar.d(str4, true, null, null, cxcVar);
                return;
            case 11:
                tid tidVar = (tid) this.c;
                int i14 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = tidVar.e;
                WallpapersListActivity wallpapersListActivity = tidVar.I;
                ArrayList arrayList3 = tidVar.d;
                if (i14 == tidVar.w) {
                    tidVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        tidVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i15);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = mk4.y(botInlineResult.photo.sizes, 320, false, null, false);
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
                        tidVar.f = (size == arrayList3.size() || tidVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i17 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i17 != 0) {
                            tidVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (mndVar = zVar.R) != null) {
                    if (i18 == 13) {
                        if (mndVar.d != null && !TextUtils.isEmpty(str5)) {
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
                                b61.b0(eVar).Q(2131623994, 36, uo6.a0(null, null, 2131742212, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (mndVar.z != equals) {
                        mndVar.z = equals;
                        cnd cndVar = mndVar.d;
                        if (cndVar != null) {
                            cndVar.getClass();
                            gnd.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public vcc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public vcc(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
