package defpackage;

import android.app.Activity;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class m18 {
    public final y08 a;
    public final krd b;
    public final cs6 c;
    public qv1 d;

    public m18(y08 y08Var, krd krdVar, cs6 cs6Var) {
        this.a = y08Var;
        this.b = krdVar;
        this.c = cs6Var;
    }

    public final kq7 a() {
        return kq7.w1(this.a.getCurrentAccount());
    }

    public final void b(vh7 vh7Var, oce oceVar) {
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            if (message == null || !message.noforwards) {
                kq7 a = a();
                if (a.q2(a.O0(Long.valueOf(-vh7.E0(vh7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        oceVar.a();
        x51.b0(this.a).i(qo6.M0(2131743643, null)).j();
    }

    public final boolean c(vh7 vh7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((t08) this.c.b).Z1(vh7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final qv1 d(pj6 pj6Var, CharacterStyle characterStyle) {
        qv1 qv1Var = this.d;
        if (qv1Var != null) {
            qv1Var.a(true);
            this.d = null;
        }
        if (pj6Var == null || characterStyle == null) {
            return null;
        }
        qv1 qv1Var2 = new qv1(pj6Var, characterStyle);
        this.d = qv1Var2;
        return qv1Var2;
    }

    public final ica e(y66 y66Var) {
        ica icaVar = new ica(this.a.getParentActivity(), this.b);
        y66Var.p = new zo1(icaVar, (byte) 0);
        return icaVar;
    }

    public final void f(pj6 pj6Var, vh7 vh7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof oce) {
                    b(vh7Var, (oce) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof sce) {
                    TLRPC.User b2 = a().b2(Utilities.A(((sce) characterStyle).getURL()));
                    if (b2 != null) {
                        a().P3(b2, null, eVar, 0);
                    }
                } else if (characterStyle instanceof fx4) {
                    fx4 fx4Var = (fx4) characterStyle;
                    j(pj6Var, vh7Var, arrayList, fx4Var, fx4Var.b);
                } else if (characterStyle instanceof pce) {
                    String url = ((pce) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(pj6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(pj6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(pj6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = g31.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().O3(lowerCase, eVar, 0, d(pj6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, pj6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, pj6Var, false);
                            } else {
                                eVar.presentFragment(new wq5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(pj6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            g31.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof rce) && !url2.startsWith("mailto:")) || an.I3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!g31.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, pj6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(pj6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, pj6 pj6Var, boolean z) {
        gqd gqdVar;
        y08 y08Var = this.a;
        boolean z2 = true;
        if (!z && !an.I3(str)) {
            g31.s(y08Var.getParentActivity(), Uri.parse(str), true, true, d(pj6Var, characterStyle));
        } else {
            dl.o0(y08Var, str, true, true, true, (!(characterStyle instanceof rce) || (gqdVar = ((rce) characterStyle).a) == null || (gqdVar.a & 1024) == 0) ? false : false, d(pj6Var, characterStyle), null, this.b);
        }
    }

    public final void h(ica icaVar, y66 y66Var, pj6 pj6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        icaVar.e(y66Var);
        int u0 = ord.u0(ord.X5, this.b);
        if (characterStyle != null && (layout = pj6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = pj6Var.getTotalPaddingLeft() - pj6Var.getScrollX();
                float totalPaddingTop = pj6Var.getTotalPaddingTop() - pj6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    fj6 fj6Var = new fj6(true);
                    fj6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, fj6Var);
                    RectF rectF2 = new RectF();
                    fj6Var.computeBounds(rectF2, true);
                    StaticLayout u5 = vh7.u5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = u5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < u5.getLineCount(); i++) {
                        width = Math.min(width, u5.getLineLeft(i));
                        f = Math.max(f, u5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = u5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(an.M(5.0f)));
                ?? fj6Var2 = new fj6(true);
                fj6Var2.c = true;
                fj6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, fj6Var2);
                fj6Var2.a();
                RectF rectF3 = new RectF();
                fj6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ao.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                if (spannableString != null) {
                    build = vh7.u5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(pj6Var.getLineSpacingExtra(), pj6Var.getLineSpacingMultiplier()).setIncludePad(pj6Var.getIncludeFontPadding()).setBreakStrategy(pj6Var.getBreakStrategy()).setHyphenationFrequency(pj6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                pj6Var.getLocationOnScreen(iArr);
                icaVar.I = new gca((fj6) fj6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((an.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                icaVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = an.q;
                    if (rectF3.width() + f2 > point.x - an.M(8.0f)) {
                        icaVar.L -= (rectF3.width() + f2) - (point.x - an.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - an.m) - an.n) - an.M(8.0f)) {
                        icaVar.M -= (rectF3.height() + f3) - (((point.y - an.m) - an.n) - an.M(8.0f));
                    }
                    if (rectF != null) {
                        icaVar.N = rectF.width() / rectF3.width();
                        icaVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(icaVar);
    }

    public final void i(pj6 pj6Var, CharacterStyle characterStyle, String str) {
        qv1 d = d(pj6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.number = str;
        d.b = new qx2(connectionsManager, connectionsManager.sendRequest(tLMethod, new dq0(this, d, pj6Var, str, characterStyle, (byte) 11), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(pj6 pj6Var, vh7 vh7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && vh7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(vh7Var));
            }
            y08 y08Var = this.a;
            long e = mfe.h(y08Var.getCurrentAccount()).e();
            String A = qo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            y66 L = y66.L(y08Var, pj6Var);
            ica e2 = e(L);
            L.b(2131232118, qo6.M0(2131745896, null), new j18(this, e2, A, (byte) 3), false);
            L.b(2131232092, qo6.M0(2131745897, null), new ul7((Object) this, (Object) L, (Object) vh7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 24), false);
            L.b(2131232277, qo6.M0(2131745895, null), new ip1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, pj6Var, characterStyle, spannableString);
        }
    }

    public final void k(pj6 pj6Var, vh7 vh7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        rn7 rn7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final rn7 rn7Var2;
        final Activity activity;
        y08 y08Var;
        int i;
        int i2;
        SpannableString spannableString;
        pj6 pj6Var2;
        m18 m18Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        y66 y66Var;
        ica icaVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        y08 y08Var2 = this.a;
        Activity parentActivity = y08Var2.getParentActivity();
        rn7 rn7Var3 = new rn7(this, vh7Var, characterStyle, (byte) 22);
        y66 L = y66.L(y08Var2, pj6Var);
        ica e = e(L);
        boolean g = g31.g(Uri.parse(str), false, null);
        boolean X2 = a().X2(str);
        if (X2 && !g) {
            rn7Var = rn7Var3;
            z = true;
        } else {
            rn7Var = rn7Var3;
            z = false;
        }
        if (!str.startsWith("#") && !str.startsWith("$")) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean startsWith = str.startsWith("mailto:");
        if (!startsWith) {
            if (z && !z2) {
                i3 = 2131231938;
            } else {
                i3 = 2131232280;
            }
            if (z && !z2) {
                i4 = 2131747356;
            } else {
                i4 = 2131747382;
            }
            String M0 = qo6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            y08Var = y08Var2;
            i = 2131232280;
            lm7 lm7Var = new lm7(this, z, z4, rn7Var, parentActivity, str, vh7Var, characterStyle2, pj6Var, arrayList);
            z3 = z;
            z2 = z4;
            rn7Var2 = rn7Var;
            activity = parentActivity;
            L.b(i3, M0, lm7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            rn7Var2 = rn7Var;
            activity = parentActivity;
            y08Var = y08Var2;
            i = 2131232280;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, qo6.M0(2131747358, null), new Runnable(this) {
                public final m18 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            m18 m18Var2 = this.b;
                            boolean V2 = m18Var2.a().V2(true);
                            rn7 rn7Var4 = rn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (V2) {
                                rn7Var4.run();
                                g31.o(activity2, str2, false, null);
                                return;
                            }
                            dl.l0(activity2, m18Var2.b, str2, true, new ex0((Object) m18Var2, str2, (Object) rn7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            m18 m18Var3 = this.b;
                            boolean V22 = m18Var3.a().V2(false);
                            rn7 rn7Var5 = rn7Var2;
                            String str3 = str;
                            if (V22) {
                                rn7Var5.run();
                                g31.p(str3);
                                return;
                            }
                            krd krdVar = m18Var3.b;
                            Activity activity3 = activity;
                            dl.l0(activity3, krdVar, str3, false, new o(m18Var3, str3, rn7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !X2) {
            L.b(2131231938, qo6.M0(2131747356, null), new Runnable(this) {
                public final m18 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            m18 m18Var2 = this.b;
                            boolean V2 = m18Var2.a().V2(true);
                            rn7 rn7Var4 = rn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (V2) {
                                rn7Var4.run();
                                g31.o(activity2, str2, false, null);
                                return;
                            }
                            dl.l0(activity2, m18Var2.b, str2, true, new ex0((Object) m18Var2, str2, (Object) rn7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            m18 m18Var3 = this.b;
                            boolean V22 = m18Var3.a().V2(false);
                            rn7 rn7Var5 = rn7Var2;
                            String str3 = str;
                            if (V22) {
                                rn7Var5.run();
                                g31.p(str3);
                                return;
                            }
                            krd krdVar = m18Var3.b;
                            Activity activity3 = activity;
                            dl.l0(activity3, krdVar, str3, false, new o(m18Var3, str3, rn7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751686;
        } else if (startsWith) {
            i2 = 2131751684;
        } else {
            i2 = 2131751685;
        }
        boolean z5 = z2;
        L.b(2131232118, qo6.M0(i2, null), new zc1(this, startsWith, str, z5, (byte) 4), false);
        if (X2 && !z5 && !startsWith && !str.startsWith("tg:") && (y08Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232535, qo6.M0(2131742287, null), new i18(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof rce) {
            String d = g31.d(((rce) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            pj6Var2 = pj6Var;
            m18Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            y66Var = L;
            icaVar = e;
            m18Var.h(icaVar, y66Var, pj6Var2, characterStyle3, spannableString2);
        }
        pj6Var2 = pj6Var;
        m18Var = this;
        characterStyle3 = characterStyle2;
        y66Var = L;
        icaVar = e;
        spannableString2 = spannableString3;
        m18Var.h(icaVar, y66Var, pj6Var2, characterStyle3, spannableString2);
    }

    public final void l(pj6 pj6Var, CharacterStyle characterStyle, String str) {
        qv1 d = d(pj6Var, characterStyle);
        y08 y08Var = this.a;
        b03 r = b03.r(y08Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(wn8.i(str, false));
        lg5 lg5Var = new lg5(this, pj6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User b2 = a().b2(Long.valueOf(tL_contact.user_id));
            if (b2 != null) {
                lg5Var.a(b2);
                return;
            } else {
                y08Var.getMessagesStorage().a.b(new rn7(this, tL_contact, lg5Var, (byte) 23));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(y08Var.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.phone = wn8.i(str, false);
        d.b = new qx2(connectionsManager, connectionsManager.sendRequest(tLMethod, new qi5(this, d, lg5Var, (byte) 27)), (byte) 5);
        d.d();
    }

    public final void m(pj6 pj6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        roa roaVar = new roa(this, pj6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            qv1 d = d(pj6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new jp1(zArr, (byte) 7);
                d.d();
            }
            F.p0(new kp1(this, zArr, d, userArr, roaVar, (byte) 8), str);
            return;
        }
        roaVar.run();
    }
}
