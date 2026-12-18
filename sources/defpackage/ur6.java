package defpackage;

import android.content.ClipboardManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.tgnet.TLRPC;
public final class ur6 extends r4b {
    public boolean H;
    public int I;
    public int J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public Bundle P;
    public boolean Q;
    public Timer R;
    public final Object S;
    public int T;
    public double U;
    public boolean V;
    public Bundle W;
    public final byte a;
    public TLRPC.TL_auth_sentCode a0;
    public final l98 b;
    public final sr6 b0;
    public final n7 c;
    public final sr6 c0;
    public final vq6 d;
    public float d0;
    public final TextView e;
    public final ut6 e0;
    public final TextView f;
    public final ei9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final ws6 w;
    public boolean x;
    public boolean y;

    public ur6(defpackage.ut6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur6.<init>(ut6, android.content.Context, int):void");
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        if (i <= 0 && length >= str.length()) {
            return str;
        }
        return str.substring(i, length);
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        ut6 ut6Var = this.e0;
        ut6Var.G1(true, true);
        int i = this.J;
        if (i != 0) {
            ut6Var.S1(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override
    public final void d() {
        this.V = false;
    }

    @Override
    public final void g() {
        cm.r(this.b0);
    }

    @Override
    public String getHeaderName() {
        return on6.M0(2131747941, "NewPassword");
    }

    @Override
    public final void h(String str) {
        if (this.V) {
            return;
        }
        String obj = this.c.getText().toString();
        if (obj.length() == 0) {
            r(false);
        } else if (!o(obj)) {
            r(true);
        } else {
            this.V = true;
            TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
            tL_auth_signIn.phone_number = this.K;
            tL_auth_signIn.phone_code = obj;
            tL_auth_signIn.phone_code_hash = this.L;
            tL_auth_signIn.flags |= 1;
            ut6 ut6Var = this.e0;
            ut6Var.J1(ut6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new or6(this, tL_auth_signIn, (byte) 0), 10), true);
            ut6Var.T1(true, true);
        }
    }

    @Override
    public final void i() {
        p(true);
    }

    @Override
    public final void j() {
        cm.g3(new sr6(this, (byte) 3), ut6.F0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        ws6 ws6Var = this.w;
        if (bundle == null) {
            if (this.W != null && this.a0 != null) {
                m7c.X(ws6Var, j6c.C6, null);
                int i4 = this.I;
                if (i4 == 17) {
                    i3 = 2131745653;
                } else if (i4 == 16) {
                    i3 = 2131745651;
                } else if (i4 == 3) {
                    i3 = 2131745650;
                } else {
                    i3 = 2131745652;
                }
                ws6Var.setText(cm.H2(on6.M0(i3, null), true, cm.M(1.0f), cm.M(1.0f)));
                return;
            }
            return;
        }
        n7 n7Var = this.c;
        n7Var.setText("");
        this.P = bundle;
        this.O = null;
        this.I = bundle.getInt("nextType");
        this.J = bundle.getInt("prevType", 0);
        this.M = bundle.getString("ephone");
        if (this.P.containsKey("beginning")) {
            this.O = this.P.getString("beginning");
        }
        this.K = bundle.getString("phoneFormated");
        this.L = bundle.getString("phoneHash");
        this.N = this.P.getString("phone");
        this.T = bundle.getInt("timeout");
        int i5 = this.J;
        vq6 vq6Var = this.d;
        if (i5 == 17) {
            vq6Var.setVisibility(0);
            vq6Var.setText(cm.H2(on6.M0(2131753740, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else if (i5 == 16) {
            vq6Var.setVisibility(0);
            vq6Var.setText(cm.H2(on6.M0(2131753739, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else if (i5 != 1 && i5 != 2 && i5 != 4 && i5 != 3 && i5 != 15) {
            vq6Var.setVisibility(8);
        } else {
            vq6Var.setVisibility(0);
            vq6Var.setText(cm.H2(on6.M0(2131753741, null), true, cm.M(-1.0f), cm.M(1.0f)));
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        ut6 ut6Var = this.e0;
        ut6Var.w0 = false;
        ws6Var.invalidate();
        if (this.a == 16) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str = "+" + om8.g().f(om8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            if (!z2) {
                i2 = 2131745555;
            } else {
                i2 = 2131745563;
            }
            le9.r(null, null, i2, new Object[]{str}, textView);
        } else {
            if (!z2) {
                i = 2131745559;
            } else {
                i = 2131745567;
            }
            le9.r(null, null, i, new Object[]{str, str2}, textView);
        }
        ut6Var.V1(n7Var);
        n7Var.requestFocus();
        ei9 ei9Var = this.h;
        if (ei9Var.getAnimatedDrawable() != null) {
            ei9Var.getAnimatedDrawable().J(0, false, false);
        }
        cm.g3(new nd6(ei9Var, (byte) 12), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i6 = j6c.s6;
        m7c.X(ws6Var, i6, null);
        int i7 = this.I;
        if (i7 != 2 && i7 != 4 && i7 != 3) {
            ws6Var.setVisibility(8);
        } else if (this.R != null) {
        } else {
            m7c.X(ws6Var, i6, null);
            ws6Var.setTag(2131296388, Integer.valueOf(i6));
            Timer timer = new Timer();
            this.R = timer;
            timer.schedule(new r24(this, (byte) 1), 0L, 1000L);
        }
    }

    public final void n(boolean z) {
        float f;
        this.y = z;
        float f2 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.b.a(f);
        float f3 = (f * 0.1f) + 0.9f;
        float f4 = -5.0f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f).translationY((1.0f - f) * cm.M(-5.0f));
        i83 i83Var = i83.h;
        wz8.u(translationY, i83Var, 290L);
        if (this.x && !this.y) {
            f2 = 1.0f;
        }
        float f5 = (0.1f * f2) + 0.9f;
        ViewPropertyAnimator alpha = this.f.animate().scaleX(f5).scaleY(f5).alpha(f2);
        float f6 = 1.0f - f2;
        if (this.y) {
            f4 = 5.0f;
        }
        alpha.translationY(f6 * cm.M(f4)).setInterpolator(i83Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.O != null) {
            String lowerCase = s(str).toLowerCase();
            String lowerCase2 = this.O.toLowerCase();
            int min = Math.min(lowerCase.length(), lowerCase2.length());
            if (min <= 0) {
                return true;
            }
            return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
        }
        return true;
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        sr6 sr6Var = this.b0;
        cm.r(sr6Var);
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (TextUtils.isEmpty(this.c.getText()) && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.x != z2) {
            this.x = z2;
            float f7 = -5.0f;
            TextView textView = this.s;
            float f8 = 0.9f;
            float f9 = 0.7f;
            TextView textView2 = this.f;
            float f10 = 0.0f;
            float f11 = 1.0f;
            if (z) {
                ViewPropertyAnimator animate = textView.animate();
                if (z2) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f4);
                if (z2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.7f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f5);
                if (z2) {
                    f9 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f9);
                i83 i83Var = i83.h;
                scaleY.setInterpolator(i83Var).setDuration(300L).start();
                ViewPropertyAnimator animate2 = textView2.animate();
                if (this.x && !this.y) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.9f;
                }
                ViewPropertyAnimator scaleX2 = animate2.scaleX(f6);
                if (this.x && !this.y) {
                    f8 = 1.0f;
                }
                ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f8);
                if (!this.x || this.y) {
                    f11 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = scaleY2.alpha(f11);
                if (!this.x || this.y) {
                    if (this.y) {
                        f7 = 5.0f;
                    }
                    f10 = cm.M(f7);
                }
                alpha2.translationY(f10).setInterpolator(i83Var).setDuration(300L).start();
            } else {
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                textView.setAlpha(f);
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.7f;
                }
                textView.setScaleX(f2);
                if (z2) {
                    f9 = 1.0f;
                }
                textView.setScaleY(f9);
                if (this.x && !this.y) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.9f;
                }
                textView2.setScaleX(f3);
                if (this.x && !this.y) {
                    f8 = 1.0f;
                }
                textView2.setScaleY(f8);
                if (!this.x || this.y) {
                    f11 = 0.0f;
                }
                textView2.setAlpha(f11);
                if (!this.x || this.y) {
                    if (this.y) {
                        f7 = 5.0f;
                    }
                    f10 = cm.M(f7);
                }
                textView2.setTranslationY(f10);
            }
        }
        cm.g3(sr6Var, 5000L);
    }

    public final void q() {
        ws6 ws6Var = this.w;
        int i = j6c.s6;
        m7c.X(ws6Var, i, null);
        this.w.setTag(2131296388, Integer.valueOf(i));
        try {
            synchronized (this.S) {
                Timer timer = this.R;
                if (timer != null) {
                    timer.cancel();
                    this.R = null;
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void r(boolean z) {
        boolean z2;
        int i;
        int i2;
        n7 n7Var = this.c;
        if (this.e0.getParentActivity() == null) {
            return;
        }
        try {
            n7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (this.a == 16) {
            z2 = false;
        } else {
            z2 = true;
        }
        TextView textView = this.e;
        if (z) {
            if (!z2) {
                i2 = 2131745560;
            } else {
                i2 = 2131745568;
            }
            textView.setText(on6.M0(i2, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            if (!z2) {
                i = 2131745558;
            } else {
                i = 2131745566;
            }
            textView.setText(on6.M0(i, null));
        }
        if (!this.y && !this.H) {
            cm.D3(this.d0, n7Var, null);
            cm.D3(this.d0, textView, null);
        }
        sr6 sr6Var = this.c0;
        cm.r(sr6Var);
        n(true);
        cm.g3(sr6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        ut6 ut6Var = this.e0;
        this.n.setTextColor(ut6Var.getThemedColor(i));
        this.r.setTextColor(ut6Var.getThemedColor(j6c.x6));
        int themedColor = ut6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(ut6Var.getThemedColor(j6c.f6));
        n7Var.setHintTextColor(ut6Var.getThemedColor(j6c.B6));
        this.b.f();
    }
}
