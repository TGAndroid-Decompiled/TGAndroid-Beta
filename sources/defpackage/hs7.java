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
public final class hs7 {
    public final rr7 a;
    public final nvb b;
    public final sq6 c;
    public hu1 d;

    public hs7(rr7 rr7Var, nvb nvbVar, sq6 sq6Var) {
        this.a = rr7Var;
        this.b = nvbVar;
        this.c = sq6Var;
    }

    public final qh7 a() {
        return qh7.s1(this.a.getCurrentAccount());
    }

    public final void b(k97 k97Var, bgc bgcVar) {
        if (k97Var != null) {
            TLRPC.Message message = k97Var.k;
            if (message == null || !message.noforwards) {
                qh7 a = a();
                if (a.m2(a.M0(Long.valueOf(-k97.B0(k97Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        bgcVar.a();
        h41.b0(this.a).i(fg6.M0(2131743789, null)).j();
    }

    public final boolean c(k97 k97Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((mr7) this.c.b).X1(k97Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final hu1 d(db6 db6Var, CharacterStyle characterStyle) {
        hu1 hu1Var = this.d;
        if (hu1Var != null) {
            hu1Var.a(true);
            this.d = null;
        }
        if (db6Var == null || characterStyle == null) {
            return null;
        }
        hu1 hu1Var2 = new hu1(db6Var, characterStyle);
        this.d = hu1Var2;
        return hu1Var2;
    }

    public final o1a e(sy5 sy5Var) {
        o1a o1aVar = new o1a(this.a.getParentActivity(), this.b);
        sy5Var.p = new kn1(o1aVar, (byte) 0);
        return o1aVar;
    }

    public final void f(db6 db6Var, k97 k97Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof bgc) {
                    b(k97Var, (bgc) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof fgc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((fgc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof rr4) {
                    rr4 rr4Var = (rr4) characterStyle;
                    j(db6Var, k97Var, arrayList, rr4Var, rr4Var.b);
                } else if (characterStyle instanceof cgc) {
                    String url = ((cgc) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(db6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(db6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(db6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = q11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(db6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, db6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, db6Var, false);
                            } else {
                                eVar.presentFragment(new dj5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(db6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            q11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof egc) && !url2.startsWith("mailto:")) || ul.F3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!q11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, db6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(db6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, db6 db6Var, boolean z) {
        jub jubVar;
        rr7 rr7Var = this.a;
        boolean z2 = true;
        if (!z && !ul.F3(str)) {
            q11.s(rr7Var.getParentActivity(), Uri.parse(str), true, true, d(db6Var, characterStyle));
        } else {
            xj.o0(rr7Var, str, true, true, true, (!(characterStyle instanceof egc) || (jubVar = ((egc) characterStyle).a) == null || (jubVar.a & 1024) == 0) ? false : false, d(db6Var, characterStyle), null, this.b);
        }
    }

    public final void h(o1a o1aVar, sy5 sy5Var, db6 db6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        o1aVar.e(sy5Var);
        int w0 = svb.w0(svb.d6, this.b);
        if (characterStyle != null && (layout = db6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = db6Var.getTotalPaddingLeft() - db6Var.getScrollX();
                float totalPaddingTop = db6Var.getTotalPaddingTop() - db6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    ta6 ta6Var = new ta6(true);
                    ta6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, ta6Var);
                    RectF rectF2 = new RectF();
                    ta6Var.computeBounds(rectF2, true);
                    StaticLayout h5 = k97.h5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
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
                paint.setColor(w0);
                paint.setPathEffect(new CornerPathEffect(ul.M(5.0f)));
                ?? ta6Var2 = new ta6(true);
                ta6Var2.c = true;
                ta6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, ta6Var2);
                ta6Var2.a();
                RectF rectF3 = new RectF();
                ta6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(um.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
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
                    build = k97.h5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(db6Var.getLineSpacingExtra(), db6Var.getLineSpacingMultiplier()).setIncludePad(db6Var.getIncludeFontPadding()).setBreakStrategy(db6Var.getBreakStrategy()).setHyphenationFrequency(db6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                db6Var.getLocationOnScreen(iArr);
                o1aVar.F = new m1a((ta6) ta6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((ul.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                o1aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = ul.q;
                    if (rectF3.width() + f2 > point.x - ul.M(8.0f)) {
                        o1aVar.I -= (rectF3.width() + f2) - (point.x - ul.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - ul.m) - ul.n) - ul.M(8.0f)) {
                        o1aVar.J -= (rectF3.height() + f3) - (((point.y - ul.m) - ul.n) - ul.M(8.0f));
                    }
                    if (rectF != null) {
                        o1aVar.K = rectF.width() / rectF3.width();
                        o1aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(o1aVar);
    }

    public final void i(db6 db6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(db6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new bv2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new lo0(this, d, db6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(db6 db6Var, k97 k97Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && k97Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(k97Var));
            }
            rr7 rr7Var = this.a;
            long e = uic.h(rr7Var.getCurrentAccount()).e();
            String A = fg6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            sy5 L = sy5.L(rr7Var, db6Var);
            o1a e2 = e(L);
            L.b(2131232111, fg6.M0(2131746007, null), new es7(this, e2, A, (byte) 3), false);
            L.b(2131232085, fg6.M0(2131746008, null), new ge7((Object) this, (Object) L, (Object) k97Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232270, fg6.M0(2131746006, null), new un1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, db6Var, characterStyle, spannableString);
        }
    }

    public final void k(db6 db6Var, k97 k97Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        ci7 ci7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final ci7 ci7Var2;
        final Activity activity;
        rr7 rr7Var;
        int i;
        int i2;
        SpannableString spannableString;
        db6 db6Var2;
        hs7 hs7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        sy5 sy5Var;
        o1a o1aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        rr7 rr7Var2 = this.a;
        Activity parentActivity = rr7Var2.getParentActivity();
        ci7 ci7Var3 = new ci7(this, k97Var, characterStyle, (byte) 16);
        sy5 L = sy5.L(rr7Var2, db6Var);
        o1a e = e(L);
        boolean g = q11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            ci7Var = ci7Var3;
            z = true;
        } else {
            ci7Var = ci7Var3;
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
                i4 = 2131747466;
            } else {
                i4 = 2131747492;
            }
            String M0 = fg6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            rr7Var = rr7Var2;
            i = 2131232273;
            ud7 ud7Var = new ud7(this, z, z4, ci7Var, parentActivity, str, k97Var, characterStyle2, db6Var, arrayList);
            z3 = z;
            z2 = z4;
            ci7Var2 = ci7Var;
            activity = parentActivity;
            L.b(i3, M0, ud7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            ci7Var2 = ci7Var;
            activity = parentActivity;
            rr7Var = rr7Var2;
            i = 2131232273;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, fg6.M0(2131747468, null), new Runnable(this) {
                public final hs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            hs7 hs7Var2 = this.b;
                            boolean R2 = hs7Var2.a().R2(true);
                            ci7 ci7Var4 = ci7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                ci7Var4.run();
                                q11.o(activity2, str2, false, null);
                                return;
                            }
                            xj.l0(activity2, hs7Var2.b, str2, true, new rv0((Object) hs7Var2, str2, (Object) ci7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            hs7 hs7Var3 = this.b;
                            boolean R22 = hs7Var3.a().R2(false);
                            ci7 ci7Var5 = ci7Var2;
                            String str3 = str;
                            if (R22) {
                                ci7Var5.run();
                                q11.p(str3);
                                return;
                            }
                            nvb nvbVar = hs7Var3.b;
                            Activity activity3 = activity;
                            xj.l0(activity3, nvbVar, str3, false, new p(hs7Var3, str3, ci7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231932, fg6.M0(2131747466, null), new Runnable(this) {
                public final hs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            hs7 hs7Var2 = this.b;
                            boolean R2 = hs7Var2.a().R2(true);
                            ci7 ci7Var4 = ci7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                ci7Var4.run();
                                q11.o(activity2, str2, false, null);
                                return;
                            }
                            xj.l0(activity2, hs7Var2.b, str2, true, new rv0((Object) hs7Var2, str2, (Object) ci7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            hs7 hs7Var3 = this.b;
                            boolean R22 = hs7Var3.a().R2(false);
                            ci7 ci7Var5 = ci7Var2;
                            String str3 = str;
                            if (R22) {
                                ci7Var5.run();
                                q11.p(str3);
                                return;
                            }
                            nvb nvbVar = hs7Var3.b;
                            Activity activity3 = activity;
                            xj.l0(activity3, nvbVar, str3, false, new p(hs7Var3, str3, ci7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751721;
        } else if (startsWith) {
            i2 = 2131751719;
        } else {
            i2 = 2131751720;
        }
        boolean z5 = z2;
        L.b(2131232111, fg6.M0(i2, null), new hb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (rr7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232528, fg6.M0(2131742441, null), new cs7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof egc) {
            String d = q11.d(((egc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            db6Var2 = db6Var;
            hs7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            sy5Var = L;
            o1aVar = e;
            hs7Var.h(o1aVar, sy5Var, db6Var2, characterStyle3, spannableString2);
        }
        db6Var2 = db6Var;
        hs7Var = this;
        characterStyle3 = characterStyle2;
        sy5Var = L;
        o1aVar = e;
        spannableString2 = spannableString3;
        hs7Var.h(o1aVar, sy5Var, db6Var2, characterStyle3, spannableString2);
    }

    public final void l(db6 db6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(db6Var, characterStyle);
        rr7 rr7Var = this.a;
        nx2 r = nx2.r(rr7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(ud8.i(str, false));
        v85 v85Var = new v85(this, db6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                v85Var.a(X1);
                return;
            } else {
                rr7Var.getMessagesStorage().a.b(new ci7(this, tL_contact, v85Var, (byte) 17));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rr7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = ud8.i(str, false);
        d.b = new bv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new ua5(this, d, v85Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(db6 db6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        cea ceaVar = new cea(this, db6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            hu1 d = d(db6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new vn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new wn1(this, zArr, d, userArr, ceaVar, (byte) 8), str);
            return;
        }
        ceaVar.run();
    }
}
