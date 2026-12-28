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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class sc5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public pc5 g;
    public boolean h;

    public sc5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new wxd((byte) 15), new lc((byte) 0), new iz4(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return ki6.M0(2131742332, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.fs7 D(android.content.Context r30, final int r31, final defpackage.oc5 r32, final defpackage.pzc r33, final defpackage.wie r34, final defpackage.gc5 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc5.D(android.content.Context, int, oc5, pzc, wie, gc5, java.lang.Runnable):fs7");
    }

    public static LinearLayout F(Context context, String str, wie wieVar) {
        LinearLayout j = g59.j(context, 1);
        int M = nm.M(16.0f);
        int i = aje.X5;
        ShapeDrawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        j.setBackground(Z);
        cke.j(j, Z, M2, null, wieVar);
        zl5 zl5Var = new zl5(context, wieVar);
        zl5Var.setText(str);
        j.addView(zl5Var, nqh.o(-1, -2));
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
                ji6.l("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    ji6.l("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                ji6.l("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            ji6.l("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            ji6.l("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc5.I(org.json.JSONObject, java.lang.String, int):void");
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
        so2 so2Var = new so2(2131232859, 2);
        so2Var.d = false;
        so2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, wie wieVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(12.0f), nm.M(5.0f), nm.M(12.0f), nm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(2131231970);
        imageView.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        linearLayout.addView(imageView, nqh.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 16.0f);
        int i = aje.A6;
        cke.X(textView, i, wieVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = nqh.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = g59.k(context, 1, 14.0f);
            cke.X(k, aje.t6, wieVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, nqh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            x97 x97Var = new x97(0, false, false, null);
            x97Var.x = false;
            x97Var.w = Integer.valueOf(aje.u0(aje.Sl, wieVar));
            textView2.setBackground(x97Var);
            textView2.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            cke.X(textView2, i, wieVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, nqh.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, nqh.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = aje.dk;
            }
            cke.X(textView3, i, wieVar);
            linearLayout.addView(textView3, nqh.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (sscVar.client_id != null) {
            JSONObject c = twh.c(WalletEngine2.tonConnectCrypto(oa5Var, sscVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
            Object obj = c.get("id");
            if ((obj instanceof String) && ((String) obj).matches("[\\x20-\\x7e]{1,100}")) {
                try {
                    String string = c.getString("method");
                    JSONArray jSONArray = c.getJSONArray("params");
                    if ("disconnect".equals(string)) {
                        if (jSONArray.length() != 0) {
                            throw new IllegalArgumentException("Disconnect takes no parameters");
                        }
                    } else if (!"sendTransaction".equals(string) && !"signMessage".equals(string)) {
                        if ("signData".equals(string)) {
                            if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                                JSONObject c2 = twh.c(jSONArray.getString(0));
                                G(str, c2);
                                c.put("data", c2);
                            } else {
                                throw new IllegalArgumentException("Expected one JSON data parameter");
                            }
                        } else {
                            c.put("errorCode", 400).put("errorMessage", "Method is not supported");
                        }
                    } else if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                        JSONObject c3 = twh.c(jSONArray.getString(0));
                        I(c3, str, i);
                        c.put("transaction", c3);
                    } else {
                        throw new IllegalArgumentException("Expected one JSON transaction parameter");
                    }
                } catch (Exception e) {
                    c.put("errorCode", 1).put("errorMessage", e.getMessage());
                }
                if (sscVar.closed || sscVar.closing || sscVar.pending || sscVar.manifest == null) {
                    c.put("errorCode", 100).put("errorMessage", "Unknown app");
                }
                return c;
            }
            ji6.l("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        ji6.l("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, wie wieVar) {
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 14.0f);
        cke.X(textView, aje.xi, wieVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        tg4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new so2(2131232858, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = vs8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            tg4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        ji6.l("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, wie wieVar, tc6 tc6Var) {
        c F = c.F(i);
        sc5 sc5Var = F.g;
        yb5 yb5Var = new yb5(context, i, F, wieVar, tc6Var);
        if (!sc5Var.h && sc5Var.g == null) {
            String string = gj7.w1(sc5Var.a).d4.getString(k(j, i2), null);
            if (string != null) {
                sc5Var.h = true;
                aa5 aa5Var = new aa5(sc5Var, yb5Var, (byte) 6);
                try {
                    sc5Var.E(j, i2, new JSONObject(string), aa5Var);
                    return;
                } catch (Exception e) {
                    aa5Var.a(h("restore response", e));
                    return;
                }
            }
            sc5Var.h = true;
            sc5Var.b.H0(new xd7(sc5Var, j, yb5Var, i2, (byte) 6));
            return;
        }
        yb5Var.a(null, "A TON Connect request is already open");
    }

    public static ewf r(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, String str2, String str3, String str4, ijd ijdVar, int i) {
        JSONObject c = twh.c(str2);
        if (str3.equals(c.getString("manifestUrl"))) {
            String n = n(str3);
            psc pscVar = sscVar.manifest;
            if (pscVar != null && n.equals(n(pscVar.url))) {
                return s(oa5Var, sscVar, str, bArr, c.getJSONArray("items"), n, str4, ijdVar, i);
            }
            ji6.l("Manifest domain does not match the connection request");
            return null;
        }
        ji6.l("Manifest URL changed");
        return null;
    }

    public static ewf s(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, ijd ijdVar, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        oa5 oa5Var2 = oa5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (ijdVar != null) {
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
                Object obj = null;
                String str9 = "ton_addr";
                if (i3 < jSONArray2.length()) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    int i4 = i3;
                    if (hashSet.add(jSONObject3.getString("name"))) {
                        if ("ton_addr".equals(jSONObject3.getString("name")) && jSONObject3.has("network") && !"-239".equals(jSONObject3.getString("network"))) {
                            ji6.l("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                ji6.l("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        ji6.l("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (ijdVar != null) {
                        put.put("challenge", Base64.encodeToString(ijdVar.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(oa5Var2, sscVar, str, bArr, put);
                    if (ijdVar == null) {
                        return new ewf(jSONObject4);
                    }
                    if (ijdVar.event_id >= 0) {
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
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(oa5Var2, sscVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
                                str5 = str7;
                                ?? tLObject = new TLObject();
                                tLObject.timestamp = i;
                                str6 = str8;
                                jSONObject = jSONObject4;
                                tLObject.signature = Base64.decode(jSONObject6.getString("signature"), 2);
                                jSONArray3.put(new JSONObject().put("name", string).put("proof", new JSONObject().put("timestamp", i).put("domain", new JSONObject().put("lengthBytes", str2.getBytes(StandardCharsets.UTF_8).length).put("value", str2)).put("payload", string2).put("signature", jSONObject6.getString("signature"))));
                                obj = tLObject;
                            } else {
                                jSONObject = jSONObject4;
                                str4 = str9;
                                i2 = i5;
                                str5 = str7;
                                str6 = str8;
                                jSONArray3.put(new JSONObject().put("name", string).put("error", new JSONObject().put("code", 400).put("message", "Method is not supported")));
                            }
                            i5 = i2 + 1;
                            oa5Var2 = oa5Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", ijdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", y21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(oa5Var, sscVar, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        ewf ewfVar = new ewf(jSONObject8);
                        ewfVar.e = obj;
                        return ewfVar;
                    }
                    ji6.l("Invalid connect event ID");
                    return null;
                } else {
                    ji6.l("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            ji6.l("Empty connect request");
            return null;
        }
    }

    public static ewf t(oa5 oa5Var, ssc sscVar, String str, byte[] bArr, long j) {
        if (j >= 0 && sscVar.client_id != null) {
            return new ewf(WalletEngine2.tonConnectCrypto(oa5Var, sscVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        ji6.l("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, wie wieVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        cke.X(textView, aje.A6, wieVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(oc5 oc5Var) {
        if (oc5Var != null) {
            try {
                JSONArray jSONArray = twh.c(oc5Var.a).getJSONArray("items");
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
        ji6.l(str.concat(" must be a string"));
        return null;
    }

    public static String z(TLRPC.TL_error tL_error, String str) {
        String str2;
        String k;
        if (tL_error == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = tL_error.text;
            if (str2 == null) {
                str2 = "RPC error " + tL_error.code;
            }
        }
        StringBuilder p = vs8.p("[gram-wallet] TON Connect ", str, ": ");
        if (tL_error == null) {
            k = "";
        } else {
            k = emb.k(new StringBuilder("code="), tL_error.code, " ");
        }
        p.append(k);
        p.append(str2);
        tg4.d(p.toString());
        return str2;
    }

    public final boolean A(pc5 pc5Var) {
        if (!pc5Var.q) {
            String str = pc5Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.A()) && Arrays.equals(pc5Var.g, cVar.G())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(pc5 pc5Var, oa5 oa5Var, d8f d8fVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(pc5Var);
            int i = pc5Var.b;
            ssc sscVar = pc5Var.a;
            if (A && !i(pc5Var)) {
                String string = gj7.w1(this.a).d4.getString(k(sscVar.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        ?? tLMethod = new TLMethod();
                        tLMethod.user_id = new TLObject();
                        tLMethod.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        tLMethod.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(tLMethod, new lc((byte) 0), new zn1(this, d8fVar, pc5Var, oa5Var, tLMethod, (byte) 5));
                        return;
                    } catch (Exception e) {
                        d8fVar.a(h("restore transfer", e));
                        return;
                    }
                }
                rc5 rc5Var = pc5Var.f;
                walletEngine2.prepareTonConnectTransfer(oa5Var, rc5Var, "ton-connect:" + sscVar.id + ":" + i, new ew0(this, pc5Var, oa5Var, d8fVar, (byte) 9));
                return;
            }
        }
        y(pc5Var, oa5Var, null, 0, "Wallet unavailable or request expired", d8fVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, d8f d8fVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.session_id = j;
        tLMethod.msg_id = i;
        tLMethod.trace_id = jSONObject.optString("traceId", null);
        tLMethod.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod, new lc((byte) 0), new fi(this, d8fVar, jSONObject, j, i));
    }

    public final boolean c(oc5 oc5Var, ssc sscVar, String str, byte[] bArr) {
        psc pscVar;
        ssc sscVar2 = oc5Var.e;
        if (!sscVar2.closed && !sscVar2.closing && sscVar2.manifest_error == null && (pscVar = sscVar2.manifest) != null && Objects.equals(pscVar.url, sscVar.manifest.url) && Objects.equals(oc5Var.e.manifest.name, sscVar.manifest.name)) {
            f2d f2dVar = oc5Var.e.manifest.icon;
            f2d f2dVar2 = sscVar.manifest.icon;
            if ((f2dVar == f2dVar2 || (f2dVar != null && f2dVar2 != null && Objects.equals(f2dVar.url, f2dVar2.url))) && Arrays.equals(oc5Var.e.nonce, sscVar.nonce)) {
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

    public final void d(int i, long j, d8f d8fVar) {
        long j2 = i;
        gj7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        pc5 pc5Var = this.g;
        if (pc5Var != null && pc5Var.a.id == j && pc5Var.b == i) {
            pc5Var.n = true;
        }
        d8fVar.a(null);
    }

    public final void e(pc5 pc5Var, boolean z, d8f d8fVar) {
        boolean z2 = pc5Var.m;
        ssc sscVar = pc5Var.a;
        if (z2) {
            return;
        }
        if (!pc5Var.n && !i(pc5Var) && A(pc5Var) && (z || pc5Var.l >= 0 || "disconnect".equals(pc5Var.e) || pc5Var.p)) {
            pc5Var.m = true;
            sh7 sh7Var = new sh7(this, pc5Var, d8fVar, (byte) 25);
            String string = gj7.w1(this.a).d4.getString(k(sscVar.id, pc5Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(sscVar.id, pc5Var.b, new JSONObject(string), sh7Var);
                    } catch (Exception e) {
                        e = e;
                        sh7Var = sh7Var;
                        sh7Var.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.H(true, false, false, new z95(this, sh7Var, pc5Var, z, (byte) 1));
            }
        } else {
            d8fVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(pc5 pc5Var) {
        long currentTime = this.f.getCurrentTime();
        if (pc5Var.c > currentTime) {
            rc5 rc5Var = pc5Var.f;
            if (rc5Var != null) {
                long j = rc5Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(ssc sscVar, String str, z72 z72Var) {
        if (!this.c.remove(Long.valueOf(sscVar.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new tb5(sscVar, (byte) 1));
            this.b.Z();
        }
        z72Var.a(str);
    }

    public final void o(int i, long j) {
        pc5 pc5Var = this.g;
        if (pc5Var != null && pc5Var.a.id == j && pc5Var.b == i && !pc5Var.m) {
            pc5Var.n = true;
            Runnable runnable = pc5Var.r;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void p(ssc sscVar) {
        psc pscVar;
        psc pscVar2;
        f2d f2dVar;
        f2d f2dVar2;
        tb5 tb5Var = new tb5(sscVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, tb5Var);
        if (!sscVar.closed) {
            arrayList.add(sscVar);
        }
        pc5 pc5Var = this.g;
        if (pc5Var != null) {
            ssc sscVar2 = pc5Var.a;
            if (sscVar2.id == sscVar.id && (sscVar.closed || sscVar.closing || !Objects.equals(sscVar.client_id, sscVar2.client_id) || !Arrays.equals(sscVar.nonce, sscVar2.nonce) || (pscVar = sscVar.manifest) == null || (pscVar2 = sscVar2.manifest) == null || !Objects.equals(pscVar.url, pscVar2.url) || !Objects.equals(sscVar.manifest.name, sscVar2.manifest.name) || ((f2dVar = sscVar.manifest.icon) != (f2dVar2 = sscVar2.manifest.icon) && (f2dVar == null || f2dVar2 == null || !Objects.equals(f2dVar.url, f2dVar2.url))))) {
                pc5Var.q = true;
                o(pc5Var.b, sscVar.id);
            }
        }
        yv7.f(this.a).k(yv7.i4, this.b, sscVar);
    }

    public final void u(pc5 pc5Var) {
        pc5Var.r = null;
        if (!pc5Var.m && this.g == pc5Var) {
            this.g = null;
        }
    }

    public final void y(pc5 pc5Var, oa5 oa5Var, Object obj, int i, String str, d8f d8fVar) {
        Utilities.e.b(new bv(this, pc5Var, i, obj, str, oa5Var, d8fVar, (byte) 6));
    }
}
