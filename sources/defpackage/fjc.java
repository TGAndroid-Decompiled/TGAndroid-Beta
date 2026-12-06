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
public final class fjc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public fjc(int i, lxc lxcVar, c cVar) {
        this.a = (byte) 1;
        this.b = i;
        this.c = lxcVar;
        this.d = cVar;
    }

    @Override
    public final void run() {
        byte b;
        f9d f9dVar;
        e eVar;
        boolean z = false;
        switch (this.a) {
            case 0:
                hjc hjcVar = (hjc) this.c;
                int i = this.b;
                hjcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(hjcVar.a).cancelRequest(i, true);
                return;
            case 1:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new sc((byte) 0), new p((lxc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 2:
                Context context = (Context) this.c;
                int i2 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = qh7.s1(i2).n4.R1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = f10.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    q11.w(context, l.toString(), false);
                    return;
                }
                return;
            case 3:
                yyc yycVar = (yyc) this.c;
                int i3 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (yycVar.f0 == i3) {
                    yycVar.i(bitmapArr);
                    yycVar.a.run();
                    return;
                }
                return;
            case 4:
                int i4 = this.b;
                i3d i3dVar = (i3d) this.d;
                int i5 = i4 + 1;
                ArrayList arrayList = ((d1d) this.c).w;
                if (i5 < arrayList.size()) {
                    ((i3d) arrayList.get(i5)).a.requestFocus();
                    return;
                } else {
                    ul.v1(i3dVar);
                    return;
                }
            case 5:
                int i6 = this.b;
                i3d i3dVar2 = (i3d) this.d;
                int i7 = i6 + 1;
                ArrayList arrayList2 = ((b3d) this.c).d;
                if (i7 < arrayList2.size()) {
                    ((i3d) arrayList2.get(i7)).a.requestFocus();
                    return;
                } else {
                    ul.v1(i3dVar2);
                    return;
                }
            case 6:
                int i8 = this.b;
                String str3 = (String) this.d;
                mkc mkcVar = (mkc) this.c;
                v3d[] v3dVarArr = v3d.f;
                v3d v3dVar = v3dVarArr[i8];
                if (v3dVar == null) {
                    v3dVar = new v3d(i8);
                    v3dVarArr[i8] = v3dVar;
                }
                v3dVar.d(str3, true, null, null, mkcVar);
                return;
            case 7:
                o4d o4dVar = (o4d) this.c;
                int i9 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap = o4dVar.e;
                WallpapersListActivity wallpapersListActivity = o4dVar.F;
                ArrayList arrayList3 = o4dVar.d;
                if (i9 == o4dVar.w) {
                    o4dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        o4dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i10);
                            if ("photo".equals(botInlineResult.type) && !hashMap.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = df4.x(photo.sizes, ul.Z0(false), false, null, false);
                                    TLRPC.PhotoSize x2 = df4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                        o4dVar.f = (size == arrayList3.size() || o4dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i12 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i12 != 0) {
                            o4dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (f9dVar = zVar.R) != null) {
                    if (i13 == 13) {
                        if (f9dVar.d != null && !TextUtils.isEmpty(str4)) {
                            ul.g(str4);
                            if (ul.E3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                h41.b0(eVar).Q(2131623994, 36, fg6.a0(null, null, 2131742366, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (f9dVar.z != equals) {
                        f9dVar.z = equals;
                        lcf lcfVar = f9dVar.d;
                        if (lcfVar != null) {
                            lcfVar.getClass();
                            z8d.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fjc(int i, String str, mkc mkcVar) {
        this.a = (byte) 6;
        this.b = i;
        this.d = str;
        this.c = mkcVar;
    }

    public fjc(hjc hjcVar, String str, int i) {
        this.a = (byte) 0;
        this.c = hjcVar;
        this.d = str;
        this.b = i;
    }

    public fjc(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
