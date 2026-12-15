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
public final class g3c implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public g3c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        byte b;
        kbd kbdVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                l3c l3cVar = (l3c) this.c;
                int i = this.b;
                gw1 gw1Var = ((pm1) this.d).b;
                int i2 = gw1.Pd;
                gw1Var.Qa(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                l3cVar.b(z);
                return;
            case 1:
                xa7 xa7Var = (xa7) this.c;
                sd2 sd2Var = (sd2) this.d;
                int i3 = this.b;
                HashMap hashMap = tcc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(tcc.v(xa7Var)));
                }
                if (sd2Var != null) {
                    sd2Var.e0(3);
                }
                ov7.f(i3).k(118, xa7Var);
                ov7.f(i3).k(122, new Object[0]);
                return;
            case 2:
                jlc jlcVar = (jlc) this.c;
                int i4 = this.b;
                jlcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(jlcVar.a).cancelRequest(i4, true);
                return;
            case 3:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new tc((byte) 0), new p((ozc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 4:
                Context context = (Context) this.c;
                int i5 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = ij7.s1(i5).n4.P1.f;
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
            case 5:
                b1d b1dVar = (b1d) this.c;
                int i6 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (b1dVar.f0 == i6) {
                    b1dVar.i(bitmapArr);
                    b1dVar.a.run();
                    return;
                }
                return;
            case 6:
                int i7 = this.b;
                m5d m5dVar = (m5d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList = ((h3d) this.c).w;
                if (i8 < arrayList.size()) {
                    ((m5d) arrayList.get(i8)).a.requestFocus();
                    return;
                } else {
                    bm.w1(m5dVar);
                    return;
                }
            case 7:
                int i9 = this.b;
                m5d m5dVar2 = (m5d) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList2 = ((f5d) this.c).d;
                if (i10 < arrayList2.size()) {
                    ((m5d) arrayList2.get(i10)).a.requestFocus();
                    return;
                } else {
                    bm.w1(m5dVar2);
                    return;
                }
            case 8:
                int i11 = this.b;
                String str3 = (String) this.c;
                qmc qmcVar = (qmc) this.d;
                z5d[] z5dVarArr = z5d.f;
                z5d z5dVar = z5dVarArr[i11];
                if (z5dVar == null) {
                    z5dVar = new z5d(i11);
                    z5dVarArr[i11] = z5dVar;
                }
                z5dVar.d(str3, true, null, null, qmcVar);
                return;
            case 9:
                s6d s6dVar = (s6d) this.c;
                int i12 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = s6dVar.e;
                WallpapersListActivity wallpapersListActivity = s6dVar.F;
                ArrayList arrayList3 = s6dVar.d;
                if (i12 == s6dVar.w) {
                    s6dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        s6dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i13);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = uf4.x(photo.sizes, bm.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = uf4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                        s6dVar.f = (size == arrayList3.size() || s6dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i15 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i15 != 0) {
                            s6dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (kbdVar = zVar.R) != null) {
                    if (i16 == 13) {
                        if (kbdVar.d != null && !TextUtils.isEmpty(str4)) {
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
                                m41.b0(eVar).Q(2131623994, 36, fi6.a0(null, null, 2131742323, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (kbdVar.z != equals) {
                        kbdVar.z = equals;
                        oef oefVar = kbdVar.d;
                        if (oefVar != null) {
                            oefVar.getClass();
                            ebd.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public g3c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public g3c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
