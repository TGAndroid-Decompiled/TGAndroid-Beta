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
public final class b41 {
    public final e a;
    public final FrameLayout b;
    public final stb c;

    public b41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            this.a = null;
            ob8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.W0 : null;
            this.c = eVar.getLastStoryViewer().E;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static t31 A(e eVar, boolean z, stb stbVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, stbVar);
    }

    public static t31 B(e eVar, boolean z, et6 et6Var, gn1 gn1Var, stb stbVar) {
        int i;
        String str;
        int i2;
        int i3;
        a31 a31Var = new a31(eVar.getParentActivity(), stbVar);
        if (z) {
            i = 2131624055;
        } else {
            i = 2131624061;
        }
        a31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = a31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748287;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748209;
        }
        textView.setText(pf6.M0(i2, str));
        if (!z) {
            r31 r31Var = new r31(stbVar, eVar.getParentActivity(), true);
            r31Var.b = et6Var;
            r31Var.c = gn1Var;
            a31Var.setButton(r31Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return t31.g(eVar, a31Var, i3);
    }

    public static t31 C(String str, e eVar) {
        a31 a31Var = new a31(eVar.getParentActivity(), eVar.getResourceProvider());
        a31Var.h(2131624049, "Shield");
        dn9.r("UserSetAsAdminHint", null, 2131743321, new Object[]{str}, a31Var.b);
        return t31.g(eVar, a31Var, 1500);
    }

    public static t31 D(e eVar, TLRPC.User user, String str) {
        String str2;
        a31 a31Var = new a31(eVar.getParentActivity(), eVar.getResourceProvider());
        a31Var.h(2131624050, "Hand");
        if (user.deleted) {
            str2 = pf6.a0("HiddenName", null, 2131749074, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        dn9.r("UserRemovedFromChatHint", null, 2131743372, new Object[]{str2, str}, a31Var.b);
        return t31.g(eVar, a31Var, 1500);
    }

    public static t31 F(FrameLayout frameLayout, boolean z) {
        a41 a41Var;
        b41 b41Var = new b41(frameLayout, null);
        if (z) {
            a41Var = a41.h;
        } else {
            a41Var = a41.e;
        }
        return b41Var.m(a41Var, 1, -115203550, -1, null);
    }

    public static t31 S(int i, stb stbVar, e eVar) {
        String M0;
        a31 a31Var = new a31(eVar.getParentActivity(), stbVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = pf6.M0(2131744991, null);
                z = false;
            } else {
                zf8.d();
                return null;
            }
        } else {
            M0 = pf6.M0(2131744989, null);
        }
        if (z) {
            a31Var.h(2131624199, new String[0]);
        } else {
            a31Var.h(2131624198, new String[0]);
        }
        a31Var.b.setText(M0);
        return t31.g(eVar, a31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return pf6.M0(2131749690, null);
        }
        return pf6.a0(null, null, 2131743519, str);
    }

    public static b41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new b41(m21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        if (dialog instanceof ky0) {
            return new b41(((ky0) dialog).c, S.getResourceProvider());
        }
        if (dialog instanceof wy) {
            return new b41(((wy) dialog).b, S.getResourceProvider());
        }
        return b0(S);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static b41 a0(FrameLayout frameLayout, stb stbVar) {
        return new b41(frameLayout, stbVar);
    }

    public static b41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new b41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.E1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static t31 d(e eVar, boolean z) {
        String M0;
        a31 a31Var = new a31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            a31Var.h(2131624050, "Hand");
            M0 = pf6.M0(2131743402, null);
        } else {
            a31Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = pf6.M0(2131743316, null);
        }
        a31Var.b.setText(ol.T2(M0));
        return t31.g(eVar, a31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, stb stbVar) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        t31 t = new b41(frameLayout, stbVar).t(W(str), null);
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

    public static t31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static t31 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        a31 a31Var = new a31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751369;
            } else {
                i3 = 2131751367;
            }
            M0 = pf6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751370;
            } else {
                i = 2131751368;
            }
            M0 = pf6.M0(i, null);
        }
        a31Var.b.setText(ol.T2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        a31Var.h(i2, new String[0]);
        return t31.g(eVar, a31Var, 5000);
    }

    public static t31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, kg2 kg2Var) {
        a31 a31Var;
        stb stbVar;
        boolean z2;
        x31 x31Var;
        int i6;
        SpannableStringBuilder T2;
        t31 g;
        stb stbVar2;
        int i7;
        int i8;
        rc rcVar;
        if (ygc.h(ygc.t0).p() && eVar != null && i <= 1 && j == ygc.h(ygc.t0).n && !z) {
            a31Var = new e31(i2, eVar);
        } else {
            if (eVar != null) {
                stbVar = eVar.getResourceProvider();
            } else {
                stbVar = null;
            }
            a31Var = new a31(i3, i4, stbVar, context);
        }
        a31 a31Var2 = a31Var;
        if (kg2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (kg2Var != null) {
            x31Var = new x31(zArr, kg2Var, (byte) 0);
        } else {
            x31Var = null;
        }
        if (i <= 1) {
            if (j == ygc.h(ygc.t0).n) {
                if (i2 <= 1) {
                    String M0 = pf6.M0(2131750451, null);
                    if (z) {
                        rcVar = new rc((byte) 16);
                    } else {
                        rcVar = new rc((byte) 15);
                    }
                    T2 = ol.O2(M0, -1, 2, rcVar, null);
                } else {
                    T2 = ol.O2(pf6.M0(2131750444, null), -1, 2, new rc((byte) 15), null);
                }
                a31Var2.g(2131624187, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                kg2 kg2Var2 = new kg2(x31Var, eVar, j, (byte) 12);
                boolean y = uh3.y(j);
                int i9 = ygc.t0;
                if (y) {
                    TLRPC.Chat M02 = zg7.s1(i9).M0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            T2 = ol.O2(pf6.a0(null, null, 2131750455, M02.title), -1, 2, kg2Var2, null);
                        } else {
                            T2 = ol.T2(pf6.a0(null, null, 2131750455, M02.title));
                        }
                    } else if (eVar != null) {
                        T2 = ol.O2(pf6.a0(null, null, 2131750448, M02.title), -1, 2, kg2Var2, null);
                    } else {
                        T2 = ol.T2(pf6.a0(null, null, 2131750448, M02.title));
                    }
                } else {
                    TLRPC.User X1 = zg7.s1(i9).X1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750449;
                        } else {
                            i8 = 2131750450;
                        }
                        if (eVar != null) {
                            T2 = ol.O2(pf6.a0(null, null, i8, mhc.k(X1, true)), -1, 2, kg2Var2, null);
                        } else {
                            T2 = ol.T2(pf6.a0(null, null, i8, mhc.k(X1, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750442;
                        } else {
                            i7 = 2131750443;
                        }
                        if (eVar != null) {
                            T2 = ol.O2(pf6.a0(null, null, i7, mhc.k(X1, true)), -1, 2, kg2Var2, null);
                        } else {
                            T2 = ol.T2(pf6.a0(null, null, i7, mhc.k(X1, true)));
                        }
                    }
                }
                a31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                T2 = ol.T2(pf6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                T2 = ol.T2(pf6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            a31Var2.g(2131624029, 30, 30, new String[0]);
        }
        a31Var2.b.setText(T2);
        if (z2) {
            Context context2 = a31Var2.getContext();
            if (eVar != null) {
                stbVar2 = eVar.getResourceProvider();
            } else {
                stbVar2 = null;
            }
            r31 r31Var = new r31(stbVar2, context2, true, true);
            r31Var.b = null;
            r31Var.c = x31Var;
            a31Var2.setButton(r31Var);
        }
        a31Var2.postDelayed(new u31(a31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = t31.f(frameLayout, a31Var2, i5);
        } else if (eVar != null) {
            g = t31.g(eVar, a31Var2, i5);
        } else {
            zf8.d();
            return null;
        }
        if (a31Var2 instanceof e31) {
            a31Var2.b.setSingleLine(false);
            a31Var2.b.setMaxLines(i6);
            ((e31) a31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.t31 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):t31");
    }

    public static defpackage.t31 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.stb r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b41.z(org.telegram.ui.ActionBar.e, int, int, stb):t31");
    }

    public final t31 E(stb stbVar) {
        a31 a31Var = new a31(X(), stbVar);
        a31Var.h(2131623982, new String[0]);
        a31Var.b.setText(pf6.M0(2131745936, null));
        return b(a31Var, 1500);
    }

    public final t31 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        a31 a31Var = new a31(X(), this.c);
        a31Var.g(i, 36, 36, new String[0]);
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
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(i2);
        a31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(a31Var, i3);
    }

    public final t31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final t31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        q31 q31Var = new q31(X(), this.c);
        q31Var.g(i, 36, 36, new String[0]);
        q31Var.b.setText(charSequence);
        q31Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(q31Var, i2);
    }

    public final t31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        stb stbVar = this.c;
        a31 a31Var = new a31(X, stbVar);
        if (i != 0) {
            a31Var.g(i, 36, 36, new String[0]);
        } else {
            a31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) a31Var.b.getLayoutParams()).leftMargin = ol.M(16.0f);
        }
        a31Var.b.setTextSize(1, 14.0f);
        a31Var.b.setTextDirection(5);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(3);
        a31Var.b.setText(charSequence);
        r31 r31Var = new r31(stbVar, X(), true, z);
        r31Var.e(str);
        r31Var.b = runnable;
        a31Var.setButton(r31Var);
        return b(a31Var, i2);
    }

    public final t31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final t31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        stb stbVar = this.c;
        q31 q31Var = new q31(X, stbVar);
        q31Var.g(i, 36, 36, new String[0]);
        q31Var.b.setText(str);
        q31Var.c.setText(charSequence);
        r31 r31Var = new r31(stbVar, X(), true);
        r31Var.e(str2);
        r31Var.b = runnable;
        q31Var.setButton(r31Var);
        return b(q31Var, 5000);
    }

    public final t31 M(Drawable drawable, CharSequence charSequence) {
        a31 a31Var = new a31(X(), this.c);
        o79 o79Var = a31Var.a;
        o79Var.setImageDrawable(drawable);
        if (drawable instanceof b98) {
            ((b98) drawable).e(o79Var);
        }
        a31Var.b.setText(charSequence);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(2);
        return b(a31Var, 2750);
    }

    public final t31 N(String str, String str2) {
        q31 q31Var = new q31(X(), this.c);
        q31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) q31Var.d.getLayoutParams()).setMarginStart(ol.M(10.0f));
        q31Var.b.setText(str);
        q31Var.c.setText(str2);
        return b(q31Var, 5000);
    }

    public final t31 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new t31();
        }
        p31 p31Var = new p31(X(), this.c);
        TLRPC.PhotoSize x = qe4.x(document.thumbs, ol.M(28.0f), true, null, false);
        dr5 c = dr5.c(qe4.x(document.thumbs, ol.M(28.0f), true, x, true), document);
        dr5 c2 = dr5.c(x, document);
        af0 af0Var = p31Var.a;
        af0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        af0Var.getImageReceiver().q0(ol.M(5.0f));
        TextView textView = p31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(ol.o());
        TextView textView2 = p31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(p31Var, i);
    }

    public final t31 P(int i, CharSequence charSequence) {
        int i2;
        a31 a31Var = new a31(X(), this.c);
        a31Var.g(i, 36, 36, new String[0]);
        a31Var.b.setText(charSequence);
        a31Var.b.setSingleLine(false);
        a31Var.b.setTextSize(1, 14.0f);
        a31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(a31Var, i2);
    }

    public final t31 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        a31 a31Var = new a31(X(), this.c);
        a31Var.g(i, i2, i2, new String[0]);
        a31Var.b.setText(charSequence);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(a31Var, i3);
    }

    public final t31 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new t31();
        }
        p31 p31Var = new p31(X(), this.c);
        TLRPC.PhotoSize x = qe4.x(document.thumbs, ol.M(28.0f), true, null, false);
        dr5 c = dr5.c(qe4.x(document.thumbs, ol.M(28.0f), true, x, true), document);
        dr5 c2 = dr5.c(x, document);
        af0 af0Var = p31Var.a;
        af0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        af0Var.getImageReceiver().q0(ol.M(5.0f));
        TextView textView = p31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        p31Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(p31Var, i);
    }

    public final t31 T(String str) {
        a31 a31Var = new a31(X(), null);
        a31Var.h(2131623990, new String[0]);
        a31Var.b.setText(str);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(2);
        return b(a31Var, 1500);
    }

    public final t31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        stb stbVar = this.c;
        a31 a31Var = new a31(X, stbVar);
        a31Var.b.setText(str);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(2);
        a31Var.setTimer();
        r31 r31Var = new r31(stbVar, X(), true, z);
        r31Var.e(pf6.M0(2131743526, null));
        r31Var.b = runnable;
        r31Var.c = runnable2;
        a31Var.setButton(r31Var);
        return b(a31Var, 5000);
    }

    public final t31 V(List list, CharSequence charSequence, CharSequence charSequence2, n17 n17Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        stb stbVar = this.c;
        s31 s31Var = new s31(stbVar, X, z);
        gd0 gd0Var = s31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    gd0Var.setCount(i4);
                    gd0Var.b(i, ygc.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                gd0Var.setTranslationX(ol.M(4.0f));
                gd0Var.setScaleX(1.2f);
                gd0Var.setScaleY(1.2f);
            } else {
                gd0Var.setScaleX(1.0f);
                gd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        gd0Var.a(false);
        na6 na6Var = s31Var.b;
        if (charSequence2 != null) {
            na6Var.setSingleLine(true);
            na6Var.setMaxLines(1);
            na6Var.setText(charSequence);
            na6 na6Var2 = s31Var.c;
            na6Var2.setText(charSequence2);
            na6Var2.setSingleLine(false);
            na6Var2.setMaxLines(3);
            LinearLayout linearLayout = s31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = ol.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += ol.M(f);
                }
                if (pf6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            na6Var.setSingleLine(false);
            na6Var.setMaxLines(4);
            na6Var.setText(charSequence);
            if (na6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = ol.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    na6Var.setTranslationY(-ol.M(1.0f));
                    M2 += ol.M(f);
                }
                if (pf6.a0) {
                    ((ViewGroup.MarginLayoutParams) na6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) na6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (n17Var != null) {
            r31 r31Var = new r31(stbVar, X(), true);
            r31Var.e(pf6.M0(2131743526, null));
            r31Var.b = (Runnable) n17Var.b;
            r31Var.c = (Runnable) n17Var.c;
            s31Var.setButton(r31Var);
        }
        return b(s31Var, 5000);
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

    public final t31 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.E1) {
            return new t31();
        }
        if (tL_error == null) {
            return t(pf6.a0(null, null, 2131743520, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final t31 b(x21 x21Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return t31.g(eVar, x21Var, i);
        }
        return t31.f(this.b, x21Var, i);
    }

    public final t31 c(CharSequence charSequence) {
        if (X() == null) {
            return new t31();
        }
        a31 a31Var = new a31(X(), this.c);
        a31Var.h(2131624049, "Shield");
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(3);
        a31Var.b.setText(charSequence);
        return b(a31Var, 2750);
    }

    public final t31 e(boolean z) {
        String M0;
        a31 a31Var = new a31(X(), this.c);
        if (z) {
            a31Var.h(2131624050, "Hand");
            M0 = pf6.M0(2131743402, null);
        } else {
            a31Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = pf6.M0(2131743316, null);
        }
        a31Var.b.setText(ol.T2(M0));
        return b(a31Var, 1500);
    }

    public final t31 f(int i, Runnable runnable) {
        a31 a31Var = new a31(X(), null);
        a31Var.h(2131623970, new String[0]);
        String G = pf6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ol.T2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new dl(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        a31Var.b.setText(valueOf);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(3);
        return b(a31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            t31 t = t(pf6.a0(null, null, 2131743520, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        t31 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final t31 g(String str, ArrayList arrayList) {
        gd0 gd0Var;
        s31 s31Var = new s31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            gd0Var = s31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                gd0Var.setCount(i3);
                gd0Var.b(i2, ygc.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            gd0Var.setTranslationX(ol.M(4.0f));
            gd0Var.setScaleX(1.2f);
            gd0Var.setScaleY(1.2f);
        } else {
            gd0Var.setScaleX(1.0f);
            gd0Var.setScaleY(1.0f);
        }
        gd0Var.a(false);
        na6 na6Var = s31Var.b;
        na6Var.setSingleLine(false);
        na6Var.setMaxLines(2);
        na6Var.setText(str);
        if (na6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = ol.M(74 - ((3 - i2) * 12));
            if (pf6.a0) {
                ((ViewGroup.MarginLayoutParams) na6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) na6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (pf6.a0) {
            gd0Var.setTranslationX(ol.M(32 - ((i2 - 1) * 12)));
        }
        return b(s31Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                t31 t = t(pf6.a0(null, null, 2131743520, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                t31 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final t31 h(TLRPC.Document document, final int i, final qic qicVar) {
        SpannableStringBuilder spannableStringBuilder;
        ye6 ye6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder T2;
        final TLRPC.InputStickerSet i1 = t87.i1(document);
        if (i1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet n0 = hw6.d0(ygc.t0).n0(i1, true);
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                T2 = ol.T2(pf6.a0("TopicContainsEmojiPackSingle", null, 2131743665, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    T2 = ol.T2(pf6.a0("StoryContainsEmojiPackSingle", null, 2131744339, str));
                } else {
                    T2 = ol.T2(pf6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str));
                }
            }
            return r(document, T2, pf6.M0(2131743201, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = i1;
                    qic qicVar2 = qicVar;
                    switch (b) {
                        case 0:
                            qicVar2.a(inputStickerSet2);
                            return;
                        default:
                            qicVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(ol.T2(pf6.a0("TopicContainsEmojiPackSingle", null, 2131743665, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(ol.T2(pf6.a0("StoryContainsEmojiPackSingle", null, 2131744339, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(ol.T2(pf6.a0("MessageContainsEmojiPackSingle", null, 2131748339, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        stb stbVar = this.c;
        if (indexOf >= 0) {
            ye6Var = new ye6(null, ol.M(100.0f), ol.M(2.0f), stbVar);
            spannableStringBuilder.setSpan(ye6Var, indexOf, indexOf + 11, 33);
            int i2 = xtb.yj;
            ye6Var.a(lo2.o(xtb.v0(i2, stbVar), 32), lo2.o(xtb.v0(i2, stbVar), 72));
        } else {
            ye6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = pf6.M0(2131743201, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = i1;
                qic qicVar2 = qicVar;
                switch (b) {
                    case 0:
                        qicVar2.a(inputStickerSet2);
                        return;
                    default:
                        qicVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? a31Var = new a31(X, stbVar);
        na6 na6Var = new na6(X, null);
        a31Var.d = na6Var;
        na6Var.setDisablePaddingsOffset(true);
        na6Var.setSingleLine();
        na6Var.setTypeface(Typeface.SANS_SERIF);
        na6Var.setTextSize(1, 15.0f);
        na6Var.setEllipsize(TextUtils.TruncateAt.END);
        na6Var.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        a31Var.b.setVisibility(8);
        a31Var.addView(na6Var, tye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = xtb.yj;
        a31Var.setTextColor(a31Var.getThemedColor(i3));
        if (t87.B4(document)) {
            inputStickerSet = i1;
            vub.s(a31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = i1;
        }
        a31Var.i(document, new String[0]);
        a31Var.b.setTextSize(1, 14.0f);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(3);
        na6Var.setText(spannableStringBuilder);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setSingleLine(false);
        na6Var.setMaxLines(3);
        r31 r31Var = new r31(stbVar, X(), true);
        r31Var.e(M0);
        r31Var.b = runnable;
        a31Var.setButton(r31Var);
        final t31 b = b(a31Var, 2750);
        if (ye6Var != null) {
            x21 x21Var = b.e;
            if (x21Var instanceof y21) {
                ye6Var.b = ((y21) x21Var).d;
            }
        }
        hw6.d0(ygc.t0).m0(inputStickerSet, null, false, false, new qic() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = ol.T2(pf6.a0("TopicContainsEmojiPackSingle", null, 2131743665, str2));
                    } else if (b2 == 2) {
                        M02 = ol.T2(pf6.a0("StoryContainsEmojiPackSingle", null, 2131744339, str2));
                    } else {
                        M02 = ol.T2(pf6.a0("MessageContainsEmojiPackSingle", null, 2131748339, str2));
                    }
                } else {
                    M02 = pf6.M0(2131754428, null);
                }
                ol.e3(new w30(b, M02, (byte) 29), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder O2;
        if (ygc.h(ygc.t0).p() && (eVar = this.a) != null) {
            e31 e31Var = new e31(i, eVar);
            if (j == ygc.h(ygc.t0).n) {
                if (i <= 1) {
                    O2 = ol.O2(pf6.M0(2131750451, null), -1, 2, new rc((byte) 15), null);
                } else {
                    O2 = ol.O2(pf6.M0(2131750444, null), -1, 2, new rc((byte) 15), null);
                }
                e31Var.g(2131624187, 36, 36, new String[0]);
                e31Var.b.setText(O2);
                e31Var.b.setSingleLine(false);
                e31Var.b.setMaxLines(2);
                t31 b = b(e31Var, 3500);
                e31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final t31 i(String str) {
        if (!ol.D3()) {
            return new t31();
        }
        a31 a31Var = new a31(X(), null);
        a31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        a31Var.b.setText(str);
        return b(a31Var, 1500);
    }

    public final t31 k(boolean z) {
        if (!ol.D3()) {
            return new t31();
        }
        stb stbVar = this.c;
        if (z) {
            q31 q31Var = new q31(X(), stbVar);
            q31Var.g(2131624343, 36, 36, "Wibe", "Circle");
            q31Var.b.setText(pf6.M0(2131748664, null));
            q31Var.c.setText(pf6.M0(2131748662, null));
            return b(q31Var, 2750);
        }
        a31 a31Var = new a31(X(), stbVar);
        a31Var.g(2131624343, 36, 36, "Wibe", "Circle");
        a31Var.b.setText(pf6.M0(2131748664, null));
        return b(a31Var, 1500);
    }

    public final t31 m(a41 a41Var, int i, int i2, int i3, stb stbVar) {
        a31 a31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            a31Var = new a31(i2, i3, stbVar, X());
        } else {
            a31Var = new a31(X(), stbVar);
        }
        z31 z31Var = a41Var.d;
        a31Var.h(z31Var.a, z31Var.b);
        TextView textView = a31Var.b;
        boolean z = a41Var.c;
        String str = a41Var.a;
        if (z) {
            M0 = pf6.G(i, str, new Object[0]);
        } else {
            M0 = pf6.M0(a41Var.b, str);
        }
        textView.setText(ol.O2(M0, -1, 0, new rc((byte) 14), null));
        byte b = a41Var.d.c;
        if (b != 0) {
            a31Var.setIconPaddingBottom(b);
        }
        return b(a31Var, 1500);
    }

    public final t31 n(a41 a41Var, int i, stb stbVar) {
        return m(a41Var, i, 0, 0, stbVar);
    }

    public final t31 o(a41 a41Var, stb stbVar) {
        return m(a41Var, 1, 0, 0, stbVar);
    }

    public final t31 p(long j, String str, String str2) {
        Context X = X();
        stb stbVar = this.c;
        o31 o31Var = new o31(X, stbVar);
        dm dmVar = new dm(1, ygc.t0, j);
        af0 af0Var = o31Var.a;
        af0Var.setAnimatedEmojiDrawable(dmVar);
        af0Var.setEmojiColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.G6, stbVar), PorterDuff.Mode.SRC_IN));
        o31Var.b.setText(str);
        o31Var.c.setText(str2);
        return b(o31Var, 2750);
    }

    public final t31 q(TLRPC.Document document, CharSequence charSequence) {
        a31 a31Var = new a31(X(), this.c);
        if (t87.B4(document)) {
            vub.s(a31Var.a, xtb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        a31Var.i(document, new String[0]);
        a31Var.b.setText(charSequence);
        a31Var.b.setTextSize(1, 14.0f);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(3);
        return b(a31Var, 2750);
    }

    public final t31 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        stb stbVar = this.c;
        a31 a31Var = new a31(X, stbVar);
        boolean B4 = t87.B4(document);
        o79 o79Var = a31Var.a;
        if (B4) {
            vub.s(o79Var, xtb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        a31Var.i(document, new String[0]);
        if (o79Var.getImageReceiver() != null) {
            o79Var.getImageReceiver().q0(ol.M(4.0f));
        }
        a31Var.b.setText(charSequence);
        a31Var.b.setTextSize(1, 14.0f);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(3);
        r31 r31Var = new r31(stbVar, X(), true);
        r31Var.e(str);
        r31Var.b = runnable;
        a31Var.setButton(r31Var);
        return b(a31Var, 2750);
    }

    public final t31 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        q31 q31Var = new q31(X(), this.c);
        boolean B4 = t87.B4(document);
        o79 o79Var = q31Var.a;
        if (B4) {
            vub.s(o79Var, xtb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        o79Var.setAutoRepeat(true);
        o79Var.g(36, 36, document);
        q31Var.b.setText(str);
        q31Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(q31Var, i);
    }

    public final t31 t(CharSequence charSequence, stb stbVar) {
        a31 a31Var = new a31(X(), stbVar);
        a31Var.h(2131623982, new String[0]);
        a31Var.b.setText(charSequence);
        a31Var.b.setSingleLine(false);
        a31Var.b.setMaxLines(2);
        return b(a31Var, 1500);
    }

    public final t31 u(String str, String str2, stb stbVar) {
        q31 q31Var = new q31(X(), stbVar);
        q31Var.g(2131623982, 32, 32, new String[0]);
        q31Var.b.setText(str);
        q31Var.c.setText(str2);
        return b(q31Var, 1500);
    }

    public final t31 w(int i, CharSequence charSequence) {
        Context X = X();
        stb stbVar = this.c;
        a31 a31Var = new a31(X, stbVar);
        a31Var.setBackground(xtb.v0(xtb.wj, stbVar), 12);
        a31Var.a.setImageResource(i);
        a31Var.b.setText(charSequence);
        a31Var.b.setSingleLine(false);
        a31Var.b.setLines(2);
        a31Var.b.setMaxLines(4);
        TextView textView = a31Var.b;
        textView.setMaxWidth(fk5.a(textView.getText(), a31Var.b.getPaint()));
        a31Var.b.setLineSpacing(ol.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) a31Var.b.getLayoutParams()).rightMargin = ol.M(12.0f);
        a31Var.setWrapWidth();
        return b(a31Var, 5000);
    }

    public final t31 y(int i, TLRPC.Document document, nt ntVar) {
        String M0;
        Context X = X();
        stb stbVar = this.c;
        a31 a31Var = new a31(X, stbVar);
        a31Var.g(2131624283, 36, 36, new String[0]);
        a31Var.removeView(a31Var.b);
        nm nmVar = new nm(a31Var.getContext());
        a31Var.b = nmVar;
        nmVar.setTypeface(Typeface.SANS_SERIF);
        a31Var.b.setTextSize(1, 15.0f);
        a31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        a31Var.b.setPadding(0, 0, 0, ol.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ol.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new om(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = a31Var.b;
        if (i > 1) {
            M0 = pf6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = pf6.M0(2131745593, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (ntVar != null) {
            r31 r31Var = new r31(stbVar, X(), true);
            r31Var.e(pf6.M0(2131743201, null));
            r31Var.b = ntVar;
            a31Var.setButton(r31Var);
        }
        a31Var.setTextColor(xtb.v0(xtb.yj, stbVar));
        a31Var.addView(a31Var.b, tye.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(a31Var, 2750);
    }

    public b41(FrameLayout frameLayout, stb stbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = stbVar;
    }
}
