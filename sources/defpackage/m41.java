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
public final class m41 {
    public final e a;
    public final FrameLayout b;
    public final yxb c;

    public m41(e eVar) {
        if (eVar != null && eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().x()) {
            this.a = null;
            ef8 currentPeerView = eVar.getLastStoryViewer().o0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.D0 : null;
            this.c = eVar.getLastStoryViewer().E;
            return;
        }
        this.a = eVar;
        this.b = null;
        this.c = eVar != null ? eVar.getResourceProvider() : null;
    }

    public static e41 A(e eVar, boolean z, yxb yxbVar) {
        int i;
        if (z) {
            i = 3;
        } else {
            i = 4;
        }
        return z(eVar, i, 0, yxbVar);
    }

    public static e41 B(e eVar, boolean z, mv6 mv6Var, nn1 nn1Var, yxb yxbVar) {
        int i;
        String str;
        int i2;
        int i3;
        l31 l31Var = new l31(eVar.getParentActivity(), yxbVar);
        if (z) {
            i = 2131624056;
        } else {
            i = 2131624062;
        }
        l31Var.g(i, 28, 28, "Pin", "Line");
        TextView textView = l31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i2 = 2131748262;
        } else {
            str = "MessageUnpinnedHint";
            i2 = 2131748177;
        }
        textView.setText(hi6.M0(i2, str));
        if (!z) {
            c41 c41Var = new c41(yxbVar, eVar.getParentActivity(), true);
            c41Var.b = mv6Var;
            c41Var.c = nn1Var;
            l31Var.setButton(c41Var);
            i3 = 5000;
        } else {
            i3 = 1500;
        }
        return e41.g(eVar, l31Var, i3);
    }

    public static e41 C(String str, e eVar) {
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        l31Var.h(2131624050, "Shield");
        ps9.q("UserSetAsAdminHint", null, 2131743238, new Object[]{str}, l31Var.b);
        return e41.g(eVar, l31Var, 1500);
    }

    public static e41 D(e eVar, TLRPC.User user, String str) {
        String str2;
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        l31Var.h(2131624051, "Hand");
        if (user.deleted) {
            str2 = hi6.a0("HiddenName", null, 2131749049, new Object[0]);
        } else {
            str2 = user.first_name;
        }
        ps9.q("UserRemovedFromChatHint", null, 2131743289, new Object[]{str2, str}, l31Var.b);
        return e41.g(eVar, l31Var, 1500);
    }

    public static e41 F(FrameLayout frameLayout, boolean z) {
        l41 l41Var;
        m41 m41Var = new m41(frameLayout, null);
        if (z) {
            l41Var = l41.h;
        } else {
            l41Var = l41.e;
        }
        return m41Var.m(l41Var, 1, -115203550, -1, null);
    }

    public static e41 S(int i, yxb yxbVar, e eVar) {
        String M0;
        l31 l31Var = new l31(eVar.getParentActivity(), yxbVar);
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                M0 = hi6.M0(2131744910, null);
                z = false;
            } else {
                id8.h();
                return null;
            }
        } else {
            M0 = hi6.M0(2131744908, null);
        }
        if (z) {
            l31Var.h(2131624200, new String[0]);
        } else {
            l31Var.h(2131624199, new String[0]);
        }
        l31Var.b.setText(M0);
        return e41.g(eVar, l31Var, 1500);
    }

    public static String W(String str) {
        if ("STARGIFT_ALREADY_TRANSFERRED".equals(str)) {
            return hi6.M0(2131749686, null);
        }
        return hi6.a0(null, null, 2131743436, str);
    }

    public static m41 Y() {
        e S = LaunchActivity.S();
        if (S == null) {
            return new m41(x21.a(a.b), null);
        }
        Dialog dialog = S.visibleDialog;
        if (dialog instanceof vy0) {
            return new m41(((vy0) dialog).c, S.getResourceProvider());
        }
        if (dialog instanceof hz) {
            return new m41(((hz) dialog).b, S.getResourceProvider());
        }
        return b0(S);
    }

    public static boolean a(e eVar) {
        if (eVar != null && eVar.getParentActivity() != null && eVar.getLayoutContainer() != null) {
            return true;
        }
        return false;
    }

    public static m41 a0(FrameLayout frameLayout, yxb yxbVar) {
        return new m41(frameLayout, yxbVar);
    }

    public static m41 b0(e eVar) {
        if (eVar == null) {
            return Y();
        }
        return new m41(eVar);
    }

    public static void c0(String str) {
        if (!LaunchActivity.F1) {
            return;
        }
        Y().t(W(str), null).j();
    }

    public static e41 d(e eVar, boolean z) {
        String M0;
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            l31Var.h(2131624051, "Hand");
            M0 = hi6.M0(2131743319, null);
        } else {
            l31Var.h(2131624060, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = hi6.M0(2131743233, null);
        }
        l31Var.b.setText(bm.V2(M0));
        return e41.g(eVar, l31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, yxb yxbVar) {
        if (!LaunchActivity.F1) {
            return;
        }
        if (frameLayout == null) {
            c0(str);
            return;
        }
        e41 t = new m41(frameLayout, yxbVar).t(W(str), null);
        t.s = false;
        t.j();
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.F1) {
            if (tL_error != null && tL_error.code == 406) {
                return;
            }
            Y().t(W(tL_error.text), null).j();
        }
    }

    public static e41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static e41 l(String str, e eVar, boolean z) {
        int i;
        String M0;
        int i2;
        int i3;
        l31 l31Var = new l31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            if (z) {
                i3 = 2131751371;
            } else {
                i3 = 2131751369;
            }
            M0 = hi6.a0(null, null, i3, str);
        } else {
            if (z) {
                i = 2131751372;
            } else {
                i = 2131751370;
            }
            M0 = hi6.M0(i, null);
        }
        l31Var.b.setText(bm.V2(M0));
        if (!z && str == null) {
            i2 = 2131623990;
        } else {
            i2 = 2131624007;
        }
        l31Var.h(i2, new String[0]);
        return e41.g(eVar, l31Var, 5000);
    }

    public static e41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, bh2 bh2Var) {
        l31 l31Var;
        yxb yxbVar;
        boolean z2;
        i41 i41Var;
        int i6;
        SpannableStringBuilder V2;
        e41 g;
        yxb yxbVar2;
        int i7;
        int i8;
        vc vcVar;
        if (dlc.h(dlc.t0).p() && eVar != null && i <= 1 && j == dlc.h(dlc.t0).n && !z) {
            l31Var = new p31(i2, eVar);
        } else {
            if (eVar != null) {
                yxbVar = eVar.getResourceProvider();
            } else {
                yxbVar = null;
            }
            l31Var = new l31(i3, i4, yxbVar, context);
        }
        l31 l31Var2 = l31Var;
        if (bh2Var == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean[] zArr = {false};
        if (bh2Var != null) {
            i41Var = new i41(zArr, bh2Var, (byte) 1);
        } else {
            i41Var = null;
        }
        if (i <= 1) {
            if (j == dlc.h(dlc.t0).n) {
                if (i2 <= 1) {
                    String M0 = hi6.M0(2131750449, null);
                    if (z) {
                        vcVar = new vc((byte) 16);
                    } else {
                        vcVar = new vc((byte) 15);
                    }
                    V2 = bm.Q2(M0, -1, 2, vcVar, null);
                } else {
                    V2 = bm.Q2(hi6.M0(2131750442, null), -1, 2, new vc((byte) 15), null);
                }
                l31Var2.g(2131624188, 30, 30, new String[0]);
                i6 = 2;
            } else {
                i6 = 2;
                bh2 bh2Var2 = new bh2(i41Var, eVar, j, (byte) 12);
                boolean y = si3.y(j);
                int i9 = dlc.t0;
                if (y) {
                    TLRPC.Chat M02 = lj7.s1(i9).M0(Long.valueOf(-j));
                    if (i2 <= 1) {
                        if (eVar != null) {
                            V2 = bm.Q2(hi6.a0(null, null, 2131750453, M02.title), -1, 2, bh2Var2, null);
                        } else {
                            V2 = bm.V2(hi6.a0(null, null, 2131750453, M02.title));
                        }
                    } else if (eVar != null) {
                        V2 = bm.Q2(hi6.a0(null, null, 2131750446, M02.title), -1, 2, bh2Var2, null);
                    } else {
                        V2 = bm.V2(hi6.a0(null, null, 2131750446, M02.title));
                    }
                } else {
                    TLRPC.User X1 = lj7.s1(i9).X1(Long.valueOf(j));
                    if (i2 <= 1) {
                        if (z2) {
                            i8 = 2131750447;
                        } else {
                            i8 = 2131750448;
                        }
                        if (eVar != null) {
                            V2 = bm.Q2(hi6.a0(null, null, i8, rlc.k(X1, true)), -1, 2, bh2Var2, null);
                        } else {
                            V2 = bm.V2(hi6.a0(null, null, i8, rlc.k(X1, true)));
                        }
                    } else {
                        if (z2) {
                            i7 = 2131750440;
                        } else {
                            i7 = 2131750441;
                        }
                        if (eVar != null) {
                            V2 = bm.Q2(hi6.a0(null, null, i7, rlc.k(X1, true)), -1, 2, bh2Var2, null);
                        } else {
                            V2 = bm.V2(hi6.a0(null, null, i7, rlc.k(X1, true)));
                        }
                    }
                }
                l31Var2.g(2131624029, 30, 30, new String[0]);
            }
        } else {
            i6 = 2;
            if (i2 <= 1) {
                V2 = bm.V2(hi6.G(i, "FwdMessageToManyChats", new Object[0]));
            } else {
                V2 = bm.V2(hi6.G(i, "FwdMessagesToManyChats", new Object[0]));
            }
            l31Var2.g(2131624029, 30, 30, new String[0]);
        }
        l31Var2.b.setText(V2);
        if (z2) {
            Context context2 = l31Var2.getContext();
            if (eVar != null) {
                yxbVar2 = eVar.getResourceProvider();
            } else {
                yxbVar2 = null;
            }
            c41 c41Var = new c41(yxbVar2, context2, true, true);
            c41Var.b = null;
            c41Var.c = i41Var;
            l31Var2.setButton(c41Var);
        }
        l31Var2.postDelayed(new f41(l31Var2, (byte) 0), 300L);
        if (frameLayout != null) {
            g = e41.f(frameLayout, l31Var2, i5);
        } else if (eVar != null) {
            g = e41.g(eVar, l31Var2, i5);
        } else {
            id8.h();
            return null;
        }
        if (l31Var2 instanceof p31) {
            l31Var2.b.setSingleLine(false);
            l31Var2.b.setMaxLines(i6);
            ((p31) l31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    public static defpackage.e41 x(android.app.Activity r7, android.widget.FrameLayout r8, int r9, long r10, int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m41.x(android.app.Activity, android.widget.FrameLayout, int, long, int, int):e41");
    }

    public static defpackage.e41 z(org.telegram.ui.ActionBar.e r6, int r7, int r8, defpackage.yxb r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m41.z(org.telegram.ui.ActionBar.e, int, int, yxb):e41");
    }

    public final e41 E(yxb yxbVar) {
        l31 l31Var = new l31(X(), yxbVar);
        l31Var.h(2131623982, new String[0]);
        l31Var.b.setText(hi6.M0(2131745862, null));
        return b(l31Var, 1500);
    }

    public final e41 G(int i, int i2, CharSequence charSequence) {
        int i3;
        SpannableStringBuilder spannableStringBuilder;
        l31 l31Var = new l31(X(), this.c);
        l31Var.g(i, 36, 36, new String[0]);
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
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(i2);
        l31Var.b.setText(charSequence);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(l31Var, i3);
    }

    public final e41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final e41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        int i2;
        b41 b41Var = new b41(X(), this.c);
        b41Var.g(i, 36, 36, new String[0]);
        b41Var.b.setText(charSequence);
        b41Var.c.setText(charSequence2);
        if (charSequence2.length() + charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(b41Var, i2);
    }

    public final e41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        yxb yxbVar = this.c;
        l31 l31Var = new l31(X, yxbVar);
        if (i != 0) {
            l31Var.g(i, 36, 36, new String[0]);
        } else {
            l31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) l31Var.b.getLayoutParams()).leftMargin = bm.M(16.0f);
        }
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setTextDirection(5);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        l31Var.b.setText(charSequence);
        c41 c41Var = new c41(yxbVar, X(), true, z);
        c41Var.e(str);
        c41Var.b = runnable;
        l31Var.setButton(c41Var);
        return b(l31Var, i2);
    }

    public final e41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        int i2;
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return J(i, charSequence, str, i2, false, runnable);
    }

    public final e41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        yxb yxbVar = this.c;
        b41 b41Var = new b41(X, yxbVar);
        b41Var.g(i, 36, 36, new String[0]);
        b41Var.b.setText(str);
        b41Var.c.setText(charSequence);
        c41 c41Var = new c41(yxbVar, X(), true);
        c41Var.e(str2);
        c41Var.b = runnable;
        b41Var.setButton(c41Var);
        return b(b41Var, 5000);
    }

    public final e41 M(Drawable drawable, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        gb9 gb9Var = l31Var.a;
        gb9Var.setImageDrawable(drawable);
        if (drawable instanceof rc8) {
            ((rc8) drawable).e(gb9Var);
        }
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, 2750);
    }

    public final e41 N(String str, String str2) {
        b41 b41Var = new b41(X(), this.c);
        b41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) b41Var.d.getLayoutParams()).setMarginStart(bm.M(10.0f));
        b41Var.b.setText(str);
        b41Var.c.setText(str2);
        return b(b41Var, 5000);
    }

    public final e41 O(TLRPC.Document document, String str, String str2) {
        int i;
        if (document == null) {
            return new e41();
        }
        a41 a41Var = new a41(X(), this.c);
        TLRPC.PhotoSize x = wf4.x(document.thumbs, bm.M(28.0f), true, null, false);
        st5 c = st5.c(wf4.x(document.thumbs, bm.M(28.0f), true, x, true), document);
        st5 c2 = st5.c(x, document);
        mf0 mf0Var = a41Var.a;
        mf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        mf0Var.getImageReceiver().q0(bm.M(5.0f));
        TextView textView = a41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(bm.o());
        TextView textView2 = a41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        if (str2.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(a41Var, i);
    }

    public final e41 P(int i, CharSequence charSequence) {
        int i2;
        l31 l31Var = new l31(X(), this.c);
        l31Var.g(i, 36, 36, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setMaxLines(4);
        if (charSequence.length() < 20) {
            i2 = 1500;
        } else {
            i2 = 2750;
        }
        return b(l31Var, i2);
    }

    public final e41 Q(int i, int i2, CharSequence charSequence) {
        int i3;
        l31 l31Var = new l31(X(), this.c);
        l31Var.g(i, i2, i2, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        if (charSequence.length() < 20) {
            i3 = 1500;
        } else {
            i3 = 2750;
        }
        return b(l31Var, i3);
    }

    public final e41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        int i;
        if (document == null) {
            return new e41();
        }
        a41 a41Var = new a41(X(), this.c);
        TLRPC.PhotoSize x = wf4.x(document.thumbs, bm.M(28.0f), true, null, false);
        st5 c = st5.c(wf4.x(document.thumbs, bm.M(28.0f), true, x, true), document);
        st5 c2 = st5.c(x, document);
        mf0 mf0Var = a41Var.a;
        mf0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        mf0Var.getImageReceiver().q0(bm.M(5.0f));
        TextView textView = a41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        a41Var.c.setVisibility(8);
        if (spannableStringBuilder.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(a41Var, i);
    }

    public final e41 T(String str) {
        l31 l31Var = new l31(X(), null);
        l31Var.h(2131623990, new String[0]);
        l31Var.b.setText(str);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, 1500);
    }

    public final e41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        yxb yxbVar = this.c;
        l31 l31Var = new l31(X, yxbVar);
        l31Var.b.setText(str);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        l31Var.setTimer();
        c41 c41Var = new c41(yxbVar, X(), true, z);
        c41Var.e(hi6.M0(2131743443, null));
        c41Var.b = runnable;
        c41Var.c = runnable2;
        l31Var.setButton(c41Var);
        return b(l31Var, 5000);
    }

    public final e41 V(List list, CharSequence charSequence, CharSequence charSequence2, u37 u37Var) {
        boolean z;
        float f;
        int i;
        Context X = X();
        if (charSequence2 != null) {
            z = true;
        } else {
            z = false;
        }
        yxb yxbVar = this.c;
        d41 d41Var = new d41(yxbVar, X, z);
        sd0 sd0Var = d41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    sd0Var.setCount(i4);
                    sd0Var.b(i, dlc.t0, tLObject);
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
        fd6 fd6Var = d41Var.b;
        if (charSequence2 != null) {
            fd6Var.setSingleLine(true);
            fd6Var.setMaxLines(1);
            fd6Var.setText(charSequence);
            fd6 fd6Var2 = d41Var.c;
            fd6Var2.setText(charSequence2);
            fd6Var2.setSingleLine(false);
            fd6Var2.setMaxLines(3);
            LinearLayout linearLayout = d41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = bm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += bm.M(f);
                }
                if (hi6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            fd6Var.setSingleLine(false);
            fd6Var.setMaxLines(4);
            fd6Var.setText(charSequence);
            if (fd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = bm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    fd6Var.setTranslationY(-bm.M(1.0f));
                    M2 += bm.M(f);
                }
                if (hi6.a0) {
                    ((ViewGroup.MarginLayoutParams) fd6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) fd6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (u37Var != null) {
            c41 c41Var = new c41(yxbVar, X(), true);
            c41Var.e(hi6.M0(2131743443, null));
            c41Var.b = (Runnable) u37Var.b;
            c41Var.c = (Runnable) u37Var.c;
            d41Var.setButton(c41Var);
        }
        return b(d41Var, 5000);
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

    public final e41 Z(TLRPC.TL_error tL_error) {
        if (!LaunchActivity.F1) {
            return new e41();
        }
        if (tL_error == null) {
            return t(hi6.a0(null, null, 2131743437, new Object[0]), null);
        }
        return t(W(tL_error.text), null);
    }

    public final e41 b(i31 i31Var, int i) {
        e eVar = this.a;
        if (eVar != null) {
            return e41.g(eVar, i31Var, i);
        }
        return e41.f(this.b, i31Var, i);
    }

    public final e41 c(CharSequence charSequence) {
        if (X() == null) {
            return new e41();
        }
        l31 l31Var = new l31(X(), this.c);
        l31Var.h(2131624050, "Shield");
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        l31Var.b.setText(charSequence);
        return b(l31Var, 2750);
    }

    public final e41 e(boolean z) {
        String M0;
        l31 l31Var = new l31(X(), this.c);
        if (z) {
            l31Var.h(2131624051, "Hand");
            M0 = hi6.M0(2131743319, null);
        } else {
            l31Var.h(2131624060, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = hi6.M0(2131743233, null);
        }
        l31Var.b.setText(bm.V2(M0));
        return b(l31Var, 1500);
    }

    public final e41 f(int i, Runnable runnable) {
        l31 l31Var = new l31(X(), null);
        l31Var.h(2131623970, new String[0]);
        String G = hi6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(bm.V2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new ql(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        l31Var.b.setText(valueOf);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        return b(l31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (!LaunchActivity.F1) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            e41 t = t(hi6.a0(null, null, 2131743437, new Object[0]), null);
            t.s = false;
            t.k(z);
            return;
        }
        e41 t2 = t(W(str), null);
        t2.s = false;
        t2.k(z);
    }

    public final e41 g(String str, ArrayList arrayList) {
        sd0 sd0Var;
        d41 d41Var = new d41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            sd0Var = d41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                sd0Var.setCount(i3);
                sd0Var.b(i2, dlc.t0, tLObject);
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
        fd6 fd6Var = d41Var.b;
        fd6Var.setSingleLine(false);
        fd6Var.setMaxLines(2);
        fd6Var.setText(str);
        if (fd6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = bm.M(74 - ((3 - i2) * 12));
            if (hi6.a0) {
                ((ViewGroup.MarginLayoutParams) fd6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) fd6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (hi6.a0) {
            sd0Var.setTranslationX(bm.M(32 - ((i2 - 1) * 12)));
        }
        return b(d41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.F1) {
            if (tL_error == null) {
                e41 t = t(hi6.a0(null, null, 2131743437, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                e41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final e41 h(TLRPC.Document document, final int i, final xmc xmcVar) {
        SpannableStringBuilder spannableStringBuilder;
        qh6 qh6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        SpannableStringBuilder V2;
        final TLRPC.InputStickerSet j1 = ab7.j1(document);
        if (j1 == null) {
            return null;
        }
        TLRPC.TL_messages_stickerSet n0 = py6.d0(dlc.t0).n0(j1, true);
        if (n0 != null && (stickerSet = n0.set) != null) {
            if (i == 1) {
                V2 = bm.V2(hi6.a0("TopicContainsEmojiPackSingle", null, 2131743582, stickerSet.title));
            } else {
                String str = stickerSet.title;
                if (i == 2) {
                    V2 = bm.V2(hi6.a0("StoryContainsEmojiPackSingle", null, 2131744256, str));
                } else {
                    V2 = bm.V2(hi6.a0("MessageContainsEmojiPackSingle", null, 2131748314, str));
                }
            }
            return r(document, V2, hi6.M0(2131743118, null), new Runnable() {
                @Override
                public final void run() {
                    byte b = r3;
                    TLRPC.InputStickerSet inputStickerSet2 = j1;
                    xmc xmcVar2 = xmcVar;
                    switch (b) {
                        case 0:
                            xmcVar2.a(inputStickerSet2);
                            return;
                        default:
                            xmcVar2.a(inputStickerSet2);
                            return;
                    }
                }
            });
        }
        if (i == 1) {
            spannableStringBuilder = new SpannableStringBuilder(bm.V2(hi6.a0("TopicContainsEmojiPackSingle", null, 2131743582, "<{LOADING}>")));
        } else if (i == 2) {
            spannableStringBuilder = new SpannableStringBuilder(bm.V2(hi6.a0("StoryContainsEmojiPackSingle", null, 2131744256, "<{LOADING}>")));
        } else {
            spannableStringBuilder = new SpannableStringBuilder(bm.V2(hi6.a0("MessageContainsEmojiPackSingle", null, 2131748314, "<{LOADING}>")));
        }
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        yxb yxbVar = this.c;
        if (indexOf >= 0) {
            qh6Var = new qh6(null, bm.M(100.0f), bm.M(2.0f), yxbVar);
            spannableStringBuilder.setSpan(qh6Var, indexOf, indexOf + 11, 33);
            int i2 = cyb.qj;
            qh6Var.a(hp2.o(cyb.u0(i2, yxbVar), 32), hp2.o(cyb.u0(i2, yxbVar), 72));
        } else {
            qh6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = hi6.M0(2131743118, null);
        Runnable runnable = new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                TLRPC.InputStickerSet inputStickerSet2 = j1;
                xmc xmcVar2 = xmcVar;
                switch (b) {
                    case 0:
                        xmcVar2.a(inputStickerSet2);
                        return;
                    default:
                        xmcVar2.a(inputStickerSet2);
                        return;
                }
            }
        };
        Context X = X();
        ?? l31Var = new l31(X, yxbVar);
        fd6 fd6Var = new fd6(X, null);
        l31Var.d = fd6Var;
        fd6Var.setDisablePaddingsOffset(true);
        fd6Var.setSingleLine();
        fd6Var.setTypeface(Typeface.SANS_SERIF);
        fd6Var.setTextSize(1, 15.0f);
        fd6Var.setEllipsize(TextUtils.TruncateAt.END);
        fd6Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        l31Var.b.setVisibility(8);
        l31Var.addView(fd6Var, h3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = cyb.qj;
        l31Var.setTextColor(l31Var.getThemedColor(i3));
        if (ab7.D4(document)) {
            inputStickerSet = j1;
            ezb.s(l31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = j1;
        }
        l31Var.i(document, new String[0]);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        fd6Var.setText(spannableStringBuilder);
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setSingleLine(false);
        fd6Var.setMaxLines(3);
        c41 c41Var = new c41(yxbVar, X(), true);
        c41Var.e(M0);
        c41Var.b = runnable;
        l31Var.setButton(c41Var);
        final e41 b = b(l31Var, 2750);
        if (qh6Var != null) {
            i31 i31Var = b.e;
            if (i31Var instanceof j31) {
                qh6Var.b = ((j31) i31Var).d;
            }
        }
        py6.d0(dlc.t0).m0(inputStickerSet, null, false, false, new xmc() {
            @Override
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && (stickerSet2 = tL_messages_stickerSet.set) != null) {
                    String str2 = stickerSet2.title;
                    byte b2 = i;
                    if (b2 == 1) {
                        M02 = bm.V2(hi6.a0("TopicContainsEmojiPackSingle", null, 2131743582, str2));
                    } else if (b2 == 2) {
                        M02 = bm.V2(hi6.a0("StoryContainsEmojiPackSingle", null, 2131744256, str2));
                    } else {
                        M02 = bm.V2(hi6.a0("MessageContainsEmojiPackSingle", null, 2131748314, str2));
                    }
                } else {
                    M02 = hi6.M0(2131754428, null);
                }
                bm.g3(new i41(b, M02, (byte) 0), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        SpannableStringBuilder Q2;
        if (dlc.h(dlc.t0).p() && (eVar = this.a) != null) {
            p31 p31Var = new p31(i, eVar);
            if (j == dlc.h(dlc.t0).n) {
                if (i <= 1) {
                    Q2 = bm.Q2(hi6.M0(2131750449, null), -1, 2, new vc((byte) 15), null);
                } else {
                    Q2 = bm.Q2(hi6.M0(2131750442, null), -1, 2, new vc((byte) 15), null);
                }
                p31Var.g(2131624188, 36, 36, new String[0]);
                p31Var.b.setText(Q2);
                p31Var.b.setSingleLine(false);
                p31Var.b.setMaxLines(2);
                e41 b = b(p31Var, 3500);
                p31Var.setBulletin(b);
                b.s = false;
                b.k(true);
                return true;
            }
        }
        return false;
    }

    public final e41 i(String str) {
        if (!bm.F3()) {
            return new e41();
        }
        l31 l31Var = new l31(X(), null);
        l31Var.g(2131623994, 36, 36, "NULL ROTATION", "Back", "Front");
        l31Var.b.setText(str);
        return b(l31Var, 1500);
    }

    public final e41 k(boolean z) {
        if (!bm.F3()) {
            return new e41();
        }
        yxb yxbVar = this.c;
        if (z) {
            b41 b41Var = new b41(X(), yxbVar);
            b41Var.g(2131624344, 36, 36, "Wibe", "Circle");
            b41Var.b.setText(hi6.M0(2131748639, null));
            b41Var.c.setText(hi6.M0(2131748637, null));
            return b(b41Var, 2750);
        }
        l31 l31Var = new l31(X(), yxbVar);
        l31Var.g(2131624344, 36, 36, "Wibe", "Circle");
        l31Var.b.setText(hi6.M0(2131748639, null));
        return b(l31Var, 1500);
    }

    public final e41 m(l41 l41Var, int i, int i2, int i3, yxb yxbVar) {
        l31 l31Var;
        String M0;
        if (i2 != 0 && i3 != 0) {
            l31Var = new l31(i2, i3, yxbVar, X());
        } else {
            l31Var = new l31(X(), yxbVar);
        }
        k41 k41Var = l41Var.d;
        l31Var.h(k41Var.a, k41Var.b);
        TextView textView = l31Var.b;
        boolean z = l41Var.c;
        String str = l41Var.a;
        if (z) {
            M0 = hi6.G(i, str, new Object[0]);
        } else {
            M0 = hi6.M0(l41Var.b, str);
        }
        textView.setText(bm.Q2(M0, -1, 0, new vc((byte) 14), null));
        byte b = l41Var.d.c;
        if (b != 0) {
            l31Var.setIconPaddingBottom(b);
        }
        return b(l31Var, 1500);
    }

    public final e41 n(l41 l41Var, int i, yxb yxbVar) {
        return m(l41Var, i, 0, 0, yxbVar);
    }

    public final e41 o(l41 l41Var, yxb yxbVar) {
        return m(l41Var, 1, 0, 0, yxbVar);
    }

    public final e41 p(long j, String str, String str2) {
        Context X = X();
        yxb yxbVar = this.c;
        z31 z31Var = new z31(X, yxbVar);
        qm qmVar = new qm(1, dlc.t0, j);
        mf0 mf0Var = z31Var.a;
        mf0Var.setAnimatedEmojiDrawable(qmVar);
        mf0Var.setEmojiColorFilter(new PorterDuffColorFilter(cyb.u0(cyb.A6, yxbVar), PorterDuff.Mode.SRC_IN));
        z31Var.b.setText(str);
        z31Var.c.setText(str2);
        return b(z31Var, 2750);
    }

    public final e41 q(TLRPC.Document document, CharSequence charSequence) {
        l31 l31Var = new l31(X(), this.c);
        if (ab7.D4(document)) {
            ezb.s(l31Var.a, cyb.qj, null, PorterDuff.Mode.SRC_IN);
        }
        l31Var.i(document, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        return b(l31Var, 2750);
    }

    public final e41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        yxb yxbVar = this.c;
        l31 l31Var = new l31(X, yxbVar);
        boolean D4 = ab7.D4(document);
        gb9 gb9Var = l31Var.a;
        if (D4) {
            ezb.s(gb9Var, cyb.qj, null, PorterDuff.Mode.SRC_IN);
        }
        l31Var.i(document, new String[0]);
        if (gb9Var.getImageReceiver() != null) {
            gb9Var.getImageReceiver().q0(bm.M(4.0f));
        }
        l31Var.b.setText(charSequence);
        l31Var.b.setTextSize(1, 14.0f);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(3);
        c41 c41Var = new c41(yxbVar, X(), true);
        c41Var.e(str);
        c41Var.b = runnable;
        l31Var.setButton(c41Var);
        return b(l31Var, 2750);
    }

    public final e41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        int i;
        b41 b41Var = new b41(X(), this.c);
        boolean D4 = ab7.D4(document);
        gb9 gb9Var = b41Var.a;
        if (D4) {
            ezb.s(gb9Var, cyb.qj, null, PorterDuff.Mode.SRC_IN);
        }
        gb9Var.setAutoRepeat(true);
        gb9Var.g(36, 36, document);
        b41Var.b.setText(str);
        b41Var.c.setText(charSequence);
        if (charSequence.length() + str.length() < 20) {
            i = 1500;
        } else {
            i = 2750;
        }
        return b(b41Var, i);
    }

    public final e41 t(CharSequence charSequence, yxb yxbVar) {
        l31 l31Var = new l31(X(), yxbVar);
        l31Var.h(2131623982, new String[0]);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setMaxLines(2);
        return b(l31Var, 1500);
    }

    public final e41 u(String str, String str2, yxb yxbVar) {
        b41 b41Var = new b41(X(), yxbVar);
        b41Var.g(2131623982, 32, 32, new String[0]);
        b41Var.b.setText(str);
        b41Var.c.setText(str2);
        return b(b41Var, 1500);
    }

    public final e41 w(int i, CharSequence charSequence) {
        Context X = X();
        yxb yxbVar = this.c;
        l31 l31Var = new l31(X, yxbVar);
        l31Var.setBackground(cyb.u0(cyb.oj, yxbVar), 12);
        l31Var.a.setImageResource(i);
        l31Var.b.setText(charSequence);
        l31Var.b.setSingleLine(false);
        l31Var.b.setLines(2);
        l31Var.b.setMaxLines(4);
        TextView textView = l31Var.b;
        textView.setMaxWidth(um5.a(textView.getText(), l31Var.b.getPaint()));
        l31Var.b.setLineSpacing(bm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) l31Var.b.getLayoutParams()).rightMargin = bm.M(12.0f);
        l31Var.setWrapWidth();
        return b(l31Var, 5000);
    }

    public final e41 y(int i, TLRPC.Document document, au auVar) {
        String M0;
        Context X = X();
        yxb yxbVar = this.c;
        l31 l31Var = new l31(X, yxbVar);
        l31Var.g(2131624284, 36, 36, new String[0]);
        l31Var.removeView(l31Var.b);
        an anVar = new an(l31Var.getContext());
        l31Var.b = anVar;
        anVar.setTypeface(Typeface.SANS_SERIF);
        l31Var.b.setTextSize(1, 15.0f);
        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        l31Var.b.setPadding(0, 0, 0, bm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(bm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new bn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        TextView textView = l31Var.b;
        if (i > 1) {
            M0 = hi6.G(i, "SavedTagMessagesTagged", new Object[0]);
        } else {
            M0 = hi6.M0(2131745518, null);
        }
        textView.setText(new SpannableStringBuilder(M0).append((CharSequence) " ").append((CharSequence) spannableString));
        if (auVar != null) {
            c41 c41Var = new c41(yxbVar, X(), true);
            c41Var.e(hi6.M0(2131743118, null));
            c41Var.b = auVar;
            l31Var.setButton(c41Var);
        }
        l31Var.setTextColor(cyb.u0(cyb.qj, yxbVar));
        l31Var.addView(l31Var.b, h3f.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(l31Var, 2750);
    }

    public m41(FrameLayout frameLayout, yxb yxbVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = yxbVar;
    }
}
