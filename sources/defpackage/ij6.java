package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_aicompose_getTone;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ij6 {
    public static final Pattern l = Pattern.compile("^[a-z0-9_]{1,32}$");
    public static h56 m;
    public final LaunchActivity a;
    public final int b;
    public final j31 c;
    public final boolean d;
    public ef e;
    public boolean f;
    public boolean g;
    public int h = -1;
    public h56 i;
    public pk7 j;
    public boolean k;

    public ij6(LaunchActivity launchActivity, int i, j31 j31Var, boolean z) {
        this.a = launchActivity;
        this.b = i;
        this.c = j31Var;
        this.d = z;
    }

    public static b61 d() {
        e T = LaunchActivity.T();
        if (T == null) {
            return b61.Y();
        }
        return b61.b0(T);
    }

    public static boolean q(java.lang.String r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij6.q(java.lang.String):boolean");
    }

    public static boolean r(java.lang.String r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij6.r(java.lang.String):boolean");
    }

    public static String s(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int i = 960;
        if (bytes.length <= 960) {
            return str;
        }
        while ((bytes[i] & 192) == 128) {
            i--;
        }
        return new String(bytes, 0, i, StandardCharsets.UTF_8);
    }

    public static Uri t(Uri uri) {
        String schemeSpecificPart;
        if (uri != null && uri.isOpaque()) {
            String scheme = uri.getScheme();
            if (scheme == null || uri.getAuthority() != null || (schemeSpecificPart = uri.getSchemeSpecificPart()) == null) {
                return uri;
            }
            return Uri.parse(scheme + "://" + schemeSpecificPart);
        }
        return uri;
    }

    public final boolean a() {
        if (!this.k) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed() && LaunchActivity.M1 && !xwa.v && !xwa.A && yuc.w0 == this.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void b() {
        h56 h56Var = this.i;
        if (h56Var != null && m == h56Var) {
            m = null;
        }
        this.k = true;
        pk7 pk7Var = this.j;
        if (pk7Var != null) {
            cn.r(pk7Var);
        }
        if (this.h >= 0) {
            ConnectionsManager.getInstance(this.b).cancelRequest(this.h, true);
            this.h = -1;
        }
    }

    public final void c() {
        if (this.g) {
            return;
        }
        ef efVar = this.e;
        if (efVar != null) {
            efVar.dismiss();
        }
        j31 j31Var = this.c;
        if (j31Var != null) {
            j31Var.b();
        }
        this.g = true;
    }

    public final dx5 e() {
        return this.a.O();
    }

    public final yuc f() {
        return yuc.h(this.b);
    }

    public final boolean g(Uri uri) {
        String str;
        String str2;
        String str3;
        String path;
        Uri t;
        List<String> pathSegments;
        int i;
        String str4;
        Long l2;
        String str5;
        boolean z;
        boolean z2;
        Uri uri2 = uri;
        if (uri2 != null) {
            rk4.b("link manager handle " + uri2);
            String scheme = uri2.getScheme();
            if ("tonsite".equalsIgnoreCase(scheme)) {
                k31.r(this.a, uri2, true, true);
                return true;
            } else if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
                if ("tg".equalsIgnoreCase(scheme)) {
                    LaunchActivity launchActivity = this.a;
                    Uri t2 = t(Uri.parse(uri2.toString().replaceFirst("(?i)^tg:(//)?sendgrams&", "tg://sendgrams?")));
                    List<String> pathSegments2 = t2.getPathSegments();
                    if (pathSegments2 != null) {
                        ArrayList arrayList = new ArrayList(pathSegments2);
                        String authority = t2.getAuthority();
                        if (!TextUtils.isEmpty(authority)) {
                            arrayList.add(0, authority);
                        }
                        if (!arrayList.isEmpty()) {
                            String str6 = (String) arrayList.get(0);
                            if (arrayList.size() > 1) {
                                str5 = (String) arrayList.get(1);
                            } else {
                                str5 = null;
                            }
                            if ("sendgrams".equalsIgnoreCase(str6)) {
                                return l(t2);
                            }
                            if ("newbot".equalsIgnoreCase(str6)) {
                                j(t2.getQueryParameter("manager"), t2.getQueryParameter("username"), t2.getQueryParameter("name"));
                                return true;
                            } else if ("botinvite".equalsIgnoreCase(str6)) {
                                String queryParameter = t2.getQueryParameter("username");
                                if (TextUtils.isEmpty(queryParameter)) {
                                    return true;
                                }
                                p();
                                cq7.w1(this.b).e2().a(queryParameter, null, new jq3(this, (byte) 24));
                                return true;
                            } else {
                                if ("resolve".equalsIgnoreCase(str6)) {
                                    List<String> pathSegments3 = t2.getPathSegments();
                                    if (pathSegments3 != null) {
                                        ArrayList arrayList2 = new ArrayList(pathSegments3);
                                        String authority2 = t2.getAuthority();
                                        if (!TextUtils.isEmpty(authority2)) {
                                            i = 0;
                                            arrayList2.add(0, authority2);
                                        } else {
                                            i = 0;
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            arrayList2.remove(i);
                                            String queryParameter2 = t2.getQueryParameter("domain");
                                            String queryParameter3 = t2.getQueryParameter("startapp");
                                            if ("sendgrams".equalsIgnoreCase(queryParameter2)) {
                                                return l(t2);
                                            }
                                            if ("oauth".equalsIgnoreCase(queryParameter2) && !TextUtils.isEmpty(queryParameter3)) {
                                                return k(t2, queryParameter3);
                                            }
                                        }
                                        return i;
                                    }
                                } else if ("invoice".equalsIgnoreCase(str6)) {
                                    return i(t2.getQueryParameter("slug"));
                                } else {
                                    if ("oauth".equalsIgnoreCase(str6)) {
                                        return k(t2, t2.getQueryParameter("token"));
                                    }
                                    if ("settings".equalsIgnoreCase(str6)) {
                                        return m(arrayList.subList(1, arrayList.size()));
                                    }
                                    if ("chats".equalsIgnoreCase(str6)) {
                                        "search".equalsIgnoreCase(str5);
                                        "edit".equalsIgnoreCase(str5);
                                        "emoji-status".equalsIgnoreCase(str5);
                                    }
                                    if ("new".equalsIgnoreCase(str6)) {
                                        if ("group".equalsIgnoreCase(str5)) {
                                            v(new ap5(new Bundle()), false);
                                            return true;
                                        } else if ("contact".equalsIgnoreCase(str5)) {
                                            new hz7(LaunchActivity.T(), launchActivity).show();
                                            return true;
                                        } else if ("channel".equalsIgnoreCase(str5)) {
                                            SharedPreferences g1 = cq7.g1();
                                            boolean z3 = e41.a;
                                            v(new x8(0), false);
                                            g1.edit().putBoolean("channel_intro", true).commit();
                                            return true;
                                        } else {
                                            v(new ContactsActivity(yw2.m("destroyAfterSelect", true)), false);
                                            return true;
                                        }
                                    } else if ("post".equalsIgnoreCase(str6)) {
                                        ?? r1 = "video".equalsIgnoreCase(str5);
                                        if ("live".equalsIgnoreCase(str5)) {
                                            r1 = -1;
                                        }
                                        uub D = uub.D(launchActivity, this.b);
                                        if (D.S1 == r1) {
                                            z = true;
                                        } else {
                                            D.S1 = r1;
                                            ?? r2 = D.U0;
                                            if (r2 != 0) {
                                                r2.a(r1);
                                            }
                                            z = true;
                                            if (r1 == 1) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            D.i0(z2, true);
                                            tp2 tp2Var = D.M0;
                                            if (tp2Var != null) {
                                                tp2Var.a(false, true);
                                            }
                                            D.m0(false);
                                        }
                                        D.R(null);
                                        return z;
                                    } else if ("contacts".equalsIgnoreCase(str6)) {
                                        if ("new".equalsIgnoreCase(str5)) {
                                            new hz7(LaunchActivity.T(), launchActivity).show();
                                            return true;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putBoolean("needPhonebook", true);
                                        bundle.putBoolean("needFinishFragment", true);
                                        v(new ContactsActivity(bundle), false);
                                        "search".equalsIgnoreCase(str5);
                                        "sort".equalsIgnoreCase(str5);
                                        if ("invite".equalsIgnoreCase(str5)) {
                                            y("phonebookRow");
                                            return true;
                                        }
                                        return true;
                                    } else if ("addstyle".equalsIgnoreCase(str6)) {
                                        return h(t2.getQueryParameter("slug"));
                                    }
                                }
                                return false;
                            }
                        }
                    }
                } else {
                    if ("ton".equalsIgnoreCase(scheme)) {
                        if (cq7.w1(this.b).r4.B0.f && (pathSegments = (t = t(uri2)).getPathSegments()) != null) {
                            ArrayList arrayList3 = new ArrayList(pathSegments);
                            String authority3 = t.getAuthority();
                            if (!TextUtils.isEmpty(authority3)) {
                                i = 0;
                                arrayList3.add(0, authority3);
                            } else {
                                i = 0;
                            }
                            if (!arrayList3.isEmpty()) {
                                String str7 = (String) arrayList3.get(i);
                                if (arrayList3.size() > 1) {
                                    str4 = (String) arrayList3.get(1);
                                } else {
                                    str4 = null;
                                }
                                if ("transfer".equalsIgnoreCase(str7)) {
                                    if (arrayList3.size() == 2 && WalletEngine2.isValidRecipientAddress(str4)) {
                                        try {
                                            l2 = Long.valueOf(Long.parseLong(t.getQueryParameter("amount")));
                                        } catch (Throwable unused) {
                                            l2 = null;
                                        }
                                        String queryParameter4 = t.getQueryParameter("text");
                                        if (TextUtils.isEmpty(queryParameter4)) {
                                            queryParameter4 = t.getQueryParameter("comment");
                                        }
                                        String s = s(queryParameter4);
                                        boolean booleanQueryParameter = t.getBooleanQueryParameter("encrypted", false);
                                        try {
                                            kgd kgdVar = new kgd(str4);
                                            if (l2 != null && l2.longValue() > 0) {
                                                kgdVar.s = l2.longValue();
                                            }
                                            if (!TextUtils.isEmpty(s)) {
                                                kgdVar.k0 = s;
                                                kgdVar.l0 = booleanQueryParameter;
                                            }
                                            kgdVar.j0 = true;
                                            v(kgdVar, false);
                                            return true;
                                        } catch (Throwable th) {
                                            rk4.g(th, true);
                                        }
                                    }
                                    return true;
                                }
                                return false;
                            }
                            return i;
                        }
                    } else if ("tc".equalsIgnoreCase(scheme)) {
                        return o(uri);
                    }
                    return false;
                }
            } else {
                String host = uri2.getHost();
                if (host != null) {
                    Matcher matcher = LaunchActivity.J1.matcher(host.toLowerCase());
                    boolean find = matcher.find();
                    if ("telegram.me".equalsIgnoreCase(host) || "t.me".equalsIgnoreCase(host) || "telegram.dog".equalsIgnoreCase(host) || find) {
                        if (find) {
                            StringBuilder sb = new StringBuilder("https://t.me/");
                            sb.append(matcher.group(1));
                            String str8 = "";
                            if (TextUtils.isEmpty(uri2.getPath())) {
                                path = "";
                            } else {
                                path = uri2.getPath();
                            }
                            sb.append(path);
                            if (!TextUtils.isEmpty(uri2.getQuery())) {
                                str8 = "?" + uri2.getQuery();
                            }
                            sb.append(str8);
                            uri2 = Uri.parse(sb.toString());
                        }
                        String path2 = uri2.getPath();
                        if (path2 != null && path2.length() > 1) {
                            String substring = path2.substring(1);
                            List<String> pathSegments4 = uri2.getPathSegments();
                            if (pathSegments4 != null && !pathSegments4.isEmpty()) {
                                String str9 = pathSegments4.get(0);
                                if (pathSegments4.size() > 1) {
                                    str = pathSegments4.get(1);
                                } else {
                                    str = null;
                                }
                                if ("sendgrams".equalsIgnoreCase(str9)) {
                                    return l(uri2);
                                }
                                if ("getpremium".equalsIgnoreCase(str9)) {
                                    String queryParameter5 = uri2.getQueryParameter("ref");
                                    if (queryParameter5 != null) {
                                        String lowerCase = queryParameter5.toLowerCase(Locale.ROOT);
                                        if (l.matcher(lowerCase).matches()) {
                                            str3 = y50.i("tme_getpremium_", lowerCase);
                                            v(new PremiumPreviewFragment(0, str3), false);
                                            return true;
                                        }
                                    }
                                    str3 = "tme_getpremium";
                                    v(new PremiumPreviewFragment(0, str3), false);
                                    return true;
                                } else if ("$".equalsIgnoreCase(str9)) {
                                    return i(substring.substring(1));
                                } else {
                                    if ("invoice".equalsIgnoreCase(str9)) {
                                        return i(str);
                                    }
                                    if ("addstyle".equalsIgnoreCase(str9)) {
                                        return h(str);
                                    }
                                    if ("oauth".equalsIgnoreCase(str9)) {
                                        return k(uri2, uri2.getQueryParameter("startapp"));
                                    }
                                    if ("newbot".equalsIgnoreCase(str9)) {
                                        if (pathSegments4.size() >= 2) {
                                            if (pathSegments4.size() >= 3) {
                                                str2 = pathSegments4.get(2);
                                            } else {
                                                str2 = null;
                                            }
                                            j(str, str2, uri2.getQueryParameter("name"));
                                            return true;
                                        }
                                        return true;
                                    } else if ("botinvite".equalsIgnoreCase(str9)) {
                                        if (pathSegments4.size() < 2 || TextUtils.isEmpty(str)) {
                                            return true;
                                        }
                                        p();
                                        cq7.w1(this.b).e2().a(str, null, new jq3(this, (byte) 24));
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }
        }
        return false;
    }

    public final boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TLMethod_aicompose_getTone tLMethod_aicompose_getTone = new TLMethod_aicompose_getTone();
        TL_aicompose.inputAiComposeToneSlug inputaicomposetoneslug = new TL_aicompose.inputAiComposeToneSlug();
        inputaicomposetoneslug.slug = str;
        tLMethod_aicompose_getTone.tone = inputaicomposetoneslug;
        p();
        ConnectionsManager.getInstance(this.b).sendRequestTyped(tLMethod_aicompose_getTone, new oc((byte) 0), new m35(this, (byte) 14));
        return true;
    }

    public final boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        p();
        TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
        tL_inputInvoiceSlug.slug = str;
        tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceSlug;
        this.h = ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_payments_getPaymentForm, new vi5(this, tL_inputInvoiceSlug, str, (byte) 5));
        return true;
    }

    public final void j(String str, String str2, String str3) {
        TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot = new TLRPC.TL_requestPeerTypeCreateBot();
        tL_requestPeerTypeCreateBot.bot_managed = true;
        if (!TextUtils.isEmpty(str3)) {
            tL_requestPeerTypeCreateBot.flags |= 2;
            tL_requestPeerTypeCreateBot.suggested_name = str3;
        }
        if (!TextUtils.isEmpty(str2)) {
            tL_requestPeerTypeCreateBot.flags |= 4;
            tL_requestPeerTypeCreateBot.suggested_username = str2;
        }
        e T = LaunchActivity.T();
        if (T != null && T.getContext() != null) {
            p();
            TLRPC.User[] userArr = {null};
            cq7.w1(this.b).e2().a(str, null, new se(this, userArr, new ti5(this, T, userArr, tL_requestPeerTypeCreateBot, (byte) 11), (byte) 26));
        }
    }

    public final boolean k(Uri uri, String str) {
        if (!this.d) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        p();
        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = new TLMethod_messages_requestUrlAuth();
        tLMethod_messages_requestUrlAuth.flags |= 4;
        tLMethod_messages_requestUrlAuth.url = uri.toString();
        ConnectionsManager.getInstance(this.b).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc((byte) 0), new cj2(this, tLMethod_messages_requestUrlAuth, (byte) 27));
        return true;
    }

    public final boolean l(Uri uri) {
        Uri uri2;
        long j;
        if (!cq7.w1(this.b).r4.B0.f) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && !pathSegments.isEmpty() && "stake".equalsIgnoreCase((String) bs1.n(1, pathSegments))) {
            n();
            return true;
        }
        String queryParameter = uri.getQueryParameter("startapp");
        if (queryParameter != null && queryParameter.startsWith("tonconnect-")) {
            String replace = queryParameter.substring(11).replace("--", "%").replace("__", "=").replace("-", "&").replace("%5F", "_").replace("%2D", "-").replace("%2E", ".");
            uri2 = Uri.parse("tc://connect?" + replace);
        } else {
            uri2 = null;
        }
        if (uri2 != null) {
            o(uri2);
            return true;
        }
        String queryParameter2 = uri.getQueryParameter("to");
        String queryParameter3 = uri.getQueryParameter("amount");
        String queryParameter4 = uri.getQueryParameter("text");
        if (TextUtils.isEmpty(queryParameter4)) {
            queryParameter4 = uri.getQueryParameter("comment");
        }
        String s = s(queryParameter4);
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("encrypted", false);
        if (queryParameter3 != null) {
            if (!TextUtils.isEmpty(queryParameter2) && queryParameter3.matches("[0-9]+(?:\\.[0-9]+)?")) {
                try {
                    j = new BigDecimal(queryParameter3).movePointRight(9).longValueExact();
                } catch (ArithmeticException | NumberFormatException unused) {
                }
            }
            return true;
        }
        j = 0;
        long j2 = j;
        if (TextUtils.isEmpty(queryParameter2)) {
            v(new ycd(), false);
            return true;
        }
        if (!queryParameter2.startsWith("@") && !queryParameter2.matches("[a-zA-Z0-9_]{1,32}")) {
            if (WalletEngine2.isValidRecipientAddress(queryParameter2)) {
                kgd kgdVar = new kgd(queryParameter2);
                kgdVar.s = j2;
                kgdVar.k0 = s;
                kgdVar.l0 = booleanQueryParameter;
                kgdVar.j0 = true;
                v(kgdVar, false);
                return true;
            }
        } else {
            if (queryParameter2.startsWith("@")) {
                queryParameter2 = queryParameter2.substring(1);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                tLMethod_contacts_resolveUsername.username = queryParameter2;
                p();
                this.h = ConnectionsManager.getInstance(this.b).sendRequest(tLMethod_contacts_resolveUsername, new gl7(this, j2, s, booleanQueryParameter));
                return true;
            }
        }
        return true;
    }

    public final boolean m(java.util.List r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij6.m(java.util.List):boolean");
    }

    public final void n() {
        hf5 e = hf5.e(this.b);
        if (m != null) {
            return;
        }
        if (!e.h()) {
            c F = c.F(this.b);
            if (cq7.w1(this.b).r4.F0.f && !F.R() && !(F.e instanceof TL_wallet.TL_walletStateEmpty)) {
                h56 h56Var = new h56(this, r4, new ej6(this, (byte) 1), (byte) 15);
                h56 h56Var2 = new h56(this, r4, h56Var, (byte) 16);
                Runnable[] runnableArr = {h56Var2};
                m = h56Var2;
                this.i = h56Var2;
                p();
                F.H0(runnableArr[0]);
                cn.h3(h56Var, 5000L);
                return;
            }
            v(new ycd(), false);
            return;
        }
        mc6 mc6Var = new mc6(this, e, (byte) 14);
        SharedPreferences sharedPreferences = cq7.w1(this.b).d4;
        e T = LaunchActivity.T();
        if (!sharedPreferences.getBoolean("walletStakeLinkIntroShown", false) && T != null && T.getContext() != null) {
            if (e.d() == null) {
                v28 f = v28.f(this.b);
                h56 h56Var3 = new h56(this, r0, new h56(f, r4, mc6Var, (byte) 13), (byte) 15);
                h56 h56Var4 = new h56(this, r0, h56Var3, (byte) 16);
                Object[] objArr = {h56Var4};
                m = h56Var4;
                this.i = h56Var4;
                p();
                dh5 dh5Var = new dh5(e, f, r4, objArr[0], (byte) 1);
                r28[] r28VarArr = {dh5Var};
                f.a(dh5Var, v28.k4);
                e.j(false);
                cn.h3(h56Var3, 5000L);
                return;
            }
            sharedPreferences.edit().putBoolean("walletStakeLinkIntroShown", true).apply();
            dhd.i(T.getContext(), this.b, T.getResourceProvider(), mc6Var);
            return;
        }
        mc6Var.run();
    }

    public final boolean o(Uri uri) {
        Uri t = t(uri);
        List<String> pathSegments = t.getPathSegments();
        if (pathSegments != null) {
            ArrayList arrayList = new ArrayList(pathSegments);
            String authority = t.getAuthority();
            if (!TextUtils.isEmpty(authority)) {
                arrayList.add(0, authority);
            }
            if (arrayList.isEmpty() || "connect".equalsIgnoreCase((String) arrayList.get(0))) {
                try {
                    if ("2".equals(t.getQueryParameter("v"))) {
                        String queryParameter = t.getQueryParameter("id");
                        String queryParameter2 = t.getQueryParameter("r");
                        String queryParameter3 = t.getQueryParameter("trace_id");
                        String queryParameter4 = t.getQueryParameter("e");
                        String queryParameter5 = t.getQueryParameter("ret");
                        String str = (queryParameter5 == null || !q(queryParameter5)) ? "back" : "back";
                        if (queryParameter2 == null) {
                            if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter3)) {
                                p();
                                w(queryParameter, 0, queryParameter3, str);
                                return true;
                            }
                        } else {
                            String string = new JSONObject(queryParameter2).getString("manifestUrl");
                            p();
                            c F = c.F(this.b);
                            F.H0(new lq0(this, F, queryParameter, string, queryParameter2, queryParameter3, queryParameter4, str, (byte) 6));
                            return false;
                        }
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    return false;
                }
            }
        }
        return false;
    }

    public final void p() {
        if (!this.f && !this.g) {
            j31 j31Var = this.c;
            if (j31Var == null) {
                ef efVar = this.e;
                if (efVar == null) {
                    efVar = new ef(3, null, this.a);
                    this.e = efVar;
                }
                efVar.setOnCancelListener(new yu0(this, (byte) 11));
                this.e.r(300L);
            } else {
                j31Var.b = new ej6(this, (byte) 0);
                j31Var.d();
            }
            this.f = true;
        }
    }

    public final void u(e eVar) {
        v(eVar, false);
    }

    public final void v(e eVar, boolean z) {
        LaunchActivity launchActivity = this.a;
        launchActivity.v0(eVar, z, false);
        if (cn.S1()) {
            launchActivity.s0.W(true, true);
            launchActivity.u0.W(true, true);
        }
    }

    public final void w(String str, int i, String str2, String str3) {
        if (!this.k) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                tonconnectgetpending.dapp_client_id = str;
                this.h = ConnectionsManager.getInstance(this.b).sendRequestTyped(tonconnectgetpending, new oc((byte) 0), new hg5(this, str, str2, str3, i));
                return;
            }
        }
        c();
    }

    public final void x(String str) {
        LaunchActivity launchActivity = this.a;
        if (!launchActivity.isFinishing() && !launchActivity.isDestroyed() && !"none".equals(str)) {
            if ("back".equals(str)) {
                if (this.d) {
                    launchActivity.moveTaskToBack(true);
                    return;
                }
                return;
            }
            k31.w(launchActivity, str, false);
        }
    }

    public final void y(String str) {
        cn.j3(this.a.O(), str);
    }
}
