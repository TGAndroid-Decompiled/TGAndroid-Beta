package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
public abstract class o9c extends ky0 implements zr7 {
    public static final String[] N1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap O1;
    public boolean A1;
    public boolean B1;
    public final z8c C1;
    public final n9c D1;
    public final yrb E1;
    public final jsb F1;
    public final View G1;
    public final TextView H1;
    public e I1;
    public qic J1;
    public boolean K1;
    public final tm L1;
    public Boolean M1;
    public Integer h1;
    public final CharSequence i1;
    public final TLRPC.InputPeer j1;
    public final int k1;
    public final boolean l1;
    public final TL_iv.RichMessage m1;
    public final ip9 n1;
    public final ip9 o1;
    public final String p1;
    public String q1;
    public String r1;
    public final l9c s1;
    public final t8 t1;
    public final y8c u1;
    public final ma6 v1;
    public final Drawable w1;
    public final Drawable x1;
    public int y1;
    public int z1;

    public o9c(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, TL_iv.RichMessage richMessage) {
        super(1, (rtb) null, context, false);
        String charSequence2;
        View view;
        this.A1 = wtb.I.o();
        this.K1 = true;
        this.s0 = 0;
        F();
        this.i1 = charSequence;
        this.j1 = inputPeer;
        this.k1 = i;
        this.l1 = z;
        this.m1 = richMessage;
        this.p1 = str;
        this.q1 = str2;
        h9c h9cVar = new h9c(this, context);
        this.b = h9cVar;
        this.L1 = new tm(320L, h9cVar, j63.h);
        t8 t8Var = new t8(context);
        this.t1 = t8Var;
        t8Var.setPadding(ol.M(22.0f), ol.M(12.0f), ol.M(22.0f), ol.M(6.0f));
        t8Var.setTextSize(1, lka.R0);
        int i2 = wtb.j5;
        uub.X(t8Var, i2, null);
        qub K = uub.K(0.2f, i2);
        uub.n(t8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        t8Var.setText(sx3.m(charSequence2, t8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.u1 = new FrameLayout(context);
        ma6 ma6Var = new ma6(context, null);
        this.v1 = ma6Var;
        ma6Var.setDisablePaddingsOffsetY(true);
        ma6Var.setPadding(ol.M(22.0f), ol.M(12.0f), ol.M(22.0f), ol.M(6.0f));
        ma6Var.setTextSize(1, lka.R0);
        uub.X(ma6Var, i2, null);
        uub.G(ma6Var, wtb.Xc, null);
        ma6Var.setTextIsSelectable(true);
        uub.C(ma6Var, wtb.lg, null);
        int v0 = wtb.v0(wtb.mg, this.H0);
        this.z1 = v0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !caf.b()) {
                Drawable textSelectHandleLeft = ma6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(v0, mode);
                ma6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.w1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = ma6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(v0, mode);
                ma6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.x1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.u1.addView(this.v1, sye.c(-1.0f, -1));
        if (this.m1 != null) {
            ip9 ip9Var = new ip9(this.a, null, context);
            this.n1 = ip9Var;
            ip9Var.setPadding(ol.M(22.0f), ol.M(12.0f), ol.M(22.0f), ol.M(6.0f));
            ip9Var.set(this.m1);
            ip9Var.setTranslationLoading(true);
            ip9 ip9Var2 = new ip9(this.a, null, context);
            this.o1 = ip9Var2;
            ip9Var2.setPadding(ol.M(22.0f), ol.M(12.0f), ol.M(22.0f), ol.M(6.0f));
        }
        z8c z8cVar = new z8c(this, context);
        this.C1 = z8cVar;
        z8cVar.setOverScrollMode(1);
        z8cVar.setPadding(0, ol.M(56.0f) + ol.m, 0, ol.M(80.0f));
        z8cVar.setClipToPadding(true);
        u86 u86Var = new u86();
        z8cVar.setLayoutManager(u86Var);
        if (this.m1 != null) {
            view = this.n1;
        } else {
            view = this.t1;
        }
        ?? rc9Var = new rc9();
        rc9Var.e = 1;
        rc9Var.c = context;
        rc9Var.d = view;
        this.D1 = rc9Var;
        z8cVar.setAdapter(rc9Var);
        z8cVar.setOnScrollListener(new a9c(this));
        b9c b9cVar = new b9c(this);
        b9cVar.n(180L);
        b9cVar.o(new LinearInterpolator());
        z8cVar.setItemAnimator(b9cVar);
        this.b.addView(z8cVar, sye.e(-1, -2, 80));
        yrb yrbVar = new yrb();
        this.E1 = yrbVar;
        yrbVar.Q(z8cVar);
        yrbVar.z0 = u86Var;
        jsb m = yrbVar.m(context);
        this.F1 = m;
        ol.C2(m);
        this.b.addView(m, sye.e(-1, -1, 119));
        ip9 ip9Var3 = this.o1;
        if (ip9Var3 != null) {
            ip9Var3.setTextSelectionHelper(yrbVar);
        }
        l9c l9cVar = new l9c(this, context);
        this.s1 = l9cVar;
        this.b.addView(l9cVar, sye.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        uub.h(wtb.h5, null, frameLayout);
        View view2 = new View(context);
        this.G1 = view2;
        uub.h(wtb.V5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, sye.a(-1.0f, ol.f1() / ol.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.H1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        uub.X(textView, wtb.Ji, null);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(of6.M0(2131751994, null));
        int w0 = wtb.w0(null, wtb.Fi, false);
        this.y1 = w0;
        textView.setBackground(ntb.e(w0, 24.0f));
        textView.setOnClickListener(new fya(this, (byte) 22));
        frameLayout.addView(textView, sye.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, sye.e(-1, -2, 87));
        N0();
    }

    public static String B0() {
        return yg7.e1().getString("translate_to_language", of6.D0().y.getLanguage());
    }

    public static HashMap C0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = sx3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                qx3 qx3Var = (qx3) j.get(i);
                if (qx3Var != null && qx3Var.c != null) {
                    String substring = charSequence2.substring(qx3Var.a, qx3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(qx3Var);
                }
            }
        }
        return hashMap;
    }

    public static String E0(String str, boolean[] zArr, boolean[] zArr2) {
        lf6 lf6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = of6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = of6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String M0 = M0(str, false);
        if (M0 == null) {
            M0 = M0(str3, false);
        }
        if (M0 != null) {
            return M0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        lf6 lf6Var2 = of6.D0().B;
        Iterator it = of6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                lf6Var = (lf6) it.next();
                String str4 = lf6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = lf6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = lf6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                lf6Var = null;
                break;
            }
        }
        if (lf6Var == null) {
            return null;
        }
        if (lf6Var2 != null && "en".equals(lf6Var2.f)) {
            return lf6Var.b;
        }
        return lf6Var.a;
    }

    public static String F0(String str) {
        String E0 = E0(str, null, null);
        if (E0 == null) {
            return null;
        }
        return E0.substring(0, 1).toUpperCase() + E0.substring(1);
    }

    public static TLRPC.TL_textWithEntities G0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        qx3 qx3Var;
        ArrayList<TLRPC.MessageEntity> arrayList;
        if (tL_textWithEntities2 != null && tL_textWithEntities2.text != null) {
            for (int i = 0; i < tL_textWithEntities2.entities.size(); i++) {
                TLRPC.MessageEntity messageEntity = tL_textWithEntities2.entities.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                    if (messageEntity.url != null) {
                        String str = tL_textWithEntities2.text;
                        int i2 = messageEntity.offset;
                        String substring = str.substring(i2, messageEntity.length + i2);
                        if (TextUtils.equals(substring, messageEntity.url)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = messageEntity.offset;
                            tL_messageEntityUrl.length = messageEntity.length;
                            tL_textWithEntities2.entities.set(i, tL_messageEntityUrl);
                        } else if (messageEntity.url.startsWith("https://t.me/") && substring.startsWith("@") && TextUtils.equals(substring.substring(1), messageEntity.url.substring(13))) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            tL_messageEntityMention.offset = messageEntity.offset;
                            tL_messageEntityMention.length = messageEntity.length;
                            tL_textWithEntities2.entities.set(i, tL_messageEntityMention);
                        }
                    }
                } else if ((messageEntity instanceof TLRPC.TL_messageEntityPre) && tL_textWithEntities != null && (arrayList = tL_textWithEntities.entities) != null && i < arrayList.size() && (tL_textWithEntities.entities.get(i) instanceof TLRPC.TL_messageEntityPre)) {
                    messageEntity.language = tL_textWithEntities.entities.get(i).language;
                }
            }
            if (tL_textWithEntities != null && tL_textWithEntities.text != null && !tL_textWithEntities.entities.isEmpty()) {
                HashMap C0 = C0(tL_textWithEntities.text);
                HashMap C02 = C0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = messageEntity2.offset;
                        String substring2 = str2.substring(i4, messageEntity2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) C0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) C02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        qx3 qx3Var2 = (qx3) arrayList2.get(i5);
                                        int i6 = qx3Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && qx3Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (qx3Var = (qx3) arrayList3.get(i5)) != null) {
                                    int i8 = qx3Var.b;
                                    int i9 = qx3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!ol.A1(i9, i8, i11, messageEntity3.length + i11)) {
                                                }
                                            }
                                            i10++;
                                        } else {
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji2 = (TLRPC.TL_messageEntityCustomEmoji) messageEntity2;
                                            tL_messageEntityCustomEmoji.document_id = tL_messageEntityCustomEmoji2.document_id;
                                            tL_messageEntityCustomEmoji.document = tL_messageEntityCustomEmoji2.document;
                                            tL_messageEntityCustomEmoji.offset = i9;
                                            tL_messageEntityCustomEmoji.length = i8 - i9;
                                            tL_textWithEntities2.entities.add(tL_messageEntityCustomEmoji);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return tL_textWithEntities2;
        }
        return null;
    }

    public static void J0(String str) {
        yg7.e1().edit().putString("translate_to_language", str).apply();
    }

    public static e9c K0(Activity activity, bw1 bw1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, fp1 fp1Var, Runnable runnable) {
        e9c e9cVar = new e9c(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        e9cVar.I0(z2);
        e9cVar.I1 = bw1Var;
        e9cVar.J1 = fp1Var;
        if (bw1Var.getParentActivity() != null) {
            bw1Var.showDialog(e9cVar);
        }
        return e9cVar;
    }

    public static void L0(Context context, e eVar, String str, String str2, CharSequence charSequence, y22 y22Var, ncb ncbVar) {
        if (context == null) {
            return;
        }
        g9c g9cVar = new g9c(context, str, str2, charSequence, ncbVar);
        g9cVar.I0(false);
        g9cVar.I1 = eVar;
        g9cVar.J1 = y22Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(g9cVar);
                return;
            }
            return;
        }
        g9cVar.show();
    }

    public static String M0(String str, boolean z) {
        Locale locale;
        Locale locale2;
        if (str != null) {
            if (O1 == null) {
                O1 = new HashMap();
                try {
                    Locale[] availableLocales = Locale.getAvailableLocales();
                    for (int i = 0; i < availableLocales.length; i++) {
                        O1.put(availableLocales[i].getLanguage(), availableLocales[i]);
                        String country = availableLocales[i].getCountry();
                        if (country != null && country.length() > 0) {
                            HashMap hashMap = O1;
                            hashMap.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            String lowerCase = str.replace("_", "-").toLowerCase();
            try {
                Locale locale3 = (Locale) O1.get(lowerCase);
                if (locale3 != null) {
                    if (z) {
                        locale = locale3;
                    } else {
                        locale = Locale.getDefault();
                    }
                    String displayLanguage = locale3.getDisplayLanguage(locale);
                    if (lowerCase.contains("-")) {
                        if (z) {
                            locale2 = locale3;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        String displayCountry = locale3.getDisplayCountry(locale2);
                        if (!TextUtils.isEmpty(displayCountry)) {
                            return displayLanguage + " (" + displayCountry + ")";
                        }
                        return displayLanguage;
                    }
                    return displayLanguage;
                }
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    public static void y0(String str, String str2, String str3, iic iicVar) {
        if (str2 == null) {
            jye.b(str, new x8c(iicVar, str, str3), new x8c(iicVar, str, str3), false);
            return;
        }
        String encode = Uri.encode(str);
        if (encode.length() > 5000) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < encode.length()) {
                int min = Math.min(i + 5000, encode.length());
                int i2 = min - 1;
                int lastIndexOf = encode.lastIndexOf("%0A", i2);
                if (lastIndexOf < i) {
                    lastIndexOf = -1;
                }
                if (lastIndexOf == -1) {
                    int lastIndexOf2 = encode.lastIndexOf("%20", i2);
                    if (lastIndexOf2 >= i) {
                        lastIndexOf = lastIndexOf2;
                    } else {
                        lastIndexOf = -1;
                    }
                }
                if (lastIndexOf != -1) {
                    min = lastIndexOf + 3;
                }
                arrayList.add(encode.substring(i, min));
                i = min;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(null);
            }
            boolean[] zArr = new boolean[1];
            int i4 = 0;
            while (i4 < arrayList.size()) {
                iic iicVar2 = iicVar;
                new d9c(str2, str3, (String) arrayList.get(i4), new f(zArr, arrayList2, i4, iicVar2, (byte) 10)).start();
                i4++;
                iicVar = iicVar2;
            }
            return;
        }
        new d9c(str2, str3, encode, iicVar).start();
    }

    public static String z0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public final float A0(boolean z) {
        tm tmVar;
        z8c z8cVar = this.C1;
        float top = z8cVar.getTop();
        if (z8cVar.getChildCount() >= 1) {
            top += Math.max(0, z8cVar.getChildAt(z8cVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - ol.M(78.0f));
        if (z && (tmVar = this.L1) != null) {
            if (!z8cVar.J1 && !this.B1) {
                return tmVar.e(false, max);
            }
            tmVar.e(true, max);
        }
        return max;
    }

    public final boolean D0() {
        z8c z8cVar;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            z8cVar = this.C1;
            if (i >= z8cVar.getChildCount()) {
                break;
            }
            if (RecyclerView.S(z8cVar.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (z8cVar.getHeight() - z8cVar.getPaddingTop()) - z8cVar.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    @Override
    public final void E() {
        if (this.h1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h1.intValue(), true);
            this.h1 = null;
        }
        super.E();
    }

    public final CharSequence H0(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (this.J1 != null || this.I1 != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                if (spanStart != -1 && spanEnd != -1) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                    spannableStringBuilder.setSpan(new r1(this, uRLSpan, (byte) 9), spanStart, spanEnd, 33);
                }
            }
        }
        return sx3.m(spannableStringBuilder, this.v1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void I0(boolean z) {
        ma6 ma6Var = this.v1;
        if (ma6Var != null) {
            ma6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            ol.g2();
            return;
        }
        getWindow().clearFlags(8192);
        ol.g2();
    }

    public final void N0() {
        String charSequence;
        if (this.h1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h1.intValue(), true);
            this.h1 = null;
        }
        if ("alternative".equalsIgnoreCase(yg7.s1(this.a).l4.T2.f)) {
            O0();
            return;
        }
        String str = this.q1;
        if (str != null) {
            str = str.split("_")[0];
        }
        if ("nb".equals(str)) {
            str = "no";
        }
        if (this.m1 != null && this.j1 != null) {
            TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
            tL_messages_translateRichMessage.flags |= 1;
            tL_messages_translateRichMessage.peer = this.j1;
            tL_messages_translateRichMessage.id.add(Integer.valueOf(this.k1));
            tL_messages_translateRichMessage.to_lang = yac.D(str);
            this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateRichMessage, new hv9(this, (byte) 17)));
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence charSequence2 = this.i1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.l1 && this.j1 != null) {
            TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.peer = this.j1;
            tL_messages_summarizeText.id = this.k1;
            tL_messages_summarizeText.to_lang = yac.D(str);
            this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_summarizeText, new pc((byte) 0), new le7(this, tL_textWithEntities, (byte) 16)));
            return;
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        TLRPC.InputPeer inputPeer = this.j1;
        int i = tL_messages_translateText.flags;
        if (inputPeer != null) {
            tL_messages_translateText.flags = i | 1;
            tL_messages_translateText.peer = inputPeer;
            tL_messages_translateText.id.add(Integer.valueOf(this.k1));
        } else {
            tL_messages_translateText.flags = i | 2;
            tL_messages_translateText.text.add(tL_textWithEntities);
        }
        tL_messages_translateText.to_lang = yac.D(str);
        this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateText, new yxa(this, tL_textWithEntities, (byte) 18)));
    }

    public final void O0() {
        String charSequence;
        CharSequence charSequence2 = this.i1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        String str = this.p1;
        if (str != null) {
            str = str.split("_")[0];
        }
        String str2 = "no";
        if ("nb".equals(str)) {
            str = "no";
        }
        String str3 = this.q1;
        if (str3 != null) {
            str3 = str3.split("_")[0];
        }
        if (!"nb".equals(str3)) {
            str2 = str3;
        }
        y0(charSequence, str, str2, new z9b(this, (byte) 9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            this.t1.invalidate();
            this.v1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ds7.e().n(this, ds7.l4);
        ds7.e().n(this, ds7.L5);
        ds7.e().n(this, ds7.K5);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = wtb.w0(null, wtb.Fi, false);
            TextView textView = this.H1;
            if (textView != null && (w0 != this.y1 || this.A1 != wtb.I.o())) {
                this.y1 = w0;
                this.A1 = wtb.I.o();
                textView.setBackground(ntb.e(w0, 24.0f));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            int v0 = wtb.v0(wtb.mg, this.H0);
            if (v0 != this.z1) {
                this.z1 = v0;
                Drawable drawable = this.w1;
                if (drawable != null) {
                    drawable.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable2 = this.x1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ds7.e().b(this, ds7.l4);
        ds7.e().b(this, ds7.L5);
        ds7.e().b(this, ds7.K5);
    }

    @Override
    public final boolean z() {
        return false;
    }
}
