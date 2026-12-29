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
public class ov7 {
    public final e a;
    public final ule b;
    public final nv7 c;
    public ev d;

    public ov7(e eVar, ule uleVar, nv7 nv7Var) {
        this.a = eVar;
        this.b = uleVar;
        this.c = nv7Var;
    }

    public FrameLayout b() {
        return null;
    }

    public final v41 c() {
        FrameLayout b = b();
        if (b != null) {
            return new v41(b, this.b);
        }
        return v41.b0(this.a);
    }

    public final mk7 d() {
        return mk7.w1(this.a.getCurrentAccount());
    }

    public final void e(dc7 dc7Var, y6f y6fVar) {
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message == null || !message.noforwards) {
                mk7 d = d();
                if (d.q2(d.O0(Long.valueOf(-dc7.E0(dc7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        y6fVar.a();
        c().i(fj6.M0(2131743609, null)).j();
    }

    public final boolean f(dc7 dc7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (this.c.l(dc7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final ev g(od6 od6Var, CharacterStyle characterStyle) {
        ev evVar = this.d;
        if (evVar != null) {
            evVar.a(true);
            this.d = null;
        }
        if (od6Var == null || characterStyle == null) {
            return null;
        }
        ev evVar2 = new ev(this, od6Var, characterStyle, (byte) 2);
        this.d = evVar2;
        return evVar2;
    }

    public final l4a h(h16 h16Var) {
        l4a l4aVar = new l4a(this.a.getContext(), this.b);
        h16Var.p = new pn1(l4aVar, (byte) 0);
        return l4aVar;
    }

    public final void i(od6 od6Var, dc7 dc7Var, ArrayList arrayList, CharacterStyle characterStyle) {
        String url;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof y6f) {
                    e(dc7Var, (y6f) characterStyle);
                } else if (characterStyle instanceof c7f) {
                    if (!f(dc7Var, characterStyle)) {
                        j(od6Var, dc7Var, arrayList, characterStyle, true);
                    }
                } else if (characterStyle instanceof ht4) {
                    ht4 ht4Var = (ht4) characterStyle;
                    p(od6Var, dc7Var, arrayList, ht4Var, ht4Var.b);
                } else if (characterStyle instanceof z6f) {
                    String url2 = ((z6f) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            s(od6Var, characterStyle, url2.substring(4));
                        } else if (url2.startsWith("tonaddress:")) {
                            t(od6Var, characterStyle, url2.substring(11));
                        } else if (url2.startsWith("card:")) {
                            o(od6Var, characterStyle, url2.substring(5));
                        } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                            if (url2.startsWith("@")) {
                                String substring = url2.substring(1);
                                ev g = g(od6Var, characterStyle);
                                TLObject g2 = d().g2(substring);
                                ao1 ao1Var = new ao1(this, g, od6Var, substring, characterStyle, (byte) 8);
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(eVar.getCurrentAccount());
                                ?? tLMethod = new TLMethod();
                                tLMethod.username = substring;
                                g.b = new gv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new ip0(this, g2, ao1Var, substring, connectionsManager, g, (byte) 4)), (byte) 4);
                                g.d();
                                return;
                            }
                            q(od6Var, dc7Var, arrayList, characterStyle, url2);
                        }
                    }
                } else if ((characterStyle instanceof URLSpan) && (url = ((URLSpan) characterStyle).getURL()) != null) {
                    if (url.startsWith("tel:")) {
                        s(od6Var, characterStyle, url.substring(4));
                    } else {
                        q(od6Var, dc7Var, arrayList, characterStyle, url);
                    }
                }
            }
        }
    }

    public final void j(od6 od6Var, dc7 dc7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof y6f) {
                    e(dc7Var, (y6f) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof c7f) {
                    k2d b2 = d().b2(Utilities.B(((c7f) characterStyle).getURL()));
                    if (b2 != null) {
                        a();
                        d().N3(b2, null, eVar, 0);
                    }
                } else if (characterStyle instanceof ht4) {
                    ht4 ht4Var = (ht4) characterStyle;
                    p(od6Var, dc7Var, arrayList, ht4Var, ht4Var.b);
                } else if (characterStyle instanceof z6f) {
                    String url = ((z6f) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            s(od6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            t(od6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            o(od6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = f21.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a();
                                    d().M3(lowerCase, eVar, 0, g(od6Var, characterStyle));
                                    return;
                                }
                                l(url, characterStyle, od6Var, false);
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                l(url, characterStyle, od6Var, false);
                            } else {
                                k(new kl5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            s(od6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            a();
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            f21.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof b7f) && !url2.startsWith("mailto:")) || nm.I3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!f21.A(url2)) {
                                z3 = z2;
                            }
                            l(url2, characterStyle, od6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(od6Var);
                }
            }
        }
    }

    public final void k(e eVar) {
        a();
        this.a.presentFragment(eVar);
    }

    public final void l(String str, CharacterStyle characterStyle, od6 od6Var, boolean z) {
        oke okeVar;
        a();
        boolean z2 = true;
        if (!z && !nm.I3(str)) {
            f21.s(this.a.getParentActivity(), Uri.parse(str), true, true, g(od6Var, characterStyle));
        } else {
            qk.o0(this.a, str, true, true, true, (!(characterStyle instanceof b7f) || (okeVar = ((b7f) characterStyle).a) == null || (okeVar.a & 1024) == 0) ? false : false, g(od6Var, characterStyle), null, this.b);
        }
    }

    public int m() {
        return yle.u0(yle.X5, this.b);
    }

    public final void n(l4a l4aVar, h16 h16Var, od6 od6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        CharacterStyle u = u(od6Var, characterStyle);
        if (u == null) {
            return;
        }
        l4aVar.e(h16Var);
        int m = m();
        if (od6Var != null && (layout = od6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(u);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(u);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = od6Var.getTotalPaddingLeft() - od6Var.getScrollX();
                float totalPaddingTop = od6Var.getTotalPaddingTop() - od6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    ed6 ed6Var = new ed6(true);
                    ed6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, ed6Var);
                    RectF rectF2 = new RectF();
                    ed6Var.computeBounds(rectF2, true);
                    StaticLayout w5 = dc7.w5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = w5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < w5.getLineCount(); i++) {
                        width = Math.min(width, w5.getLineLeft(i));
                        f = Math.max(f, w5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = w5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(m);
                paint.setPathEffect(new CornerPathEffect(nm.M(5.0f)));
                ?? ed6Var2 = new ed6(true);
                ed6Var2.c = true;
                ed6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, ed6Var2);
                ed6Var2.a();
                RectF rectF3 = new RectF();
                ed6Var2.computeBounds(rectF3, true);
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
                    build = dc7.w5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(od6Var.getLineSpacingExtra(), od6Var.getLineSpacingMultiplier()).setIncludePad(od6Var.getIncludeFontPadding()).setBreakStrategy(od6Var.getBreakStrategy()).setHyphenationFrequency(od6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                od6Var.getLocationOnScreen(iArr);
                l4aVar.I = new j4a((ed6) ed6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((nm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                l4aVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = nm.q;
                    if (rectF3.width() + f2 > point.x - nm.M(8.0f)) {
                        l4aVar.L -= (rectF3.width() + f2) - (point.x - nm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - nm.m) - nm.n) - nm.M(8.0f)) {
                        l4aVar.M -= (rectF3.height() + f3) - (((point.y - nm.m) - nm.n) - nm.M(8.0f));
                    }
                    if (rectF != null) {
                        l4aVar.N = rectF.width() / rectF3.width();
                        l4aVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        r(l4aVar);
    }

    public final void o(od6 od6Var, CharacterStyle characterStyle, String str) {
        ev g = g(od6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.number = str;
        g.b = new gv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new hp0(this, g, od6Var, str, characterStyle, (byte) 11), null, null, 0, d().x3, 1, true), (byte) 2);
        g.d();
    }

    public final void p(od6 od6Var, dc7 dc7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate == null) {
            return;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = arrayList;
        } else if (dc7Var != null) {
            arrayList2 = new ArrayList(Collections.singletonList(dc7Var));
        } else {
            arrayList2 = null;
        }
        e eVar = this.a;
        long e = t9f.h(eVar.getCurrentAccount()).e();
        String A = fj6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        h16 L = h16.L(eVar, od6Var);
        l4a h = h(L);
        L.b(2131232118, fj6.M0(2131745863, null), new gv7(this, h, A, (byte) 1), false);
        l4a l4aVar = h;
        L.b(2131232092, fj6.M0(2131745864, null), new qg7((Object) this, (Object) L, (Object) dc7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) l4aVar, (byte) 24), false);
        if (arrayList2 != null) {
            String M0 = fj6.M0(2131745862, null);
            yn1 yn1Var = new yn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, l4aVar, (byte) 3);
            l4aVar = l4aVar;
            L.b(2131232277, M0, yn1Var, false);
        }
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        n(l4aVar, L, od6Var, characterStyle, spannableString);
    }

    public final void q(od6 od6Var, dc7 dc7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        kh7 kh7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final kh7 kh7Var2;
        final Activity activity;
        e eVar;
        int i;
        int i2;
        FrameLayout frameLayout;
        SpannableString spannableString;
        od6 od6Var2;
        ov7 ov7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        h16 h16Var;
        l4a l4aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        e eVar2 = this.a;
        Activity parentActivity = eVar2.getParentActivity();
        kh7 kh7Var3 = new kh7(this, dc7Var, characterStyle, (byte) 25);
        h16 L = h16.L(eVar2, od6Var);
        l4a h = h(L);
        boolean g = f21.g(Uri.parse(str), false, null);
        boolean V2 = d().V2(str);
        if (V2 && !g) {
            kh7Var = kh7Var3;
            z = true;
        } else {
            kh7Var = kh7Var3;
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
                i4 = 2131747323;
            } else {
                i4 = 2131747349;
            }
            String M0 = fj6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            eVar = eVar2;
            i = 2131232280;
            cg7 cg7Var = new cg7(this, z, z4, kh7Var, parentActivity, str, dc7Var, characterStyle2, od6Var, arrayList);
            z3 = z;
            z2 = z4;
            kh7Var2 = kh7Var;
            activity = parentActivity;
            L.b(i3, M0, cg7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            kh7Var2 = kh7Var;
            activity = parentActivity;
            eVar = eVar2;
            i = 2131232280;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, fj6.M0(2131747325, null), new Runnable(this) {
                public final ov7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            ov7 ov7Var2 = this.b;
                            boolean T2 = ov7Var2.d().T2(true);
                            kh7 kh7Var4 = kh7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (T2) {
                                kh7Var4.run();
                                f21.o(activity2, str2, false, null);
                                return;
                            }
                            qk.l0(activity2, ov7Var2.b, str2, true, new ew0((Object) ov7Var2, str2, (Object) kh7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            ov7 ov7Var3 = this.b;
                            boolean T22 = ov7Var3.d().T2(false);
                            kh7 kh7Var5 = kh7Var2;
                            String str3 = str;
                            if (T22) {
                                kh7Var5.run();
                                f21.p(str3);
                                return;
                            }
                            ule uleVar = ov7Var3.b;
                            Activity activity3 = activity;
                            qk.l0(activity3, uleVar, str3, false, new p(ov7Var3, str3, kh7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !V2) {
            L.b(2131231938, fj6.M0(2131747323, null), new Runnable(this) {
                public final ov7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            ov7 ov7Var2 = this.b;
                            boolean T2 = ov7Var2.d().T2(true);
                            kh7 kh7Var4 = kh7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (T2) {
                                kh7Var4.run();
                                f21.o(activity2, str2, false, null);
                                return;
                            }
                            qk.l0(activity2, ov7Var2.b, str2, true, new ew0((Object) ov7Var2, str2, (Object) kh7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            ov7 ov7Var3 = this.b;
                            boolean T22 = ov7Var3.d().T2(false);
                            kh7 kh7Var5 = kh7Var2;
                            String str3 = str;
                            if (T22) {
                                kh7Var5.run();
                                f21.p(str3);
                                return;
                            }
                            ule uleVar = ov7Var3.b;
                            Activity activity3 = activity;
                            qk.l0(activity3, uleVar, str3, false, new p(ov7Var3, str3, kh7Var5, activity3));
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
        L.b(2131232118, fj6.M0(i2, null), new sb1(this, startsWith, str, z5, (byte) 4), false);
        if (b() != null) {
            frameLayout = b();
        } else if (eVar.getFragmentView() instanceof FrameLayout) {
            frameLayout = (FrameLayout) eVar.getFragmentView();
        } else {
            frameLayout = null;
        }
        if (V2 && !z5 && !startsWith && !str.startsWith("tg:") && frameLayout != null) {
            spannableString = null;
            L.b(2131232535, fj6.M0(2131742252, null), new kh7(this, str, frameLayout, (byte) 20), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof b7f) {
            String d = f21.d(((b7f) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            od6Var2 = od6Var;
            ov7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            h16Var = L;
            l4aVar = h;
            ov7Var.n(l4aVar, h16Var, od6Var2, characterStyle3, spannableString2);
        }
        od6Var2 = od6Var;
        ov7Var = this;
        characterStyle3 = characterStyle2;
        h16Var = L;
        l4aVar = h;
        spannableString2 = spannableString3;
        ov7Var.n(l4aVar, h16Var, od6Var2, characterStyle3, spannableString2);
    }

    public void r(l4a l4aVar) {
        this.a.showDialog(l4aVar);
    }

    public final void s(od6 od6Var, CharacterStyle characterStyle, String str) {
        ev g = g(od6Var, characterStyle);
        e eVar = this.a;
        jx2 r = jx2.r(eVar.getCurrentAccount());
        zzb zzbVar = (zzb) r.o0.get(kh8.i(str, false));
        ic5 ic5Var = new ic5(this, od6Var, str, zzbVar, r, characterStyle, (byte) 4);
        if (zzbVar != null) {
            k2d b2 = d().b2(Long.valueOf(zzbVar.user_id));
            if (b2 != null) {
                ic5Var.a(b2);
                return;
            } else {
                eVar.getMessagesStorage().a.b(new kh7(this, zzbVar, ic5Var, (byte) 21));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(eVar.getCurrentAccount());
        ?? tLMethod = new TLMethod();
        tLMethod.phone = kh8.i(str, false);
        g.b = new gv2(connectionsManager, connectionsManager.sendRequest(tLMethod, new oe5(this, g, ic5Var, (byte) 27)), (byte) 3);
        g.d();
    }

    public final void t(od6 od6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        k2d[] k2dVarArr = new k2d[1];
        jga jgaVar = new jga(this, od6Var, isValidAddress, str, k2dVarArr, characterStyle);
        if (isValidAddress) {
            ev g = g(od6Var, characterStyle);
            boolean[] zArr = {false};
            if (g != null) {
                g.b = new zn1(zArr, (byte) 7);
                g.d();
            }
            F.q0(new ao1(this, zArr, g, k2dVarArr, jgaVar, (byte) 7), str);
            return;
        }
        jgaVar.run();
    }

    public void a() {
    }

    public CharacterStyle u(od6 od6Var, CharacterStyle characterStyle) {
        return characterStyle;
    }
}
