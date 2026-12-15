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
public final class bu7 {
    public final mt7 a;
    public final yxb b;
    public final ts6 c;
    public hu1 d;

    public bu7(mt7 mt7Var, yxb yxbVar, ts6 ts6Var) {
        this.a = mt7Var;
        this.b = yxbVar;
        this.c = ts6Var;
    }

    public final lj7 a() {
        return lj7.s1(this.a.getCurrentAccount());
    }

    public final void b(ab7 ab7Var, jic jicVar) {
        if (ab7Var != null) {
            TLRPC.Message message = ab7Var.k;
            if (message == null || !message.noforwards) {
                lj7 a = a();
                if (a.m2(a.M0(Long.valueOf(-ab7.B0(ab7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        jicVar.a();
        m41.b0(this.a).i(hi6.M0(2131743750, null)).j();
    }

    public final boolean c(ab7 ab7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((ht7) this.c.b).X1(ab7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final hu1 d(fd6 fd6Var, CharacterStyle characterStyle) {
        hu1 hu1Var = this.d;
        if (hu1Var != null) {
            hu1Var.a(true);
            this.d = null;
        }
        if (fd6Var == null || characterStyle == null) {
            return null;
        }
        hu1 hu1Var2 = new hu1(fd6Var, characterStyle);
        this.d = hu1Var2;
        return hu1Var2;
    }

    public final j3a e(s06 s06Var) {
        j3a j3aVar = new j3a(this.a.getParentActivity(), this.b);
        s06Var.p = new ln1(j3aVar, (byte) 0);
        return j3aVar;
    }

    public final void f(fd6 fd6Var, ab7 ab7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof jic) {
                    b(ab7Var, (jic) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof nic) {
                    TLRPC.User X1 = a().X1(Utilities.A(((nic) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof ks4) {
                    ks4 ks4Var = (ks4) characterStyle;
                    j(fd6Var, ab7Var, arrayList, ks4Var, ks4Var.b);
                } else if (characterStyle instanceof kic) {
                    String url = ((kic) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(fd6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(fd6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(fd6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = v11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(fd6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, fd6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, fd6Var, false);
                            } else {
                                eVar.presentFragment(new dl5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(fd6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            v11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof mic) && !url2.startsWith("mailto:")) || bm.G3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!v11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, fd6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(fd6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, fd6 fd6Var, boolean z) {
        vwb vwbVar;
        mt7 mt7Var = this.a;
        boolean z2 = true;
        if (!z && !bm.G3(str)) {
            v11.s(mt7Var.getParentActivity(), Uri.parse(str), true, true, d(fd6Var, characterStyle));
        } else {
            dk.o0(mt7Var, str, true, true, true, (!(characterStyle instanceof mic) || (vwbVar = ((mic) characterStyle).a) == null || (vwbVar.a & 1024) == 0) ? false : false, d(fd6Var, characterStyle), null, this.b);
        }
    }

    public final void h(j3a j3aVar, s06 s06Var, fd6 fd6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        j3aVar.e(s06Var);
        int u0 = cyb.u0(cyb.X5, this.b);
        if (characterStyle != null && (layout = fd6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = fd6Var.getTotalPaddingLeft() - fd6Var.getScrollX();
                float totalPaddingTop = fd6Var.getTotalPaddingTop() - fd6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    vc6 vc6Var = new vc6(true);
                    vc6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, vc6Var);
                    RectF rectF2 = new RectF();
                    vc6Var.computeBounds(rectF2, true);
                    StaticLayout k5 = ab7.k5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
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
                ?? vc6Var2 = new vc6(true);
                vc6Var2.c = true;
                vc6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, vc6Var2);
                vc6Var2.a();
                RectF rectF3 = new RectF();
                vc6Var2.computeBounds(rectF3, true);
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
                    build = ab7.k5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(fd6Var.getLineSpacingExtra(), fd6Var.getLineSpacingMultiplier()).setIncludePad(fd6Var.getIncludeFontPadding()).setBreakStrategy(fd6Var.getBreakStrategy()).setHyphenationFrequency(fd6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                fd6Var.getLocationOnScreen(iArr);
                j3aVar.F = new h3a((vc6) vc6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((bm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                j3aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = bm.q;
                    if (rectF3.width() + f2 > point.x - bm.M(8.0f)) {
                        j3aVar.I -= (rectF3.width() + f2) - (point.x - bm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - bm.m) - bm.n) - bm.M(8.0f)) {
                        j3aVar.J -= (rectF3.height() + f3) - (((point.y - bm.m) - bm.n) - bm.M(8.0f));
                    }
                    if (rectF != null) {
                        j3aVar.K = rectF.width() / rectF3.width();
                        j3aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(j3aVar);
    }

    public final void i(fd6 fd6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(fd6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new ro0(this, d, fd6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(fd6 fd6Var, ab7 ab7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && ab7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(ab7Var));
            }
            mt7 mt7Var = this.a;
            long e = dlc.h(mt7Var.getCurrentAccount()).e();
            String A = hi6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            s06 L = s06.L(mt7Var, fd6Var);
            j3a e2 = e(L);
            L.b(2131232113, hi6.M0(2131745974, null), new yt7(this, e2, A, (byte) 3), false);
            L.b(2131232087, hi6.M0(2131745975, null), new zf7((Object) this, (Object) L, (Object) ab7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232272, hi6.M0(2131745973, null), new vn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, fd6Var, characterStyle, spannableString);
        }
    }

    public final void k(fd6 fd6Var, ab7 ab7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        fj7 fj7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final fj7 fj7Var2;
        final Activity activity;
        mt7 mt7Var;
        int i;
        int i2;
        SpannableString spannableString;
        fd6 fd6Var2;
        bu7 bu7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        s06 s06Var;
        j3a j3aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        mt7 mt7Var2 = this.a;
        Activity parentActivity = mt7Var2.getParentActivity();
        fj7 fj7Var3 = new fj7(this, ab7Var, characterStyle, (byte) 17);
        s06 L = s06.L(mt7Var2, fd6Var);
        j3a e = e(L);
        boolean g = v11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            fj7Var = fj7Var3;
            z = true;
        } else {
            fj7Var = fj7Var3;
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
            String M0 = hi6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            mt7Var = mt7Var2;
            i = 2131232275;
            nf7 nf7Var = new nf7(this, z, z4, fj7Var, parentActivity, str, ab7Var, characterStyle2, fd6Var, arrayList);
            z3 = z;
            z2 = z4;
            fj7Var2 = fj7Var;
            activity = parentActivity;
            L.b(i3, M0, nf7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            fj7Var2 = fj7Var;
            activity = parentActivity;
            mt7Var = mt7Var2;
            i = 2131232275;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, hi6.M0(2131747435, null), new Runnable(this) {
                public final bu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            bu7 bu7Var2 = this.b;
                            boolean R2 = bu7Var2.a().R2(true);
                            fj7 fj7Var4 = fj7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                fj7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, bu7Var2.b, str2, true, new wv0((Object) bu7Var2, str2, (Object) fj7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            bu7 bu7Var3 = this.b;
                            boolean R22 = bu7Var3.a().R2(false);
                            fj7 fj7Var5 = fj7Var2;
                            String str3 = str;
                            if (R22) {
                                fj7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            yxb yxbVar = bu7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, yxbVar, str3, false, new p(bu7Var3, str3, fj7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231933, hi6.M0(2131747433, null), new Runnable(this) {
                public final bu7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            bu7 bu7Var2 = this.b;
                            boolean R2 = bu7Var2.a().R2(true);
                            fj7 fj7Var4 = fj7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                fj7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, bu7Var2.b, str2, true, new wv0((Object) bu7Var2, str2, (Object) fj7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            bu7 bu7Var3 = this.b;
                            boolean R22 = bu7Var3.a().R2(false);
                            fj7 fj7Var5 = fj7Var2;
                            String str3 = str;
                            if (R22) {
                                fj7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            yxb yxbVar = bu7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, yxbVar, str3, false, new p(bu7Var3, str3, fj7Var5, activity3));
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
        L.b(2131232113, hi6.M0(i2, null), new pb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (mt7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232530, hi6.M0(2131742398, null), new wt7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof mic) {
            String d = v11.d(((mic) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            fd6Var2 = fd6Var;
            bu7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            s06Var = L;
            j3aVar = e;
            bu7Var.h(j3aVar, s06Var, fd6Var2, characterStyle3, spannableString2);
        }
        fd6Var2 = fd6Var;
        bu7Var = this;
        characterStyle3 = characterStyle2;
        s06Var = L;
        j3aVar = e;
        spannableString2 = spannableString3;
        bu7Var.h(j3aVar, s06Var, fd6Var2, characterStyle3, spannableString2);
    }

    public final void l(fd6 fd6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(fd6Var, characterStyle);
        mt7 mt7Var = this.a;
        by2 r = by2.r(mt7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(vf8.i(str, false));
        sa5 sa5Var = new sa5(this, fd6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                sa5Var.a(X1);
                return;
            } else {
                mt7Var.getMessagesStorage().a.b(new fj7(this, tL_contact, sa5Var, (byte) 18));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mt7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = vf8.i(str, false);
        d.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new wc5(this, d, sa5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(fd6 fd6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        xfa xfaVar = new xfa(this, fd6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            hu1 d = d(fd6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new wn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new xn1(this, zArr, d, userArr, xfaVar, (byte) 8), str);
            return;
        }
        xfaVar.run();
    }
}
