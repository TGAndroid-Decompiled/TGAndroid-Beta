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
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class aa5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public x95 g;
    public boolean h;

    public aa5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new e9e((byte) 17), new mc((byte) 0), new tw4(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return rf6.M0(2131742295, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.ep7 D(android.content.Context r30, final int r31, final defpackage.w95 r32, final defpackage.r8d r33, final defpackage.wue r34, final defpackage.o95 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa5.D(android.content.Context, int, w95, r8d, wue, o95, java.lang.Runnable):ep7");
    }

    public static LinearLayout F(Context context, String str, wue wueVar) {
        LinearLayout j = dd8.j(context, 1);
        int M = pm.M(16.0f);
        int i = ave.X5;
        ShapeDrawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        j.setBackground(Z);
        bwe.j(j, Z, M2, null, wueVar);
        xi5 xi5Var = new xi5(context, wueVar);
        xi5Var.setText(str);
        j.addView(xi5Var, g2i.o(-1, -2));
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
                qf6.j("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    qf6.j("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                qf6.j("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            qf6.j("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            qf6.j("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa5.I(org.json.JSONObject, java.lang.String, int):void");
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
        fn2 fn2Var = new fn2(2131232859, 2);
        fn2Var.d = false;
        fn2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, wue wueVar) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(12.0f), pm.M(5.0f), pm.M(12.0f), pm.M(5.0f));
        ImageView imageView = new ImageView(context);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-14899731, -15431455});
        gradientDrawable.setShape(1);
        imageView.setBackground(gradientDrawable);
        imageView.setImageResource(2131231970);
        imageView.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        linearLayout.addView(imageView, g2i.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 16.0f);
        int i = ave.A6;
        bwe.X(textView, i, wueVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = g2i.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = dd8.k(context, 1, 14.0f);
            bwe.X(k, ave.t6, wueVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, g2i.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            c77 c77Var = new c77(0, false, false, null);
            c77Var.x = false;
            c77Var.w = Integer.valueOf(ave.u0(ave.Sl, wueVar));
            textView2.setBackground(c77Var);
            textView2.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            bwe.X(textView2, i, wueVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, g2i.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, g2i.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = ave.dk;
            }
            bwe.X(textView3, i, wueVar);
            linearLayout.addView(textView3, g2i.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(v75 v75Var, u1d u1dVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (u1dVar.client_id != null) {
            JSONObject c = l8i.c(WalletEngine2.tonConnectCrypto(v75Var, u1dVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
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
                                JSONObject c2 = l8i.c(jSONArray.getString(0));
                                G(str, c2);
                                c.put("data", c2);
                            } else {
                                throw new IllegalArgumentException("Expected one JSON data parameter");
                            }
                        } else {
                            c.put("errorCode", 400).put("errorMessage", "Method is not supported");
                        }
                    } else if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                        JSONObject c3 = l8i.c(jSONArray.getString(0));
                        I(c3, str, i);
                        c.put("transaction", c3);
                    } else {
                        throw new IllegalArgumentException("Expected one JSON transaction parameter");
                    }
                } catch (Exception e) {
                    c.put("errorCode", 1).put("errorMessage", e.getMessage());
                }
                if (u1dVar.closed || u1dVar.closing || u1dVar.pending || u1dVar.manifest == null) {
                    c.put("errorCode", 100).put("errorMessage", "Unknown app");
                }
                return c;
            }
            qf6.j("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        qf6.j("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, wue wueVar) {
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 14.0f);
        bwe.X(textView, ave.xi, wueVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        qe4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new fn2(2131232858, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = qp8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            qe4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        qf6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, wue wueVar, j96 j96Var) {
        c F = c.F(i);
        aa5 aa5Var = F.g;
        g95 g95Var = new g95(context, i, F, wueVar, j96Var);
        if (!aa5Var.h && aa5Var.g == null) {
            String string = gg7.w1(aa5Var.a).d4.getString(k(j, i2), null);
            if (string != null) {
                aa5Var.h = true;
                i75 i75Var = new i75(aa5Var, g95Var, (byte) 5);
                try {
                    aa5Var.E(j, i2, new JSONObject(string), i75Var);
                    return;
                } catch (Exception e) {
                    i75Var.a(h("restore response", e));
                    return;
                }
            }
            aa5Var.h = true;
            aa5Var.b.H0(new bb7(aa5Var, j, g95Var, i2, (byte) 6));
            return;
        }
        g95Var.a(null, "A TON Connect request is already open");
    }

    public static r7g r(v75 v75Var, u1d u1dVar, String str, byte[] bArr, String str2, String str3, String str4, evd evdVar, int i) {
        JSONObject c = l8i.c(str2);
        if (str3.equals(c.getString("manifestUrl"))) {
            String n = n(str3);
            r1d r1dVar = u1dVar.manifest;
            if (r1dVar != null && n.equals(n(r1dVar.url))) {
                return s(v75Var, u1dVar, str, bArr, c.getJSONArray("items"), n, str4, evdVar, i);
            }
            qf6.j("Manifest domain does not match the connection request");
            return null;
        }
        qf6.j("Manifest URL changed");
        return null;
    }

    public static r7g s(v75 v75Var, u1d u1dVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, evd evdVar, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        v75 v75Var2 = v75Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (evdVar != null) {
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
                            qf6.j("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                qf6.j("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        qf6.j("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (evdVar != null) {
                        put.put("challenge", Base64.encodeToString(evdVar.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(v75Var2, u1dVar, str, bArr, put);
                    if (evdVar == null) {
                        return new r7g(jSONObject4);
                    }
                    if (evdVar.event_id >= 0) {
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
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(v75Var2, u1dVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                            v75Var2 = v75Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", evdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", n21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(v75Var, u1dVar, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        r7g r7gVar = new r7g(jSONObject8);
                        r7gVar.d = obj;
                        return r7gVar;
                    }
                    qf6.j("Invalid connect event ID");
                    return null;
                } else {
                    qf6.j("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            qf6.j("Empty connect request");
            return null;
        }
    }

    public static r7g t(v75 v75Var, u1d u1dVar, String str, byte[] bArr, long j) {
        if (j >= 0 && u1dVar.client_id != null) {
            return new r7g(WalletEngine2.tonConnectCrypto(v75Var, u1dVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        qf6.j("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, wue wueVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        bwe.X(textView, ave.A6, wueVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(w95 w95Var) {
        if (w95Var != null) {
            try {
                JSONArray jSONArray = l8i.c(w95Var.a).getJSONArray("items");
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
        qf6.j(str.concat(" must be a string"));
        return null;
    }

    public static String z(jxb jxbVar, String str) {
        String str2;
        String l;
        if (jxbVar == null) {
            str2 = str.concat(" returned an empty or unsuccessful response");
        } else {
            str2 = jxbVar.text;
            if (str2 == null) {
                str2 = "RPC error " + jxbVar.code;
            }
        }
        StringBuilder p = qp8.p("[gram-wallet] TON Connect ", str, ": ");
        if (jxbVar == null) {
            l = "";
        } else {
            l = loa.l(new StringBuilder("code="), jxbVar.code, " ");
        }
        p.append(l);
        p.append(str2);
        qe4.d(p.toString());
        return str2;
    }

    public final boolean A(x95 x95Var) {
        if (!x95Var.q) {
            String str = x95Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.A()) && Arrays.equals(x95Var.g, cVar.G())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(x95 x95Var, v75 v75Var, yjf yjfVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(x95Var);
            int i = x95Var.b;
            u1d u1dVar = x95Var.a;
            if (A && !i(x95Var)) {
                String string = gg7.w1(this.a).d4.getString(k(u1dVar.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        ?? tLMethod = new TLMethod();
                        tLMethod.user_id = new TLObject();
                        tLMethod.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        tLMethod.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(tLMethod, new mc((byte) 0), new bn1(this, yjfVar, x95Var, v75Var, tLMethod, (byte) 5));
                        return;
                    } catch (Exception e) {
                        yjfVar.a(h("restore transfer", e));
                        return;
                    }
                }
                z95 z95Var = x95Var.f;
                walletEngine2.prepareTonConnectTransfer(v75Var, z95Var, "ton-connect:" + u1dVar.id + ":" + i, new tv0(this, x95Var, v75Var, yjfVar, (byte) 9));
                return;
            }
        }
        y(x95Var, v75Var, null, 0, "Wallet unavailable or request expired", yjfVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, yjf yjfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.session_id = j;
        tLMethod.msg_id = i;
        tLMethod.trace_id = jSONObject.optString("traceId", null);
        tLMethod.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod, new mc((byte) 0), new ii(this, yjfVar, jSONObject, j, i));
    }

    public final boolean c(w95 w95Var, u1d u1dVar, String str, byte[] bArr) {
        r1d r1dVar;
        u1d u1dVar2 = w95Var.e;
        if (!u1dVar2.closed && !u1dVar2.closing && u1dVar2.manifest_error == null && (r1dVar = u1dVar2.manifest) != null && Objects.equals(r1dVar.url, u1dVar.manifest.url) && Objects.equals(w95Var.e.manifest.name, u1dVar.manifest.name)) {
            ocd ocdVar = w95Var.e.manifest.icon;
            ocd ocdVar2 = u1dVar.manifest.icon;
            if ((ocdVar == ocdVar2 || (ocdVar != null && ocdVar2 != null && Objects.equals(ocdVar.url, ocdVar2.url))) && Arrays.equals(w95Var.e.nonce, u1dVar.nonce)) {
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

    public final void d(int i, long j, yjf yjfVar) {
        long j2 = i;
        gg7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        x95 x95Var = this.g;
        if (x95Var != null && x95Var.a.id == j && x95Var.b == i) {
            x95Var.n = true;
        }
        yjfVar.a(null);
    }

    public final void e(x95 x95Var, boolean z, yjf yjfVar) {
        boolean z2 = x95Var.m;
        u1d u1dVar = x95Var.a;
        if (z2) {
            return;
        }
        if (!x95Var.n && !i(x95Var) && A(x95Var) && (z || x95Var.l >= 0 || "disconnect".equals(x95Var.e) || x95Var.p)) {
            x95Var.m = true;
            se7 se7Var = new se7(this, x95Var, yjfVar, (byte) 26);
            String string = gg7.w1(this.a).d4.getString(k(u1dVar.id, x95Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(u1dVar.id, x95Var.b, new JSONObject(string), se7Var);
                    } catch (Exception e) {
                        e = e;
                        se7Var = se7Var;
                        se7Var.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.H(true, false, false, new g75(this, se7Var, x95Var, z, (byte) 1));
            }
        } else {
            yjfVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(x95 x95Var) {
        long currentTime = this.f.getCurrentTime();
        if (x95Var.c > currentTime) {
            z95 z95Var = x95Var.f;
            if (z95Var != null) {
                long j = z95Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(u1d u1dVar, String str, v62 v62Var) {
        if (!this.c.remove(Long.valueOf(u1dVar.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new b95(u1dVar, (byte) 1));
            this.b.Z();
        }
        v62Var.a(str);
    }

    public final void o(int i, long j) {
        x95 x95Var = this.g;
        if (x95Var != null && x95Var.a.id == j && x95Var.b == i && !x95Var.m) {
            x95Var.n = true;
            Runnable runnable = x95Var.r;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void p(u1d u1dVar) {
        r1d r1dVar;
        r1d r1dVar2;
        ocd ocdVar;
        ocd ocdVar2;
        b95 b95Var = new b95(u1dVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, b95Var);
        if (!u1dVar.closed) {
            arrayList.add(u1dVar);
        }
        x95 x95Var = this.g;
        if (x95Var != null) {
            u1d u1dVar2 = x95Var.a;
            if (u1dVar2.id == u1dVar.id && (u1dVar.closed || u1dVar.closing || !Objects.equals(u1dVar.client_id, u1dVar2.client_id) || !Arrays.equals(u1dVar.nonce, u1dVar2.nonce) || (r1dVar = u1dVar.manifest) == null || (r1dVar2 = u1dVar2.manifest) == null || !Objects.equals(r1dVar.url, r1dVar2.url) || !Objects.equals(u1dVar.manifest.name, u1dVar2.manifest.name) || ((ocdVar = u1dVar.manifest.icon) != (ocdVar2 = u1dVar2.manifest.icon) && (ocdVar == null || ocdVar2 == null || !Objects.equals(ocdVar.url, ocdVar2.url))))) {
                x95Var.q = true;
                o(x95Var.b, u1dVar.id);
            }
        }
        ws7.f(this.a).k(ws7.i4, this.b, u1dVar);
    }

    public final void u(x95 x95Var) {
        x95Var.r = null;
        if (!x95Var.m && this.g == x95Var) {
            this.g = null;
        }
    }

    public final void y(x95 x95Var, v75 v75Var, Object obj, int i, String str, yjf yjfVar) {
        Utilities.e.b(new cv(this, x95Var, i, obj, str, v75Var, yjfVar, (byte) 6));
    }
}
