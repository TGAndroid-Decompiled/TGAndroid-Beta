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
public final class bt7 {
    public final ms7 a;
    public final ewb b;
    public final cp6 c;
    public iu1 d;

    public bt7(ms7 ms7Var, ewb ewbVar, cp6 cp6Var) {
        this.a = ms7Var;
        this.b = ewbVar;
        this.c = cp6Var;
    }

    public final li7 a() {
        return li7.s1(this.a.getCurrentAccount());
    }

    public final void b(ca7 ca7Var, jgc jgcVar) {
        if (ca7Var != null) {
            TLRPC.Message message = ca7Var.k;
            if (message == null || !message.noforwards) {
                li7 a = a();
                if (a.m2(a.M0(Long.valueOf(-ca7.B0(ca7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        jgcVar.a();
        m41.b0(this.a).i(jh6.M0(2131743766, null)).j();
    }

    public final boolean c(ca7 ca7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((hs7) this.c.b).X1(ca7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final iu1 d(hc6 hc6Var, CharacterStyle characterStyle) {
        iu1 iu1Var = this.d;
        if (iu1Var != null) {
            iu1Var.a(true);
            this.d = null;
        }
        if (hc6Var == null || characterStyle == null) {
            return null;
        }
        iu1 iu1Var2 = new iu1(hc6Var, characterStyle);
        this.d = iu1Var2;
        return iu1Var2;
    }

    public final a2a e(uz5 uz5Var) {
        a2a a2aVar = new a2a(this.a.getParentActivity(), this.b);
        uz5Var.p = new mn1(a2aVar, (byte) 0);
        return a2aVar;
    }

    public final void f(hc6 hc6Var, ca7 ca7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof jgc) {
                    b(ca7Var, (jgc) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof ngc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((ngc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof vr4) {
                    vr4 vr4Var = (vr4) characterStyle;
                    j(hc6Var, ca7Var, arrayList, vr4Var, vr4Var.b);
                } else if (characterStyle instanceof kgc) {
                    String url = ((kgc) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(hc6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(hc6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(hc6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = v11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(hc6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, hc6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, hc6Var, false);
                            } else {
                                eVar.presentFragment(new gk5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(hc6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            v11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof mgc) && !url2.startsWith("mailto:")) || am.G3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!v11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, hc6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(hc6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, hc6 hc6Var, boolean z) {
        bvb bvbVar;
        ms7 ms7Var = this.a;
        boolean z2 = true;
        if (!z && !am.G3(str)) {
            v11.s(ms7Var.getParentActivity(), Uri.parse(str), true, true, d(hc6Var, characterStyle));
        } else {
            ck.o0(ms7Var, str, true, true, true, (!(characterStyle instanceof mgc) || (bvbVar = ((mgc) characterStyle).a) == null || (bvbVar.a & 1024) == 0) ? false : false, d(hc6Var, characterStyle), null, this.b);
        }
    }

    public final void h(a2a a2aVar, uz5 uz5Var, hc6 hc6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        a2aVar.e(uz5Var);
        int w0 = jwb.w0(jwb.d6, this.b);
        if (characterStyle != null && (layout = hc6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = hc6Var.getTotalPaddingLeft() - hc6Var.getScrollX();
                float totalPaddingTop = hc6Var.getTotalPaddingTop() - hc6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    xb6 xb6Var = new xb6(true);
                    xb6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, xb6Var);
                    RectF rectF2 = new RectF();
                    xb6Var.computeBounds(rectF2, true);
                    StaticLayout i5 = ca7.i5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = i5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < i5.getLineCount(); i++) {
                        width = Math.min(width, i5.getLineLeft(i));
                        f = Math.max(f, i5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = i5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(w0);
                paint.setPathEffect(new CornerPathEffect(am.M(5.0f)));
                ?? xb6Var2 = new xb6(true);
                xb6Var2.c = true;
                xb6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, xb6Var2);
                xb6Var2.a();
                RectF rectF3 = new RectF();
                xb6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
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
                    build = ca7.i5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(hc6Var.getLineSpacingExtra(), hc6Var.getLineSpacingMultiplier()).setIncludePad(hc6Var.getIncludeFontPadding()).setBreakStrategy(hc6Var.getBreakStrategy()).setHyphenationFrequency(hc6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                hc6Var.getLocationOnScreen(iArr);
                a2aVar.F = new y1a((xb6) xb6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((am.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                a2aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = am.q;
                    if (rectF3.width() + f2 > point.x - am.M(8.0f)) {
                        a2aVar.I -= (rectF3.width() + f2) - (point.x - am.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - am.m) - am.n) - am.M(8.0f)) {
                        a2aVar.J -= (rectF3.height() + f3) - (((point.y - am.m) - am.n) - am.M(8.0f));
                    }
                    if (rectF != null) {
                        a2aVar.K = rectF.width() / rectF3.width();
                        a2aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(a2aVar);
    }

    public final void i(hc6 hc6Var, CharacterStyle characterStyle, String str) {
        iu1 d = d(hc6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new ev2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new ro0(this, d, hc6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(hc6 hc6Var, ca7 ca7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && ca7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(ca7Var));
            }
            ms7 ms7Var = this.a;
            long e = djc.h(ms7Var.getCurrentAccount()).e();
            String A = jh6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            uz5 L = uz5.L(ms7Var, hc6Var);
            a2a e2 = e(L);
            L.b(2131232113, jh6.M0(2131745990, null), new ys7(this, e2, A, (byte) 3), false);
            L.b(2131232087, jh6.M0(2131745991, null), new ze7((Object) this, (Object) L, (Object) ca7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232272, jh6.M0(2131745989, null), new wn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, hc6Var, characterStyle, spannableString);
        }
    }

    public final void k(hc6 hc6Var, ca7 ca7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        fi7 fi7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final fi7 fi7Var2;
        final Activity activity;
        ms7 ms7Var;
        int i;
        int i2;
        SpannableString spannableString;
        hc6 hc6Var2;
        bt7 bt7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        uz5 uz5Var;
        a2a a2aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        ms7 ms7Var2 = this.a;
        Activity parentActivity = ms7Var2.getParentActivity();
        fi7 fi7Var3 = new fi7(this, ca7Var, characterStyle, (byte) 17);
        uz5 L = uz5.L(ms7Var2, hc6Var);
        a2a e = e(L);
        boolean g = v11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            fi7Var = fi7Var3;
            z = true;
        } else {
            fi7Var = fi7Var3;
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
                i3 = 2131231933;
            } else {
                i3 = 2131232275;
            }
            if (z && !z2) {
                i4 = 2131747449;
            } else {
                i4 = 2131747475;
            }
            String M0 = jh6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            ms7Var = ms7Var2;
            i = 2131232275;
            ne7 ne7Var = new ne7(this, z, z4, fi7Var, parentActivity, str, ca7Var, characterStyle2, hc6Var, arrayList);
            z3 = z;
            z2 = z4;
            fi7Var2 = fi7Var;
            activity = parentActivity;
            L.b(i3, M0, ne7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            fi7Var2 = fi7Var;
            activity = parentActivity;
            ms7Var = ms7Var2;
            i = 2131232275;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, jh6.M0(2131747451, null), new Runnable(this) {
                public final bt7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            bt7 bt7Var2 = this.b;
                            boolean R2 = bt7Var2.a().R2(true);
                            fi7 fi7Var4 = fi7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                fi7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            ck.l0(activity2, bt7Var2.b, str2, true, new wv0((Object) bt7Var2, str2, (Object) fi7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            bt7 bt7Var3 = this.b;
                            boolean R22 = bt7Var3.a().R2(false);
                            fi7 fi7Var5 = fi7Var2;
                            String str3 = str;
                            if (R22) {
                                fi7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            ewb ewbVar = bt7Var3.b;
                            Activity activity3 = activity;
                            ck.l0(activity3, ewbVar, str3, false, new p(bt7Var3, str3, fi7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231933, jh6.M0(2131747449, null), new Runnable(this) {
                public final bt7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            bt7 bt7Var2 = this.b;
                            boolean R2 = bt7Var2.a().R2(true);
                            fi7 fi7Var4 = fi7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                fi7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            ck.l0(activity2, bt7Var2.b, str2, true, new wv0((Object) bt7Var2, str2, (Object) fi7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            bt7 bt7Var3 = this.b;
                            boolean R22 = bt7Var3.a().R2(false);
                            fi7 fi7Var5 = fi7Var2;
                            String str3 = str;
                            if (R22) {
                                fi7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            ewb ewbVar = bt7Var3.b;
                            Activity activity3 = activity;
                            ck.l0(activity3, ewbVar, str3, false, new p(bt7Var3, str3, fi7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751722;
        } else if (startsWith) {
            i2 = 2131751720;
        } else {
            i2 = 2131751721;
        }
        boolean z5 = z2;
        L.b(2131232113, jh6.M0(i2, null), new mb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (ms7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232530, jh6.M0(2131742418, null), new ws7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof mgc) {
            String d = v11.d(((mgc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            hc6Var2 = hc6Var;
            bt7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            uz5Var = L;
            a2aVar = e;
            bt7Var.h(a2aVar, uz5Var, hc6Var2, characterStyle3, spannableString2);
        }
        hc6Var2 = hc6Var;
        bt7Var = this;
        characterStyle3 = characterStyle2;
        uz5Var = L;
        a2aVar = e;
        spannableString2 = spannableString3;
        bt7Var.h(a2aVar, uz5Var, hc6Var2, characterStyle3, spannableString2);
    }

    public final void l(hc6 hc6Var, CharacterStyle characterStyle, String str) {
        iu1 d = d(hc6Var, characterStyle);
        ms7 ms7Var = this.a;
        px2 r = px2.r(ms7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(qe8.i(str, false));
        z95 z95Var = new z95(this, hc6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                z95Var.a(X1);
                return;
            } else {
                ms7Var.getMessagesStorage().a.b(new fi7(this, tL_contact, z95Var, (byte) 18));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ms7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = qe8.i(str, false);
        d.b = new ev2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new zb5(this, d, z95Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(hc6 hc6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        pea peaVar = new pea(this, hc6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            iu1 d = d(hc6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new xn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new yn1(this, zArr, d, userArr, peaVar, (byte) 8), str);
            return;
        }
        peaVar.run();
    }
}
