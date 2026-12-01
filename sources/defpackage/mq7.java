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
public final class mq7 {
    public final dq7 a;
    public final vsb b;
    public final gp6 c;
    public pt1 d;

    public mq7(dq7 dq7Var, vsb vsbVar, gp6 gp6Var) {
        this.a = dq7Var;
        this.b = vsbVar;
        this.c = gp6Var;
    }

    public final fg7 a() {
        return fg7.s1(this.a.getCurrentAccount());
    }

    public final void b(z77 z77Var, fdc fdcVar) {
        if (z77Var != null) {
            TLRPC.Message message = z77Var.k;
            if (message == null || !message.noforwards) {
                fg7 a = a();
                if (a.m2(a.M0(Long.valueOf(-z77.B0(z77Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        fdcVar.a();
        p31.b0(this.a).i(ue6.M0(2131743839, null)).j();
    }

    public final boolean c(z77 z77Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((zp7) this.c.b).T1(z77Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final pt1 d(t96 t96Var, CharacterStyle characterStyle) {
        pt1 pt1Var = this.d;
        if (pt1Var != null) {
            pt1Var.a(true);
            this.d = null;
        }
        if (t96Var == null || characterStyle == null) {
            return null;
        }
        pt1 pt1Var2 = new pt1(t96Var, characterStyle);
        this.d = pt1Var2;
        return pt1Var2;
    }

    public final cz9 e(hx5 hx5Var) {
        cz9 cz9Var = new cz9(this.a.getParentActivity(), this.b);
        hx5Var.p = new rm1(cz9Var, (byte) 0);
        return cz9Var;
    }

    public final void f(t96 t96Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof fdc) {
                    b(z77Var, (fdc) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof jdc) {
                    TLRPC.User X1 = a().X1(Utilities.A(((jdc) characterStyle).getURL()));
                    if (X1 != null) {
                        a().I3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof mq4) {
                    mq4 mq4Var = (mq4) characterStyle;
                    j(t96Var, z77Var, arrayList, mq4Var, mq4Var.b);
                } else if (characterStyle instanceof gdc) {
                    String url = ((gdc) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(t96Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(t96Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(t96Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = y01.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().H3(lowerCase, eVar, 0, d(t96Var, characterStyle));
                                } else {
                                    g(url, characterStyle, t96Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, t96Var, false);
                            } else {
                                eVar.presentFragment(new th5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(t96Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            y01.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof idc) && !url2.startsWith("mailto:")) || gl.E3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!y01.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, t96Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(t96Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, t96 t96Var, boolean z) {
        rrb rrbVar;
        dq7 dq7Var = this.a;
        boolean z2 = true;
        if (!z && !gl.E3(str)) {
            y01.s(dq7Var.getParentActivity(), Uri.parse(str), true, true, d(t96Var, characterStyle));
        } else {
            ij.o0(dq7Var, str, true, true, true, (!(characterStyle instanceof idc) || (rrbVar = ((idc) characterStyle).a) == null || (rrbVar.a & 1024) == 0) ? false : false, d(t96Var, characterStyle), null, this.b);
        }
    }

    public final void h(cz9 cz9Var, hx5 hx5Var, t96 t96Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        int i;
        StaticLayout build;
        cz9Var.e(hx5Var);
        int v0 = zsb.v0(zsb.d6, this.b);
        if (characterStyle != null && (layout = t96Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = t96Var.getTotalPaddingLeft() - t96Var.getScrollX();
                float totalPaddingTop = t96Var.getTotalPaddingTop() - t96Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    j96 j96Var = new j96(true);
                    j96Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, j96Var);
                    RectF rectF2 = new RectF();
                    j96Var.computeBounds(rectF2, true);
                    StaticLayout f5 = z77.f5(1.0f, 0.0f, layout.getWidth(), Layout.Alignment.ALIGN_NORMAL, layout.getPaint(), spannableString, false);
                    int length = spannableString.length();
                    float width = f5.getWidth();
                    float f = 0.0f;
                    for (int i2 = 0; i2 < f5.getLineCount(); i2++) {
                        width = Math.min(width, f5.getLineLeft(i2));
                        f = Math.max(f, f5.getLineRight(i2));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = f5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(v0);
                paint.setPathEffect(new CornerPathEffect(gl.M(5.0f)));
                ?? j96Var2 = new j96(true);
                j96Var2.c = true;
                j96Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, j96Var2);
                j96Var2.a();
                RectF rectF3 = new RectF();
                j96Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(gm.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    i = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    i = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i), spanEnd, spannableStringBuilder.length(), 33);
                }
                if (spannableString != null) {
                    build = z77.f5(1.0f, 0.0f, staticLayout.getWidth(), Layout.Alignment.ALIGN_NORMAL, textPaint, spannableStringBuilder, false);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(t96Var.getLineSpacingExtra(), t96Var.getLineSpacingMultiplier()).setIncludePad(t96Var.getIncludeFontPadding()).setBreakStrategy(t96Var.getBreakStrategy()).setHyphenationFrequency(t96Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                t96Var.getLocationOnScreen(iArr);
                cz9Var.F = new az9((j96) j96Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((gl.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i3 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                cz9Var.F.setBounds(M, i3, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i3);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = gl.q;
                    if (rectF3.width() + f2 > point.x - gl.M(8.0f)) {
                        cz9Var.I -= (rectF3.width() + f2) - (point.x - gl.M(8.0f));
                    }
                    float f3 = i3;
                    if (rectF3.height() + f3 > ((point.y - gl.m) - gl.n) - gl.M(8.0f)) {
                        cz9Var.J -= (rectF3.height() + f3) - (((point.y - gl.m) - gl.n) - gl.M(8.0f));
                    }
                    if (rectF != null) {
                        cz9Var.K = rectF.width() / rectF3.width();
                        cz9Var.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(cz9Var);
    }

    public final void i(t96 t96Var, CharacterStyle characterStyle, String str) {
        pt1 d = d(t96Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new du2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new tn0(this, d, t96Var, str, characterStyle, (byte) 12), null, null, 0, a().s3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(t96 t96Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && z77Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(z77Var));
            }
            dq7 dq7Var = this.a;
            long e = yfc.h(dq7Var.getCurrentAccount()).e();
            String A = ue6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            hx5 L = hx5.L(dq7Var, t96Var);
            cz9 e2 = e(L);
            L.b(2131232111, ue6.M0(2131746051, null), new jq7(this, e2, A, (byte) 3), false);
            L.b(2131232085, ue6.M0(2131746052, null), new jc7((Object) this, (Object) L, (Object) z77Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232270, ue6.M0(2131746050, null), new bn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, t96Var, characterStyle, spannableString);
        }
    }

    public final void k(t96 t96Var, z77 z77Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        yg7 yg7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final yg7 yg7Var2;
        final Activity activity;
        dq7 dq7Var;
        int i;
        int i2;
        SpannableString spannableString;
        t96 t96Var2;
        mq7 mq7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        hx5 hx5Var;
        cz9 cz9Var;
        SpannableString spannableString3;
        int i3;
        int i4;
        dq7 dq7Var2 = this.a;
        Activity parentActivity = dq7Var2.getParentActivity();
        yg7 yg7Var3 = new yg7(this, z77Var, characterStyle, (byte) 14);
        hx5 L = hx5.L(dq7Var2, t96Var);
        cz9 e = e(L);
        boolean g = y01.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            yg7Var = yg7Var3;
            z = true;
        } else {
            yg7Var = yg7Var3;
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
                i4 = 2131747510;
            } else {
                i4 = 2131747536;
            }
            String M0 = ue6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            dq7Var = dq7Var2;
            i = 2131232273;
            lc7 lc7Var = new lc7(this, z, z4, yg7Var, parentActivity, str, z77Var, characterStyle2, t96Var, arrayList);
            z3 = z;
            z2 = z4;
            yg7Var2 = yg7Var;
            activity = parentActivity;
            L.b(i3, M0, lc7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            yg7Var2 = yg7Var;
            activity = parentActivity;
            dq7Var = dq7Var2;
            i = 2131232273;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, ue6.M0(2131747512, null), new Runnable(this) {
                public final mq7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            mq7 mq7Var2 = this.b;
                            boolean R2 = mq7Var2.a().R2(true);
                            yg7 yg7Var4 = yg7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                yg7Var4.run();
                                y01.o(activity2, str2, false, null);
                                return;
                            }
                            ij.l0(activity2, mq7Var2.b, str2, true, new zu0((Object) mq7Var2, str2, (Object) yg7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            mq7 mq7Var3 = this.b;
                            boolean R22 = mq7Var3.a().R2(false);
                            yg7 yg7Var5 = yg7Var2;
                            String str3 = str;
                            if (R22) {
                                yg7Var5.run();
                                y01.p(str3);
                                return;
                            }
                            vsb vsbVar = mq7Var3.b;
                            Activity activity3 = activity;
                            ij.l0(activity3, vsbVar, str3, false, new p(mq7Var3, str3, yg7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231932, ue6.M0(2131747510, null), new Runnable(this) {
                public final mq7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            mq7 mq7Var2 = this.b;
                            boolean R2 = mq7Var2.a().R2(true);
                            yg7 yg7Var4 = yg7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                yg7Var4.run();
                                y01.o(activity2, str2, false, null);
                                return;
                            }
                            ij.l0(activity2, mq7Var2.b, str2, true, new zu0((Object) mq7Var2, str2, (Object) yg7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            mq7 mq7Var3 = this.b;
                            boolean R22 = mq7Var3.a().R2(false);
                            yg7 yg7Var5 = yg7Var2;
                            String str3 = str;
                            if (R22) {
                                yg7Var5.run();
                                y01.p(str3);
                                return;
                            }
                            vsb vsbVar = mq7Var3.b;
                            Activity activity3 = activity;
                            ij.l0(activity3, vsbVar, str3, false, new p(mq7Var3, str3, yg7Var5, activity3));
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
        L.b(2131232111, ue6.M0(i2, null), new pa1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (dq7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232523, ue6.M0(2131742491, null), new hq7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof idc) {
            String d = y01.d(((idc) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            t96Var2 = t96Var;
            mq7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            hx5Var = L;
            cz9Var = e;
            mq7Var.h(cz9Var, hx5Var, t96Var2, characterStyle3, spannableString2);
        }
        t96Var2 = t96Var;
        mq7Var = this;
        characterStyle3 = characterStyle2;
        hx5Var = L;
        cz9Var = e;
        spannableString2 = spannableString3;
        mq7Var.h(cz9Var, hx5Var, t96Var2, characterStyle3, spannableString2);
    }

    public final void l(t96 t96Var, CharacterStyle characterStyle, String str) {
        pt1 d = d(t96Var, characterStyle);
        dq7 dq7Var = this.a;
        pw2 r = pw2.r(dq7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(lb8.h(str, false));
        l75 l75Var = new l75(this, t96Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                l75Var.a(X1);
                return;
            } else {
                dq7Var.getMessagesStorage().a.c(new yg7(this, tL_contact, l75Var, (byte) 15));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dq7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = lb8.h(str, false);
        d.b = new du2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new k95(this, d, l75Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(t96 t96Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        qba qbaVar = new qba(this, t96Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            pt1 d = d(t96Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new cn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new dn1(this, zArr, d, userArr, qbaVar, (byte) 8), str);
            return;
        }
        qbaVar.run();
    }
}
