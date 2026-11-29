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
public abstract class s6c extends my0 implements kp7 {
    public static final String[] R1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap S1;
    public final Drawable A1;
    public final Drawable B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public final d6c G1;
    public final r6c H1;
    public final cpb I1;
    public final npb J1;
    public final View K1;
    public final TextView L1;
    public e M1;
    public sfc N1;
    public boolean O1;
    public final mn P1;
    public Boolean Q1;
    public Integer l1;
    public final CharSequence m1;
    public final TLRPC.InputPeer n1;
    public final int o1;
    public final boolean p1;
    public final TL_iv.RichMessage q1;
    public final rm9 r1;
    public final rm9 s1;
    public final String t1;
    public String u1;
    public String v1;
    public final p6c w1;
    public final t8 x1;
    public final c6c y1;
    public final n86 z1;

    public s6c(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, TL_iv.RichMessage richMessage) {
        super(1, (wqb) null, context, false);
        String charSequence2;
        View view;
        this.E1 = brb.I.o();
        this.O1 = true;
        this.u0 = 0;
        J();
        this.m1 = charSequence;
        this.n1 = inputPeer;
        this.o1 = i;
        this.p1 = z;
        this.q1 = richMessage;
        this.t1 = str;
        this.u1 = str2;
        l6c l6cVar = new l6c(this, context);
        this.b = l6cVar;
        this.P1 = new mn(320L, l6cVar, r53.h);
        t8 t8Var = new t8(context);
        this.x1 = t8Var;
        t8Var.setPadding(hm.L(22.0f), hm.L(12.0f), hm.L(22.0f), hm.L(6.0f));
        t8Var.setTextSize(1, rha.S0);
        int i2 = brb.j5;
        asb.X(t8Var, i2, null);
        wrb K = asb.K(0.2f, i2);
        asb.n(t8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        t8Var.setText(uw3.m(charSequence2, t8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.y1 = new FrameLayout(context);
        n86 n86Var = new n86(context, null);
        this.z1 = n86Var;
        n86Var.setDisablePaddingsOffsetY(true);
        n86Var.setPadding(hm.L(22.0f), hm.L(12.0f), hm.L(22.0f), hm.L(6.0f));
        n86Var.setTextSize(1, rha.S0);
        asb.X(n86Var, i2, null);
        asb.G(n86Var, brb.Xc, null);
        n86Var.setTextIsSelectable(true);
        asb.C(n86Var, brb.lg, null);
        int v0 = brb.v0(brb.mg, this.J0);
        this.D1 = v0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !q6f.b()) {
                Drawable textSelectHandleLeft = n86Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(v0, mode);
                n86Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.A1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = n86Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(v0, mode);
                n86Var.setTextSelectHandleRight(textSelectHandleRight);
                this.B1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.y1.addView(this.z1, dve.c(-1.0f, -1));
        if (this.q1 != null) {
            rm9 rm9Var = new rm9(this.a, null, context);
            this.r1 = rm9Var;
            rm9Var.setPadding(hm.L(22.0f), hm.L(12.0f), hm.L(22.0f), hm.L(6.0f));
            rm9Var.set(this.q1);
            rm9Var.setTranslationLoading(true);
            rm9 rm9Var2 = new rm9(this.a, null, context);
            this.s1 = rm9Var2;
            rm9Var2.setPadding(hm.L(22.0f), hm.L(12.0f), hm.L(22.0f), hm.L(6.0f));
        }
        d6c d6cVar = new d6c(this, context);
        this.G1 = d6cVar;
        d6cVar.setOverScrollMode(1);
        d6cVar.setPadding(0, hm.L(56.0f) + hm.m, 0, hm.L(80.0f));
        d6cVar.setClipToPadding(true);
        v66 v66Var = new v66();
        d6cVar.setLayoutManager(v66Var);
        if (this.q1 != null) {
            view = this.r1;
        } else {
            view = this.x1;
        }
        ?? aa9Var = new aa9();
        aa9Var.e = 1;
        aa9Var.c = context;
        aa9Var.d = view;
        this.H1 = aa9Var;
        d6cVar.setAdapter(aa9Var);
        d6cVar.setOnScrollListener(new e6c(this));
        f6c f6cVar = new f6c(this);
        f6cVar.n(180L);
        f6cVar.o(new LinearInterpolator());
        d6cVar.setItemAnimator(f6cVar);
        this.b.addView(d6cVar, dve.e(-1, -2, 80));
        cpb cpbVar = new cpb();
        this.I1 = cpbVar;
        cpbVar.Q(d6cVar);
        cpbVar.z0 = v66Var;
        npb m = cpbVar.m(context);
        this.J1 = m;
        hm.B2(m);
        this.b.addView(m, dve.e(-1, -1, 119));
        rm9 rm9Var3 = this.s1;
        if (rm9Var3 != null) {
            rm9Var3.setTextSelectionHelper(cpbVar);
        }
        p6c p6cVar = new p6c(this, context);
        this.w1 = p6cVar;
        this.b.addView(p6cVar, dve.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        asb.h(brb.h5, null, frameLayout);
        View view2 = new View(context);
        this.K1 = view2;
        asb.h(brb.V5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, dve.a(-1.0f, hm.e1() / hm.N(1.0f), 55));
        TextView textView = new TextView(context);
        this.L1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        asb.X(textView, brb.Ji, null);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(nd6.M0(2131751970, null));
        int w0 = brb.w0(null, brb.Fi, false);
        this.C1 = w0;
        textView.setBackground(sqb.e(w0, 24.0f));
        textView.setOnClickListener(new ama(this, (byte) 25));
        frameLayout.addView(textView, dve.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, dve.e(-1, -2, 87));
        T0();
    }

    public static void E0(String str, String str2, String str3, kfc kfcVar) {
        if (str2 == null) {
            jue.b(str, new b6c(kfcVar, str, str3), new b6c(kfcVar, str, str3), false);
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
                kfc kfcVar2 = kfcVar;
                new h6c(str2, str3, (String) arrayList.get(i4), new f(zArr, arrayList2, i4, kfcVar2, (byte) 10)).start();
                i4++;
                kfcVar = kfcVar2;
            }
            return;
        }
        new h6c(str2, str3, encode, kfcVar).start();
    }

    public static String F0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public static String H0() {
        return ye7.f1().getString("translate_to_language", nd6.D0().y.getLanguage());
    }

    public static HashMap I0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = uw3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                sw3 sw3Var = (sw3) j.get(i);
                if (sw3Var != null && sw3Var.c != null) {
                    String substring = charSequence2.substring(sw3Var.a, sw3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(sw3Var);
                }
            }
        }
        return hashMap;
    }

    public static String K0(String str, boolean[] zArr, boolean[] zArr2) {
        ld6 ld6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = nd6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = nd6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String S0 = S0(str, false);
        if (S0 == null) {
            S0 = S0(str3, false);
        }
        if (S0 != null) {
            return S0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        ld6 ld6Var2 = nd6.D0().B;
        Iterator it = nd6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                ld6Var = (ld6) it.next();
                String str4 = ld6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = ld6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = ld6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                ld6Var = null;
                break;
            }
        }
        if (ld6Var == null) {
            return null;
        }
        if (ld6Var2 != null && "en".equals(ld6Var2.f)) {
            return ld6Var.b;
        }
        return ld6Var.a;
    }

