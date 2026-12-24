package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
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
public final class h6c implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public h6c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        byte b;
        ffd ffdVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                m6c m6cVar = (m6c) this.c;
                int i = this.b;
                zv1 zv1Var = ((lm1) this.d).b;
                int i2 = zv1.Sd;
                zv1Var.Sa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                m6cVar.b(z);
                return;
            case 1:
                fc7 fc7Var = (fc7) this.c;
                rd2 rd2Var = (rd2) this.d;
                int i3 = this.b;
                HashMap hashMap = tfc.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(tfc.v(fc7Var)));
                }
                if (rd2Var != null) {
                    rd2Var.d0(3);
                }
                xw7.f(i3).k(118, fc7Var);
                xw7.f(i3).k(122, new Object[0]);
                return;
            case 2:
                loc locVar = (loc) this.c;
                int i4 = this.b;
                locVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(locVar.a).cancelRequest(i4, true);
                return;
            case 3:
                int i5 = this.b;
                long j = ((TLRPC.User) this.d).id;
                String d = fpc.d(i5, (String) this.c);
                fpc.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j).remove(d.concat("_accepted")).commit();
                return;
            case 4:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod_payments_getOnrampProviders(), new tc((byte) 0), new n3d((h3d) this.c, (c) this.d, connectionsManager));
                return;
            case 5:
                Context context = (Context) this.c;
                int i6 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = pk7.u1(i6).n4.V1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder m = o40.m(str2, "transaction/");
                    m.append(Uri.encode(str));
                    s11.w(context, m.toString(), false);
                    return;
                }
                return;
            case 6:
                u4d u4dVar = (u4d) this.c;
                int i7 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (u4dVar.f0 == i7) {
                    u4dVar.i(bitmapArr);
                    u4dVar.a.run();
                    return;
                }
                return;
            case 7:
                int i8 = this.b;
                h9d h9dVar = (h9d) this.d;
                int i9 = i8 + 1;
                ArrayList arrayList = ((b7d) this.c).w;
                if (i9 < arrayList.size()) {
                    ((h9d) arrayList.get(i9)).a.requestFocus();
                    return;
                } else {
                    bm.x1(h9dVar);
                    return;
                }
            case 8:
                int i10 = this.b;
                h9d h9dVar2 = (h9d) this.d;
                int i11 = i10 + 1;
                ArrayList arrayList2 = ((a9d) this.c).d;
                if (i11 < arrayList2.size()) {
                    ((h9d) arrayList2.get(i11)).a.requestFocus();
                    return;
                } else {
                    bm.x1(h9dVar2);
                    return;
                }
            case 9:
                int i12 = this.b;
                String str3 = (String) this.c;
                cqc cqcVar = (cqc) this.d;
                u9d[] u9dVarArr = u9d.f;
                u9d u9dVar = u9dVarArr[i12];
                if (u9dVar == null) {
                    u9dVar = new u9d(i12);
                    u9dVarArr[i12] = u9dVar;
                }
                u9dVar.d(str3, true, null, null, cqcVar);
                return;
            case 10:
                nad nadVar = (nad) this.c;
                int i13 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = nadVar.e;
                WallpapersListActivity wallpapersListActivity = nadVar.F;
                ArrayList arrayList3 = nadVar.d;
                if (i13 == nadVar.w) {
                    nadVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        nadVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i14);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = uf4.y(botInlineResult.photo.sizes, 320, false, null, false);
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
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i15);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i15++;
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
                        nadVar.f = (size == arrayList3.size() || nadVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i16 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i16 != 0) {
                            nadVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i17 = this.b;
                String str4 = (String) this.d;
                if (!zVar.A && (ffdVar = zVar.R) != null) {
                    if (i17 == 13) {
                        if (ffdVar.d != null && !TextUtils.isEmpty(str4)) {
                            bm.g(str4);
                            if (bm.G3()) {
                                eVar = LaunchActivity.T();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                j41.b0(eVar).Q(2131623994, 36, wi6.a0(null, null, 2131742240, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (ffdVar.z != equals) {
                        ffdVar.z = equals;
                        kif kifVar = ffdVar.d;
                        if (kifVar != null) {
                            kifVar.getClass();
                            zed.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public h6c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public h6c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
