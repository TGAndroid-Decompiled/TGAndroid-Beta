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
public abstract class rmc extends jz0 implements r18 {
    public static final String[] Q1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap R1;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final cmc F1;
    public final qmc G1;
    public final k4c H1;
    public final v4c I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public zvc M1;
    public boolean N1;
    public final hn O1;
    public Boolean P1;
    public Integer k1;
    public final CharSequence l1;
    public final TLRPC.InputPeer m1;
    public final int n1;
    public final boolean o1;
    public final TL_iv.RichMessage p1;
    public final uz9 q1;
    public final uz9 r1;
    public final String s1;
    public String t1;
    public String u1;
    public final omc v1;
    public final w8 w1;
    public final bmc x1;
    public final mi6 y1;
    public final Drawable z1;

    public rmc(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, TL_iv.RichMessage richMessage) {
        super(1, (f6c) null, context, false);
        String charSequence2;
        View view;
        this.D1 = j6c.I.o();
        this.N1 = true;
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.m1 = inputPeer;
        this.n1 = i;
        this.o1 = z;
        this.p1 = richMessage;
        this.s1 = str;
        this.t1 = str2;
        kmc kmcVar = new kmc(this, context);
        this.b = kmcVar;
        this.O1 = new hn(320L, kmcVar, i83.h);
        w8 w8Var = new w8(context);
        this.w1 = w8Var;
        w8Var.setPadding(cm.M(22.0f), cm.M(12.0f), cm.M(22.0f), cm.M(6.0f));
        w8Var.setTextSize(1, hwa.S0);
        int i2 = j6c.d5;
        m7c.X(w8Var, i2, null);
        i7c K = m7c.K(0.2f, i2);
        m7c.n(w8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        w8Var.setText(m14.m(charSequence2, w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new FrameLayout(context);
        mi6 mi6Var = new mi6(context, null);
        this.y1 = mi6Var;
        mi6Var.setDisablePaddingsOffsetY(true);
        mi6Var.setPadding(cm.M(22.0f), cm.M(12.0f), cm.M(22.0f), cm.M(6.0f));
        mi6Var.setTextSize(1, hwa.S0);
        m7c.X(mi6Var, i2, null);
        m7c.G(mi6Var, j6c.Rc, null);
        mi6Var.setTextIsSelectable(true);
        m7c.C(mi6Var, j6c.fg, null);
        int u0 = j6c.u0(j6c.gg, this.K0);
        this.C1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !rpf.b()) {
                Drawable textSelectHandleLeft = mi6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                mi6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.z1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = mi6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                mi6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.A1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.x1.addView(this.y1, zdf.c(-1.0f, -1));
        if (this.p1 != null) {
            uz9 uz9Var = new uz9(this.a, null, context);
            this.q1 = uz9Var;
            uz9Var.setPadding(cm.M(22.0f), cm.M(12.0f), cm.M(22.0f), cm.M(6.0f));
            uz9Var.set(this.p1);
            uz9Var.setTranslationLoading(true);
            uz9 uz9Var2 = new uz9(this.a, null, context);
            this.r1 = uz9Var2;
            uz9Var2.setPadding(cm.M(22.0f), cm.M(12.0f), cm.M(22.0f), cm.M(6.0f));
        }
        cmc cmcVar = new cmc(this, context);
        this.F1 = cmcVar;
        cmcVar.setOverScrollMode(1);
        cmcVar.setPadding(0, cm.M(56.0f) + cm.m, 0, cm.M(80.0f));
        cmcVar.setClipToPadding(true);
        ug6 ug6Var = new ug6();
        cmcVar.setLayoutManager(ug6Var);
        if (this.p1 != null) {
            view = this.q1;
        } else {
            view = this.w1;
        }
        ?? gn9Var = new gn9();
        gn9Var.e = 1;
        gn9Var.c = context;
        gn9Var.d = view;
        this.G1 = gn9Var;
        cmcVar.setAdapter(gn9Var);
        cmcVar.setOnScrollListener(new dmc(this));
        emc emcVar = new emc(this);
        emcVar.n(180L);
        emcVar.o(new LinearInterpolator());
        cmcVar.setItemAnimator(emcVar);
        this.b.addView(cmcVar, zdf.e(-1, -2, 80));
        k4c k4cVar = new k4c();
        this.H1 = k4cVar;
        k4cVar.Q(cmcVar);
        k4cVar.z0 = ug6Var;
        v4c m = k4cVar.m(context);
        this.I1 = m;
        cm.E2(m);
        this.b.addView(m, zdf.e(-1, -1, 119));
        uz9 uz9Var3 = this.r1;
        if (uz9Var3 != null) {
            uz9Var3.setTextSelectionHelper(k4cVar);
        }
        omc omcVar = new omc(this, context);
        this.v1 = omcVar;
        this.b.addView(omcVar, zdf.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        m7c.h(j6c.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        m7c.h(j6c.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, zdf.a(-1.0f, cm.h1() / cm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        m7c.X(textView, j6c.Bi, null);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(on6.M0(2131751996, null));
        int v0 = j6c.v0(null, j6c.xi, false);
        this.B1 = v0;
        textView.setBackground(b6c.e(v0, 24.0f));
        textView.setOnClickListener(new wya(this, (byte) 27));
        frameLayout.addView(textView, zdf.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, zdf.e(-1, -2, 87));
        O0();
    }

    public static String A0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public static String C0() {
        return ep7.e1().getString("translate_to_language", on6.D0().y.getLanguage());
    }

    public static HashMap D0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = m14.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                k14 k14Var = (k14) j.get(i);
                if (k14Var != null && k14Var.c != null) {
                    String substring = charSequence2.substring(k14Var.a, k14Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(k14Var);
                }
            }
        }
        return hashMap;
    }

    public static String F0(String str, boolean[] zArr, boolean[] zArr2, boolean z) {
        Locale locale;
        ln6 ln6Var;
        String str2;
        if (str != null && !str.equals("und") && !str.equals("auto")) {
            String str3 = str.split("_")[0];
            if ("nb".equals(str3)) {
                str3 = "no";
            }
            if (zArr != null) {
                String N0 = on6.N0("TranslateLanguage" + str3.toUpperCase());
                boolean startsWith = N0.startsWith("LOC_ERR");
                zArr[0] = startsWith ^ true;
                if (!startsWith) {
                    return N0;
                }
            }
            if (zArr2 != null) {
                String N02 = on6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
                boolean startsWith2 = N02.startsWith("LOC_ERR");
                zArr2[0] = startsWith2 ^ true;
                if (!startsWith2) {
                    return N02;
                }
            }
            if (z) {
                locale = on6.D0().y;
            } else {
                locale = null;
            }
            if (locale == null) {
                locale = Locale.getDefault();
            }
            String N03 = N0(str, false, locale);
            if (N03 == null) {
                N03 = N0(str3, false, locale);
            }
            if (N03 != null) {
                return N03;
            }
            if ("no".equals(str)) {
                str = "nb";
            }
            ln6 ln6Var2 = on6.D0().B;
            Iterator it = on6.D0().N.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    ln6Var = (ln6) it.next();
                    String str4 = ln6Var.d;
                    if (str4 != null && str4.equals("remote") && ((str2 = ln6Var.c) == null || !str2.endsWith("_raw"))) {
                        String str5 = ln6Var.f;
                        if (str5 != null && str5.equals(str)) {
                            break;
                        }
                    }
                } else {
                    ln6Var = null;
                    break;
                }
            }
            if (ln6Var != null) {
                if (ln6Var2 != null && "en".equals(ln6Var2.f)) {
                    return ln6Var.b;
                }
                return ln6Var.a;
            }
        }
        return null;
    }

    public static String G0(String str) {
        String F0 = F0(str, null, null, false);
        if (F0 == null) {
            return null;
        }
        return F0.substring(0, 1).toUpperCase() + F0.substring(1);
    }

    public static TLRPC.TL_textWithEntities H0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        k14 k14Var;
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
                HashMap D0 = D0(tL_textWithEntities.text);
                HashMap D02 = D0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = messageEntity2.offset;
                        String substring2 = str2.substring(i4, messageEntity2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) D0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) D02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        k14 k14Var2 = (k14) arrayList2.get(i5);
                                        int i6 = k14Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && k14Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (k14Var = (k14) arrayList3.get(i5)) != null) {
                                    int i8 = k14Var.b;
                                    int i9 = k14Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!cm.C1(i9, i8, i11, messageEntity3.length + i11)) {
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

    public static void K0(String str) {
        ep7.e1().edit().putString("translate_to_language", str).apply();
    }

    public static hmc L0(Activity activity, zw1 zw1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, kq1 kq1Var, Runnable runnable) {
        hmc hmcVar = new hmc(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        hmcVar.J0(z2);
        hmcVar.L1 = zw1Var;
        hmcVar.M1 = kq1Var;
        if (zw1Var.getParentActivity() != null) {
            zw1Var.showDialog(hmcVar);
        }
        return hmcVar;
    }

    public static void M0(Context context, e eVar, String str, String str2, CharSequence charSequence, f42 f42Var, stb stbVar) {
        if (context == null) {
            return;
        }
        jmc jmcVar = new jmc(context, str, str2, charSequence, stbVar);
        jmcVar.J0(false);
        jmcVar.L1 = eVar;
        jmcVar.M1 = f42Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(jmcVar);
                return;
            }
            return;
        }
        jmcVar.show();
    }

    public static String N0(String str, boolean z, Locale locale) {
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
                        locale2 = locale3;
                    } else {
                        locale2 = locale;
                    }
                    String displayLanguage = locale3.getDisplayLanguage(locale2);
                    if (lowerCase.contains("-")) {
                        if (z) {
                            locale = locale3;
                        }
                        String displayCountry = locale3.getDisplayCountry(locale);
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

    public static void x0(String str, String str2, String str3, rvc rvcVar) {
        if (str2 == null) {
            tdf.b(str, new amc(rvcVar, str, str3), new amc(rvcVar, str, str3), false);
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
                rvc rvcVar2 = rvcVar;
                new gmc(str2, str3, (String) arrayList.get(i4), new e(zArr, arrayList2, i4, rvcVar2, (byte) 10)).start();
                i4++;
                rvcVar = rvcVar2;
            }
            return;
        }
        new gmc(str2, str3, encode, rvcVar).start();
    }

    public static SpannableStringBuilder y0(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            return null;
        }
        spannableStringBuilder.replace(0, 1, (CharSequence) spannableStringBuilder.toString().substring(0, 1).toUpperCase());
        return spannableStringBuilder;
    }

