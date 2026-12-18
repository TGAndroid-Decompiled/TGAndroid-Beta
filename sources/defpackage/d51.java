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
public final class d51 {
    public final e a;
    public final FrameLayout b;
    public final f6c c;

    public d51(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            this.a = null;
            xl8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static w41 A(e eVar, boolean z, f6c f6cVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, f6cVar);
    }

    public static w41 B(e eVar, boolean z, i17 i17Var, io1 io1Var, f6c f6cVar) {
        int i;
        String str;
        int i2;
        int i3;
        d41 d41Var = new d41(eVar.getParentActivity(), f6cVar);
        if (z) {
            i = 2131624070;
        } else {
            i = 2131624076;
        }
        d41Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = d41Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748226;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748141;
        }
        textView.setText(on6.M0(i2, str));
        if (!z) {
            u41 u41Var = new u41(f6cVar, eVar.getParentActivity(), true);
            u41Var.b = i17Var;
            u41Var.c = io1Var;
            d41Var.setButton(u41Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return w41.g(eVar, d41Var, i3);
    }

    public static w41 C(String str, e eVar) {
        d41 d41Var = new d41(eVar.getParentActivity(), eVar.getResourceProvider());
        d41Var.h(2131624064, "Shield");
        le9.r("UserSetAsAdminHint", null, 2131743202, new Object[]{str}, d41Var.b);
        return w41.g(eVar, d41Var, 1500);
    }

    public static w41 D(e eVar, TLRPC.User user, String str) {
        String str2;
        d41 d41Var = new d41(eVar.getParentActivity(), eVar.getResourceProvider());
        d41Var.h(2131624065, "Hand");
        if (user.deleted) {
            str2 = on6.a0("HiddenName", null, 2131749013, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        le9.r("UserRemovedFromChatHint", null, 2131743253, new Object[]{str2, str}, d41Var.b);
        return w41.g(eVar, d41Var, 1500);
    }

    public static w41 F(FrameLayout frameLayout, boolean z) {
        c51 c51Var;
        d51 d51Var = new d51(frameLayout, null);
        if (z) {
            c51Var = c51.h;
        } else {
            c51Var = c51.e;
        }
        return d51Var.m(c51Var, 1, -115203550, -1, null);
    }

    public static w41 S(int i, f6c f6cVar, e eVar) {
        String M0;
        d41 d41Var = new d41(eVar.getParentActivity(), f6cVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = on6.M0(2131744874, null);
                z = false;
            } else {
                ce8.d();
                return null;
            }
        } else {
            M0 = on6.M0(2131744872, null);
        }
        if (z) {
            d41Var.h(2131624213, new String[0]);
        } else {
            d41Var.h(2131624212, new String[0]);
        }
        d41Var.b.setText(M0);
        return w41.g(eVar, d41Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return on6.M0(2131749662, null);
        }
        return on6.a0(null, null, 2131743400, str);
    }

    public static d51 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new d51(p31.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        if (dialog instanceof jz0) {
            return new d51(((jz0) dialog).c, S.getResourceProvider());
        }
        if (dialog instanceof mz) {
            return new d51(((mz) dialog).b, S.getResourceProvider());
        }
        return b0(S);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static d51 a0(FrameLayout frameLayout, f6c f6cVar) {
        return new d51(frameLayout, f6cVar);
    }

    public static d51 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new d51(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.I1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static w41 d(e eVar, boolean z) {
        String M0;
        d41 d41Var = new d41(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            d41Var.h(2131624065, "Hand");
            M0 = on6.M0(2131743283, null);
        } else {
            d41Var.h(2131624074, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = on6.M0(2131743197, null);
        }
        d41Var.b.setText(cm.V2(M0));
        return w41.g(eVar, d41Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, f6c f6cVar) {
        if (!LaunchActivity.I1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        w41 t = new d51(frameLayout, f6cVar).t(W(str), null);
        t.s = false;
        t.j();
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.I1) {
            if (tL_error != null && tL_error.code == 406) {
                return;
            }
            Y().t(W(tL_error.text), null).j();
        }
    }

    public static w41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static w41 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        d41 d41Var = new d41(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751371;
            } else {
                i3 = 2131751369;
            }
            M0 = on6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751372;
            } else {
                i = 2131751370;
            }
            M0 = on6.M0(i, null);
        }
        d41Var.b.setText(cm.V2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        d41Var.h(i2, new String[0]);
        return w41.g(eVar, d41Var, 5000);
    }

    public static w41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ei2 ei2Var) {
        d41 d41Var;
        f6c f6cVar;
        boolean z2;
        m21 m21Var;
        SpannableStringBuilder V2;
        w41 g;
        f6c f6cVar2;
        int i6;
        int i7;
        vc vcVar;
        if (ztc.h(ztc.w0).p() && eVar != null && i <= 1 && j == ztc.h(ztc.w0).n && !z) {
            d41Var = new h41(i2, eVar);
        } else {
            if (eVar != null) {
                f6cVar = eVar.getResourceProvider();
            } else {
                f6cVar = null;
            }
            d41Var = new d41(i3, i4, f6cVar, context);
        }
        d41 d41Var2 = d41Var;
        if (ei2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (ei2Var != null) {
            m21Var = new m21(zArr, ei2Var, (byte) 2);
        } else {
            m21Var = null;
        }
        if (i <= 1) {
            if (j == ztc.h(ztc.w0).n) {
                if (i2 <= 1) {
                    String M0 = on6.M0(2131750425, null);
                    if (z) {
                        vcVar = new vc((byte) 16);
                    } else {
                        vcVar = new vc((byte) 15);
                    }
                    V2 = cm.Q2(M0, -1, 2, vcVar, null);
                } else {
                    V2 = cm.Q2(on6.M0(2131750418, null), -1, 2, new vc((byte) 15), null);
                }
                d41Var2.g(2131624201, 30, 30, new String[0]);
            } else {
                ei2 ei2Var2 = new ei2(m21Var, eVar, j, (byte) 12);
                boolean y = gl3.y(j);
                int i8 = ztc.w0;
                if (y) {
                    TLRPC.Chat M02 = ep7.s1(i8).M0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            V2 = cm.Q2(on6.a0(null, null, 2131750429, M02.title), -1, 2, ei2Var2, null);
                        } else {
                            V2 = cm.V2(on6.a0(null, null, 2131750429, M02.title));
                        }
                    } else if (eVar != null) {
                        V2 = cm.Q2(on6.a0(null, null, 2131750422, M02.title), -1, 2, ei2Var2, null);
                    } else {
                        V2 = cm.V2(on6.a0(null, null, 2131750422, M02.title));
                    }
                } else {
                    TLRPC.User X1 = ep7.s1(i8).X1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i7 = 2131750423;
                        } else {
                            i7 = 2131750424;
                        }
                        if (eVar != null) {
                            V2 = cm.Q2(on6.a0(null, null, i7, muc.k(X1, true)), -1, 2, ei2Var2, null);
                        } else {
                            V2 = cm.V2(on6.a0(null, null, i7, muc.k(X1, true)));
                        }
                    } else {
                        if (z2) {
                            i6 = 2131750416;
                        } else {
                            i6 = 2131750417;
                        }
                        if (eVar != null) {
                            V2 = cm.Q2(on6.a0(null, null, i6, muc.k(X1, true)), -1, 2, ei2Var2, null);
                        } else {
                            V2 = cm.V2(on6.a0(null, null, i6, muc.k(X1, true)));
                        }
                    }
                }
                d41Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            if (i2 <= 1) {
                V2 = cm.V2(on6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                V2 = cm.V2(on6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            d41Var2.g(2131624029, 30, 30, new String[0]);
        }
        d41Var2.b.setText(V2);
        if (z2) {
            Context context2 = d41Var2.getContext();
            if (eVar != null) {
                f6cVar2 = eVar.getResourceProvider();
            } else {
                f6cVar2 = null;
            }
            u41 u41Var = new u41(f6cVar2, context2, true, true);
            u41Var.b = null;
            u41Var.c = m21Var;
            d41Var2.setButton(u41Var);
        }
        d41Var2.postDelayed(new x41(d41Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = w41.f(frameLayout, d41Var2, i5);
        } else if (eVar != null) {
            g = w41.g(eVar, d41Var2, i5);
        } else {
            ce8.d();
            return null;
        }
        if (d41Var2 instanceof h41) {
            d41Var2.b.setSingleLine(false);
            d41Var2.b.setMaxLines(2);
            ((h41) d41Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.w41 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d51.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):w41");
    }

    public static defpackage.w41 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.f6c r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d51.z(org.telegram.ui.ActionBar.e, int, int, f6c):w41");
    }

    public final w41 E(f6c f6cVar) {
        d41 d41Var = new d41(X(), f6cVar);
        d41Var.h(2131623982, new String[0]);
        d41Var.b.setText(on6.M0(2131745826, null));
        return b(d41Var, 1500);
    }

    public final w41 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        d41 d41Var = new d41(X(), this.c);
        d41Var.g(i, 36, 36, new String[0]);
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
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(i2);
        d41Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(d41Var, i3);
    }

    public final w41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final w41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        t41 t41Var = new t41(X(), this.c);
        t41Var.g(i, 36, 36, new String[0]);
        t41Var.b.setText(charSequence);
        t41Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(t41Var, i2);
    }

    public final w41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        f6c f6cVar = this.c;
        d41 d41Var = new d41(X, f6cVar);
        if (i != 0) {
            d41Var.g(i, 36, 36, new String[0]);
        } else {
            d41Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) d41Var.b.getLayoutParams()).leftMargin = cm.M(16.0f);
        }
        d41Var.b.setTextSize(1, 14.0f);
        d41Var.b.setTextDirection(5);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(3);
        d41Var.b.setText(charSequence);
        u41 u41Var = new u41(f6cVar, X(), true, z);
        u41Var.e(str);
        u41Var.b = runnable;
        d41Var.setButton(u41Var);
        return b(d41Var, i2);
    }

