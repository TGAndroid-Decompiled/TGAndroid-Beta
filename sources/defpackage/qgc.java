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
public abstract class qgc extends ry0 implements tw7 {
    public static final String[] N1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap O1;
    public boolean A1;
    public boolean B1;
    public final bgc C1;
    public final pgc D1;
    public final qyb E1;
    public final bzb F1;
    public final View G1;
    public final TextView H1;
    public e I1;
    public dqc J1;
    public boolean K1;
    public final gn L1;
    public Boolean M1;
    public Integer h1;
    public final CharSequence i1;
    public final TLRPC.InputPeer j1;
    public final int k1;
    public final boolean l1;
    public final TL_iv.RichMessage m1;
    public final su9 n1;
    public final su9 o1;
    public final String p1;
    public String q1;
    public String r1;
    public final ngc s1;
    public final w8 t1;
    public final agc u1;
    public final ud6 v1;
    public final Drawable w1;
    public final Drawable x1;
    public int y1;
    public int z1;

    public qgc(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, TL_iv.RichMessage richMessage) {
        super(1, (k0c) null, context, false);
        String charSequence2;
        View view;
        this.A1 = p0c.I.o();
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
        jgc jgcVar = new jgc(this, context);
        this.b = jgcVar;
        this.L1 = new gn(320L, jgcVar, a73.h);
        w8 w8Var = new w8(context);
        this.t1 = w8Var;
        w8Var.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
        w8Var.setTextSize(1, hqa.T0);
        int i2 = p0c.d5;
        r1c.X(w8Var, i2, null);
        n1c K = r1c.K(0.2f, i2);
        r1c.n(w8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        w8Var.setText(sy3.m(charSequence2, w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.u1 = new FrameLayout(context);
        ud6 ud6Var = new ud6(context, null);
        this.v1 = ud6Var;
        ud6Var.setDisablePaddingsOffsetY(true);
        ud6Var.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
        ud6Var.setTextSize(1, hqa.T0);
        r1c.X(ud6Var, i2, null);
        r1c.G(ud6Var, p0c.Rc, null);
        ud6Var.setTextIsSelectable(true);
        r1c.C(ud6Var, p0c.fg, null);
        int u0 = p0c.u0(p0c.gg, this.H0);
        this.z1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !bif.b()) {
                Drawable textSelectHandleLeft = ud6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                ud6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.w1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = ud6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                ud6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.x1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.u1.addView(this.v1, o6f.c(-1.0f, -1));
        if (this.m1 != null) {
            su9 su9Var = new su9(this.a, null, context);
            this.n1 = su9Var;
            su9Var.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
            su9Var.set(this.m1);
            su9Var.setTranslationLoading(true);
            su9 su9Var2 = new su9(this.a, null, context);
            this.o1 = su9Var2;
            su9Var2.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
        }
        bgc bgcVar = new bgc(this, context);
        this.C1 = bgcVar;
        bgcVar.setOverScrollMode(1);
        bgcVar.setPadding(0, bm.M(56.0f) + bm.m, 0, bm.M(80.0f));
        bgcVar.setClipToPadding(true);
        cc6 cc6Var = new cc6();
        bgcVar.setLayoutManager(cc6Var);
        if (this.m1 != null) {
            view = this.n1;
        } else {
            view = this.t1;
        }
        ?? gi9Var = new gi9();
        gi9Var.e = 1;
        gi9Var.c = context;
        gi9Var.d = view;
        this.D1 = gi9Var;
        bgcVar.setAdapter(gi9Var);
        bgcVar.setOnScrollListener(new cgc(this));
        dgc dgcVar = new dgc(this);
        dgcVar.n(180L);
        dgcVar.o(new LinearInterpolator());
        bgcVar.setItemAnimator(dgcVar);
        this.b.addView(bgcVar, o6f.e(-1, -2, 80));
        qyb qybVar = new qyb();
        this.E1 = qybVar;
        qybVar.Q(bgcVar);
        qybVar.z0 = cc6Var;
        bzb m = qybVar.m(context);
        this.F1 = m;
        bm.F2(m);
        this.b.addView(m, o6f.e(-1, -1, 119));
        su9 su9Var3 = this.o1;
        if (su9Var3 != null) {
            su9Var3.setTextSelectionHelper(qybVar);
        }
        ngc ngcVar = new ngc(this, context);
        this.s1 = ngcVar;
        this.b.addView(ngcVar, o6f.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        r1c.h(p0c.b5, null, frameLayout);
        View view2 = new View(context);
        this.G1 = view2;
        r1c.h(p0c.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, o6f.a(-1.0f, bm.i1() / bm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.H1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        r1c.X(textView, p0c.Bi, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(wi6.M0(2131751993, null));
        int v0 = p0c.v0(null, p0c.xi, false);
        this.y1 = v0;
        textView.setBackground(g0c.e(v0, 24.0f));
        textView.setOnClickListener(new wsa(this, (byte) 28));
        frameLayout.addView(textView, o6f.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, o6f.e(-1, -2, 87));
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
        return pk7.e1().getString("translate_to_language", wi6.D0().y.getLanguage());
    }

    public static HashMap E0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = sy3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                qy3 qy3Var = (qy3) j.get(i);
                if (qy3Var != null && qy3Var.c != null) {
                    String substring = charSequence2.substring(qy3Var.a, qy3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(qy3Var);
                }
            }
        }
        return hashMap;
    }

    public static String G0(String str, boolean[] zArr, boolean[] zArr2) {
        ti6 ti6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = wi6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = wi6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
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
        ti6 ti6Var2 = wi6.D0().B;
        Iterator it = wi6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                ti6Var = (ti6) it.next();
                String str4 = ti6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = ti6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = ti6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                ti6Var = null;
                break;
            }
        }
        if (ti6Var == null) {
            return null;
        }
        if (ti6Var2 != null && "en".equals(ti6Var2.f)) {
            return ti6Var.b;
        }
        return ti6Var.a;
    }

    public static String H0(String str) {
        String G0 = G0(str, null, null);
        if (G0 == null) {
            return null;
        }
        return G0.substring(0, 1).toUpperCase() + G0.substring(1);
    }

    public static TLRPC.TL_textWithEntities I0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        qy3 qy3Var;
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
                                        qy3 qy3Var2 = (qy3) arrayList2.get(i5);
                                        int i6 = qy3Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && qy3Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (qy3Var = (qy3) arrayList3.get(i5)) != null) {
                                    int i8 = qy3Var.b;
                                    int i9 = qy3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!bm.D1(i9, i8, i11, messageEntity3.length + i11)) {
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
        pk7.e1().edit().putString("translate_to_language", str).apply();
    }

    public static ggc M0(Activity activity, zv1 zv1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, lp1 lp1Var, Runnable runnable) {
        ggc ggcVar = new ggc(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        ggcVar.K0(z2);
        ggcVar.I1 = zv1Var;
        ggcVar.J1 = lp1Var;
        if (zv1Var.getParentActivity() != null) {
            zv1Var.showDialog(ggcVar);
        }
        return ggcVar;
    }

    public static void N0(Context context, e eVar, String str, String str2, CharSequence charSequence, w22 w22Var, eyb eybVar) {
        if (context == null) {
            return;
        }
        igc igcVar = new igc(context, str, str2, charSequence, eybVar);
        igcVar.K0(false);
        igcVar.I1 = eVar;
        igcVar.J1 = w22Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(igcVar);
                return;
            }
            return;
        }
        igcVar.show();
    }

    public static String O0(String str, boolean z) {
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

    public static void z0(String str, String str2, String str3, vpc vpcVar) {
        if (str2 == null) {
            f6f.b(str, new zfc(vpcVar, str, str3), new zfc(vpcVar, str, str3), false);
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
                vpc vpcVar2 = vpcVar;
                new fgc(str2, str3, (String) arrayList.get(i4), new f(zArr, arrayList2, i4, vpcVar2, (byte) 10)).start();
                i4++;
                vpcVar = vpcVar2;
            }
            return;
        }
        new fgc(str2, str3, encode, vpcVar).start();
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final float C0(boolean z) {
        gn gnVar;
        bgc bgcVar = this.C1;
        float top = bgcVar.getTop();
        if (bgcVar.getChildCount() >= 1) {
            top += Math.max(0, bgcVar.getChildAt(bgcVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - bm.M(78.0f));
        if (z && (gnVar = this.L1) != null) {
            if (!bgcVar.J1 && !this.B1) {
                return gnVar.f(false, max);
            }
            gnVar.f(true, max);
        }
        return max;
    }

    @Override
    public final void E() {
        if (this.h1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h1.intValue(), true);
            this.h1 = null;
        }
        super.E();
    }

    public final boolean F0() {
        bgc bgcVar;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            bgcVar = this.C1;
            if (i >= bgcVar.getChildCount()) {
                break;
            }
            if (RecyclerView.U(bgcVar.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (bgcVar.getHeight() - bgcVar.getPaddingTop()) - bgcVar.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public final CharSequence J0(CharSequence charSequence) {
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
        return sy3.m(spannableStringBuilder, this.v1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void K0(boolean z) {
        ud6 ud6Var = this.v1;
        if (ud6Var != null) {
            ud6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            bm.j2();
            return;
        }
        getWindow().clearFlags(8192);
        bm.j2();
    }

    public final void P0() {
        String charSequence;
        if (this.h1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h1.intValue(), true);
            this.h1 = null;
        }
        if ("alternative".equalsIgnoreCase(pk7.u1(this.a).n4.Y2.f)) {
            Q0();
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
            TLMethod_messages_translateRichMessage tLMethod_messages_translateRichMessage = new TLMethod_messages_translateRichMessage();
            tLMethod_messages_translateRichMessage.flags |= 1;
            tLMethod_messages_translateRichMessage.peer = this.j1;
            tLMethod_messages_translateRichMessage.id.add(Integer.valueOf(this.k1));
            tLMethod_messages_translateRichMessage.to_lang = bic.E(str);
            this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_translateRichMessage, new mca(this, (byte) 16)));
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
            TLMethod_messages_summarizeText tLMethod_messages_summarizeText = new TLMethod_messages_summarizeText();
            tLMethod_messages_summarizeText.peer = this.j1;
            tLMethod_messages_summarizeText.id = this.k1;
            tLMethod_messages_summarizeText.to_lang = bic.E(str);
            this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_summarizeText, new tc((byte) 0), new ji7(this, tL_textWithEntities, (byte) 16)));
            return;
        }
        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
        TLRPC.InputPeer inputPeer = this.j1;
        int i = tLMethod_messages_translateText.flags;
        if (inputPeer != null) {
            tLMethod_messages_translateText.flags = i | 1;
            tLMethod_messages_translateText.peer = inputPeer;
            tLMethod_messages_translateText.id.add(Integer.valueOf(this.k1));
        } else {
            tLMethod_messages_translateText.flags = i | 2;
            tLMethod_messages_translateText.text.add(tL_textWithEntities);
        }
        tLMethod_messages_translateText.to_lang = bic.E(str);
        this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_translateText, new nwa(this, tL_textWithEntities, (byte) 23)));
    }

    public final void Q0() {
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
        z0(charSequence, str, str2, new bbb(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            this.t1.invalidate();
            this.v1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        xw7.e().n(this, xw7.q4);
        xw7.e().n(this, xw7.Q5);
        xw7.e().n(this, xw7.P5);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = p0c.v0(null, p0c.xi, false);
            TextView textView = this.H1;
            if (textView != null && (v0 != this.y1 || this.A1 != p0c.I.o())) {
                this.y1 = v0;
                this.A1 = p0c.I.o();
                textView.setBackground(g0c.e(v0, 24.0f));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            int u0 = p0c.u0(p0c.gg, this.H0);
            if (u0 != this.z1) {
                this.z1 = u0;
                Drawable drawable = this.w1;
                if (drawable != null) {
                    drawable.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable2 = this.x1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        xw7.e().b(this, xw7.q4);
        xw7.e().b(this, xw7.Q5);
        xw7.e().b(this, xw7.P5);
    }
}
