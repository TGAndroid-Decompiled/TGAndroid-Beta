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
public final class pb5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public lb5 g;
    public boolean h;

    public pb5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new TLMethod_wallet_tonConnectGetSessions(), new tc((byte) 0), new ny4(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return wi6.M0(2131742360, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.ct7 D(android.content.Context r30, final int r31, final defpackage.kb5 r32, final org.telegram.tgnet.TLRPC.TL_urlAuthResultRequest r33, final defpackage.k0c r34, final defpackage.db5 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.D(android.content.Context, int, kb5, org.telegram.tgnet.TLRPC$TL_urlAuthResultRequest, k0c, db5, java.lang.Runnable):ct7");
    }

    public static LinearLayout F(Context context, String str, k0c k0cVar) {
        LinearLayout i = nu9.i(context, 1);
        int M = bm.M(16.0f);
        int i2 = p0c.X5;
        ShapeDrawable Z = p0c.Z(M, p0c.u0(i2, k0cVar));
        n1c M2 = r1c.M(i2);
        i.setBackground(Z);
        r1c.j(i, Z, M2, null, k0cVar);
        jm5 jm5Var = new jm5(context, k0cVar);
        jm5Var.setText(str);
        i.addView(jm5Var, n6f.o(-1, -2));
        return i;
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
                vi6.i("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    vi6.i("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                vi6.i("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            vi6.i("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            vi6.i("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pb5.I(org.json.JSONObject, java.lang.String, int):void");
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
        gp2 gp2Var = new gp2(2131232858, 2);
        gp2Var.d = false;
        gp2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, k0c k0cVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(12.0f), bm.M(5.0f), bm.M(12.0f), bm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(2131231969);
        imageView.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        linearLayout.addView(imageView, n6f.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 16.0f);
        int i = p0c.A6;
        r1c.X(textView, i, k0cVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = n6f.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView2 = new TextView(context);
            textView2.setTextSize(1, 14.0f);
            r1c.X(textView2, p0c.t6, k0cVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setText(charSequence2);
            linearLayout2.addView(textView2, n6f.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView3 = new TextView(context);
            eb7 eb7Var = new eb7(0, false, false, null);
            eb7Var.x = false;
            eb7Var.w = Integer.valueOf(p0c.u0(p0c.Sl, k0cVar));
            textView3.setBackground(eb7Var);
            textView3.setPadding(bm.M(19.0f), bm.M(9.0f), bm.M(15.0f), bm.M(8.0f));
            textView3.setTextSize(1, 15.0f);
            r1c.X(textView3, i, k0cVar);
            textView3.setMaxLines(2);
            textView3.setText(str);
            linearLayout2.addView(textView3, n6f.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, n6f.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView4 = new TextView(context);
            textView4.setTypeface(bm.o());
            textView4.setTextSize(1, 14.0f);
            textView4.setGravity(21);
            textView4.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = p0c.dk;
            }
            r1c.X(textView4, i, k0cVar);
            linearLayout.addView(textView4, n6f.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, byte[] bArr2, int i) {
        if (tonconnectsession.client_id != null) {
            JSONObject jSONObject = new JSONObject(WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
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
            vi6.i("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        vi6.i("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, k0c k0cVar) {
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 14.0f);
        r1c.X(textView, p0c.xi, k0cVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        zf4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new gp2(2131232857, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) wi6.M0(2131749205, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = vu8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            zf4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        vi6.i("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, k0c k0cVar, cd6 cd6Var) {
        c F = c.F(i);
        pb5 pb5Var = F.g;
        ua5 ua5Var = new ua5(context, i, F, k0cVar, cd6Var);
        if (!pb5Var.h && pb5Var.g == null) {
            String string = pk7.u1(pb5Var.a).a4.getString(k(j, i2), null);
            if (string != null) {
                pb5Var.h = true;
                w85 w85Var = new w85(pb5Var, ua5Var, (byte) 5);
                try {
                    pb5Var.E(j, i2, new JSONObject(string), w85Var);
                    return;
                } catch (Exception e) {
                    w85Var.a(h("restore response", e));
                    return;
                }
            }
            pb5Var.h = true;
            pb5Var.b.H0(new kf7(pb5Var, j, ua5Var, i2, (byte) 6));
            return;
        }
        ua5Var.a(null, "A TON Connect request is already open");
    }

    public static mb5 r(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, String str2, String str3, String str4, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        JSONObject jSONObject = new JSONObject(str2);
        if (str3.equals(jSONObject.getString("manifestUrl"))) {
            String n = n(str3);
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && n.equals(n(tonconnectmanifest.url))) {
                return s(j95Var, tonconnectsession, str, bArr, jSONObject.getJSONArray("items"), n, str4, tonconnectchallenge, i);
            }
            vi6.i("Manifest domain does not match the connection request");
            return null;
        }
        vi6.i("Manifest URL changed");
        return null;
    }

    public static mb5 s(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, TL_wallet.tonConnectChallenge tonconnectchallenge, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        j95 j95Var2 = j95Var;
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
                            vi6.i("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                vi6.i("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        vi6.i("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (tonconnectchallenge != null) {
                        put.put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(j95Var2, tonconnectsession, str, bArr, put);
                    if (tonconnectchallenge == null) {
                        return new mb5(jSONObject4);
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
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(j95Var2, tonconnectsession, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                            j95Var2 = j95Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", tonconnectchallenge.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", l21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        mb5 mb5Var = new mb5(jSONObject8);
                        mb5Var.d = walletownershipproof;
                        return mb5Var;
                    }
                    vi6.i("Invalid connect event ID");
                    return null;
                } else {
                    vi6.i("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            vi6.i("Empty connect request");
            return null;
        }
    }

    public static mb5 t(j95 j95Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, long j) {
        if (j >= 0 && tonconnectsession.client_id != null) {
            return new mb5(WalletEngine2.tonConnectCrypto(j95Var, tonconnectsession, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        vi6.i("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, k0c k0cVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(kb5 kb5Var) {
        if (kb5Var != null) {
            try {
                JSONArray jSONArray = new JSONObject(kb5Var.a).getJSONArray("items");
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
        vi6.i(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        String l;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = vu8.p("[gram-wallet] TON Connect ", str, ": ");
        if (tL_error == null) {
            l = "";
        } else {
            l = nu9.l(new StringBuilder("code="), tL_error.code, " ");
        }
        p.append(l);
        p.append(str2);
        zf4.d(p.toString());
        return str2;
    }

    public final boolean A(lb5 lb5Var) {
        if (!lb5Var.q) {
            String str = lb5Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.A()) && Arrays.equals(lb5Var.g, cVar.G())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(lb5 lb5Var, j95 j95Var, cqc cqcVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(lb5Var);
            int i = lb5Var.b;
            TL_wallet.tonConnectSession tonconnectsession = lb5Var.a;
            if (A && !i(lb5Var)) {
                String string = pk7.u1(this.a).a4.getString(k(tonconnectsession.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = new TLMethod_wallet_sendTransfer();
                        tLMethod_wallet_sendTransfer.user_id = new TLRPC.TL_inputUserEmpty();
                        tLMethod_wallet_sendTransfer.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        tLMethod_wallet_sendTransfer.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(tLMethod_wallet_sendTransfer, new tc((byte) 0), new tn1(this, cqcVar, lb5Var, j95Var, tLMethod_wallet_sendTransfer, (byte) 5));
                        return;
                    } catch (Exception e) {
                        cqcVar.a(h("restore transfer", e));
                        return;
                    }
                }
                ob5 ob5Var = lb5Var.f;
                walletEngine2.prepareTonConnectTransfer(j95Var, ob5Var, "ton-connect:" + tonconnectsession.id + ":" + i, new sv0(this, lb5Var, j95Var, cqcVar, (byte) 9));
                return;
            }
        }
        y(lb5Var, j95Var, null, 0, "Wallet unavailable or request expired", cqcVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, cqc cqcVar) {
        TLMethod_wallet_tonConnectSubmitResponse tLMethod_wallet_tonConnectSubmitResponse = new TLMethod_wallet_tonConnectSubmitResponse();
        tLMethod_wallet_tonConnectSubmitResponse.session_id = j;
        tLMethod_wallet_tonConnectSubmitResponse.msg_id = i;
        tLMethod_wallet_tonConnectSubmitResponse.trace_id = jSONObject.optString("traceId", null);
        tLMethod_wallet_tonConnectSubmitResponse.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitResponse, new tc((byte) 0), new hh(this, cqcVar, jSONObject, j, i));
    }

    public final boolean c(kb5 kb5Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        TL_wallet.tonConnectManifest tonconnectmanifest;
        TL_wallet.tonConnectSession tonconnectsession2 = kb5Var.e;
        if (!tonconnectsession2.closed && !tonconnectsession2.closing && tonconnectsession2.manifest_error == null && (tonconnectmanifest = tonconnectsession2.manifest) != null && Objects.equals(tonconnectmanifest.url, tonconnectsession.manifest.url) && Objects.equals(kb5Var.e.manifest.name, tonconnectsession.manifest.name)) {
            TLRPC.WebDocument webDocument = kb5Var.e.manifest.icon;
            TLRPC.WebDocument webDocument2 = tonconnectsession.manifest.icon;
            if ((webDocument == webDocument2 || (webDocument != null && webDocument2 != null && Objects.equals(webDocument.url, webDocument2.url))) && Arrays.equals(kb5Var.e.nonce, tonconnectsession.nonce)) {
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

    public final void d(int i, long j, cqc cqcVar) {
        long j2 = i;
        pk7.u1(this.a).a4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        lb5 lb5Var = this.g;
        if (lb5Var != null && lb5Var.a.id == j && lb5Var.b == i) {
            lb5Var.n = true;
        }
        cqcVar.a(null);
    }

    public final void e(lb5 lb5Var, boolean z, cqc cqcVar) {
        boolean z2 = lb5Var.m;
        TL_wallet.tonConnectSession tonconnectsession = lb5Var.a;
        if (z2) {
            return;
        }
        if (!lb5Var.n && !i(lb5Var) && A(lb5Var) && (z || lb5Var.l >= 0 || "disconnect".equals(lb5Var.e) || lb5Var.p)) {
            lb5Var.m = true;
            rd rdVar = new rd(this, lb5Var, cqcVar, (byte) 24);
            String string = pk7.u1(this.a).a4.getString(k(tonconnectsession.id, lb5Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(tonconnectsession.id, lb5Var.b, new JSONObject(string), rdVar);
                    } catch (Exception e) {
                        e = e;
                        rdVar = rdVar;
                        rdVar.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.H(true, false, false, new u85(this, rdVar, lb5Var, z, (byte) 1));
            }
        } else {
            cqcVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(lb5 lb5Var) {
        long currentTime = this.f.getCurrentTime();
        if (lb5Var.c > currentTime) {
            ob5 ob5Var = lb5Var.f;
            if (ob5Var != null) {
                long j = ob5Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(TL_wallet.tonConnectSession tonconnectsession, String str, b82 b82Var) {
        if (!this.c.remove(Long.valueOf(tonconnectsession.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new pa5(tonconnectsession, (byte) 1));
            this.b.Z();
        }
        b82Var.a(str);
    }

    public final void o(int i, long j) {
        lb5 lb5Var = this.g;
        if (lb5Var != null && lb5Var.a.id == j && lb5Var.b == i && !lb5Var.m) {
            lb5Var.n = true;
            Runnable runnable = lb5Var.r;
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
        pa5 pa5Var = new pa5(tonconnectsession, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, pa5Var);
        if (!tonconnectsession.closed) {
            arrayList.add(tonconnectsession);
        }
        lb5 lb5Var = this.g;
        if (lb5Var != null) {
            TL_wallet.tonConnectSession tonconnectsession2 = lb5Var.a;
            if (tonconnectsession2.id == tonconnectsession.id && (tonconnectsession.closed || tonconnectsession.closing || !Objects.equals(tonconnectsession.client_id, tonconnectsession2.client_id) || !Arrays.equals(tonconnectsession.nonce, tonconnectsession2.nonce) || (tonconnectmanifest = tonconnectsession.manifest) == null || (tonconnectmanifest2 = tonconnectsession2.manifest) == null || !Objects.equals(tonconnectmanifest.url, tonconnectmanifest2.url) || !Objects.equals(tonconnectsession.manifest.name, tonconnectsession2.manifest.name) || ((webDocument = tonconnectsession.manifest.icon) != (webDocument2 = tonconnectsession2.manifest.icon) && (webDocument == null || webDocument2 == null || !Objects.equals(webDocument.url, webDocument2.url))))) {
                lb5Var.q = true;
                o(lb5Var.b, tonconnectsession.id);
            }
        }
        xw7.f(this.a).k(xw7.h4, this.b, tonconnectsession);
    }

    public final void u(lb5 lb5Var) {
        lb5Var.r = null;
        if (!lb5Var.m && this.g == lb5Var) {
            this.g = null;
        }
    }

    public final void y(lb5 lb5Var, j95 j95Var, Object obj, int i, String str, cqc cqcVar) {
        Utilities.e.b(new pu(this, lb5Var, i, obj, str, j95Var, cqcVar, (byte) 6));
    }
}
