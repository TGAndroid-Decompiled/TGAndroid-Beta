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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolvePhone;
import org.telegram.tlgen.TLMethod_payments_getBankCardData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class r18 {
    public final c18 a;
    public final h8c b;
    public final xs6 c;
    public xv1 d;

    public r18(c18 c18Var, h8c h8cVar, xs6 xs6Var) {
        this.a = c18Var;
        this.b = h8cVar;
        this.c = xs6Var;
    }

    public final pq7 a() {
        return pq7.v1(this.a.getCurrentAccount());
    }

    public final void b(fi7 fi7Var, ktc ktcVar) {
        if (fi7Var != null) {
            TLRPC.Message message = fi7Var.k;
            if (message == null || !message.noforwards) {
                pq7 a = a();
                if (a.p2(a.N0(Long.valueOf(-fi7.E0(fi7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        ktcVar.a();
        d61.b0(this.a).i(xo6.M0(2131743640, null)).j();
    }

    public final boolean c(fi7 fi7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((x08) this.c.b).Y1(fi7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final xv1 d(vj6 vj6Var, CharacterStyle characterStyle) {
        xv1 xv1Var = this.d;
        if (xv1Var != null) {
            xv1Var.a(true);
            this.d = null;
        }
        if (vj6Var == null || characterStyle == null) {
            return null;
        }
        xv1 xv1Var2 = new xv1(vj6Var, characterStyle);
        this.d = xv1Var2;
        return xv1Var2;
    }

    public final qca e(g76 g76Var) {
        qca qcaVar = new qca(this.a.getParentActivity(), this.b);
        g76Var.p = new fp1(qcaVar, (byte) 0);
        return qcaVar;
    }

    public final void f(vj6 vj6Var, fi7 fi7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof ktc) {
                    b(fi7Var, (ktc) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof otc) {
                    TLRPC.User a2 = a().a2(Utilities.A(((otc) characterStyle).getURL()));
                    if (a2 != null) {
                        a().N3(a2, null, eVar, 0);
                    }
                } else if (characterStyle instanceof lx4) {
                    lx4 lx4Var = (lx4) characterStyle;
                    j(vj6Var, fi7Var, arrayList, lx4Var, lx4Var.b);
                } else if (characterStyle instanceof ltc) {
                    String url = ((ltc) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(vj6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(vj6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(vj6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = m31.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().M3(lowerCase, eVar, 0, d(vj6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, vj6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, vj6Var, false);
                            } else {
                                eVar.presentFragment(new fr5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(vj6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            m31.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof ntc) && !url2.startsWith("mailto:")) || cn.H3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!m31.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, vj6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(vj6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, vj6 vj6Var, boolean z) {
        c7c c7cVar;
        c18 c18Var = this.a;
        boolean z2 = true;
        if (!z && !cn.H3(str)) {
            m31.s(c18Var.getParentActivity(), Uri.parse(str), true, true, d(vj6Var, characterStyle));
        } else {
            el.o0(c18Var, str, true, true, true, (!(characterStyle instanceof ntc) || (c7cVar = ((ntc) characterStyle).a) == null || (c7cVar.a & 1024) == 0) ? false : false, d(vj6Var, characterStyle), null, this.b);
        }
    }

    public final void h(qca qcaVar, g76 g76Var, vj6 vj6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        qcaVar.e(g76Var);
        int u0 = l8c.u0(l8c.X5, this.b);
        if (characterStyle != null && (layout = vj6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = vj6Var.getTotalPaddingLeft() - vj6Var.getScrollX();
                float totalPaddingTop = vj6Var.getTotalPaddingTop() - vj6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    lj6 lj6Var = new lj6(true);
                    lj6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, lj6Var);
                    RectF rectF2 = new RectF();
                    lj6Var.computeBounds(rectF2, true);
                    StaticLayout u5 = fi7.u5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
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
                paint.setPathEffect(new CornerPathEffect(cn.M(5.0f)));
                ?? lj6Var2 = new lj6(true);
                lj6Var2.c = true;
                lj6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, lj6Var2);
                lj6Var2.a();
                RectF rectF3 = new RectF();
                lj6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(co.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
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
                    build = fi7.u5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(vj6Var.getLineSpacingExtra(), vj6Var.getLineSpacingMultiplier()).setIncludePad(vj6Var.getIncludeFontPadding()).setBreakStrategy(vj6Var.getBreakStrategy()).setHyphenationFrequency(vj6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                vj6Var.getLocationOnScreen(iArr);
                qcaVar.I = new oca((lj6) lj6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((cn.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                qcaVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = cn.q;
                    if (rectF3.width() + f2 > point.x - cn.M(8.0f)) {
                        qcaVar.L -= (rectF3.width() + f2) - (point.x - cn.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - cn.m) - cn.n) - cn.M(8.0f)) {
                        qcaVar.M -= (rectF3.height() + f3) - (((point.y - cn.m) - cn.n) - cn.M(8.0f));
                    }
                    if (rectF != null) {
                        qcaVar.N = rectF.width() / rectF3.width();
                        qcaVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(qcaVar);
    }

    public final void i(vj6 vj6Var, CharacterStyle characterStyle, String str) {
        xv1 d = d(vj6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLMethod_payments_getBankCardData tLMethod_payments_getBankCardData = new TLMethod_payments_getBankCardData();
        tLMethod_payments_getBankCardData.number = str;
        d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_payments_getBankCardData, new hq0(this, d, vj6Var, str, characterStyle, (byte) 11), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(vj6 vj6Var, fi7 fi7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && fi7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(fi7Var));
            }
            c18 c18Var = this.a;
            long e = hwc.h(c18Var.getCurrentAccount()).e();
            String A = xo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            g76 L = g76.L(c18Var, vj6Var);
            qca e2 = e(L);
            L.b(2131232118, xo6.M0(2131745893, null), new o18(this, e2, A, (byte) 3), false);
            L.b(2131232092, xo6.M0(2131745894, null), new gm7((Object) this, (Object) L, (Object) fi7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 24), false);
            L.b(2131232277, xo6.M0(2131745892, null), new op1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, vj6Var, characterStyle, spannableString);
        }
    }

    public final void k(vj6 vj6Var, fi7 fi7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        vn7 vn7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final vn7 vn7Var2;
        final Activity activity;
        c18 c18Var;
        int i;
        int i2;
        SpannableString spannableString;
        vj6 vj6Var2;
        r18 r18Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        g76 g76Var;
        qca qcaVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        c18 c18Var2 = this.a;
        Activity parentActivity = c18Var2.getParentActivity();
        vn7 vn7Var3 = new vn7(this, fi7Var, characterStyle, (byte) 22);
        g76 L = g76.L(c18Var2, vj6Var);
        qca e = e(L);
        boolean g = m31.g(Uri.parse(str), false, null);
        boolean W2 = a().W2(str);
        if (W2 && !g) {
            vn7Var = vn7Var3;
            z = true;
        } else {
            vn7Var = vn7Var3;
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
                i4 = 2131747353;
            } else {
                i4 = 2131747379;
            }
            String M0 = xo6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            c18Var = c18Var2;
            i = 2131232280;
            tm7 tm7Var = new tm7(this, z, z4, vn7Var, parentActivity, str, fi7Var, characterStyle2, vj6Var, arrayList);
            z3 = z;
            z2 = z4;
            vn7Var2 = vn7Var;
            activity = parentActivity;
            L.b(i3, M0, tm7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            vn7Var2 = vn7Var;
            activity = parentActivity;
            c18Var = c18Var2;
            i = 2131232280;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, xo6.M0(2131747355, null), new Runnable(this) {
                public final r18 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            r18 r18Var2 = this.b;
                            boolean U2 = r18Var2.a().U2(true);
                            vn7 vn7Var4 = vn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (U2) {
                                vn7Var4.run();
                                m31.o(activity2, str2, false, null);
                                return;
                            }
                            el.l0(activity2, r18Var2.b, str2, true, new jx0((Object) r18Var2, str2, (Object) vn7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            r18 r18Var3 = this.b;
                            boolean U22 = r18Var3.a().U2(false);
                            vn7 vn7Var5 = vn7Var2;
                            String str3 = str;
                            if (U22) {
                                vn7Var5.run();
                                m31.p(str3);
                                return;
                            }
                            h8c h8cVar = r18Var3.b;
                            Activity activity3 = activity;
                            el.l0(activity3, h8cVar, str3, false, new o(r18Var3, str3, vn7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !W2) {
            L.b(2131231938, xo6.M0(2131747353, null), new Runnable(this) {
                public final r18 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            r18 r18Var2 = this.b;
                            boolean U2 = r18Var2.a().U2(true);
                            vn7 vn7Var4 = vn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (U2) {
                                vn7Var4.run();
                                m31.o(activity2, str2, false, null);
                                return;
                            }
                            el.l0(activity2, r18Var2.b, str2, true, new jx0((Object) r18Var2, str2, (Object) vn7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            r18 r18Var3 = this.b;
                            boolean U22 = r18Var3.a().U2(false);
                            vn7 vn7Var5 = vn7Var2;
                            String str3 = str;
                            if (U22) {
                                vn7Var5.run();
                                m31.p(str3);
                                return;
                            }
                            h8c h8cVar = r18Var3.b;
                            Activity activity3 = activity;
                            el.l0(activity3, h8cVar, str3, false, new o(r18Var3, str3, vn7Var5, activity3));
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
        L.b(2131232118, xo6.M0(i2, null), new fd1(this, startsWith, str, z5, (byte) 4), false);
        if (W2 && !z5 && !startsWith && !str.startsWith("tg:") && (c18Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232535, xo6.M0(2131742284, null), new m18(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof ntc) {
            String d = m31.d(((ntc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            vj6Var2 = vj6Var;
            r18Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            g76Var = L;
            qcaVar = e;
            r18Var.h(qcaVar, g76Var, vj6Var2, characterStyle3, spannableString2);
        }
        vj6Var2 = vj6Var;
        r18Var = this;
        characterStyle3 = characterStyle2;
        g76Var = L;
        qcaVar = e;
        spannableString2 = spannableString3;
        r18Var.h(qcaVar, g76Var, vj6Var2, characterStyle3, spannableString2);
    }

    public final void l(vj6 vj6Var, CharacterStyle characterStyle, String str) {
        xv1 d = d(vj6Var, characterStyle);
        c18 c18Var = this.a;
        j03 r = j03.r(c18Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(ao8.i(str, false));
        tg5 tg5Var = new tg5(this, vj6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User a2 = a().a2(Long.valueOf(tL_contact.user_id));
            if (a2 != null) {
                tg5Var.a(a2);
                return;
            } else {
                c18Var.getMessagesStorage().a.b(new vn7(this, tL_contact, tg5Var, (byte) 23));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c18Var.getCurrentAccount());
        TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
        tLMethod_contacts_resolvePhone.phone = ao8.i(str, false);
        d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolvePhone, new zi5(this, d, tg5Var, (byte) 27)), (byte) 5);
        d.d();
    }

    public final void m(vj6 vj6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        zoa zoaVar = new zoa(this, vj6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            xv1 d = d(vj6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new pp1(zArr, (byte) 7);
                d.d();
            }
            F.p0(new qp1(this, zArr, d, userArr, zoaVar, (byte) 8), str);
            return;
        }
        zoaVar.run();
    }
}
