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
public final class dh6 extends ypa {
    public Bundle E;
    public boolean F;
    public GoogleSignInAccount G;
    public int H;
    public int I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public boolean O;
    public int P;
    public final boolean Q;
    public final ch6 R;
    public boolean S;
    public final xg6 T;
    public final xg6 U;
    public final xg6 V;
    public boolean W;
    public final bh6 a;
    public final rj6 a0;
    public final TextView b;
    public final osa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final xb n;
    public final xb r;
    public final TextView s;
    public final sj6 w;
    public final t49 x;
    public boolean y;

    public dh6(defpackage.rj6 r30, android.content.Context r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh6.<init>(rj6, android.content.Context, boolean):void");
    }

    @Override
    public final void g() {
        if (this.I != 0) {
            hm.r(this.V);
        }
    }

    @Override
    public String getHeaderName() {
        return nd6.M0(2131743242, null);
    }

    @Override
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (!this.F) {
            hm.r(this.U);
            bh6 bh6Var = this.a;
            bh6Var.e = true;
            vl2[] vl2VarArr = bh6Var.f;
            if (vl2VarArr != null) {
                for (vl2 vl2Var : vl2VarArr) {
                    vl2Var.B(0.0f);
                }
            }
            String code = bh6Var.getCode();
            int length = code.length();
            rj6 rj6Var = this.a0;
            if (length == 0 && this.G == null) {
                if (rj6Var.getParentActivity() == null) {
                    return;
                }
                try {
                    bh6Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                for (vl2 vl2Var2 : bh6Var.f) {
                    vl2Var2.A(1.0f);
                }
                bh6Var.f[0].requestFocus();
                hm.A3(10.0f, bh6Var, new xg6(this, (byte) 1));
                return;
            }
            this.F = true;
            rj6Var.B1(0, true);
            if (rj6Var.G == 3) {
                TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
                verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode.code = code;
                verifyemail.verification = tL_emailVerificationCode;
                tL_auth_signIn = verifyemail;
            } else if (this.O) {
                TL_account.verifyEmail verifyemail2 = new TL_account.verifyEmail();
                TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
                tL_emailVerifyPurposeLoginSetup.phone_number = this.M;
                tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.N;
                verifyemail2.purpose = tL_emailVerifyPurposeLoginSetup;
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode2.code = code;
                verifyemail2.verification = tL_emailVerificationCode2;
                tL_auth_signIn = verifyemail2;
            } else {
                TLRPC.TL_auth_signIn tL_auth_signIn2 = new TLRPC.TL_auth_signIn();
                tL_auth_signIn2.phone_number = this.M;
                tL_auth_signIn2.phone_code_hash = this.N;
                if (this.G != null) {
                    TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                    tL_emailVerificationGoogle.token = this.G.b;
                    tL_auth_signIn2.email_verification = tL_emailVerificationGoogle;
                } else {
                    TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                    tL_emailVerificationCode3.code = code;
                    tL_auth_signIn2.email_verification = tL_emailVerificationCode3;
                }
                tL_auth_signIn2.flags |= 2;
                tL_auth_signIn = tL_auth_signIn2;
            }
            bh6Var.e = true;
            vl2[] vl2VarArr2 = bh6Var.f;
            if (vl2VarArr2 != null) {
                for (vl2 vl2Var3 : vl2VarArr2) {
                    vl2Var3.B(0.0f);
                }
            }
            i = ((e) rj6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new ug6(this, code, (byte) 0), 10);
        }
    }

