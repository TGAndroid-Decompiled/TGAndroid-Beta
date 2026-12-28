package defpackage;

import android.app.Activity;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class fx0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fx0(yv1 yv1Var, g16 g16Var, String str) {
        this.a = (byte) 29;
        this.b = yv1Var;
        this.d = g16Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        Throwable th;
        String str;
        long j;
        byte b = this.a;
        hqb hqbVar = hqb.boolTrue;
        String str2 = 7;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        r4 = null;
        String url = null;
        String str3 = null;
        mediaMetadataRetriever = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                hx0 hx0Var = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (hx0Var != null) {
                    boolean z3 = hx0.U0;
                    if (!hx0Var.s0 && hx0Var.c != null) {
                        if (hx0Var.K0 != null && !TextUtils.equals(hx0Var.getOriginHost(), hx0Var.K0)) {
                            hx0Var.e("onWebEventReceived ignore " + str4);
                            return;
                        }
                        hx0Var.e("onWebEventReceived " + str4 + " " + str5);
                        str4.getClass();
                        char c = 65535;
                        switch (str4.hashCode()) {
                            case -1695046810:
                                if (str4.equals("actionBarColor")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -462720700:
                                if (str4.equals("navigationBarColor")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 479731943:
                                if (str4.equals("oauth_request")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 675009138:
                                if (str4.equals("siteName")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 997530486:
                                if (str4.equals("allowScroll")) {
                                    c = 4;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                try {
                                    JSONArray b2 = twh.b(str5);
                                    boolean equals = TextUtils.equals(str4, "actionBarColor");
                                    int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                    cx0 cx0Var = hx0Var.a;
                                    if (cx0Var != null) {
                                        if (equals) {
                                            cx0Var.s = true;
                                            cx0Var.x = argb;
                                        } else {
                                            cx0Var.w = true;
                                            cx0Var.y = argb;
                                        }
                                        int i2 = cx0.c0;
                                        cx0Var.e();
                                    }
                                    hx0Var.c.W(argb, equals);
                                    return;
                                } catch (Exception unused) {
                                    return;
                                }
                            case 2:
                                hx0Var.e("oauth_request " + str5);
                                if (hx0Var.a != null) {
                                    String originHost = hx0Var.getOriginHost();
                                    if (!TextUtils.isEmpty(originHost)) {
                                        try {
                                            String optString = twh.c(str5).optString("url");
                                            hx0Var.v("oauth_supported", hx0.x(1, "version"));
                                            if (!TextUtils.isEmpty(optString)) {
                                                ?? tLMethod = new TLMethod();
                                                tLMethod.url = optString;
                                                int i3 = tLMethod.flags;
                                                tLMethod.in_app_origin = originHost;
                                                tLMethod.flags = i3 | 12;
                                                ConnectionsManager.getInstance(hx0Var.Q).sendRequest(tLMethod, new rv0((Object) hx0Var, (Object) tLMethod, (Object) optString, (Object) originHost, (byte) 1), 2);
                                                return;
                                            }
                                            return;
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 3:
                                hx0Var.e("siteName " + str5);
                                cx0 cx0Var2 = hx0Var.a;
                                if (cx0Var2 != null) {
                                    cx0Var2.r = str5;
                                    cx0Var2.e();
                                    return;
                                }
                                return;
                            case 4:
                                try {
                                    JSONArray b3 = twh.b(str5);
                                    z = b3.optBoolean(0, true);
                                    try {
                                        z2 = b3.optBoolean(1, true);
                                    } catch (Exception unused2) {
                                    }
                                } catch (Exception unused3) {
                                    z = true;
                                }
                                if (hx0Var.getParent() instanceof o32) {
                                    o32 o32Var = (o32) hx0Var.getParent();
                                    o32Var.S = z;
                                    o32Var.T = z2;
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                boolean d = emb.d(hqbVar, (TLObject) obj);
                ny0 ny0Var = ((iy0) obj3).d;
                if (d) {
                    fy0 fy0Var = ny0Var.H;
                    fy0Var.getClass();
                    fy0Var.v("emoji_status_access_requested", hx0.x("cancelled", "status"));
                    return;
                }
                new u41(ny0Var.u0, ny0Var.J).Z(tL_error).k(true);
                return;
            case 2:
                ((e) obj).presentFragment((yv1) obj2);
                ((oz0) obj3).c = false;
                return;
            case 3:
                oz0 oz0Var = (oz0) obj3;
                ArrayList arrayList = (ArrayList) obj;
                nz0 nz0Var = (nz0) obj2;
                while (i < arrayList.size()) {
                    if (((lz0) arrayList.get(i)).a == nz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                oz0Var.invalidate();
                return;
            case 4:
                o11 o11Var = (o11) obj3;
                e11 e11Var = (e11) obj;
                m11 m11Var = (m11) obj2;
                if (o11Var.d.get(Long.valueOf(e11Var.a)) == e11Var && e11Var.k.get(m11Var.a) == m11Var && m11Var.i == null && o11Var.c == 2) {
                    o11Var.r(e11Var, m11Var);
                    return;
                }
                return;
            case 5:
                x51 x51Var = (x51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject = (TLObject) obj2;
                if (tL_error2 != null) {
                    x51Var.f.b(false);
                    u41.e0(tL_error2);
                    return;
                } else if (emb.d(hqb.boolFalse, tLObject)) {
                    x51Var.f.b(false);
                    emb.w(null, 2131743328, u41.b0(x51Var), null);
                    return;
                } else {
                    if (x51Var.I != null) {
                        x51Var.getMessagesController().k3(x51Var.getUserConfig().f(), 0, true, null);
                    }
                    x51Var.finishFragment();
                    return;
                }
            case 6:
                i61 i61Var = (i61) obj3;
                wrb wrbVar = (wrb) obj2;
                ArrayList arrayList2 = i61Var.b;
                if (emb.d(hqbVar, (TLObject) obj)) {
                    if (arrayList2.contains(wrbVar)) {
                        arrayList2.remove(wrbVar);
                        yv7.f(i61Var.a).k(128, new Object[0]);
                    }
                    i61Var.f();
                    return;
                }
                tg4.g(new RuntimeException("Unexpected response from server!"), true);
                return;
            case 7:
                i61 i61Var2 = (i61) obj3;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.slug = (String) obj;
                ConnectionsManager.getInstance(i61Var2.a).sendRequest(tLMethod2, new wm(i61Var2, (wrb) obj2, (byte) 8));
                return;
            case 8:
                s81 s81Var = (s81) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ze zeVar = (ze) obj2;
                while (i < arrayList3.size()) {
                    ((v81) arrayList3.get(i)).a.delete();
                    i++;
                }
                nm.h3(new z11(s81Var, zeVar, (byte) 7));
                return;
            case 9:
                u81 u81Var = (u81) obj3;
                Pair pair = (Pair) obj;
                d8f d8fVar = (d8f) obj2;
                HashMap hashMap = u81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    u81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = u81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(d8fVar);
                return;
            case 10:
                p91 p91Var = (p91) obj3;
                v81 v81Var = (v81) obj;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj2;
                String str6 = "";
                try {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(p91Var.getContext(), Uri.fromFile(v81Var.a));
                                    str = mediaMetadataRetriever2.extractMetadata(7);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = "";
                                }
                                try {
                                    str6 = mediaMetadataRetriever2.extractMetadata(2);
                                    mediaMetadataRetriever2.release();
                                    str2 = str;
                                } catch (Exception e3) {
                                    e = e3;
                                    mediaMetadataRetriever = mediaMetadataRetriever2;
                                    str2 = str;
                                    tg4.g(e, true);
                                    if (mediaMetadataRetriever != null) {
                                        mediaMetadataRetriever.release();
                                        str2 = str2;
                                    }
                                    nm.h3(new sg7(p91Var, v81Var, tL_documentAttributeAudio, (Object) str2, str6, (byte) 11));
                                    return;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                if (mediaMetadataRetriever != null) {
                                    try {
                                        mediaMetadataRetriever.release();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str2 = "";
                    }
                } catch (Throwable unused5) {
                }
                nm.h3(new sg7(p91Var, v81Var, tL_documentAttributeAudio, (Object) str2, str6, (byte) 11));
                return;
            case 11:
                ((y91) obj3).b.y.finishFragment();
                ((yv1) obj).w8(((ba1) obj2).h);
                return;
            case 12:
                ((za1) obj3).o0((TLObject) obj2, (TLRPC.TL_error) obj);
                return;
            case 13:
                nm.g(((String[]) obj3)[0]);
                new u41(((dz0) obj).H, (wie) obj2).i(ki6.M0(2131748560, null)).j();
                return;
            case 14:
                ((mg1) obj3).q0((ze) obj, (qzc) obj2);
                return;
            case 15:
                ((jh1) obj3).c1((TLObject) obj2, (TLRPC.TL_error) obj);
                return;
            case 16:
                qxb qxbVar = (qxb) obj;
                nm.g(qxbVar.url);
                u41.b0((ai1) obj3).I(2131623994, ki6.M0(2131754318, null), nm.X2(ki6.a0(null, null, 2131754319, dc.R0(qxbVar.commission_permille), n6f.r((qzc) obj2)))).j();
                return;
            case 17:
                ((ai1) obj3).N0((TLObject) obj, (ze) obj2);
                return;
            case 18:
                TLObject tLObject2 = (TLObject) obj;
                zie zieVar = (zie) obj2;
                HashMap hashMap3 = ((hj1) obj3).x;
                if (tLObject2 instanceof w1d) {
                    s1d s1dVar = (s1d) tLObject2;
                    String t = og4.t(null, s1dVar.document);
                    if (!hashMap3.containsKey(t)) {
                        hashMap3.put(t, zieVar);
                        og4.I(zieVar.I).a0(s1dVar.document, s1dVar, 1, 1);
                        return;
                    }
                    return;
                }
                zieVar.f = true;
                return;
            case 19:
                uj1 uj1Var = (uj1) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                if (((TLRPC.TL_error) obj) == null) {
                    uj1Var.g0 = ((tbd) tLObject3).invites.get(0);
                }
                uj1Var.f0 = false;
                fc6 fc6Var = uj1Var.T;
                xzb xzbVar = uj1Var.g0;
                if (xzbVar != null) {
                    str3 = xzbVar.link;
                }
                fc6Var.setLink(str3);
                return;
            case 20:
                ((z9b) obj3).showDialog(yk1.J((wie) obj2, (Activity) obj, false));
                return;
            case 21:
                yk1 yk1Var = (yk1) obj3;
                TLObject tLObject4 = (TLObject) obj;
                Activity activity = (Activity) obj2;
                if (tLObject4 instanceof dgd) {
                    e21.u(activity, ((dgd) tLObject4).url);
                }
                nm.i3(new dk1(yk1Var, (byte) 5), 1000L);
                return;
            case 22:
                ((yv1) obj3).ca((qzc) obj, (TLRPC.EmojiStatus) obj2);
                return;
            case 23:
                xa7 xa7Var = (xa7) obj;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                w02 w02Var = ((yv1) obj3).g4;
                if (w02Var != null) {
                    if (characterStyle instanceof k3f) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof gt4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    w02Var.b(xa7Var, url);
                    return;
                }
                return;
            case 24:
                nm.h3(new nj1((yv0) obj2, ((yv1) obj3).getMessagesStorage().j0(((rxb) obj).user_id), (byte) 9));
                return;
            case 25:
                yv1 yv1Var = (yv1) obj3;
                gsc gscVar = (gsc) obj;
                xa7 xa7Var2 = (xa7) obj2;
                Activity parentActivity = yv1Var.getParentActivity();
                if (gscVar != null) {
                    j = gscVar.schedule_date;
                } else {
                    j = 0;
                }
                qk.Q(parentActivity, j, new ag(yv1Var, gscVar, xa7Var2, (byte) 13), yv1Var.getResourceProvider(), 0).P();
                return;
            case 26:
                ((yv1) obj3).x9((TLObject) obj, (qzc) obj2);
                return;
            case 27:
                ((yv1) obj3).B8((uk) obj, (Runnable) obj2);
                return;
            case 28:
                ((q2a) obj).dismiss();
                ((yv1) obj3).presentFragment(ProfileActivity.m3(((qzc) obj2).id));
                return;
            default:
                yv1 yv1Var2 = (yv1) obj3;
                ((g16) obj2).v();
                ls7 ls7Var = new ls7(yv1Var2, yv1Var2.getParentActivity());
                ls7Var.D0((String) obj, false);
                ls7Var.show();
                return;
        }
    }

    public fx0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
