package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public abstract class h2f extends dz0 implements ax7 {
    public static final String[] d2 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap e2;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final le8 F1;
    public final g2f G1;
    public final yje H1;
    public final jke I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public vbf M1;
    public boolean N1;
    public final ArrayList O1;
    public m66 P1;
    public zmb Q1;
    public int R1;
    public boolean S1;
    public n1f T1;
    public final axe U1;
    public v1f V1;
    public l4a W1;
    public dc7 X1;
    public ArrayList Y1;
    public mo1 Z1;
    public boolean a2;
    public final sn b2;
    public Boolean c2;
    public Integer k1;
    public final CharSequence l1;
    public final g8c m1;
    public final int n1;
    public final boolean o1;
    public final qoc p1;
    public final pt9 q1;
    public final pt9 r1;
    public final String s1;
    public String t1;
    public String u1;
    public final e2f v1;
    public final u8 w1;
    public final sn8 x1;
    public final od6 y1;
    public final Drawable z1;

    public h2f(Context context, String str, String str2, CharSequence charSequence, ArrayList arrayList, g8c g8cVar, int i, boolean z, qoc qocVar) {
        super(1, (ule) null, context, false);
        String charSequence2;
        View view;
        this.D1 = yle.I.o();
        this.N1 = true;
        this.U1 = new axe(this, (byte) 5);
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.O1 = arrayList;
        this.m1 = g8cVar;
        this.n1 = i;
        this.o1 = z;
        this.p1 = qocVar;
        this.s1 = str;
        this.t1 = str2;
        y1f y1fVar = new y1f(this, context);
        this.b = y1fVar;
        this.b2 = new sn(320L, y1fVar, i63.h);
        u8 u8Var = new u8(context);
        this.w1 = u8Var;
        u8Var.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
        u8Var.setTextSize(1, apa.S0);
        int i2 = yle.d5;
        ane.X(u8Var, i2, null);
        wme K = ane.K(0.2f, i2);
        ane.n(u8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        u8Var.setText(oz3.m(charSequence2, u8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new sn8(context, (byte) 25);
        od6 od6Var = new od6(context, null);
        this.y1 = od6Var;
        od6Var.setDisablePaddingsOffsetY(true);
        od6Var.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            od6Var.setFallbackLineSpacing(false);
        }
        od6Var.setTextSize(1, apa.S0);
        ane.X(od6Var, i2, null);
        ane.G(od6Var, yle.Rc, null);
        od6Var.setTextIsSelectable(true);
        od6Var.setOnLinkLongPressListener(new lv8(this, (byte) 2));
        ane.C(od6Var, yle.fg, null);
        int u0 = yle.u0(yle.gg, this.K0);
        this.C1 = u0;
        if (i3 >= 29) {
            try {
                if (!n6i.b()) {
                    Drawable textSelectHandleLeft = od6Var.getTextSelectHandleLeft();
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    textSelectHandleLeft.setColorFilter(u0, mode);
                    od6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                    this.z1 = textSelectHandleLeft;
                    Drawable textSelectHandleRight = od6Var.getTextSelectHandleRight();
                    textSelectHandleRight.setColorFilter(u0, mode);
                    od6Var.setTextSelectHandleRight(textSelectHandleRight);
                    this.A1 = textSelectHandleRight;
                }
            } catch (Exception unused) {
            }
        }
        this.x1.addView(this.y1, euh.c(-1.0f, -1));
        if (this.p1 != null) {
            pt9 pt9Var = new pt9(this.a, null, context);
            this.q1 = pt9Var;
            pt9Var.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
            pt9Var.set(this.p1);
            pt9Var.setTranslationLoading(true);
            pt9 pt9Var2 = new pt9(this.a, null, context);
            this.r1 = pt9Var2;
            pt9Var2.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
        }
        le8 le8Var = new le8((byte) 9, context, this);
        this.F1 = le8Var;
        le8Var.setOverScrollMode(1);
        le8Var.setPadding(0, nm.M(56.0f) + nm.m, 0, nm.M(80.0f));
        le8Var.setClipToPadding(true);
        xb6 xb6Var = new xb6();
        le8Var.setLayoutManager(xb6Var);
        if (this.p1 != null) {
            view = this.q1;
        } else {
            view = this.w1;
        }
        ?? gh9Var = new gh9();
        gh9Var.e = 1;
        gh9Var.c = context;
        gh9Var.d = view;
        this.G1 = gh9Var;
        le8Var.setAdapter(gh9Var);
        gh9Var.f = le8Var;
        le8Var.setOnScrollListener(new aua(this, (byte) 14));
        r1f r1fVar = new r1f(this);
        r1fVar.n(180L);
        r1fVar.o(new LinearInterpolator());
        le8Var.setItemAnimator(r1fVar);
        this.b.addView(le8Var, euh.e(-1, -2, 80));
        yje yjeVar = new yje();
        this.H1 = yjeVar;
        yjeVar.Q(le8Var);
        yjeVar.z0 = xb6Var;
        jke m = yjeVar.m(context);
        this.I1 = m;
        nm.F2(m);
        this.b.addView(m, euh.e(-1, -1, 119));
        pt9 pt9Var3 = this.r1;
        if (pt9Var3 != null) {
            pt9Var3.setTextSelectionHelper(yjeVar);
        }
        e2f e2fVar = new e2f(this, context);
        this.v1 = e2fVar;
        this.b.addView(e2fVar, euh.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        ane.h(yle.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        ane.h(yle.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, euh.a(-1.0f, nm.i1() / nm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        ane.X(textView, yle.Bi, null);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(fj6.M0(2131751960, null));
        int v0 = yle.v0(null, yle.xi, false);
        this.B1 = v0;
        textView.setBackground(qle.e(v0, 24.0f));
        textView.setOnClickListener(new tve(this, (byte) 1));
        frameLayout.addView(textView, euh.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, euh.e(-1, -2, 87));
        U0();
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

    public static String E0() {
        return mk7.g1().getString("translate_to_language", fj6.D0().y.getLanguage());
    }

    public static HashMap F0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = oz3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                mz3 mz3Var = (mz3) j.get(i);
                if (mz3Var != null && mz3Var.c != null) {
                    String substring = charSequence2.substring(mz3Var.a, mz3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(mz3Var);
                }
            }
        }
        return hashMap;
    }

    public static String H0(String str, boolean[] zArr, boolean[] zArr2) {
        cj6 cj6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = fj6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = fj6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String T0 = T0(str, false);
        if (T0 == null) {
            T0 = T0(str3, false);
        }
        if (T0 != null) {
            return T0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        cj6 cj6Var2 = fj6.D0().B;
        Iterator it = fj6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                cj6Var = (cj6) it.next();
                String str4 = cj6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = cj6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = cj6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                cj6Var = null;
                break;
            }
        }
        if (cj6Var == null) {
            if (!TextUtils.isEmpty(str3) && !str3.contains("-")) {
                try {
                    String displayLanguage = new Locale(str3).getDisplayLanguage(Locale.getDefault());
                    if (!TextUtils.isEmpty(displayLanguage)) {
                        if (!displayLanguage.equalsIgnoreCase(str3)) {
                            return displayLanguage;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return null;
        } else if (cj6Var2 != null && "en".equals(cj6Var2.f)) {
            return cj6Var.b;
        } else {
            return cj6Var.a;
        }
    }

    public static String I0(String str) {
        String H0 = H0(str, null, null);
        if (H0 == null) {
            return null;
        }
        return H0.substring(0, 1).toUpperCase() + H0.substring(1);
    }

    public static TLRPC.TL_textWithEntities L0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        mz3 mz3Var;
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
                HashMap F0 = F0(tL_textWithEntities.text);
                HashMap F02 = F0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = messageEntity2.offset;
                        String substring2 = str2.substring(i4, messageEntity2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) F0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) F02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        mz3 mz3Var2 = (mz3) arrayList2.get(i5);
                                        int i6 = mz3Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && mz3Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (mz3Var = (mz3) arrayList3.get(i5)) != null) {
                                    int i8 = mz3Var.b;
                                    int i9 = mz3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!nm.D1(i9, i8, i11, messageEntity3.length + i11)) {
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

    public static void O0(a8 a8Var, String str, String str2) {
        String[] strArr;
        int v = qi6.v(str);
        if (str == null) {
            strArr = null;
        } else {
            strArr = (String[]) qi6.d.get(str);
        }
        if (strArr != null && v >= 0 && v < strArr.length) {
            str = strArr[v];
        }
        String r = nq3.r(str);
        String str3 = str2;
        if (r != null) {
            str3 = oz3.m(zt6.o(r, "  ", str2), a8Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
        }
        a8Var.setText(str3);
        ex7.i(a8Var.getTextView());
    }

    public static void P0(String str) {
        mk7.g1().edit().putString("translate_to_language", str).apply();
    }

    public static w1f Q0(Activity activity, yv1 yv1Var, g8c g8cVar, int i, boolean z, String str, String str2, CharSequence charSequence, ArrayList arrayList, boolean z2, tp1 tp1Var, Runnable runnable) {
        w1f w1fVar = new w1f(activity, str, str2, charSequence, arrayList, g8cVar, i, z, runnable);
        w1fVar.N0(z2);
        w1fVar.L1 = yv1Var;
        w1fVar.M1 = tp1Var;
        if (yv1Var.getParentActivity() != null) {
            yv1Var.showDialog(w1fVar);
        }
        return w1fVar;
    }

    public static void R0(Context context, e eVar, String str, String str2, CharSequence charSequence, y22 y22Var, vib vibVar) {
        if (context == null) {
            return;
        }
        q1f q1fVar = new q1f(context, str, str2, charSequence, vibVar);
        q1fVar.N0(false);
        q1fVar.L1 = eVar;
        q1fVar.M1 = y22Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(q1fVar);
                return;
            }
            return;
        }
        q1fVar.show();
    }

    public static String T0(String str, boolean z) {
        Locale locale;
        Locale locale2;
        if (str != null) {
            if (e2 == null) {
                e2 = new HashMap();
                try {
                    Locale[] availableLocales = Locale.getAvailableLocales();
                    for (int i = 0; i < availableLocales.length; i++) {
                        e2.put(availableLocales[i].getLanguage(), availableLocales[i]);
                        String country = availableLocales[i].getCountry();
                        if (country != null && country.length() > 0) {
                            HashMap hashMap = e2;
                            hashMap.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            String lowerCase = str.replace("_", "-").toLowerCase();
            try {
                Locale locale3 = (Locale) e2.get(lowerCase);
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

    public static void z0(String str, String str2, String str3, nbf nbfVar) {
        if (str2 == null) {
            e66.b(str, new p1f(nbfVar, str, str3), new p1f(nbfVar, str, str3), false);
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
                nbf nbfVar2 = nbfVar;
                new u1f(str2, str3, (String) arrayList.get(i4), new e(zArr, arrayList2, i4, nbfVar2, (byte) 10)).start();
                i4++;
                nbfVar = nbfVar2;
            }
            return;
        }
        new u1f(str2, str3, encode, nbfVar).start();
    }

    @Override
    public final void C() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        this.R1++;
        nm.r(this.U1);
        this.T1 = null;
        m66 m66Var = this.P1;
        if (m66Var != null) {
            m66Var.run();
            this.P1 = null;
        }
        l4a l4aVar = this.W1;
        if (l4aVar != null) {
            l4aVar.dismiss();
            this.W1 = null;
        }
        super.C();
    }

    public final void C0(y6f y6fVar) {
        if (this.a2) {
            return;
        }
        y6fVar.a();
        new v41((FrameLayout) this.b, this.K0).i(fj6.M0(2131743609, null)).j();
    }

    public final float D0(boolean z) {
        sn snVar;
        le8 le8Var = this.F1;
        float top = le8Var.getTop();
        if (le8Var.getChildCount() >= 1) {
            top += Math.max(0, le8Var.getChildAt(le8Var.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - nm.M(78.0f));
        float paddingTop = le8Var.getPaddingTop() - nm.M(78.0f);
        float f = nm.m;
        if (paddingTop > 0.0f && paddingTop < f && max < f) {
            max = Math.max(0.0f, ((max - paddingTop) / (f - paddingTop)) * f);
        }
        if (z && (snVar = this.b2) != null) {
            if (!le8Var.M1 && !this.E1) {
                return snVar.f(false, max);
            }
            snVar.f(true, max);
        }
        return max;
    }

    public final boolean G0() {
        le8 le8Var;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            le8Var = this.F1;
            if (i >= le8Var.getChildCount()) {
                break;
            }
            if (RecyclerView.U(le8Var.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (le8Var.getHeight() - le8Var.getPaddingTop()) - le8Var.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public final CharSequence J0(TLRPC.TL_textWithEntities tL_textWithEntities) {
        String str = tL_textWithEntities.text;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
        dc7.b(valueOf, tL_textWithEntities.entities, false, true, false, false, 0);
        CharSequence M0 = M0(valueOf);
        try {
            return dc7.Q5(M0, tL_textWithEntities.entities, this.y1.getPaint().getFontMetricsInt(), false);
        } catch (Exception e) {
            ug4.g(e, true);
            return M0;
        }
    }

    public final void K0(URLSpan uRLSpan, View view) {
        vbf vbfVar = this.M1;
        if (vbfVar != null) {
            if (((Boolean) vbfVar.a(uRLSpan)).booleanValue()) {
                dismiss();
                return;
            }
            return;
        }
        e eVar = this.L1;
        if (eVar != null) {
            qk.n0(eVar, uRLSpan.getURL(), false, false);
        } else {
            uRLSpan.onClick(view);
        }
    }

    public final CharSequence M0(CharSequence charSequence) {
        CharacterStyle[] characterStyleArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), CharacterStyle.class)) {
            int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
            int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
            if (spanStart != -1 && spanEnd != -1) {
                if (characterStyle instanceof URLSpan) {
                    spannableStringBuilder.removeSpan(characterStyle);
                } else if (!(characterStyle instanceof y6f)) {
                }
                spannableStringBuilder.setSpan(new f2f(this, characterStyle), spanStart, spanEnd, 33);
            }
        }
        return oz3.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void N0(boolean z) {
        this.a2 = z;
        od6 od6Var = this.y1;
        if (od6Var != null) {
            od6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            nm.j2();
            return;
        }
        getWindow().clearFlags(8192);
        nm.j2();
    }

    public final void S0() {
        this.y1.setVisibility(0);
        zmb zmbVar = this.Q1;
        if (zmbVar != null) {
            zmbVar.setVisibility(8);
        }
    }

    public final void U0() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        m66 m66Var = this.P1;
        if (m66Var != null) {
            m66Var.run();
            this.P1 = null;
        }
        this.R1++;
        String str = "";
        if (LocalTranslate.g() && this.p1 == null && !this.o1) {
            String str2 = this.s1;
            int i = this.R1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            CharSequence charSequence = this.l1;
            if (charSequence != null) {
                str = charSequence.toString();
            }
            tL_textWithEntities.text = str;
            ArrayList<TLRPC.MessageEntity> arrayList = this.O1;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            tL_textWithEntities.entities = arrayList;
            String i2 = LocalTranslate.i(this.t1);
            if (i2 == null) {
                if (this.N1) {
                    dismiss();
                    return;
                }
                a2f a2fVar = this.v1.f;
                String str3 = this.u1;
                this.t1 = str3;
                a2fVar.setText(H0(str3, null, null));
                return;
            }
            wq2 wq2Var = new wq2(this, i, i2, tL_textWithEntities, (byte) 10);
            if (str2 != null && !"und".equals(str2) && LocalTranslate.i(str2) != null) {
                wq2Var.a(str2);
                return;
            }
            LocalTranslate.b(new c15(wq2Var, (byte) 1), tL_textWithEntities.text);
        } else if ("alternative".equalsIgnoreCase((String) mk7.w1(this.a).r4.b3.g)) {
            V0();
        } else {
            String str4 = this.t1;
            if (str4 != null) {
                str4 = str4.split("_")[0];
            }
            if ("nb".equals(str4)) {
                str4 = "no";
            }
            if (this.p1 != null && this.m1 != null) {
                y6e y6eVar = new y6e();
                y6eVar.flags |= 1;
                y6eVar.peer = this.m1;
                y6eVar.id.add(Integer.valueOf(this.n1));
                y6eVar.to_lang = x3f.J(str4);
                this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(y6eVar, new dra(this, (byte) 15)));
                return;
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
            CharSequence charSequence2 = this.l1;
            if (charSequence2 != null) {
                str = charSequence2.toString();
            }
            tL_textWithEntities2.text = str;
            if (this.o1 && this.m1 != null) {
                ?? tLMethod = new TLMethod();
                tLMethod.peer = this.m1;
                tLMethod.id = this.n1;
                tLMethod.to_lang = x3f.J(str4);
                this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new fh7(this, tL_textWithEntities2, (byte) 18)));
                return;
            }
            z6e z6eVar = new z6e();
            g8c g8cVar = this.m1;
            int i3 = z6eVar.flags;
            if (g8cVar != null) {
                z6eVar.flags = i3 | 1;
                z6eVar.peer = g8cVar;
                z6eVar.id.add(Integer.valueOf(this.n1));
            } else {
                z6eVar.flags = i3 | 2;
                z6eVar.text.add(tL_textWithEntities2);
            }
            z6eVar.to_lang = x3f.J(str4);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(z6eVar, new sua(this, tL_textWithEntities2, (byte) 23)));
        }
    }

    public final void V0() {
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
        z0(charSequence, str, str2, new h9b(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ex7.e().n(this, ex7.r4);
        ex7.e().n(this, ex7.R5);
        ex7.e().n(this, ex7.Q5);
    }

    @Override
    public final void j0() {
        axe axeVar = this.U1;
        nm.r(axeVar);
        axeVar.run();
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int v0 = yle.v0(null, yle.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != yle.I.o())) {
                this.B1 = v0;
                this.D1 = yle.I.o();
                textView.setBackground(qle.e(v0, 24.0f));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            int u0 = yle.u0(yle.gg, this.K0);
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
        } catch (Exception e3) {
            ug4.g(e3, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ex7.e().b(this, ex7.r4);
        ex7.e().b(this, ex7.R5);
        ex7.e().b(this, ex7.Q5);
    }

    @Override
    public final boolean z() {
        return false;
    }
}
