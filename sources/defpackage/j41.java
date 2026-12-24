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
public final class j41 {
    public final e a;
    public final FrameLayout b;
    public final k0c c;

    public j41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().w()) {
            this.a = null;
            vg8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.D0 : null;
            this.c = eVar.getLastStoryViewer().E;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static b41 A(e eVar, boolean z, k0c k0cVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, k0cVar);
    }

    public static b41 B(e eVar, boolean z, rw6 rw6Var, kn1 kn1Var, k0c k0cVar) {
        int i;
        String str;
        int i2;
        int i3;
        i31 i31Var = new i31(eVar.getParentActivity(), k0cVar);
        if (z) {
            i = 2131624057;
        } else {
            i = 2131624063;
        }
        i31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = i31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748213;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748128;
        }
        textView.setText(wi6.M0(i2, str));
        if (!z) {
            z31 z31Var = new z31(k0cVar, eVar.getParentActivity(), true);
            z31Var.b = rw6Var;
            z31Var.c = kn1Var;
            i31Var.setButton(z31Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return b41.g(eVar, i31Var, i3);
    }

    public static b41 C(String str, e eVar) {
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        i31Var.h(2131624051, "Shield");
        nu9.r("UserSetAsAdminHint", null, 2131743157, new Object[]{str}, i31Var.b);
        return b41.g(eVar, i31Var, 1500);
    }

    public static b41 D(e eVar, TLRPC.User user, String str) {
        String str2;
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        i31Var.h(2131624052, "Hand");
        if (user.deleted) {
            str2 = wi6.a0("HiddenName", null, 2131749000, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        nu9.r("UserRemovedFromChatHint", null, 2131743208, new Object[]{str2, str}, i31Var.b);
        return b41.g(eVar, i31Var, 1500);
    }

    public static b41 F(FrameLayout frameLayout, boolean z) {
        i41 i41Var;
        j41 j41Var = new j41(frameLayout, null);
        if (z) {
            i41Var = i41.h;
        } else {
            i41Var = i41.e;
        }
        return j41Var.m(i41Var, 1, -115203550, -1, null);
    }

    public static b41 S(int i, k0c k0cVar, e eVar) {
        String M0;
        i31 i31Var = new i31(eVar.getParentActivity(), k0cVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = wi6.M0(2131744831, null);
                z = false;
            } else {
                ze8.h();
                return null;
            }
        } else {
            M0 = wi6.M0(2131744829, null);
        }
        if (z) {
            i31Var.h(2131624201, new String[0]);
        } else {
            i31Var.h(2131624200, new String[0]);
        }
        i31Var.b.setText(M0);
        return b41.g(eVar, i31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return wi6.M0(2131749649, null);
        }
        if (!"COLLECTIBLE_INVALID".equals(str) && !"COLLECTIBLE_NOT_FOUND".equals(str)) {
            return wi6.a0(null, null, 2131743355, str);
        }
        return wi6.M0(2131750470, null);
    }

    public static j41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new j41(u21.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        if (dialog instanceof ry0) {
            return new j41(((ry0) dialog).c, T.getResourceProvider());
        }
        if (dialog instanceof hz) {
            return new j41(((hz) dialog).b, T.getResourceProvider());
        }
        return b0(T);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static j41 a0(FrameLayout frameLayout, k0c k0cVar) {
        return new j41(frameLayout, k0cVar);
    }

    public static j41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new j41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.I1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static b41 d(e eVar, boolean z) {
        String M0;
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            i31Var.h(2131624052, "Hand");
            M0 = wi6.M0(2131743238, null);
        } else {
            i31Var.h(2131624061, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = wi6.M0(2131743152, null);
        }
        i31Var.b.setText(bm.W2(M0));
        return b41.g(eVar, i31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, k0c k0cVar) {
        if (!LaunchActivity.I1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        b41 t = new j41(frameLayout, k0cVar).t(W(str), null);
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

    public static b41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static b41 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751368;
            } else {
                i3 = 2131751366;
            }
            M0 = wi6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751369;
            } else {
                i = 2131751367;
            }
            M0 = wi6.M0(i, null);
        }
        i31Var.b.setText(bm.W2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        i31Var.h(i2, new String[0]);
        return b41.g(eVar, i31Var, 5000);
    }

    public static b41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, bh2 bh2Var) {
        i31 i31Var;
        k0c k0cVar;
        boolean z2;
        f41 f41Var;
        int i6;
        SpannableStringBuilder W2;
        b41 g;
        k0c k0cVar2;
        int i7;
        int i8;
        vc vcVar;
        if (znc.h(znc.t0).p() && eVar != null && i <= 1 && j == znc.h(znc.t0).n && !z) {
            i31Var = new m31(i2, eVar);
        } else {
            if (eVar != null) {
                k0cVar = eVar.getResourceProvider();
            } else {
                k0cVar = null;
            }
            i31Var = new i31(i3, i4, k0cVar, context);
        }
        i31 i31Var2 = i31Var;
        if (bh2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (bh2Var != null) {
            f41Var = new f41(zArr, bh2Var, (byte) 1);
        } else {
            f41Var = null;
        }
        if (i <= 1) {
            if (j == znc.h(znc.t0).n) {
                if (i2 <= 1) {
                    String M0 = wi6.M0(2131750412, null);
                    if (z) {
                        vcVar = new vc((byte) 16);
                    } else {
                        vcVar = new vc((byte) 15);
                    }
                    W2 = bm.R2(M0, -1, 2, vcVar, null);
                } else {
                    W2 = bm.R2(wi6.M0(2131750405, null), -1, 2, new vc((byte) 15), null);
                }
                i31Var2.g(2131624189, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                bh2 bh2Var2 = new bh2(f41Var, eVar, j, (byte) 12);
                boolean y = qi3.y(j);
                int i9 = znc.t0;
                if (y) {
                    TLRPC.Chat M02 = pk7.u1(i9).M0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            W2 = bm.R2(wi6.a0(null, null, 2131750416, M02.title), -1, 2, bh2Var2, null);
                        } else {
                            W2 = bm.W2(wi6.a0(null, null, 2131750416, M02.title));
                        }
                    } else if (eVar != null) {
                        W2 = bm.R2(wi6.a0(null, null, 2131750409, M02.title), -1, 2, bh2Var2, null);
                    } else {
                        W2 = bm.W2(wi6.a0(null, null, 2131750409, M02.title));
                    }
                } else {
                    TLRPC.User Z1 = pk7.u1(i9).Z1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750410;
                        } else {
                            i8 = 2131750411;
                        }
                        if (eVar != null) {
                            W2 = bm.R2(wi6.a0(null, null, i8, moc.k(Z1, true)), -1, 2, bh2Var2, null);
                        } else {
                            W2 = bm.W2(wi6.a0(null, null, i8, moc.k(Z1, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750403;
                        } else {
                            i7 = 2131750404;
                        }
                        if (eVar != null) {
                            W2 = bm.R2(wi6.a0(null, null, i7, moc.k(Z1, true)), -1, 2, bh2Var2, null);
                        } else {
                            W2 = bm.W2(wi6.a0(null, null, i7, moc.k(Z1, true)));
                        }
                    }
                }
                i31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                W2 = bm.W2(wi6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                W2 = bm.W2(wi6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            i31Var2.g(2131624029, 30, 30, new String[0]);
        }
        i31Var2.b.setText(W2);
        if (z2) {
            Context context2 = i31Var2.getContext();
            if (eVar != null) {
                k0cVar2 = eVar.getResourceProvider();
            } else {
                k0cVar2 = null;
            }
            z31 z31Var = new z31(k0cVar2, context2, true, true);
            z31Var.b = null;
            z31Var.c = f41Var;
            i31Var2.setButton(z31Var);
        }
        i31Var2.postDelayed(new c41(i31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = b41.f(frameLayout, i31Var2, i5);
        } else if (eVar != null) {
            g = b41.g(eVar, i31Var2, i5);
        } else {
            ze8.h();
            return null;
        }
        if (i31Var2 instanceof m31) {
            i31Var2.b.setSingleLine(false);
            i31Var2.b.setMaxLines(i6);
            ((m31) i31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.b41 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):b41");
    }

    public static defpackage.b41 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.k0c r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j41.z(org.telegram.ui.ActionBar.e, int, int, k0c):b41");
    }

    public final b41 E(k0c k0cVar) {
        i31 i31Var = new i31(X(), k0cVar);
        i31Var.h(2131623982, new String[0]);
        i31Var.b.setText(wi6.M0(2131745812, null));
        return b(i31Var, 1500);
    }

    public final b41 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        i31 i31Var = new i31(X(), this.c);
        i31Var.g(i, 36, 36, new String[0]);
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
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(i2);
        i31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(i31Var, i3);
    }

    public final b41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final b41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        y31 y31Var = new y31(X(), this.c);
        y31Var.g(i, 36, 36, new String[0]);
        y31Var.b.setText(charSequence);
        y31Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(y31Var, i2);
    }

    public final b41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        if (i != 0) {
            i31Var.g(i, 36, 36, new String[0]);
        } else {
            i31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) i31Var.b.getLayoutParams()).leftMargin = bm.M(16.0f);
        }
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setTextDirection(5);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        i31Var.b.setText(charSequence);
        z31 z31Var = new z31(k0cVar, X(), true, z);
        z31Var.e(str);
        z31Var.b = runnable;
        i31Var.setButton(z31Var);
        return b(i31Var, i2);
    }

    public final b41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final b41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        k0c k0cVar = this.c;
        y31 y31Var = new y31(X, k0cVar);
        y31Var.g(i, 36, 36, new String[0]);
        y31Var.b.setText(str);
        y31Var.c.setText(charSequence);
        z31 z31Var = new z31(k0cVar, X(), true);
        z31Var.e(str2);
        z31Var.b = runnable;
        y31Var.setButton(z31Var);
        return b(y31Var, 5000);
    }

    public final b41 M(Drawable drawable, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        fd9 fd9Var = i31Var.a;
        fd9Var.setImageDrawable(drawable);
        if (drawable instanceof ie8) {
            ((ie8) drawable).e(fd9Var);
        }
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, 2750);
    }

    public final b41 N(String str, String str2) {
        y31 y31Var = new y31(X(), this.c);
        y31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) y31Var.d.getLayoutParams()).setMarginStart(bm.M(10.0f));
        y31Var.b.setText(str);
        y31Var.c.setText(str2);
        return b(y31Var, 5000);
    }

    public final b41 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new b41();
        }
        x31 x31Var = new x31(X(), this.c);
        TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(28.0f), true, null, false);
        gu5 c = gu5.c(uf4.y(document.thumbs, bm.M(28.0f), true, y, true), document);
        gu5 c2 = gu5.c(y, document);
        mf0 mf0Var = x31Var.a;
        mf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        mf0Var.getImageReceiver().o0(bm.M(5.0f));
        TextView textView = x31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(bm.o());
        TextView textView2 = x31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(x31Var, i);
    }

    public final b41 P(int i, CharSequence charSequence) {
        int i2;
        i31 i31Var = new i31(X(), this.c);
        i31Var.g(i, 36, 36, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(i31Var, i2);
    }

    public final b41 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        i31 i31Var = new i31(X(), this.c);
        i31Var.g(i, i2, i2, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(i31Var, i3);
    }

    public final b41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new b41();
        }
        x31 x31Var = new x31(X(), this.c);
        TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(28.0f), true, null, false);
        gu5 c = gu5.c(uf4.y(document.thumbs, bm.M(28.0f), true, y, true), document);
        gu5 c2 = gu5.c(y, document);
        mf0 mf0Var = x31Var.a;
        mf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        mf0Var.getImageReceiver().o0(bm.M(5.0f));
        TextView textView = x31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        x31Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(x31Var, i);
    }

    public final b41 T(String str) {
        i31 i31Var = new i31(X(), null);
        i31Var.h(2131623990, new String[0]);
        i31Var.b.setText(str);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, 1500);
    }

    public final b41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        i31Var.b.setText(str);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        i31Var.setTimer();
        z31 z31Var = new z31(k0cVar, X(), true, z);
        z31Var.e(wi6.M0(2131743362, null));
        z31Var.b = runnable;
        z31Var.c = runnable2;
        i31Var.setButton(z31Var);
        return b(i31Var, 5000);
    }

    public final b41 V(List list, CharSequence charSequence, CharSequence charSequence2, vj2 vj2Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        k0c k0cVar = this.c;
        a41 a41Var = new a41(k0cVar, X, z);
        sd0 sd0Var = a41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    sd0Var.setCount(i4);
                    sd0Var.b(i, znc.t0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                sd0Var.setTranslationX(bm.M(4.0f));
                sd0Var.setScaleX(1.2f);
                sd0Var.setScaleY(1.2f);
            } else {
                sd0Var.setScaleX(1.0f);
                sd0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        sd0Var.a(false);
        ud6 ud6Var = a41Var.b;
        if (charSequence2 != null) {
            ud6Var.setSingleLine(true);
            ud6Var.setMaxLines(1);
            ud6Var.setText(charSequence);
            ud6 ud6Var2 = a41Var.c;
            ud6Var2.setText(charSequence2);
            ud6Var2.setSingleLine(false);
            ud6Var2.setMaxLines(3);
            LinearLayout linearLayout = a41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = bm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += bm.M(f);
                }
                if (wi6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            ud6Var.setSingleLine(false);
            ud6Var.setMaxLines(4);
            ud6Var.setText(charSequence);
            if (ud6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = bm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    ud6Var.setTranslationY(-bm.M(1.0f));
                    M2 += bm.M(f);
                }
                if (wi6.a0) {
                    ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (vj2Var != null) {
            z31 z31Var = new z31(k0cVar, X(), true);
            z31Var.e(wi6.M0(2131743362, null));
            z31Var.b = (Runnable) vj2Var.b;
            z31Var.c = (Runnable) vj2Var.c;
            a41Var.setButton(z31Var);
        }
        return b(a41Var, 5000);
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

    public final b41 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.I1) {
            return new b41();
        }
        if (tL_error == null) {
            return t(wi6.a0(null, null, 2131743356, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final b41 b(f31 f31Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return b41.g(eVar, f31Var, i);
        }
        return b41.f(this.b, f31Var, i);
    }

    public final b41 c(CharSequence charSequence) {
        if (X() == null) {
            return new b41();
        }
        i31 i31Var = new i31(X(), this.c);
        i31Var.h(2131624051, "Shield");
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        i31Var.b.setText(charSequence);
        return b(i31Var, 2750);
    }

    public final b41 e(boolean z) {
        String M0;
        i31 i31Var = new i31(X(), this.c);
        if (z) {
            i31Var.h(2131624052, "Hand");
            M0 = wi6.M0(2131743238, null);
        } else {
            i31Var.h(2131624061, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = wi6.M0(2131743152, null);
        }
        i31Var.b.setText(bm.W2(M0));
        return b(i31Var, 1500);
    }

    public final b41 f(int i, Runnable runnable) {
        i31 i31Var = new i31(X(), null);
        i31Var.h(2131623970, new String[0]);
        String G = wi6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bm.W2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new ql(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        i31Var.b.setText(valueOf);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        return b(i31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.I1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            b41 t = t(wi6.a0(null, null, 2131743356, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        b41 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final b41 g(String str, ArrayList arrayList) {
        sd0 sd0Var;
        a41 a41Var = new a41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            sd0Var = a41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                sd0Var.setCount(i3);
                sd0Var.b(i2, znc.t0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            sd0Var.setTranslationX(bm.M(4.0f));
            sd0Var.setScaleX(1.2f);
            sd0Var.setScaleY(1.2f);
        } else {
            sd0Var.setScaleX(1.0f);
            sd0Var.setScaleY(1.0f);
        }
        sd0Var.a(false);
        ud6 ud6Var = a41Var.b;
        ud6Var.setSingleLine(false);
        ud6Var.setMaxLines(2);
        ud6Var.setText(str);
        if (ud6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = bm.M(74 - ((3 - i2) * 12));
            if (wi6.a0) {
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (wi6.a0) {
            sd0Var.setTranslationX(bm.M(32 - ((i2 - 1) * 12)));
        }
        return b(a41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.I1) {
            if (tL_error == null) {
                b41 t = t(wi6.a0(null, null, 2131743356, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                b41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final b41 h(TLRPC.Document document, final int i, final cqc cqcVar) {
        SpannableStringBuilder spannableStringBuilder;
        fi6 fi6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder W2;
        final TLRPC.InputStickerSet m1 = fc7.m1(document);
        if (m1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet o0 = uz6.e0(znc.t0).o0(m1, true);
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                W2 = bm.W2(wi6.a0("TopicContainsEmojiPackSingle", null, 2131743501, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    W2 = bm.W2(wi6.a0("StoryContainsEmojiPackSingle", null, 2131744177, str));
                } else {
                    W2 = bm.W2(wi6.a0("MessageContainsEmojiPackSingle", null, 2131748265, str));
                }
            }
            return r(document, W2, wi6.M0(2131743037, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    cqc cqcVar2 = cqcVar;
                    switch (b) {
                        case 0:
                            cqcVar2.a(inputStickerSet2);
                            return;
                        default:
                            cqcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.a0("TopicContainsEmojiPackSingle", null, 2131743501, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.a0("StoryContainsEmojiPackSingle", null, 2131744177, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.a0("MessageContainsEmojiPackSingle", null, 2131748265, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        k0c k0cVar = this.c;
        if (indexOf >= 0) {
            fi6Var = new fi6(null, bm.M(100.0f), bm.M(2.0f), k0cVar);
            spannableStringBuilder.setSpan(fi6Var, indexOf, indexOf + 11, 33);
            int i2 = p0c.qj;
            fi6Var.a(fp2.p(p0c.u0(i2, k0cVar), 32), fp2.p(p0c.u0(i2, k0cVar), 72));
        } else {
            fi6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = wi6.M0(2131743037, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                cqc cqcVar2 = cqcVar;
                switch (b) {
                    case 0:
                        cqcVar2.a(inputStickerSet2);
                        return;
                    default:
                        cqcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? i31Var = new i31(X, k0cVar);
        ud6 ud6Var = new ud6(X, null);
        i31Var.d = ud6Var;
        ud6Var.setDisablePaddingsOffset(true);
        ud6Var.setSingleLine();
        ud6Var.setTypeface(Typeface.SANS_SERIF);
        ud6Var.setTextSize(1, 15.0f);
        ud6Var.setEllipsize(TextUtils.TruncateAt.END);
        ud6Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        i31Var.b.setVisibility(8);
        i31Var.addView(ud6Var, n6f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = p0c.qj;
        i31Var.setTextColor(i31Var.getThemedColor(i3));
        if (fc7.L4(document)) {
            inputStickerSet = m1;
            r1c.s(i31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        i31Var.i(document, new String[0]);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        ud6Var.setText(spannableStringBuilder);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setSingleLine(false);
        ud6Var.setMaxLines(3);
        z31 z31Var = new z31(k0cVar, X(), true);
        z31Var.e(M0);
        z31Var.b = runnable;
        i31Var.setButton(z31Var);
        final b41 b = b(i31Var, 2750);
        if (fi6Var != null) {
            f31 f31Var = b.e;
            if (f31Var instanceof g31) {
                fi6Var.b = ((g31) f31Var).d;
            }
        }
        uz6.e0(znc.t0).n0(inputStickerSet, null, false, false, new cqc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = bm.W2(wi6.a0("TopicContainsEmojiPackSingle", null, 2131743501, str2));
                    } else if (b2 == 2) {
                        M02 = bm.W2(wi6.a0("StoryContainsEmojiPackSingle", null, 2131744177, str2));
                    } else {
                        M02 = bm.W2(wi6.a0("MessageContainsEmojiPackSingle", null, 2131748265, str2));
                    }
                } else {
                    M02 = wi6.M0(2131754428, null);
                }
                bm.h3(new f41(b, M02, (byte) 0), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder R2;
        if (znc.h(znc.t0).p() && (eVar = this.a) != null) {
            m31 m31Var = new m31(i, eVar);
            if (j == znc.h(znc.t0).n) {
                if (i <= 1) {
                    R2 = bm.R2(wi6.M0(2131750412, null), -1, 2, new vc((byte) 15), null);
                } else {
                    R2 = bm.R2(wi6.M0(2131750405, null), -1, 2, new vc((byte) 15), null);
                }
                m31Var.g(2131624189, 36, 36, new String[0]);
                m31Var.b.setText(R2);
                m31Var.b.setSingleLine(false);
                m31Var.b.setMaxLines(2);
                b41 b = b(m31Var, 3500);
                m31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final b41 i(String str) {
        if (!bm.G3()) {
            return new b41();
        }
        i31 i31Var = new i31(X(), null);
        i31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        i31Var.b.setText(str);
        return b(i31Var, 1500);
    }

    public final b41 k(boolean z) {
        if (!bm.G3()) {
            return new b41();
        }
        k0c k0cVar = this.c;
        if (z) {
            y31 y31Var = new y31(X(), k0cVar);
            y31Var.g(2131624345, 36, 36, "Wibe", "Circle");
            y31Var.b.setText(wi6.M0(2131748590, null));
            y31Var.c.setText(wi6.M0(2131748588, null));
            return b(y31Var, 2750);
        }
        i31 i31Var = new i31(X(), k0cVar);
        i31Var.g(2131624345, 36, 36, "Wibe", "Circle");
        i31Var.b.setText(wi6.M0(2131748590, null));
        return b(i31Var, 1500);
    }

    public final b41 m(i41 i41Var, int i, int i2, int i3, k0c k0cVar) {
        i31 i31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            i31Var = new i31(i2, i3, k0cVar, X());
        } else {
            i31Var = new i31(X(), k0cVar);
        }
        h41 h41Var = i41Var.d;
        i31Var.h(h41Var.a, h41Var.b);
        TextView textView = i31Var.b;
        boolean z = i41Var.c;
        String str = i41Var.a;
        if (z) {
            M0 = wi6.G(i, str, new Object[0]);
        } else {
            M0 = wi6.M0(i41Var.b, str);
        }
        textView.setText(bm.R2(M0, -1, 0, new vc((byte) 14), null));
        byte b = i41Var.d.c;
        if (b != 0) {
            i31Var.setIconPaddingBottom(b);
        }
        return b(i31Var, 1500);
    }

    public final b41 n(i41 i41Var, int i, k0c k0cVar) {
        return m(i41Var, i, 0, 0, k0cVar);
    }

    public final b41 o(i41 i41Var, k0c k0cVar) {
        return m(i41Var, 1, 0, 0, k0cVar);
    }

    public final b41 p(long j, String str, String str2) {
        Context X = X();
        k0c k0cVar = this.c;
        w31 w31Var = new w31(X, k0cVar);
        qm qmVar = new qm(1, znc.t0, j);
        mf0 mf0Var = w31Var.a;
        mf0Var.setAnimatedEmojiDrawable(qmVar);
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.A6, k0cVar), PorterDuff.Mode.SRC_IN));
        w31Var.b.setText(str);
        w31Var.c.setText(str2);
        return b(w31Var, 2750);
    }

    public final b41 q(TLRPC.Document document, CharSequence charSequence) {
        i31 i31Var = new i31(X(), this.c);
        if (fc7.L4(document)) {
            r1c.s(i31Var.a, p0c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        i31Var.i(document, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        return b(i31Var, 2750);
    }

    public final b41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        boolean L4 = fc7.L4(document);
        fd9 fd9Var = i31Var.a;
        if (L4) {
            r1c.s(fd9Var, p0c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        i31Var.i(document, new String[0]);
        if (fd9Var.getImageReceiver() != null) {
            fd9Var.getImageReceiver().o0(bm.M(4.0f));
        }
        i31Var.b.setText(charSequence);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        z31 z31Var = new z31(k0cVar, X(), true);
        z31Var.e(str);
        z31Var.b = runnable;
        i31Var.setButton(z31Var);
        return b(i31Var, 2750);
    }

    public final b41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        y31 y31Var = new y31(X(), this.c);
        boolean L4 = fc7.L4(document);
        fd9 fd9Var = y31Var.a;
        if (L4) {
            r1c.s(fd9Var, p0c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        fd9Var.setAutoRepeat(true);
        fd9Var.g(36, 36, document);
        y31Var.b.setText(str);
        y31Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(y31Var, i);
    }

    public final b41 t(CharSequence charSequence, k0c k0cVar) {
        i31 i31Var = new i31(X(), k0cVar);
        i31Var.h(2131623982, new String[0]);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(2);
        return b(i31Var, 1500);
    }

    public final b41 u(String str, String str2, k0c k0cVar) {
        y31 y31Var = new y31(X(), k0cVar);
        y31Var.g(2131623982, 32, 32, new String[0]);
        y31Var.b.setText(str);
        y31Var.c.setText(str2);
        return b(y31Var, 1500);
    }

    public final b41 w(int i, CharSequence charSequence) {
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        i31Var.setBackground(p0c.u0(p0c.oj, k0cVar), 12);
        i31Var.a.setImageResource(i);
        i31Var.b.setText(charSequence);
        i31Var.b.setSingleLine(false);
        i31Var.b.setLines(2);
        i31Var.b.setMaxLines(4);
        TextView textView = i31Var.b;
        textView.setMaxWidth(in5.a(textView.getText(), i31Var.b.getPaint()));
        i31Var.b.setLineSpacing(bm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) i31Var.b.getLayoutParams()).rightMargin = bm.M(12.0f);
        i31Var.setWrapWidth();
        return b(i31Var, 5000);
    }

    public final b41 y(int i, TLRPC.Document document, au auVar) {
        String M0;
        Context X = X();
        k0c k0cVar = this.c;
        i31 i31Var = new i31(X, k0cVar);
        i31Var.g(2131624285, 36, 36, new String[0]);
        i31Var.removeView(i31Var.b);
        an anVar = new an(i31Var.getContext());
        i31Var.b = anVar;
        anVar.setTypeface(Typeface.SANS_SERIF);
        i31Var.b.setTextSize(1, 15.0f);
        i31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        i31Var.b.setPadding(0, 0, 0, bm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new bn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = i31Var.b;
        if (i > 1) {
            M0 = wi6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = wi6.M0(2131745468, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (auVar != null) {
            z31 z31Var = new z31(k0cVar, X(), true);
            z31Var.e(wi6.M0(2131743037, null));
            z31Var.b = auVar;
            i31Var.setButton(z31Var);
        }
        i31Var.setTextColor(p0c.u0(p0c.qj, k0cVar));
        i31Var.addView(i31Var.b, n6f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(i31Var, 2750);
    }

    public j41(FrameLayout frameLayout, k0c k0cVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = k0cVar;
    }
}
