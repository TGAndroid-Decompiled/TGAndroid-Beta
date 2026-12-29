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
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;
public final class kw0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kw0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override
    public final void run() {
        boolean z;
        Throwable th;
        String str;
        long j;
        byte b = this.a;
        psb psbVar = psb.boolTrue;
        String str2 = 7;
        MediaMetadataRetriever mediaMetadataRetriever = null;
        r4 = null;
        String url = null;
        String str3 = null;
        mediaMetadataRetriever = null;
        boolean z2 = true;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                try {
                    hx0 hx0Var = botWebViewContainer$BotWebViewProxy.a;
                    if (hx0Var != null) {
                        boolean z3 = hx0.U0;
                        hx0Var.C(botWebViewContainer$BotWebViewProxy, hx0Var.d(), str4, str5);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                String str6 = (String) obj2;
                String str7 = (String) obj;
                hx0 hx0Var2 = ((BotWebViewContainer$WebViewProxy) obj3).a;
                if (hx0Var2 != null) {
                    boolean z4 = hx0.U0;
                    if (!hx0Var2.s0 && hx0Var2.c != null) {
                        if (hx0Var2.K0 != null && !TextUtils.equals(hx0Var2.getOriginHost(), hx0Var2.K0)) {
                            hx0Var2.e("onWebEventReceived ignore " + str6);
                            return;
                        }
                        hx0Var2.e("onWebEventReceived " + str6 + " " + str7);
                        str6.getClass();
                        char c = 65535;
                        switch (str6.hashCode()) {
                            case -1695046810:
                                if (str6.equals("actionBarColor")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -462720700:
                                if (str6.equals("navigationBarColor")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 479731943:
                                if (str6.equals("oauth_request")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 675009138:
                                if (str6.equals("siteName")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 997530486:
                                if (str6.equals("allowScroll")) {
                                    c = 4;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                try {
                                    JSONArray b2 = j0i.b(str7);
                                    boolean equals = TextUtils.equals(str6, "actionBarColor");
                                    int argb = Color.argb((int) Math.round(b2.optDouble(3, 1.0d) * 255.0d), (int) Math.round(b2.optDouble(0)), (int) Math.round(b2.optDouble(1)), (int) Math.round(b2.optDouble(2)));
                                    dx0 dx0Var = hx0Var2.a;
                                    if (dx0Var != null) {
                                        if (equals) {
                                            dx0Var.s = true;
                                            dx0Var.x = argb;
                                        } else {
                                            dx0Var.w = true;
                                            dx0Var.y = argb;
                                        }
                                        int i2 = dx0.c0;
                                        dx0Var.e();
                                    }
                                    hx0Var2.c.X(argb, equals);
                                    return;
                                } catch (Exception unused) {
                                    return;
                                }
                            case 2:
                                hx0Var2.e("oauth_request " + str7);
                                if (hx0Var2.a != null) {
                                    String originHost = hx0Var2.getOriginHost();
                                    if (!TextUtils.isEmpty(originHost)) {
                                        try {
                                            String optString = j0i.c(str7).optString("url");
                                            hx0Var2.v("oauth_supported", hx0.x(1, "version"));
                                            if (!TextUtils.isEmpty(optString)) {
                                                ?? tLMethod = new TLMethod();
                                                tLMethod.url = optString;
                                                int i3 = tLMethod.flags;
                                                tLMethod.in_app_origin = originHost;
                                                tLMethod.flags = i3 | 12;
                                                ConnectionsManager.getInstance(hx0Var2.Q).sendRequest(tLMethod, new rv0((Object) hx0Var2, (Object) tLMethod, (Object) optString, (Object) originHost, (byte) 1), 2);
                                                return;
                                            }
                                            return;
                                        } catch (Exception e2) {
                                            ug4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 3:
                                hx0Var2.e("siteName " + str7);
                                dx0 dx0Var2 = hx0Var2.a;
                                if (dx0Var2 != null) {
                                    dx0Var2.r = str7;
                                    dx0Var2.e();
                                    return;
                                }
                                return;
                            case 4:
                                try {
                                    JSONArray b3 = j0i.b(str7);
                                    z = b3.optBoolean(0, true);
                                    try {
                                        z2 = b3.optBoolean(1, true);
                                    } catch (Exception unused2) {
                                    }
                                } catch (Exception unused3) {
                                    z = true;
                                }
                                if (hx0Var2.getParent() instanceof p32) {
                                    p32 p32Var = (p32) hx0Var2.getParent();
                                    p32Var.S = z;
                                    p32Var.T = z2;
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
            case 2:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean d = mob.d(psbVar, (TLObject) obj2);
                ny0 ny0Var = ((iy0) obj3).d;
                if (d) {
                    fy0 fy0Var = ny0Var.H;
                    fy0Var.getClass();
                    fy0Var.v("emoji_status_access_requested", hx0.x("cancelled", "status"));
                    return;
                }
                new v41(ny0Var.u0, ny0Var.J).Z(tL_error).k(true);
                return;
            case 3:
                ((e) obj2).presentFragment((yv1) obj);
                ((oz0) obj3).c = false;
                return;
            case 4:
                oz0 oz0Var = (oz0) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                nz0 nz0Var = (nz0) obj;
                while (i < arrayList.size()) {
                    if (((lz0) arrayList.get(i)).a == nz0Var) {
                        arrayList.remove(i);
                        i--;
                    }
                    i++;
                }
                oz0Var.invalidate();
                return;
            case 5:
                p11 p11Var = (p11) obj3;
                f11 f11Var = (f11) obj2;
                n11 n11Var = (n11) obj;
                if (p11Var.d.get(Long.valueOf(f11Var.a)) == f11Var && f11Var.k.get(n11Var.a) == n11Var && n11Var.i == null && p11Var.c == 2) {
                    p11Var.r(f11Var, n11Var);
                    return;
                }
                return;
            case 6:
                y51 y51Var = (y51) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                if (tL_error2 != null) {
                    y51Var.f.b(false);
                    v41.e0(tL_error2);
                    return;
                } else if (mob.d(psb.boolFalse, tLObject)) {
                    y51Var.f.b(false);
                    mob.w(null, 2131743294, v41.b0(y51Var), null);
                    return;
                } else {
                    if (y51Var.I != null) {
                        y51Var.getMessagesController().i3(y51Var.getUserConfig().f(), 0, true, null);
                    }
                    y51Var.finishFragment();
                    return;
                }
            case 7:
                j61 j61Var = (j61) obj3;
                eub eubVar = (eub) obj;
                ArrayList arrayList2 = j61Var.b;
                if (mob.d(psbVar, (TLObject) obj2)) {
                    if (arrayList2.contains(eubVar)) {
                        arrayList2.remove(eubVar);
                        ex7.f(j61Var.a).k(128, new Object[0]);
                    }
                    j61Var.f();
                    return;
                }
                ug4.g(new RuntimeException("Unexpected response from server!"), true);
                return;
            case 8:
                j61 j61Var2 = (j61) obj3;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.slug = (String) obj2;
                ConnectionsManager.getInstance(j61Var2.a).sendRequest(tLMethod2, new wm(j61Var2, (eub) obj, (byte) 8));
                return;
            case 9:
                t81 t81Var = (t81) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                ze zeVar = (ze) obj;
                while (i < arrayList3.size()) {
                    ((w81) arrayList3.get(i)).a.delete();
                    i++;
                }
                nm.h3(new a21(t81Var, zeVar, (byte) 7));
                return;
            case 10:
                v81 v81Var = (v81) obj3;
                Pair pair = (Pair) obj2;
                ubf ubfVar = (ubf) obj;
                HashMap hashMap = v81Var.c;
                if (hashMap == null) {
                    hashMap = new HashMap();
                    v81Var.c = hashMap;
                }
                ArrayList arrayList4 = (ArrayList) hashMap.get(pair);
                if (arrayList4 == null) {
                    HashMap hashMap2 = v81Var.c;
                    arrayList4 = new ArrayList();
                    hashMap2.put(pair, arrayList4);
                }
                arrayList4.add(ubfVar);
                return;
            case 11:
                q91 q91Var = (q91) obj3;
                w81 w81Var = (w81) obj2;
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) obj;
                String str8 = "";
                try {
                    try {
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                try {
                                    mediaMetadataRetriever2.setDataSource(q91Var.getContext(), Uri.fromFile(w81Var.a));
                                    str = mediaMetadataRetriever2.extractMetadata(7);
                                    try {
                                        str8 = mediaMetadataRetriever2.extractMetadata(2);
                                        mediaMetadataRetriever2.release();
                                        str2 = str;
                                    } catch (Exception e3) {
                                        e = e3;
                                        mediaMetadataRetriever = mediaMetadataRetriever2;
                                        str2 = str;
                                        ug4.g(e, true);
                                        if (mediaMetadataRetriever != null) {
                                            mediaMetadataRetriever.release();
                                            str2 = str2;
                                        }
                                        nm.h3(new yh7(q91Var, w81Var, tL_documentAttributeAudio, (Object) str2, str8, (byte) 11));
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
                            } catch (Exception e4) {
                                e = e4;
                                str = "";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        str2 = "";
                    }
                } catch (Throwable unused5) {
                }
                nm.h3(new yh7(q91Var, w81Var, tL_documentAttributeAudio, (Object) str2, str8, (byte) 11));
                return;
            case 12:
                ((z91) obj3).b.y.finishFragment();
                ((yv1) obj2).w8(((ca1) obj).h);
                return;
            case 13:
                ((ab1) obj3).o0((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 14:
                nm.g(((String[]) obj3)[0]);
                new v41(((dz0) obj2).H, (ule) obj).i(fj6.M0(2131748557, null)).j();
                return;
            case 15:
                ((ng1) obj3).q0((ze) obj2, (k2d) obj);
                return;
            case 16:
                ((kh1) obj3).c1((TLObject) obj, (TLRPC.TL_error) obj2);
                return;
            case 17:
                yzb yzbVar = (yzb) obj2;
                nm.g(yzbVar.url);
                v41.b0((bi1) obj3).I(2131623994, fj6.M0(2131754318, null), nm.X2(fj6.a0(null, null, 2131754319, dc.R0(yzbVar.commission_permille), faf.r((k2d) obj)))).j();
                return;
            case 18:
                ((bi1) obj3).N0((TLObject) obj2, (ze) obj);
                return;
            case 19:
                TLObject tLObject2 = (TLObject) obj2;
                xle xleVar = (xle) obj;
                HashMap hashMap3 = ((ij1) obj3).x;
                if (tLObject2 instanceof q4d) {
                    m4d m4dVar = (m4d) tLObject2;
                    String t = pg4.t(null, m4dVar.document);
                    if (!hashMap3.containsKey(t)) {
                        hashMap3.put(t, xleVar);
                        pg4.I(xleVar.I).a0(m4dVar.document, m4dVar, 1, 1);
                        return;
                    }
                    return;
                }
                xleVar.f = true;
                return;
            case 20:
                vj1 vj1Var = (vj1) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    vj1Var.g0 = ((ned) tLObject3).invites.get(0);
                }
                vj1Var.f0 = false;
                jc6 jc6Var = vj1Var.T;
                o2c o2cVar = vj1Var.g0;
                if (o2cVar != null) {
                    str3 = o2cVar.link;
                }
                jc6Var.setLink(str3);
                return;
            case 21:
                ((sbb) obj3).showDialog(zk1.J((ule) obj, (Activity) obj2, false));
                return;
            case 22:
                zk1 zk1Var = (zk1) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                Activity activity = (Activity) obj;
                if (tLObject4 instanceof xid) {
                    f21.u(activity, ((xid) tLObject4).url);
                }
                nm.i3(new ek1(zk1Var, (byte) 5), 1000L);
                return;
            case 23:
                ((yv1) obj3).ca((k2d) obj2, (TLRPC.EmojiStatus) obj);
                return;
            case 24:
                dc7 dc7Var = (dc7) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj;
                x02 x02Var = ((yv1) obj3).g4;
                if (x02Var != null) {
                    if (characterStyle instanceof c7f) {
                        url = "@";
                    } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ht4)) {
                        url = ((URLSpan) characterStyle).getURL();
                    }
                    x02Var.b(dc7Var, url);
                    return;
                }
                return;
            case 25:
                nm.h3(new oj1((yv0) obj, ((yv1) obj3).getMessagesStorage().k0(((zzb) obj2).user_id), (byte) 9));
                return;
            case 26:
                yv1 yv1Var = (yv1) obj3;
                zuc zucVar = (zuc) obj2;
                dc7 dc7Var2 = (dc7) obj;
                Activity parentActivity = yv1Var.getParentActivity();
                if (zucVar != null) {
                    j = zucVar.schedule_date;
                } else {
                    j = 0;
                }
                qk.Q(parentActivity, j, new ag(yv1Var, zucVar, dc7Var2, (byte) 13), yv1Var.getResourceProvider(), 0).P();
                return;
            case 27:
                ((yv1) obj3).x9((TLObject) obj2, (k2d) obj);
                return;
            case 28:
                ((yv1) obj3).B8((uk) obj2, (Runnable) obj);
                return;
            default:
                ((l4a) obj2).dismiss();
                ((yv1) obj3).presentFragment(ProfileActivity.m3(((k2d) obj).id));
                return;
        }
    }
}
