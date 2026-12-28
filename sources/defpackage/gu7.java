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
public final class gu7 {
    public final st7 a;
    public final wie b;
    public final vl6 c;
    public bu1 d;

    public gu7(st7 st7Var, wie wieVar, vl6 vl6Var) {
        this.a = st7Var;
        this.b = wieVar;
        this.c = vl6Var;
    }

    public final gj7 a() {
        return gj7.w1(this.a.getCurrentAccount());
    }

    public final void b(xa7 xa7Var, g3f g3fVar) {
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message == null || !message.noforwards) {
                gj7 a = a();
                if (a.q2(a.O0(Long.valueOf(-xa7.E0(xa7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        g3fVar.a();
        u41.b0(this.a).i(ki6.M0(2131743643, null)).j();
    }

    public final boolean c(xa7 xa7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((nt7) this.c.b).Z1(xa7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final bu1 d(kd6 kd6Var, CharacterStyle characterStyle) {
        bu1 bu1Var = this.d;
        if (bu1Var != null) {
            bu1Var.a(true);
            this.d = null;
        }
        if (kd6Var == null || characterStyle == null) {
            return null;
        }
        bu1 bu1Var2 = new bu1(kd6Var, characterStyle);
        this.d = bu1Var2;
        return bu1Var2;
    }

    public final q2a e(g16 g16Var) {
        q2a q2aVar = new q2a(this.a.getParentActivity(), this.b);
        g16Var.p = new on1(q2aVar, (byte) 0);
        return q2aVar;
    }

    public final void f(kd6 kd6Var, xa7 xa7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof g3f) {
                    b(xa7Var, (g3f) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof k3f) {
                    qzc b2 = a().b2(Utilities.B(((k3f) characterStyle).getURL()));
                    if (b2 != null) {
                        a().P3(b2, null, eVar, 0);
                    }
                } else if (characterStyle instanceof gt4) {
                    gt4 gt4Var = (gt4) characterStyle;
                    j(kd6Var, xa7Var, arrayList, gt4Var, gt4Var.b);
                } else if (characterStyle instanceof h3f) {
                    String url = ((h3f) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(kd6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(kd6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(kd6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = e21.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().O3(lowerCase, eVar, 0, d(kd6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, kd6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, kd6Var, false);
                            } else {
                                eVar.presentFragment(new il5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(kd6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            e21.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof j3f) && !url2.startsWith("mailto:")) || nm.I3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!e21.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, kd6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(kd6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, kd6 kd6Var, boolean z) {
        she sheVar;
        st7 st7Var = this.a;
        boolean z2 = true;
        if (!z && !nm.I3(str)) {
            e21.s(st7Var.getParentActivity(), Uri.parse(str), true, true, d(kd6Var, characterStyle));
        } else {
            qk.o0(st7Var, str, true, true, true, (!(characterStyle instanceof j3f) || (sheVar = ((j3f) characterStyle).a) == null || (sheVar.a & 1024) == 0) ? false : false, d(kd6Var, characterStyle), null, this.b);
        }
    }

    public final void h(q2a q2aVar, g16 g16Var, kd6 kd6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        q2aVar.e(g16Var);
        int u0 = aje.u0(aje.X5, this.b);
        if (characterStyle != null && (layout = kd6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = kd6Var.getTotalPaddingLeft() - kd6Var.getScrollX();
                float totalPaddingTop = kd6Var.getTotalPaddingTop() - kd6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    ad6 ad6Var = new ad6(true);
                    ad6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, ad6Var);
                    RectF rectF2 = new RectF();
                    ad6Var.computeBounds(rectF2, true);
                    StaticLayout v5 = xa7.v5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = v5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < v5.getLineCount(); i++) {
                        width = Math.min(width, v5.getLineLeft(i));
                        f = Math.max(f, v5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = v5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(nm.M(5.0f)));
                ?? ad6Var2 = new ad6(true);
                ad6Var2.c = true;
                ad6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, ad6Var2);
                ad6Var2.a();
                RectF rectF3 = new RectF();
                ad6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nn.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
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
                    build = xa7.v5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(kd6Var.getLineSpacingExtra(), kd6Var.getLineSpacingMultiplier()).setIncludePad(kd6Var.getIncludeFontPadding()).setBreakStrategy(kd6Var.getBreakStrategy()).setHyphenationFrequency(kd6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                kd6Var.getLocationOnScreen(iArr);
                q2aVar.I = new o2a((ad6) ad6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((nm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                q2aVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = nm.q;
                    if (rectF3.width() + f2 > point.x - nm.M(8.0f)) {
                        q2aVar.L -= (rectF3.width() + f2) - (point.x - nm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - nm.m) - nm.n) - nm.M(8.0f)) {
                        q2aVar.M -= (rectF3.height() + f3) - (((point.y - nm.m) - nm.n) - nm.M(8.0f));
                    }
                    if (rectF != null) {
                        q2aVar.N = rectF.width() / rectF3.width();
                        q2aVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(q2aVar);
    }

    public final void i(kd6 kd6Var, CharacterStyle characterStyle, String str) {
        bu1 d = d(kd6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.number = str;
        d.b = new fv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new hp0(this, d, kd6Var, str, characterStyle, (byte) 11), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(kd6 kd6Var, xa7 xa7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && xa7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(xa7Var));
            }
            st7 st7Var = this.a;
            long e = b6f.h(st7Var.getCurrentAccount()).e();
            String A = ki6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            g16 L = g16.L(st7Var, kd6Var);
            q2a e2 = e(L);
            L.b(2131232118, ki6.M0(2131745896, null), new du7(this, e2, A, (byte) 3), false);
            L.b(2131232092, ki6.M0(2131745897, null), new jf7((Object) this, (Object) L, (Object) xa7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 25), false);
            L.b(2131232277, ki6.M0(2131745895, null), new xn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, kd6Var, characterStyle, spannableString);
        }
    }

    public final void k(kd6 kd6Var, xa7 xa7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        jg7 jg7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final jg7 jg7Var2;
        final Activity activity;
        st7 st7Var;
        int i;
        int i2;
        boolean z4;
        SpannableString spannableString;
        kd6 kd6Var2;
        gu7 gu7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        g16 g16Var;
        q2a q2aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        st7 st7Var2 = this.a;
        Activity parentActivity = st7Var2.getParentActivity();
        jg7 jg7Var3 = new jg7(this, xa7Var, characterStyle, (byte) 23);
        g16 L = g16.L(st7Var2, kd6Var);
        q2a e = e(L);
        boolean g = e21.g(Uri.parse(str), false, null);
        boolean X2 = a().X2(str);
        if (X2 && !g) {
            jg7Var = jg7Var3;
            z = true;
        } else {
            jg7Var = jg7Var3;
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
            String M0 = ki6.M0(i4, null);
            boolean z5 = z2;
            characterStyle2 = characterStyle;
            st7Var = st7Var2;
            i = 2131232280;
            ve7 ve7Var = new ve7(this, z, z5, jg7Var, parentActivity, str, xa7Var, characterStyle2, kd6Var, arrayList);
            z3 = z;
            z2 = z5;
            jg7Var2 = jg7Var;
            activity = parentActivity;
            L.b(i3, M0, ve7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            jg7Var2 = jg7Var;
            activity = parentActivity;
            st7Var = st7Var2;
            i = 2131232280;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, ki6.M0(2131747358, null), new Runnable(this) {
                public final gu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            gu7 gu7Var2 = this.b;
                            boolean V2 = gu7Var2.a().V2(true);
                            jg7 jg7Var4 = jg7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (V2) {
                                jg7Var4.run();
                                e21.o(activity2, str2, false, null);
                                return;
                            }
                            qk.l0(activity2, gu7Var2.b, str2, true, new ew0((Object) gu7Var2, str2, (Object) jg7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            gu7 gu7Var3 = this.b;
                            boolean V22 = gu7Var3.a().V2(false);
                            jg7 jg7Var5 = jg7Var2;
                            String str3 = str;
                            if (V22) {
                                jg7Var5.run();
                                e21.p(str3);
                                return;
                            }
                            wie wieVar = gu7Var3.b;
                            Activity activity3 = activity;
                            qk.l0(activity3, wieVar, str3, false, new p(gu7Var3, str3, jg7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !X2) {
            L.b(2131231938, ki6.M0(2131747356, null), new Runnable(this) {
                public final gu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            gu7 gu7Var2 = this.b;
                            boolean V2 = gu7Var2.a().V2(true);
                            jg7 jg7Var4 = jg7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (V2) {
                                jg7Var4.run();
                                e21.o(activity2, str2, false, null);
                                return;
                            }
                            qk.l0(activity2, gu7Var2.b, str2, true, new ew0((Object) gu7Var2, str2, (Object) jg7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            gu7 gu7Var3 = this.b;
                            boolean V22 = gu7Var3.a().V2(false);
                            jg7 jg7Var5 = jg7Var2;
                            String str3 = str;
                            if (V22) {
                                jg7Var5.run();
                                e21.p(str3);
                                return;
                            }
                            wie wieVar = gu7Var3.b;
                            Activity activity3 = activity;
                            qk.l0(activity3, wieVar, str3, false, new p(gu7Var3, str3, jg7Var5, activity3));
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
        boolean z6 = z2;
        L.b(2131232118, ki6.M0(i2, null), new rb1(this, startsWith, str, z6, (byte) 4), false);
        if (X2 && !z6 && !startsWith && !str.startsWith("tg:") && (st7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            z4 = true;
            L.b(2131232535, ki6.M0(2131742287, null), new bu7(this, str, (byte) 1), false);
        } else {
            z4 = true;
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof j3f) {
            String d = e21.d(((j3f) characterStyle2).getURL(), z4);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            kd6Var2 = kd6Var;
            gu7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            g16Var = L;
            q2aVar = e;
            gu7Var.h(q2aVar, g16Var, kd6Var2, characterStyle3, spannableString2);
        }
        kd6Var2 = kd6Var;
        gu7Var = this;
        characterStyle3 = characterStyle2;
        g16Var = L;
        q2aVar = e;
        spannableString2 = spannableString3;
        gu7Var.h(q2aVar, g16Var, kd6Var2, characterStyle3, spannableString2);
    }

    public final void l(kd6 kd6Var, CharacterStyle characterStyle, String str) {
        bu1 d = d(kd6Var, characterStyle);
        st7 st7Var = this.a;
        hx2 r = hx2.r(st7Var.getCurrentAccount());
        rxb rxbVar = (rxb) r.o0.get(sf8.i(str, false));
        gc5 gc5Var = new gc5(this, kd6Var, str, rxbVar, r, characterStyle, (byte) 4);
        if (rxbVar != null) {
            qzc b2 = a().b2(Long.valueOf(rxbVar.user_id));
            if (b2 != null) {
                gc5Var.a(b2);
                return;
            } else {
                st7Var.getMessagesStorage().a.b(new jg7(this, rxbVar, gc5Var, (byte) 22));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(st7Var.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.phone = sf8.i(str, false);
        d.b = new fv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new me5(this, d, gc5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(kd6 kd6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        qzc[] qzcVarArr = new qzc[1];
        qea qeaVar = new qea(this, kd6Var, isValidAddress, str, qzcVarArr, characterStyle);
        if (isValidAddress) {
            bu1 d = d(kd6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new yn1(zArr, (byte) 7);
                d.d();
            }
            F.q0(new zn1(this, zArr, d, qzcVarArr, qeaVar, (byte) 8), str);
            return;
        }
        qeaVar.run();
    }
}
