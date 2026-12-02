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
public final class ogc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ogc(int i, tuc tucVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = tucVar;
        this.d = cVar;
    }

    @Override
    public final void run() {
        byte b;
        k6d k6dVar;
        e eVar;
        boolean z = false;
        switch (this.a) {
            case 0:
                qgc qgcVar = (qgc) this.c;
                int i = this.b;
                qgcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(qgcVar.a).cancelRequest(i, true);
                return;
            case 1:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new hc((byte) 0), new p((tuc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 2:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = fg7.s1(i2).l4.P1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = m00.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    y01.w(context, l.toString(), false);
                    return;
                }
                return;
            case 3:
                fwc fwcVar = (fwc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (fwcVar.f0 == i3) {
                    fwcVar.i(bitmapArr);
                    fwcVar.a.run();
                    return;
                }
                return;
            case 4:
                int i4 = this.b;
                q0d q0dVar = (q0d) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = ((myc) this.c).w;
                if (i5 < arrayList.size()) {
                    ((q0d) arrayList.get(i5)).a.requestFocus();
                    return;
                } else {
                    gl.u1(q0dVar);
                    return;
                }
            case 5:
                int i6 = this.b;
                q0d q0dVar2 = (q0d) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = ((k0d) this.c).d;
                if (i7 < arrayList2.size()) {
                    ((q0d) arrayList2.get(i7)).a.requestFocus();
                    return;
                } else {
                    gl.u1(q0dVar2);
                    return;
                }
            case 6:
                int i8 = this.b;
                String str3 = (String) this.d;
                vhc vhcVar = (vhc) this.c;
                c1d[] c1dVarArr = c1d.f;
                c1d c1dVar = c1dVarArr[i8];
                if (c1dVar == null) {
                    c1dVar = new c1d(i8);
                    c1dVarArr[i8] = c1dVar;
                }
                c1dVar.d(str3, true, null, null, vhcVar);
                return;
            case 7:
                t1d t1dVar = (t1d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = t1dVar.e;
                WallpapersListActivity wallpapersListActivity = t1dVar.F;
                ArrayList arrayList3 = t1dVar.d;
                if (i9 == t1dVar.w) {
                    t1dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        t1dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = ud4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                        t1dVar.f = (size == arrayList3.size() || t1dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i12 != 0) {
                            t1dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (k6dVar = zVar.R) != null) {
                    if (i13 == 13) {
                        if (k6dVar.d != null && !TextUtils.isEmpty(str4)) {
                            gl.g(str4);
                            if (gl.D3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                p31.b0(eVar).Q(2131623994, 36, ue6.a0(null, null, 2131742411, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (k6dVar.z != equals) {
                        k6dVar.z = equals;
                        r9f r9fVar = k6dVar.d;
                        if (r9fVar != null) {
                            r9fVar.getClass();
                            e6d.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ogc(int i, String str, vhc vhcVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = vhcVar;
    }

    public ogc(qgc qgcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = qgcVar;
        this.d = str;
        this.b = i;
    }

    public ogc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
