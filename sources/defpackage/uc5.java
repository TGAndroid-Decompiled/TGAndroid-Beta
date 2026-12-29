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
public final class uc5 {
    public final int a;
    public final c b;
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public int e;
    public final ConnectionsManager f;
    public rc5 g;
    public boolean h;

    public uc5(c cVar) {
        this.e = -1;
        int i = cVar.a;
        this.a = i;
        this.b = cVar;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        this.f = connectionsManager;
        if (this.e >= 0) {
            return;
        }
        this.e = connectionsManager.sendRequestTyped(new r0e((byte) 15), new lc((byte) 0), new jz4(this, (byte) 8));
    }

    public static String C(String str) {
        if (TextUtils.isEmpty(str)) {
            return fj6.M0(2131742297, null);
        }
        if (str.length() <= 10) {
            return str;
        }
        return str.substring(0, 4) + "…" + str.substring(str.length() - 4);
    }

    public static defpackage.kt7 D(android.content.Context r30, final int r31, final defpackage.qc5 r32, final defpackage.j2d r33, final defpackage.ule r34, final defpackage.ic5 r35, final java.lang.Runnable r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc5.D(android.content.Context, int, qc5, j2d, ule, ic5, java.lang.Runnable):kt7");
    }

    public static LinearLayout F(Context context, String str, ule uleVar) {
        LinearLayout j = y69.j(context, 1);
        int M = nm.M(16.0f);
        int i = yle.X5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        j.setBackground(Z);
        ane.j(j, Z, M2, null, uleVar);
        bm5 bm5Var = new bm5(context, uleVar);
        bm5Var.setText(str);
        j.addView(bm5Var, euh.o(-1, -2));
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
                ej6.j("Invalid base64 data");
                return;
            case 1:
                x("schema", jSONObject);
                if (!WalletEngine2.isValidCellBoc(x("cell", jSONObject))) {
                    ej6.j("Invalid data cell");
                    return;
                }
                return;
            case 2:
                x("text", jSONObject);
                return;
            default:
                ej6.j("Unknown signing data type");
                return;
        }
    }

    public static void H(String str, JSONObject jSONObject) {
        if (jSONObject.has("network") && !"-239".equals(x("network", jSONObject))) {
            ej6.j("Wrong network");
        } else if (jSONObject.has("from") && !WalletEngine2.sameTonConnectAddress(x("from", jSONObject), str)) {
            ej6.j("Wrong signer");
        }
    }

    public static void I(org.json.JSONObject r10, java.lang.String r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc5.I(org.json.JSONObject, java.lang.String, int):void");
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
        to2 to2Var = new to2(2131232859, 2);
        to2Var.d = false;
        to2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static LinearLayout b(Context context, CharSequence charSequence, CharSequence charSequence2, SpannableStringBuilder spannableStringBuilder, String str, ule uleVar) {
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
        linearLayout.addView(imageView, euh.q(46, 46, 0.0f, 16, 0, 0, 12, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(48);
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 16.0f);
        int i = yle.A6;
        ane.X(textView, i, uleVar);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setText(charSequence);
        LinearLayout.LayoutParams o = euh.o(-1, -2);
        o.weight = 0.0f;
        linearLayout2.addView(textView, o);
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView k = y69.k(context, 1, 14.0f);
            ane.X(k, yle.t6, uleVar);
            k.setSingleLine(true);
            k.setEllipsize(TextUtils.TruncateAt.END);
            k.setText(charSequence2);
            linearLayout2.addView(k, euh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        }
        if (!TextUtils.isEmpty(str)) {
            TextView textView2 = new TextView(context);
            db7 db7Var = new db7(0, false, false, null);
            db7Var.x = false;
            db7Var.w = Integer.valueOf(yle.u0(yle.Sl, uleVar));
            textView2.setBackground(db7Var);
            textView2.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
            textView2.setTextSize(1, 15.0f);
            ane.X(textView2, i, uleVar);
            textView2.setMaxLines(2);
            textView2.setText(str);
            linearLayout2.addView(textView2, euh.k(0.0f, 6.0f, 0.0f, 0.0f, -2, -2));
        }
        linearLayout.addView(linearLayout2, euh.p(0, -2, 1.0f, 16));
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(21);
            textView3.setText(spannableStringBuilder);
            if (spannableStringBuilder.toString().startsWith("+")) {
                i = yle.dk;
            }
            ane.X(textView3, i, uleVar);
            linearLayout.addView(textView3, euh.q(-2, -2, 0.0f, 16, 8, 0, 0, 0));
        }
        return linearLayout;
    }

    public static JSONObject f(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, byte[] bArr2, int i) {
        if (lvcVar.client_id != null) {
            JSONObject c = j0i.c(WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, str, bArr, new JSONObject().put("decrypt", Base64.encodeToString(bArr2, 2))).getString("plaintext"));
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
                                JSONObject c2 = j0i.c(jSONArray.getString(0));
                                G(str, c2);
                                c.put("data", c2);
                            } else {
                                throw new IllegalArgumentException("Expected one JSON data parameter");
                            }
                        } else {
                            c.put("errorCode", 400).put("errorMessage", "Method is not supported");
                        }
                    } else if (jSONArray.length() == 1 && (jSONArray.get(0) instanceof String)) {
                        JSONObject c3 = j0i.c(jSONArray.getString(0));
                        I(c3, str, i);
                        c.put("transaction", c3);
                    } else {
                        throw new IllegalArgumentException("Expected one JSON transaction parameter");
                    }
                } catch (Exception e) {
                    c.put("errorCode", 1).put("errorMessage", e.getMessage());
                }
                if (lvcVar.closed || lvcVar.closing || lvcVar.pending || lvcVar.manifest == null) {
                    c.put("errorCode", 100).put("errorMessage", "Unknown app");
                }
                return c;
            }
            ej6.j("Request ID must contain 1–100 printable ASCII characters");
            return null;
        }
        ej6.j("Missing registered session key");
        return null;
    }

    public static TextView g(Context context, String str, ule uleVar) {
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 14.0f);
        ane.X(textView, yle.xi, uleVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        textView.setText(spannableStringBuilder);
        return textView;
    }

    public static String h(String str, Exception exc) {
        ug4.e("[gram-wallet] TON Connect ".concat(str), exc);
        String message = exc.getMessage();
        if (message != null && !message.isEmpty()) {
            return message;
        }
        return exc.getClass().getSimpleName();
    }

    public static SpannableStringBuilder j(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("GRAM");
        spannableString.setSpan(new to2(2131232858, 0), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) c.u(-j, true)).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fj6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-9577217), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String k(long j, long j2) {
        StringBuilder o = nu8.o(j, "tonconnect_reply.", ".");
        o.append(j2);
        return o.toString();
    }

    public static void m(String str, String str2) {
        if (str2 != null) {
            ug4.d("[gram-wallet] TON Connect " + str + ": " + str2);
        }
    }

    public static String n(String str) {
        URI create = URI.create(str);
        if ("https".equalsIgnoreCase(create.getScheme()) && create.getHost() != null) {
            return create.getHost().toLowerCase(Locale.ROOT);
        }
        ej6.j("Manifest URL must use HTTPS and include a host");
        return null;
    }

    public static void q(Context context, int i, long j, int i2, ule uleVar, xc6 xc6Var) {
        c F = c.F(i);
        uc5 uc5Var = F.g;
        ac5 ac5Var = new ac5(context, i, F, uleVar, xc6Var);
        if (!uc5Var.h && uc5Var.g == null) {
            String string = mk7.w1(uc5Var.a).d4.getString(k(j, i2), null);
            if (string != null) {
                uc5Var.h = true;
                ca5 ca5Var = new ca5(uc5Var, ac5Var, (byte) 5);
                try {
                    uc5Var.E(j, i2, new JSONObject(string), ca5Var);
                    return;
                } catch (Exception e) {
                    ca5Var.a(h("restore response", e));
                    return;
                }
            }
            uc5Var.h = true;
            uc5Var.b.H0(new ef7(uc5Var, j, ac5Var, i2, (byte) 6));
            return;
        }
        ac5Var.a(null, "A TON Connect request is already open");
    }

    public static zzf r(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, String str2, String str3, String str4, cmd cmdVar, int i) {
        JSONObject c = j0i.c(str2);
        if (str3.equals(c.getString("manifestUrl"))) {
            String n = n(str3);
            ivc ivcVar = lvcVar.manifest;
            if (ivcVar != null && n.equals(n(ivcVar.url))) {
                return s(pa5Var, lvcVar, str, bArr, c.getJSONArray("items"), n, str4, cmdVar, i);
            }
            ej6.j("Manifest domain does not match the connection request");
            return null;
        }
        ej6.j("Manifest URL changed");
        return null;
    }

    public static zzf s(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, JSONArray jSONArray, String str2, String str3, cmd cmdVar, int i) {
        boolean z;
        JSONObject jSONObject;
        String str4;
        int i2;
        String str5;
        String str6;
        pa5 pa5Var2 = pa5Var;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() != 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (cmdVar != null) {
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
                            ej6.j("Requested network does not match the wallet network");
                            return null;
                        }
                        if ("ton_proof".equals(jSONObject3.getString("name"))) {
                            if (!str2.replaceFirst("\\.$", "").equals("telegram.org")) {
                                jSONObject3.getString("payload");
                            } else {
                                ej6.j("The telegram.org proof domain is reserved for wallet import");
                                return null;
                            }
                        }
                        i3 = i4 + 1;
                    } else {
                        ej6.j("Duplicate connect item");
                        return null;
                    }
                } else if (hashSet.contains("ton_addr")) {
                    if (cmdVar != null) {
                        put.put("challenge", Base64.encodeToString(cmdVar.challenge, 2));
                    }
                    JSONObject jSONObject4 = WalletEngine2.tonConnectCrypto(pa5Var2, lvcVar, str, bArr, put);
                    if (cmdVar == null) {
                        return new zzf(jSONObject4);
                    }
                    if (cmdVar.event_id >= 0) {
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
                                JSONObject jSONObject6 = WalletEngine2.tonConnectCrypto(pa5Var2, lvcVar, str, bArr, new JSONObject().put("proofDomain", str2).put("proofPayload", string2).put("timestamp", i));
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
                            pa5Var2 = pa5Var;
                            jSONArray2 = jSONArray;
                            str9 = str4;
                            str7 = str5;
                            str8 = str6;
                            jSONObject4 = jSONObject;
                        }
                        JSONObject jSONObject7 = jSONObject4;
                        JSONObject put2 = new JSONObject().put("event", "connect").put("id", cmdVar.event_id).put("payload", new JSONObject().put("items", jSONArray3).put("device", new JSONObject().put("platform", "android").put("appName", "telegram").put("appVersion", z21.c).put("maxProtocolVersion", 2).put("features", new JSONArray().put(new JSONObject().put("name", "SendTransaction").put("maxMessages", 255)).put(new JSONObject().put("name", "SignMessage").put("maxMessages", 255)).put(new JSONObject().put("name", "SignData").put("types", new JSONArray().put("text").put("binary").put("cell"))))));
                        if (str3 != null) {
                            put2.put("response", new JSONObject().put("error", new JSONObject().put("code", 400).put("message", "Embedded request is not supported")));
                        }
                        JSONObject jSONObject8 = WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, str, bArr, new JSONObject().put("encrypt", put2));
                        jSONObject8.put("challengeAnswer", jSONObject7.getString("challengeAnswer"));
                        zzf zzfVar = new zzf(jSONObject8);
                        zzfVar.e = obj;
                        return zzfVar;
                    }
                    ej6.j("Invalid connect event ID");
                    return null;
                } else {
                    ej6.j("Missing ton_addr item");
                    return null;
                }
            }
        } else {
            ej6.j("Empty connect request");
            return null;
        }
    }

    public static zzf t(pa5 pa5Var, lvc lvcVar, String str, byte[] bArr, long j) {
        if (j >= 0 && lvcVar.client_id != null) {
            return new zzf(WalletEngine2.tonConnectCrypto(pa5Var, lvcVar, str, bArr, new JSONObject().put("encrypt", new JSONObject().put("event", "disconnect").put("id", j).put("payload", new JSONObject()))));
        }
        ej6.j("Invalid disconnect session or event ID");
        return null;
    }

    public static TextView v(Context context, CharSequence charSequence, int i, ule uleVar) {
        TextView textView = new TextView(context);
        textView.setText(charSequence);
        textView.setTextSize(1, i);
        ane.X(textView, yle.A6, uleVar);
        textView.setGravity(17);
        return textView;
    }

    public static boolean w(qc5 qc5Var) {
        if (qc5Var != null) {
            try {
                JSONArray jSONArray = j0i.c(qc5Var.a).getJSONArray("items");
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
        ej6.j(str.concat(" must be a string"));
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
        StringBuilder p = nu8.p("[gram-wallet] TON Connect ", str, ": ");
        if (tL_error == null) {
            k = "";
        } else {
            k = mob.k(new StringBuilder("code="), tL_error.code, " ");
        }
        p.append(k);
        p.append(str2);
        ug4.d(p.toString());
        return str2;
    }

    public final boolean A(rc5 rc5Var) {
        if (!rc5Var.q) {
            String str = rc5Var.h;
            c cVar = this.b;
            if (Objects.equals(str, cVar.A()) && Arrays.equals(rc5Var.g, cVar.G())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void B(rc5 rc5Var, pa5 pa5Var, ubf ubfVar) {
        WalletEngine2 walletEngine2 = this.b.b;
        if (walletEngine2 != null) {
            boolean A = A(rc5Var);
            int i = rc5Var.b;
            lvc lvcVar = rc5Var.a;
            if (A && !i(rc5Var)) {
                String string = mk7.w1(this.a).d4.getString(k(lvcVar.id, i).concat(".transfer"), null);
                if (string != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        ?? tLMethod = new TLMethod();
                        tLMethod.user_id = new TLObject();
                        tLMethod.data_normal = Base64.decode(jSONObject.getString("boc"), 2);
                        tLMethod.random_id = jSONObject.getLong("randomId");
                        this.f.sendRequestTyped(tLMethod, new lc((byte) 0), new ao1(this, ubfVar, rc5Var, pa5Var, tLMethod, (byte) 5));
                        return;
                    } catch (Exception e) {
                        ubfVar.a(h("restore transfer", e));
                        return;
                    }
                }
                tc5 tc5Var = rc5Var.f;
                walletEngine2.prepareTonConnectTransfer(pa5Var, tc5Var, "ton-connect:" + lvcVar.id + ":" + i, new ew0(this, rc5Var, pa5Var, ubfVar, (byte) 9));
                return;
            }
        }
        y(rc5Var, pa5Var, null, 0, "Wallet unavailable or request expired", ubfVar);
    }

    public final void E(long j, int i, JSONObject jSONObject, ubf ubfVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.session_id = j;
        tLMethod.msg_id = i;
        tLMethod.trace_id = jSONObject.optString("traceId", null);
        tLMethod.body = Base64.decode(jSONObject.optString("body"), 2);
        this.f.sendRequestTyped(tLMethod, new lc((byte) 0), new fi(this, ubfVar, jSONObject, j, i));
    }

    public final boolean c(qc5 qc5Var, lvc lvcVar, String str, byte[] bArr) {
        ivc ivcVar;
        lvc lvcVar2 = qc5Var.e;
        if (!lvcVar2.closed && !lvcVar2.closing && lvcVar2.manifest_error == null && (ivcVar = lvcVar2.manifest) != null && Objects.equals(ivcVar.url, lvcVar.manifest.url) && Objects.equals(qc5Var.e.manifest.name, lvcVar.manifest.name)) {
            z4d z4dVar = qc5Var.e.manifest.icon;
            z4d z4dVar2 = lvcVar.manifest.icon;
            if ((z4dVar == z4dVar2 || (z4dVar != null && z4dVar2 != null && Objects.equals(z4dVar.url, z4dVar2.url))) && Arrays.equals(qc5Var.e.nonce, lvcVar.nonce)) {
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

    public final void d(int i, long j, ubf ubfVar) {
        long j2 = i;
        mk7.w1(this.a).d4.edit().remove(k(j, j2)).remove(k(j, j2).concat(".transfer")).apply();
        rc5 rc5Var = this.g;
        if (rc5Var != null && rc5Var.a.id == j && rc5Var.b == i) {
            rc5Var.n = true;
        }
        ubfVar.a(null);
    }

    public final void e(rc5 rc5Var, boolean z, ubf ubfVar) {
        boolean z2 = rc5Var.m;
        lvc lvcVar = rc5Var.a;
        if (z2) {
            return;
        }
        if (!rc5Var.n && !i(rc5Var) && A(rc5Var) && (z || rc5Var.l >= 0 || "disconnect".equals(rc5Var.e) || rc5Var.p)) {
            rc5Var.m = true;
            xi7 xi7Var = new xi7(this, rc5Var, ubfVar, (byte) 26);
            String string = mk7.w1(this.a).d4.getString(k(lvcVar.id, rc5Var.b), null);
            if (string != null) {
                try {
                    try {
                        E(lvcVar.id, rc5Var.b, new JSONObject(string), xi7Var);
                    } catch (Exception e) {
                        e = e;
                        xi7Var = xi7Var;
                        xi7Var.a(h("restore response", e));
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                this.b.H(true, false, false, new aa5(this, xi7Var, rc5Var, z, (byte) 1));
            }
        } else {
            ubfVar.a("Request expired, was processed, or the wallet changed");
        }
    }

    public final boolean i(rc5 rc5Var) {
        long currentTime = this.f.getCurrentTime();
        if (rc5Var.c > currentTime) {
            tc5 tc5Var = rc5Var.f;
            if (tc5Var != null) {
                long j = tc5Var.a;
                if (j == 0 || j > currentTime) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void l(lvc lvcVar, String str, a82 a82Var) {
        if (!this.c.remove(Long.valueOf(lvcVar.id))) {
            return;
        }
        if (str == null) {
            Collection.EL.removeIf(this.d, new vb5(lvcVar, (byte) 1));
            this.b.Z();
        }
        a82Var.a(str);
    }

    public final void o(int i, long j) {
        rc5 rc5Var = this.g;
        if (rc5Var != null && rc5Var.a.id == j && rc5Var.b == i && !rc5Var.m) {
            rc5Var.n = true;
            Runnable runnable = rc5Var.r;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void p(lvc lvcVar) {
        ivc ivcVar;
        ivc ivcVar2;
        z4d z4dVar;
        z4d z4dVar2;
        vb5 vb5Var = new vb5(lvcVar, (byte) 0);
        ArrayList arrayList = this.d;
        Collection.EL.removeIf(arrayList, vb5Var);
        if (!lvcVar.closed) {
            arrayList.add(lvcVar);
        }
        rc5 rc5Var = this.g;
        if (rc5Var != null) {
            lvc lvcVar2 = rc5Var.a;
            if (lvcVar2.id == lvcVar.id && (lvcVar.closed || lvcVar.closing || !Objects.equals(lvcVar.client_id, lvcVar2.client_id) || !Arrays.equals(lvcVar.nonce, lvcVar2.nonce) || (ivcVar = lvcVar.manifest) == null || (ivcVar2 = lvcVar2.manifest) == null || !Objects.equals(ivcVar.url, ivcVar2.url) || !Objects.equals(lvcVar.manifest.name, lvcVar2.manifest.name) || ((z4dVar = lvcVar.manifest.icon) != (z4dVar2 = lvcVar2.manifest.icon) && (z4dVar == null || z4dVar2 == null || !Objects.equals(z4dVar.url, z4dVar2.url))))) {
                rc5Var.q = true;
                o(rc5Var.b, lvcVar.id);
            }
        }
        ex7.f(this.a).k(ex7.i4, this.b, lvcVar);
    }

    public final void u(rc5 rc5Var) {
        rc5Var.r = null;
        if (!rc5Var.m && this.g == rc5Var) {
            this.g = null;
        }
    }

    public final void y(rc5 rc5Var, pa5 pa5Var, Object obj, int i, String str, ubf ubfVar) {
        Utilities.e.b(new bv(this, rc5Var, i, obj, str, pa5Var, ubfVar, (byte) 6));
    }
}
