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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class fr6 extends r4b {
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
    public final er6 U;
    public boolean V;
    public final zq6 W;
    public final dr6 a;
    public final zq6 a0;
    public final TextView b;
    public final zq6 b0;
    public final h7b c;
    public boolean c0;
    public final TextView d;
    public final ut6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final vt6 w;
    public final ei9 x;
    public boolean y;

    public fr6(defpackage.ut6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr6.<init>(ut6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.L != 0) {
            cm.r(this.b0);
        }
    }

    @Override
    public String getHeaderName() {
        return on6.M0(2131743141, null);
    }

    @Override
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (!this.I) {
            cm.r(this.a0);
            dr6 dr6Var = this.a;
            dr6Var.e = true;
            co2[] co2VarArr = dr6Var.f;
            if (co2VarArr != null) {
                for (co2 co2Var : co2VarArr) {
                    co2Var.C(0.0f);
                }
            }
            String code = dr6Var.getCode();
            int length = code.length();
            ut6 ut6Var = this.d0;
            if (length == 0 && this.J == null) {
                if (ut6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    dr6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (co2 co2Var2 : dr6Var.f) {
                    co2Var2.B(1.0f);
                }
                dr6Var.f[0].requestFocus();
                cm.D3(10.0f, dr6Var, new zq6(this, (byte) 1));
                return;
            }
            this.I = true;
            ut6Var.J1(0, true);
            if (ut6Var.J == 3) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = code;
                verifyemail.verification = tL_emailVerificationCode;
                tL_auth_signIn = verifyemail;
            } else if (this.R) {
                TL_account.verifyEmail verifyemail2 = new TL_account.verifyEmail();
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.P;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.Q;
                verifyemail2.purpose = tL_emailVerifyPurposeLoginSetup;
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode2.code = code;
                verifyemail2.verification = tL_emailVerificationCode2;
                tL_auth_signIn = verifyemail2;
            } else {
                TLRPC.TL_auth_signIn tL_auth_signIn2 = new TLRPC.TL_auth_signIn();
                tL_auth_signIn2.phone_number = this.P;
                tL_auth_signIn2.phone_code_hash = this.Q;
                if (this.J != null) {
                    TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                    tL_emailVerificationGoogle.token = this.J.b;
                    tL_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                } else {
                    TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                    tL_emailVerificationCode3.code = code;
                    tL_auth_signIn2.email_verification = tL_emailVerificationCode3;
                }
                tL_auth_signIn2.flags |= 2;
                tL_auth_signIn = tL_auth_signIn2;
            }
            dr6Var.e = true;
            co2[] co2VarArr2 = dr6Var.f;
            if (co2VarArr2 != null) {
                for (co2 co2Var3 : co2VarArr2) {
                    co2Var3.C(0.0f);
                }
            }
            i = ((e) ut6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new wq6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            cm.g3(new zq6(this, (byte) 8), ut6.F0);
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
        co2[] co2VarArr;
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
            ut6 ut6Var = this.d0;
            byte b = ut6Var.J;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            h7b h7bVar = this.c;
            if (b == 3) {
                h7bVar.setText(on6.a0(null, null, 2131752101, this.O));
                cm.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                h7bVar.setText(on6.a0(null, null, 2131743140, this.O));
                cm.W3(frameLayout, false, 1.0f, true, false);
            } else {
                cm.W3(frameLayout, true, 1.0f, true, false);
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
            dr6 dr6Var = this.a;
            dr6Var.b(i4, 1);
            for (co2 co2Var : dr6Var.f) {
                co2Var.setShowSoftInputOnFocusCompat(cm.D1());
                co2Var.addTextChangedListener(new d7(this, (byte) 29));
                co2Var.setOnFocusChangeListener(new qu0(this, (byte) 6));
            }
            dr6Var.setText("");
            if (!this.R && ut6Var.J != 3) {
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
                    spannableStringBuilder.setSpan(new b5c(obj, 0), indexOf, i5, 0);
                }
                h7bVar.setText(cm.n0(on6.M0(2131752103, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            ut6Var.V1(dr6Var.f[0]);
            dr6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                cm.g3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                cm.g3(this.b0, 1000L);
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
            dr6 dr6Var = this.a;
            co2[] co2VarArr = dr6Var.f;
            if (i < co2VarArr.length) {
                dr6Var.postDelayed(new k43(this, i, (byte) 21), i * 75);
                i++;
            } else {
                dr6Var.postDelayed(new xb6(this, runnable, (byte) 24), (co2VarArr.length * 75) + 400);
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
        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
        tL_auth_resetLoginEmail.phone_number = this.P;
        tL_auth_resetLoginEmail.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new xq6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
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
        cm.U3(this.f, z);
        if (!z && this.d0.J != 3 && !this.T) {
            z2 = true;
        } else {
            z2 = false;
        }
        cm.U3(this.h, z2);
        vt6 vt6Var = this.w;
        if (vt6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            vt6Var.setLayoutParams(zdf.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            vt6Var.requestLayout();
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
                a0 = on6.a0(null, null, 2131748416, on6.G(i2, "Days", new Object[0]));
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
                a0 = on6.a0(null, null, 2131748416, sb.toString());
            }
            String a02 = on6.a0(null, null, 2131748415, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new bw4(j6c.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            acVar.setText(valueOf);
            cm.g3(this.b0, 1000L);
            return;
        }
        acVar.setVisibility(0);
        acVar.setText(on6.M0(2131748413, null));
        cm.g3(new zq6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(j6c.v0(null, j6c.A6, false));
        int i = j6c.x6;
        this.c.setTextColor(j6c.v0(null, i, false));
        int i2 = j6c.k6;
        this.d.setTextColor(j6c.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(j6c.v0(null, i2, false));
        this.n.setTextColor(j6c.v0(null, i2, false));
        this.r.setTextColor(j6c.v0(null, i, false));
        this.s.setTextColor(j6c.v0(null, j6c.k7, false));
        this.a.invalidate();
    }
}