    public static String L0(String str) {
        String K0 = K0(str, null, null);
        if (K0 == null) {
            return null;
        }
        return K0.substring(0, 1).toUpperCase() + K0.substring(1);
    }

    public static TLRPC.TL_textWithEntities M0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        sw3 sw3Var;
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
                HashMap I0 = I0(tL_textWithEntities.text);
                HashMap I02 = I0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = messageEntity2.offset;
                        String substring2 = str2.substring(i4, messageEntity2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) I0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) I02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        sw3 sw3Var2 = (sw3) arrayList2.get(i5);
                                        int i6 = sw3Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && sw3Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (sw3Var = (sw3) arrayList3.get(i5)) != null) {
                                    int i8 = sw3Var.b;
                                    int i9 = sw3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!hm.z1(i9, i8, i11, messageEntity3.length + i11)) {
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

    public static void P0(String str) {
        ye7.f1().edit().putString("translate_to_language", str).apply();
    }

    public static i6c Q0(Activity activity, zv1 zv1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, ep1 ep1Var, Runnable runnable) {
        i6c i6cVar = new i6c(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        i6cVar.O0(z2);
        i6cVar.M1 = zv1Var;
        i6cVar.N1 = ep1Var;
        if (zv1Var.getParentActivity() != null) {
            zv1Var.showDialog(i6cVar);
        }
        return i6cVar;
    }

    public static void R0(Context context, e eVar, String str, String str2, CharSequence charSequence, q22 q22Var, bab babVar) {
        if (context == null) {
            return;
        }
        k6c k6cVar = new k6c(context, str, str2, charSequence, babVar);
        k6cVar.O0(false);
        k6cVar.M1 = eVar;
        k6cVar.N1 = q22Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(k6cVar);
                return;
            }
            return;
        }
        k6cVar.show();
    }

    public static String S0(String str, boolean z) {
        Locale locale;
        Locale locale2;
        if (str != null) {
            if (S1 == null) {
                S1 = new HashMap();
                try {
                    Locale[] availableLocales = Locale.getAvailableLocales();
                    for (int i = 0; i < availableLocales.length; i++) {
                        S1.put(availableLocales[i].getLanguage(), availableLocales[i]);
                        String country = availableLocales[i].getCountry();
                        if (country != null && country.length() > 0) {
                            HashMap hashMap = S1;
                            hashMap.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            String lowerCase = str.replace("_", "-").toLowerCase();
            try {
                Locale locale3 = (Locale) S1.get(lowerCase);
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

    @Override
    public final boolean D() {
        return false;
    }

    public final float G0(boolean z) {
        mn mnVar;
        d6c d6cVar = this.G1;
        float top = d6cVar.getTop();
        if (d6cVar.getChildCount() >= 1) {
            top += Math.max(0, d6cVar.getChildAt(d6cVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - hm.L(78.0f));
        if (z && (mnVar = this.P1) != null) {
            if (!d6cVar.J1 && !this.F1) {
                return mnVar.e(false, max);
            }
            mnVar.e(true, max);
        }
        return max;
    }

    @Override
    public final void H() {
        if (this.l1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.l1.intValue(), true);
            this.l1 = null;
        }
        super.H();
    }

    public final boolean J0() {
        d6c d6cVar;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            d6cVar = this.G1;
            if (i >= d6cVar.getChildCount()) {
                break;
            }
            if (RecyclerView.S(d6cVar.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (d6cVar.getHeight() - d6cVar.getPaddingTop()) - d6cVar.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public final CharSequence N0(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (this.N1 != null || this.M1 != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                if (spanStart != -1 && spanEnd != -1) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                    spannableStringBuilder.setSpan(new r1(this, uRLSpan, (byte) 9), spanStart, spanEnd, 33);
                }
            }
        }
        return uw3.m(spannableStringBuilder, this.z1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void O0(boolean z) {
        n86 n86Var = this.z1;
        if (n86Var != null) {
            n86Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            hm.f2();
            return;
        }
        getWindow().clearFlags(8192);
        hm.f2();
    }

    public final void T0() {
        String charSequence;
        if (this.l1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.l1.intValue(), true);
            this.l1 = null;
        }
        if ("alternative".equalsIgnoreCase(ye7.t1(this.a).m4.R2.f)) {
            U0();
            return;
        }
        String str = this.u1;
        if (str != null) {
            str = str.split("_")[0];
        }
        if ("nb".equals(str)) {
            str = "no";
        }
        if (this.q1 != null && this.n1 != null) {
            TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
            tL_messages_translateRichMessage.flags |= 1;
            tL_messages_translateRichMessage.peer = this.n1;
            tL_messages_translateRichMessage.id.add(Integer.valueOf(this.o1));
            tL_messages_translateRichMessage.to_lang = b8c.D(str);
            this.l1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateRichMessage, new qs9(this, (byte) 17)));
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence charSequence2 = this.m1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.p1 && this.n1 != null) {
            TLRPC.TL_messages_summarizeText tL_messages_summarizeText = new TLRPC.TL_messages_summarizeText();
            tL_messages_summarizeText.flags |= 1;
            tL_messages_summarizeText.peer = this.n1;
            tL_messages_summarizeText.id = this.o1;
            tL_messages_summarizeText.to_lang = b8c.D(str);
            this.l1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_summarizeText, new lc((byte) 0), new yb7(this, tL_textWithEntities, (byte) 17)));
            return;
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        TLRPC.InputPeer inputPeer = this.n1;
        int i = tL_messages_translateText.flags;
        if (inputPeer != null) {
            tL_messages_translateText.flags = i | 1;
            tL_messages_translateText.peer = inputPeer;
            tL_messages_translateText.id.add(Integer.valueOf(this.o1));
        } else {
            tL_messages_translateText.flags = i | 2;
            tL_messages_translateText.text.add(tL_textWithEntities);
        }
        tL_messages_translateText.to_lang = b8c.D(str);
        this.l1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateText, new dva(this, tL_textWithEntities, (byte) 18)));
    }

    public final void U0() {
        String charSequence;
        CharSequence charSequence2 = this.m1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        String str = this.t1;
        if (str != null) {
            str = str.split("_")[0];
        }
        String str2 = "no";
        if ("nb".equals(str)) {
            str = "no";
        }
        String str3 = this.u1;
        if (str3 != null) {
            str3 = str3.split("_")[0];
        }
        if (!"nb".equals(str3)) {
            str2 = str3;
        }
        E0(charSequence, str, str2, new jbb(this, (byte) 8));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            this.x1.invalidate();
            this.z1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        op7.e().n(this, op7.l4);
        op7.e().n(this, op7.L5);
        op7.e().n(this, op7.K5);
    }

    @Override
    public final void q0() {
        try {
            super.q0();
            int w0 = brb.w0(null, brb.Fi, false);
            TextView textView = this.L1;
            if (textView != null && (w0 != this.C1 || this.E1 != brb.I.o())) {
                this.C1 = w0;
                this.E1 = brb.I.o();
                textView.setBackground(sqb.e(w0, 24.0f));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            int v0 = brb.v0(brb.mg, this.J0);
            if (v0 != this.D1) {
                this.D1 = v0;
                Drawable drawable = this.A1;
                if (drawable != null) {
                    drawable.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable2 = this.B1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        op7.e().b(this, op7.l4);
        op7.e().b(this, op7.L5);
        op7.e().b(this, op7.K5);
    }
}
