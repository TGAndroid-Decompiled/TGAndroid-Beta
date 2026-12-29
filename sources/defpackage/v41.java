package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class v41 {
    public final e a;
    public final FrameLayout b;
    public final ule c;

    public v41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            this.a = null;
            tg8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static o41 A(e eVar, boolean z, ule uleVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, uleVar);
    }

    public static o41 B(e eVar, boolean z, ww6 ww6Var, rn1 rn1Var, ule uleVar) {
        int i;
        String str;
        int i2;
        int i3;
        v31 v31Var = new v31(eVar.getParentActivity(), uleVar);
        if (z) {
            i = 2131624071;
        } else {
            i = 2131624077;
        }
        v31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = v31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748150;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748067;
        }
        textView.setText(fj6.M0(i2, str));
        if (!z) {
            m41 m41Var = new m41(uleVar, eVar.getParentActivity(), true);
            m41Var.b = ww6Var;
            m41Var.c = rn1Var;
            v31Var.setButton(m41Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return o41.g(eVar, v31Var, i3);
    }

    public static o41 C(String str, e eVar) {
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        v31Var.h(2131624065, "Shield");
        y69.q("UserSetAsAdminHint", null, 2131743095, new Object[]{str}, v31Var.b);
        return o41.g(eVar, v31Var, 1500);
    }

    public static o41 D(e eVar, k2d k2dVar, String str) {
        String str2;
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        v31Var.h(2131624066, "Hand");
        if (k2dVar.deleted) {
            str2 = fj6.a0("HiddenName", null, 2131748970, new Object[0]);
        } else {
            str2 = k2dVar.first_name;
        }
        y69.q("UserRemovedFromChatHint", null, 2131743146, new Object[]{str2, str}, v31Var.b);
        return o41.g(eVar, v31Var, 1500);
    }

    public static o41 F(FrameLayout frameLayout, boolean z) {
        u41 u41Var;
        v41 v41Var = new v41(frameLayout, null);
        if (z) {
            u41Var = u41.h;
        } else {
            u41Var = u41.e;
        }
        return v41Var.m(u41Var, 1, -115203550, -1, null);
    }

    public static o41 S(int i, ule uleVar, e eVar) {
        String M0;
        v31 v31Var = new v31(eVar.getParentActivity(), uleVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = fj6.M0(2131744770, null);
                z = false;
            } else {
                s98.d();
                return null;
            }
        } else {
            M0 = fj6.M0(2131744768, null);
        }
        if (z) {
            v31Var.h(2131624214, new String[0]);
        } else {
            v31Var.h(2131624213, new String[0]);
        }
        v31Var.b.setText(M0);
        return o41.g(eVar, v31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return fj6.M0(2131749615, null);
        }
        if (!"COLLECTIBLE_INVALID".equals(str) && !"COLLECTIBLE_NOT_FOUND".equals(str)) {
            return fj6.a0(null, null, 2131743293, str);
        }
        return fj6.M0(2131750437, null);
    }

    public static v41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new v41(i31.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        if (dialog instanceof dz0) {
            return new v41(((dz0) dialog).c, T.getResourceProvider());
        }
        if (dialog instanceof xz) {
            return new v41(((xz) dialog).b, T.getResourceProvider());
        }
        return b0(T);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static v41 a0(FrameLayout frameLayout, ule uleVar) {
        return new v41(frameLayout, uleVar);
    }

    public static v41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new v41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.K1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static o41 d(e eVar, boolean z) {
        String M0;
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            v31Var.h(2131624066, "Hand");
            M0 = fj6.M0(2131743176, null);
        } else {
            v31Var.h(2131624075, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = fj6.M0(2131743090, null);
        }
        v31Var.b.setText(nm.X2(M0));
        return o41.g(eVar, v31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, ule uleVar) {
        if (!LaunchActivity.K1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        o41 t = new v41(frameLayout, uleVar).t(W(str), null);
        t.s = false;
        t.j();
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.K1) {
            if (tL_error != null && tL_error.code == 406) {
                return;
            }
            Y().t(W(tL_error.text), null).j();
        }
    }

    public static o41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static o41 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751335;
            } else {
                i3 = 2131751333;
            }
            M0 = fj6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751336;
            } else {
                i = 2131751334;
            }
            M0 = fj6.M0(i, null);
        }
        v31Var.b.setText(nm.X2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        v31Var.h(i2, new String[0]);
        return o41.g(eVar, v31Var, 5000);
    }

    public static o41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, og2 og2Var) {
        v31 v31Var;
        ule uleVar;
        boolean z2;
        a21 a21Var;
        int i6;
        SpannableStringBuilder X2;
        o41 g;
        ule uleVar2;
        int i7;
        int i8;
        sd sdVar;
        if (t9f.h(t9f.w0).p() && eVar != null && i <= 1 && j == t9f.h(t9f.w0).n && !z) {
            v31Var = new z31(i2, eVar);
        } else {
            if (eVar != null) {
                uleVar = eVar.getResourceProvider();
            } else {
                uleVar = null;
            }
            v31Var = new v31(i3, i4, uleVar, context);
        }
        v31 v31Var2 = v31Var;
        if (og2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (og2Var != null) {
            a21Var = new a21(zArr, og2Var, (byte) 3);
        } else {
            a21Var = null;
        }
        if (i <= 1) {
            if (j == t9f.h(t9f.w0).n) {
                if (i2 <= 1) {
                    String M0 = fj6.M0(2131750378, null);
                    if (z) {
                        sdVar = new sd((byte) 16);
                    } else {
                        sdVar = new sd((byte) 15);
                    }
                    X2 = nm.S2(M0, -1, 2, sdVar, null);
                } else {
                    X2 = nm.S2(fj6.M0(2131750371, null), -1, 2, new sd((byte) 15), null);
                }
                v31Var2.g(2131624202, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                og2 og2Var2 = new og2(a21Var, eVar, j, (byte) 12);
                boolean y = gj3.y(j);
                int i9 = t9f.w0;
                if (y) {
                    bxb O0 = mk7.w1(i9).O0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            X2 = nm.S2(fj6.a0(null, null, 2131750382, O0.title), -1, 2, og2Var2, null);
                        } else {
                            X2 = nm.X2(fj6.a0(null, null, 2131750382, O0.title));
                        }
                    } else if (eVar != null) {
                        X2 = nm.S2(fj6.a0(null, null, 2131750375, O0.title), -1, 2, og2Var2, null);
                    } else {
                        X2 = nm.X2(fj6.a0(null, null, 2131750375, O0.title));
                    }
                } else {
                    k2d b2 = mk7.w1(i9).b2(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750376;
                        } else {
                            i8 = 2131750377;
                        }
                        if (eVar != null) {
                            X2 = nm.S2(fj6.a0(null, null, i8, faf.k(b2, true)), -1, 2, og2Var2, null);
                        } else {
                            X2 = nm.X2(fj6.a0(null, null, i8, faf.k(b2, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750369;
                        } else {
                            i7 = 2131750370;
                        }
                        if (eVar != null) {
                            X2 = nm.S2(fj6.a0(null, null, i7, faf.k(b2, true)), -1, 2, og2Var2, null);
                        } else {
                            X2 = nm.X2(fj6.a0(null, null, i7, faf.k(b2, true)));
                        }
                    }
                }
                v31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                X2 = nm.X2(fj6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                X2 = nm.X2(fj6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            v31Var2.g(2131624029, 30, 30, new String[0]);
        }
        v31Var2.b.setText(X2);
        if (z2) {
            Context context2 = v31Var2.getContext();
            if (eVar != null) {
                uleVar2 = eVar.getResourceProvider();
            } else {
                uleVar2 = null;
            }
            m41 m41Var = new m41(uleVar2, context2, true, true);
            m41Var.b = null;
            m41Var.c = a21Var;
            v31Var2.setButton(m41Var);
        }
        v31Var2.postDelayed(new p41(v31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = o41.f(frameLayout, v31Var2, i5);
        } else if (eVar != null) {
            g = o41.g(eVar, v31Var2, i5);
        } else {
            s98.d();
            return null;
        }
        if (v31Var2 instanceof z31) {
            v31Var2.b.setSingleLine(false);
            v31Var2.b.setMaxLines(i6);
            ((z31) v31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.o41 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):o41");
    }

    public static defpackage.o41 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.ule r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v41.z(org.telegram.ui.ActionBar.e, int, int, ule):o41");
    }

    public final o41 E(ule uleVar) {
        v31 v31Var = new v31(X(), uleVar);
        v31Var.h(2131623982, new String[0]);
        v31Var.b.setText(fj6.M0(2131745751, null));
        return b(v31Var, 1500);
    }

    public final o41 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        v31 v31Var = new v31(X(), this.c);
        v31Var.g(i, 36, 36, new String[0]);
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            if (charSequence instanceof SpannableStringBuilder) {
                spannableStringBuilder = (SpannableStringBuilder) charSequence;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(charSequence);
            }
            int i4 = 0;
            for (int indexOf = charSequence2.indexOf(10); indexOf >= 0 && indexOf < charSequence.length(); indexOf = charSequence2.indexOf(10, indexOf + 1)) {
                if (i4 >= i2) {
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) " ");
                }
                i4++;
            }
            charSequence = spannableStringBuilder;
        }
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(i2);
        v31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(v31Var, i3);
    }

    public final o41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final o41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        l41 l41Var = new l41(X(), this.c);
        l41Var.g(i, 36, 36, new String[0]);
        l41Var.b.setText(charSequence);
        l41Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(l41Var, i2);
    }

    public final o41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        if (i != 0) {
            v31Var.g(i, 36, 36, new String[0]);
        } else {
            v31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) v31Var.b.getLayoutParams()).leftMargin = nm.M(16.0f);
        }
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setTextDirection(5);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        v31Var.b.setText(charSequence);
        m41 m41Var = new m41(uleVar, X(), true, z);
        m41Var.e(str);
        m41Var.b = runnable;
        v31Var.setButton(m41Var);
        return b(v31Var, i2);
    }

    public final o41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final o41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        ule uleVar = this.c;
        l41 l41Var = new l41(X, uleVar);
        l41Var.g(i, 36, 36, new String[0]);
        l41Var.b.setText(str);
        l41Var.c.setText(charSequence);
        m41 m41Var = new m41(uleVar, X(), true);
        m41Var.e(str2);
        m41Var.b = runnable;
        l41Var.setButton(m41Var);
        return b(l41Var, 5000);
    }

    public final o41 M(Drawable drawable, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        lc9 lc9Var = v31Var.a;
        lc9Var.setImageDrawable(drawable);
        if (drawable instanceof ge8) {
            ((ge8) drawable).e(lc9Var);
        }
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, 2750);
    }

    public final o41 N(String str, String str2) {
        l41 l41Var = new l41(X(), this.c);
        l41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) l41Var.d.getLayoutParams()).setMarginStart(nm.M(10.0f));
        l41Var.b.setText(str);
        l41Var.c.setText(str2);
        return b(l41Var, 5000);
    }

    public final o41 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new o41();
        }
        k41 k41Var = new k41(X(), this.c);
        TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(28.0f), true, null, false);
        au5 c = au5.c(pg4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        au5 c2 = au5.c(y, document);
        cg0 cg0Var = k41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = k41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(nm.o());
        TextView textView2 = k41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(k41Var, i);
    }

    public final o41 P(int i, CharSequence charSequence) {
        int i2;
        v31 v31Var = new v31(X(), this.c);
        v31Var.g(i, 36, 36, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(v31Var, i2);
    }

    public final o41 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        v31 v31Var = new v31(X(), this.c);
        v31Var.g(i, i2, i2, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(v31Var, i3);
    }

    public final o41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new o41();
        }
        k41 k41Var = new k41(X(), this.c);
        TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(28.0f), true, null, false);
        au5 c = au5.c(pg4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        au5 c2 = au5.c(y, document);
        cg0 cg0Var = k41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = k41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        k41Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(k41Var, i);
    }

    public final o41 T(String str) {
        v31 v31Var = new v31(X(), null);
        v31Var.h(2131623990, new String[0]);
        v31Var.b.setText(str);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, 1500);
    }

    public final o41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        v31Var.b.setText(str);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        v31Var.setTimer();
        m41 m41Var = new m41(uleVar, X(), true, z);
        m41Var.e(fj6.M0(2131743300, null));
        m41Var.b = runnable;
        m41Var.c = runnable2;
        v31Var.setButton(m41Var);
        return b(v31Var, 5000);
    }

    public final o41 V(List list, CharSequence charSequence, CharSequence charSequence2, c57 c57Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        ule uleVar = this.c;
        n41 n41Var = new n41(uleVar, X, z);
        ie0 ie0Var = n41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    ie0Var.setCount(i4);
                    ie0Var.b(i, t9f.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                ie0Var.setTranslationX(nm.M(4.0f));
                ie0Var.setScaleX(1.2f);
                ie0Var.setScaleY(1.2f);
            } else {
                ie0Var.setScaleX(1.0f);
                ie0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        ie0Var.a(false);
        od6 od6Var = n41Var.b;
        if (charSequence2 != null) {
            od6Var.setSingleLine(true);
            od6Var.setMaxLines(1);
            od6Var.setText(charSequence);
            od6 od6Var2 = n41Var.c;
            od6Var2.setText(charSequence2);
            od6Var2.setSingleLine(false);
            od6Var2.setMaxLines(3);
            LinearLayout linearLayout = n41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += nm.M(f);
                }
                if (fj6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            od6Var.setSingleLine(false);
            od6Var.setMaxLines(4);
            od6Var.setText(charSequence);
            if (od6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    od6Var.setTranslationY(-nm.M(1.0f));
                    M2 += nm.M(f);
                }
                if (fj6.a0) {
                    ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (c57Var != null) {
            m41 m41Var = new m41(uleVar, X(), true);
            m41Var.e(fj6.M0(2131743300, null));
            m41Var.b = (Runnable) c57Var.b;
            m41Var.c = (Runnable) c57Var.c;
            n41Var.setButton(m41Var);
        }
        return b(n41Var, 5000);
    }

    public final Context X() {
        Context context;
        e eVar = this.a;
        if (eVar != null) {
            context = eVar.getParentActivity();
            if (context == null && this.a.getLayoutContainer() != null) {
                context = this.a.getLayoutContainer().getContext();
            }
        } else {
            FrameLayout frameLayout = this.b;
            context = frameLayout != null ? frameLayout.getContext() : null;
        }
        if (context == null) {
            return a.b;
        }
        return context;
    }

    public final o41 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.K1) {
            return new o41();
        }
        if (tL_error == null) {
            return t(fj6.a0(null, null, 2131743294, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final o41 b(t31 t31Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return o41.g(eVar, t31Var, i);
        }
        return o41.f(this.b, t31Var, i);
    }

    public final o41 c(CharSequence charSequence) {
        if (X() == null) {
            return new o41();
        }
        v31 v31Var = new v31(X(), this.c);
        v31Var.h(2131624065, "Shield");
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        v31Var.b.setText(charSequence);
        return b(v31Var, 2750);
    }

    public final o41 e(boolean z) {
        String M0;
        v31 v31Var = new v31(X(), this.c);
        if (z) {
            v31Var.h(2131624066, "Hand");
            M0 = fj6.M0(2131743176, null);
        } else {
            v31Var.h(2131624075, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = fj6.M0(2131743090, null);
        }
        v31Var.b.setText(nm.X2(M0));
        return b(v31Var, 1500);
    }

    public final o41 f(int i, Runnable runnable) {
        v31 v31Var = new v31(X(), null);
        v31Var.h(2131623970, new String[0]);
        String G = fj6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(nm.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new cm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        v31Var.b.setText(valueOf);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        return b(v31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.K1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            o41 t = t(fj6.a0(null, null, 2131743294, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        o41 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final o41 g(String str, ArrayList arrayList) {
        ie0 ie0Var;
        n41 n41Var = new n41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            ie0Var = n41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                ie0Var.setCount(i3);
                ie0Var.b(i2, t9f.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            ie0Var.setTranslationX(nm.M(4.0f));
            ie0Var.setScaleX(1.2f);
            ie0Var.setScaleY(1.2f);
        } else {
            ie0Var.setScaleX(1.0f);
            ie0Var.setScaleY(1.0f);
        }
        ie0Var.a(false);
        od6 od6Var = n41Var.b;
        od6Var.setSingleLine(false);
        od6Var.setMaxLines(2);
        od6Var.setText(str);
        if (od6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = nm.M(74 - ((3 - i2) * 12));
            if (fj6.a0) {
                ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (fj6.a0) {
            ie0Var.setTranslationX(nm.M(32 - ((i2 - 1) * 12)));
        }
        return b(n41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                o41 t = t(fj6.a0(null, null, 2131743294, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                o41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final o41 h(TLRPC.Document document, final int i, final ubf ubfVar) {
        SpannableStringBuilder spannableStringBuilder;
        xh6 xh6Var;
        oac oacVar;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder X2;
        final oac n1 = dc7.n1(document);
        if (n1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet o0 = zz6.e0(t9f.w0).o0(n1, true);
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                X2 = nm.X2(fj6.a0("TopicContainsEmojiPackSingle", null, 2131743439, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    X2 = nm.X2(fj6.a0("StoryContainsEmojiPackSingle", null, 2131744115, str));
                } else {
                    X2 = nm.X2(fj6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str));
                }
            }
            return r(document, X2, fj6.M0(2131742974, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    oac oacVar2 = n1;
                    ubf ubfVar2 = ubfVar;
                    switch (b) {
                        case 0:
                            ubfVar2.a(oacVar2);
                            return;
                        default:
                            ubfVar2.a(oacVar2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.a0("TopicContainsEmojiPackSingle", null, 2131743439, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.a0("StoryContainsEmojiPackSingle", null, 2131744115, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.a0("MessageContainsEmojiPackSingle", null, 2131748202, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        ule uleVar = this.c;
        if (indexOf >= 0) {
            xh6Var = new xh6(null, nm.M(100.0f), nm.M(2.0f), uleVar);
            spannableStringBuilder.setSpan(xh6Var, indexOf, indexOf + 11, 33);
            int i2 = yle.qj;
            xh6Var.a(so2.p(yle.u0(i2, uleVar), 32), so2.p(yle.u0(i2, uleVar), 72));
        } else {
            xh6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = fj6.M0(2131742974, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                oac oacVar2 = n1;
                ubf ubfVar2 = ubfVar;
                switch (b) {
                    case 0:
                        ubfVar2.a(oacVar2);
                        return;
                    default:
                        ubfVar2.a(oacVar2);
                        return;
                }
            }
        };
        Context X = X();
        ?? v31Var = new v31(X, uleVar);
        od6 od6Var = new od6(X, null);
        v31Var.d = od6Var;
        od6Var.setDisablePaddingsOffset(true);
        od6Var.setSingleLine();
        od6Var.setTypeface(Typeface.SANS_SERIF);
        od6Var.setTextSize(1, 15.0f);
        od6Var.setEllipsize(TextUtils.TruncateAt.END);
        od6Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        v31Var.b.setVisibility(8);
        v31Var.addView(od6Var, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = yle.qj;
        v31Var.setTextColor(v31Var.getThemedColor(i3));
        if (dc7.P4(document)) {
            oacVar = n1;
            ane.s(v31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            oacVar = n1;
        }
        v31Var.i(document, new String[0]);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        od6Var.setText(spannableStringBuilder);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setSingleLine(false);
        od6Var.setMaxLines(3);
        m41 m41Var = new m41(uleVar, X(), true);
        m41Var.e(M0);
        m41Var.b = runnable;
        v31Var.setButton(m41Var);
        final o41 b = b(v31Var, 2750);
        if (xh6Var != null) {
            t31 t31Var = b.e;
            if (t31Var instanceof u31) {
                xh6Var.b = ((u31) t31Var).d;
            }
        }
        zz6.e0(t9f.w0).n0(oacVar, null, false, false, new ubf() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = nm.X2(fj6.a0("TopicContainsEmojiPackSingle", null, 2131743439, str2));
                    } else if (b2 == 2) {
                        M02 = nm.X2(fj6.a0("StoryContainsEmojiPackSingle", null, 2131744115, str2));
                    } else {
                        M02 = nm.X2(fj6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str2));
                    }
                } else {
                    M02 = fj6.M0(2131754428, null);
                }
                nm.i3(new a21(b, M02, (byte) 2), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder S2;
        if (t9f.h(t9f.w0).p() && (eVar = this.a) != null) {
            z31 z31Var = new z31(i, eVar);
            if (j == t9f.h(t9f.w0).n) {
                if (i <= 1) {
                    S2 = nm.S2(fj6.M0(2131750378, null), -1, 2, new sd((byte) 15), null);
                } else {
                    S2 = nm.S2(fj6.M0(2131750371, null), -1, 2, new sd((byte) 15), null);
                }
                z31Var.g(2131624202, 36, 36, new String[0]);
                z31Var.b.setText(S2);
                z31Var.b.setSingleLine(false);
                z31Var.b.setMaxLines(2);
                o41 b = b(z31Var, 3500);
                z31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final o41 i(String str) {
        if (!nm.H3()) {
            return new o41();
        }
        v31 v31Var = new v31(X(), null);
        v31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        v31Var.b.setText(str);
        return b(v31Var, 1500);
    }

    public final o41 k(boolean z) {
        if (!nm.H3()) {
            return new o41();
        }
        ule uleVar = this.c;
        if (z) {
            l41 l41Var = new l41(X(), uleVar);
            l41Var.g(2131624361, 36, 36, "Wibe", "Circle");
            l41Var.b.setText(fj6.M0(2131748557, null));
            l41Var.c.setText(fj6.M0(2131748555, null));
            return b(l41Var, 2750);
        }
        v31 v31Var = new v31(X(), uleVar);
        v31Var.g(2131624361, 36, 36, "Wibe", "Circle");
        v31Var.b.setText(fj6.M0(2131748557, null));
        return b(v31Var, 1500);
    }

    public final o41 m(u41 u41Var, int i, int i2, int i3, ule uleVar) {
        v31 v31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            v31Var = new v31(i2, i3, uleVar, X());
        } else {
            v31Var = new v31(X(), uleVar);
        }
        t41 t41Var = u41Var.d;
        v31Var.h(t41Var.a, t41Var.b);
        TextView textView = v31Var.b;
        boolean z = u41Var.c;
        String str = u41Var.a;
        if (z) {
            M0 = fj6.G(i, str, new Object[0]);
        } else {
            M0 = fj6.M0(u41Var.b, str);
        }
        textView.setText(nm.S2(M0, -1, 0, new sd((byte) 14), null));
        byte b = u41Var.d.c;
        if (b != 0) {
            v31Var.setIconPaddingBottom(b);
        }
        return b(v31Var, 1500);
    }

    public final o41 n(u41 u41Var, int i, ule uleVar) {
        return m(u41Var, i, 0, 0, uleVar);
    }

    public final o41 o(u41 u41Var, ule uleVar) {
        return m(u41Var, 1, 0, 0, uleVar);
    }

    public final o41 p(long j, String str, String str2) {
        Context X = X();
        ule uleVar = this.c;
        j41 j41Var = new j41(X, uleVar);
        cn cnVar = new cn(1, t9f.w0, j);
        cg0 cg0Var = j41Var.a;
        cg0Var.setAnimatedEmojiDrawable(cnVar);
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(yle.u0(yle.A6, uleVar), PorterDuff.Mode.SRC_IN));
        j41Var.b.setText(str);
        j41Var.c.setText(str2);
        return b(j41Var, 2750);
    }

    public final o41 q(TLRPC.Document document, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        if (dc7.P4(document)) {
            ane.s(v31Var.a, yle.qj, null, PorterDuff.Mode.SRC_IN);
        }
        v31Var.i(document, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        return b(v31Var, 2750);
    }

    public final o41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        boolean P4 = dc7.P4(document);
        lc9 lc9Var = v31Var.a;
        if (P4) {
            ane.s(lc9Var, yle.qj, null, PorterDuff.Mode.SRC_IN);
        }
        v31Var.i(document, new String[0]);
        if (lc9Var.getImageReceiver() != null) {
            lc9Var.getImageReceiver().o0(nm.M(4.0f));
        }
        v31Var.b.setText(charSequence);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        m41 m41Var = new m41(uleVar, X(), true);
        m41Var.e(str);
        m41Var.b = runnable;
        v31Var.setButton(m41Var);
        return b(v31Var, 2750);
    }

    public final o41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        l41 l41Var = new l41(X(), this.c);
        boolean P4 = dc7.P4(document);
        lc9 lc9Var = l41Var.a;
        if (P4) {
            ane.s(lc9Var, yle.qj, null, PorterDuff.Mode.SRC_IN);
        }
        lc9Var.setAutoRepeat(true);
        lc9Var.g(36, 36, document);
        l41Var.b.setText(str);
        l41Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(l41Var, i);
    }

    public final o41 t(CharSequence charSequence, ule uleVar) {
        v31 v31Var = new v31(X(), uleVar);
        v31Var.h(2131623982, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, 1500);
    }

    public final o41 u(String str, String str2, ule uleVar) {
        l41 l41Var = new l41(X(), uleVar);
        l41Var.g(2131623982, 32, 32, new String[0]);
        l41Var.b.setText(str);
        l41Var.c.setText(str2);
        return b(l41Var, 1500);
    }

    public final o41 w(int i, CharSequence charSequence) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        v31Var.setBackground(yle.u0(yle.oj, uleVar), 12);
        v31Var.a.setImageResource(i);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setLines(2);
        v31Var.b.setMaxLines(4);
        TextView textView = v31Var.b;
        textView.setMaxWidth(an5.a(textView.getText(), v31Var.b.getPaint()));
        v31Var.b.setLineSpacing(nm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) v31Var.b.getLayoutParams()).rightMargin = nm.M(12.0f);
        v31Var.setWrapWidth();
        return b(v31Var, 5000);
    }

    public final o41 y(int i, TLRPC.Document document, mu muVar) {
        String M0;
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        v31Var.g(2131624298, 36, 36, new String[0]);
        v31Var.removeView(v31Var.b);
        mn mnVar = new mn(v31Var.getContext());
        v31Var.b = mnVar;
        mnVar.setTypeface(Typeface.SANS_SERIF);
        v31Var.b.setTextSize(1, 15.0f);
        v31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        v31Var.b.setPadding(0, 0, 0, nm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new nn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = v31Var.b;
        if (i > 1) {
            M0 = fj6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = fj6.M0(2131745407, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (muVar != null) {
            m41 m41Var = new m41(uleVar, X(), true);
            m41Var.e(fj6.M0(2131742974, null));
            m41Var.b = muVar;
            v31Var.setButton(m41Var);
        }
        v31Var.setTextColor(yle.u0(yle.qj, uleVar));
        v31Var.addView(v31Var.b, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(v31Var, 2750);
    }

    public v41(FrameLayout frameLayout, ule uleVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = uleVar;
    }
}
