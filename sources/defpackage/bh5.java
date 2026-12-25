package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Base64;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.Objects;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.tlgen.TLMethod_wallet_tonConnectGetSessions;
import org.telegram.tlgen.TLMethod_wallet_tonConnectSubmitResponse;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class bh5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public xg5 g;
    public boolean h;

    public bh5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new oc((byte) 0), new m35(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return uo6.M0(2131742332, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.az7 D(android.content.Context r30, final int r31, final defpackage.wg5 r32, final org.telegram.tgnet.TLRPC.TL_urlAuthResultRequest r33, final defpackage.z6c r34, final defpackage.pg5 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh5.D(android.content.Context, int, wg5, org.telegram.tgnet.TLRPC$TL_urlAuthResultRequest, z6c, pg5, java.lang.Runnable):az7");
    }

    public static LinearLayout F(Context context, String str, z6c z6cVar) {
        LinearLayout j = hd9.j(context, 1);
        int M = cn.M(16.0f);
        int i = d7c.X5;
        ShapeDrawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        j.setBackground(Z);
        f8c.j(j, Z, M2, null, z6cVar);
        tr5 tr5Var = new tr5(context, z6cVar);
        tr5Var.setText(str);
        j.addView(tr5Var, eff.o(-1, -2));
        return j;
    }

    public static void G(String str, JSONObject jSONObject) {
        H(str, jSONObject);
        String x = x("type", jSONObject);
        char c = 65535;
        switch (x.hashCode()) {
            case -1388966911:
                if (x.equals("binary")) {
                    c = 0;
                    break;
                }
                break;
            case 3049826:
                if (x.equals("cell")) {
                    c = 1;
                    break;
                }
                break;
            case 3556653:
                if (x.equals("text")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                String x2 = x("bytes", jSONObject);
                if (x2.matches("[A-Za-z0-9+/]*={0,2}") && Base64.encodeToString(Base64.decode(x2, 2), 2).replace("=", "").equals(x2.replace("=", ""))) {
                    return;
                }
                to6.k("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    to6.k("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                to6.k("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            to6.k("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            to6.k("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh5.I(org.json.JSONObject, java.lang.String, int):void");
    }

    public static SpannableStringBuilder a(long j) {
        String u = c.u(j, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u);
        int indexOf = u.indexOf(46);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6875f), indexOf, spannableStringBuilder.length(), 33);
        }
        if (spannableStringBuilder.length() == 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != 'x') {
            spannableStringBuilder.append((CharSequence) " x");
        }
        nr2 nr2Var = new nr2(2131232859, 2);
        nr2Var.d = false;
        nr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, z6c z6cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(12.0f), cn.M(5.0f), cn.M(12.0f), cn.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(2131231970);
        imageView.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        linearLayout.addView(imageView, eff.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        k09.w(textView, 1, 16.0f);
        int i = d7c.A6;
        f8c.X(textView, i, z6cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = eff.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = hd9.k(context, 1, 14.0f);
            f8c.X(k, d7c.t6, z6cVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, eff.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            qg7 qg7Var = new qg7(0, false, false, null);
            qg7Var.x = false;
            qg7Var.w = Integer.valueOf(d7c.u0(d7c.Sl, z6cVar));
            textView2.setBackground(qg7Var);
            textView2.setPadding(cn.M(19.0f), cn.M(9.0f), cn.M(15.0f), cn.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            f8c.X(textView2, i, z6cVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, eff.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, eff.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(cn.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = d7c.dk;
            }
            f8c.X(textView3, i, z6cVar);
            linearLayout.addView(textView3, eff.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id != null) {
            JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
            Object obj = jSONObject.get("id");
            if ((obj instanceof String) && ((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
                try {
                    String string = jSONObject.getString("method");
                    JSONArray jSONArray = jSONObject.getJSONArray("params");
                    if ("disconnect".equals(string)) {
                        if (jSONArray.length() != 0) {
                            throw new IllegalArgumentException("Disconnect takes no parameters");
                        }
                    } else if (!"sendTransaction".equals(string) && !"signMessage".equals(string)) {
                        if ("signData".equals(string)) {
                            if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                                JSONObject jSONObject2 = new JSONObject(jSONArray.getString(0));
                                G(str, jSONObject2);
                                jSONObject.put("data", jSONObject2);
                            } else {
                                throw new IllegalArgumentException("Expected one JSON data parameter");
                            }
                        } else {
                            jSONObject.put("errorCode", 400).put("errorMessage", "Method is not supported");
                        }
                    } else if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                        JSONObject jSONObject3 = new JSONObject(jSONArray.getString(0));
                        I(jSONObject3, str, i);
                        jSONObject.put("transaction", jSONObject3);
                    } else {
                        throw new IllegalArgumentException("Expected one JSON transaction parameter");
                    }
                } catch (Exception e) {
                    jSONObject.put("errorCode", 1).put("errorMessage", e.getMessage());
                }
                if (tonconnectsession.closed || tonconnectsession.closing || tonconnectsession.pending || tonconnectsession.manifest == null) {
                    jSONObject.put("errorCode", 100).put("errorMessage", "Unknown app");
                }
                return jSONObject;
            }
            to6.k("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        to6.k("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, z6c z6cVar) {
        TextView textView = new TextView(context);
        k09.w(textView, 1, 14.0f);
        f8c.X(textView, d7c.xi, z6cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        rk4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new nr2(2131232858, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) uo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = k09.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            rk4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        to6.k("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, z6c z6cVar, bj6 bj6Var) {
        c F = c.F(i);
        bh5 bh5Var = F.g;
        hg5 hg5Var = new hg5(context, i, F, z6cVar, bj6Var);
        if (!bh5Var.h && bh5Var.g == null) {
            String string = cq7.w1(bh5Var.a).d4.getString(k(j, i2), null);
            if (string != null) {
                bh5Var.h = true;
                fe5 fe5Var = new fe5(bh5Var, hg5Var, (byte) 6);
                try {
                    bh5Var.E(j, i2, new JSONObject(string), fe5Var);
                    return;
                } catch (Exception e) {
                    fe5Var.a(h("restore response", e));
                    return;
                }
            }
            bh5Var.h = true;
            bh5Var.b.H0(new vk7(bh5Var, j, hg5Var, i2, (byte) 6));
            return;
        }
        hg5Var.a(null, "A TON Connect request is already open");
    }

    public static yg5 r(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (str3.equals(jSONObject.getString("manifestUrl"))) {
            String n = n(str3);
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
                return s(ue5Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
            }
            to6.k("Manifest domain does not match the connection request");
            return null;
        }
        to6.k("Manifest URL changed");
        return null;
    }

    public static yg5 s(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        ue5 ue5Var2 = ue5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (tonconnectchallenge != null) {
                z = true;
            } else {
                z = false;
            }
            String str7 = "account";
            JSONObject put = jSONObject2.put("account", z);
            HashSet hashSet = new HashSet();
            int i3 = 0;
            while (true) {
                String str8 = "ton_proof";
                TL_wallet.walletOwnershipProof walletownershipproof = null;
                String str9 = "ton_addr";
                if (i3 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    int i4 = i3;
                    if (hashSet.add(jSONObject3.getString("name"))) {
                        if ("ton_addr".equals(jSONObject3.getString("name")) && jSONObject3.has("network") && !"-239".equals(jSONObject3.getString("network"))) {
                            to6.k("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                to6.k("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        to6.k("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (tonconnectchallenge != null) {
                        put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(ue5Var2, tonconnectsession, str, bArr, put);
                    if (tonconnectchallenge == null) {
                        return new yg5(jSONObject4);
                    }
                    if (tonconnectchallenge.event_id >= 0) {
                        JSONArray jSONArray3 = new JSONArray();
                        int i5 = 0;
                        while (i5 < jSONArray2.length()) {
                            JSONObject jSONObject5 = jSONArray2.getJSONObject(i5);
                            String string = jSONObject5.getString("name");
                            if (str9.equals(string)) {
                                jSONArray3.put(jSONObject4.getJSONObject(str7));
                                jSONObject = jSONObject4;
                                str4 = str9;
                                i2 = i5;
                                str5 = str7;
                                str6 = str8;
                            } else if (str8.equals(string)) {
                                String string2 = jSONObject5.getString("payload");
                                str4 = str9;
                                i2 = i5;
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(ue5Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                                str5 = str7;
                                TL_wallet.walletOwnershipProof walletownershipproof2 = new TL_wallet.walletOwnershipProof();
                                walletownershipproof2.timestamp = i;
                                str6 = str8;
                                jSONObject = jSONObject4;
                                walletownershipproof2.signature = Base64.decode(jSONObject6.getString("signature"), 2);
                                jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject6.getString("signature"))));
                                walletownershipproof = walletownershipproof2;
                            } else {
                                jSONObject = jSONObject4;
                                str4 = str9;
                                i2 = i5;
                                str5 = str7;
                                str6 = str8;
                                jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                            }
                            i5 = i2 + 1;
                            ue5Var2 = ue5Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", e41.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        yg5 yg5Var = new yg5(jSONObject8);
                        yg5Var.d = walletownershipproof;
                        return yg5Var;
                    }
                    to6.k("Invalid connect event ID");
                    return null;
                } else {
                    to6.k("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            to6.k("Empty connect request");
            return null;
        }
    }

    public static yg5 t(ue5 ue5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j >= 0 && tonconnectsession.client_id != null) {
            return new yg5(WalletEngine2.tonConnectCrypto(ue5Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        to6.k("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, z6c z6cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        f8c.X(textView, d7c.A6, z6cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(wg5 wg5Var) {
        if (wg5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(wg5Var.a).getJSONArray("items");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if ("ton_proof".equals(jSONArray.getJSONObject(i).optString("name"))) {
                        return true;
                    }
                }
            } catch (Exception e) {
                h("read proof request", e);
            }
        }
        return false;
    }

    public static String x(String str, JSONObject jSONObject) {
        Object obj = jSONObject.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        to6.k(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        String j;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = k09.p("[gram-wallet] TON Connect ", str, ": ");
        if (tL_error == null) {
            j = "";
        } else {
            j = bxb.j(new StringBuilder("code="), tL_error.code, " ");
        }
        p.append(j);
        p.append(str2);
        rk4.d(p.toString());
        return str2;
    }

    public final boolean A(xg5 xg5Var) {
        if (!xg5Var.q) {
            String str = xg5Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.A()) && Arrays.equals(xg5Var.g, cVar.G())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(xg5 xg5Var, ue5 ue5Var, cxc cxcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(xg5Var);
            int i = xg5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = xg5Var.a;
            if (A && !i(xg5Var)) {
                String string = cq7.w1(this.a).d4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = new TLMethod_wallet_sendTransfer();
                        tLMethod_wallet_sendTransfer.user_id = new TLRPC.TL_inputUserEmpty();
                        tLMethod_wallet_sendTransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        tLMethod_wallet_sendTransfer.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new oc((byte) 0), new op1(this, cxcVar, xg5Var, ue5Var, tLMethod_wallet_sendTransfer, (byte) 5));
                        return;
                    } catch (Exception e) {
                        cxcVar.a(h("restore transfer", e));
                        return;
                    }
                }
                ah5 ah5Var = xg5Var.f;
                walletEngine2.prepareTonConnectTransfer(ue5Var, ah5Var, "ton-connect:" + tonconnectsession.id + ":" + i, new ix0(this, xg5Var, ue5Var, cxcVar, (byte) 9));
                return;
            }
        }
        y(xg5Var, ue5Var, null, 0, "Wallet unavailable or request expired", cxcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, cxc cxcVar) {
        TLMethod_wallet_tonConnectSubmitResponse tLMethod_wallet_tonConnectSubmitResponse = new TLMethod_wallet_tonConnectSubmitResponse();
        tLMethod_wallet_tonConnectSubmitResponse.session_id = j;
        tLMethod_wallet_tonConnectSubmitResponse.msg_id = i;
        tLMethod_wallet_tonConnectSubmitResponse.trace_id = jSONObject.optString("traceId", null);
        tLMethod_wallet_tonConnectSubmitResponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitResponse, new oc((byte) 0), new ii(this, cxcVar, jSONObject, j, i));
    }

    public final boolean c(wg5 wg5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = wg5Var.e;
        if (!tonconnectsession2.closed && !tonconnectsession2.closing && tonconnectsession2.manifest_error == null && (tonconnectmanifest = tonconnectsession2.manifest) != null && Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) && Objects.equals(wg5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            TLRPC.WebDocument webDocument = wg5Var.e.manifest.icon;
            TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
            if ((webDocument == webDocument2 || (webDocument != null && webDocument2 != null && Objects.equals(webDocument.url, webDocument2.url))) && Arrays.equals(wg5Var.e.nonce, tonconnectsession.nonce)) {
                c cVar = this.b;
                if (str.equals(cVar.A()) && Arrays.equals(bArr, cVar.G())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void d(int i, long j, cxc cxcVar) {
        long j2 = i;
        cq7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        xg5 xg5Var = this.g;
        if (xg5Var != null && xg5Var.a.id == j && xg5Var.b == i) {
            xg5Var.n = true;
        }
        cxcVar.a(null);
    }

    public final void e(xg5 xg5Var, boolean z, cxc cxcVar) {
        boolean z2 = xg5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = xg5Var.a;
        if (z2) {
            return;
        }
        if (!xg5Var.n && !i(xg5Var) && A(xg5Var) && (z || xg5Var.l >= 0 || "disconnect".equals(xg5Var.e) || xg5Var.p)) {
            xg5Var.m = true;
            se seVar = new se(this, xg5Var, cxcVar, (byte) 24);
            String string = cq7.w1(this.a).d4.getString(k(tonconnectsession.id, xg5Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(tonconnectsession.id, xg5Var.b, new JSONObject(string), seVar);
                    } catch (Exception e) {
                        e = e;
                        seVar = seVar;
                        seVar.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.H(true, false, false, new ge5(this, seVar, xg5Var, z, (byte) 1));
            }
        } else {
            cxcVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(xg5 xg5Var) {
        long currentTime = this.f.getCurrentTime();
        if (xg5Var.c > currentTime) {
            ah5 ah5Var = xg5Var.f;
            if (ah5Var != null) {
                long j = ah5Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(TL_wallet.tonConnectSession tonconnectsession, String str, ea2 ea2Var) {
        if (!this.c.remove(Long.valueOf(tonconnectsession.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new cg5(tonconnectsession, (byte) 1));
            this.b.Z();
        }
        ea2Var.a(str);
    }

    public final void o(int i, long j) {
        xg5 xg5Var = this.g;
        if (xg5Var != null && xg5Var.a.id == j && xg5Var.b == i && !xg5Var.m) {
            xg5Var.n = true;
            Runnable runnable = xg5Var.r;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void p(TL_wallet.tonConnectSession tonconnectsession) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectManifest tonconnectmanifest2;
        TLRPC.WebDocument webDocument;
        TLRPC.WebDocument webDocument2;
        cg5 cg5Var = new cg5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, cg5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        xg5 xg5Var = this.g;
        if (xg5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = xg5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                xg5Var.q = true;
                o(xg5Var.b, tonconnectsession.id);
            }
        }
        v28.f(this.a).k(v28.i4, this.b, tonconnectsession);
    }

    public final void u(xg5 xg5Var) {
        xg5Var.r = null;
        if (!xg5Var.m && this.g == xg5Var) {
            this.g = null;
        }
    }

    public final void y(xg5 xg5Var, ue5 ue5Var, Object obj, int i, String str, cxc cxcVar) {
        Utilities.e.b(new rv(this, xg5Var, i, obj, str, ue5Var, cxcVar, (byte) 6));
    }
}
