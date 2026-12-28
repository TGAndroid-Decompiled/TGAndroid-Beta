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
public final class u41 {
    public final e a;
    public final FrameLayout b;
    public final wie c;

    public u41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            this.a = null;
            bf8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static n41 A(e eVar, boolean z, wie wieVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, wieVar);
    }

    public static n41 B(e eVar, boolean z, qv6 qv6Var, qn1 qn1Var, wie wieVar) {
        int i;
        String str;
        int i2;
        int i3;
        u31 u31Var = new u31(eVar.getParentActivity(), wieVar);
        if (z) {
            i = 2131624071;
        } else {
            i = 2131624077;
        }
        u31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = u31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748183;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748100;
        }
        textView.setText(ki6.M0(i2, str));
        if (!z) {
            l41 l41Var = new l41(wieVar, eVar.getParentActivity(), true);
            l41Var.b = qv6Var;
            l41Var.c = qn1Var;
            u31Var.setButton(l41Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return n41.g(eVar, u31Var, i3);
    }

    public static n41 C(String str, e eVar) {
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        u31Var.h(2131624065, "Shield");
        g59.q("UserSetAsAdminHint", null, 2131743129, new Object[]{str}, u31Var.b);
        return n41.g(eVar, u31Var, 1500);
    }

    public static n41 D(e eVar, qzc qzcVar, String str) {
        String str2;
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        u31Var.h(2131624066, "Hand");
        if (qzcVar.deleted) {
            str2 = ki6.a0("HiddenName", null, 2131748970, new Object[0]);
        } else {
            str2 = qzcVar.first_name;
        }
        g59.q("UserRemovedFromChatHint", null, 2131743180, new Object[]{str2, str}, u31Var.b);
        return n41.g(eVar, u31Var, 1500);
    }

    public static n41 F(FrameLayout frameLayout, boolean z) {
        t41 t41Var;
        u41 u41Var = new u41(frameLayout, null);
        if (z) {
            t41Var = t41.h;
        } else {
            t41Var = t41.e;
        }
        return u41Var.m(t41Var, 1, -115203550, -1, null);
    }

    public static n41 S(int i, wie wieVar, e eVar) {
        String M0;
        u31 u31Var = new u31(eVar.getParentActivity(), wieVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = ki6.M0(2131744803, null);
                z = false;
            } else {
                q78.d();
                return null;
            }
        } else {
            M0 = ki6.M0(2131744801, null);
        }
        if (z) {
            u31Var.h(2131624214, new String[0]);
        } else {
            u31Var.h(2131624213, new String[0]);
        }
        u31Var.b.setText(M0);
        return n41.g(eVar, u31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return ki6.M0(2131749615, null);
        }
        if (!"COLLECTIBLE_INVALID".equals(str) && !"COLLECTIBLE_NOT_FOUND".equals(str)) {
            return ki6.a0(null, null, 2131743327, str);
        }
        return ki6.M0(2131750437, null);
    }

    public static u41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new u41(h31.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        if (dialog instanceof dz0) {
            return new u41(((dz0) dialog).c, T.getResourceProvider());
        }
        if (dialog instanceof xz) {
            return new u41(((xz) dialog).b, T.getResourceProvider());
        }
        return b0(T);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static u41 a0(FrameLayout frameLayout, wie wieVar) {
        return new u41(frameLayout, wieVar);
    }

    public static u41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new u41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.K1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static n41 d(e eVar, boolean z) {
        String M0;
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            u31Var.h(2131624066, "Hand");
            M0 = ki6.M0(2131743210, null);
        } else {
            u31Var.h(2131624075, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ki6.M0(2131743124, null);
        }
        u31Var.b.setText(nm.X2(M0));
        return n41.g(eVar, u31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, wie wieVar) {
        if (!LaunchActivity.K1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        n41 t = new u41(frameLayout, wieVar).t(W(str), null);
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

    public static n41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static n41 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        u31 u31Var = new u31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751335;
            } else {
                i3 = 2131751333;
            }
            M0 = ki6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751336;
            } else {
                i = 2131751334;
            }
            M0 = ki6.M0(i, null);
        }
        u31Var.b.setText(nm.X2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        u31Var.h(i2, new String[0]);
        return n41.g(eVar, u31Var, 5000);
    }

    public static n41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ng2 ng2Var) {
        u31 u31Var;
        wie wieVar;
        boolean z2;
        z11 z11Var;
        int i6;
        SpannableStringBuilder X2;
        n41 g;
        wie wieVar2;
        int i7;
        int i8;
        sd sdVar;
        if (b6f.h(b6f.w0).p() && eVar != null && i <= 1 && j == b6f.h(b6f.w0).n && !z) {
            u31Var = new y31(i2, eVar);
        } else {
            if (eVar != null) {
                wieVar = eVar.getResourceProvider();
            } else {
                wieVar = null;
            }
            u31Var = new u31(i3, i4, wieVar, context);
        }
        u31 u31Var2 = u31Var;
        if (ng2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (ng2Var != null) {
            z11Var = new z11(zArr, ng2Var, (byte) 3);
        } else {
            z11Var = null;
        }
        if (i <= 1) {
            if (j == b6f.h(b6f.w0).n) {
                if (i2 <= 1) {
                    String M0 = ki6.M0(2131750378, null);
                    if (z) {
                        sdVar = new sd((byte) 16);
                    } else {
                        sdVar = new sd((byte) 15);
                    }
                    X2 = nm.S2(M0, -1, 2, sdVar, null);
                } else {
                    X2 = nm.S2(ki6.M0(2131750371, null), -1, 2, new sd((byte) 15), null);
                }
                u31Var2.g(2131624202, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                ng2 ng2Var2 = new ng2(z11Var, eVar, j, (byte) 12);
                boolean y = fj3.y(j);
                int i9 = b6f.w0;
                if (y) {
                    tub O0 = gj7.w1(i9).O0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            X2 = nm.S2(ki6.a0(null, null, 2131750382, O0.title), -1, 2, ng2Var2, null);
                        } else {
                            X2 = nm.X2(ki6.a0(null, null, 2131750382, O0.title));
                        }
                    } else if (eVar != null) {
                        X2 = nm.S2(ki6.a0(null, null, 2131750375, O0.title), -1, 2, ng2Var2, null);
                    } else {
                        X2 = nm.X2(ki6.a0(null, null, 2131750375, O0.title));
                    }
                } else {
                    qzc b2 = gj7.w1(i9).b2(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750376;
                        } else {
                            i8 = 2131750377;
                        }
                        if (eVar != null) {
                            X2 = nm.S2(ki6.a0(null, null, i8, n6f.k(b2, true)), -1, 2, ng2Var2, null);
                        } else {
                            X2 = nm.X2(ki6.a0(null, null, i8, n6f.k(b2, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750369;
                        } else {
                            i7 = 2131750370;
                        }
                        if (eVar != null) {
                            X2 = nm.S2(ki6.a0(null, null, i7, n6f.k(b2, true)), -1, 2, ng2Var2, null);
                        } else {
                            X2 = nm.X2(ki6.a0(null, null, i7, n6f.k(b2, true)));
                        }
                    }
                }
                u31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                X2 = nm.X2(ki6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                X2 = nm.X2(ki6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            u31Var2.g(2131624029, 30, 30, new String[0]);
        }
        u31Var2.b.setText(X2);
        if (z2) {
            Context context2 = u31Var2.getContext();
            if (eVar != null) {
                wieVar2 = eVar.getResourceProvider();
            } else {
                wieVar2 = null;
            }
            l41 l41Var = new l41(wieVar2, context2, true, true);
            l41Var.b = null;
            l41Var.c = z11Var;
            u31Var2.setButton(l41Var);
        }
        u31Var2.postDelayed(new o41(u31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = n41.f(frameLayout, u31Var2, i5);
        } else if (eVar != null) {
            g = n41.g(eVar, u31Var2, i5);
        } else {
            q78.d();
            return null;
        }
        if (u31Var2 instanceof y31) {
            u31Var2.b.setSingleLine(false);
            u31Var2.b.setMaxLines(i6);
            ((y31) u31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.n41 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):n41");
    }

    public static defpackage.n41 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.wie r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u41.z(org.telegram.ui.ActionBar.e, int, int, wie):n41");
    }

    public final n41 E(wie wieVar) {
        u31 u31Var = new u31(X(), wieVar);
        u31Var.h(2131623982, new String[0]);
        u31Var.b.setText(ki6.M0(2131745784, null));
        return b(u31Var, 1500);
    }

    public final n41 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        u31 u31Var = new u31(X(), this.c);
        u31Var.g(i, 36, 36, new String[0]);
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
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(i2);
        u31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(u31Var, i3);
    }

    public final n41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final n41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        k41 k41Var = new k41(X(), this.c);
        k41Var.g(i, 36, 36, new String[0]);
        k41Var.b.setText(charSequence);
        k41Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(k41Var, i2);
    }

    public final n41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        if (i != 0) {
            u31Var.g(i, 36, 36, new String[0]);
        } else {
            u31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) u31Var.b.getLayoutParams()).leftMargin = nm.M(16.0f);
        }
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setTextDirection(5);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        u31Var.b.setText(charSequence);
        l41 l41Var = new l41(wieVar, X(), true, z);
        l41Var.e(str);
        l41Var.b = runnable;
        u31Var.setButton(l41Var);
        return b(u31Var, i2);
    }

    public final n41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final n41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        wie wieVar = this.c;
        k41 k41Var = new k41(X, wieVar);
        k41Var.g(i, 36, 36, new String[0]);
        k41Var.b.setText(str);
        k41Var.c.setText(charSequence);
        l41 l41Var = new l41(wieVar, X(), true);
        l41Var.e(str2);
        l41Var.b = runnable;
        k41Var.setButton(l41Var);
        return b(k41Var, 5000);
    }

    public final n41 M(Drawable drawable, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        sa9 sa9Var = u31Var.a;
        sa9Var.setImageDrawable(drawable);
        if (drawable instanceof nc8) {
            ((nc8) drawable).e(sa9Var);
        }
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, 2750);
    }

    public final n41 N(String str, String str2) {
        k41 k41Var = new k41(X(), this.c);
        k41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) k41Var.d.getLayoutParams()).setMarginStart(nm.M(10.0f));
        k41Var.b.setText(str);
        k41Var.c.setText(str2);
        return b(k41Var, 5000);
    }

    public final n41 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new n41();
        }
        j41 j41Var = new j41(X(), this.c);
        TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(28.0f), true, null, false);
        yt5 c = yt5.c(og4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        yt5 c2 = yt5.c(y, document);
        cg0 cg0Var = j41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = j41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(nm.o());
        TextView textView2 = j41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(j41Var, i);
    }

    public final n41 P(int i, CharSequence charSequence) {
        int i2;
        u31 u31Var = new u31(X(), this.c);
        u31Var.g(i, 36, 36, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(u31Var, i2);
    }

    public final n41 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        u31 u31Var = new u31(X(), this.c);
        u31Var.g(i, i2, i2, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(u31Var, i3);
    }

    public final n41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new n41();
        }
        j41 j41Var = new j41(X(), this.c);
        TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(28.0f), true, null, false);
        yt5 c = yt5.c(og4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        yt5 c2 = yt5.c(y, document);
        cg0 cg0Var = j41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = j41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        j41Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(j41Var, i);
    }

    public final n41 T(String str) {
        u31 u31Var = new u31(X(), null);
        u31Var.h(2131623990, new String[0]);
        u31Var.b.setText(str);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, 1500);
    }

    public final n41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        u31Var.b.setText(str);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        u31Var.setTimer();
        l41 l41Var = new l41(wieVar, X(), true, z);
        l41Var.e(ki6.M0(2131743334, null));
        l41Var.b = runnable;
        l41Var.c = runnable2;
        u31Var.setButton(l41Var);
        return b(u31Var, 5000);
    }

    public final n41 V(List list, CharSequence charSequence, CharSequence charSequence2, v37 v37Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        wie wieVar = this.c;
        m41 m41Var = new m41(wieVar, X, z);
        ie0 ie0Var = m41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    ie0Var.setCount(i4);
                    ie0Var.b(i, b6f.w0, tLObject);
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
        kd6 kd6Var = m41Var.b;
        if (charSequence2 != null) {
            kd6Var.setSingleLine(true);
            kd6Var.setMaxLines(1);
            kd6Var.setText(charSequence);
            kd6 kd6Var2 = m41Var.c;
            kd6Var2.setText(charSequence2);
            kd6Var2.setSingleLine(false);
            kd6Var2.setMaxLines(3);
            LinearLayout linearLayout = m41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += nm.M(f);
                }
                if (ki6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            kd6Var.setSingleLine(false);
            kd6Var.setMaxLines(4);
            kd6Var.setText(charSequence);
            if (kd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    kd6Var.setTranslationY(-nm.M(1.0f));
                    M2 += nm.M(f);
                }
                if (ki6.a0) {
                    ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (v37Var != null) {
            l41 l41Var = new l41(wieVar, X(), true);
            l41Var.e(ki6.M0(2131743334, null));
            l41Var.b = (Runnable) v37Var.b;
            l41Var.c = (Runnable) v37Var.c;
            m41Var.setButton(l41Var);
        }
        return b(m41Var, 5000);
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

    public final n41 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.K1) {
            return new n41();
        }
        if (tL_error == null) {
            return t(ki6.a0(null, null, 2131743328, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final n41 b(s31 s31Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return n41.g(eVar, s31Var, i);
        }
        return n41.f(this.b, s31Var, i);
    }

    public final n41 c(CharSequence charSequence) {
        if (X() == null) {
            return new n41();
        }
        u31 u31Var = new u31(X(), this.c);
        u31Var.h(2131624065, "Shield");
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        u31Var.b.setText(charSequence);
        return b(u31Var, 2750);
    }

    public final n41 e(boolean z) {
        String M0;
        u31 u31Var = new u31(X(), this.c);
        if (z) {
            u31Var.h(2131624066, "Hand");
            M0 = ki6.M0(2131743210, null);
        } else {
            u31Var.h(2131624075, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ki6.M0(2131743124, null);
        }
        u31Var.b.setText(nm.X2(M0));
        return b(u31Var, 1500);
    }

    public final n41 f(int i, Runnable runnable) {
        u31 u31Var = new u31(X(), null);
        u31Var.h(2131623970, new String[0]);
        String G = ki6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(nm.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new cm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        u31Var.b.setText(valueOf);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        return b(u31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.K1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            n41 t = t(ki6.a0(null, null, 2131743328, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        n41 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final n41 g(String str, ArrayList arrayList) {
        ie0 ie0Var;
        m41 m41Var = new m41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            ie0Var = m41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                ie0Var.setCount(i3);
                ie0Var.b(i2, b6f.w0, tLObject);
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
        kd6 kd6Var = m41Var.b;
        kd6Var.setSingleLine(false);
        kd6Var.setMaxLines(2);
        kd6Var.setText(str);
        if (kd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = nm.M(74 - ((3 - i2) * 12));
            if (ki6.a0) {
                ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ki6.a0) {
            ie0Var.setTranslationX(nm.M(32 - ((i2 - 1) * 12)));
        }
        return b(m41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                n41 t = t(ki6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                n41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final n41 h(TLRPC.Document document, final int i, final d8f d8fVar) {
        SpannableStringBuilder spannableStringBuilder;
        th6 th6Var;
        x7c x7cVar;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder X2;
        final x7c n1 = xa7.n1(document);
        if (n1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet o0 = sy6.e0(b6f.w0).o0(n1, true);
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                X2 = nm.X2(ki6.a0("TopicContainsEmojiPackSingle", null, 2131743473, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    X2 = nm.X2(ki6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str));
                } else {
                    X2 = nm.X2(ki6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str));
                }
            }
            return r(document, X2, ki6.M0(2131743009, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    x7c x7cVar2 = n1;
                    d8f d8fVar2 = d8fVar;
                    switch (b) {
                        case 0:
                            d8fVar2.a(x7cVar2);
                            return;
                        default:
                            d8fVar2.a(x7cVar2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(nm.X2(ki6.a0("TopicContainsEmojiPackSingle", null, 2131743473, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(nm.X2(ki6.a0("StoryContainsEmojiPackSingle", null, 2131744149, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(nm.X2(ki6.a0("MessageContainsEmojiPackSingle", null, 2131748235, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        wie wieVar = this.c;
        if (indexOf >= 0) {
            th6Var = new th6(null, nm.M(100.0f), nm.M(2.0f), wieVar);
            spannableStringBuilder.setSpan(th6Var, indexOf, indexOf + 11, 33);
            int i2 = aje.qj;
            th6Var.a(ro2.p(aje.u0(i2, wieVar), 32), ro2.p(aje.u0(i2, wieVar), 72));
        } else {
            th6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = ki6.M0(2131743009, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                x7c x7cVar2 = n1;
                d8f d8fVar2 = d8fVar;
                switch (b) {
                    case 0:
                        d8fVar2.a(x7cVar2);
                        return;
                    default:
                        d8fVar2.a(x7cVar2);
                        return;
                }
            }
        };
        Context X = X();
        ?? u31Var = new u31(X, wieVar);
        kd6 kd6Var = new kd6(X, null);
        u31Var.d = kd6Var;
        kd6Var.setDisablePaddingsOffset(true);
        kd6Var.setSingleLine();
        kd6Var.setTypeface(Typeface.SANS_SERIF);
        kd6Var.setTextSize(1, 15.0f);
        kd6Var.setEllipsize(TextUtils.TruncateAt.END);
        kd6Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        u31Var.b.setVisibility(8);
        u31Var.addView(kd6Var, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = aje.qj;
        u31Var.setTextColor(u31Var.getThemedColor(i3));
        if (xa7.O4(document)) {
            x7cVar = n1;
            cke.s(u31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            x7cVar = n1;
        }
        u31Var.i(document, new String[0]);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        kd6Var.setText(spannableStringBuilder);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setSingleLine(false);
        kd6Var.setMaxLines(3);
        l41 l41Var = new l41(wieVar, X(), true);
        l41Var.e(M0);
        l41Var.b = runnable;
        u31Var.setButton(l41Var);
        final n41 b = b(u31Var, 2750);
        if (th6Var != null) {
            s31 s31Var = b.e;
            if (s31Var instanceof t31) {
                th6Var.b = ((t31) s31Var).d;
            }
        }
        sy6.e0(b6f.w0).n0(x7cVar, null, false, false, new d8f() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = nm.X2(ki6.a0("TopicContainsEmojiPackSingle", null, 2131743473, str2));
                    } else if (b2 == 2) {
                        M02 = nm.X2(ki6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str2));
                    } else {
                        M02 = nm.X2(ki6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str2));
                    }
                } else {
                    M02 = ki6.M0(2131754428, null);
                }
                nm.i3(new z11(b, M02, (byte) 2), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder S2;
        if (b6f.h(b6f.w0).p() && (eVar = this.a) != null) {
            y31 y31Var = new y31(i, eVar);
            if (j == b6f.h(b6f.w0).n) {
                if (i <= 1) {
                    S2 = nm.S2(ki6.M0(2131750378, null), -1, 2, new sd((byte) 15), null);
                } else {
                    S2 = nm.S2(ki6.M0(2131750371, null), -1, 2, new sd((byte) 15), null);
                }
                y31Var.g(2131624202, 36, 36, new String[0]);
                y31Var.b.setText(S2);
                y31Var.b.setSingleLine(false);
                y31Var.b.setMaxLines(2);
                n41 b = b(y31Var, 3500);
                y31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final n41 i(String str) {
        if (!nm.H3()) {
            return new n41();
        }
        u31 u31Var = new u31(X(), null);
        u31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        u31Var.b.setText(str);
        return b(u31Var, 1500);
    }

    public final n41 k(boolean z) {
        if (!nm.H3()) {
            return new n41();
        }
        wie wieVar = this.c;
        if (z) {
            k41 k41Var = new k41(X(), wieVar);
            k41Var.g(2131624361, 36, 36, "Wibe", "Circle");
            k41Var.b.setText(ki6.M0(2131748560, null));
            k41Var.c.setText(ki6.M0(2131748558, null));
            return b(k41Var, 2750);
        }
        u31 u31Var = new u31(X(), wieVar);
        u31Var.g(2131624361, 36, 36, "Wibe", "Circle");
        u31Var.b.setText(ki6.M0(2131748560, null));
        return b(u31Var, 1500);
    }

    public final n41 m(t41 t41Var, int i, int i2, int i3, wie wieVar) {
        u31 u31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            u31Var = new u31(i2, i3, wieVar, X());
        } else {
            u31Var = new u31(X(), wieVar);
        }
        s41 s41Var = t41Var.d;
        u31Var.h(s41Var.a, s41Var.b);
        TextView textView = u31Var.b;
        boolean z = t41Var.c;
        String str = t41Var.a;
        if (z) {
            M0 = ki6.G(i, str, new Object[0]);
        } else {
            M0 = ki6.M0(t41Var.b, str);
        }
        textView.setText(nm.S2(M0, -1, 0, new sd((byte) 14), null));
        byte b = t41Var.d.c;
        if (b != 0) {
            u31Var.setIconPaddingBottom(b);
        }
        return b(u31Var, 1500);
    }

    public final n41 n(t41 t41Var, int i, wie wieVar) {
        return m(t41Var, i, 0, 0, wieVar);
    }

    public final n41 o(t41 t41Var, wie wieVar) {
        return m(t41Var, 1, 0, 0, wieVar);
    }

    public final n41 p(long j, String str, String str2) {
        Context X = X();
        wie wieVar = this.c;
        i41 i41Var = new i41(X, wieVar);
        cn cnVar = new cn(1, b6f.w0, j);
        cg0 cg0Var = i41Var.a;
        cg0Var.setAnimatedEmojiDrawable(cnVar);
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, wieVar), PorterDuff.Mode.SRC_IN));
        i41Var.b.setText(str);
        i41Var.c.setText(str2);
        return b(i41Var, 2750);
    }

    public final n41 q(TLRPC.Document document, CharSequence charSequence) {
        u31 u31Var = new u31(X(), this.c);
        if (xa7.O4(document)) {
            cke.s(u31Var.a, aje.qj, null, PorterDuff.Mode.SRC_IN);
        }
        u31Var.i(document, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        return b(u31Var, 2750);
    }

    public final n41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        boolean O4 = xa7.O4(document);
        sa9 sa9Var = u31Var.a;
        if (O4) {
            cke.s(sa9Var, aje.qj, null, PorterDuff.Mode.SRC_IN);
        }
        u31Var.i(document, new String[0]);
        if (sa9Var.getImageReceiver() != null) {
            sa9Var.getImageReceiver().o0(nm.M(4.0f));
        }
        u31Var.b.setText(charSequence);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        l41 l41Var = new l41(wieVar, X(), true);
        l41Var.e(str);
        l41Var.b = runnable;
        u31Var.setButton(l41Var);
        return b(u31Var, 2750);
    }

    public final n41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        k41 k41Var = new k41(X(), this.c);
        boolean O4 = xa7.O4(document);
        sa9 sa9Var = k41Var.a;
        if (O4) {
            cke.s(sa9Var, aje.qj, null, PorterDuff.Mode.SRC_IN);
        }
        sa9Var.setAutoRepeat(true);
        sa9Var.g(36, 36, document);
        k41Var.b.setText(str);
        k41Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(k41Var, i);
    }

    public final n41 t(CharSequence charSequence, wie wieVar) {
        u31 u31Var = new u31(X(), wieVar);
        u31Var.h(2131623982, new String[0]);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(2);
        return b(u31Var, 1500);
    }

    public final n41 u(String str, String str2, wie wieVar) {
        k41 k41Var = new k41(X(), wieVar);
        k41Var.g(2131623982, 32, 32, new String[0]);
        k41Var.b.setText(str);
        k41Var.c.setText(str2);
        return b(k41Var, 1500);
    }

    public final n41 w(int i, CharSequence charSequence) {
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        u31Var.setBackground(aje.u0(aje.oj, wieVar), 12);
        u31Var.a.setImageResource(i);
        u31Var.b.setText(charSequence);
        u31Var.b.setSingleLine(false);
        u31Var.b.setLines(2);
        u31Var.b.setMaxLines(4);
        TextView textView = u31Var.b;
        textView.setMaxWidth(ym5.a(textView.getText(), u31Var.b.getPaint()));
        u31Var.b.setLineSpacing(nm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) u31Var.b.getLayoutParams()).rightMargin = nm.M(12.0f);
        u31Var.setWrapWidth();
        return b(u31Var, 5000);
    }

    public final n41 y(int i, TLRPC.Document document, mu muVar) {
        String M0;
        Context X = X();
        wie wieVar = this.c;
        u31 u31Var = new u31(X, wieVar);
        u31Var.g(2131624298, 36, 36, new String[0]);
        u31Var.removeView(u31Var.b);
        mn mnVar = new mn(u31Var.getContext());
        u31Var.b = mnVar;
        mnVar.setTypeface(Typeface.SANS_SERIF);
        u31Var.b.setTextSize(1, 15.0f);
        u31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        u31Var.b.setPadding(0, 0, 0, nm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new nn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = u31Var.b;
        if (i > 1) {
            M0 = ki6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = ki6.M0(2131745440, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (muVar != null) {
            l41 l41Var = new l41(wieVar, X(), true);
            l41Var.e(ki6.M0(2131743009, null));
            l41Var.b = muVar;
            u31Var.setButton(l41Var);
        }
        u31Var.setTextColor(aje.u0(aje.qj, wieVar));
        u31Var.addView(u31Var.b, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(u31Var, 2750);
    }

    public u41(FrameLayout frameLayout, wie wieVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = wieVar;
    }
}