    public final float B0(boolean z) {
        hn hnVar;
        cmc cmcVar = this.F1;
        float top = cmcVar.getTop();
        if (cmcVar.getChildCount() >= 1) {
            top += Math.max(0, cmcVar.getChildAt(cmcVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - cm.M(78.0f));
        if (z && (hnVar = this.O1) != null) {
            if (!cmcVar.M1 && !this.E1) {
                return hnVar.e(false, max);
            }
            hnVar.e(true, max);
        }
        return max;
    }

    @Override
    public final void C() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        super.C();
    }

    public final boolean E0() {
        cmc cmcVar;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            cmcVar = this.F1;
            if (i >= cmcVar.getChildCount()) {
                break;
            }
            if (RecyclerView.U(cmcVar.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (cmcVar.getHeight() - cmcVar.getPaddingTop()) - cmcVar.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public final CharSequence I0(CharSequence charSequence) {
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
        return m14.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void J0(boolean z) {
        mi6 mi6Var = this.y1;
        if (mi6Var != null) {
            mi6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            cm.i2();
            return;
        }
        getWindow().clearFlags(8192);
        cm.i2();
    }

    public final void O0() {
        String charSequence;
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        if ("alternative".equalsIgnoreCase(ep7.s1(this.a).q4.T2.f)) {
            P0();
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
            TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
            tL_messages_translateRichMessage.flags |= 1;
            tL_messages_translateRichMessage.peer = this.m1;
            tL_messages_translateRichMessage.id.add(Integer.valueOf(this.n1));
            tL_messages_translateRichMessage.to_lang = boc.E(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateRichMessage, new u2a(this, (byte) 18)));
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
            TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.peer = this.m1;
            tL_messages_summarizeText.id = this.n1;
            tL_messages_summarizeText.to_lang = boc.E(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_summarizeText, new tc((byte) 0), new tm7(this, tL_textWithEntities, (byte) 16)));
            return;
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        TLRPC.InputPeer inputPeer = this.m1;
        int i = tL_messages_translateText.flags;
        if (inputPeer != null) {
            tL_messages_translateText.flags = i | 1;
            tL_messages_translateText.peer = inputPeer;
            tL_messages_translateText.id.add(Integer.valueOf(this.n1));
        } else {
            tL_messages_translateText.flags = i | 2;
            tL_messages_translateText.text.add(tL_textWithEntities);
        }
        tL_messages_translateText.to_lang = boc.E(str);
        this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateText, new x9b(this, tL_textWithEntities, (byte) 18)));
    }

    public final void P0() {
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
        x0(charSequence, str, str2, new bhb(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        v18.e().n(this, v18.n4);
        v18.e().n(this, v18.N5);
        v18.e().n(this, v18.M5);
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int v0 = j6c.v0(null, j6c.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != j6c.I.o())) {
                this.B1 = v0;
                this.D1 = j6c.I.o();
                textView.setBackground(b6c.e(v0, 24.0f));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            int u0 = j6c.u0(j6c.gg, this.K0);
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
            pj4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        v18.e().b(this, v18.n4);
        v18.e().b(this, v18.N5);
        v18.e().b(this, v18.M5);
    }

    @Override
    public final boolean z() {
        return false;
    }
}
