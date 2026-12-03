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
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.z;
public final class ihc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ihc(int i, nvc nvcVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = nvcVar;
        this.d = cVar;
    }

    @Override
    public final void run() {
        byte b;
        i7d i7dVar;
        e eVar;
        boolean z = false;
        switch (this.a) {
            case 0:
                khc khcVar = (khc) this.c;
                int i = this.b;
                khcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(khcVar.a).cancelRequest(i, true);
                return;
            case 1:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new pc((byte) 0), new p((nvc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 2:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = yg7.s1(i2).l4.Q1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = z00.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    k11.w(context, l.toString(), false);
                    return;
                }
                return;
            case 3:
                axc axcVar = (axc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (axcVar.f0 == i3) {
                    axcVar.i(bitmapArr);
                    axcVar.a.run();
                    return;
                }
                return;
            case 4:
                int i4 = this.b;
                k1d k1dVar = (k1d) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = ((gzc) this.c).w;
                if (i5 < arrayList.size()) {
                    ((k1d) arrayList.get(i5)).a.requestFocus();
                    return;
                } else {
                    ol.u1(k1dVar);
                    return;
                }
            case 5:
                int i6 = this.b;
                k1d k1dVar2 = (k1d) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = ((e1d) this.c).d;
                if (i7 < arrayList2.size()) {
                    ((k1d) arrayList2.get(i7)).a.requestFocus();
                    return;
                } else {
                    ol.u1(k1dVar2);
                    return;
                }
            case 6:
                int i8 = this.b;
                String str3 = (String) this.d;
                pic picVar = (pic) this.c;
                x1d[] x1dVarArr = x1d.f;
                x1d x1dVar = x1dVarArr[i8];
                if (x1dVar == null) {
                    x1dVar = new x1d(i8);
                    x1dVarArr[i8] = x1dVar;
                }
                x1dVar.d(str3, true, null, null, picVar);
                return;
            case 7:
                r2d r2dVar = (r2d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = r2dVar.e;
                WallpapersListActivity wallpapersListActivity = r2dVar.F;
                ArrayList arrayList3 = r2dVar.d;
                if (i9 == r2dVar.w) {
                    r2dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        r2dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = pe4.x(botInlineResult.photo.sizes, 320, false, null, false);
                                    if (x != null) {
                                        obj.E = x.w;
                                        obj.F = x.h;
                                        obj.L = x;
                                        obj.K = botInlineResult.photo;
                                        obj.G = x.size;
                                        obj.M = x2;
                                        obj.B = botInlineResult.id;
                                        obj.H = false;
                                        arrayList3.add(obj);
                                        hashMap.put(obj.B, obj);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i11);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i11++;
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
                                    hashMap.put(obj.B, obj);
                                }
                            }
                        }
                        r2dVar.f = (size == arrayList3.size() || r2dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i12 != 0) {
                            r2dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i13 = this.b;
                String str4 = (String) this.d;
                if (!zVar.A && (i7dVar = zVar.R) != null) {
                    if (i13 == 13) {
                        if (i7dVar.d != null && !TextUtils.isEmpty(str4)) {
                            ol.g(str4);
                            if (ol.D3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                b41.b0(eVar).Q(2131623994, 36, of6.a0(null, null, 2131742410, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (i7dVar.z != equals) {
                        i7dVar.z = equals;
                        qaf qafVar = i7dVar.d;
                        if (qafVar != null) {
                            qafVar.getClass();
                            b7d.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ihc(int i, String str, pic picVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = picVar;
    }

    public ihc(khc khcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = khcVar;
        this.d = str;
        this.b = i;
    }

    public ihc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
