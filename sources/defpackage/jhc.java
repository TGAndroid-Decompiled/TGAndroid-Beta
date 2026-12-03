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
public final class jhc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public jhc(int i, ovc ovcVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = ovcVar;
        this.d = cVar;
    }

    @Override
    public final void run() {
        byte b;
        j7d j7dVar;
        e eVar;
        boolean z = false;
        switch (this.a) {
            case 0:
                lhc lhcVar = (lhc) this.c;
                int i = this.b;
                lhcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(lhcVar.a).cancelRequest(i, true);
                return;
            case 1:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new qc((byte) 0), new p((ovc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 2:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = ah7.s1(i2).n4.Q1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = a10.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    l11.w(context, l.toString(), false);
                    return;
                }
                return;
            case 3:
                bxc bxcVar = (bxc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (bxcVar.f0 == i3) {
                    bxcVar.i(bitmapArr);
                    bxcVar.a.run();
                    return;
                }
                return;
            case 4:
                int i4 = this.b;
                l1d l1dVar = (l1d) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = ((hzc) this.c).w;
                if (i5 < arrayList.size()) {
                    ((l1d) arrayList.get(i5)).a.requestFocus();
                    return;
                } else {
                    pl.v1(l1dVar);
                    return;
                }
            case 5:
                int i6 = this.b;
                l1d l1dVar2 = (l1d) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = ((f1d) this.c).d;
                if (i7 < arrayList2.size()) {
                    ((l1d) arrayList2.get(i7)).a.requestFocus();
                    return;
                } else {
                    pl.v1(l1dVar2);
                    return;
                }
            case 6:
                int i8 = this.b;
                String str3 = (String) this.d;
                qic qicVar = (qic) this.c;
                y1d[] y1dVarArr = y1d.f;
                y1d y1dVar = y1dVarArr[i8];
                if (y1dVar == null) {
                    y1dVar = new y1d(i8);
                    y1dVarArr[i8] = y1dVar;
                }
                y1dVar.d(str3, true, null, null, qicVar);
                return;
            case 7:
                s2d s2dVar = (s2d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = s2dVar.e;
                WallpapersListActivity wallpapersListActivity = s2dVar.F;
                ArrayList arrayList3 = s2dVar.d;
                if (i9 == s2dVar.w) {
                    s2dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        s2dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = qe4.x(photo.sizes, pl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = qe4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                        s2dVar.f = (size == arrayList3.size() || s2dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i12 != 0) {
                            s2dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (j7dVar = zVar.R) != null) {
                    if (i13 == 13) {
                        if (j7dVar.d != null && !TextUtils.isEmpty(str4)) {
                            pl.g(str4);
                            if (pl.E3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                c41.b0(eVar).Q(2131623994, 36, qf6.a0(null, null, 2131742408, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (j7dVar.z != equals) {
                        j7dVar.z = equals;
                        qaf qafVar = j7dVar.d;
                        if (qafVar != null) {
                            qafVar.getClass();
                            c7d.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public jhc(int i, String str, qic qicVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = qicVar;
    }

    public jhc(lhc lhcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = lhcVar;
        this.d = str;
        this.b = i;
    }

    public jhc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
