package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Locale;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;
public final class ns6 extends p5b {
    public Bundle H;
    public boolean I;
    public GoogleSignInAccount J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public int S;
    public final boolean T;
    public final ls6 U;
    public boolean V;
    public final fs6 W;
    public final ks6 a;
    public final fs6 a0;
    public final TextView b;
    public final fs6 b0;
    public final f8b c;
    public boolean c0;
    public final TextView d;
    public final bv6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final cv6 w;
    public final yi9 x;
    public boolean y;

    public ns6(defpackage.bv6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns6.<init>(bv6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.L != 0) {
            cn.r(this.b0);
        }
    }

    @Override
    public String getHeaderName() {
        return uo6.M0(2131743068, null);
    }

    @Override
    public final void h(String str) {
        TLMethod_auth_signIn tLMethod_auth_signIn;
        int i;
        if (!this.I) {
            cn.r(this.a0);
            ks6 ks6Var = this.a;
            ks6Var.e = true;
            cp2[] cp2VarArr = ks6Var.f;
            if (cp2VarArr != null) {
                for (cp2 cp2Var : cp2VarArr) {
                    cp2Var.C(0.0f);
                }
            }
            String code = ks6Var.getCode();
            int length = code.length();
            bv6 bv6Var = this.d0;
            if (length == 0 && this.J == null) {
                if (bv6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    ks6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (cp2 cp2Var2 : ks6Var.f) {
                    cp2Var2.B(1.0f);
                }
                ks6Var.f[0].requestFocus();
                cn.E3(10.0f, ks6Var, new fs6(this, (byte) 1));
                return;
            }
            this.I = true;
            bv6Var.R1(0, true);
            if (bv6Var.J == 3) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = new TLMethod_account_verifyEmail();
                tLMethod_account_verifyEmail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = code;
                tLMethod_account_verifyEmail.verification = tL_emailVerificationCode;
                tLMethod_auth_signIn = tLMethod_account_verifyEmail;
            } else if (this.R) {
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail2 = new TLMethod_account_verifyEmail();
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.P;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.Q;
                tLMethod_account_verifyEmail2.purpose = tL_emailVerifyPurposeLoginSetup;
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode2.code = code;
                tLMethod_account_verifyEmail2.verification = tL_emailVerificationCode2;
                tLMethod_auth_signIn = tLMethod_account_verifyEmail2;
            } else {
                TLMethod_auth_signIn tLMethod_auth_signIn2 = new TLMethod_auth_signIn();
                tLMethod_auth_signIn2.phone_number = this.P;
                tLMethod_auth_signIn2.phone_code_hash = this.Q;
                if (this.J != null) {
                    TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                    tL_emailVerificationGoogle.token = this.J.b;
                    tLMethod_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                    tLMethod_auth_signIn = tLMethod_auth_signIn2;
                } else {
                    TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                    tL_emailVerificationCode3.code = code;
                    tLMethod_auth_signIn2.email_verification = tL_emailVerificationCode3;
                    tLMethod_auth_signIn = tLMethod_auth_signIn2;
                }
            }
            ks6Var.e = true;
            cp2[] cp2VarArr2 = ks6Var.f;
            if (cp2VarArr2 != null) {
                for (cp2 cp2Var3 : cp2VarArr2) {
                    cp2Var3.C(0.0f);
                }
            }
            i = ((e) bv6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_signIn, new cs6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            cn.h3(new fs6(this, (byte) 8), bv6.G0);
        }
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.H = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.H;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        cp2[] cp2VarArr;
        if (bundle != null) {
            this.H = bundle;
            this.P = bundle.getString("phoneFormated");
            this.Q = this.H.getString("phoneHash");
            this.M = this.H.getString("phone");
            this.N = this.H.getString("ephone");
            this.R = this.H.getBoolean("setup");
            this.S = this.H.getInt("length");
            this.O = this.H.getString("email");
            this.K = this.H.getInt("resetAvailablePeriod");
            this.L = this.H.getInt("resetPendingDate");
            bv6 bv6Var = this.d0;
            byte b = bv6Var.J;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            f8b f8bVar = this.c;
            if (b == 3) {
                f8bVar.setText(uo6.a0(null, null, 2131752065, this.O));
                cn.X3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                f8bVar.setText(uo6.a0(null, null, 2131743067, this.O));
                cn.X3(frameLayout, false, 1.0f, true, false);
            } else {
                cn.X3(frameLayout, true, 1.0f, true, false);
                if (this.L == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.n.setVisibility(i);
                if (this.L != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                this.r.setVisibility(i2);
                if (this.L != 0) {
                    q();
                }
            }
            int i4 = this.S;
            ks6 ks6Var = this.a;
            ks6Var.b(i4, 1);
            for (cp2 cp2Var : ks6Var.f) {
                cp2Var.setShowSoftInputOnFocusCompat(cn.E1());
                cp2Var.addTextChangedListener(new ms6(this, (byte) 0));
                cp2Var.setOnFocusChangeListener(new pv0(this, (byte) 6));
            }
            ks6Var.setText("");
            if (!this.R && bv6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i5 = lastIndexOf + 1;
                    obj.c = i5;
                    spannableStringBuilder.setSpan(new w5c(obj, 0), indexOf, i5, 0);
                }
                f8bVar.setText(cn.n0(uo6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            bv6Var.d2(ks6Var.f[0]);
            ks6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                cn.h3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                cn.h3(this.b0, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.J != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ks6 ks6Var = this.a;
            cp2[] cp2VarArr = ks6Var.f;
            if (i < cp2VarArr.length) {
                ks6Var.postDelayed(new l53(this, i, (byte) 20), i * 75);
                i++;
            } else {
                ks6Var.postDelayed(new mc6(this, runnable, (byte) 26), (cp2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    public final void o() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.M);
        bundle.putString("ephone", this.N);
        bundle.putString("phoneFormated", this.P);
        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = new TLMethod_auth_resetLoginEmail();
        tLMethod_auth_resetLoginEmail.phone_number = this.P;
        tLMethod_auth_resetLoginEmail.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(tLMethod_auth_resetLoginEmail, new ds6(this, bundle, tLMethod_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        cn.V3(this.f, z);
        if (!z && this.d0.J != 3 && !this.T) {
            z2 = true;
        } else {
            z2 = false;
        }
        cn.V3(this.h, z2);
        cv6 cv6Var = this.w;
        if (cv6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            cv6Var.setLayoutParams(eff.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            cv6Var.requestLayout();
        }
    }

    public final void q() {
        String str;
        String a0;
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() / 1000));
        int i = this.L;
        ac acVar = this.r;
        if (i > 0 && currentTimeMillis > 0) {
            int i2 = currentTimeMillis / 86400;
            int i3 = currentTimeMillis % 86400;
            int i4 = i3 / 3600;
            int i5 = i3 % 3600;
            int i6 = i5 / 60;
            int i7 = i5 % 60;
            if (i4 >= 16) {
                i2++;
            }
            if (i2 != 0) {
                a0 = uo6.a0(null, null, 2131748373, uo6.G(i2, "Days", new Object[0]));
            } else {
                if (i4 == 0) {
                    str = "";
                } else {
                    str = String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4));
                }
                StringBuilder sb = new StringBuilder(str);
                Locale locale = Locale.ROOT;
                sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
                sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
                a0 = uo6.a0(null, null, 2131748373, sb.toString());
            }
            String a02 = uo6.a0(null, null, 2131748372, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new dx4(d7c.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            acVar.setText(valueOf);
            cn.h3(this.b0, 1000L);
            return;
        }
        acVar.setVisibility(0);
        acVar.setText(uo6.M0(2131748370, null));
        cn.h3(new fs6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(d7c.v0(null, d7c.A6, false));
        int i = d7c.x6;
        this.c.setTextColor(d7c.v0(null, i, false));
        int i2 = d7c.k6;
        this.d.setTextColor(d7c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(d7c.v0(null, i2, false));
        this.n.setTextColor(d7c.v0(null, i2, false));
        this.r.setTextColor(d7c.v0(null, i, false));
        this.s.setTextColor(d7c.v0(null, d7c.k7, false));
        this.a.invalidate();
    }
}
