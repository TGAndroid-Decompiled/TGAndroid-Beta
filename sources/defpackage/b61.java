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
public final class b61 {
    public final e a;
    public final FrameLayout b;
    public final z6c c;

    public b61(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().x()) {
            this.a = null;
            jm8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static u51 A(e eVar, boolean z, z6c z6cVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, z6cVar);
    }

    public static u51 B(e eVar, boolean z, g27 g27Var, fp1 fp1Var, z6c z6cVar) {
        int i;
        String str;
        int i2;
        int i3;
        b51 b51Var = new b51(eVar.getParentActivity(), z6cVar);
        if (z) {
            i = 2131624071;
        } else {
            i = 2131624077;
        }
        b51Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = b51Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748183;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748100;
        }
        textView.setText(uo6.M0(i2, str));
        if (!z) {
            s51 s51Var = new s51(z6cVar, eVar.getParentActivity(), true);
            s51Var.b = g27Var;
            s51Var.c = fp1Var;
            b51Var.setButton(s51Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return u51.g(eVar, b51Var, i3);
    }

    public static u51 C(String str, e eVar) {
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        b51Var.h(2131624065, "Shield");
        hd9.q("UserSetAsAdminHint", null, 2131743129, new Object[]{str}, b51Var.b);
        return u51.g(eVar, b51Var, 1500);
    }

    public static u51 D(e eVar, TLRPC.User user, String str) {
        String str2;
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        b51Var.h(2131624066, "Hand");
        if (user.deleted) {
            str2 = uo6.a0("HiddenName", null, 2131748970, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        hd9.q("UserRemovedFromChatHint", null, 2131743180, new Object[]{str2, str}, b51Var.b);
        return u51.g(eVar, b51Var, 1500);
    }

    public static u51 F(FrameLayout frameLayout, boolean z) {
        a61 a61Var;
        b61 b61Var = new b61(frameLayout, null);
        if (z) {
            a61Var = a61.h;
        } else {
            a61Var = a61.e;
        }
        return b61Var.m(a61Var, 1, -115203550, -1, null);
    }

    public static u51 S(int i, z6c z6cVar, e eVar) {
        String M0;
        b51 b51Var = new b51(eVar.getParentActivity(), z6cVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = uo6.M0(2131744803, null);
                z = false;
            } else {
                qe8.d();
                return null;
            }
        } else {
            M0 = uo6.M0(2131744801, null);
        }
        if (z) {
            b51Var.h(2131624214, new String[0]);
        } else {
            b51Var.h(2131624213, new String[0]);
        }
        b51Var.b.setText(M0);
        return u51.g(eVar, b51Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return uo6.M0(2131749615, null);
        }
        if (!"COLLECTIBLE_INVALID".equals(str) && !"COLLECTIBLE_NOT_FOUND".equals(str)) {
            return uo6.a0(null, null, 2131743327, str);
        }
        return uo6.M0(2131750437, null);
    }

    public static b61 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new b61(n41.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        if (dialog instanceof h01) {
            return new b61(((h01) dialog).c, T.getResourceProvider());
        }
        if (dialog instanceof o00) {
            return new b61(((o00) dialog).b, T.getResourceProvider());
        }
        return b0(T);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static b61 a0(FrameLayout frameLayout, z6c z6cVar) {
        return new b61(frameLayout, z6cVar);
    }

    public static b61 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new b61(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.K1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static u51 d(e eVar, boolean z) {
        String M0;
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            b51Var.h(2131624066, "Hand");
            M0 = uo6.M0(2131743210, null);
        } else {
            b51Var.h(2131624075, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = uo6.M0(2131743124, null);
        }
        b51Var.b.setText(cn.W2(M0));
        return u51.g(eVar, b51Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, z6c z6cVar) {
        if (!LaunchActivity.K1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        u51 t = new b61(frameLayout, z6cVar).t(W(str), null);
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

    public static u51 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static u51 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751335;
            } else {
                i3 = 2131751333;
            }
            M0 = uo6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751336;
            } else {
                i = 2131751334;
            }
            M0 = uo6.M0(i, null);
        }
        b51Var.b.setText(cn.W2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        b51Var.h(i2, new String[0]);
        return u51.g(eVar, b51Var, 5000);
    }

    public static u51 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, gj2 gj2Var) {
        b51 b51Var;
        z6c z6cVar;
        boolean z2;
        f31 f31Var;
        int i6;
        SpannableStringBuilder W2;
        u51 g;
        z6c z6cVar2;
        int i7;
        int i8;
        wd wdVar;
        if (yuc.h(yuc.w0).p() && eVar != null && i <= 1 && j == yuc.h(yuc.w0).n && !z) {
            b51Var = new f51(i2, eVar);
        } else {
            if (eVar != null) {
                z6cVar = eVar.getResourceProvider();
            } else {
                z6cVar = null;
            }
            b51Var = new b51(i3, i4, z6cVar, context);
        }
        b51 b51Var2 = b51Var;
        if (gj2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (gj2Var != null) {
            f31Var = new f31(zArr, gj2Var, (byte) 3);
        } else {
            f31Var = null;
        }
        if (i <= 1) {
            if (j == yuc.h(yuc.w0).n) {
                if (i2 <= 1) {
                    String M0 = uo6.M0(2131750378, null);
                    if (z) {
                        wdVar = new wd((byte) 16);
                    } else {
                        wdVar = new wd((byte) 15);
                    }
                    W2 = cn.R2(M0, -1, 2, wdVar, null);
                } else {
                    W2 = cn.R2(uo6.M0(2131750371, null), -1, 2, new wd((byte) 15), null);
                }
                b51Var2.g(2131624202, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                gj2 gj2Var2 = new gj2(f31Var, eVar, j, (byte) 12);
                boolean y = im3.y(j);
                int i9 = yuc.w0;
                if (y) {
                    TLRPC.Chat O0 = cq7.w1(i9).O0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            W2 = cn.R2(uo6.a0(null, null, 2131750382, O0.title), -1, 2, gj2Var2, null);
                        } else {
                            W2 = cn.W2(uo6.a0(null, null, 2131750382, O0.title));
                        }
                    } else if (eVar != null) {
                        W2 = cn.R2(uo6.a0(null, null, 2131750375, O0.title), -1, 2, gj2Var2, null);
                    } else {
                        W2 = cn.W2(uo6.a0(null, null, 2131750375, O0.title));
                    }
                } else {
                    TLRPC.User b2 = cq7.w1(i9).b2(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750376;
                        } else {
                            i8 = 2131750377;
                        }
                        if (eVar != null) {
                            W2 = cn.R2(uo6.a0(null, null, i8, lvc.k(b2, true)), -1, 2, gj2Var2, null);
                        } else {
                            W2 = cn.W2(uo6.a0(null, null, i8, lvc.k(b2, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750369;
                        } else {
                            i7 = 2131750370;
                        }
                        if (eVar != null) {
                            W2 = cn.R2(uo6.a0(null, null, i7, lvc.k(b2, true)), -1, 2, gj2Var2, null);
                        } else {
                            W2 = cn.W2(uo6.a0(null, null, i7, lvc.k(b2, true)));
                        }
                    }
                }
                b51Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                W2 = cn.W2(uo6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                W2 = cn.W2(uo6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            b51Var2.g(2131624029, 30, 30, new String[0]);
        }
        b51Var2.b.setText(W2);
        if (z2) {
            Context context2 = b51Var2.getContext();
            if (eVar != null) {
                z6cVar2 = eVar.getResourceProvider();
            } else {
                z6cVar2 = null;
            }
            s51 s51Var = new s51(z6cVar2, context2, true, true);
            s51Var.b = null;
            s51Var.c = f31Var;
            b51Var2.setButton(s51Var);
        }
        b51Var2.postDelayed(new v51(b51Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = u51.f(frameLayout, b51Var2, i5);
        } else if (eVar != null) {
            g = u51.g(eVar, b51Var2, i5);
        } else {
            qe8.d();
            return null;
        }
        if (b51Var2 instanceof f51) {
            b51Var2.b.setSingleLine(false);
            b51Var2.b.setMaxLines(i6);
            ((f51) b51Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.u51 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b61.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):u51");
    }

    public static defpackage.u51 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.z6c r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b61.z(org.telegram.ui.ActionBar.e, int, int, z6c):u51");
    }

    public final u51 E(z6c z6cVar) {
        b51 b51Var = new b51(X(), z6cVar);
        b51Var.h(2131623982, new String[0]);
        b51Var.b.setText(uo6.M0(2131745784, null));
        return b(b51Var, 1500);
    }

    public final u51 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        b51 b51Var = new b51(X(), this.c);
        b51Var.g(i, 36, 36, new String[0]);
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
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(i2);
        b51Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(b51Var, i3);
    }

    public final u51 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final u51 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        r51 r51Var = new r51(X(), this.c);
        r51Var.g(i, 36, 36, new String[0]);
        r51Var.b.setText(charSequence);
        r51Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(r51Var, i2);
    }

    public final u51 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        if (i != 0) {
            b51Var.g(i, 36, 36, new String[0]);
        } else {
            b51Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) b51Var.b.getLayoutParams()).leftMargin = cn.M(16.0f);
        }
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setTextDirection(5);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        b51Var.b.setText(charSequence);
        s51 s51Var = new s51(z6cVar, X(), true, z);
        s51Var.e(str);
        s51Var.b = runnable;
        b51Var.setButton(s51Var);
        return b(b51Var, i2);
    }

    public final u51 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final u51 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        z6c z6cVar = this.c;
        r51 r51Var = new r51(X, z6cVar);
        r51Var.g(i, 36, 36, new String[0]);
        r51Var.b.setText(str);
        r51Var.c.setText(charSequence);
        s51 s51Var = new s51(z6cVar, X(), true);
        s51Var.e(str2);
        s51Var.b = runnable;
        r51Var.setButton(s51Var);
        return b(r51Var, 5000);
    }

    public final u51 M(Drawable drawable, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        yi9 yi9Var = b51Var.a;
        yi9Var.setImageDrawable(drawable);
        if (drawable instanceof wj8) {
            ((wj8) drawable).e(yi9Var);
        }
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, 2750);
    }

    public final u51 N(String str, String str2) {
        r51 r51Var = new r51(X(), this.c);
        r51Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) r51Var.d.getLayoutParams()).setMarginStart(cn.M(10.0f));
        r51Var.b.setText(str);
        r51Var.c.setText(str2);
        return b(r51Var, 5000);
    }

