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
public final class hv7 {
    public final su7 a;
    public final k0c b;
    public final rq6 c;
    public au1 d;

    public hv7(su7 su7Var, k0c k0cVar, rq6 rq6Var) {
        this.a = su7Var;
        this.b = k0cVar;
        this.c = rq6Var;
    }

    public final pk7 a() {
        return pk7.u1(this.a.getCurrentAccount());
    }

    public final void b(fc7 fc7Var, blc blcVar) {
        if (fc7Var != null) {
            TLRPC.Message message = fc7Var.k;
            if (message == null || !message.noforwards) {
                pk7 a = a();
                if (a.o2(a.M0(Long.valueOf(-fc7.E0(fc7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        blcVar.a();
        j41.b0(this.a).i(wi6.M0(2131743671, null)).j();
    }

    public final boolean c(fc7 fc7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((nu7) this.c.b).Y1(fc7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final au1 d(ud6 ud6Var, CharacterStyle characterStyle) {
        au1 au1Var = this.d;
        if (au1Var != null) {
            au1Var.a(true);
            this.d = null;
        }
        if (ud6Var == null || characterStyle == null) {
            return null;
        }
        au1 au1Var2 = new au1(ud6Var, characterStyle);
        this.d = au1Var2;
        return au1Var2;
    }

    public final g5a e(g16 g16Var) {
        g5a g5aVar = new g5a(this.a.getParentActivity(), this.b);
        g16Var.p = new in1(g5aVar, (byte) 0);
        return g5aVar;
    }

    public final void f(ud6 ud6Var, fc7 fc7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof blc) {
                    b(fc7Var, (blc) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof flc) {
                    TLRPC.User Z1 = a().Z1(Utilities.A(((flc) characterStyle).getURL()));
                    if (Z1 != null) {
                        a().L3(Z1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof ls4) {
                    ls4 ls4Var = (ls4) characterStyle;
                    j(ud6Var, fc7Var, arrayList, ls4Var, ls4Var.b);
                } else if (characterStyle instanceof clc) {
                    String url = ((clc) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(ud6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(ud6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(ud6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = s11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().K3(lowerCase, eVar, 0, d(ud6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, ud6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, ud6Var, false);
                            } else {
                                eVar.presentFragment(new rl5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(ud6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            s11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof elc) && !url2.startsWith("mailto:")) || bm.H3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!s11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, ud6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(ud6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, ud6 ud6Var, boolean z) {
        gzb gzbVar;
        su7 su7Var = this.a;
        boolean z2 = true;
        if (!z && !bm.H3(str)) {
            s11.s(su7Var.getParentActivity(), Uri.parse(str), true, true, d(ud6Var, characterStyle));
        } else {
            dk.o0(su7Var, str, true, true, true, (!(characterStyle instanceof elc) || (gzbVar = ((elc) characterStyle).a) == null || (gzbVar.a & 1024) == 0) ? false : false, d(ud6Var, characterStyle), null, this.b);
        }
    }

    public final void h(g5a g5aVar, g16 g16Var, ud6 ud6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        g5aVar.e(g16Var);
        int u0 = p0c.u0(p0c.X5, this.b);
        if (characterStyle != null && (layout = ud6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = ud6Var.getTotalPaddingLeft() - ud6Var.getScrollX();
                float totalPaddingTop = ud6Var.getTotalPaddingTop() - ud6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    kd6 kd6Var = new kd6(true);
                    kd6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, kd6Var);
                    RectF rectF2 = new RectF();
                    kd6Var.computeBounds(rectF2, true);
                    StaticLayout s5 = fc7.s5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = s5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < s5.getLineCount(); i++) {
                        width = Math.min(width, s5.getLineLeft(i));
                        f = Math.max(f, s5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = s5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(bm.M(5.0f)));
                ?? kd6Var2 = new kd6(true);
                kd6Var2.c = true;
                kd6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, kd6Var2);
                kd6Var2.a();
                RectF rectF3 = new RectF();
                kd6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bn.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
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
                    build = fc7.s5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(ud6Var.getLineSpacingExtra(), ud6Var.getLineSpacingMultiplier()).setIncludePad(ud6Var.getIncludeFontPadding()).setBreakStrategy(ud6Var.getBreakStrategy()).setHyphenationFrequency(ud6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                ud6Var.getLocationOnScreen(iArr);
                g5aVar.F = new e5a((kd6) kd6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((bm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                g5aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = bm.q;
                    if (rectF3.width() + f2 > point.x - bm.M(8.0f)) {
                        g5aVar.I -= (rectF3.width() + f2) - (point.x - bm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - bm.m) - bm.n) - bm.M(8.0f)) {
                        g5aVar.J -= (rectF3.height() + f3) - (((point.y - bm.m) - bm.n) - bm.M(8.0f));
                    }
                    if (rectF != null) {
                        g5aVar.K = rectF.width() / rectF3.width();
                        g5aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(g5aVar);
    }

    public final void i(ud6 ud6Var, CharacterStyle characterStyle, String str) {
        au1 d = d(ud6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLMethod_payments_getBankCardData tLMethod_payments_getBankCardData = new TLMethod_payments_getBankCardData();
        tLMethod_payments_getBankCardData.number = str;
        d.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_payments_getBankCardData, new po0(this, d, ud6Var, str, characterStyle, (byte) 11), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(ud6 ud6Var, fc7 fc7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && fc7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(fc7Var));
            }
            su7 su7Var = this.a;
            long e = znc.h(su7Var.getCurrentAccount()).e();
            String A = wi6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            g16 L = g16.L(su7Var, ud6Var);
            g5a e2 = e(L);
            L.b(2131232117, wi6.M0(2131745924, null), new ev7(this, e2, A, (byte) 3), false);
            L.b(2131232091, wi6.M0(2131745925, null), new gg7((Object) this, (Object) L, (Object) fc7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 23), false);
            L.b(2131232276, wi6.M0(2131745923, null), new rn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, ud6Var, characterStyle, spannableString);
        }
    }

    public final void k(ud6 ud6Var, fc7 fc7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        ki7 ki7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final ki7 ki7Var2;
        final Activity activity;
        su7 su7Var;
        int i;
        int i2;
        SpannableString spannableString;
        ud6 ud6Var2;
        hv7 hv7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        g16 g16Var;
        g5a g5aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        su7 su7Var2 = this.a;
        Activity parentActivity = su7Var2.getParentActivity();
        ki7 ki7Var3 = new ki7(this, fc7Var, characterStyle, (byte) 21);
        g16 L = g16.L(su7Var2, ud6Var);
        g5a e = e(L);
        boolean g = s11.g(Uri.parse(str), false, null);
        boolean U2 = a().U2(str);
        if (U2 && !g) {
            ki7Var = ki7Var3;
            z = true;
        } else {
            ki7Var = ki7Var3;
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
                i3 = 2131231937;
            } else {
                i3 = 2131232279;
            }
            if (z && !z2) {
                i4 = 2131747384;
            } else {
                i4 = 2131747410;
            }
            String M0 = wi6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            su7Var = su7Var2;
            i = 2131232279;
            tg7 tg7Var = new tg7(this, z, z4, ki7Var, parentActivity, str, fc7Var, characterStyle2, ud6Var, arrayList);
            z3 = z;
            z2 = z4;
            ki7Var2 = ki7Var;
            activity = parentActivity;
            L.b(i3, M0, tg7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            ki7Var2 = ki7Var;
            activity = parentActivity;
            su7Var = su7Var2;
            i = 2131232279;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, wi6.M0(2131747386, null), new Runnable(this) {
                public final hv7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            hv7 hv7Var2 = this.b;
                            boolean S2 = hv7Var2.a().S2(true);
                            ki7 ki7Var4 = ki7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (S2) {
                                ki7Var4.run();
                                s11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, hv7Var2.b, str2, true, new sv0((Object) hv7Var2, str2, (Object) ki7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            hv7 hv7Var3 = this.b;
                            boolean S22 = hv7Var3.a().S2(false);
                            ki7 ki7Var5 = ki7Var2;
                            String str3 = str;
                            if (S22) {
                                ki7Var5.run();
                                s11.p(str3);
                                return;
                            }
                            k0c k0cVar = hv7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, k0cVar, str3, false, new p(hv7Var3, str3, ki7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !U2) {
            L.b(2131231937, wi6.M0(2131747384, null), new Runnable(this) {
                public final hv7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            hv7 hv7Var2 = this.b;
                            boolean S2 = hv7Var2.a().S2(true);
                            ki7 ki7Var4 = ki7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (S2) {
                                ki7Var4.run();
                                s11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, hv7Var2.b, str2, true, new sv0((Object) hv7Var2, str2, (Object) ki7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            hv7 hv7Var3 = this.b;
                            boolean S22 = hv7Var3.a().S2(false);
                            ki7 ki7Var5 = ki7Var2;
                            String str3 = str;
                            if (S22) {
                                ki7Var5.run();
                                s11.p(str3);
                                return;
                            }
                            k0c k0cVar = hv7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, k0cVar, str3, false, new p(hv7Var3, str3, ki7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751719;
        } else if (startsWith) {
            i2 = 2131751717;
        } else {
            i2 = 2131751718;
        }
        boolean z5 = z2;
        L.b(2131232117, wi6.M0(i2, null), new mb1(this, startsWith, str, z5, (byte) 4), false);
        if (U2 && !z5 && !startsWith && !str.startsWith("tg:") && (su7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232534, wi6.M0(2131742315, null), new cv7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof elc) {
            String d = s11.d(((elc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            ud6Var2 = ud6Var;
            hv7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            g16Var = L;
            g5aVar = e;
            hv7Var.h(g5aVar, g16Var, ud6Var2, characterStyle3, spannableString2);
        }
        ud6Var2 = ud6Var;
        hv7Var = this;
        characterStyle3 = characterStyle2;
        g16Var = L;
        g5aVar = e;
        spannableString2 = spannableString3;
        hv7Var.h(g5aVar, g16Var, ud6Var2, characterStyle3, spannableString2);
    }

    public final void l(ud6 ud6Var, CharacterStyle characterStyle, String str) {
        au1 d = d(ud6Var, characterStyle);
        su7 su7Var = this.a;
        yx2 r = yx2.r(su7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(mh8.i(str, false));
        db5 db5Var = new db5(this, ud6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User Z1 = a().Z1(Long.valueOf(tL_contact.user_id));
            if (Z1 != null) {
                db5Var.a(Z1);
                return;
            } else {
                su7Var.getMessagesStorage().a.b(new ki7(this, tL_contact, db5Var, (byte) 22));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(su7Var.getCurrentAccount());
        TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
        tLMethod_contacts_resolvePhone.phone = mh8.i(str, false);
        d.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_contacts_resolvePhone, new jd5(this, d, db5Var, (byte) 27)), (byte) 5);
        d.d();
    }

    public final void m(ud6 ud6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        kha khaVar = new kha(this, ud6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            au1 d = d(ud6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new sn1(zArr, (byte) 7);
                d.d();
            }
            F.p0(new tn1(this, zArr, d, userArr, khaVar, (byte) 8), str);
            return;
        }
        khaVar.run();
    }
}
