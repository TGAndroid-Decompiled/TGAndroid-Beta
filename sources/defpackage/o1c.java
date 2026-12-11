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
public final class o1c implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public o1c(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override
    public final void run() {
        byte b;
        q9d q9dVar;
        e eVar;
        boolean z = true;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                t1c t1cVar = (t1c) this.c;
                int i = this.b;
                hw1 hw1Var = ((qm1) this.d).b;
                int i2 = hw1.Qd;
                hw1Var.Ua(i);
                if (i != 1 && i != 13) {
                    z = false;
                }
                t1cVar.b(z);
                return;
            case 1:
                ca7 ca7Var = (ca7) this.c;
                nd2 nd2Var = (nd2) this.d;
                int i3 = this.b;
                HashMap hashMap = abc.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(abc.v(ca7Var)));
                }
                if (nd2Var != null) {
                    nd2Var.X(3);
                }
                ru7.f(i3).k(118, ca7Var);
                ru7.f(i3).k(122, new Object[0]);
                return;
            case 2:
                qjc qjcVar = (qjc) this.c;
                int i4 = this.b;
                qjcVar.c.remove((String) this.d);
                ConnectionsManager.getInstance(qjcVar.a).cancelRequest(i4, true);
                return;
            case 3:
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.b);
                connectionsManager.sendRequestTyped(new TL_toncenter.getOnrampProviders(), new sc((byte) 0), new p((wxc) this.c, (c) this.d, connectionsManager, (byte) 28));
                return;
            case 4:
                Context context = (Context) this.c;
                int i5 = this.b;
                String str = ((TL_wallet.walletTransaction[]) this.d)[0].tx_hash;
                if (!TextUtils.isEmpty(str)) {
                    String str2 = li7.s1(i5).n4.Q1.f;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "https://tonviewer.com/";
                    } else if (!str2.endsWith("/")) {
                        str2 = str2.concat("/");
                    }
                    StringBuilder l = j10.l(str2, "transaction/");
                    l.append(Uri.encode(str));
                    v11.w(context, l.toString(), false);
                    return;
                }
                return;
            case 5:
                jzc jzcVar = (jzc) this.c;
                int i6 = this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.d;
                if (jzcVar.f0 == i6) {
                    jzcVar.i(bitmapArr);
                    jzcVar.a.run();
                    return;
                }
                return;
            case 6:
                int i7 = this.b;
                t3d t3dVar = (t3d) this.d;
                int i8 = i7 + 1;
                ArrayList arrayList = ((n1d) this.c).w;
                if (i8 < arrayList.size()) {
                    ((t3d) arrayList.get(i8)).a.requestFocus();
                    return;
                } else {
                    am.w1(t3dVar);
                    return;
                }
            case 7:
                int i9 = this.b;
                t3d t3dVar2 = (t3d) this.d;
                int i10 = i9 + 1;
                ArrayList arrayList2 = ((m3d) this.c).d;
                if (i10 < arrayList2.size()) {
                    ((t3d) arrayList2.get(i10)).a.requestFocus();
                    return;
                } else {
                    am.w1(t3dVar2);
                    return;
                }
            case 8:
                int i11 = this.b;
                String str3 = (String) this.c;
                xkc xkcVar = (xkc) this.d;
                g4d[] g4dVarArr = g4d.f;
                g4d g4dVar = g4dVarArr[i11];
                if (g4dVar == null) {
                    g4dVar = new g4d(i11);
                    g4dVarArr[i11] = g4dVar;
                }
                g4dVar.d(str3, true, null, null, xkcVar);
                return;
            case 9:
                z4d z4dVar = (z4d) this.c;
                int i12 = this.b;
                TLObject tLObject = (TLObject) this.d;
                HashMap hashMap2 = z4dVar.e;
                WallpapersListActivity wallpapersListActivity = z4dVar.F;
                ArrayList arrayList3 = z4dVar.d;
                if (i12 == z4dVar.w) {
                    z4dVar.s = 0;
                    int size = arrayList3.size();
                    if (tLObject != null) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                        z4dVar.r = messages_botresults.next_offset;
                        int size2 = messages_botresults.results.size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i13);
                            if ("photo".equals(botInlineResult.type) && !hashMap2.containsKey(botInlineResult.id)) {
                                ?? obj = new Object();
                                TLRPC.Photo photo = botInlineResult.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = gf4.x(photo.sizes, am.a1(false), false, null, false);
                                    TLRPC.PhotoSize x2 = gf4.x(botInlineResult.photo.sizes, 320, false, null, false);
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
                        z4dVar.f = (size == arrayList3.size() || z4dVar.r == null) ? true : true;
                    }
                    if (size != arrayList3.size()) {
                        int i15 = size % wallpapersListActivity.O;
                        float f = size;
                        int ceil = (int) Math.ceil(f / b);
                        if (i15 != 0) {
                            z4dVar.g(((int) Math.ceil(f / wallpapersListActivity.O)) - 1);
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
                if (!zVar.A && (q9dVar = zVar.R) != null) {
                    if (i16 == 13) {
                        if (q9dVar.d != null && !TextUtils.isEmpty(str4)) {
                            am.g(str4);
                            if (am.F3()) {
                                eVar = LaunchActivity.S();
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (str4.length() > 80) {
                                    str4 = str4.substring(0, 80).concat("…");
                                }
                                m41.b0(eVar).Q(2131623994, 36, jh6.a0(null, null, 2131742343, str4)).j();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    boolean equals = "1".equals(str4);
                    if (q9dVar.z != equals) {
                        q9dVar.z = equals;
                        wcf wcfVar = q9dVar.d;
                        if (wcfVar != null) {
                            wcfVar.getClass();
                            j9d.F();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public o1c(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public o1c(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
