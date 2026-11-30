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
public final class e31 {
    public final e a;
    public final FrameLayout b;
    public final trb c;

    public e31(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().y()) {
            this.a = null;
            t98 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.S0 : null;
            this.c = eVar.getLastStoryViewer().E;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static w21 A(e eVar, boolean z, trb trbVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, trbVar);
    }

    public static w21 B(e eVar, boolean z, nr6 nr6Var, hm1 hm1Var, trb trbVar) {
        int i;
        String str;
        int i2;
        int i3;
        d21 d21Var = new d21(eVar.getParentActivity(), trbVar);
        if (z) {
            i = 2131624055;
        } else {
            i = 2131624061;
        }
        d21Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = d21Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748290;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748212;
        }
        textView.setText(xd6.M0(i2, str));
        if (!z) {
            u21 u21Var = new u21(trbVar, eVar.getParentActivity(), true);
            u21Var.b = nr6Var;
            u21Var.c = hm1Var;
            d21Var.setButton(u21Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return w21.g(eVar, d21Var, i3);
    }

    public static w21 C(String str, e eVar) {
        d21 d21Var = new d21(eVar.getParentActivity(), eVar.getResourceProvider());
        d21Var.h(2131624049, "Shield");
        jl9.q("UserSetAsAdminHint", null, 2131743327, new Object[]{str}, d21Var.b);
        return w21.g(eVar, d21Var, 1500);
    }

    public static w21 D(e eVar, TLRPC.User user, String str) {
        String str2;
        d21 d21Var = new d21(eVar.getParentActivity(), eVar.getResourceProvider());
        d21Var.h(2131624050, "Hand");
        if (user.deleted) {
            str2 = xd6.a0("HiddenName", null, 2131749074, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        jl9.q("UserRemovedFromChatHint", null, 2131743378, new Object[]{str2, str}, d21Var.b);
        return w21.g(eVar, d21Var, 1500);
    }

    public static w21 F(FrameLayout frameLayout, boolean z) {
        d31 d31Var;
        e31 e31Var = new e31(frameLayout, null);
        if (z) {
            d31Var = d31.h;
        } else {
            d31Var = d31.e;
        }
        return e31Var.m(d31Var, 1, -115203550, -1, null);
    }

    public static w21 S(int i, trb trbVar, e eVar) {
        String M0;
        d21 d21Var = new d21(eVar.getParentActivity(), trbVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = xd6.M0(2131744996, null);
                z = false;
            } else {
                vd8.d();
                return null;
            }
        } else {
            M0 = xd6.M0(2131744994, null);
        }
        if (z) {
            d21Var.h(2131624199, new String[0]);
        } else {
            d21Var.h(2131624198, new String[0]);
        }
        d21Var.b.setText(M0);
        return w21.g(eVar, d21Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return xd6.M0(2131749690, null);
        }
        return xd6.a0(null, null, 2131743525, str);
    }

    public static e31 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new e31(p11.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        if (dialog instanceof nx0) {
            return new e31(((nx0) dialog).c, S.getResourceProvider());
        }
        return b0(S);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static e31 a0(FrameLayout frameLayout, trb trbVar) {
        return new e31(frameLayout, trbVar);
    }

    public static e31 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new e31(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.E1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static w21 d(e eVar, boolean z) {
        String M0;
        d21 d21Var = new d21(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            d21Var.h(2131624050, "Hand");
            M0 = xd6.M0(2131743408, null);
        } else {
            d21Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = xd6.M0(2131743322, null);
        }
        d21Var.b.setText(hl.T2(M0));
        return w21.g(eVar, d21Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, trb trbVar) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        w21 t = new e31(frameLayout, trbVar).t(W(str), null);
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

    public static w21 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static w21 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        d21 d21Var = new d21(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751369;
            } else {
                i3 = 2131751367;
            }
            M0 = xd6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751370;
            } else {
                i = 2131751368;
            }
            M0 = xd6.M0(i, null);
        }
        d21Var.b.setText(hl.T2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        d21Var.h(i2, new String[0]);
        return w21.g(eVar, d21Var, 5000);
    }

    public static w21 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ef2 ef2Var) {
        d21 d21Var;
        trb trbVar;
        boolean z2;
        a31 a31Var;
        int i6;
        SpannableStringBuilder T2;
        w21 g;
        trb trbVar2;
        int i7;
        int i8;
        kc kcVar;
        if (wec.h(wec.t0).p() && eVar != null && i <= 1 && j == wec.h(wec.t0).n && !z) {
            d21Var = new h21(i2, eVar);
        } else {
            if (eVar != null) {
                trbVar = eVar.getResourceProvider();
            } else {
                trbVar = null;
            }
            d21Var = new d21(i3, i4, trbVar, context);
        }
        d21 d21Var2 = d21Var;
        if (ef2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (ef2Var != null) {
            a31Var = new a31(zArr, ef2Var, (byte) 0);
        } else {
            a31Var = null;
        }
        if (i <= 1) {
            if (j == wec.h(wec.t0).n) {
                if (i2 <= 1) {
                    String M0 = xd6.M0(2131750451, null);
                    if (z) {
                        kcVar = new kc((byte) 16);
                    } else {
                        kcVar = new kc((byte) 15);
                    }
                    T2 = hl.O2(M0, -1, 2, kcVar, null);
                } else {
                    T2 = hl.O2(xd6.M0(2131750444, null), -1, 2, new kc((byte) 15), null);
                }
                d21Var2.g(2131624187, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                ef2 ef2Var2 = new ef2(a31Var, eVar, j, (byte) 12);
                boolean y = ig3.y(j);
                int i9 = wec.t0;
                if (y) {
                    TLRPC.Chat M02 = ef7.s1(i9).M0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            T2 = hl.O2(xd6.a0(null, null, 2131750455, M02.title), -1, 2, ef2Var2, null);
                        } else {
                            T2 = hl.T2(xd6.a0(null, null, 2131750455, M02.title));
                        }
                    } else if (eVar != null) {
                        T2 = hl.O2(xd6.a0(null, null, 2131750448, M02.title), -1, 2, ef2Var2, null);
                    } else {
                        T2 = hl.T2(xd6.a0(null, null, 2131750448, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ef7.s1(i9).X1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750449;
                        } else {
                            i8 = 2131750450;
                        }
                        if (eVar != null) {
                            T2 = hl.O2(xd6.a0(null, null, i8, jfc.k(X1, true)), -1, 2, ef2Var2, null);
                        } else {
                            T2 = hl.T2(xd6.a0(null, null, i8, jfc.k(X1, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750442;
                        } else {
                            i7 = 2131750443;
                        }
                        if (eVar != null) {
                            T2 = hl.O2(xd6.a0(null, null, i7, jfc.k(X1, true)), -1, 2, ef2Var2, null);
                        } else {
                            T2 = hl.T2(xd6.a0(null, null, i7, jfc.k(X1, true)));
                        }
                    }
                }
                d21Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                T2 = hl.T2(xd6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                T2 = hl.T2(xd6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            d21Var2.g(2131624029, 30, 30, new String[0]);
        }
        d21Var2.b.setText(T2);
        if (z2) {
            Context context2 = d21Var2.getContext();
            if (eVar != null) {
                trbVar2 = eVar.getResourceProvider();
            } else {
                trbVar2 = null;
            }
            u21 u21Var = new u21(trbVar2, context2, true, true);
            u21Var.b = null;
            u21Var.c = a31Var;
            d21Var2.setButton(u21Var);
        }
        d21Var2.postDelayed(new x21(d21Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = w21.f(frameLayout, d21Var2, i5);
        } else if (eVar != null) {
            g = w21.g(eVar, d21Var2, i5);
        } else {
            vd8.d();
            return null;
        }
        if (d21Var2 instanceof h21) {
            d21Var2.b.setSingleLine(false);
            d21Var2.b.setMaxLines(i6);
            ((h21) d21Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.w21 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e31.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):w21");
    }

    public static defpackage.w21 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.trb r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e31.z(org.telegram.ui.ActionBar.e, int, int, trb):w21");
    }

    public final w21 E(trb trbVar) {
        d21 d21Var = new d21(X(), trbVar);
        d21Var.h(2131623982, new String[0]);
        d21Var.b.setText(xd6.M0(2131745941, null));
        return b(d21Var, 1500);
    }

    public final w21 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        d21 d21Var = new d21(X(), this.c);
        d21Var.g(i, 36, 36, new String[0]);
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
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(i2);
        d21Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(d21Var, i3);
    }

    public final w21 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final w21 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        t21 t21Var = new t21(X(), this.c);
        t21Var.g(i, 36, 36, new String[0]);
        t21Var.b.setText(charSequence);
        t21Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(t21Var, i2);
    }

    public final w21 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        trb trbVar = this.c;
        d21 d21Var = new d21(X, trbVar);
        if (i != 0) {
            d21Var.g(i, 36, 36, new String[0]);
        } else {
            d21Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) d21Var.b.getLayoutParams()).leftMargin = hl.M(16.0f);
        }
        d21Var.b.setTextSize(1, 14.0f);
        d21Var.b.setTextDirection(5);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(3);
        d21Var.b.setText(charSequence);
        u21 u21Var = new u21(trbVar, X(), true, z);
        u21Var.e(str);
        u21Var.b = runnable;
        d21Var.setButton(u21Var);
        return b(d21Var, i2);
    }

    public final w21 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final w21 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        trb trbVar = this.c;
        t21 t21Var = new t21(X, trbVar);
        t21Var.g(i, 36, 36, new String[0]);
        t21Var.b.setText(str);
        t21Var.c.setText(charSequence);
        u21 u21Var = new u21(trbVar, X(), true);
        u21Var.e(str2);
        u21Var.b = runnable;
        t21Var.setButton(u21Var);
        return b(t21Var, 5000);
    }

    public final w21 M(Drawable drawable, CharSequence charSequence) {
        d21 d21Var = new d21(X(), this.c);
        s59 s59Var = d21Var.a;
        s59Var.setImageDrawable(drawable);
        if (drawable instanceof h78) {
            ((h78) drawable).e(s59Var);
        }
        d21Var.b.setText(charSequence);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(2);
        return b(d21Var, 2750);
    }

    public final w21 N(String str, String str2) {
        t21 t21Var = new t21(X(), this.c);
        t21Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) t21Var.d.getLayoutParams()).setMarginStart(hl.M(10.0f));
        t21Var.b.setText(str);
        t21Var.c.setText(str2);
        return b(t21Var, 5000);
    }

    public final w21 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new w21();
        }
        s21 s21Var = new s21(X(), this.c);
        TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(28.0f), true, null, false);
        mp5 c = mp5.c(zc4.x(document.thumbs, hl.M(28.0f), true, x, true), document);
        mp5 c2 = mp5.c(x, document);
        de0 de0Var = s21Var.a;
        de0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        de0Var.getImageReceiver().q0(hl.M(5.0f));
        TextView textView = s21Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(hl.o());
        TextView textView2 = s21Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(s21Var, i);
    }

    public final w21 P(int i, CharSequence charSequence) {
        int i2;
        d21 d21Var = new d21(X(), this.c);
        d21Var.g(i, 36, 36, new String[0]);
        d21Var.b.setText(charSequence);
        d21Var.b.setSingleLine(false);
        d21Var.b.setTextSize(1, 14.0f);
        d21Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(d21Var, i2);
    }

    public final w21 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        d21 d21Var = new d21(X(), this.c);
        d21Var.g(i, i2, i2, new String[0]);
        d21Var.b.setText(charSequence);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(d21Var, i3);
    }

    public final w21 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new w21();
        }
        s21 s21Var = new s21(X(), this.c);
        TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(28.0f), true, null, false);
        mp5 c = mp5.c(zc4.x(document.thumbs, hl.M(28.0f), true, x, true), document);
        mp5 c2 = mp5.c(x, document);
        de0 de0Var = s21Var.a;
        de0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        de0Var.getImageReceiver().q0(hl.M(5.0f));
        TextView textView = s21Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        s21Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(s21Var, i);
    }

    public final w21 T(String str) {
        d21 d21Var = new d21(X(), null);
        d21Var.h(2131623990, new String[0]);
        d21Var.b.setText(str);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(2);
        return b(d21Var, 1500);
    }

    public final w21 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        trb trbVar = this.c;
        d21 d21Var = new d21(X, trbVar);
        d21Var.b.setText(str);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(2);
        d21Var.setTimer();
        u21 u21Var = new u21(trbVar, X(), true, z);
        u21Var.e(xd6.M0(2131743532, null));
        u21Var.b = runnable;
        u21Var.c = runnable2;
        d21Var.setButton(u21Var);
        return b(d21Var, 5000);
    }

    public final w21 V(List list, CharSequence charSequence, CharSequence charSequence2, vz6 vz6Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        trb trbVar = this.c;
        v21 v21Var = new v21(trbVar, X, z);
        jc0 jc0Var = v21Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    jc0Var.setCount(i4);
                    jc0Var.b(i, wec.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                jc0Var.setTranslationX(hl.M(4.0f));
                jc0Var.setScaleX(1.2f);
                jc0Var.setScaleY(1.2f);
            } else {
                jc0Var.setScaleX(1.0f);
                jc0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        jc0Var.a(false);
        v86 v86Var = v21Var.b;
        if (charSequence2 != null) {
            v86Var.setSingleLine(true);
            v86Var.setMaxLines(1);
            v86Var.setText(charSequence);
            v86 v86Var2 = v21Var.c;
            v86Var2.setText(charSequence2);
            v86Var2.setSingleLine(false);
            v86Var2.setMaxLines(3);
            LinearLayout linearLayout = v21Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = hl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += hl.M(f);
                }
                if (xd6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            v86Var.setSingleLine(false);
            v86Var.setMaxLines(4);
            v86Var.setText(charSequence);
            if (v86Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = hl.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    v86Var.setTranslationY(-hl.M(1.0f));
                    M2 += hl.M(f);
                }
                if (xd6.a0) {
                    ((ViewGroup.MarginLayoutParams) v86Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) v86Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (vz6Var != null) {
            u21 u21Var = new u21(trbVar, X(), true);
            u21Var.e(xd6.M0(2131743532, null));
            u21Var.b = (Runnable) vz6Var.b;
            u21Var.c = (Runnable) vz6Var.c;
            v21Var.setButton(u21Var);
        }
        return b(v21Var, 5000);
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

    public final w21 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.E1) {
            return new w21();
        }
        if (tL_error == null) {
            return t(xd6.a0(null, null, 2131743526, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final w21 b(a21 a21Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return w21.g(eVar, a21Var, i);
        }
        return w21.f(this.b, a21Var, i);
    }

    public final w21 c(CharSequence charSequence) {
        if (X() == null) {
            return new w21();
        }
        d21 d21Var = new d21(X(), this.c);
        d21Var.h(2131624049, "Shield");
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(3);
        d21Var.b.setText(charSequence);
        return b(d21Var, 2750);
    }

    public final w21 e(boolean z) {
        String M0;
        d21 d21Var = new d21(X(), this.c);
        if (z) {
            d21Var.h(2131624050, "Hand");
            M0 = xd6.M0(2131743408, null);
        } else {
            d21Var.h(2131624059, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = xd6.M0(2131743322, null);
        }
        d21Var.b.setText(hl.T2(M0));
        return b(d21Var, 1500);
    }

    public final w21 f(int i, Runnable runnable) {
        d21 d21Var = new d21(X(), null);
        d21Var.h(2131623970, new String[0]);
        String G = xd6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(hl.T2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new wk(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        d21Var.b.setText(valueOf);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(3);
        return b(d21Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.E1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            w21 t = t(xd6.a0(null, null, 2131743526, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        w21 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final w21 g(String str, ArrayList arrayList) {
        jc0 jc0Var;
        v21 v21Var = new v21(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            jc0Var = v21Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                jc0Var.setCount(i3);
                jc0Var.b(i2, wec.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            jc0Var.setTranslationX(hl.M(4.0f));
            jc0Var.setScaleX(1.2f);
            jc0Var.setScaleY(1.2f);
        } else {
            jc0Var.setScaleX(1.0f);
            jc0Var.setScaleY(1.0f);
        }
        jc0Var.a(false);
        v86 v86Var = v21Var.b;
        v86Var.setSingleLine(false);
        v86Var.setMaxLines(2);
        v86Var.setText(str);
        if (v86Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = hl.M(74 - ((3 - i2) * 12));
            if (xd6.a0) {
                ((ViewGroup.MarginLayoutParams) v86Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) v86Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (xd6.a0) {
            jc0Var.setTranslationX(hl.M(32 - ((i2 - 1) * 12)));
        }
        return b(v21Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.E1) {
            if (tL_error == null) {
                w21 t = t(xd6.a0(null, null, 2131743526, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                w21 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final w21 h(TLRPC.Document document, final int i, final ngc ngcVar) {
        SpannableStringBuilder spannableStringBuilder;
        gd6 gd6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder T2;
        final TLRPC.InputStickerSet i1 = a77.i1(document);
        if (i1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet n0 = qu6.d0(wec.t0).n0(i1, true);
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                T2 = hl.T2(xd6.a0("TopicContainsEmojiPackSingle", null, 2131743671, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    T2 = hl.T2(xd6.a0("StoryContainsEmojiPackSingle", null, 2131744345, str));
                } else {
                    T2 = hl.T2(xd6.a0("MessageContainsEmojiPackSingle", null, 2131748342, str));
                }
            }
            return r(document, T2, xd6.M0(2131743207, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = i1;
                    ngc ngcVar2 = ngcVar;
                    switch (b) {
                        case 0:
                            ngcVar2.a(inputStickerSet2);
                            return;
                        default:
                            ngcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.a0("TopicContainsEmojiPackSingle", null, 2131743671, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.a0("StoryContainsEmojiPackSingle", null, 2131744345, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(hl.T2(xd6.a0("MessageContainsEmojiPackSingle", null, 2131748342, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        trb trbVar = this.c;
        if (indexOf >= 0) {
            gd6Var = new gd6(null, hl.M(100.0f), hl.M(2.0f), trbVar);
            spannableStringBuilder.setSpan(gd6Var, indexOf, indexOf + 11, 33);
            int i2 = xrb.yj;
            gd6Var.a(fn2.o(xrb.v0(i2, trbVar), 32), fn2.o(xrb.v0(i2, trbVar), 72));
        } else {
            gd6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = xd6.M0(2131743207, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = i1;
                ngc ngcVar2 = ngcVar;
                switch (b) {
                    case 0:
                        ngcVar2.a(inputStickerSet2);
                        return;
                    default:
                        ngcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? d21Var = new d21(X, trbVar);
        v86 v86Var = new v86(X, null);
        d21Var.d = v86Var;
        v86Var.setDisablePaddingsOffset(true);
        v86Var.setSingleLine();
        v86Var.setTypeface(Typeface.SANS_SERIF);
        v86Var.setTextSize(1, 15.0f);
        v86Var.setEllipsize(TextUtils.TruncateAt.END);
        v86Var.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        d21Var.b.setVisibility(8);
        d21Var.addView(v86Var, rwe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = xrb.yj;
        d21Var.setTextColor(d21Var.getThemedColor(i3));
        if (a77.B4(document)) {
            inputStickerSet = i1;
            vsb.s(d21Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = i1;
        }
        d21Var.i(document, new String[0]);
        d21Var.b.setTextSize(1, 14.0f);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(3);
        v86Var.setText(spannableStringBuilder);
        v86Var.setTextSize(1, 14.0f);
        v86Var.setSingleLine(false);
        v86Var.setMaxLines(3);
        u21 u21Var = new u21(trbVar, X(), true);
        u21Var.e(M0);
        u21Var.b = runnable;
        d21Var.setButton(u21Var);
        final w21 b = b(d21Var, 2750);
        if (gd6Var != null) {
            a21 a21Var = b.e;
            if (a21Var instanceof b21) {
                gd6Var.b = ((b21) a21Var).d;
            }
        }
        qu6.d0(wec.t0).m0(inputStickerSet, null, false, false, new ngc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = hl.T2(xd6.a0("TopicContainsEmojiPackSingle", null, 2131743671, str2));
                    } else if (b2 == 2) {
                        M02 = hl.T2(xd6.a0("StoryContainsEmojiPackSingle", null, 2131744345, str2));
                    } else {
                        M02 = hl.T2(xd6.a0("MessageContainsEmojiPackSingle", null, 2131748342, str2));
                    }
                } else {
                    M02 = xd6.M0(2131754428, null);
                }
                hl.e3(new z20(b, M02, (byte) 29), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder O2;
        if (wec.h(wec.t0).p() && (eVar = this.a) != null) {
            h21 h21Var = new h21(i, eVar);
            if (j == wec.h(wec.t0).n) {
                if (i <= 1) {
                    O2 = hl.O2(xd6.M0(2131750451, null), -1, 2, new kc((byte) 15), null);
                } else {
                    O2 = hl.O2(xd6.M0(2131750444, null), -1, 2, new kc((byte) 15), null);
                }
                h21Var.g(2131624187, 36, 36, new String[0]);
                h21Var.b.setText(O2);
                h21Var.b.setSingleLine(false);
                h21Var.b.setMaxLines(2);
                w21 b = b(h21Var, 3500);
                h21Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final w21 i(String str) {
        if (!hl.D3()) {
            return new w21();
        }
        d21 d21Var = new d21(X(), null);
        d21Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        d21Var.b.setText(str);
        return b(d21Var, 1500);
    }

    public final w21 k(boolean z) {
        if (!hl.D3()) {
            return new w21();
        }
        trb trbVar = this.c;
        if (z) {
            t21 t21Var = new t21(X(), trbVar);
            t21Var.g(2131624343, 36, 36, "Wibe", "Circle");
            t21Var.b.setText(xd6.M0(2131748667, null));
            t21Var.c.setText(xd6.M0(2131748665, null));
            return b(t21Var, 2750);
        }
        d21 d21Var = new d21(X(), trbVar);
        d21Var.g(2131624343, 36, 36, "Wibe", "Circle");
        d21Var.b.setText(xd6.M0(2131748667, null));
        return b(d21Var, 1500);
    }

    public final w21 m(d31 d31Var, int i, int i2, int i3, trb trbVar) {
        d21 d21Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            d21Var = new d21(i2, i3, trbVar, X());
        } else {
            d21Var = new d21(X(), trbVar);
        }
        c31 c31Var = d31Var.d;
        d21Var.h(c31Var.a, c31Var.b);
        TextView textView = d21Var.b;
        boolean z = d31Var.c;
        String str = d31Var.a;
        if (z) {
            M0 = xd6.G(i, str, new Object[0]);
        } else {
            M0 = xd6.M0(d31Var.b, str);
        }
        textView.setText(hl.O2(M0, -1, 0, new kc((byte) 14), null));
        byte b = d31Var.d.c;
        if (b != 0) {
            d21Var.setIconPaddingBottom(b);
        }
        return b(d21Var, 1500);
    }

    public final w21 n(d31 d31Var, int i, trb trbVar) {
        return m(d31Var, i, 0, 0, trbVar);
    }

    public final w21 o(d31 d31Var, trb trbVar) {
        return m(d31Var, 1, 0, 0, trbVar);
    }

    public final w21 p(long j, String str, String str2) {
        Context X = X();
        trb trbVar = this.c;
        r21 r21Var = new r21(X, trbVar);
        wl wlVar = new wl(1, wec.t0, j);
        de0 de0Var = r21Var.a;
        de0Var.setAnimatedEmojiDrawable(wlVar);
        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.G6, trbVar), PorterDuff.Mode.SRC_IN));
        r21Var.b.setText(str);
        r21Var.c.setText(str2);
        return b(r21Var, 2750);
    }

    public final w21 q(TLRPC.Document document, CharSequence charSequence) {
        d21 d21Var = new d21(X(), this.c);
        if (a77.B4(document)) {
            vsb.s(d21Var.a, xrb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        d21Var.i(document, new String[0]);
        d21Var.b.setText(charSequence);
        d21Var.b.setTextSize(1, 14.0f);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(3);
        return b(d21Var, 2750);
    }

    public final w21 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        trb trbVar = this.c;
        d21 d21Var = new d21(X, trbVar);
        boolean B4 = a77.B4(document);
        s59 s59Var = d21Var.a;
        if (B4) {
            vsb.s(s59Var, xrb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        d21Var.i(document, new String[0]);
        if (s59Var.getImageReceiver() != null) {
            s59Var.getImageReceiver().q0(hl.M(4.0f));
        }
        d21Var.b.setText(charSequence);
        d21Var.b.setTextSize(1, 14.0f);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(3);
        u21 u21Var = new u21(trbVar, X(), true);
        u21Var.e(str);
        u21Var.b = runnable;
        d21Var.setButton(u21Var);
        return b(d21Var, 2750);
    }

    public final w21 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        t21 t21Var = new t21(X(), this.c);
        boolean B4 = a77.B4(document);
        s59 s59Var = t21Var.a;
        if (B4) {
            vsb.s(s59Var, xrb.yj, null, PorterDuff.Mode.SRC_IN);
        }
        s59Var.setAutoRepeat(true);
        s59Var.g(36, 36, document);
        t21Var.b.setText(str);
        t21Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(t21Var, i);
    }

    public final w21 t(CharSequence charSequence, trb trbVar) {
        d21 d21Var = new d21(X(), trbVar);
        d21Var.h(2131623982, new String[0]);
        d21Var.b.setText(charSequence);
        d21Var.b.setSingleLine(false);
        d21Var.b.setMaxLines(2);
        return b(d21Var, 1500);
    }

    public final w21 u(String str, String str2, trb trbVar) {
        t21 t21Var = new t21(X(), trbVar);
        t21Var.g(2131623982, 32, 32, new String[0]);
        t21Var.b.setText(str);
        t21Var.c.setText(str2);
        return b(t21Var, 1500);
    }

    public final w21 w(int i, CharSequence charSequence) {
        Context X = X();
        trb trbVar = this.c;
        d21 d21Var = new d21(X, trbVar);
        d21Var.setBackground(xrb.v0(xrb.wj, trbVar), 12);
        d21Var.a.setImageResource(i);
        d21Var.b.setText(charSequence);
        d21Var.b.setSingleLine(false);
        d21Var.b.setLines(2);
        d21Var.b.setMaxLines(4);
        TextView textView = d21Var.b;
        textView.setMaxWidth(ni5.a(textView.getText(), d21Var.b.getPaint()));
        d21Var.b.setLineSpacing(hl.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) d21Var.b.getLayoutParams()).rightMargin = hl.M(12.0f);
        d21Var.setWrapWidth();
        return b(d21Var, 5000);
    }

    public final w21 y(int i, TLRPC.Document document, at atVar) {
        String M0;
        Context X = X();
        trb trbVar = this.c;
        d21 d21Var = new d21(X, trbVar);
        d21Var.g(2131624283, 36, 36, new String[0]);
        d21Var.removeView(d21Var.b);
        gm gmVar = new gm(d21Var.getContext());
        d21Var.b = gmVar;
        gmVar.setTypeface(Typeface.SANS_SERIF);
        d21Var.b.setTextSize(1, 15.0f);
        d21Var.b.setEllipsize(TextUtils.TruncateAt.END);
        d21Var.b.setPadding(0, 0, 0, hl.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(hl.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new hm(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = d21Var.b;
        if (i > 1) {
            M0 = xd6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = xd6.M0(2131745598, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (atVar != null) {
            u21 u21Var = new u21(trbVar, X(), true);
            u21Var.e(xd6.M0(2131743207, null));
            u21Var.b = atVar;
            d21Var.setButton(u21Var);
        }
        d21Var.setTextColor(xrb.v0(xrb.yj, trbVar));
        d21Var.addView(d21Var.b, rwe.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(d21Var, 2750);
    }

    public e31(FrameLayout frameLayout, trb trbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = trbVar;
    }
}
