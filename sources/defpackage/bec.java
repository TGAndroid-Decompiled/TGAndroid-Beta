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
public abstract class bec extends vy0 implements qv7 {
    public static final String[] N1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap O1;
    public boolean A1;
    public boolean B1;
    public final mdc C1;
    public final aec D1;
    public final jwb E1;
    public final uwb F1;
    public final View G1;
    public final TextView H1;
    public e I1;
    public dnc J1;
    public boolean K1;
    public final gn L1;
    public Boolean M1;
    public Integer h1;
    public final CharSequence i1;
    public final TLRPC.InputPeer j1;
    public final int k1;
    public final boolean l1;
    public final TL_iv.RichMessage m1;
    public final xs9 n1;
    public final xs9 o1;
    public final String p1;
    public String q1;
    public String r1;
    public final ydc s1;
    public final w8 t1;
    public final ldc u1;
    public final id6 v1;
    public final Drawable w1;
    public final Drawable x1;
    public int y1;
    public int z1;

    public bec(Context context, String str, String str2, CharSequence charSequence, TLRPC.InputPeer inputPeer, int i, boolean z, TL_iv.RichMessage richMessage) {
        super(1, (cyb) null, context, false);
        String charSequence2;
        View view;
        this.A1 = gyb.I.o();
        this.K1 = true;
        this.s0 = 0;
        G();
        this.i1 = charSequence;
        this.j1 = inputPeer;
        this.k1 = i;
        this.l1 = z;
        this.m1 = richMessage;
        this.p1 = str;
        this.q1 = str2;
        udc udcVar = new udc(this, context);
        this.b = udcVar;
        this.L1 = new gn(320L, udcVar, f73.h);
        w8 w8Var = new w8(context);
        this.t1 = w8Var;
        w8Var.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
        w8Var.setTextSize(1, joa.S0);
        int i2 = gyb.d5;
        izb.X(w8Var, i2, null);
        ezb K = izb.K(0.2f, i2);
        izb.n(w8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        w8Var.setText(ry3.m(charSequence2, w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.u1 = new FrameLayout(context);
        id6 id6Var = new id6(context, null);
        this.v1 = id6Var;
        id6Var.setDisablePaddingsOffsetY(true);
        id6Var.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
        id6Var.setTextSize(1, joa.S0);
        izb.X(id6Var, i2, null);
        izb.G(id6Var, gyb.Rc, null);
        id6Var.setTextIsSelectable(true);
        izb.C(id6Var, gyb.fg, null);
        int u0 = gyb.u0(gyb.gg, this.H0);
        this.z1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !vef.b()) {
                Drawable textSelectHandleLeft = id6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                id6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.w1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = id6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                id6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.x1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.u1.addView(this.v1, l3f.c(-1.0f, -1));
        if (this.m1 != null) {
            xs9 xs9Var = new xs9(this.a, null, context);
            this.n1 = xs9Var;
            xs9Var.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
            xs9Var.set(this.m1);
            xs9Var.setTranslationLoading(true);
            xs9 xs9Var2 = new xs9(this.a, null, context);
            this.o1 = xs9Var2;
            xs9Var2.setPadding(bm.M(22.0f), bm.M(12.0f), bm.M(22.0f), bm.M(6.0f));
        }
        mdc mdcVar = new mdc(this, context);
        this.C1 = mdcVar;
        mdcVar.setOverScrollMode(1);
        mdcVar.setPadding(0, bm.M(56.0f) + bm.m, 0, bm.M(80.0f));
        mdcVar.setClipToPadding(true);
        qb6 qb6Var = new qb6();
        mdcVar.setLayoutManager(qb6Var);
        if (this.m1 != null) {
            view = this.n1;
        } else {
            view = this.t1;
        }
        ?? lg9Var = new lg9();
        lg9Var.e = 1;
        lg9Var.c = context;
        lg9Var.d = view;
        this.D1 = lg9Var;
        mdcVar.setAdapter(lg9Var);
        mdcVar.setOnScrollListener(new ndc(this));
        odc odcVar = new odc(this);
        odcVar.n(180L);
        odcVar.o(new LinearInterpolator());
        mdcVar.setItemAnimator(odcVar);
        this.b.addView(mdcVar, l3f.e(-1, -2, 80));
        jwb jwbVar = new jwb();
        this.E1 = jwbVar;
        jwbVar.Q(mdcVar);
        jwbVar.z0 = qb6Var;
        uwb m = jwbVar.m(context);
        this.F1 = m;
        bm.E2(m);
        this.b.addView(m, l3f.e(-1, -1, 119));
        xs9 xs9Var3 = this.o1;
        if (xs9Var3 != null) {
            xs9Var3.setTextSelectionHelper(jwbVar);
        }
        ydc ydcVar = new ydc(this, context);
        this.s1 = ydcVar;
        this.b.addView(ydcVar, l3f.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        izb.h(gyb.b5, null, frameLayout);
        View view2 = new View(context);
        this.G1 = view2;
        izb.h(gyb.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, l3f.a(-1.0f, bm.h1() / bm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.H1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        izb.X(textView, gyb.Bi, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(ki6.M0(2131751996, null));
        int v0 = gyb.v0(null, gyb.xi, false);
        this.y1 = v0;
        textView.setBackground(yxb.e(v0, 24.0f));
        textView.setOnClickListener(new pra(this, (byte) 26));
        frameLayout.addView(textView, l3f.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, l3f.e(-1, -2, 87));
        O0();
    }

    public static String A0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public static String C0() {
        return oj7.e1().getString("translate_to_language", ki6.D0().y.getLanguage());
    }

    public static HashMap D0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = ry3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                py3 py3Var = (py3) j.get(i);
                if (py3Var != null && py3Var.c != null) {
                    String substring = charSequence2.substring(py3Var.a, py3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(py3Var);
                }
            }
        }
        return hashMap;
    }

    public static String F0(String str, boolean[] zArr, boolean[] zArr2, boolean z) {
        Locale locale;
        hi6 hi6Var;
        String str2;
        if (str != null && !str.equals("und") && !str.equals("auto")) {
            String str3 = str.split("_")[0];
            if ("nb".equals(str3)) {
                str3 = "no";
            }
            if (zArr != null) {
                String N0 = ki6.N0("TranslateLanguage" + str3.toUpperCase());
                boolean startsWith = N0.startsWith("LOC_ERR");
                zArr[0] = startsWith ^ true;
                if (!startsWith) {
                    return N0;
                }
            }
            if (zArr2 != null) {
                String N02 = ki6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
                boolean startsWith2 = N02.startsWith("LOC_ERR");
                zArr2[0] = startsWith2 ^ true;
                if (!startsWith2) {
                    return N02;
                }
            }
            if (z) {
                locale = ki6.D0().y;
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
            hi6 hi6Var2 = ki6.D0().B;
            Iterator it = ki6.D0().N.values().iterator();
            while (true) {
                if (it.hasNext()) {
                    hi6Var = (hi6) it.next();
                    String str4 = hi6Var.d;
                    if (str4 != null && str4.equals("remote") && ((str2 = hi6Var.c) == null || !str2.endsWith("_raw"))) {
                        String str5 = hi6Var.f;
                        if (str5 != null && str5.equals(str)) {
                            break;
                        }
                    }
                } else {
                    hi6Var = null;
                    break;
                }
            }
            if (hi6Var != null) {
                if (hi6Var2 != null && "en".equals(hi6Var2.f)) {
                    return hi6Var.b;
                }
                return hi6Var.a;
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
        py3 py3Var;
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
                                        py3 py3Var2 = (py3) arrayList2.get(i5);
                                        int i6 = py3Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && py3Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (py3Var = (py3) arrayList3.get(i5)) != null) {
                                    int i8 = py3Var.b;
                                    int i9 = py3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!bm.C1(i9, i8, i11, messageEntity3.length + i11)) {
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
        oj7.e1().edit().putString("translate_to_language", str).apply();
    }

    public static rdc L0(Activity activity, gw1 gw1Var, TLRPC.InputPeer inputPeer, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, op1 op1Var, Runnable runnable) {
        rdc rdcVar = new rdc(activity, str, str2, charSequence, inputPeer, i, z, runnable);
        rdcVar.J0(z2);
        rdcVar.I1 = gw1Var;
        rdcVar.J1 = op1Var;
        if (gw1Var.getParentActivity() != null) {
            gw1Var.showDialog(rdcVar);
        }
        return rdcVar;
    }

    public static void M0(Context context, e eVar, String str, String str2, CharSequence charSequence, d32 d32Var, wrb wrbVar) {
        if (context == null) {
            return;
        }
        tdc tdcVar = new tdc(context, str, str2, charSequence, wrbVar);
        tdcVar.J0(false);
        tdcVar.I1 = eVar;
        tdcVar.J1 = d32Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(tdcVar);
                return;
            }
            return;
        }
        tdcVar.show();
    }

    public static String N0(String str, boolean z, Locale locale) {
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

    public static void y0(String str, String str2, String str3, vmc vmcVar) {
        if (str2 == null) {
            e3f.b(str, new kdc(vmcVar, str, str3), new kdc(vmcVar, str, str3), false);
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
                vmc vmcVar2 = vmcVar;
                new qdc(str2, str3, (String) arrayList.get(i4), new f(zArr, arrayList2, i4, vmcVar2, (byte) 10)).start();
                i4++;
                vmcVar = vmcVar2;
            }
            return;
        }
        new qdc(str2, str3, encode, vmcVar).start();
    }

    public static SpannableStringBuilder z0(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            return null;
        }
        spannableStringBuilder.replace(0, 1, (CharSequence) spannableStringBuilder.toString().substring(0, 1).toUpperCase());
        return spannableStringBuilder;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final float B0(boolean z) {
        gn gnVar;
        mdc mdcVar = this.C1;
        float top = mdcVar.getTop();
        if (mdcVar.getChildCount() >= 1) {
            top += Math.max(0, mdcVar.getChildAt(mdcVar.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - bm.M(78.0f));
        if (z && (gnVar = this.L1) != null) {
            if (!mdcVar.J1 && !this.B1) {
                return gnVar.e(false, max);
            }
            gnVar.e(true, max);
        }
        return max;
    }

    public final boolean E0() {
        mdc mdcVar;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            mdcVar = this.C1;
            if (i >= mdcVar.getChildCount()) {
                break;
            }
            if (RecyclerView.T(mdcVar.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (mdcVar.getHeight() - mdcVar.getPaddingTop()) - mdcVar.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    @Override
    public final void F() {
        if (this.h1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h1.intValue(), true);
            this.h1 = null;
        }
        super.F();
    }

    public final CharSequence I0(CharSequence charSequence) {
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
        return ry3.m(spannableStringBuilder, this.v1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void J0(boolean z) {
        id6 id6Var = this.v1;
        if (id6Var != null) {
            id6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            bm.i2();
            return;
        }
        getWindow().clearFlags(8192);
        bm.i2();
    }

    public final void O0() {
        String charSequence;
        if (this.h1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.h1.intValue(), true);
            this.h1 = null;
        }
        if ("alternative".equalsIgnoreCase(oj7.s1(this.a).n4.S2.f)) {
            P0();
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
            tL_messages_translateRichMessage.to_lang = lfc.E(str);
            this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateRichMessage, new xv9(this, (byte) 18)));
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
            tL_messages_summarizeText.to_lang = lfc.E(str);
            this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tL_messages_summarizeText, new tc((byte) 0), new eh7(this, tL_textWithEntities, (byte) 16)));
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
        tL_messages_translateText.to_lang = lfc.E(str);
        this.h1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_translateText, new w2b(this, tL_textWithEntities, (byte) 17)));
    }

    public final void P0() {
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
        y0(charSequence, str, str2, new i9b(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            this.t1.invalidate();
            this.v1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        uv7.e().n(this, uv7.n4);
        uv7.e().n(this, uv7.N5);
        uv7.e().n(this, uv7.M5);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = gyb.v0(null, gyb.xi, false);
            TextView textView = this.H1;
            if (textView != null && (v0 != this.y1 || this.A1 != gyb.I.o())) {
                this.y1 = v0;
                this.A1 = gyb.I.o();
                textView.setBackground(yxb.e(v0, 24.0f));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            int u0 = gyb.u0(gyb.gg, this.H0);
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
            cg4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        uv7.e().b(this, uv7.n4);
        uv7.e().b(this, uv7.N5);
        uv7.e().b(this, uv7.M5);
    }
}
