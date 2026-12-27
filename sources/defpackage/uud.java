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
public final class uud implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public uud(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        long j;
        byte b;
        b8f b8fVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                an.h3(new ixa((wud) this.c, (si2) this.d, this.b, k0c.c(an.p, 2131623998, an.M(120.0f), an.M(140.0f), -16777216, 1), (byte) 14));
                return;
            case 1:
                ((gwd) this.c).b((short[]) this.d, this.b);
                return;
            case 2:
                nxd nxdVar = (nxd) this.c;
                int i = this.b;
                rx1 rx1Var = ((co1) this.d).b;
                int i2 = rx1.Yd;
                rx1Var.eb(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                nxdVar.b(z);
                return;
            case 3:
                vh7 vh7Var = (vh7) this.c;
                pf2 pf2Var = (pf2) this.d;
                int i3 = this.b;
                HashMap hashMap = v6e.R;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(v6e.v(vh7Var)));
                }
                if (pf2Var != null) {
                    pf2Var.Z(3);
                }
                e38.f(i3).k(118, vh7Var);
                e38.f(i3).k(122, new Object[0]);
                return;
            case 4:
                yfe yfeVar = (yfe) this.c;
                int i4 = this.b;
                yfeVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(yfeVar.a).cancelRequest(i4, true);
                return;
            case 5:
                int i5 = this.b;
                long j2 = ((TLRPC.User) this.d).id;
                String d = uge.d(i5, (String) this.c);
                uge.g().edit().putInt(d.concat("_date"), ConnectionsManager.getInstance(i5).getCurrentTime()).putLong(d.concat("_bot"), j2).remove(d.concat("_accepted")).commit();
                return;
            case 6:
                a02 a02Var = (a02) this.c;
                String str = (String) this.d;
                int i6 = this.b;
                a02Var.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                } catch (Exception e) {
                    mk4.g(e, true);
                    j = 0;
                }
                an.h3(new zk7(a02Var, i6, mediaMetadataRetriever, j));
                return;
            case 7:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TLMethod(), new oc((byte) 0), new b0f((ewe) this.c, (c) this.d, connectionsManager));
                return;
            case 8:
                Context context = (Context) this.c;
                int i7 = this.b;
                String str2 = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = kq7.w1(i7).r4.X1.f;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "https://tonviewer.com/";
                    } else if (!str3.endsWith("/")) {
                        str3 = str3.concat("/");
                    }
                    StringBuilder l = w50.l(str3, "transaction/");
                    l.append(Uri.encode(str2));
                    g31.w(context, l.toString(), false);
                    return;
                }
                return;
            case 9:
                rxe rxeVar = (rxe) this.c;
                int i8 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (rxeVar.f0 == i8) {
                    rxeVar.i(bitmapArr);
                    rxeVar.a.run();
                    return;
                }
                return;
            case 10:
                int i9 = this.b;
                e2f e2fVar = (e2f) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList = ((yze) this.c).w;
                if (i10 < arrayList.size()) {
                    ((e2f) arrayList.get(i10)).a.requestFocus();
                    return;
                } else {
                    an.x1(e2fVar);
                    return;
                }
            case 11:
                int i11 = this.b;
                e2f e2fVar2 = (e2f) this.d;
                int i12 = i11 + 1;
                ArrayList arrayList2 = ((x1f) this.c).d;
                if (i12 < arrayList2.size()) {
                    ((e2f) arrayList2.get(i12)).a.requestFocus();
                    return;
                } else {
                    an.x1(e2fVar2);
                    return;
                }
            case 12:
                int i13 = this.b;
                String str4 = (String) this.c;
                qhe qheVar = (qhe) this.d;
                r2f[] r2fVarArr = r2f.f;
                r2f r2fVar = r2fVarArr[i13];
                if (r2fVar == null) {
                    r2fVar = new r2f(i13);
                    r2fVarArr[i13] = r2fVar;
                }
                r2fVar.d(str4, true, null, null, qheVar);
                return;
            case 13:
                j3f j3fVar = (j3f) this.c;
                int i14 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = j3fVar.e;
                WallpapersListActivity wallpapersListActivity = j3fVar.I;
                ArrayList arrayList3 = j3fVar.d;
                if (i14 == j3fVar.w) {
                    j3fVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        j3fVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i15 = 0; i15 < size2; i15++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i15);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = hk4.y(photo.sizes, an.b1(false), false, null, false);
                                    TLRPC.PhotoSize y2 = hk4.y(botInlineResult.photo.sizes, 320, false, null, false);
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
                        j3fVar.f = (size == arrayList3.size() || j3fVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i17 = size % wallpapersListActivity.R;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i17 != 0) {
                            j3fVar.g(((int) Math.ceil(f / wallpapersListActivity.R)) - 1);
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
                if (!zVar.A && (b8fVar = zVar.R) != null) {
                    if (i18 == 13) {
                        if (b8fVar.d != null && !TextUtils.isEmpty(str5)) {
                            an.g(str5);
                            if (an.H3()) {
                                eVar = LaunchActivity.T();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str5.length() > 80) {
                                    str5 = str5.substring(0, 80).concat("…");
                                }
                                x51.b0(eVar).Q(2131623994, 36, qo6.a0(null, null, 2131742212, str5)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str5);
                    if (b8fVar.z != equals) {
                        b8fVar.z = equals;
                        q7f q7fVar = b8fVar.d;
                        if (q7fVar != null) {
                            q7fVar.getClass();
                            v7f.E();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public uud(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public uud(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
