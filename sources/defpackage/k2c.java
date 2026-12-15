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
public final class k2c implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public k2c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        byte b;
        tbd tbdVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ((l2c) this.c).b((short[]) this.d, this.b);
                return;
            case 1:
                s3c s3cVar = (s3c) this.c;
                int i = this.b;
                gw1 gw1Var = ((pm1) this.d).b;
                int i2 = gw1.Pd;
                gw1Var.Qa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                s3cVar.b(z);
                return;
            case 2:
                ab7 ab7Var = (ab7) this.c;
                sd2 sd2Var = (sd2) this.d;
                int i3 = this.b;
                HashMap hashMap = adc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(adc.v(ab7Var)));
                }
                if (sd2Var != null) {
                    sd2Var.e0(3);
                }
                rv7.f(i3).k(118, ab7Var);
                rv7.f(i3).k(122, new Object[0]);
                return;
            case 3:
                qlc qlcVar = (qlc) this.c;
                int i4 = this.b;
                qlcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(qlcVar.a).cancelRequest(i4, true);
                return;
            case 4:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc((byte) 0), new p((xzc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 5:
                Context context = (Context) this.c;
                int i5 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = lj7.s1(i5).n4.P1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder m = o40.m(str2, "transaction/");
                    m.append(Uri.encode(str));
                    v11.w(context, m.toString(), false);
                    return;
                }
                return;
            case 6:
                k1d k1dVar = (k1d) this.c;
                int i6 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (k1dVar.f0 == i6) {
                    k1dVar.i(bitmapArr);
                    k1dVar.a.run();
                    return;
                }
                return;
            case 7:
                int i7 = this.b;
                w5d w5dVar = (w5d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList = ((r3d) this.c).w;
                if (i8 < arrayList.size()) {
                    ((w5d) arrayList.get(i8)).a.requestFocus();
                    return;
                } else {
                    bm.w1(w5dVar);
                    return;
                }
            case 8:
                int i9 = this.b;
                w5d w5dVar2 = (w5d) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList2 = ((p5d) this.c).d;
                if (i10 < arrayList2.size()) {
                    ((w5d) arrayList2.get(i10)).a.requestFocus();
                    return;
                } else {
                    bm.w1(w5dVar2);
                    return;
                }
            case 9:
                int i11 = this.b;
                String str3 = (String) this.c;
                xmc xmcVar = (xmc) this.d;
                j6d[] j6dVarArr = j6d.f;
                j6d j6dVar = j6dVarArr[i11];
                if (j6dVar == null) {
                    j6dVar = new j6d(i11);
                    j6dVarArr[i11] = j6dVar;
                }
                j6dVar.d(str3, true, null, null, xmcVar);
                return;
            case 10:
                c7d c7dVar = (c7d) this.c;
                int i12 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = c7dVar.e;
                WallpapersListActivity wallpapersListActivity = c7dVar.F;
                ArrayList arrayList3 = c7dVar.d;
                if (i12 == c7dVar.w) {
                    c7dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        c7dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i13);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = wf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = wf4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                                        hashMap2.put(obj.B, obj);
                                    }
                                } else if (botInlineResult.content != null) {
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 < botInlineResult.content.attributes.size()) {
                                            TLRPC.DocumentAttribute documentAttribute = botInlineResult.content.attributes.get(i14);
                                            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                                obj.E = documentAttribute.w;
                                                obj.F = documentAttribute.h;
                                            } else {
                                                i14++;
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
                        c7dVar.f = (size == arrayList3.size() || c7dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i15 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i15 != 0) {
                            c7dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
                        }
                        wallpapersListActivity.I.p(ceil, ((int) Math.ceil(arrayList3.size() / wallpapersListActivity.O)) - ceil);
                    }
                    wallpapersListActivity.L.c();
                    return;
                }
                return;
            default:
                z zVar = (z) this.c;
                int i16 = this.b;
                String str4 = (String) this.d;
                if (!zVar.A && (tbdVar = zVar.R) != null) {
                    if (i16 == 13) {
                        if (tbdVar.d != null && !TextUtils.isEmpty(str4)) {
                            bm.g(str4);
                            if (bm.F3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                m41.b0(eVar).Q(2131623994, 36, hi6.a0(null, null, 2131742323, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (tbdVar.z != equals) {
                        tbdVar.z = equals;
                        yef yefVar = tbdVar.d;
                        if (yefVar != null) {
                            yefVar.getClass();
                            nbd.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public k2c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public k2c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