    public final w41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final w41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        f6c f6cVar = this.c;
        t41 t41Var = new t41(X, f6cVar);
        t41Var.g(i, 36, 36, new String[0]);
        t41Var.b.setText(str);
        t41Var.c.setText(charSequence);
        u41 u41Var = new u41(f6cVar, X(), true);
        u41Var.e(str2);
        u41Var.b = runnable;
        t41Var.setButton(u41Var);
        return b(t41Var, 5000);
    }

    public final w41 M(Drawable drawable, CharSequence charSequence) {
        d41 d41Var = new d41(X(), this.c);
        ei9 ei9Var = d41Var.a;
        ei9Var.setImageDrawable(drawable);
        if (drawable instanceof kj8) {
            ((kj8) drawable).e(ei9Var);
        }
        d41Var.b.setText(charSequence);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(2);
        return b(d41Var, 2750);
    }

    public final w41 N(String str, String str2) {
        t41 t41Var = new t41(X(), this.c);
        t41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) t41Var.d.getLayoutParams()).setMarginStart(cm.M(10.0f));
        t41Var.b.setText(str);
        t41Var.c.setText(str2);
        return b(t41Var, 5000);
    }

    public final w41 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new w41();
        }
        s41 s41Var = new s41(X(), this.c);
        TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(28.0f), true, null, false);
        qy5 c = qy5.c(kj4.x(document.thumbs, cm.M(28.0f), true, x, true), document);
        qy5 c2 = qy5.c(x, document);
        xf0 xf0Var = s41Var.a;
        xf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        xf0Var.getImageReceiver().p0(cm.M(5.0f));
        TextView textView = s41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(cm.o());
        TextView textView2 = s41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(s41Var, i);
    }

    public final w41 P(int i, CharSequence charSequence) {
        int i2;
        d41 d41Var = new d41(X(), this.c);
        d41Var.g(i, 36, 36, new String[0]);
        d41Var.b.setText(charSequence);
        d41Var.b.setSingleLine(false);
        d41Var.b.setTextSize(1, 14.0f);
        d41Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(d41Var, i2);
    }

    public final w41 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        d41 d41Var = new d41(X(), this.c);
        d41Var.g(i, i2, i2, new String[0]);
        d41Var.b.setText(charSequence);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(d41Var, i3);
    }

    public final w41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new w41();
        }
        s41 s41Var = new s41(X(), this.c);
        TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(28.0f), true, null, false);
        qy5 c = qy5.c(kj4.x(document.thumbs, cm.M(28.0f), true, x, true), document);
        qy5 c2 = qy5.c(x, document);
        xf0 xf0Var = s41Var.a;
        xf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        xf0Var.getImageReceiver().p0(cm.M(5.0f));
        TextView textView = s41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        s41Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(s41Var, i);
    }

    public final w41 T(String str) {
        d41 d41Var = new d41(X(), null);
        d41Var.h(2131623990, new String[0]);
        d41Var.b.setText(str);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(2);
        return b(d41Var, 1500);
    }

    public final w41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        f6c f6cVar = this.c;
        d41 d41Var = new d41(X, f6cVar);
        d41Var.b.setText(str);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(2);
        d41Var.setTimer();
        u41 u41Var = new u41(f6cVar, X(), true, z);
        u41Var.e(on6.M0(2131743407, null));
        u41Var.b = runnable;
        u41Var.c = runnable2;
        d41Var.setButton(u41Var);
        return b(d41Var, 5000);
    }

    public final w41 V(List list, CharSequence charSequence, CharSequence charSequence2, yk2 yk2Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        f6c f6cVar = this.c;
        v41 v41Var = new v41(f6cVar, X, z);
        de0 de0Var = v41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    de0Var.setCount(i4);
                    de0Var.b(i, ztc.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                de0Var.setTranslationX(cm.M(4.0f));
                de0Var.setScaleX(1.2f);
                de0Var.setScaleY(1.2f);
            } else {
                de0Var.setScaleX(1.0f);
                de0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        de0Var.a(false);
        mi6 mi6Var = v41Var.b;
        if (charSequence2 != null) {
            mi6Var.setSingleLine(true);
            mi6Var.setMaxLines(1);
            mi6Var.setText(charSequence);
            mi6 mi6Var2 = v41Var.c;
            mi6Var2.setText(charSequence2);
            mi6Var2.setSingleLine(false);
            mi6Var2.setMaxLines(3);
            LinearLayout linearLayout = v41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = cm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += cm.M(f);
                }
                if (on6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            mi6Var.setSingleLine(false);
            mi6Var.setMaxLines(4);
            mi6Var.setText(charSequence);
            if (mi6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = cm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    mi6Var.setTranslationY(-cm.M(1.0f));
                    M2 += cm.M(f);
                }
                if (on6.a0) {
                    ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (yk2Var != null) {
            u41 u41Var = new u41(f6cVar, X(), true);
            u41Var.e(on6.M0(2131743407, null));
            u41Var.b = (Runnable) yk2Var.b;
            u41Var.c = (Runnable) yk2Var.c;
            v41Var.setButton(u41Var);
        }
        return b(v41Var, 5000);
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

    public final w41 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.I1) {
            return new w41();
        }
        if (tL_error == null) {
            return t(on6.a0(null, null, 2131743401, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final w41 b(a41 a41Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return w41.g(eVar, a41Var, i);
        }
        return w41.f(this.b, a41Var, i);
    }

    public final w41 c(CharSequence charSequence) {
        if (X() == null) {
            return new w41();
        }
        d41 d41Var = new d41(X(), this.c);
        d41Var.h(2131624064, "Shield");
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(3);
        d41Var.b.setText(charSequence);
        return b(d41Var, 2750);
    }

    public final w41 e(boolean z) {
        String M0;
        d41 d41Var = new d41(X(), this.c);
        if (z) {
            d41Var.h(2131624065, "Hand");
            M0 = on6.M0(2131743283, null);
        } else {
            d41Var.h(2131624074, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = on6.M0(2131743197, null);
        }
        d41Var.b.setText(cm.V2(M0));
        return b(d41Var, 1500);
    }

    public final w41 f(int i, Runnable runnable) {
        d41 d41Var = new d41(X(), null);
        d41Var.h(2131623970, new String[0]);
        String G = on6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(cm.V2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new rl(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        d41Var.b.setText(valueOf);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(3);
        return b(d41Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.I1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            w41 t = t(on6.a0(null, null, 2131743401, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        w41 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final w41 g(String str, ArrayList arrayList) {
        de0 de0Var;
        v41 v41Var = new v41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            de0Var = v41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                de0Var.setCount(i3);
                de0Var.b(i2, ztc.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            de0Var.setTranslationX(cm.M(4.0f));
            de0Var.setScaleX(1.2f);
            de0Var.setScaleY(1.2f);
        } else {
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        }
        de0Var.a(false);
        mi6 mi6Var = v41Var.b;
        mi6Var.setSingleLine(false);
        mi6Var.setMaxLines(2);
        mi6Var.setText(str);
        if (mi6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cm.M(74 - ((3 - i2) * 12));
            if (on6.a0) {
                ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (on6.a0) {
            de0Var.setTranslationX(cm.M(32 - ((i2 - 1) * 12)));
        }
        return b(v41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.I1) {
            if (tL_error == null) {
                w41 t = t(on6.a0(null, null, 2131743401, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                w41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final w41 h(TLRPC.Document document, final int i, final yvc yvcVar) {
        SpannableStringBuilder spannableStringBuilder;
        xm6 xm6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder V2;
        final TLRPC.InputStickerSet j1 = ug7.j1(document);
        if (j1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet n0 = l47.d0(ztc.w0).n0(j1, true);
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                V2 = cm.V2(on6.a0("TopicContainsEmojiPackSingle", null, 2131743546, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    V2 = cm.V2(on6.a0("StoryContainsEmojiPackSingle", null, 2131744220, str));
                } else {
                    V2 = cm.V2(on6.a0("MessageContainsEmojiPackSingle", null, 2131748278, str));
                }
            }
            return r(document, V2, on6.M0(2131743082, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = j1;
                    yvc yvcVar2 = yvcVar;
                    switch (b) {
                        case 0:
                            yvcVar2.a(inputStickerSet2);
                            return;
                        default:
                            yvcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.a0("TopicContainsEmojiPackSingle", null, 2131743546, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.a0("StoryContainsEmojiPackSingle", null, 2131744220, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.a0("MessageContainsEmojiPackSingle", null, 2131748278, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        f6c f6cVar = this.c;
        if (indexOf >= 0) {
            xm6Var = new xm6(null, cm.M(100.0f), cm.M(2.0f), f6cVar);
            spannableStringBuilder.setSpan(xm6Var, indexOf, indexOf + 11, 33);
            int i2 = j6c.qj;
            xm6Var.a(lq2.o(j6c.u0(i2, f6cVar), 32), lq2.o(j6c.u0(i2, f6cVar), 72));
        } else {
            xm6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = on6.M0(2131743082, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = j1;
                yvc yvcVar2 = yvcVar;
                switch (b) {
                    case 0:
                        yvcVar2.a(inputStickerSet2);
                        return;
                    default:
                        yvcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? d41Var = new d41(X, f6cVar);
        mi6 mi6Var = new mi6(X, null);
        d41Var.d = mi6Var;
        mi6Var.setDisablePaddingsOffset(true);
        mi6Var.setSingleLine();
        mi6Var.setTypeface(Typeface.SANS_SERIF);
        mi6Var.setTextSize(1, 15.0f);
        mi6Var.setEllipsize(TextUtils.TruncateAt.END);
        mi6Var.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        d41Var.b.setVisibility(8);
        d41Var.addView(mi6Var, zdf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = j6c.qj;
        d41Var.setTextColor(d41Var.getThemedColor(i3));
        if (ug7.G4(document)) {
            inputStickerSet = j1;
            m7c.s(d41Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = j1;
        }
        d41Var.i(document, new String[0]);
        d41Var.b.setTextSize(1, 14.0f);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(3);
        mi6Var.setText(spannableStringBuilder);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setSingleLine(false);
        mi6Var.setMaxLines(3);
        u41 u41Var = new u41(f6cVar, X(), true);
        u41Var.e(M0);
        u41Var.b = runnable;
        d41Var.setButton(u41Var);
        final w41 b = b(d41Var, 2750);
        if (xm6Var != null) {
            a41 a41Var = b.e;
            if (a41Var instanceof b41) {
                xm6Var.b = ((b41) a41Var).d;
            }
        }
        l47.d0(ztc.w0).m0(inputStickerSet, null, false, false, new yvc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = cm.V2(on6.a0("TopicContainsEmojiPackSingle", null, 2131743546, str2));
                    } else if (b2 == 2) {
                        M02 = cm.V2(on6.a0("StoryContainsEmojiPackSingle", null, 2131744220, str2));
                    } else {
                        M02 = cm.V2(on6.a0("MessageContainsEmojiPackSingle", null, 2131748278, str2));
                    }
                } else {
                    M02 = on6.M0(2131754428, null);
                }
                cm.g3(new m21(b, M02, (byte) 1), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder Q2;
        if (ztc.h(ztc.w0).p() && (eVar = this.a) != null) {
            h41 h41Var = new h41(i, eVar);
            if (j == ztc.h(ztc.w0).n) {
                if (i <= 1) {
                    Q2 = cm.Q2(on6.M0(2131750425, null), -1, 2, new vc((byte) 15), null);
                } else {
                    Q2 = cm.Q2(on6.M0(2131750418, null), -1, 2, new vc((byte) 15), null);
                }
                h41Var.g(2131624201, 36, 36, new String[0]);
                h41Var.b.setText(Q2);
                h41Var.b.setSingleLine(false);
                h41Var.b.setMaxLines(2);
                w41 b = b(h41Var, 3500);
                h41Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final w41 i(String str) {
        if (!cm.F3()) {
            return new w41();
        }
        d41 d41Var = new d41(X(), null);
        d41Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        d41Var.b.setText(str);
        return b(d41Var, 1500);
    }

    public final w41 k(boolean z) {
        if (!cm.F3()) {
            return new w41();
        }
        f6c f6cVar = this.c;
        if (z) {
            t41 t41Var = new t41(X(), f6cVar);
            t41Var.g(2131624360, 36, 36, "Wibe", "Circle");
            t41Var.b.setText(on6.M0(2131748603, null));
            t41Var.c.setText(on6.M0(2131748601, null));
            return b(t41Var, 2750);
        }
        d41 d41Var = new d41(X(), f6cVar);
        d41Var.g(2131624360, 36, 36, "Wibe", "Circle");
        d41Var.b.setText(on6.M0(2131748603, null));
        return b(d41Var, 1500);
    }

    public final w41 m(c51 c51Var, int i, int i2, int i3, f6c f6cVar) {
        d41 d41Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            d41Var = new d41(i2, i3, f6cVar, X());
        } else {
            d41Var = new d41(X(), f6cVar);
        }
        b51 b51Var = c51Var.d;
        d41Var.h(b51Var.a, b51Var.b);
        TextView textView = d41Var.b;
        boolean z = c51Var.c;
        String str = c51Var.a;
        if (z) {
            M0 = on6.G(i, str, new Object[0]);
        } else {
            M0 = on6.M0(c51Var.b, str);
        }
        textView.setText(cm.Q2(M0, -1, 0, new vc((byte) 14), null));
        byte b = c51Var.d.c;
        if (b != 0) {
            d41Var.setIconPaddingBottom(b);
        }
        return b(d41Var, 1500);
    }

    public final w41 n(c51 c51Var, int i, f6c f6cVar) {
        return m(c51Var, i, 0, 0, f6cVar);
    }

    public final w41 o(c51 c51Var, f6c f6cVar) {
        return m(c51Var, 1, 0, 0, f6cVar);
    }

    public final w41 p(long j, String str, String str2) {
        Context X = X();
        f6c f6cVar = this.c;
        r41 r41Var = new r41(X, f6cVar);
        rm rmVar = new rm(1, ztc.w0, j);
        xf0 xf0Var = r41Var.a;
        xf0Var.setAnimatedEmojiDrawable(rmVar);
        xf0Var.setEmojiColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.A6, f6cVar), PorterDuff.Mode.SRC_IN));
        r41Var.b.setText(str);
        r41Var.c.setText(str2);
        return b(r41Var, 2750);
    }

    public final w41 q(TLRPC.Document document, CharSequence charSequence) {
        d41 d41Var = new d41(X(), this.c);
        if (ug7.G4(document)) {
            m7c.s(d41Var.a, j6c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        d41Var.i(document, new String[0]);
        d41Var.b.setText(charSequence);
        d41Var.b.setTextSize(1, 14.0f);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(3);
        return b(d41Var, 2750);
    }

    public final w41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        f6c f6cVar = this.c;
        d41 d41Var = new d41(X, f6cVar);
        boolean G4 = ug7.G4(document);
        ei9 ei9Var = d41Var.a;
        if (G4) {
            m7c.s(ei9Var, j6c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        d41Var.i(document, new String[0]);
        if (ei9Var.getImageReceiver() != null) {
            ei9Var.getImageReceiver().p0(cm.M(4.0f));
        }
        d41Var.b.setText(charSequence);
        d41Var.b.setTextSize(1, 14.0f);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(3);
        u41 u41Var = new u41(f6cVar, X(), true);
        u41Var.e(str);
        u41Var.b = runnable;
        d41Var.setButton(u41Var);
        return b(d41Var, 2750);
    }

    public final w41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        t41 t41Var = new t41(X(), this.c);
        boolean G4 = ug7.G4(document);
        ei9 ei9Var = t41Var.a;
        if (G4) {
            m7c.s(ei9Var, j6c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        ei9Var.setAutoRepeat(true);
        ei9Var.g(36, 36, document);
        t41Var.b.setText(str);
        t41Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(t41Var, i);
    }

    public final w41 t(CharSequence charSequence, f6c f6cVar) {
        d41 d41Var = new d41(X(), f6cVar);
        d41Var.h(2131623982, new String[0]);
        d41Var.b.setText(charSequence);
        d41Var.b.setSingleLine(false);
        d41Var.b.setMaxLines(2);
        return b(d41Var, 1500);
    }

    public final w41 u(String str, String str2, f6c f6cVar) {
        t41 t41Var = new t41(X(), f6cVar);
        t41Var.g(2131623982, 32, 32, new String[0]);
        t41Var.b.setText(str);
        t41Var.c.setText(str2);
        return b(t41Var, 1500);
    }

    public final w41 w(int i, CharSequence charSequence) {
        Context X = X();
        f6c f6cVar = this.c;
        d41 d41Var = new d41(X, f6cVar);
        d41Var.setBackground(j6c.u0(j6c.oj, f6cVar), 12);
        d41Var.a.setImageResource(i);
        d41Var.b.setText(charSequence);
        d41Var.b.setSingleLine(false);
        d41Var.b.setLines(2);
        d41Var.b.setMaxLines(4);
        TextView textView = d41Var.b;
        textView.setMaxWidth(pr5.a(textView.getText(), d41Var.b.getPaint()));
        d41Var.b.setLineSpacing(cm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) d41Var.b.getLayoutParams()).rightMargin = cm.M(12.0f);
        d41Var.setWrapWidth();
        return b(d41Var, 5000);
    }

    public final w41 y(int i, TLRPC.Document document, cu cuVar) {
        String M0;
        Context X = X();
        f6c f6cVar = this.c;
        d41 d41Var = new d41(X, f6cVar);
        d41Var.g(2131624297, 36, 36, new String[0]);
        d41Var.removeView(d41Var.b);
        bn bnVar = new bn(d41Var.getContext());
        d41Var.b = bnVar;
        bnVar.setTypeface(Typeface.SANS_SERIF);
        d41Var.b.setTextSize(1, 15.0f);
        d41Var.b.setEllipsize(TextUtils.TruncateAt.END);
        d41Var.b.setPadding(0, 0, 0, cm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new cn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = d41Var.b;
        if (i > 1) {
            M0 = on6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = on6.M0(2131745482, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (cuVar != null) {
            u41 u41Var = new u41(f6cVar, X(), true);
            u41Var.e(on6.M0(2131743082, null));
            u41Var.b = cuVar;
            d41Var.setButton(u41Var);
        }
        d41Var.setTextColor(j6c.u0(j6c.qj, f6cVar));
        d41Var.addView(d41Var.b, zdf.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(d41Var, 2750);
    }

    public d51(FrameLayout frameLayout, f6c f6cVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = f6cVar;
    }
}
