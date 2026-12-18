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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class bi6 {
    public static final Pattern l = Pattern.compile("^[a-z0-9_]{1,32}$");
    public static t46 m;
    public final LaunchActivity a;
    public final int b;
    public final k21 c;
    public final boolean d;
    public ee e;
    public boolean f;
    public boolean g;
    public int h = -1;
    public t46 i;
    public tj7 j;
    public boolean k;

    public bi6(LaunchActivity launchActivity, int i, k21 k21Var, boolean z) {
        this.a = launchActivity;
        this.b = i;
        this.c = k21Var;
        this.d = z;
    }

    public static d51 d() {
        e S = LaunchActivity.S();
        if (S == null) {
            return d51.Y();
        }
        return d51.b0(S);
    }

    public static boolean q(java.lang.String r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi6.q(java.lang.String):boolean");
    }

    public static boolean r(java.lang.String r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi6.r(java.lang.String):boolean");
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
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed() && LaunchActivity.K1 && !hwa.w && !hwa.B && ztc.w0 == this.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void b() {
        t46 t46Var = this.i;
        if (t46Var != null && m == t46Var) {
            m = null;
        }
        this.k = true;
        tj7 tj7Var = this.j;
        if (tj7Var != null) {
            cm.r(tj7Var);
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
        ee eeVar = this.e;
        if (eeVar != null) {
            eeVar.dismiss();
        }
        k21 k21Var = this.c;
        if (k21Var != null) {
            k21Var.b();
        }
        this.g = true;
    }

    public final aw5 e() {
        return this.a.N();
    }

    public final ztc f() {
        return ztc.h(this.b);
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
            pj4.b("link manager handle " + uri2);
            String scheme = uri2.getScheme();
            if ("tonsite".equalsIgnoreCase(scheme)) {
                l21.r(this.a, uri2, true, true);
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
                                ep7.s1(this.b).a2().a(queryParameter, null, new gp3(this, (byte) 23));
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
                                            v(new xn5(new Bundle()), false);
                                            return true;
                                        } else if ("contact".equalsIgnoreCase(str5)) {
                                            new jy7(LaunchActivity.S(), launchActivity).show();
                                            return true;
                                        } else if ("channel".equalsIgnoreCase(str5)) {
                                            SharedPreferences e1 = ep7.e1();
                                            boolean z3 = g31.a;
                                            v(new x8(0), false);
                                            e1.edit().putBoolean("channel_intro", true).commit();
                                            return true;
                                        } else {
                                            v(new ContactsActivity(xv2.m("destroyAfterSelect", true)), false);
                                            return true;
                                        }
                                    } else if ("post".equalsIgnoreCase(str6)) {
                                        ?? r1 = "video".equalsIgnoreCase(str5);
                                        if ("live".equalsIgnoreCase(str5)) {
                                            r1 = -1;
                                        }
                                        qtb D = qtb.D(launchActivity, this.b);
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
                                            to2 to2Var = D.M0;
                                            if (to2Var != null) {
                                                to2Var.a(false, true);
                                            }
                                            D.m0(false);
                                        }
                                        D.R(null);
                                        return z;
                                    } else if ("contacts".equalsIgnoreCase(str6)) {
                                        if ("new".equalsIgnoreCase(str5)) {
                                            new jy7(LaunchActivity.S(), launchActivity).show();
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
                        if (ep7.s1(this.b).q4.x0.f && (pathSegments = (t = t(uri2)).getPathSegments()) != null) {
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
                                            ffd ffdVar = new ffd(str4);
                                            if (l2 != null && l2.longValue() > 0) {
                                                ffdVar.s = l2.longValue();
                                            }
                                            if (!TextUtils.isEmpty(s)) {
                                                ffdVar.k0 = s;
                                                ffdVar.l0 = booleanQueryParameter;
                                            }
                                            ffdVar.j0 = true;
                                            v(ffdVar, false);
                                            return true;
                                        } catch (Throwable th) {
                                            pj4.g(th, true);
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
                    Matcher matcher = LaunchActivity.H1.matcher(host.toLowerCase());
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
                                            str3 = y40.i("tme_getpremium_", lowerCase);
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
                                        ep7.s1(this.b).a2().a(str, null, new gp3(this, (byte) 23));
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
        TL_aicompose.getTone gettone = new TL_aicompose.getTone();
        TL_aicompose.inputAiComposeToneSlug inputaicomposetoneslug = new TL_aicompose.inputAiComposeToneSlug();
        inputaicomposetoneslug.slug = str;
        gettone.tone = inputaicomposetoneslug;
        p();
        ConnectionsManager.getInstance(this.b).sendRequestTyped(gettone, new tc((byte) 0), new k25(this, (byte) 14));
        return true;
    }

    public final boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        p();
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
        tL_inputInvoiceSlug.slug = str;
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceSlug;
        this.h = ConnectionsManager.getInstance(this.b).sendRequest(tL_payments_getPaymentForm, new sh5(this, tL_inputInvoiceSlug, str, (byte) 5));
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
        e S = LaunchActivity.S();
        if (S != null && S.getContext() != null) {
            p();
            TLRPC.User[] userArr = {null};
            ep7.s1(this.b).a2().a(str, null, new sd(this, userArr, new yf5(this, S, userArr, tL_requestPeerTypeCreateBot, (byte) 13), (byte) 26));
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
        TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = new TLRPC.TL_messages_requestUrlAuth();
        tL_messages_requestUrlAuth.flags |= 4;
        tL_messages_requestUrlAuth.url = uri.toString();
        ConnectionsManager.getInstance(this.b).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new ai2(this, tL_messages_requestUrlAuth, (byte) 25));
        return true;
    }

    public final boolean l(Uri uri) {
        Uri uri2;
        long j;
        if (!ep7.s1(this.b).q4.x0.f) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && !pathSegments.isEmpty() && "stake".equalsIgnoreCase((String) fr1.n(1, pathSegments))) {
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
            v(new vbd(), false);
            return true;
        }
        if (!queryParameter2.startsWith("@") && !queryParameter2.matches("[a-zA-Z0-9_]{1,32}")) {
            if (WalletEngine2.isValidRecipientAddress(queryParameter2)) {
                ffd ffdVar = new ffd(queryParameter2);
                ffdVar.s = j2;
                ffdVar.k0 = s;
                ffdVar.l0 = booleanQueryParameter;
                ffdVar.j0 = true;
                v(ffdVar, false);
                return true;
            }
        } else {
            if (queryParameter2.startsWith("@")) {
                queryParameter2 = queryParameter2.substring(1);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = queryParameter2;
                p();
                this.h = ConnectionsManager.getInstance(this.b).sendRequest(tL_contacts_resolveUsername, new jk7(this, j2, s, booleanQueryParameter));
                return true;
            }
        }
        return true;
    }

    public final boolean m(java.util.List r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi6.m(java.util.List):boolean");
    }

    public final void n() {
        ce5 c = ce5.c(this.b);
        if (m != null) {
            return;
        }
        if (!c.e()) {
            c D = c.D(this.b);
            if (ep7.s1(this.b).q4.B0.f && !D.P() && !(D.e instanceof TL_wallet.TL_walletStateEmpty)) {
                t46 t46Var = new t46(this, r4, new xh6(this, (byte) 1), (byte) 13);
                t46 t46Var2 = new t46(this, r4, t46Var, (byte) 14);
                Runnable[] runnableArr = {t46Var2};
                m = t46Var2;
                this.i = t46Var2;
                p();
                D.E0(runnableArr[0]);
                cm.g3(t46Var, 5000L);
                return;
            }
            v(new vbd(), false);
            return;
        }
        xb6 xb6Var = new xb6(this, c, (byte) 12);
        SharedPreferences sharedPreferences = ep7.s1(this.b).d4;
        e S = LaunchActivity.S();
        if (!sharedPreferences.getBoolean("walletStakeLinkIntroShown", false) && S != null && S.getContext() != null) {
            if (c.b() == null) {
                v18 f = v18.f(this.b);
                t46 t46Var3 = new t46(this, r0, new t46(f, r4, xb6Var, (byte) 11), (byte) 13);
                t46 t46Var4 = new t46(this, r0, t46Var3, (byte) 14);
                Object[] objArr = {t46Var4};
                m = t46Var4;
                this.i = t46Var4;
                p();
                zf5 zf5Var = new zf5(c, f, r4, objArr[0], (byte) 1);
                r18[] r18VarArr = {zf5Var};
                f.a(zf5Var, v18.g4);
                c.g(false);
                cm.g3(t46Var3, 5000L);
                return;
            }
            sharedPreferences.edit().putBoolean("walletStakeLinkIntroShown", true).apply();
            yfd.i(S.getContext(), this.b, S.getResourceProvider(), xb6Var);
            return;
        }
        xb6Var.run();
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
                            c D = c.D(this.b);
                            D.E0(new mp0(this, D, queryParameter, string, queryParameter2, queryParameter3, queryParameter4, str, (byte) 6));
                            return false;
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return false;
                }
            }
        }
        return false;
    }

    public final void p() {
        if (!this.f && !this.g) {
            k21 k21Var = this.c;
            if (k21Var == null) {
                ee eeVar = this.e;
                if (eeVar == null) {
                    eeVar = new ee(3, null, this.a);
                    this.e = eeVar;
                }
                eeVar.setOnCancelListener(new zt0(this, (byte) 11));
                this.e.r(300L);
            } else {
                k21Var.b = new xh6(this, (byte) 0);
                k21Var.d();
            }
            this.f = true;
        }
    }

    public final void u(e eVar) {
        v(eVar, false);
    }

    public final void v(e eVar, boolean z) {
        LaunchActivity launchActivity = this.a;
        launchActivity.u0(eVar, z, false);
        if (cm.R1()) {
            launchActivity.s0.V(true, true);
            launchActivity.u0.V(true, true);
        }
    }

    public final void w(String str, int i, String str2, String str3) {
        if (!this.k) {
            LaunchActivity launchActivity = this.a;
            if (!launchActivity.isFinishing() && !launchActivity.isDestroyed()) {
                TL_wallet.tonConnectGetPending tonconnectgetpending = new TL_wallet.tonConnectGetPending();
                tonconnectgetpending.dapp_client_id = str;
                this.h = ConnectionsManager.getInstance(this.b).sendRequestTyped(tonconnectgetpending, new tc((byte) 0), new bf5(this, str, str2, str3, i));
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
            l21.w(launchActivity, str, false);
        }
    }

    public final void y(String str) {
        cm.i3(this.a.N(), str);
    }
}
