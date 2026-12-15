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
public final class eu7 {
    public final pt7 a;
    public final cyb b;
    public final ws6 c;
    public hu1 d;

    public eu7(pt7 pt7Var, cyb cybVar, ws6 ws6Var) {
        this.a = pt7Var;
        this.b = cybVar;
        this.c = ws6Var;
    }

    public final oj7 a() {
        return oj7.s1(this.a.getCurrentAccount());
    }

    public final void b(db7 db7Var, nic nicVar) {
        if (db7Var != null) {
            TLRPC.Message message = db7Var.k;
            if (message == null || !message.noforwards) {
                oj7 a = a();
                if (a.m2(a.M0(Long.valueOf(-db7.B0(db7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        nicVar.a();
        m41.b0(this.a).i(ki6.M0(2131743750, null)).j();
    }

    public final boolean c(db7 db7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((kt7) this.c.b).X1(db7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final hu1 d(id6 id6Var, CharacterStyle characterStyle) {
        hu1 hu1Var = this.d;
        if (hu1Var != null) {
            hu1Var.a(true);
            this.d = null;
        }
        if (id6Var == null || characterStyle == null) {
            return null;
        }
        hu1 hu1Var2 = new hu1(id6Var, characterStyle);
        this.d = hu1Var2;
        return hu1Var2;
    }

    public final m3a e(v06 v06Var) {
        m3a m3aVar = new m3a(this.a.getParentActivity(), this.b);
        v06Var.p = new ln1(m3aVar, (byte) 0);
        return m3aVar;
    }

    public final void f(id6 id6Var, db7 db7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof nic) {
                    b(db7Var, (nic) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof ric) {
                    TLRPC.User X1 = a().X1(Utilities.A(((ric) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof ls4) {
                    ls4 ls4Var = (ls4) characterStyle;
                    j(id6Var, db7Var, arrayList, ls4Var, ls4Var.b);
                } else if (characterStyle instanceof oic) {
                    String url = ((oic) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(id6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(id6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(id6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = v11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(id6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, id6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, id6Var, false);
                            } else {
                                eVar.presentFragment(new gl5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(id6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            v11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof qic) && !url2.startsWith("mailto:")) || bm.G3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!v11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, id6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(id6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, id6 id6Var, boolean z) {
        zwb zwbVar;
        pt7 pt7Var = this.a;
        boolean z2 = true;
        if (!z && !bm.G3(str)) {
            v11.s(pt7Var.getParentActivity(), Uri.parse(str), true, true, d(id6Var, characterStyle));
        } else {
            dk.o0(pt7Var, str, true, true, true, (!(characterStyle instanceof qic) || (zwbVar = ((qic) characterStyle).a) == null || (zwbVar.a & 1024) == 0) ? false : false, d(id6Var, characterStyle), null, this.b);
        }
    }

    public final void h(m3a m3aVar, v06 v06Var, id6 id6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        m3aVar.e(v06Var);
        int u0 = gyb.u0(gyb.X5, this.b);
        if (characterStyle != null && (layout = id6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = id6Var.getTotalPaddingLeft() - id6Var.getScrollX();
                float totalPaddingTop = id6Var.getTotalPaddingTop() - id6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    yc6 yc6Var = new yc6(true);
                    yc6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, yc6Var);
                    RectF rectF2 = new RectF();
                    yc6Var.computeBounds(rectF2, true);
                    StaticLayout k5 = db7.k5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = k5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < k5.getLineCount(); i++) {
                        width = Math.min(width, k5.getLineLeft(i));
                        f = Math.max(f, k5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = k5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(bm.M(5.0f)));
                ?? yc6Var2 = new yc6(true);
                yc6Var2.c = true;
                yc6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, yc6Var2);
                yc6Var2.a();
                RectF rectF3 = new RectF();
                yc6Var2.computeBounds(rectF3, true);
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
                    build = db7.k5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(id6Var.getLineSpacingExtra(), id6Var.getLineSpacingMultiplier()).setIncludePad(id6Var.getIncludeFontPadding()).setBreakStrategy(id6Var.getBreakStrategy()).setHyphenationFrequency(id6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                id6Var.getLocationOnScreen(iArr);
                m3aVar.F = new k3a((yc6) yc6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((bm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                m3aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = bm.q;
                    if (rectF3.width() + f2 > point.x - bm.M(8.0f)) {
                        m3aVar.I -= (rectF3.width() + f2) - (point.x - bm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - bm.m) - bm.n) - bm.M(8.0f)) {
                        m3aVar.J -= (rectF3.height() + f3) - (((point.y - bm.m) - bm.n) - bm.M(8.0f));
                    }
                    if (rectF != null) {
                        m3aVar.K = rectF.width() / rectF3.width();
                        m3aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(m3aVar);
    }

    public final void i(id6 id6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(id6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new ro0(this, d, id6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(id6 id6Var, db7 db7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && db7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(db7Var));
            }
            pt7 pt7Var = this.a;
            long e = ilc.h(pt7Var.getCurrentAccount()).e();
            String A = ki6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            v06 L = v06.L(pt7Var, id6Var);
            m3a e2 = e(L);
            L.b(2131232113, ki6.M0(2131745974, null), new bu7(this, e2, A, (byte) 3), false);
            L.b(2131232087, ki6.M0(2131745975, null), new cg7((Object) this, (Object) L, (Object) db7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232272, ki6.M0(2131745973, null), new vn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, id6Var, characterStyle, spannableString);
        }
    }

    public final void k(id6 id6Var, db7 db7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        ij7 ij7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final ij7 ij7Var2;
        final Activity activity;
        pt7 pt7Var;
        int i;
        int i2;
        SpannableString spannableString;
        id6 id6Var2;
        eu7 eu7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        v06 v06Var;
        m3a m3aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        pt7 pt7Var2 = this.a;
        Activity parentActivity = pt7Var2.getParentActivity();
        ij7 ij7Var3 = new ij7(this, db7Var, characterStyle, (byte) 17);
        v06 L = v06.L(pt7Var2, id6Var);
        m3a e = e(L);
        boolean g = v11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            ij7Var = ij7Var3;
            z = true;
        } else {
            ij7Var = ij7Var3;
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
                i4 = 2131747433;
            } else {
                i4 = 2131747459;
            }
            String M0 = ki6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            pt7Var = pt7Var2;
            i = 2131232275;
            qf7 qf7Var = new qf7(this, z, z4, ij7Var, parentActivity, str, db7Var, characterStyle2, id6Var, arrayList);
            z3 = z;
            z2 = z4;
            ij7Var2 = ij7Var;
            activity = parentActivity;
            L.b(i3, M0, qf7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            ij7Var2 = ij7Var;
            activity = parentActivity;
            pt7Var = pt7Var2;
            i = 2131232275;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, ki6.M0(2131747435, null), new Runnable(this) {
                public final eu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            eu7 eu7Var2 = this.b;
                            boolean R2 = eu7Var2.a().R2(true);
                            ij7 ij7Var4 = ij7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                ij7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, eu7Var2.b, str2, true, new wv0((Object) eu7Var2, str2, (Object) ij7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            eu7 eu7Var3 = this.b;
                            boolean R22 = eu7Var3.a().R2(false);
                            ij7 ij7Var5 = ij7Var2;
                            String str3 = str;
                            if (R22) {
                                ij7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            cyb cybVar = eu7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, cybVar, str3, false, new p(eu7Var3, str3, ij7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231933, ki6.M0(2131747433, null), new Runnable(this) {
                public final eu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            eu7 eu7Var2 = this.b;
                            boolean R2 = eu7Var2.a().R2(true);
                            ij7 ij7Var4 = ij7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                ij7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, eu7Var2.b, str2, true, new wv0((Object) eu7Var2, str2, (Object) ij7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            eu7 eu7Var3 = this.b;
                            boolean R22 = eu7Var3.a().R2(false);
                            ij7 ij7Var5 = ij7Var2;
                            String str3 = str;
                            if (R22) {
                                ij7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            cyb cybVar = eu7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, cybVar, str3, false, new p(eu7Var3, str3, ij7Var5, activity3));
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
        L.b(2131232113, ki6.M0(i2, null), new pb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (pt7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232530, ki6.M0(2131742398, null), new zt7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof qic) {
            String d = v11.d(((qic) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            id6Var2 = id6Var;
            eu7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            v06Var = L;
            m3aVar = e;
            eu7Var.h(m3aVar, v06Var, id6Var2, characterStyle3, spannableString2);
        }
        id6Var2 = id6Var;
        eu7Var = this;
        characterStyle3 = characterStyle2;
        v06Var = L;
        m3aVar = e;
        spannableString2 = spannableString3;
        eu7Var.h(m3aVar, v06Var, id6Var2, characterStyle3, spannableString2);
    }

    public final void l(id6 id6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(id6Var, characterStyle);
        pt7 pt7Var = this.a;
        by2 r = by2.r(pt7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(yf8.i(str, false));
        wa5 wa5Var = new wa5(this, id6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                wa5Var.a(X1);
                return;
            } else {
                pt7Var.getMessagesStorage().a.b(new ij7(this, tL_contact, wa5Var, (byte) 18));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pt7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = yf8.i(str, false);
        d.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new zc5(this, d, wa5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(id6 id6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        aga agaVar = new aga(this, id6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            hu1 d = d(id6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new wn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new xn1(this, zArr, d, userArr, agaVar, (byte) 8), str);
            return;
        }
        agaVar.run();
    }
}
