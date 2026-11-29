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
public final class d41 {
    public final e a;
    public final FrameLayout b;
    public final wqb c;

    public d41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().y()) {
            this.a = null;
            x88 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.S0 : null;
            this.c = eVar.getLastStoryViewer().E;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static v31 A(e eVar, boolean z, wqb wqbVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, wqbVar);
    }

    public static v31 B(e eVar, boolean z, er6 er6Var, fn1 fn1Var, wqb wqbVar) {
        int i;
        String str;
        int i2;
        int i3;
        c31 c31Var = new c31(eVar.getParentActivity(), wqbVar);
        if (z) {
            i = 2131624055;
        } else {
            i = 2131624061;
        }
        c31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = c31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748266;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748188;
        }
        textView.setText(nd6.M0(i2, str));
        if (!z) {
            t31 t31Var = new t31(wqbVar, eVar.getParentActivity(), true);
            t31Var.b = er6Var;
            t31Var.c = fn1Var;
            c31Var.setButton(t31Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return v31.g(eVar, c31Var, i3);
    }

    public static v31 C(String str, e eVar) {
        c31 c31Var = new c31(eVar.getParentActivity(), eVar.getResourceProvider());
        c31Var.h(2131624049, "Shield");
        mk9.r("UserSetAsAdminHint", null, 2131743303, new Object[]{str}, c31Var.b);
        return v31.g(eVar, c31Var, 1500);
    }

    public static v31 D(e eVar, TLRPC.User user, String str) {
        String str2;
        c31 c31Var = new c31(eVar.getParentActivity(), eVar.getResourceProvider());
        c31Var.h(2131624050, "Hand");
        if (user.deleted) {
            str2 = nd6.a0("HiddenName", null, 2131749050, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        mk9.r("UserRemovedFromChatHint", null, 2131743354, new Object[]{str2, str}, c31Var.b);
        return v31.g(eVar, c31Var, 1500);
    }

    public static v31 F(FrameLayout frameLayout, boolean z) {
        c41 c41Var;
        d41 d41Var = new d41(frameLayout, null);
        if (z) {
            c41Var = c41.h;
        } else {
            c41Var = c41.e;
        }
        return d41Var.m(c41Var, 1, -115203550, -1, null);
    }

    public static v31 S(int i, wqb wqbVar, e eVar) {
        String M0;
        c31 c31Var = new c31(eVar.getParentActivity(), wqbVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = nd6.M0(2131744972, null);
                z = false;
            } else {
                vr8.c();
                return null;
            }
        } else {
            M0 = nd6.M0(2131744970, null);
        }
        if (z) {
            c31Var.h(2131624197, new String[0]);
        } else {
            c31Var.h(2131624196, new String[0]);
        }
        c31Var.b.setText(M0);
        return v31.g(eVar, c31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return nd6.M0(2131749666, null);
        }
        return nd6.a0(null, null, 2131743501, str);
    }

    public static d41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new d41(o21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        if (dialog instanceof my0) {
            return new d41(((my0) dialog).c, S.getResourceProvider());
        }
        return b0(S);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static d41 a0(FrameLayout frameLayout, wqb wqbVar) {
        return new d41(frameLayout, wqbVar);
    }

    public static d41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new d41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.E1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static v31 d(e eVar, boolean z) {
        String M0;
        c31 c31Var = new c31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            c31Var.h(2131624050, "Hand");
            M0 = nd6.M0(2131743384, null);
        } else {
            c31Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = nd6.M0(2131743298, null);
        }
        c31Var.b.setText(hm.S2(M0));
        return v31.g(eVar, c31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, wqb wqbVar) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        v31 t = new d41(frameLayout, wqbVar).t(W(str), null);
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

    public static v31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static v31 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        c31 c31Var = new c31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751345;
            } else {
                i3 = 2131751343;
            }
            M0 = nd6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751346;
            } else {
                i = 2131751344;
            }
            M0 = nd6.M0(i, null);
        }
        c31Var.b.setText(hm.S2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        c31Var.h(i2, new String[0]);
        return v31.g(eVar, c31Var, 5000);
    }

    public static v31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ag2 ag2Var) {
        c31 c31Var;
        wqb wqbVar;
        boolean z2;
        z31 z31Var;
        int i6;
        SpannableStringBuilder S2;
        v31 g;
        wqb wqbVar2;
        int i7;
        int i8;
        kd kdVar;
        if (aec.h(aec.t0).p() && eVar != null && i <= 1 && j == aec.h(aec.t0).n && !z) {
            c31Var = new g31(i2, eVar);
        } else {
            if (eVar != null) {
                wqbVar = eVar.getResourceProvider();
            } else {
                wqbVar = null;
            }
            c31Var = new c31(i3, i4, wqbVar, context);
        }
        c31 c31Var2 = c31Var;
        if (ag2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (ag2Var != null) {
            z31Var = new z31(zArr, ag2Var, (byte) 1);
        } else {
            z31Var = null;
        }
        if (i <= 1) {
            if (j == aec.h(aec.t0).n) {
                if (i2 <= 1) {
                    String M0 = nd6.M0(2131750427, null);
                    if (z) {
                        kdVar = new kd((byte) 16);
                    } else {
                        kdVar = new kd((byte) 15);
                    }
                    S2 = hm.N2(M0, -1, 2, kdVar, null);
                } else {
                    S2 = hm.N2(nd6.M0(2131750420, null), -1, 2, new kd((byte) 15), null);
                }
                c31Var2.g(2131624185, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                ag2 ag2Var2 = new ag2(z31Var, eVar, j, (byte) 12);
                boolean y = fh3.y(j);
                int i9 = aec.t0;
                if (y) {
                    TLRPC.Chat N0 = ye7.t1(i9).N0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            S2 = hm.N2(nd6.a0(null, null, 2131750431, N0.title), -1, 2, ag2Var2, null);
                        } else {
                            S2 = hm.S2(nd6.a0(null, null, 2131750431, N0.title));
                        }
                    } else if (eVar != null) {
                        S2 = hm.N2(nd6.a0(null, null, 2131750424, N0.title), -1, 2, ag2Var2, null);
                    } else {
                        S2 = hm.S2(nd6.a0(null, null, 2131750424, N0.title));
                    }
                } else {
                    TLRPC.User Y1 = ye7.t1(i9).Y1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750425;
                        } else {
                            i8 = 2131750426;
                        }
                        if (eVar != null) {
                            S2 = hm.N2(nd6.a0(null, null, i8, nec.k(Y1, true)), -1, 2, ag2Var2, null);
                        } else {
                            S2 = hm.S2(nd6.a0(null, null, i8, nec.k(Y1, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750418;
                        } else {
                            i7 = 2131750419;
                        }
                        if (eVar != null) {
                            S2 = hm.N2(nd6.a0(null, null, i7, nec.k(Y1, true)), -1, 2, ag2Var2, null);
                        } else {
                            S2 = hm.S2(nd6.a0(null, null, i7, nec.k(Y1, true)));
                        }
                    }
                }
                c31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                S2 = hm.S2(nd6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                S2 = hm.S2(nd6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            c31Var2.g(2131624029, 30, 30, new String[0]);
        }
        c31Var2.b.setText(S2);
        if (z2) {
            Context context2 = c31Var2.getContext();
            if (eVar != null) {
                wqbVar2 = eVar.getResourceProvider();
            } else {
                wqbVar2 = null;
            }
            t31 t31Var = new t31(wqbVar2, context2, true, true);
            t31Var.b = null;
            t31Var.c = z31Var;
            c31Var2.setButton(t31Var);
        }
        c31Var2.postDelayed(new w31(c31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = v31.f(frameLayout, c31Var2, i5);
        } else if (eVar != null) {
            g = v31.g(eVar, c31Var2, i5);
        } else {
            vr8.c();
            return null;
        }
        if (c31Var2 instanceof g31) {
            c31Var2.b.setSingleLine(false);
            c31Var2.b.setMaxLines(i6);
            ((g31) c31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.v31 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):v31");
    }

    public static defpackage.v31 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.wqb r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d41.z(org.telegram.ui.ActionBar.e, int, int, wqb):v31");
    }

    public final v31 E(wqb wqbVar) {
        c31 c31Var = new c31(X(), wqbVar);
        c31Var.h(2131623982, new String[0]);
        c31Var.b.setText(nd6.M0(2131745917, null));
        return b(c31Var, 1500);
    }

    public final v31 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        c31 c31Var = new c31(X(), this.c);
        c31Var.g(i, 36, 36, new String[0]);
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
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(i2);
        c31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(c31Var, i3);
    }

    public final v31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final v31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        s31 s31Var = new s31(X(), this.c);
        s31Var.g(i, 36, 36, new String[0]);
        s31Var.b.setText(charSequence);
        s31Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(s31Var, i2);
    }

    public final v31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        wqb wqbVar = this.c;
        c31 c31Var = new c31(X, wqbVar);
        if (i != 0) {
            c31Var.g(i, 36, 36, new String[0]);
        } else {
            c31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) c31Var.b.getLayoutParams()).leftMargin = hm.L(16.0f);
        }
        c31Var.b.setTextSize(1, 14.0f);
        c31Var.b.setTextDirection(5);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(3);
        c31Var.b.setText(charSequence);
        t31 t31Var = new t31(wqbVar, X(), true, z);
        t31Var.e(str);
        t31Var.b = runnable;
        c31Var.setButton(t31Var);
        return b(c31Var, i2);
    }

    public final v31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final v31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        wqb wqbVar = this.c;
        s31 s31Var = new s31(X, wqbVar);
        s31Var.g(i, 36, 36, new String[0]);
        s31Var.b.setText(str);
        s31Var.c.setText(charSequence);
        t31 t31Var = new t31(wqbVar, X(), true);
        t31Var.e(str2);
        t31Var.b = runnable;
        s31Var.setButton(t31Var);
        return b(s31Var, 5000);
    }

    public final v31 M(Drawable drawable, CharSequence charSequence) {
        c31 c31Var = new c31(X(), this.c);
        t49 t49Var = c31Var.a;
        t49Var.setImageDrawable(drawable);
        if (drawable instanceof j68) {
            ((j68) drawable).e(t49Var);
        }
        c31Var.b.setText(charSequence);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(2);
        return b(c31Var, 2750);
    }

    public final v31 N(String str, String str2) {
        s31 s31Var = new s31(X(), this.c);
        s31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) s31Var.d.getLayoutParams()).setMarginStart(hm.L(10.0f));
        s31Var.b.setText(str);
        s31Var.c.setText(str2);
        return b(s31Var, 5000);
    }

    public final v31 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new v31();
        }
        r31 r31Var = new r31(X(), this.c);
        TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(28.0f), true, null, false);
        ep5 c = ep5.c(ad4.w(document.thumbs, hm.L(28.0f), true, w, true), document);
        ep5 c2 = ep5.c(w, document);
        df0 df0Var = r31Var.a;
        df0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        df0Var.getImageReceiver().q0(hm.L(5.0f));
        TextView textView = r31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(hm.o());
        TextView textView2 = r31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(r31Var, i);
    }

    public final v31 P(int i, CharSequence charSequence) {
        int i2;
        c31 c31Var = new c31(X(), this.c);
        c31Var.g(i, 36, 36, new String[0]);
        c31Var.b.setText(charSequence);
        c31Var.b.setSingleLine(false);
        c31Var.b.setTextSize(1, 14.0f);
        c31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(c31Var, i2);
    }

    public final v31 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        c31 c31Var = new c31(X(), this.c);
        c31Var.g(i, i2, i2, new String[0]);
        c31Var.b.setText(charSequence);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(c31Var, i3);
    }

    public final v31 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new v31();
        }
        r31 r31Var = new r31(X(), this.c);
        TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(28.0f), true, null, false);
        ep5 c = ep5.c(ad4.w(document.thumbs, hm.L(28.0f), true, w, true), document);
        ep5 c2 = ep5.c(w, document);
        df0 df0Var = r31Var.a;
        df0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        df0Var.getImageReceiver().q0(hm.L(5.0f));
        TextView textView = r31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        r31Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(r31Var, i);
    }

    public final v31 T(String str) {
        c31 c31Var = new c31(X(), null);
        c31Var.h(2131623990, new String[0]);
        c31Var.b.setText(str);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(2);
        return b(c31Var, 1500);
    }

    public final v31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        wqb wqbVar = this.c;
        c31 c31Var = new c31(X, wqbVar);
        c31Var.b.setText(str);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(2);
        c31Var.setTimer();
        t31 t31Var = new t31(wqbVar, X(), true, z);
        t31Var.e(nd6.M0(2131743508, null));
        t31Var.b = runnable;
        t31Var.c = runnable2;
        c31Var.setButton(t31Var);
        return b(c31Var, 5000);
    }

    public final v31 V(List list, CharSequence charSequence, CharSequence charSequence2, si2 si2Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        wqb wqbVar = this.c;
        u31 u31Var = new u31(wqbVar, X, z);
        jd0 jd0Var = u31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    jd0Var.setCount(i4);
                    jd0Var.b(i, aec.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                jd0Var.setTranslationX(hm.L(4.0f));
                jd0Var.setScaleX(1.2f);
                jd0Var.setScaleY(1.2f);
            } else {
                jd0Var.setScaleX(1.0f);
                jd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        jd0Var.a(false);
        n86 n86Var = u31Var.b;
        if (charSequence2 != null) {
            n86Var.setSingleLine(true);
            n86Var.setMaxLines(1);
            n86Var.setText(charSequence);
            n86 n86Var2 = u31Var.c;
            n86Var2.setText(charSequence2);
            n86Var2.setSingleLine(false);
            n86Var2.setMaxLines(3);
            LinearLayout linearLayout = u31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int L = hm.L(70 - ((3 - i) * 12));
                if (i == 1) {
                    L += hm.L(f);
                }
                if (nd6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = L;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = L;
                }
            }
        } else {
            n86Var.setSingleLine(false);
            n86Var.setMaxLines(4);
            n86Var.setText(charSequence);
            if (n86Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int L2 = hm.L(70 - ((3 - i) * 12));
                if (i == 1) {
                    n86Var.setTranslationY(-hm.L(1.0f));
                    L2 += hm.L(f);
                }
                if (nd6.a0) {
                    ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).rightMargin = L2;
                } else {
                    ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).leftMargin = L2;
                }
            }
        }
        if (si2Var != null) {
            t31 t31Var = new t31(wqbVar, X(), true);
            t31Var.e(nd6.M0(2131743508, null));
            t31Var.b = (Runnable) si2Var.b;
            t31Var.c = (Runnable) si2Var.c;
            u31Var.setButton(t31Var);
        }
        return b(u31Var, 5000);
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

    public final v31 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.E1) {
            return new v31();
        }
        if (tL_error == null) {
            return t(nd6.a0(null, null, 2131743502, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final v31 b(z21 z21Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return v31.g(eVar, z21Var, i);
        }
        return v31.f(this.b, z21Var, i);
    }

    public final v31 c(CharSequence charSequence) {
        if (X() == null) {
            return new v31();
        }
        c31 c31Var = new c31(X(), this.c);
        c31Var.h(2131624049, "Shield");
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(3);
        c31Var.b.setText(charSequence);
        return b(c31Var, 2750);
    }

    public final v31 e(boolean z) {
        String M0;
        c31 c31Var = new c31(X(), this.c);
        if (z) {
            c31Var.h(2131624050, "Hand");
            M0 = nd6.M0(2131743384, null);
        } else {
            c31Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = nd6.M0(2131743298, null);
        }
        c31Var.b.setText(hm.S2(M0));
        return b(c31Var, 1500);
    }

    public final v31 f(int i, Runnable runnable) {
        c31 c31Var = new c31(X(), null);
        c31Var.h(2131623970, new String[0]);
        String G = nd6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(hm.S2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new wl(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        c31Var.b.setText(valueOf);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(3);
        return b(c31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            v31 t = t(nd6.a0(null, null, 2131743502, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        v31 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final v31 g(String str, ArrayList arrayList) {
        jd0 jd0Var;
        u31 u31Var = new u31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            jd0Var = u31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                jd0Var.setCount(i3);
                jd0Var.b(i2, aec.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            jd0Var.setTranslationX(hm.L(4.0f));
            jd0Var.setScaleX(1.2f);
            jd0Var.setScaleY(1.2f);
        } else {
            jd0Var.setScaleX(1.0f);
            jd0Var.setScaleY(1.0f);
        }
        jd0Var.a(false);
        n86 n86Var = u31Var.b;
        n86Var.setSingleLine(false);
        n86Var.setMaxLines(2);
        n86Var.setText(str);
        if (n86Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int L = hm.L(74 - ((3 - i2) * 12));
            if (nd6.a0) {
                ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).rightMargin = L;
            } else {
                ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).leftMargin = L;
            }
        }
        if (nd6.a0) {
            jd0Var.setTranslationX(hm.L(32 - ((i2 - 1) * 12)));
        }
        return b(u31Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                v31 t = t(nd6.a0(null, null, 2131743502, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                v31 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final v31 h(TLRPC.Document document, final int i, final rfc rfcVar) {
        SpannableStringBuilder spannableStringBuilder;
        xc6 xc6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder S2;
        final TLRPC.InputStickerSet i1 = s67.i1(document);
        if (i1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet n0 = iu6.d0(aec.t0).n0(i1, true);
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                S2 = hm.S2(nd6.a0("TopicContainsEmojiPackSingle", null, 2131743647, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    S2 = hm.S2(nd6.a0("StoryContainsEmojiPackSingle", null, 2131744321, str));
                } else {
                    S2 = hm.S2(nd6.a0("MessageContainsEmojiPackSingle", null, 2131748318, str));
                }
            }
            return r(document, S2, nd6.M0(2131743183, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = i1;
                    rfc rfcVar2 = rfcVar;
                    switch (b) {
                        case 0:
                            rfcVar2.a(inputStickerSet2);
                            return;
                        default:
                            rfcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.a0("TopicContainsEmojiPackSingle", null, 2131743647, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.a0("StoryContainsEmojiPackSingle", null, 2131744321, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(hm.S2(nd6.a0("MessageContainsEmojiPackSingle", null, 2131748318, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        wqb wqbVar = this.c;
        if (indexOf >= 0) {
            xc6Var = new xc6(null, hm.L(100.0f), hm.L(2.0f), wqbVar);
            spannableStringBuilder.setSpan(xc6Var, indexOf, indexOf + 11, 33);
            int i2 = brb.yj;
            xc6Var.a(co2.p(brb.v0(i2, wqbVar), 32), co2.p(brb.v0(i2, wqbVar), 72));
        } else {
            xc6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = nd6.M0(2131743183, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = i1;
                rfc rfcVar2 = rfcVar;
                switch (b) {
                    case 0:
                        rfcVar2.a(inputStickerSet2);
                        return;
                    default:
                        rfcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? c31Var = new c31(X, wqbVar);
        n86 n86Var = new n86(X, null);
        c31Var.d = n86Var;
        n86Var.setDisablePaddingsOffset(true);
        n86Var.setSingleLine();
        n86Var.setTypeface(Typeface.SANS_SERIF);
        n86Var.setTextSize(1, 15.0f);
        n86Var.setEllipsize(TextUtils.TruncateAt.END);
        n86Var.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        c31Var.b.setVisibility(8);
        c31Var.addView(n86Var, dve.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = brb.yj;
        c31Var.setTextColor(c31Var.getThemedColor(i3));
        if (s67.B4(document)) {
            inputStickerSet = i1;
            asb.s(c31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = i1;
        }
        c31Var.i(document, new String[0]);
        c31Var.b.setTextSize(1, 14.0f);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(3);
        n86Var.setText(spannableStringBuilder);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setSingleLine(false);
        n86Var.setMaxLines(3);
        t31 t31Var = new t31(wqbVar, X(), true);
        t31Var.e(M0);
        t31Var.b = runnable;
        c31Var.setButton(t31Var);
        final v31 b = b(c31Var, 2750);
        if (xc6Var != null) {
            z21 z21Var = b.e;
            if (z21Var instanceof a31) {
                xc6Var.b = ((a31) z21Var).d;
            }
        }
        iu6.d0(aec.t0).m0(inputStickerSet, null, false, false, new rfc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = hm.S2(nd6.a0("TopicContainsEmojiPackSingle", null, 2131743647, str2));
                    } else if (b2 == 2) {
                        M02 = hm.S2(nd6.a0("StoryContainsEmojiPackSingle", null, 2131744321, str2));
                    } else {
                        M02 = hm.S2(nd6.a0("MessageContainsEmojiPackSingle", null, 2131748318, str2));
                    }
                } else {
                    M02 = nd6.M0(2131754428, null);
                }
                hm.d3(new z31(b, M02, (byte) 0), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder N2;
        if (aec.h(aec.t0).p() && (eVar = this.a) != null) {
            g31 g31Var = new g31(i, eVar);
            if (j == aec.h(aec.t0).n) {
                if (i <= 1) {
                    N2 = hm.N2(nd6.M0(2131750427, null), -1, 2, new kd((byte) 15), null);
                } else {
                    N2 = hm.N2(nd6.M0(2131750420, null), -1, 2, new kd((byte) 15), null);
                }
                g31Var.g(2131624185, 36, 36, new String[0]);
                g31Var.b.setText(N2);
                g31Var.b.setSingleLine(false);
                g31Var.b.setMaxLines(2);
                v31 b = b(g31Var, 3500);
                g31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final v31 i(String str) {
        if (!hm.C3()) {
            return new v31();
        }
        c31 c31Var = new c31(X(), null);
        c31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        c31Var.b.setText(str);
        return b(c31Var, 1500);
    }

    public final v31 k(boolean z) {
        if (!hm.C3()) {
            return new v31();
        }
        wqb wqbVar = this.c;
        if (z) {
            s31 s31Var = new s31(X(), wqbVar);
            s31Var.g(2131624341, 36, 36, "Wibe", "Circle");
            s31Var.b.setText(nd6.M0(2131748643, null));
            s31Var.c.setText(nd6.M0(2131748641, null));
            return b(s31Var, 2750);
        }
        c31 c31Var = new c31(X(), wqbVar);
        c31Var.g(2131624341, 36, 36, "Wibe", "Circle");
        c31Var.b.setText(nd6.M0(2131748643, null));
        return b(c31Var, 1500);
    }

    public final v31 m(c41 c41Var, int i, int i2, int i3, wqb wqbVar) {
        c31 c31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            c31Var = new c31(i2, i3, wqbVar, X());
        } else {
            c31Var = new c31(X(), wqbVar);
        }
        b41 b41Var = c41Var.d;
        c31Var.h(b41Var.a, b41Var.b);
        TextView textView = c31Var.b;
        boolean z = c41Var.c;
        String str = c41Var.a;
        if (z) {
            M0 = nd6.G(i, str, new Object[0]);
        } else {
            M0 = nd6.M0(c41Var.b, str);
        }
        textView.setText(hm.N2(M0, -1, 0, new kd((byte) 14), null));
        byte b = c41Var.d.c;
        if (b != 0) {
            c31Var.setIconPaddingBottom(b);
        }
        return b(c31Var, 1500);
    }

    public final v31 n(c41 c41Var, int i, wqb wqbVar) {
        return m(c41Var, i, 0, 0, wqbVar);
    }

    public final v31 o(c41 c41Var, wqb wqbVar) {
        return m(c41Var, 1, 0, 0, wqbVar);
    }

    public final v31 p(long j, String str, String str2) {
        Context X = X();
        wqb wqbVar = this.c;
        q31 q31Var = new q31(X, wqbVar);
        wm wmVar = new wm(1, aec.t0, j);
        df0 df0Var = q31Var.a;
        df0Var.setAnimatedEmojiDrawable(wmVar);
        df0Var.setEmojiColorFilter(new PorterDuffColorFilter(brb.v0(brb.G6, wqbVar), PorterDuff.Mode.SRC_IN));
        q31Var.b.setText(str);
        q31Var.c.setText(str2);
        return b(q31Var, 2750);
    }

    public final v31 q(TLRPC.Document document, CharSequence charSequence) {
        c31 c31Var = new c31(X(), this.c);
        if (s67.B4(document)) {
            asb.s(c31Var.a, brb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        c31Var.i(document, new String[0]);
        c31Var.b.setText(charSequence);
        c31Var.b.setTextSize(1, 14.0f);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(3);
        return b(c31Var, 2750);
    }

    public final v31 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        wqb wqbVar = this.c;
        c31 c31Var = new c31(X, wqbVar);
        boolean B4 = s67.B4(document);
        t49 t49Var = c31Var.a;
        if (B4) {
            asb.s(t49Var, brb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        c31Var.i(document, new String[0]);
        if (t49Var.getImageReceiver() != null) {
            t49Var.getImageReceiver().q0(hm.L(4.0f));
        }
        c31Var.b.setText(charSequence);
        c31Var.b.setTextSize(1, 14.0f);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(3);
        t31 t31Var = new t31(wqbVar, X(), true);
        t31Var.e(str);
        t31Var.b = runnable;
        c31Var.setButton(t31Var);
        return b(c31Var, 2750);
    }

    public final v31 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        s31 s31Var = new s31(X(), this.c);
        boolean B4 = s67.B4(document);
        t49 t49Var = s31Var.a;
        if (B4) {
            asb.s(t49Var, brb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        t49Var.setAutoRepeat(true);
        t49Var.g(36, 36, document);
        s31Var.b.setText(str);
        s31Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(s31Var, i);
    }

    public final v31 t(CharSequence charSequence, wqb wqbVar) {
        c31 c31Var = new c31(X(), wqbVar);
        c31Var.h(2131623982, new String[0]);
        c31Var.b.setText(charSequence);
        c31Var.b.setSingleLine(false);
        c31Var.b.setMaxLines(2);
        return b(c31Var, 1500);
    }

    public final v31 u(String str, String str2, wqb wqbVar) {
        s31 s31Var = new s31(X(), wqbVar);
        s31Var.g(2131623982, 32, 32, new String[0]);
        s31Var.b.setText(str);
        s31Var.c.setText(str2);
        return b(s31Var, 1500);
    }

    public final v31 w(int i, CharSequence charSequence) {
        Context X = X();
        wqb wqbVar = this.c;
        c31 c31Var = new c31(X, wqbVar);
        c31Var.setBackground(brb.v0(brb.wj, wqbVar), 12);
        c31Var.a.setImageResource(i);
        c31Var.b.setText(charSequence);
        c31Var.b.setSingleLine(false);
        c31Var.b.setLines(2);
        c31Var.b.setMaxLines(4);
        TextView textView = c31Var.b;
        textView.setMaxWidth(ei5.a(textView.getText(), c31Var.b.getPaint()));
        c31Var.b.setLineSpacing(hm.L(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) c31Var.b.getLayoutParams()).rightMargin = hm.L(12.0f);
        c31Var.setWrapWidth();
        return b(c31Var, 5000);
    }

    public final v31 y(int i, TLRPC.Document document, bu buVar) {
        String M0;
        Context X = X();
        wqb wqbVar = this.c;
        c31 c31Var = new c31(X, wqbVar);
        c31Var.g(2131624281, 36, 36, new String[0]);
        c31Var.removeView(c31Var.b);
        gn gnVar = new gn(c31Var.getContext());
        c31Var.b = gnVar;
        gnVar.setTypeface(Typeface.SANS_SERIF);
        c31Var.b.setTextSize(1, 15.0f);
        c31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        c31Var.b.setPadding(0, 0, 0, hm.L(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(hm.L(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new hn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = c31Var.b;
        if (i > 1) {
            M0 = nd6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = nd6.M0(2131745574, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (buVar != null) {
            t31 t31Var = new t31(wqbVar, X(), true);
            t31Var.e(nd6.M0(2131743183, null));
            t31Var.b = buVar;
            c31Var.setButton(t31Var);
        }
        c31Var.setTextColor(brb.v0(brb.yj, wqbVar));
        c31Var.addView(c31Var.b, dve.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(c31Var, 2750);
    }

    public d41(FrameLayout frameLayout, wqb wqbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = wqbVar;
    }
}
