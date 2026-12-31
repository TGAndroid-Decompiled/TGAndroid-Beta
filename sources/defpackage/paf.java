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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public abstract class paf extends sy0 implements ss7 {
    public static final String[] d2 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap e2;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final u98 F1;
    public final oaf G1;
    public final ate H1;
    public final lte I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public zjf M1;
    public boolean N1;
    public final ArrayList O1;
    public b36 P1;
    public qfb Q1;
    public int R1;
    public boolean S1;
    public x9f T1;
    public final u8f U1;
    public faf V1;
    public ny9 W1;
    public z77 X1;
    public ArrayList Y1;
    public rn1 Z1;
    public boolean a2;
    public final un b2;
    public Boolean c2;
    public Integer k1;
    public final CharSequence l1;
    public final h4c m1;
    public final int n1;
    public final boolean o1;
    public final trc p1;
    public final xn9 q1;
    public final xn9 r1;
    public final String s1;
    public String t1;
    public String u1;
    public final maf v1;
    public final w8 w1;
    public final yi8 x1;
    public final aa6 y1;
    public final Drawable z1;

    public paf(Context context, String str, String str2, CharSequence charSequence, ArrayList arrayList, h4c h4cVar, int i, boolean z, trc trcVar) {
        super(1, (wue) null, context, false);
        String charSequence2;
        View view;
        this.D1 = ave.I.o();
        this.N1 = true;
        this.U1 = new u8f(this, (byte) 2);
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.O1 = arrayList;
        this.m1 = h4cVar;
        this.n1 = i;
        this.o1 = z;
        this.p1 = trcVar;
        this.s1 = str;
        this.t1 = str2;
        gaf gafVar = new gaf(this, context);
        this.b = gafVar;
        this.b2 = new un(320L, gafVar, t43.h);
        w8 w8Var = new w8(context);
        this.w1 = w8Var;
        w8Var.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
        w8Var.setTextSize(1, oia.S0);
        int i2 = ave.d5;
        bwe.X(w8Var, i2, null);
        xve K = bwe.K(0.2f, i2);
        bwe.n(w8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        w8Var.setText(wx3.m(charSequence2, w8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new yi8(context, (byte) 25);
        aa6 aa6Var = new aa6(context, null);
        this.y1 = aa6Var;
        aa6Var.setDisablePaddingsOffsetY(true);
        aa6Var.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            aa6Var.setFallbackLineSpacing(false);
        }
        aa6Var.setTextSize(1, oia.S0);
        bwe.X(aa6Var, i2, null);
        bwe.G(aa6Var, ave.Rc, null);
        aa6Var.setTextIsSelectable(true);
        aa6Var.setOnLinkLongPressListener(new nq8(this, (byte) 2));
        bwe.C(aa6Var, ave.fg, null);
        int u0 = ave.u0(ave.gg, this.K0);
        this.C1 = u0;
        if (i3 >= 29) {
            try {
                if (!efi.b()) {
                    Drawable textSelectHandleLeft = aa6Var.getTextSelectHandleLeft();
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    textSelectHandleLeft.setColorFilter(u0, mode);
                    aa6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                    this.z1 = textSelectHandleLeft;
                    Drawable textSelectHandleRight = aa6Var.getTextSelectHandleRight();
                    textSelectHandleRight.setColorFilter(u0, mode);
                    aa6Var.setTextSelectHandleRight(textSelectHandleRight);
                    this.A1 = textSelectHandleRight;
                }
            } catch (Exception unused) {
            }
        }
        this.x1.addView(this.y1, g2i.c(-1.0f, -1));
        if (this.p1 != null) {
            xn9 xn9Var = new xn9(this.a, null, context);
            this.q1 = xn9Var;
            xn9Var.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
            xn9Var.set(this.p1);
            xn9Var.setTranslationLoading(true);
            xn9 xn9Var2 = new xn9(this.a, null, context);
            this.r1 = xn9Var2;
            xn9Var2.setPadding(pm.M(22.0f), pm.M(12.0f), pm.M(22.0f), pm.M(6.0f));
        }
        u98 u98Var = new u98((byte) 10, context, this);
        this.F1 = u98Var;
        u98Var.setOverScrollMode(1);
        u98Var.setPadding(0, pm.M(56.0f) + pm.m, 0, pm.M(80.0f));
        u98Var.setClipToPadding(true);
        l86 l86Var = new l86();
        u98Var.setLayoutManager(l86Var);
        if (this.p1 != null) {
            view = this.q1;
        } else {
            view = this.w1;
        }
        ?? vb9Var = new vb9();
        vb9Var.e = 1;
        vb9Var.c = context;
        vb9Var.d = view;
        this.G1 = vb9Var;
        u98Var.setAdapter(vb9Var);
        vb9Var.f = u98Var;
        u98Var.setOnScrollListener(new pma(this, (byte) 15));
        baf bafVar = new baf(this);
        bafVar.n(180L);
        bafVar.o(new LinearInterpolator());
        u98Var.setItemAnimator(bafVar);
        this.b.addView(u98Var, g2i.e(-1, -2, 80));
        ate ateVar = new ate();
        this.H1 = ateVar;
        ateVar.Q(u98Var);
        ateVar.z0 = l86Var;
        lte m = ateVar.m(context);
        this.I1 = m;
        pm.F2(m);
        this.b.addView(m, g2i.e(-1, -1, 119));
        xn9 xn9Var3 = this.r1;
        if (xn9Var3 != null) {
            xn9Var3.setTextSelectionHelper(ateVar);
        }
        maf mafVar = new maf(this, context);
        this.v1 = mafVar;
        this.b.addView(mafVar, g2i.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        bwe.h(ave.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        bwe.h(ave.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, g2i.a(-1.0f, pm.i1() / pm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        bwe.X(textView, ave.Bi, null);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(rf6.M0(2131751960, null));
        int v0 = ave.v0(null, ave.xi, false);
        this.B1 = v0;
        textView.setBackground(sue.e(v0, 24.0f));
        textView.setOnClickListener(new p4f(this, (byte) 1));
        frameLayout.addView(textView, g2i.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, g2i.e(-1, -2, 87));
        U0();
    }

    public static String A0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public static String D0() {
        return gg7.g1().getString("translate_to_language", rf6.D0().y.getLanguage());
    }

    public static HashMap E0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = wx3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                ux3 ux3Var = (ux3) j.get(i);
                if (ux3Var != null && ux3Var.c != null) {
                    String substring = charSequence2.substring(ux3Var.a, ux3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(ux3Var);
                }
            }
        }
        return hashMap;
    }

    public static String H0(String str, boolean[] zArr, boolean[] zArr2) {
        of6 of6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = rf6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = rf6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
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
        of6 of6Var2 = rf6.D0().B;
        Iterator it = rf6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                of6Var = (of6) it.next();
                String str4 = of6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = of6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = of6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                of6Var = null;
                break;
            }
        }
        if (of6Var == null) {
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
        } else if (of6Var2 != null && "en".equals(of6Var2.f)) {
            return of6Var.b;
        } else {
            return of6Var.a;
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
        ux3 ux3Var;
        ArrayList<fec> arrayList;
        if (tL_textWithEntities2 != null && tL_textWithEntities2.text != null) {
            for (int i = 0; i < tL_textWithEntities2.entities.size(); i++) {
                fec fecVar = tL_textWithEntities2.entities.get(i);
                if (fecVar instanceof bfc) {
                    if (fecVar.url != null) {
                        String str = tL_textWithEntities2.text;
                        int i2 = fecVar.offset;
                        String substring = str.substring(i2, fecVar.length + i2);
                        if (TextUtils.equals(substring, fecVar.url)) {
                            ?? tLObject = new TLObject();
                            tLObject.offset = fecVar.offset;
                            tLObject.length = fecVar.length;
                            tL_textWithEntities2.entities.set(i, tLObject);
                        } else if (fecVar.url.startsWith("https://t.me/") && substring.startsWith("@") && TextUtils.equals(substring.substring(1), fecVar.url.substring(13))) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.offset = fecVar.offset;
                            tLObject2.length = fecVar.length;
                            tL_textWithEntities2.entities.set(i, tLObject2);
                        }
                    }
                } else if ((fecVar instanceof yec) && tL_textWithEntities != null && (arrayList = tL_textWithEntities.entities) != null && i < arrayList.size() && (tL_textWithEntities.entities.get(i) instanceof yec)) {
                    fecVar.language = tL_textWithEntities.entities.get(i).language;
                }
            }
            if (tL_textWithEntities != null && tL_textWithEntities.text != null && !tL_textWithEntities.entities.isEmpty()) {
                HashMap E0 = E0(tL_textWithEntities.text);
                HashMap E02 = E0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    fec fecVar2 = tL_textWithEntities.entities.get(i3);
                    if (fecVar2 instanceof nec) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = fecVar2.offset;
                        String substring2 = str2.substring(i4, fecVar2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) E0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) E02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        ux3 ux3Var2 = (ux3) arrayList2.get(i5);
                                        int i6 = ux3Var2.a;
                                        int i7 = fecVar2.offset;
                                        if (i6 == i7 && ux3Var2.b == i7 + fecVar2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (ux3Var = (ux3) arrayList3.get(i5)) != null) {
                                    int i8 = ux3Var.b;
                                    int i9 = ux3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            fec fecVar3 = tL_textWithEntities2.entities.get(i10);
                                            if (fecVar3 instanceof nec) {
                                                int i11 = fecVar3.offset;
                                                if (!pm.D1(i9, i8, i11, fecVar3.length + i11)) {
                                                }
                                            }
                                            i10++;
                                        } else {
                                            ?? tLObject3 = new TLObject();
                                            nec necVar = (nec) fecVar2;
                                            tLObject3.document_id = necVar.document_id;
                                            tLObject3.document = necVar.document;
                                            tLObject3.offset = i9;
                                            tLObject3.length = i8 - i9;
                                            tL_textWithEntities2.entities.add(tLObject3);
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

    public static void O0(c8 c8Var, String str, String str2) {
        String[] strArr;
        int v = cf6.v(str);
        if (str == null) {
            strArr = null;
        } else {
            strArr = (String[]) cf6.d.get(str);
        }
        if (strArr != null && v >= 0 && v < strArr.length) {
            str = strArr[v];
        }
        String t = xo3.t(str);
        String str3 = str2;
        if (t != null) {
            str3 = wx3.m(zo6.o(t, "  ", str2), c8Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
        }
        c8Var.setText(str3);
        ws7.i(c8Var.getTextView());
    }

    public static void P0(String str) {
        gg7.g1().edit().putString("translate_to_language", str).apply();
    }

    public static aaf Q0(Activity activity, wu1 wu1Var, h4c h4cVar, int i, boolean z, String str, String str2, CharSequence charSequence, ArrayList arrayList, boolean z2, bp1 bp1Var, Runnable runnable) {
        aaf aafVar = new aaf(activity, str, str2, charSequence, arrayList, h4cVar, i, z, runnable);
        aafVar.N0(z2);
        aafVar.L1 = wu1Var;
        aafVar.M1 = bp1Var;
        if (wu1Var.getParentActivity() != null) {
            wu1Var.showDialog(aafVar);
        }
        return aafVar;
    }

    public static void R0(Context context, e eVar, String str, String str2, CharSequence charSequence, u12 u12Var, ocb ocbVar) {
        if (context == null) {
            return;
        }
        aaf aafVar = new aaf(context, str, str2, charSequence, ocbVar);
        aafVar.N0(false);
        aafVar.L1 = eVar;
        aafVar.M1 = u12Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(aafVar);
                return;
            }
            return;
        }
        aafVar.show();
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

    public static void y0(String str, String str2, String str3, rjf rjfVar) {
        if (str2 == null) {
            t26.b(str, new z9f(rjfVar, str, str3), new z9f(rjfVar, str, str3), false);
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
                rjf rjfVar2 = rjfVar;
                new eaf(str2, str3, (String) arrayList.get(i4), new e(zArr, arrayList2, i4, rjfVar2, (byte) 10)).start();
                i4++;
                rjfVar = rjfVar2;
            }
            return;
        }
        new eaf(str2, str3, encode, rjfVar).start();
    }

    public static SpannableStringBuilder z0(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            return null;
        }
        spannableStringBuilder.replace(0, 1, (CharSequence) spannableStringBuilder.toString().substring(0, 1).toUpperCase());
        return spannableStringBuilder;
    }

    public final void B0(dff dffVar) {
        if (this.a2) {
            return;
        }
        dffVar.a();
        new j41((FrameLayout) this.b, this.K0).i(rf6.M0(2131743607, null)).j();
    }

    @Override
    public final void C() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        this.R1++;
        pm.r(this.U1);
        this.T1 = null;
        b36 b36Var = this.P1;
        if (b36Var != null) {
            b36Var.run();
            this.P1 = null;
        }
        ny9 ny9Var = this.W1;
        if (ny9Var != null) {
            ny9Var.dismiss();
            this.W1 = null;
        }
        super.C();
    }

    public final float C0(boolean z) {
        un unVar;
        u98 u98Var = this.F1;
        float top = u98Var.getTop();
        if (u98Var.getChildCount() >= 1) {
            top += Math.max(0, u98Var.getChildAt(u98Var.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - pm.M(78.0f));
        float paddingTop = u98Var.getPaddingTop() - pm.M(78.0f);
        float f = pm.m;
        if (paddingTop > 0.0f && paddingTop < f && max < f) {
            max = Math.max(0.0f, ((max - paddingTop) / (f - paddingTop)) * f);
        }
        if (z && (unVar = this.b2) != null) {
            if (!u98Var.M1 && !this.E1) {
                return unVar.f(false, max);
            }
            unVar.f(true, max);
        }
        return max;
    }

    public final boolean F0() {
        u98 u98Var;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            u98Var = this.F1;
            if (i >= u98Var.getChildCount()) {
                break;
            }
            if (RecyclerView.U(u98Var.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (u98Var.getHeight() - u98Var.getPaddingTop()) - u98Var.getPaddingBottom()) {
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
        z77.b(valueOf, tL_textWithEntities.entities, false, true, false, false, 0);
        CharSequence M0 = M0(valueOf);
        try {
            return z77.Q5(M0, tL_textWithEntities.entities, this.y1.getPaint().getFontMetricsInt(), false);
        } catch (Exception e) {
            qe4.g(e, true);
            return M0;
        }
    }

    public final void K0(URLSpan uRLSpan, View view) {
        zjf zjfVar = this.M1;
        if (zjfVar != null) {
            if (((Boolean) zjfVar.a(uRLSpan)).booleanValue()) {
                dismiss();
                return;
            }
            return;
        }
        e eVar = this.L1;
        if (eVar != null) {
            sk.n0(eVar, uRLSpan.getURL(), false, false);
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
                } else if (!(characterStyle instanceof dff)) {
                }
                spannableStringBuilder.setSpan(new naf(this, characterStyle), spanStart, spanEnd, 33);
            }
        }
        return wx3.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void N0(boolean z) {
        this.a2 = z;
        aa6 aa6Var = this.y1;
        if (aa6Var != null) {
            aa6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            pm.j2();
            return;
        }
        getWindow().clearFlags(8192);
        pm.j2();
    }

    public final void S0() {
        this.y1.setVisibility(0);
        qfb qfbVar = this.Q1;
        if (qfbVar != null) {
            qfbVar.setVisibility(8);
        }
    }

    public final void U0() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        b36 b36Var = this.P1;
        if (b36Var != null) {
            b36Var.run();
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
            ArrayList<fec> arrayList = this.O1;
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
                iaf iafVar = this.v1.f;
                String str3 = this.u1;
                this.t1 = str3;
                iafVar.setText(H0(str3, null, null));
                return;
            }
            hp2 hp2Var = new hp2(this, i, i2, tL_textWithEntities, (byte) 10);
            if (str2 != null && !"und".equals(str2) && LocalTranslate.i(str2) != null) {
                hp2Var.a(str2);
                return;
            }
            LocalTranslate.b(new my4(hp2Var, (byte) 1), tL_textWithEntities.text);
        } else if ("alternative".equalsIgnoreCase((String) gg7.w1(this.a).r4.b3.g)) {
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
                zfe zfeVar = new zfe();
                zfeVar.flags |= 1;
                zfeVar.peer = this.m1;
                zfeVar.id.add(Integer.valueOf(this.n1));
                zfeVar.to_lang = ecf.J(str4);
                this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(zfeVar, new oka(this, (byte) 15)));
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
                tLMethod.to_lang = ecf.J(str4);
                this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new cd7(this, tL_textWithEntities2, (byte) 18)));
                return;
            }
            age ageVar = new age();
            h4c h4cVar = this.m1;
            int i3 = ageVar.flags;
            if (h4cVar != null) {
                ageVar.flags = i3 | 1;
                ageVar.peer = h4cVar;
                ageVar.id.add(Integer.valueOf(this.n1));
            } else {
                ageVar.flags = i3 | 2;
                ageVar.text.add(tL_textWithEntities2);
            }
            ageVar.to_lang = ecf.J(str4);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(ageVar, new boa(this, tL_textWithEntities2, (byte) 23)));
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
        y0(charSequence, str, str2, new j2b(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.R5);
        ws7.e().n(this, ws7.Q5);
    }

    @Override
    public final void i0() {
        u8f u8fVar = this.U1;
        pm.r(u8fVar);
        u8fVar.run();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = ave.v0(null, ave.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != ave.I.o())) {
                this.B1 = v0;
                this.D1 = ave.I.o();
                textView.setBackground(sue.e(v0, 24.0f));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            int u0 = ave.u0(ave.gg, this.K0);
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
            qe4.g(e3, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.R5);
        ws7.e().b(this, ws7.Q5);
    }

    @Override
    public final boolean z() {
        return false;
    }
}
