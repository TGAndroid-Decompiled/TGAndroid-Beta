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
import org.telegram.tlgen.TLMethod_messages_summarizeText;
import org.telegram.tlgen.TLMethod_messages_translateRichMessage;
import org.telegram.tlgen.TLMethod_messages_translateText;
import org.telegram.ui.ActionBar.e;
public abstract class voc extends i01 implements f38 {
    public static final String[] Q1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap R1;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final goc F1;
    public final uoc G1;
    public final m6c H1;
    public final x6c I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public lyc M1;
    public boolean N1;
    public final io O1;
    public Boolean P1;
    public Integer k1;
    public final CharSequence l1;
    public final TLRPC.InputPeer m1;
    public final int n1;
    public final boolean o1;
    public final TL_iv.RichMessage p1;
    public final l1a q1;
    public final l1a r1;
    public final String s1;
    public String t1;
    public String u1;
    public final soc v1;
    public final w8 w1;
    public final foc x1;
    public final vj6 y1;
    public final Drawable z1;

    public voc(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, TL_iv.RichMessage richMessage) {
        super(1, (h8c) null, context, false);
        String charSequence2;
        View view;
        this.D1 = l8c.I.o();
        this.N1 = true;
        this.v0 = 0;
        E();
        this.l1 = charSequence;
        this.m1 = inputPeer;
        this.n1 = i;
        this.o1 = z;
        this.p1 = richMessage;
        this.s1 = str;
        this.t1 = str2;
        ooc oocVar = new ooc(this, context);
        this.b = oocVar;
        this.O1 = new io(320L, oocVar, m93.h);
        w8 w8Var = new w8(context);
        this.w1 = w8Var;
        w8Var.setPadding(cn.M(22.0f), cn.M(12.0f), cn.M(22.0f), cn.M(6.0f));
        w8Var.setTextSize(1, yxa.S0);
        int i2 = l8c.d5;
        n9c.X(w8Var, i2, null);
        j9c K = n9c.K(0.2f, i2);
        n9c.n(w8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        w8Var.setText(u24.m(charSequence2, w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new FrameLayout(context);
        vj6 vj6Var = new vj6(context, null);
        this.y1 = vj6Var;
        vj6Var.setDisablePaddingsOffsetY(true);
        vj6Var.setPadding(cn.M(22.0f), cn.M(12.0f), cn.M(22.0f), cn.M(6.0f));
        vj6Var.setTextSize(1, yxa.S0);
        n9c.X(vj6Var, i2, null);
        n9c.G(vj6Var, l8c.Rc, null);
        vj6Var.setTextIsSelectable(true);
        n9c.C(vj6Var, l8c.fg, null);
        int u0 = l8c.u0(l8c.gg, this.K0);
        this.C1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !esf.b()) {
                Drawable textSelectHandleLeft = vj6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                vj6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.z1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = vj6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                vj6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.A1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.x1.addView(this.y1, mgf.c(-1.0f, -1));
        if (this.p1 != null) {
            l1a l1aVar = new l1a(this.a, null, context);
            this.q1 = l1aVar;
            l1aVar.setPadding(cn.M(22.0f), cn.M(12.0f), cn.M(22.0f), cn.M(6.0f));
            l1aVar.set(this.p1);
            l1aVar.setTranslationLoading(true);
            l1a l1aVar2 = new l1a(this.a, null, context);
            this.r1 = l1aVar2;
            l1aVar2.setPadding(cn.M(22.0f), cn.M(12.0f), cn.M(22.0f), cn.M(6.0f));
        }
        goc gocVar = new goc(this, context);
        this.F1 = gocVar;
        gocVar.setOverScrollMode(1);
        gocVar.setPadding(0, cn.M(56.0f) + cn.m, 0, cn.M(80.0f));
        gocVar.setClipToPadding(true);
        di6 di6Var = new di6();
        gocVar.setLayoutManager(di6Var);
        if (this.p1 != null) {
            view = this.q1;
        } else {
            view = this.w1;
        }
        ?? zo9Var = new zo9();
        zo9Var.e = 1;
        zo9Var.c = context;
        zo9Var.d = view;
        this.G1 = zo9Var;
        gocVar.setAdapter(zo9Var);
        gocVar.setOnScrollListener(new hoc(this));
        ioc iocVar = new ioc(this);
        iocVar.n(180L);
        iocVar.o(new LinearInterpolator());
        gocVar.setItemAnimator(iocVar);
        this.b.addView(gocVar, mgf.e(-1, -2, 80));
        m6c m6cVar = new m6c();
        this.H1 = m6cVar;
        m6cVar.Q(gocVar);
        m6cVar.z0 = di6Var;
        x6c m = m6cVar.m(context);
        this.I1 = m;
        cn.F2(m);
        this.b.addView(m, mgf.e(-1, -1, 119));
        l1a l1aVar3 = this.r1;
        if (l1aVar3 != null) {
            l1aVar3.setTextSelectionHelper(m6cVar);
        }
        soc socVar = new soc(this, context);
        this.v1 = socVar;
        this.b.addView(socVar, mgf.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        n9c.h(l8c.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        n9c.h(l8c.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, mgf.a(-1.0f, cn.i1() / cn.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        n9c.X(textView, l8c.Bi, null);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(xo6.M0(2131751960, null));
        int v0 = l8c.v0(null, l8c.xi, false);
        this.B1 = v0;
        textView.setBackground(d8c.e(v0, 24.0f));
        textView.setOnClickListener(new rxa(this, (byte) 29));
        frameLayout.addView(textView, mgf.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, mgf.e(-1, -2, 87));
        P0();
    }

    public static SpannableStringBuilder A0(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            return null;
        }
        spannableStringBuilder.replace(0, 1, (CharSequence) spannableStringBuilder.toString().substring(0, 1).toUpperCase());
        return spannableStringBuilder;
    }

    public static String B0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public static String D0() {
        return pq7.f1().getString("translate_to_language", xo6.D0().y.getLanguage());
    }

    public static HashMap E0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = u24.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                s24 s24Var = (s24) j.get(i);
                if (s24Var != null && s24Var.c != null) {
                    String substring = charSequence2.substring(s24Var.a, s24Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(s24Var);
                }
            }
        }
        return hashMap;
    }

    public static String G0(String str, boolean[] zArr, boolean[] zArr2) {
        uo6 uo6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = xo6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = xo6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String O0 = O0(str, false);
        if (O0 == null) {
            O0 = O0(str3, false);
        }
        if (O0 != null) {
            return O0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        uo6 uo6Var2 = xo6.D0().B;
        Iterator it = xo6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                uo6Var = (uo6) it.next();
                String str4 = uo6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = uo6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = uo6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                uo6Var = null;
                break;
            }
        }
        if (uo6Var == null) {
            return null;
        }
        if (uo6Var2 != null && "en".equals(uo6Var2.f)) {
            return uo6Var.b;
        }
        return uo6Var.a;
    }

    public static String H0(String str) {
        String G0 = G0(str, null, null);
        if (G0 == null) {
            return null;
        }
        return G0.substring(0, 1).toUpperCase() + G0.substring(1);
    }

    public static TLRPC.TL_textWithEntities I0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        s24 s24Var;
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
                HashMap E0 = E0(tL_textWithEntities.text);
                HashMap E02 = E0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = messageEntity2.offset;
                        String substring2 = str2.substring(i4, messageEntity2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) E0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) E02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        s24 s24Var2 = (s24) arrayList2.get(i5);
                                        int i6 = s24Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && s24Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (s24Var = (s24) arrayList3.get(i5)) != null) {
                                    int i8 = s24Var.b;
                                    int i9 = s24Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!cn.D1(i9, i8, i11, messageEntity3.length + i11)) {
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

    public static void L0(String str) {
        pq7.f1().edit().putString("translate_to_language", str).apply();
    }

    public static loc M0(Activity activity, yx1 yx1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, gr1 gr1Var, Runnable runnable) {
        loc locVar = new loc(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        locVar.K0(z2);
        locVar.L1 = yx1Var;
        locVar.M1 = gr1Var;
        if (yx1Var.getParentActivity() != null) {
            yx1Var.showDialog(locVar);
        }
        return locVar;
    }

    public static void N0(Context context, e eVar, String str, String str2, CharSequence charSequence, c52 c52Var, vub vubVar) {
        if (context == null) {
            return;
        }
        noc nocVar = new noc(context, str, str2, charSequence, vubVar);
        nocVar.K0(false);
        nocVar.L1 = eVar;
        nocVar.M1 = c52Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(nocVar);
                return;
            }
            return;
        }
        nocVar.show();
    }

    public static String O0(String str, boolean z) {
        Locale locale;
        Locale locale2;
        if (str != null) {
            if (R1 == null) {
                R1 = new HashMap();
                try {
                    Locale[] availableLocales = Locale.getAvailableLocales();
                    for (int i = 0; i < availableLocales.length; i++) {
                        R1.put(availableLocales[i].getLanguage(), availableLocales[i]);
                        String country = availableLocales[i].getCountry();
                        if (country != null && country.length() > 0) {
                            HashMap hashMap = R1;
                            hashMap.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            String lowerCase = str.replace("_", "-").toLowerCase();
            try {
                Locale locale3 = (Locale) R1.get(lowerCase);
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

    public static void z0(String str, String str2, String str3, dyc dycVar) {
        if (str2 == null) {
            ggf.b(str, new eoc(dycVar, str, str3), new eoc(dycVar, str, str3), false);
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
                dyc dycVar2 = dycVar;
                new koc(str2, str3, (String) arrayList.get(i4), new e(zArr, arrayList2, i4, dycVar2, (byte) 10)).start();
                i4++;
                dycVar = dycVar2;
            }
            return;
        }
        new koc(str2, str3, encode, dycVar).start();
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final float C0(boolean z) {
        io ioVar;
        goc gocVar = this.F1;
        float top = gocVar.getTop();
        if (gocVar.getChildCount() >= 1) {
            top += Math.max(0, gocVar.getChildAt(gocVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - cn.M(78.0f));
        if (z && (ioVar = this.O1) != null) {
            if (!gocVar.M1 && !this.E1) {
                return ioVar.f(false, max);
            }
            ioVar.f(true, max);
        }
        return max;
    }

    @Override
    public final void D() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        super.D();
    }

    public final boolean F0() {
        goc gocVar;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            gocVar = this.F1;
            if (i >= gocVar.getChildCount()) {
                break;
            }
            if (RecyclerView.U(gocVar.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (gocVar.getHeight() - gocVar.getPaddingTop()) - gocVar.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public final CharSequence J0(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (this.M1 != null || this.L1 != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                if (spanStart != -1 && spanEnd != -1) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                    spannableStringBuilder.setSpan(new q1(this, uRLSpan, (byte) 9), spanStart, spanEnd, 33);
                }
            }
        }
        return u24.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void K0(boolean z) {
        vj6 vj6Var = this.y1;
        if (vj6Var != null) {
            vj6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            cn.j2();
            return;
        }
        getWindow().clearFlags(8192);
        cn.j2();
    }

    public final void P0() {
        String charSequence;
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        if ("alternative".equalsIgnoreCase(pq7.v1(this.a).r4.Y2.f)) {
            Q0();
            return;
        }
        String str = this.t1;
        if (str != null) {
            str = str.split("_")[0];
        }
        if ("nb".equals(str)) {
            str = "no";
        }
        if (this.p1 != null && this.m1 != null) {
            TLMethod_messages_translateRichMessage tLMethod_messages_translateRichMessage = new TLMethod_messages_translateRichMessage();
            tLMethod_messages_translateRichMessage.flags |= 1;
            tLMethod_messages_translateRichMessage.peer = this.m1;
            tLMethod_messages_translateRichMessage.id.add(Integer.valueOf(this.n1));
            tLMethod_messages_translateRichMessage.to_lang = hqc.E(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_translateRichMessage, new aka(this, (byte) 16)));
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence charSequence2 = this.l1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.o1 && this.m1 != null) {
            TLMethod_messages_summarizeText tLMethod_messages_summarizeText = new TLMethod_messages_summarizeText();
            tLMethod_messages_summarizeText.peer = this.m1;
            tLMethod_messages_summarizeText.id = this.n1;
            tLMethod_messages_summarizeText.to_lang = hqc.E(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_summarizeText, new oc((byte) 0), new nn7(this, tL_textWithEntities, (byte) 18)));
            return;
        }
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        TLRPC.InputPeer inputPeer = this.m1;
        int i = tLMethod_messages_translateText.flags;
        if (inputPeer != null) {
            tLMethod_messages_translateText.flags = i | 1;
            tLMethod_messages_translateText.peer = inputPeer;
            tLMethod_messages_translateText.id.add(Integer.valueOf(this.n1));
        } else {
            tLMethod_messages_translateText.flags = i | 2;
            tLMethod_messages_translateText.text.add(tL_textWithEntities);
        }
        tLMethod_messages_translateText.to_lang = hqc.E(str);
        this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_translateText, new f4b(this, tL_textWithEntities, (byte) 23)));
    }

    public final void Q0() {
        String charSequence;
        CharSequence charSequence2 = this.l1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        String str = this.s1;
        if (str != null) {
            str = str.split("_")[0];
        }
        String str2 = "no";
        if ("nb".equals(str)) {
            str = "no";
        }
        String str3 = this.t1;
        if (str3 != null) {
            str3 = str3.split("_")[0];
        }
        if (!"nb".equals(str3)) {
            str2 = str3;
        }
        z0(charSequence, str, str2, new zib(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        j38.e().n(this, j38.r4);
        j38.e().n(this, j38.R5);
        j38.e().n(this, j38.Q5);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = l8c.v0(null, l8c.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != l8c.I.o())) {
                this.B1 = v0;
                this.D1 = l8c.I.o();
                textView.setBackground(d8c.e(v0, 24.0f));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            int u0 = l8c.u0(l8c.gg, this.K0);
            if (u0 != this.C1) {
                this.C1 = u0;
                Drawable drawable = this.z1;
                if (drawable != null) {
                    drawable.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable2 = this.A1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        j38.e().b(this, j38.r4);
        j38.e().b(this, j38.R5);
        j38.e().b(this, j38.Q5);
    }
}