    @Override
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            hm.d3(new xg6(this, (byte) 8), rj6.A0);
        }
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.E = bundle2;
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
        Bundle bundle2 = this.E;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        vl2[] vl2VarArr;
        if (bundle != null) {
            this.E = bundle;
            this.M = bundle.getString("phoneFormated");
            this.N = this.E.getString("phoneHash");
            this.J = this.E.getString("phone");
            this.K = this.E.getString("ephone");
            this.O = this.E.getBoolean("setup");
            this.P = this.E.getInt("length");
            this.L = this.E.getString("email");
            this.H = this.E.getInt("resetAvailablePeriod");
            this.I = this.E.getInt("resetPendingDate");
            rj6 rj6Var = this.a0;
            byte b = rj6Var.G;
            int i3 = 8;
            FrameLayout frameLayout = this.h;
            osa osaVar = this.c;
            if (b == 3) {
                osaVar.setText(nd6.a0(null, null, 2131752075, this.L));
                hm.T3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                osaVar.setText(nd6.a0(null, null, 2131743241, this.L));
                hm.T3(frameLayout, false, 1.0f, true, false);
            } else {
                hm.T3(frameLayout, true, 1.0f, true, false);
                if (this.I == 0) {
                    i = 0;
                } else {
                    i = 8;
                }
                this.n.setVisibility(i);
                if (this.I != 0) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                this.r.setVisibility(i2);
                if (this.I != 0) {
                    q();
                }
            }
            int i4 = this.P;
            bh6 bh6Var = this.a;
            bh6Var.b(i4, 1);
            for (vl2 vl2Var : bh6Var.f) {
                vl2Var.setShowSoftInputOnFocusCompat(hm.A1());
                vl2Var.addTextChangedListener(new b7(this, (byte) 28));
                vl2Var.setOnFocusChangeListener(new ut0(this, (byte) 6));
            }
            bh6Var.setText("");
            if (!this.O && rj6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i5 = lastIndexOf + 1;
                    obj.c = i5;
                    spannableStringBuilder.setSpan(new tpb(obj, 0), indexOf, i5, 0);
                }
                osaVar.setText(hm.m0(nd6.M0(2131752077, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i3 = 0;
            }
            this.w.setVisibility(i3);
            this.d.setVisibility(i3);
            rj6Var.M1(bh6Var.f[0]);
            bh6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                hm.d3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                hm.d3(this.V, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.G != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            bh6 bh6Var = this.a;
            vl2[] vl2VarArr = bh6Var.f;
            if (i < vl2VarArr.length) {
                bh6Var.postDelayed(new om3(this, i, (byte) 19), i * 75);
                i++;
            } else {
                bh6Var.postDelayed(new x56(this, runnable, (byte) 13), (vl2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    public final void o() {
        if (this.W) {
            return;
        }
        this.W = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.J);
        bundle.putString("ephone", this.K);
        bundle.putString("phoneFormated", this.M);
        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
        tL_auth_resetLoginEmail.phone_number = this.M;
        tL_auth_resetLoginEmail.phone_code_hash = this.N;
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new vg6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        boolean z2;
        float f;
        hm.R3(this.f, z);
        if (!z && this.a0.G != 3 && !this.Q) {
            z2 = true;
        } else {
            z2 = false;
        }
        hm.R3(this.h, z2);
        sj6 sj6Var = this.w;
        if (sj6Var.getVisibility() != 8) {
            if (z) {
                f = 8.0f;
            } else {
                f = 16.0f;
            }
            sj6Var.setLayoutParams(dve.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, f));
            sj6Var.requestLayout();
        }
    }

    public final void q() {
        String str;
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        xb xbVar = this.r;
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
                a0 = nd6.a0(null, null, 2131748456, nd6.G(i2, "Days", new Object[0]));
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
                a0 = nd6.a0(null, null, 2131748456, sb.toString());
            }
            String a02 = nd6.a0(null, null, 2131748455, a0);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
            int indexOf = a02.indexOf(42);
            int lastIndexOf = a02.lastIndexOf(42);
            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
                valueOf.setSpan(new kp4(brb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
            }
            xbVar.setText(valueOf);
            hm.d3(this.V, 1000L);
            return;
        }
        xbVar.setVisibility(0);
        xbVar.setText(nd6.M0(2131748453, null));
        hm.d3(new xg6(this, (byte) 0), 1000L);
    }

    @Override
    public final void updateColors() {
        this.b.setTextColor(brb.w0(null, brb.G6, false));
        int i = brb.D6;
        this.c.setTextColor(brb.w0(null, i, false));
        int i2 = brb.q6;
        this.d.setTextColor(brb.w0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(brb.w0(null, i2, false));
        this.n.setTextColor(brb.w0(null, i2, false));
        this.r.setTextColor(brb.w0(null, i, false));
        this.s.setTextColor(brb.w0(null, brb.q7, false));
        this.a.invalidate();
    }
}
