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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class gr7 {
    public final xq7 a;
    public final stb b;
    public final bq6 c;
    public du1 d;

    public gr7(xq7 xq7Var, stb stbVar, bq6 bq6Var) {
        this.a = xq7Var;
        this.b = stbVar;
        this.c = bq6Var;
    }

    public final ah7 a() {
        return ah7.s1(this.a.getCurrentAccount());
    }

    public final void b(u87 u87Var, fec fecVar) {
        if (u87Var != null) {
            TLRPC.Message message = u87Var.k;
            if (message == null || !message.noforwards) {
                ah7 a = a();
                if (a.m2(a.M0(Long.valueOf(-u87.B0(u87Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        fecVar.a();
        c41.b0(this.a).i(qf6.M0(2131743831, null)).j();
    }

    public final boolean c(u87 u87Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((tq7) this.c.b).U1(u87Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final du1 d(oa6 oa6Var, CharacterStyle characterStyle) {
        du1 du1Var = this.d;
        if (du1Var != null) {
            du1Var.a(true);
            this.d = null;
        }
        if (oa6Var == null || characterStyle == null) {
            return null;
        }
        du1 du1Var2 = new du1(oa6Var, characterStyle);
        this.d = du1Var2;
        return du1Var2;
    }

    public final wz9 e(dy5 dy5Var) {
        wz9 wz9Var = new wz9(this.a.getParentActivity(), this.b);
        dy5Var.p = new fn1(wz9Var, (byte) 0);
        return wz9Var;
    }

    public final void f(oa6 oa6Var, u87 u87Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof fec) {
                    b(u87Var, (fec) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof jec) {
                    TLRPC.User X1 = a().X1(Utilities.A(((jec) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof hr4) {
                    hr4 hr4Var = (hr4) characterStyle;
                    j(oa6Var, u87Var, arrayList, hr4Var, hr4Var.b);
                } else if (characterStyle instanceof gec) {
                    String url = ((gec) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(oa6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(oa6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(oa6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = l11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(oa6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, oa6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, oa6Var, false);
                            } else {
                                eVar.presentFragment(new pi5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(oa6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            l11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof iec) && !url2.startsWith("mailto:")) || pl.F3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!l11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, oa6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(oa6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, oa6 oa6Var, boolean z) {
        psb psbVar;
        xq7 xq7Var = this.a;
        boolean z2 = true;
        if (!z && !pl.F3(str)) {
            l11.s(xq7Var.getParentActivity(), Uri.parse(str), true, true, d(oa6Var, characterStyle));
        } else {
            rj.o0(xq7Var, str, true, true, true, (!(characterStyle instanceof iec) || (psbVar = ((iec) characterStyle).a) == null || (psbVar.a & 1024) == 0) ? false : false, d(oa6Var, characterStyle), null, this.b);
        }
    }

    public final void h(wz9 wz9Var, dy5 dy5Var, oa6 oa6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        wz9Var.e(dy5Var);
        int v0 = wtb.v0(wtb.d6, this.b);
        if (characterStyle != null && (layout = oa6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = oa6Var.getTotalPaddingLeft() - oa6Var.getScrollX();
                float totalPaddingTop = oa6Var.getTotalPaddingTop() - oa6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    ea6 ea6Var = new ea6(true);
                    ea6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, ea6Var);
                    RectF rectF2 = new RectF();
                    ea6Var.computeBounds(rectF2, true);
                    StaticLayout h5 = u87.h5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = h5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < h5.getLineCount(); i++) {
                        width = Math.min(width, h5.getLineLeft(i));
                        f = Math.max(f, h5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = h5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(v0);
                paint.setPathEffect(new CornerPathEffect(pl.M(5.0f)));
                ?? ea6Var2 = new ea6(true);
                ea6Var2.c = true;
                ea6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, ea6Var2);
                ea6Var2.a();
                RectF rectF3 = new RectF();
                ea6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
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
                    build = u87.h5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(oa6Var.getLineSpacingExtra(), oa6Var.getLineSpacingMultiplier()).setIncludePad(oa6Var.getIncludeFontPadding()).setBreakStrategy(oa6Var.getBreakStrategy()).setHyphenationFrequency(oa6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                oa6Var.getLocationOnScreen(iArr);
                wz9Var.F = new uz9((ea6) ea6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((pl.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                wz9Var.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = pl.q;
                    if (rectF3.width() + f2 > point.x - pl.M(8.0f)) {
                        wz9Var.I -= (rectF3.width() + f2) - (point.x - pl.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - pl.m) - pl.n) - pl.M(8.0f)) {
                        wz9Var.J -= (rectF3.height() + f3) - (((point.y - pl.m) - pl.n) - pl.M(8.0f));
                    }
                    if (rectF != null) {
                        wz9Var.K = rectF.width() / rectF3.width();
                        wz9Var.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(wz9Var);
    }

    public final void i(oa6 oa6Var, CharacterStyle characterStyle, String str) {
        du1 d = d(oa6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new xu2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new go0(this, d, oa6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(oa6 oa6Var, u87 u87Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && u87Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(u87Var));
            }
            xq7 xq7Var = this.a;
            long e = ygc.h(xq7Var.getCurrentAccount()).e();
            String A = qf6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            dy5 L = dy5.L(xq7Var, oa6Var);
            wz9 e2 = e(L);
            L.b(2131232111, qf6.M0(2131746046, null), new dr7(this, e2, A, (byte) 3), false);
            L.b(2131232085, qf6.M0(2131746047, null), new yc7((Object) this, (Object) L, (Object) u87Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232270, qf6.M0(2131746045, null), new pn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, oa6Var, characterStyle, spannableString);
        }
    }

    public final void k(oa6 oa6Var, u87 u87Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        vh7 vh7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final vh7 vh7Var2;
        final Activity activity;
        xq7 xq7Var;
        int i;
        int i2;
        SpannableString spannableString;
        oa6 oa6Var2;
        gr7 gr7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        dy5 dy5Var;
        wz9 wz9Var;
        SpannableString spannableString3;
        int i3;
        int i4;
        xq7 xq7Var2 = this.a;
        Activity parentActivity = xq7Var2.getParentActivity();
        vh7 vh7Var3 = new vh7(this, u87Var, characterStyle, (byte) 15);
        dy5 L = dy5.L(xq7Var2, oa6Var);
        wz9 e = e(L);
        boolean g = l11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            vh7Var = vh7Var3;
            z = true;
        } else {
            vh7Var = vh7Var3;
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
                i3 = 2131231932;
            } else {
                i3 = 2131232273;
            }
            if (z && !z2) {
                i4 = 2131747505;
            } else {
                i4 = 2131747531;
            }
            String M0 = qf6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            xq7Var = xq7Var2;
            i = 2131232273;
            ad7 ad7Var = new ad7(this, z, z4, vh7Var, parentActivity, str, u87Var, characterStyle2, oa6Var, arrayList);
            z3 = z;
            z2 = z4;
            vh7Var2 = vh7Var;
            activity = parentActivity;
            L.b(i3, M0, ad7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            vh7Var2 = vh7Var;
            activity = parentActivity;
            xq7Var = xq7Var2;
            i = 2131232273;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, qf6.M0(2131747507, null), new Runnable(this) {
                public final gr7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            gr7 gr7Var2 = this.b;
                            boolean R2 = gr7Var2.a().R2(true);
                            vh7 vh7Var4 = vh7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                vh7Var4.run();
                                l11.o(activity2, str2, false, null);
                                return;
                            }
                            rj.l0(activity2, gr7Var2.b, str2, true, new mv0((Object) gr7Var2, str2, (Object) vh7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            gr7 gr7Var3 = this.b;
                            boolean R22 = gr7Var3.a().R2(false);
                            vh7 vh7Var5 = vh7Var2;
                            String str3 = str;
                            if (R22) {
                                vh7Var5.run();
                                l11.p(str3);
                                return;
                            }
                            stb stbVar = gr7Var3.b;
                            Activity activity3 = activity;
                            rj.l0(activity3, stbVar, str3, false, new p(gr7Var3, str3, vh7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231932, qf6.M0(2131747505, null), new Runnable(this) {
                public final gr7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            gr7 gr7Var2 = this.b;
                            boolean R2 = gr7Var2.a().R2(true);
                            vh7 vh7Var4 = vh7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                vh7Var4.run();
                                l11.o(activity2, str2, false, null);
                                return;
                            }
                            rj.l0(activity2, gr7Var2.b, str2, true, new mv0((Object) gr7Var2, str2, (Object) vh7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            gr7 gr7Var3 = this.b;
                            boolean R22 = gr7Var3.a().R2(false);
                            vh7 vh7Var5 = vh7Var2;
                            String str3 = str;
                            if (R22) {
                                vh7Var5.run();
                                l11.p(str3);
                                return;
                            }
                            stb stbVar = gr7Var3.b;
                            Activity activity3 = activity;
                            rj.l0(activity3, stbVar, str3, false, new p(gr7Var3, str3, vh7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751720;
        } else if (startsWith) {
            i2 = 2131751718;
        } else {
            i2 = 2131751719;
        }
        boolean z5 = z2;
        L.b(2131232111, qf6.M0(i2, null), new cb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (xq7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232524, qf6.M0(2131742483, null), new br7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof iec) {
            String d = l11.d(((iec) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            oa6Var2 = oa6Var;
            gr7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            dy5Var = L;
            wz9Var = e;
            gr7Var.h(wz9Var, dy5Var, oa6Var2, characterStyle3, spannableString2);
        }
        oa6Var2 = oa6Var;
        gr7Var = this;
        characterStyle3 = characterStyle2;
        dy5Var = L;
        wz9Var = e;
        spannableString2 = spannableString3;
        gr7Var.h(wz9Var, dy5Var, oa6Var2, characterStyle3, spannableString2);
    }

    public final void l(oa6 oa6Var, CharacterStyle characterStyle, String str) {
        du1 d = d(oa6Var, characterStyle);
        xq7 xq7Var = this.a;
        jx2 r = jx2.r(xq7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(fc8.i(str, false));
        h85 h85Var = new h85(this, oa6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                h85Var.a(X1);
                return;
            } else {
                xq7Var.getMessagesStorage().a.b(new vh7(this, tL_contact, h85Var, (byte) 16));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xq7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = fc8.i(str, false);
        d.b = new xu2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new ga5(this, d, h85Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(oa6 oa6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        jca jcaVar = new jca(this, oa6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            du1 d = d(oa6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new qn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new rn1(this, zArr, d, userArr, jcaVar, (byte) 8), str);
            return;
        }
        jcaVar.run();
    }
}
