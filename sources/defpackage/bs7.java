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
public final class bs7 {
    public final lr7 a;
    public final hvb b;
    public final mq6 c;
    public cu1 d;

    public bs7(lr7 lr7Var, hvb hvbVar, mq6 mq6Var) {
        this.a = lr7Var;
        this.b = hvbVar;
        this.c = mq6Var;
    }

    public final kh7 a() {
        return kh7.s1(this.a.getCurrentAccount());
    }

    public final void b(e97 e97Var, ufc ufcVar) {
        if (e97Var != null) {
            TLRPC.Message message = e97Var.k;
            if (message == null || !message.noforwards) {
                kh7 a = a();
                if (a.m2(a.M0(Long.valueOf(-e97.B0(e97Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        ufcVar.a();
        c41.b0(this.a).i(ag6.M0(2131743788, null)).j();
    }

    public final boolean c(e97 e97Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((gr7) this.c.b).W1(e97Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final cu1 d(ya6 ya6Var, CharacterStyle characterStyle) {
        cu1 cu1Var = this.d;
        if (cu1Var != null) {
            cu1Var.a(true);
            this.d = null;
        }
        if (ya6Var == null || characterStyle == null) {
            return null;
        }
        cu1 cu1Var2 = new cu1(ya6Var, characterStyle);
        this.d = cu1Var2;
        return cu1Var2;
    }

    public final d1a e(ny5 ny5Var) {
        d1a d1aVar = new d1a(this.a.getParentActivity(), this.b);
        ny5Var.p = new en1(d1aVar, (byte) 0);
        return d1aVar;
    }

    public final void f(ya6 ya6Var, e97 e97Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof ufc) {
                    b(e97Var, (ufc) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof yfc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((yfc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof pr4) {
                    pr4 pr4Var = (pr4) characterStyle;
                    j(ya6Var, e97Var, arrayList, pr4Var, pr4Var.b);
                } else if (characterStyle instanceof vfc) {
                    String url = ((vfc) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(ya6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(ya6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(ya6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = l11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(ya6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, ya6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, ya6Var, false);
                            } else {
                                eVar.presentFragment(new xi5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(ya6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            l11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof xfc) && !url2.startsWith("mailto:")) || pl.F3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!l11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, ya6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(ya6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, ya6 ya6Var, boolean z) {
        cub cubVar;
        lr7 lr7Var = this.a;
        boolean z2 = true;
        if (!z && !pl.F3(str)) {
            l11.s(lr7Var.getParentActivity(), Uri.parse(str), true, true, d(ya6Var, characterStyle));
        } else {
            rj.o0(lr7Var, str, true, true, true, (!(characterStyle instanceof xfc) || (cubVar = ((xfc) characterStyle).a) == null || (cubVar.a & 1024) == 0) ? false : false, d(ya6Var, characterStyle), null, this.b);
        }
    }

    public final void h(d1a d1aVar, ny5 ny5Var, ya6 ya6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        d1aVar.e(ny5Var);
        int v0 = lvb.v0(lvb.d6, this.b);
        if (characterStyle != null && (layout = ya6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = ya6Var.getTotalPaddingLeft() - ya6Var.getScrollX();
                float totalPaddingTop = ya6Var.getTotalPaddingTop() - ya6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    oa6 oa6Var = new oa6(true);
                    oa6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, oa6Var);
                    RectF rectF2 = new RectF();
                    oa6Var.computeBounds(rectF2, true);
                    StaticLayout h5 = e97.h5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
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
                ?? oa6Var2 = new oa6(true);
                oa6Var2.c = true;
                oa6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, oa6Var2);
                oa6Var2.a();
                RectF rectF3 = new RectF();
                oa6Var2.computeBounds(rectF3, true);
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
                    build = e97.h5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(ya6Var.getLineSpacingExtra(), ya6Var.getLineSpacingMultiplier()).setIncludePad(ya6Var.getIncludeFontPadding()).setBreakStrategy(ya6Var.getBreakStrategy()).setHyphenationFrequency(ya6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                ya6Var.getLocationOnScreen(iArr);
                d1aVar.F = new b1a((oa6) oa6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((pl.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                d1aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = pl.q;
                    if (rectF3.width() + f2 > point.x - pl.M(8.0f)) {
                        d1aVar.I -= (rectF3.width() + f2) - (point.x - pl.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - pl.m) - pl.n) - pl.M(8.0f)) {
                        d1aVar.J -= (rectF3.height() + f3) - (((point.y - pl.m) - pl.n) - pl.M(8.0f));
                    }
                    if (rectF != null) {
                        d1aVar.K = rectF.width() / rectF3.width();
                        d1aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(d1aVar);
    }

    public final void i(ya6 ya6Var, CharacterStyle characterStyle, String str) {
        cu1 d = d(ya6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new go0(this, d, ya6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(ya6 ya6Var, e97 e97Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && e97Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(e97Var));
            }
            lr7 lr7Var = this.a;
            long e = nic.h(lr7Var.getCurrentAccount()).e();
            String A = ag6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            ny5 L = ny5.L(lr7Var, ya6Var);
            d1a e2 = e(L);
            L.b(2131232111, ag6.M0(2131746006, null), new yr7(this, e2, A, (byte) 3), false);
            L.b(2131232085, ag6.M0(2131746007, null), new nd7((Object) this, (Object) L, (Object) e97Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232270, ag6.M0(2131746005, null), new on1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, ya6Var, characterStyle, spannableString);
        }
    }

    public final void k(ya6 ya6Var, e97 e97Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        wh7 wh7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final wh7 wh7Var2;
        final Activity activity;
        lr7 lr7Var;
        int i;
        int i2;
        SpannableString spannableString;
        ya6 ya6Var2;
        bs7 bs7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        ny5 ny5Var;
        d1a d1aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        lr7 lr7Var2 = this.a;
        Activity parentActivity = lr7Var2.getParentActivity();
        wh7 wh7Var3 = new wh7(this, e97Var, characterStyle, (byte) 16);
        ny5 L = ny5.L(lr7Var2, ya6Var);
        d1a e = e(L);
        boolean g = l11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            wh7Var = wh7Var3;
            z = true;
        } else {
            wh7Var = wh7Var3;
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
                i4 = 2131747465;
            } else {
                i4 = 2131747491;
            }
            String M0 = ag6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            lr7Var = lr7Var2;
            i = 2131232273;
            qd7 qd7Var = new qd7(this, z, z4, wh7Var, parentActivity, str, e97Var, characterStyle2, ya6Var, arrayList);
            z3 = z;
            z2 = z4;
            wh7Var2 = wh7Var;
            activity = parentActivity;
            L.b(i3, M0, qd7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            wh7Var2 = wh7Var;
            activity = parentActivity;
            lr7Var = lr7Var2;
            i = 2131232273;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, ag6.M0(2131747467, null), new Runnable(this) {
                public final bs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            bs7 bs7Var2 = this.b;
                            boolean R2 = bs7Var2.a().R2(true);
                            wh7 wh7Var4 = wh7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                wh7Var4.run();
                                l11.o(activity2, str2, false, null);
                                return;
                            }
                            rj.l0(activity2, bs7Var2.b, str2, true, new mv0((Object) bs7Var2, str2, (Object) wh7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            bs7 bs7Var3 = this.b;
                            boolean R22 = bs7Var3.a().R2(false);
                            wh7 wh7Var5 = wh7Var2;
                            String str3 = str;
                            if (R22) {
                                wh7Var5.run();
                                l11.p(str3);
                                return;
                            }
                            hvb hvbVar = bs7Var3.b;
                            Activity activity3 = activity;
                            rj.l0(activity3, hvbVar, str3, false, new p(bs7Var3, str3, wh7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231932, ag6.M0(2131747465, null), new Runnable(this) {
                public final bs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            bs7 bs7Var2 = this.b;
                            boolean R2 = bs7Var2.a().R2(true);
                            wh7 wh7Var4 = wh7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                wh7Var4.run();
                                l11.o(activity2, str2, false, null);
                                return;
                            }
                            rj.l0(activity2, bs7Var2.b, str2, true, new mv0((Object) bs7Var2, str2, (Object) wh7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            bs7 bs7Var3 = this.b;
                            boolean R22 = bs7Var3.a().R2(false);
                            wh7 wh7Var5 = wh7Var2;
                            String str3 = str;
                            if (R22) {
                                wh7Var5.run();
                                l11.p(str3);
                                return;
                            }
                            hvb hvbVar = bs7Var3.b;
                            Activity activity3 = activity;
                            rj.l0(activity3, hvbVar, str3, false, new p(bs7Var3, str3, wh7Var5, activity3));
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
        L.b(2131232111, ag6.M0(i2, null), new cb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (lr7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232528, ag6.M0(2131742440, null), new wr7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof xfc) {
            String d = l11.d(((xfc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            ya6Var2 = ya6Var;
            bs7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            ny5Var = L;
            d1aVar = e;
            bs7Var.h(d1aVar, ny5Var, ya6Var2, characterStyle3, spannableString2);
        }
        ya6Var2 = ya6Var;
        bs7Var = this;
        characterStyle3 = characterStyle2;
        ny5Var = L;
        d1aVar = e;
        spannableString2 = spannableString3;
        bs7Var.h(d1aVar, ny5Var, ya6Var2, characterStyle3, spannableString2);
    }

    public final void l(ya6 ya6Var, CharacterStyle characterStyle, String str) {
        cu1 d = d(ya6Var, characterStyle);
        lr7 lr7Var = this.a;
        ix2 r = ix2.r(lr7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(nd8.i(str, false));
        p85 p85Var = new p85(this, ya6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                p85Var.a(X1);
                return;
            } else {
                lr7Var.getMessagesStorage().a.b(new wh7(this, tL_contact, p85Var, (byte) 17));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(lr7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = nd8.i(str, false);
        d.b = new wu2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new oa5(this, d, p85Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(ya6 ya6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        rda rdaVar = new rda(this, ya6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            cu1 d = d(ya6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new pn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new qn1(this, zArr, d, userArr, rdaVar, (byte) 8), str);
            return;
        }
        rdaVar.run();
    }
}