    public final u51 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new u51();
        }
        q51 q51Var = new q51(X(), this.c);
        TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(28.0f), true, null, false);
        tz5 c = tz5.c(mk4.y(document.thumbs, cn.M(28.0f), true, y, true), document);
        tz5 c2 = tz5.c(y, document);
        yg0 yg0Var = q51Var.a;
        yg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        yg0Var.getImageReceiver().p0(cn.M(5.0f));
        TextView textView = q51Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(cn.o());
        TextView textView2 = q51Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(q51Var, i);
    }

    public final u51 P(int i, CharSequence charSequence) {
        int i2;
        b51 b51Var = new b51(X(), this.c);
        b51Var.g(i, 36, 36, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(b51Var, i2);
    }

    public final u51 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        b51 b51Var = new b51(X(), this.c);
        b51Var.g(i, i2, i2, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(b51Var, i3);
    }

    public final u51 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new u51();
        }
        q51 q51Var = new q51(X(), this.c);
        TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(28.0f), true, null, false);
        tz5 c = tz5.c(mk4.y(document.thumbs, cn.M(28.0f), true, y, true), document);
        tz5 c2 = tz5.c(y, document);
        yg0 yg0Var = q51Var.a;
        yg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        yg0Var.getImageReceiver().p0(cn.M(5.0f));
        TextView textView = q51Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        q51Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(q51Var, i);
    }

    public final u51 T(String str) {
        b51 b51Var = new b51(X(), null);
        b51Var.h(2131623990, new String[0]);
        b51Var.b.setText(str);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, 1500);
    }

    public final u51 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        b51Var.b.setText(str);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        b51Var.setTimer();
        s51 s51Var = new s51(z6cVar, X(), true, z);
        s51Var.e(uo6.M0(2131743334, null));
        s51Var.b = runnable;
        s51Var.c = runnable2;
        b51Var.setButton(s51Var);
        return b(b51Var, 5000);
    }

    public final u51 V(List list, CharSequence charSequence, CharSequence charSequence2, la7 la7Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        z6c z6cVar = this.c;
        t51 t51Var = new t51(z6cVar, X, z);
        df0 df0Var = t51Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    df0Var.setCount(i4);
                    df0Var.b(i, yuc.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                df0Var.setTranslationX(cn.M(4.0f));
                df0Var.setScaleX(1.2f);
                df0Var.setScaleY(1.2f);
            } else {
                df0Var.setScaleX(1.0f);
                df0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        df0Var.a(false);
        tj6 tj6Var = t51Var.b;
        if (charSequence2 != null) {
            tj6Var.setSingleLine(true);
            tj6Var.setMaxLines(1);
            tj6Var.setText(charSequence);
            tj6 tj6Var2 = t51Var.c;
            tj6Var2.setText(charSequence2);
            tj6Var2.setSingleLine(false);
            tj6Var2.setMaxLines(3);
            LinearLayout linearLayout = t51Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = cn.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += cn.M(f);
                }
                if (uo6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            tj6Var.setSingleLine(false);
            tj6Var.setMaxLines(4);
            tj6Var.setText(charSequence);
            if (tj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = cn.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    tj6Var.setTranslationY(-cn.M(1.0f));
                    M2 += cn.M(f);
                }
                if (uo6.a0) {
                    ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (la7Var != null) {
            s51 s51Var = new s51(z6cVar, X(), true);
            s51Var.e(uo6.M0(2131743334, null));
            s51Var.b = (Runnable) la7Var.b;
            s51Var.c = (Runnable) la7Var.c;
            t51Var.setButton(s51Var);
        }
        return b(t51Var, 5000);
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

    public final u51 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.K1) {
            return new u51();
        }
        if (tL_error == null) {
            return t(uo6.a0(null, null, 2131743328, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final u51 b(y41 y41Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return u51.g(eVar, y41Var, i);
        }
        return u51.f(this.b, y41Var, i);
    }

    public final u51 c(CharSequence charSequence) {
        if (X() == null) {
            return new u51();
        }
        b51 b51Var = new b51(X(), this.c);
        b51Var.h(2131624065, "Shield");
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        b51Var.b.setText(charSequence);
        return b(b51Var, 2750);
    }

    public final u51 e(boolean z) {
        String M0;
        b51 b51Var = new b51(X(), this.c);
        if (z) {
            b51Var.h(2131624066, "Hand");
            M0 = uo6.M0(2131743210, null);
        } else {
            b51Var.h(2131624075, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = uo6.M0(2131743124, null);
        }
        b51Var.b.setText(cn.W2(M0));
        return b(b51Var, 1500);
    }

    public final u51 f(int i, Runnable runnable) {
        b51 b51Var = new b51(X(), null);
        b51Var.h(2131623970, new String[0]);
        String G = uo6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(cn.W2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new rm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        b51Var.b.setText(valueOf);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        return b(b51Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.K1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            u51 t = t(uo6.a0(null, null, 2131743328, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        u51 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final u51 g(String str, ArrayList arrayList) {
        df0 df0Var;
        t51 t51Var = new t51(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            df0Var = t51Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                df0Var.setCount(i3);
                df0Var.b(i2, yuc.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            df0Var.setTranslationX(cn.M(4.0f));
            df0Var.setScaleX(1.2f);
            df0Var.setScaleY(1.2f);
        } else {
            df0Var.setScaleX(1.0f);
            df0Var.setScaleY(1.0f);
        }
        df0Var.a(false);
        tj6 tj6Var = t51Var.b;
        tj6Var.setSingleLine(false);
        tj6Var.setMaxLines(2);
        tj6Var.setText(str);
        if (tj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cn.M(74 - ((3 - i2) * 12));
            if (uo6.a0) {
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (uo6.a0) {
            df0Var.setTranslationX(cn.M(32 - ((i2 - 1) * 12)));
        }
        return b(t51Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                u51 t = t(uo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                u51 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final u51 h(TLRPC.Document document, final int i, final cxc cxcVar) {
        SpannableStringBuilder spannableStringBuilder;
        do6 do6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder W2;
        final TLRPC.InputStickerSet m1 = qh7.m1(document);
        if (m1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet o0 = i57.e0(yuc.w0).o0(m1, true);
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                W2 = cn.W2(uo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    W2 = cn.W2(uo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str));
                } else {
                    W2 = cn.W2(uo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str));
                }
            }
            return r(document, W2, uo6.M0(2131743009, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    cxc cxcVar2 = cxcVar;
                    switch (b) {
                        case 0:
                            cxcVar2.a(inputStickerSet2);
                            return;
                        default:
                            cxcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(cn.W2(uo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(cn.W2(uo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(cn.W2(uo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        z6c z6cVar = this.c;
        if (indexOf >= 0) {
            do6Var = new do6(null, cn.M(100.0f), cn.M(2.0f), z6cVar);
            spannableStringBuilder.setSpan(do6Var, indexOf, indexOf + 11, 33);
            int i2 = d7c.qj;
            do6Var.a(mr2.p(d7c.u0(i2, z6cVar), 32), mr2.p(d7c.u0(i2, z6cVar), 72));
        } else {
            do6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = uo6.M0(2131743009, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                cxc cxcVar2 = cxcVar;
                switch (b) {
                    case 0:
                        cxcVar2.a(inputStickerSet2);
                        return;
                    default:
                        cxcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? b51Var = new b51(X, z6cVar);
        tj6 tj6Var = new tj6(X, null);
        b51Var.d = tj6Var;
        tj6Var.setDisablePaddingsOffset(true);
        tj6Var.setSingleLine();
        tj6Var.setTypeface(Typeface.SANS_SERIF);
        tj6Var.setTextSize(1, 15.0f);
        tj6Var.setEllipsize(TextUtils.TruncateAt.END);
        tj6Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        b51Var.b.setVisibility(8);
        b51Var.addView(tj6Var, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = d7c.qj;
        b51Var.setTextColor(b51Var.getThemedColor(i3));
        if (qh7.N4(document)) {
            inputStickerSet = m1;
            f8c.s(b51Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        b51Var.i(document, new String[0]);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        tj6Var.setText(spannableStringBuilder);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setSingleLine(false);
        tj6Var.setMaxLines(3);
        s51 s51Var = new s51(z6cVar, X(), true);
        s51Var.e(M0);
        s51Var.b = runnable;
        b51Var.setButton(s51Var);
        final u51 b = b(b51Var, 2750);
        if (do6Var != null) {
            y41 y41Var = b.e;
            if (y41Var instanceof z41) {
                do6Var.b = ((z41) y41Var).d;
            }
        }
        i57.e0(yuc.w0).n0(inputStickerSet, null, false, false, new cxc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = cn.W2(uo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, str2));
                    } else if (b2 == 2) {
                        M02 = cn.W2(uo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str2));
                    } else {
                        M02 = cn.W2(uo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str2));
                    }
                } else {
                    M02 = uo6.M0(2131754428, null);
                }
                cn.h3(new f31(b, M02, (byte) 2), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder R2;
        if (yuc.h(yuc.w0).p() && (eVar = this.a) != null) {
            f51 f51Var = new f51(i, eVar);
            if (j == yuc.h(yuc.w0).n) {
                if (i <= 1) {
                    R2 = cn.R2(uo6.M0(2131750378, null), -1, 2, new wd((byte) 15), null);
                } else {
                    R2 = cn.R2(uo6.M0(2131750371, null), -1, 2, new wd((byte) 15), null);
                }
                f51Var.g(2131624202, 36, 36, new String[0]);
                f51Var.b.setText(R2);
                f51Var.b.setSingleLine(false);
                f51Var.b.setMaxLines(2);
                u51 b = b(f51Var, 3500);
                f51Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final u51 i(String str) {
        if (!cn.G3()) {
            return new u51();
        }
        b51 b51Var = new b51(X(), null);
        b51Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        b51Var.b.setText(str);
        return b(b51Var, 1500);
    }

    public final u51 k(boolean z) {
        if (!cn.G3()) {
            return new u51();
        }
        z6c z6cVar = this.c;
        if (z) {
            r51 r51Var = new r51(X(), z6cVar);
            r51Var.g(2131624361, 36, 36, "Wibe", "Circle");
            r51Var.b.setText(uo6.M0(2131748560, null));
            r51Var.c.setText(uo6.M0(2131748558, null));
            return b(r51Var, 2750);
        }
        b51 b51Var = new b51(X(), z6cVar);
        b51Var.g(2131624361, 36, 36, "Wibe", "Circle");
        b51Var.b.setText(uo6.M0(2131748560, null));
        return b(b51Var, 1500);
    }

    public final u51 m(a61 a61Var, int i, int i2, int i3, z6c z6cVar) {
        b51 b51Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            b51Var = new b51(i2, i3, z6cVar, X());
        } else {
            b51Var = new b51(X(), z6cVar);
        }
        z51 z51Var = a61Var.d;
        b51Var.h(z51Var.a, z51Var.b);
        TextView textView = b51Var.b;
        boolean z = a61Var.c;
        String str = a61Var.a;
        if (z) {
            M0 = uo6.G(i, str, new Object[0]);
        } else {
            M0 = uo6.M0(a61Var.b, str);
        }
        textView.setText(cn.R2(M0, -1, 0, new wd((byte) 14), null));
        byte b = a61Var.d.c;
        if (b != 0) {
            b51Var.setIconPaddingBottom(b);
        }
        return b(b51Var, 1500);
    }

    public final u51 n(a61 a61Var, int i, z6c z6cVar) {
        return m(a61Var, i, 0, 0, z6cVar);
    }

    public final u51 o(a61 a61Var, z6c z6cVar) {
        return m(a61Var, 1, 0, 0, z6cVar);
    }

    public final u51 p(long j, String str, String str2) {
        Context X = X();
        z6c z6cVar = this.c;
        p51 p51Var = new p51(X, z6cVar);
        rn rnVar = new rn(1, yuc.w0, j);
        yg0 yg0Var = p51Var.a;
        yg0Var.setAnimatedEmojiDrawable(rnVar);
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.A6, z6cVar), PorterDuff.Mode.SRC_IN));
        p51Var.b.setText(str);
        p51Var.c.setText(str2);
        return b(p51Var, 2750);
    }

    public final u51 q(TLRPC.Document document, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        if (qh7.N4(document)) {
            f8c.s(b51Var.a, d7c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        b51Var.i(document, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        return b(b51Var, 2750);
    }

    public final u51 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        boolean N4 = qh7.N4(document);
        yi9 yi9Var = b51Var.a;
        if (N4) {
            f8c.s(yi9Var, d7c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        b51Var.i(document, new String[0]);
        if (yi9Var.getImageReceiver() != null) {
            yi9Var.getImageReceiver().p0(cn.M(4.0f));
        }
        b51Var.b.setText(charSequence);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        s51 s51Var = new s51(z6cVar, X(), true);
        s51Var.e(str);
        s51Var.b = runnable;
        b51Var.setButton(s51Var);
        return b(b51Var, 2750);
    }

    public final u51 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        r51 r51Var = new r51(X(), this.c);
        boolean N4 = qh7.N4(document);
        yi9 yi9Var = r51Var.a;
        if (N4) {
            f8c.s(yi9Var, d7c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        yi9Var.setAutoRepeat(true);
        yi9Var.g(36, 36, document);
        r51Var.b.setText(str);
        r51Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(r51Var, i);
    }

    public final u51 t(CharSequence charSequence, z6c z6cVar) {
        b51 b51Var = new b51(X(), z6cVar);
        b51Var.h(2131623982, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, 1500);
    }

    public final u51 u(String str, String str2, z6c z6cVar) {
        r51 r51Var = new r51(X(), z6cVar);
        r51Var.g(2131623982, 32, 32, new String[0]);
        r51Var.b.setText(str);
        r51Var.c.setText(str2);
        return b(r51Var, 1500);
    }

    public final u51 w(int i, CharSequence charSequence) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        b51Var.setBackground(d7c.u0(d7c.oj, z6cVar), 12);
        b51Var.a.setImageResource(i);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setLines(2);
        b51Var.b.setMaxLines(4);
        TextView textView = b51Var.b;
        textView.setMaxWidth(ss5.a(textView.getText(), b51Var.b.getPaint()));
        b51Var.b.setLineSpacing(cn.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) b51Var.b.getLayoutParams()).rightMargin = cn.M(12.0f);
        b51Var.setWrapWidth();
        return b(b51Var, 5000);
    }

    public final u51 y(int i, TLRPC.Document document, cv cvVar) {
        String M0;
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        b51Var.g(2131624298, 36, 36, new String[0]);
        b51Var.removeView(b51Var.b);
        bo boVar = new bo(b51Var.getContext());
        b51Var.b = boVar;
        boVar.setTypeface(Typeface.SANS_SERIF);
        b51Var.b.setTextSize(1, 15.0f);
        b51Var.b.setEllipsize(TextUtils.TruncateAt.END);
        b51Var.b.setPadding(0, 0, 0, cn.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new co(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = b51Var.b;
        if (i > 1) {
            M0 = uo6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = uo6.M0(2131745440, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (cvVar != null) {
            s51 s51Var = new s51(z6cVar, X(), true);
            s51Var.e(uo6.M0(2131743009, null));
            s51Var.b = cvVar;
            b51Var.setButton(s51Var);
        }
        b51Var.setTextColor(d7c.u0(d7c.qj, z6cVar));
        b51Var.addView(b51Var.b, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(b51Var, 2750);
    }

    public b61(FrameLayout frameLayout, z6c z6cVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = z6cVar;
    }
}
