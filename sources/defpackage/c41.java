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
public final class c41 {
    public final e a;
    public final FrameLayout b;
    public final hvb c;

    public c41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            this.a = null;
            wc8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.W0 : null;
            this.c = eVar.getLastStoryViewer().E;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static u31 A(e eVar, boolean z, hvb hvbVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, hvbVar);
    }

    public static u31 B(e eVar, boolean z, pt6 pt6Var, gn1 gn1Var, hvb hvbVar) {
        int i;
        String str;
        int i2;
        int i3;
        b31 b31Var = new b31(eVar.getParentActivity(), hvbVar);
        if (z) {
            i = 2131624055;
        } else {
            i = 2131624061;
        }
        b31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = b31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748287;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748209;
        }
        textView.setText(ag6.M0(i2, str));
        if (!z) {
            s31 s31Var = new s31(hvbVar, eVar.getParentActivity(), true);
            s31Var.b = pt6Var;
            s31Var.c = gn1Var;
            b31Var.setButton(s31Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return u31.g(eVar, b31Var, i3);
    }

    public static u31 C(String str, e eVar) {
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        b31Var.h(2131624049, "Shield");
        io9.q("UserSetAsAdminHint", null, 2131743276, new Object[]{str}, b31Var.b);
        return u31.g(eVar, b31Var, 1500);
    }

    public static u31 D(e eVar, TLRPC.User user, String str) {
        String str2;
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        b31Var.h(2131624050, "Hand");
        if (user.deleted) {
            str2 = ag6.a0("HiddenName", null, 2131749074, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        io9.q("UserRemovedFromChatHint", null, 2131743327, new Object[]{str2, str}, b31Var.b);
        return u31.g(eVar, b31Var, 1500);
    }

    public static u31 F(FrameLayout frameLayout, boolean z) {
        b41 b41Var;
        c41 c41Var = new c41(frameLayout, null);
        if (z) {
            b41Var = b41.h;
        } else {
            b41Var = b41.e;
        }
        return c41Var.m(b41Var, 1, -115203550, -1, null);
    }

    public static u31 S(int i, hvb hvbVar, e eVar) {
        String M0;
        b31 b31Var = new b31(eVar.getParentActivity(), hvbVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = ag6.M0(2131744948, null);
                z = false;
            } else {
                ab8.i();
                return null;
            }
        } else {
            M0 = ag6.M0(2131744946, null);
        }
        if (z) {
            b31Var.h(2131624199, new String[0]);
        } else {
            b31Var.h(2131624198, new String[0]);
        }
        b31Var.b.setText(M0);
        return u31.g(eVar, b31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return ag6.M0(2131749690, null);
        }
        return ag6.a0(null, null, 2131743474, str);
    }

    public static c41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new c41(n21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        if (dialog instanceof ly0) {
            return new c41(((ly0) dialog).c, S.getResourceProvider());
        }
        if (dialog instanceof xy) {
            return new c41(((xy) dialog).b, S.getResourceProvider());
        }
        return b0(S);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static c41 a0(FrameLayout frameLayout, hvb hvbVar) {
        return new c41(frameLayout, hvbVar);
    }

    public static c41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new c41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.E1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static u31 d(e eVar, boolean z) {
        String M0;
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            b31Var.h(2131624050, "Hand");
            M0 = ag6.M0(2131743357, null);
        } else {
            b31Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ag6.M0(2131743271, null);
        }
        b31Var.b.setText(pl.U2(M0));
        return u31.g(eVar, b31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, hvb hvbVar) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        u31 t = new c41(frameLayout, hvbVar).t(W(str), null);
        t.s = false;
        t.j();
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.E1) {
            if (tL_error != null && tL_error.code == 406) {
                return;
            }
            Y().t(W(tL_error.text), null).j();
        }
    }

    public static u31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static u31 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        b31 b31Var = new b31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751369;
            } else {
                i3 = 2131751367;
            }
            M0 = ag6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751370;
            } else {
                i = 2131751368;
            }
            M0 = ag6.M0(i, null);
        }
        b31Var.b.setText(pl.U2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        b31Var.h(i2, new String[0]);
        return u31.g(eVar, b31Var, 5000);
    }

    public static u31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, kg2 kg2Var) {
        b31 b31Var;
        hvb hvbVar;
        boolean z2;
        y31 y31Var;
        int i6;
        SpannableStringBuilder U2;
        u31 g;
        hvb hvbVar2;
        int i7;
        int i8;
        sc scVar;
        if (nic.h(nic.t0).p() && eVar != null && i <= 1 && j == nic.h(nic.t0).n && !z) {
            b31Var = new f31(i2, eVar);
        } else {
            if (eVar != null) {
                hvbVar = eVar.getResourceProvider();
            } else {
                hvbVar = null;
            }
            b31Var = new b31(i3, i4, hvbVar, context);
        }
        b31 b31Var2 = b31Var;
        if (kg2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (kg2Var != null) {
            y31Var = new y31(zArr, kg2Var, (byte) 0);
        } else {
            y31Var = null;
        }
        if (i <= 1) {
            if (j == nic.h(nic.t0).n) {
                if (i2 <= 1) {
                    String M0 = ag6.M0(2131750451, null);
                    if (z) {
                        scVar = new sc((byte) 16);
                    } else {
                        scVar = new sc((byte) 15);
                    }
                    U2 = pl.P2(M0, -1, 2, scVar, null);
                } else {
                    U2 = pl.P2(ag6.M0(2131750444, null), -1, 2, new sc((byte) 15), null);
                }
                b31Var2.g(2131624187, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                kg2 kg2Var2 = new kg2(y31Var, eVar, j, (byte) 12);
                boolean y = uh3.y(j);
                int i9 = nic.t0;
                if (y) {
                    TLRPC.Chat M02 = kh7.s1(i9).M0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            U2 = pl.P2(ag6.a0(null, null, 2131750455, M02.title), -1, 2, kg2Var2, null);
                        } else {
                            U2 = pl.U2(ag6.a0(null, null, 2131750455, M02.title));
                        }
                    } else if (eVar != null) {
                        U2 = pl.P2(ag6.a0(null, null, 2131750448, M02.title), -1, 2, kg2Var2, null);
                    } else {
                        U2 = pl.U2(ag6.a0(null, null, 2131750448, M02.title));
                    }
                } else {
                    TLRPC.User X1 = kh7.s1(i9).X1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750449;
                        } else {
                            i8 = 2131750450;
                        }
                        if (eVar != null) {
                            U2 = pl.P2(ag6.a0(null, null, i8, bjc.k(X1, true)), -1, 2, kg2Var2, null);
                        } else {
                            U2 = pl.U2(ag6.a0(null, null, i8, bjc.k(X1, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750442;
                        } else {
                            i7 = 2131750443;
                        }
                        if (eVar != null) {
                            U2 = pl.P2(ag6.a0(null, null, i7, bjc.k(X1, true)), -1, 2, kg2Var2, null);
                        } else {
                            U2 = pl.U2(ag6.a0(null, null, i7, bjc.k(X1, true)));
                        }
                    }
                }
                b31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                U2 = pl.U2(ag6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                U2 = pl.U2(ag6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            b31Var2.g(2131624029, 30, 30, new String[0]);
        }
        b31Var2.b.setText(U2);
        if (z2) {
            Context context2 = b31Var2.getContext();
            if (eVar != null) {
                hvbVar2 = eVar.getResourceProvider();
            } else {
                hvbVar2 = null;
            }
            s31 s31Var = new s31(hvbVar2, context2, true, true);
            s31Var.b = null;
            s31Var.c = y31Var;
            b31Var2.setButton(s31Var);
        }
        b31Var2.postDelayed(new v31(b31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = u31.f(frameLayout, b31Var2, i5);
        } else if (eVar != null) {
            g = u31.g(eVar, b31Var2, i5);
        } else {
            ab8.i();
            return null;
        }
        if (b31Var2 instanceof f31) {
            b31Var2.b.setSingleLine(false);
            b31Var2.b.setMaxLines(i6);
            ((f31) b31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.u31 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):u31");
    }

    public static defpackage.u31 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.hvb r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.z(org.telegram.ui.ActionBar.e, int, int, hvb):u31");
    }

    public final u31 E(hvb hvbVar) {
        b31 b31Var = new b31(X(), hvbVar);
        b31Var.h(2131623982, new String[0]);
        b31Var.b.setText(ag6.M0(2131745894, null));
        return b(b31Var, 1500);
    }

    public final u31 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        b31 b31Var = new b31(X(), this.c);
        b31Var.g(i, 36, 36, new String[0]);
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
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(i2);
        b31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(b31Var, i3);
    }

    public final u31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final u31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        r31 r31Var = new r31(X(), this.c);
        r31Var.g(i, 36, 36, new String[0]);
        r31Var.b.setText(charSequence);
        r31Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(r31Var, i2);
    }

    public final u31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        if (i != 0) {
            b31Var.g(i, 36, 36, new String[0]);
        } else {
            b31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) b31Var.b.getLayoutParams()).leftMargin = pl.M(16.0f);
        }
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setTextDirection(5);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        b31Var.b.setText(charSequence);
        s31 s31Var = new s31(hvbVar, X(), true, z);
        s31Var.e(str);
        s31Var.b = runnable;
        b31Var.setButton(s31Var);
        return b(b31Var, i2);
    }

    public final u31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final u31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        hvb hvbVar = this.c;
        r31 r31Var = new r31(X, hvbVar);
        r31Var.g(i, 36, 36, new String[0]);
        r31Var.b.setText(str);
        r31Var.c.setText(charSequence);
        s31 s31Var = new s31(hvbVar, X(), true);
        s31Var.e(str2);
        s31Var.b = runnable;
        r31Var.setButton(s31Var);
        return b(r31Var, 5000);
    }

    public final u31 M(Drawable drawable, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        x89 x89Var = b31Var.a;
        x89Var.setImageDrawable(drawable);
        if (drawable instanceof ja8) {
            ((ja8) drawable).e(x89Var);
        }
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, 2750);
    }

    public final u31 N(String str, String str2) {
        r31 r31Var = new r31(X(), this.c);
        r31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) r31Var.d.getLayoutParams()).setMarginStart(pl.M(10.0f));
        r31Var.b.setText(str);
        r31Var.c.setText(str2);
        return b(r31Var, 5000);
    }

    public final u31 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new u31();
        }
        q31 q31Var = new q31(X(), this.c);
        TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(28.0f), true, null, false);
        lr5 c = lr5.c(ze4.x(document.thumbs, pl.M(28.0f), true, x, true), document);
        lr5 c2 = lr5.c(x, document);
        bf0 bf0Var = q31Var.a;
        bf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        bf0Var.getImageReceiver().q0(pl.M(5.0f));
        TextView textView = q31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(pl.o());
        TextView textView2 = q31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(q31Var, i);
    }

    public final u31 P(int i, CharSequence charSequence) {
        int i2;
        b31 b31Var = new b31(X(), this.c);
        b31Var.g(i, 36, 36, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(b31Var, i2);
    }

    public final u31 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        b31 b31Var = new b31(X(), this.c);
        b31Var.g(i, i2, i2, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(b31Var, i3);
    }

    public final u31 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new u31();
        }
        q31 q31Var = new q31(X(), this.c);
        TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(28.0f), true, null, false);
        lr5 c = lr5.c(ze4.x(document.thumbs, pl.M(28.0f), true, x, true), document);
        lr5 c2 = lr5.c(x, document);
        bf0 bf0Var = q31Var.a;
        bf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        bf0Var.getImageReceiver().q0(pl.M(5.0f));
        TextView textView = q31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        q31Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(q31Var, i);
    }

    public final u31 T(String str) {
        b31 b31Var = new b31(X(), null);
        b31Var.h(2131623990, new String[0]);
        b31Var.b.setText(str);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, 1500);
    }

    public final u31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        b31Var.b.setText(str);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        b31Var.setTimer();
        s31 s31Var = new s31(hvbVar, X(), true, z);
        s31Var.e(ag6.M0(2131743481, null));
        s31Var.b = runnable;
        s31Var.c = runnable2;
        b31Var.setButton(s31Var);
        return b(b31Var, 5000);
    }

    public final u31 V(List list, CharSequence charSequence, CharSequence charSequence2, y17 y17Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        hvb hvbVar = this.c;
        t31 t31Var = new t31(hvbVar, X, z);
        hd0 hd0Var = t31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    hd0Var.setCount(i4);
                    hd0Var.b(i, nic.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                hd0Var.setTranslationX(pl.M(4.0f));
                hd0Var.setScaleX(1.2f);
                hd0Var.setScaleY(1.2f);
            } else {
                hd0Var.setScaleX(1.0f);
                hd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        hd0Var.a(false);
        ya6 ya6Var = t31Var.b;
        if (charSequence2 != null) {
            ya6Var.setSingleLine(true);
            ya6Var.setMaxLines(1);
            ya6Var.setText(charSequence);
            ya6 ya6Var2 = t31Var.c;
            ya6Var2.setText(charSequence2);
            ya6Var2.setSingleLine(false);
            ya6Var2.setMaxLines(3);
            LinearLayout linearLayout = t31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = pl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += pl.M(f);
                }
                if (ag6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            ya6Var.setSingleLine(false);
            ya6Var.setMaxLines(4);
            ya6Var.setText(charSequence);
            if (ya6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = pl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    ya6Var.setTranslationY(-pl.M(1.0f));
                    M2 += pl.M(f);
                }
                if (ag6.a0) {
                    ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (y17Var != null) {
            s31 s31Var = new s31(hvbVar, X(), true);
            s31Var.e(ag6.M0(2131743481, null));
            s31Var.b = (Runnable) y17Var.b;
            s31Var.c = (Runnable) y17Var.c;
            t31Var.setButton(s31Var);
        }
        return b(t31Var, 5000);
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

    public final u31 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.E1) {
            return new u31();
        }
        if (tL_error == null) {
            return t(ag6.a0(null, null, 2131743475, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final u31 b(y21 y21Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return u31.g(eVar, y21Var, i);
        }
        return u31.f(this.b, y21Var, i);
    }

    public final u31 c(CharSequence charSequence) {
        if (X() == null) {
            return new u31();
        }
        b31 b31Var = new b31(X(), this.c);
        b31Var.h(2131624049, "Shield");
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        b31Var.b.setText(charSequence);
        return b(b31Var, 2750);
    }

    public final u31 e(boolean z) {
        String M0;
        b31 b31Var = new b31(X(), this.c);
        if (z) {
            b31Var.h(2131624050, "Hand");
            M0 = ag6.M0(2131743357, null);
        } else {
            b31Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = ag6.M0(2131743271, null);
        }
        b31Var.b.setText(pl.U2(M0));
        return b(b31Var, 1500);
    }

    public final u31 f(int i, Runnable runnable) {
        b31 b31Var = new b31(X(), null);
        b31Var.h(2131623970, new String[0]);
        String G = ag6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pl.U2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new el(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        b31Var.b.setText(valueOf);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        return b(b31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            u31 t = t(ag6.a0(null, null, 2131743475, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        u31 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final u31 g(String str, ArrayList arrayList) {
        hd0 hd0Var;
        t31 t31Var = new t31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            hd0Var = t31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                hd0Var.setCount(i3);
                hd0Var.b(i2, nic.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            hd0Var.setTranslationX(pl.M(4.0f));
            hd0Var.setScaleX(1.2f);
            hd0Var.setScaleY(1.2f);
        } else {
            hd0Var.setScaleX(1.0f);
            hd0Var.setScaleY(1.0f);
        }
        hd0Var.a(false);
        ya6 ya6Var = t31Var.b;
        ya6Var.setSingleLine(false);
        ya6Var.setMaxLines(2);
        ya6Var.setText(str);
        if (ya6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pl.M(74 - ((3 - i2) * 12));
            if (ag6.a0) {
                ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (ag6.a0) {
            hd0Var.setTranslationX(pl.M(32 - ((i2 - 1) * 12)));
        }
        return b(t31Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                u31 t = t(ag6.a0(null, null, 2131743475, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                u31 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final u31 h(TLRPC.Document document, final int i, final fkc fkcVar) {
        SpannableStringBuilder spannableStringBuilder;
        jf6 jf6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder U2;
        final TLRPC.InputStickerSet j1 = e97.j1(document);
        if (j1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet n0 = sw6.d0(nic.t0).n0(j1, true);
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                U2 = pl.U2(ag6.a0("TopicContainsEmojiPackSingle", null, 2131743620, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    U2 = pl.U2(ag6.a0("StoryContainsEmojiPackSingle", null, 2131744294, str));
                } else {
                    U2 = pl.U2(ag6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str));
                }
            }
            return r(document, U2, ag6.M0(2131743156, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = j1;
                    fkc fkcVar2 = fkcVar;
                    switch (b) {
                        case 0:
                            fkcVar2.a(inputStickerSet2);
                            return;
                        default:
                            fkcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.a0("TopicContainsEmojiPackSingle", null, 2131743620, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.a0("StoryContainsEmojiPackSingle", null, 2131744294, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(pl.U2(ag6.a0("MessageContainsEmojiPackSingle", null, 2131748339, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        hvb hvbVar = this.c;
        if (indexOf >= 0) {
            jf6Var = new jf6(null, pl.M(100.0f), pl.M(2.0f), hvbVar);
            spannableStringBuilder.setSpan(jf6Var, indexOf, indexOf + 11, 33);
            int i2 = lvb.yj;
            jf6Var.a(mo2.o(lvb.v0(i2, hvbVar), 32), mo2.o(lvb.v0(i2, hvbVar), 72));
        } else {
            jf6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = ag6.M0(2131743156, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = j1;
                fkc fkcVar2 = fkcVar;
                switch (b) {
                    case 0:
                        fkcVar2.a(inputStickerSet2);
                        return;
                    default:
                        fkcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? b31Var = new b31(X, hvbVar);
        ya6 ya6Var = new ya6(X, null);
        b31Var.d = ya6Var;
        ya6Var.setDisablePaddingsOffset(true);
        ya6Var.setSingleLine();
        ya6Var.setTypeface(Typeface.SANS_SERIF);
        ya6Var.setTextSize(1, 15.0f);
        ya6Var.setEllipsize(TextUtils.TruncateAt.END);
        ya6Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        b31Var.b.setVisibility(8);
        b31Var.addView(ya6Var, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = lvb.yj;
        b31Var.setTextColor(b31Var.getThemedColor(i3));
        if (e97.C4(document)) {
            inputStickerSet = j1;
            jwb.s(b31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = j1;
        }
        b31Var.i(document, new String[0]);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        ya6Var.setText(spannableStringBuilder);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setSingleLine(false);
        ya6Var.setMaxLines(3);
        s31 s31Var = new s31(hvbVar, X(), true);
        s31Var.e(M0);
        s31Var.b = runnable;
        b31Var.setButton(s31Var);
        final u31 b = b(b31Var, 2750);
        if (jf6Var != null) {
            y21 y21Var = b.e;
            if (y21Var instanceof z21) {
                jf6Var.b = ((z21) y21Var).d;
            }
        }
        sw6.d0(nic.t0).m0(inputStickerSet, null, false, false, new fkc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = pl.U2(ag6.a0("TopicContainsEmojiPackSingle", null, 2131743620, str2));
                    } else if (b2 == 2) {
                        M02 = pl.U2(ag6.a0("StoryContainsEmojiPackSingle", null, 2131744294, str2));
                    } else {
                        M02 = pl.U2(ag6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str2));
                    }
                } else {
                    M02 = ag6.M0(2131754428, null);
                }
                pl.f3(new x30(b, M02, (byte) 29), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder P2;
        if (nic.h(nic.t0).p() && (eVar = this.a) != null) {
            f31 f31Var = new f31(i, eVar);
            if (j == nic.h(nic.t0).n) {
                if (i <= 1) {
                    P2 = pl.P2(ag6.M0(2131750451, null), -1, 2, new sc((byte) 15), null);
                } else {
                    P2 = pl.P2(ag6.M0(2131750444, null), -1, 2, new sc((byte) 15), null);
                }
                f31Var.g(2131624187, 36, 36, new String[0]);
                f31Var.b.setText(P2);
                f31Var.b.setSingleLine(false);
                f31Var.b.setMaxLines(2);
                u31 b = b(f31Var, 3500);
                f31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final u31 i(String str) {
        if (!pl.E3()) {
            return new u31();
        }
        b31 b31Var = new b31(X(), null);
        b31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        b31Var.b.setText(str);
        return b(b31Var, 1500);
    }

    public final u31 k(boolean z) {
        if (!pl.E3()) {
            return new u31();
        }
        hvb hvbVar = this.c;
        if (z) {
            r31 r31Var = new r31(X(), hvbVar);
            r31Var.g(2131624343, 36, 36, "Wibe", "Circle");
            r31Var.b.setText(ag6.M0(2131748664, null));
            r31Var.c.setText(ag6.M0(2131748662, null));
            return b(r31Var, 2750);
        }
        b31 b31Var = new b31(X(), hvbVar);
        b31Var.g(2131624343, 36, 36, "Wibe", "Circle");
        b31Var.b.setText(ag6.M0(2131748664, null));
        return b(b31Var, 1500);
    }

    public final u31 m(b41 b41Var, int i, int i2, int i3, hvb hvbVar) {
        b31 b31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            b31Var = new b31(i2, i3, hvbVar, X());
        } else {
            b31Var = new b31(X(), hvbVar);
        }
        a41 a41Var = b41Var.d;
        b31Var.h(a41Var.a, a41Var.b);
        TextView textView = b31Var.b;
        boolean z = b41Var.c;
        String str = b41Var.a;
        if (z) {
            M0 = ag6.G(i, str, new Object[0]);
        } else {
            M0 = ag6.M0(b41Var.b, str);
        }
        textView.setText(pl.P2(M0, -1, 0, new sc((byte) 14), null));
        byte b = b41Var.d.c;
        if (b != 0) {
            b31Var.setIconPaddingBottom(b);
        }
        return b(b31Var, 1500);
    }

    public final u31 n(b41 b41Var, int i, hvb hvbVar) {
        return m(b41Var, i, 0, 0, hvbVar);
    }

    public final u31 o(b41 b41Var, hvb hvbVar) {
        return m(b41Var, 1, 0, 0, hvbVar);
    }

    public final u31 p(long j, String str, String str2) {
        Context X = X();
        hvb hvbVar = this.c;
        p31 p31Var = new p31(X, hvbVar);
        em emVar = new em(1, nic.t0, j);
        bf0 bf0Var = p31Var.a;
        bf0Var.setAnimatedEmojiDrawable(emVar);
        bf0Var.setEmojiColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.G6, hvbVar), PorterDuff.Mode.SRC_IN));
        p31Var.b.setText(str);
        p31Var.c.setText(str2);
        return b(p31Var, 2750);
    }

    public final u31 q(TLRPC.Document document, CharSequence charSequence) {
        b31 b31Var = new b31(X(), this.c);
        if (e97.C4(document)) {
            jwb.s(b31Var.a, lvb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        b31Var.i(document, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        return b(b31Var, 2750);
    }

    public final u31 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        boolean C4 = e97.C4(document);
        x89 x89Var = b31Var.a;
        if (C4) {
            jwb.s(x89Var, lvb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        b31Var.i(document, new String[0]);
        if (x89Var.getImageReceiver() != null) {
            x89Var.getImageReceiver().q0(pl.M(4.0f));
        }
        b31Var.b.setText(charSequence);
        b31Var.b.setTextSize(1, 14.0f);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(3);
        s31 s31Var = new s31(hvbVar, X(), true);
        s31Var.e(str);
        s31Var.b = runnable;
        b31Var.setButton(s31Var);
        return b(b31Var, 2750);
    }

    public final u31 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        r31 r31Var = new r31(X(), this.c);
        boolean C4 = e97.C4(document);
        x89 x89Var = r31Var.a;
        if (C4) {
            jwb.s(x89Var, lvb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        x89Var.setAutoRepeat(true);
        x89Var.g(36, 36, document);
        r31Var.b.setText(str);
        r31Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(r31Var, i);
    }

    public final u31 t(CharSequence charSequence, hvb hvbVar) {
        b31 b31Var = new b31(X(), hvbVar);
        b31Var.h(2131623982, new String[0]);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setMaxLines(2);
        return b(b31Var, 1500);
    }

    public final u31 u(String str, String str2, hvb hvbVar) {
        r31 r31Var = new r31(X(), hvbVar);
        r31Var.g(2131623982, 32, 32, new String[0]);
        r31Var.b.setText(str);
        r31Var.c.setText(str2);
        return b(r31Var, 1500);
    }

    public final u31 w(int i, CharSequence charSequence) {
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        b31Var.setBackground(lvb.v0(lvb.wj, hvbVar), 12);
        b31Var.a.setImageResource(i);
        b31Var.b.setText(charSequence);
        b31Var.b.setSingleLine(false);
        b31Var.b.setLines(2);
        b31Var.b.setMaxLines(4);
        TextView textView = b31Var.b;
        textView.setMaxWidth(ok5.a(textView.getText(), b31Var.b.getPaint()));
        b31Var.b.setLineSpacing(pl.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) b31Var.b.getLayoutParams()).rightMargin = pl.M(12.0f);
        b31Var.setWrapWidth();
        return b(b31Var, 5000);
    }

    public final u31 y(int i, TLRPC.Document document, ot otVar) {
        String M0;
        Context X = X();
        hvb hvbVar = this.c;
        b31 b31Var = new b31(X, hvbVar);
        b31Var.g(2131624283, 36, 36, new String[0]);
        b31Var.removeView(b31Var.b);
        om omVar = new om(b31Var.getContext());
        b31Var.b = omVar;
        omVar.setTypeface(Typeface.SANS_SERIF);
        b31Var.b.setTextSize(1, 15.0f);
        b31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        b31Var.b.setPadding(0, 0, 0, pl.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pl.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new pm(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = b31Var.b;
        if (i > 1) {
            M0 = ag6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = ag6.M0(2131745550, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (otVar != null) {
            s31 s31Var = new s31(hvbVar, X(), true);
            s31Var.e(ag6.M0(2131743156, null));
            s31Var.b = otVar;
            b31Var.setButton(s31Var);
        }
        b31Var.setTextColor(lvb.v0(lvb.yj, hvbVar));
        b31Var.addView(b31Var.b, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(b31Var, 2750);
    }

    public c41(FrameLayout frameLayout, hvb hvbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = hvbVar;
    }
}
