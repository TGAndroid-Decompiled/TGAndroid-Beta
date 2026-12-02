package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.TwoStepVerificationActivity;
public class pdc extends e {
    public y81 E;
    public c7 F;
    public boolean G;
    public int H;
    public boolean I;
    public AnimatorSet J;
    public final ArrayList K;
    public AnimatorSet L;
    public RadialProgressView M;
    public boolean N;
    public boolean O;
    public final byte P;
    public String Q;
    public String R;
    public String S;
    public boolean T;
    public boolean U;
    public TL_account.Password V;
    public byte[] W;
    public long X;
    public byte[] Y;
    public boolean Z;
    public o79 a;
    public boolean a0;
    public TextView b;
    public String b0;
    public TextView c;
    public ys9 c0;
    public lva d;
    public rs4 d0;
    public TextView e;
    public u8c e0;
    public TextView f;
    public j73 f0;
    public l79[] g0;
    public TextView h;
    public fdc h0;
    public final Runnable i0;
    public final Runnable j0;
    public u96 k0;
    public EditTextBoldCursor n;
    public EditTextBoldCursor r;
    public iz7 s;
    public iz7 w;
    public dj6 x;
    public odc y;

    public pdc(int i, int i2, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new fdc(this, (byte) 0);
        this.j0 = new fdc(this, (byte) 1);
        this.currentAccount = i;
        this.P = i2;
        this.V = password;
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.V == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new hdc(this, (byte) 0), 10);
            }
        }
    }

    public final void A0(TLObject tLObject, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP;
        if (tLObject instanceof TL_account.updatePasswordSettings) {
            TL_account.updatePasswordSettings updatepasswordsettings = (TL_account.updatePasswordSettings) tLObject;
            if (updatepasswordsettings.password == null) {
                TL_account.Password password = this.V;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    tL_inputCheckPasswordSRP = ox9.d(this.W, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                updatepasswordsettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] h1 = ol.h1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.V.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = h1;
                bArr = ox9.c(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = h1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        wh2 wh2Var = new wh2(this, z, bArr, str, passwordinputsettings, (byte) 5);
        if (!z) {
            if (str != null && (bArr3 = this.Y) != null && bArr3.length == 32) {
                TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = this.V.new_secure_algo;
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                    TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                    byte[] m = Utilities.m(bArr2, tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                    byte[] bArr4 = new byte[32];
                    System.arraycopy(m, 0, bArr4, 0, 32);
                    byte[] bArr5 = new byte[16];
                    System.arraycopy(m, 32, bArr5, 0, 16);
                    byte[] bArr6 = new byte[32];
                    System.arraycopy(this.Y, 0, bArr6, 0, 32);
                    Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                    TLRPC.TL_secureSecretSettings tL_secureSecretSettings = new TLRPC.TL_secureSecretSettings();
                    passwordinputsettings.new_secure_settings = tL_secureSecretSettings;
                    tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                    tL_secureSecretSettings.secure_secret = bArr6;
                    tL_secureSecretSettings.secure_secret_id = this.X;
                    passwordinputsettings.flags |= 4;
                }
            }
            TLRPC.PasswordKdfAlgo passwordKdfAlgo3 = this.V.new_algo;
            if (passwordKdfAlgo3 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                if (str != null) {
                    byte[] b = ox9.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        wh2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, wh2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            wh2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, wh2Var, 10);
    }

    public final void B0() {
        this.d0.f(false, true);
    }

    public final void C0() {
        if (getParentActivity() != null && !getParentActivity().isFinishing()) {
            this.d0.f(true, true);
        }
    }

    public final void D0() {
        em2[] em2VarArr;
        for (em2 em2Var : this.x.f) {
            em2Var.setText("");
            em2Var.B(1.0f);
        }
        this.x.f[0].requestFocus();
        ol.B3(8.0f, this.x, new fdc(this, (byte) 6));
    }

    public final void E0(iz7 iz7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            editTextBoldCursor.setText("");
        }
        ol.B3(5.0f, iz7Var, null);
    }

    public final void F0() {
        TL_account.Password password = this.V;
        if (!password.has_recovery) {
            pdc pdcVar = new pdc(this.currentAccount, 3, password);
            pdcVar.I = this.I;
            pdcVar.I0(this.W, this.X, this.Y, this.a0);
            pdcVar.Q = this.Q;
            pdcVar.R = this.R;
            ArrayList arrayList = this.K;
            ArrayList arrayList2 = pdcVar.K;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            pdcVar.Z = this.Z;
            pdcVar.H = this.H;
            presentFragment(pdcVar);
            return;
        }
        this.S = "";
        J0(false);
    }

    public final void H0() {
        if (getParentActivity() != null) {
            int i = 2;
            switch (this.P) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        E0(this.s, this.n, false);
                        return;
                    } else if (!this.n.getText().toString().equals(this.Q) && this.P == 1) {
                        ol.B3(5.0f, this.s, null);
                        try {
                            this.s.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), pf6.M0(2131747160, null), 0).show();
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.P == 0) {
                            i = 1;
                        }
                        pdc pdcVar = new pdc(i2, i, this.V);
                        pdcVar.I = this.I;
                        pdcVar.Q = this.n.getText().toString();
                        pdcVar.I0(this.W, this.X, this.Y, this.a0);
                        pdcVar.b0 = this.b0;
                        pdcVar.K.addAll(this.K);
                        pdcVar.K.add(this);
                        pdcVar.Z = this.Z;
                        pdcVar.H = this.H;
                        presentFragment(pdcVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.R = obj;
                    if (obj.equalsIgnoreCase(this.Q)) {
                        try {
                            Toast.makeText(getParentActivity(), pf6.M0(2131747162, null), 0).show();
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                        }
                        E0(this.s, this.n, false);
                        return;
                    }
                    F0();
                    return;
                case 3:
                    if (!this.a0 && this.h.getAlpha() < 1.0f) {
                        this.h.animate().cancel();
                        this.h.animate().alpha(1.0f).start();
                    }
                    String obj2 = this.n.getText().toString();
                    this.S = obj2;
                    if (obj2 != null && obj2.length() >= 3) {
                        int lastIndexOf = obj2.lastIndexOf(46);
                        int lastIndexOf2 = obj2.lastIndexOf(64);
                        if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                            J0(false);
                            return;
                        }
                    }
                    E0(this.s, this.n, false);
                    return;
                case 4:
                    String code = this.x.getCode();
                    TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
                    tL_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new zxa(this, code, (byte) 19), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.x.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new hdc(this, (byte) 2), 10);
                    C0();
                    return;
                case 6:
                    TL_account.Password password = this.V;
                    if (password == null) {
                        C0();
                        this.O = true;
                        return;
                    }
                    pdc pdcVar2 = new pdc(this.currentAccount, 0, password);
                    pdcVar2.I = this.I;
                    pdcVar2.Z = this.Z;
                    pdcVar2.H = this.H;
                    presentFragment(pdcVar2, true);
                    return;
                case 7:
                    if (this.Z) {
                        finishFragment();
                        return;
                    } else if (this.I) {
                        Bundle l = wt2.l("afterSignup", true);
                        fn6 fn6Var = new fn6();
                        fn6Var.t0(l);
                        presentFragment(fn6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.A0(this.V, this.W, this.X, this.Y);
                        twoStepVerificationActivity.Y = this.H;
                        presentFragment(twoStepVerificationActivity, true);
                        u96 u96Var = this.k0;
                        if (u96Var != null) {
                            ol.d3(u96Var);
                            this.k0 = null;
                            return;
                        }
                        return;
                    }
                case 8:
                    if (this.V == null) {
                        C0();
                        this.O = true;
                        return;
                    }
                    String obj3 = this.n.getText().toString();
                    if (obj3.length() == 0) {
                        E0(this.s, this.n, false);
                        return;
                    }
                    byte[] h1 = ol.h1(obj3);
                    C0();
                    Utilities.e.c(new idc(this, h1, (byte) 0));
                    return;
                case 9:
                    finishFragment();
                    return;
                default:
                    return;
            }
        }
    }

    public final void I0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.W = bArr;
        this.Y = bArr2;
        this.X = j;
        this.a0 = z;
    }

    public final void J0(boolean z) {
        TL_account.Password password;
        TL_account.updatePasswordSettings updatepasswordsettings;
        if (z && this.U && this.V.has_password) {
            C0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new hdc(this, (byte) 3));
            return;
        }
        String str = this.Q;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            ygc.h(this.currentAccount).t();
            this.Y = null;
            if (this.U) {
                passwordinputsettings.flags = 2;
                passwordinputsettings.email = "";
            } else {
                passwordinputsettings.flags = 3;
                passwordinputsettings.hint = "";
                passwordinputsettings.new_password_hash = new byte[0];
                passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
                passwordinputsettings.email = "";
            }
        } else {
            String str3 = this.R;
            if (str3 == null && (password = this.V) != null) {
                str3 = password.hint;
                this.R = str3;
            }
            if (str3 == null) {
                this.R = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                passwordinputsettings.flags |= 1;
                passwordinputsettings.hint = str2;
                passwordinputsettings.new_algo = this.V.new_algo;
            }
            if (this.S.length() > 0) {
                passwordinputsettings.flags |= 2;
                passwordinputsettings.email = this.S.trim();
            }
        }
        if (this.b0 != null) {
            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
            tL_auth_recoverPassword.code = this.b0;
            tL_auth_recoverPassword.new_settings = passwordinputsettings;
            tL_auth_recoverPassword.flags |= 1;
            updatepasswordsettings = tL_auth_recoverPassword;
        } else {
            TL_account.updatePasswordSettings updatepasswordsettings2 = new TL_account.updatePasswordSettings();
            byte[] bArr = this.W;
            if (bArr == null || bArr.length == 0 || (z && this.U)) {
                updatepasswordsettings2.password = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            updatepasswordsettings2.new_settings = passwordinputsettings;
            updatepasswordsettings = updatepasswordsettings2;
        }
        TL_account.updatePasswordSettings updatepasswordsettings3 = updatepasswordsettings;
        C0();
        Utilities.e.c(new ze7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void K0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdc.K0(boolean):void");
    }

    public final void L0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = str2;
        showDialog(pdVar);
    }

    public final void M0(boolean z) {
        boolean z2;
        Integer num;
        if (this.b.getTag() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        AnimatorSet animatorSet = this.J;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        TextView textView = this.b;
        if (z) {
            num = 1;
        } else {
            num = null;
        }
        textView.setTag(num);
        this.J = new AnimatorSet();
        if (z) {
            this.b.setVisibility(0);
            AnimatorSet animatorSet2 = this.J;
            TextView textView2 = this.e;
            Property property = View.SCALE_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView2, property, 0.9f);
            TextView textView3 = this.e;
            Property property2 = View.SCALE_Y;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView3, property2, 0.9f);
            TextView textView4 = this.e;
            Property property3 = View.ALPHA;
            animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView4, property3, 0.0f), ObjectAnimator.ofFloat(this.b, property, 1.0f), ObjectAnimator.ofFloat(this.b, property2, 1.0f), ObjectAnimator.ofFloat(this.b, property3, 1.0f));
        } else {
            this.e.setVisibility(0);
            AnimatorSet animatorSet3 = this.J;
            TextView textView5 = this.b;
            Property property4 = View.SCALE_X;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView5, property4, 0.9f);
            TextView textView6 = this.b;
            Property property5 = View.SCALE_Y;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(textView6, property5, 0.9f);
            TextView textView7 = this.b;
            Property property6 = View.ALPHA;
            animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(textView7, property6, 0.0f), ObjectAnimator.ofFloat(this.e, property4, 1.0f), ObjectAnimator.ofFloat(this.e, property5, 1.0f), ObjectAnimator.ofFloat(this.e, property6, 1.0f));
        }
        this.J.addListener(new t6a((byte) 12, this, z));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void N0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(2131742492, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.G(this.H, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(pf6.M0(2131743574, null), null);
        alertDialog$Builder.g(pf6.M0(2131750546, null), new gdc(this, (byte) 0));
        vub.X((TextView) alertDialog$Builder.o().c(-2), xtb.q7, null);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        byte b;
        ?? r12;
        ?? r10;
        this.actionBar.setBackgroundDrawable(null);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        a aVar = this.actionBar;
        int i4 = xtb.G6;
        vub.l(aVar, 5, i4, null);
        vub.l(this.actionBar, 1, i4, null);
        vub.l(this.actionBar, 3, xtb.u8, null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new mdc(this));
        byte b2 = this.P;
        if (b2 == 5) {
            this.actionBar.w().a(0, 2131231250).g(1, pf6.M0(2131754943, null));
        }
        rs4 rs4Var = new rs4(this.resourceProvider, context, false);
        this.d0 = rs4Var;
        this.c0 = new ys9(rs4Var);
        this.d0.setOnClickListener(new View.OnClickListener(this) {
            public final pdc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                pdc pdcVar = this.b;
                switch (b3) {
                    case 0:
                        pdcVar.H0();
                        return;
                    case 1:
                        byte b4 = pdcVar.P;
                        pdcVar.N = true;
                        TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = pdcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(-1);
                                l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var = pdcVar.g0[3];
                                if (animatedDrawable != l79Var) {
                                    pdcVar.a.setAnimation(l79Var);
                                    pdcVar.g0[3].I(18, false, false);
                                }
                                pdcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(18);
                                l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var2 = pdcVar.g0[3];
                                if (animatedDrawable2 != l79Var2) {
                                    pdcVar.a.setAnimation(l79Var2);
                                }
                                pdcVar.g0[3].O(false, 0.0f);
                                pdcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = pdcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        pdcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                        String M0 = pf6.M0(2131745807, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131745788, null);
                        pdcVar.showDialog(pdVar);
                        return;
                    case 3:
                        pdcVar.n0();
                        return;
                    case 4:
                        if (pdcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = pdcVar.P;
                            if (b5 == 0) {
                                pdcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = pdcVar.b0;
                                pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                String M02 = pf6.M0(2131742359, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.U = M02;
                                pdVar2.S = pf6.M0(2131742360, null);
                                alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                pdcVar.showDialog(pdVar2);
                                TextView textView = (TextView) pdVar2.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                pdcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (pdcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = pdcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = pdcVar.H;
                            pdcVar.presentFragment(twoStepVerificationActivity, true);
                            u96 u96Var = pdcVar.k0;
                            if (u96Var != null) {
                                ol.d3(u96Var);
                                pdcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        pdcVar.H0();
                        return;
                }
            }
        });
        u8c u8cVar = new u8c(context);
        this.e0 = u8cVar;
        u8cVar.setTransformType(1);
        this.e0.setProgress(0.0f);
        this.e0.setColor(xtb.w0(null, xtb.O9, false));
        this.e0.setDrawBackground(false);
        this.d0.setContentDescription(pf6.M0(2131747968, null));
        this.d0.addView(this.e0, tye.e(56, 56, 17));
        this.d0.a(this.e0);
        TextView textView = new TextView(context);
        this.h = textView;
        vub.X(textView, xtb.o6, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(19);
        this.h.setVisibility(8);
        ys9.b(this.h);
        this.h.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final pdc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                pdc pdcVar = this.b;
                switch (b3) {
                    case 0:
                        pdcVar.H0();
                        return;
                    case 1:
                        byte b4 = pdcVar.P;
                        pdcVar.N = true;
                        TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = pdcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(-1);
                                l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var = pdcVar.g0[3];
                                if (animatedDrawable != l79Var) {
                                    pdcVar.a.setAnimation(l79Var);
                                    pdcVar.g0[3].I(18, false, false);
                                }
                                pdcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(18);
                                l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var2 = pdcVar.g0[3];
                                if (animatedDrawable2 != l79Var2) {
                                    pdcVar.a.setAnimation(l79Var2);
                                }
                                pdcVar.g0[3].O(false, 0.0f);
                                pdcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = pdcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        pdcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                        String M0 = pf6.M0(2131745807, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131745788, null);
                        pdcVar.showDialog(pdVar);
                        return;
                    case 3:
                        pdcVar.n0();
                        return;
                    case 4:
                        if (pdcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = pdcVar.P;
                            if (b5 == 0) {
                                pdcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = pdcVar.b0;
                                pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                String M02 = pf6.M0(2131742359, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.U = M02;
                                pdVar2.S = pf6.M0(2131742360, null);
                                alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                pdcVar.showDialog(pdVar2);
                                TextView textView2 = (TextView) pdVar2.c(-1);
                                if (textView2 != null) {
                                    vub.X(textView2, xtb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                pdcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (pdcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = pdcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = pdcVar.H;
                            pdcVar.presentFragment(twoStepVerificationActivity, true);
                            u96 u96Var = pdcVar.k0;
                            if (u96Var != null) {
                                ol.d3(u96Var);
                                pdcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        pdcVar.H0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (b2 == 2 && ol.N1()) {
            this.a.setVisibility(8);
        } else if (b2 != 6 && b2 != 9 && b2 != 7) {
            o79 o79Var = this.a;
            Point point = ol.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            o79Var.setVisibility(i);
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vub.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.c.setTextSize(1, 24.0f);
        lva lvaVar = new lva(context);
        this.d = lvaVar;
        int i5 = xtb.D6;
        vub.X(lvaVar, i5, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(ol.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        TextView textView3 = new TextView(context);
        this.e = textView3;
        vub.X(textView3, i5, null);
        this.e.setGravity(1);
        this.e.setTextSize(1, 14.0f);
        this.e.setLineSpacing(ol.M(2.0f), 1.0f);
        this.e.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.e.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final pdc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                pdc pdcVar = this.b;
                switch (b3) {
                    case 0:
                        pdcVar.H0();
                        return;
                    case 1:
                        byte b4 = pdcVar.P;
                        pdcVar.N = true;
                        TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = pdcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(-1);
                                l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var = pdcVar.g0[3];
                                if (animatedDrawable != l79Var) {
                                    pdcVar.a.setAnimation(l79Var);
                                    pdcVar.g0[3].I(18, false, false);
                                }
                                pdcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(18);
                                l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var2 = pdcVar.g0[3];
                                if (animatedDrawable2 != l79Var2) {
                                    pdcVar.a.setAnimation(l79Var2);
                                }
                                pdcVar.g0[3].O(false, 0.0f);
                                pdcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = pdcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        pdcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                        String M0 = pf6.M0(2131745807, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131745788, null);
                        pdcVar.showDialog(pdVar);
                        return;
                    case 3:
                        pdcVar.n0();
                        return;
                    case 4:
                        if (pdcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = pdcVar.P;
                            if (b5 == 0) {
                                pdcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = pdcVar.b0;
                                pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                String M02 = pf6.M0(2131742359, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.U = M02;
                                pdVar2.S = pf6.M0(2131742360, null);
                                alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                pdcVar.showDialog(pdVar2);
                                TextView textView22 = (TextView) pdVar2.c(-1);
                                if (textView22 != null) {
                                    vub.X(textView22, xtb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                pdcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (pdcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = pdcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = pdcVar.H;
                            pdcVar.presentFragment(twoStepVerificationActivity, true);
                            u96 u96Var = pdcVar.k0;
                            if (u96Var != null) {
                                ol.d3(u96Var);
                                pdcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        pdcVar.H0();
                        return;
                }
            }
        });
        TextView textView4 = new TextView(context);
        this.b = textView4;
        textView4.setMinWidth(ol.M(220.0f));
        this.b.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
        this.b.setGravity(17);
        vub.X(this.b, xtb.Ji, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(ol.o());
        this.b.setBackground(otb.f(xtb.Fi, 24.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final pdc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                pdc pdcVar = this.b;
                switch (b3) {
                    case 0:
                        pdcVar.H0();
                        return;
                    case 1:
                        byte b4 = pdcVar.P;
                        pdcVar.N = true;
                        TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = pdcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(-1);
                                l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var = pdcVar.g0[3];
                                if (animatedDrawable != l79Var) {
                                    pdcVar.a.setAnimation(l79Var);
                                    pdcVar.g0[3].I(18, false, false);
                                }
                                pdcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                pdcVar.g0[3].K(18);
                                l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                l79 l79Var2 = pdcVar.g0[3];
                                if (animatedDrawable2 != l79Var2) {
                                    pdcVar.a.setAnimation(l79Var2);
                                }
                                pdcVar.g0[3].O(false, 0.0f);
                                pdcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = pdcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        pdcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                        String M0 = pf6.M0(2131745807, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131745788, null);
                        pdcVar.showDialog(pdVar);
                        return;
                    case 3:
                        pdcVar.n0();
                        return;
                    case 4:
                        if (pdcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = pdcVar.P;
                            if (b5 == 0) {
                                pdcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = pdcVar.b0;
                                pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                String M02 = pf6.M0(2131742359, null);
                                pd pdVar2 = alertDialog$Builder2.a;
                                pdVar2.U = M02;
                                pdVar2.S = pf6.M0(2131742360, null);
                                alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                pdcVar.showDialog(pdVar2);
                                TextView textView22 = (TextView) pdVar2.c(-1);
                                if (textView22 != null) {
                                    vub.X(textView22, xtb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                pdcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (pdcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = pdcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = pdcVar.H;
                            pdcVar.presentFragment(twoStepVerificationActivity, true);
                            u96 u96Var = pdcVar.k0;
                            if (u96Var != null) {
                                ol.d3(u96Var);
                                pdcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        pdcVar.H0();
                        return;
                }
            }
        });
        if (b2 != 6 && b2 != 7 && b2 != 9) {
            this.c.setTypeface(ol.o());
            this.c.setTextSize(1, 18.0f);
        } else {
            this.c.setTypeface(Typeface.DEFAULT);
            this.c.setTextSize(1, 24.0f);
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                c = 5;
                beb bebVar = new beb((byte) 6, context, this);
                n38 n38Var = new n38(this, context, bebVar, (byte) 1);
                n38Var.addView(bebVar);
                ndc ndcVar = new ndc(this, context, n38Var);
                odc odcVar = new odc(this, context);
                this.y = odcVar;
                odcVar.setVerticalScrollBarEnabled(false);
                bebVar.addView(this.y, tye.c(-1.0f, -1));
                bebVar.addView(this.h, tye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                bebVar.addView(this.d0, rs4.b());
                ndcVar.addView(n38Var, tye.c(-1.0f, -1));
                lub lubVar = new lub((byte) 22, context, this);
                lubVar.setOrientation(1);
                this.y.addView(lubVar, tye.x(-1, -1, 51));
                lubVar.addView(this.a, tye.t(-2, -2, 49, 0, 69, 0, 0));
                lubVar.addView(this.c, tye.t(-2, -2, 49, 0, 8, 0, 0));
                lubVar.addView(this.d, tye.t(-2, -2, 49, 0, 9, 0, 0));
                iz7 iz7Var = new iz7(context, null);
                this.s = iz7Var;
                iz7Var.b(1.0f, 1.0f, false);
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.n = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                int M = ol.M(16.0f);
                this.n.setPadding(M, M, M, M);
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                int i6 = xtb.l6;
                vub.v(editTextBoldCursor2, i6, null);
                vub.X(this.n, i4, null);
                this.n.setBackground(null);
                this.n.setMaxLines(1);
                this.n.setLines(1);
                this.n.setGravity(3);
                this.n.setCursorSize(ol.M(20.0f));
                this.n.setSingleLine(true);
                this.n.setCursorWidth(1.5f);
                this.n.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final pdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i7, KeyEvent keyEvent) {
                        byte b3 = r2;
                        pdc pdcVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                pdcVar.H0();
                                return true;
                            default:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                if (pdcVar.w.getVisibility() == 0) {
                                    pdcVar.r.requestFocus();
                                } else {
                                    pdcVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.s.e(this.n);
                this.n.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final pdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        pdc pdcVar = this.b;
                        switch (b3) {
                            case 0:
                                iz7 iz7Var2 = pdcVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                iz7Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    pdcVar.f0.setEditText((EditText) view);
                                    pdcVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                iz7 iz7Var3 = pdcVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                iz7Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.addView(this.n, tye.l(1.0f, 0, -2));
                c7 c7Var = new c7((byte) 4, context, this);
                this.F = c7Var;
                c7Var.setImageResource(2131232232);
                this.F.setScaleType(scaleType);
                this.F.setContentDescription(pf6.M0(2131743573, null));
                c7 c7Var2 = this.F;
                int i7 = xtb.i6;
                vub.R(c7Var2, xtb.f0(xtb.w0(null, i7, false), 1, -1), null, vub.M(i7), null);
                vub.s(this.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                ol.U3(this.F, false, 0.1f, true, false);
                this.F.setOnClickListener(new View.OnClickListener(this) {
                    public final pdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        pdc pdcVar = this.b;
                        switch (b3) {
                            case 0:
                                pdcVar.H0();
                                return;
                            case 1:
                                byte b4 = pdcVar.P;
                                pdcVar.N = true;
                                TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor3 = pdcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor3.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                        pdcVar.g0[3].K(-1);
                                        l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                        l79 l79Var = pdcVar.g0[3];
                                        if (animatedDrawable != l79Var) {
                                            pdcVar.a.setAnimation(l79Var);
                                            pdcVar.g0[3].I(18, false, false);
                                        }
                                        pdcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor3.setTransformationMethod(null);
                                    vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                        pdcVar.g0[3].K(18);
                                        l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                        l79 l79Var2 = pdcVar.g0[3];
                                        if (animatedDrawable2 != l79Var2) {
                                            pdcVar.a.setAnimation(l79Var2);
                                        }
                                        pdcVar.g0[3].O(false, 0.0f);
                                        pdcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = pdcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                pdcVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                                String M0 = pf6.M0(2131745807, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131745788, null);
                                pdcVar.showDialog(pdVar);
                                return;
                            case 3:
                                pdcVar.n0();
                                return;
                            case 4:
                                if (pdcVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = pdcVar.P;
                                    if (b5 == 0) {
                                        pdcVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = pdcVar.b0;
                                        pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                        String M02 = pf6.M0(2131742359, null);
                                        pd pdVar2 = alertDialog$Builder2.a;
                                        pdVar2.U = M02;
                                        pdVar2.S = pf6.M0(2131742360, null);
                                        alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                        alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                        pdcVar.showDialog(pdVar2);
                                        TextView textView22 = (TextView) pdVar2.c(-1);
                                        if (textView22 != null) {
                                            vub.X(textView22, xtb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        pdcVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (pdcVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = pdcVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = pdcVar.H;
                                    pdcVar.presentFragment(twoStepVerificationActivity, true);
                                    u96 u96Var = pdcVar.k0;
                                    if (u96Var != null) {
                                        ol.d3(u96Var);
                                        pdcVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                pdcVar.H0();
                                return;
                        }
                    }
                });
                linearLayout.addView(this.F, tye.t(24, 24, 16, 0, 0, 16, 0));
                this.n.addTextChangedListener(new ldc(this, (byte) 1));
                this.s.addView(linearLayout, tye.c(-2.0f, -1));
                lubVar.addView(this.s, tye.d(-1, -2.0f, 49, 24.0f, 32.0f, 24.0f, 32.0f));
                this.w = new iz7(context, null);
                EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor3;
                editTextBoldCursor3.setTextSize(1, 18.0f);
                int M2 = ol.M(16.0f);
                this.r.setPadding(M2, M2, M2, M2);
                vub.v(this.r, i6, null);
                vub.X(this.r, i4, null);
                this.r.setBackground(null);
                this.r.setMaxLines(1);
                this.r.setLines(1);
                this.r.setGravity(3);
                this.r.setCursorSize(ol.M(20.0f));
                this.r.setSingleLine(true);
                this.r.setCursorWidth(1.5f);
                this.r.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final pdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i72, KeyEvent keyEvent) {
                        byte b3 = r2;
                        pdc pdcVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                pdcVar.H0();
                                return true;
                            default:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                if (pdcVar.w.getVisibility() == 0) {
                                    pdcVar.r.requestFocus();
                                } else {
                                    pdcVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.w.e(this.r);
                this.r.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final pdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        pdc pdcVar = this.b;
                        switch (b3) {
                            case 0:
                                iz7 iz7Var2 = pdcVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                iz7Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    pdcVar.f0.setEditText((EditText) view);
                                    pdcVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                iz7 iz7Var3 = pdcVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                iz7Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                this.w.addView(this.r, tye.c(-2.0f, -1));
                lubVar.addView(this.w, tye.d(-1, -2.0f, 49, 24.0f, 16.0f, 24.0f, 0.0f));
                this.w.setVisibility(8);
                j73 j73Var = new j73(context);
                this.f0 = j73Var;
                j73Var.setVisibility(8);
                n38Var.addView(this.f0);
                dj6 dj6Var = new dj6((byte) 3, context, this);
                this.x = dj6Var;
                final byte b3 = 1;
                dj6Var.b(6, 1);
                em2[] em2VarArr = this.x.f;
                int length = em2VarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    em2 em2Var = em2VarArr[i8];
                    em2Var.setShowSoftInputOnFocusCompat(m0() ^ b3);
                    em2Var.addTextChangedListener(new gj1(this));
                    em2Var.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                        public final pdc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFocusChange(View view, boolean z3) {
                            byte b32 = b3;
                            float f = 0.0f;
                            pdc pdcVar = this.b;
                            switch (b32) {
                                case 0:
                                    iz7 iz7Var2 = pdcVar.w;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    iz7Var2.b(f, f, true);
                                    return;
                                case 1:
                                    if (z3) {
                                        pdcVar.f0.setEditText((EditText) view);
                                        pdcVar.f0.setDispatchBackWhenEmpty(true);
                                        return;
                                    }
                                    return;
                                default:
                                    iz7 iz7Var3 = pdcVar.s;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    iz7Var3.b(f, f, true);
                                    return;
                            }
                        }
                    });
                    i8++;
                    b3 = 1;
                }
                this.x.setVisibility(8);
                lubVar.addView(this.x, tye.t(-2, -2, 1, 0, 32, 0, 0));
                FrameLayout frameLayout = new FrameLayout(context);
                lubVar.addView(frameLayout, tye.t(-1, -2, 51, 0, 36, 0, 22));
                frameLayout.addView(this.e, tye.e(-2, -2, 49));
                if (b2 == 4) {
                    TextView textView5 = new TextView(context);
                    this.f = textView5;
                    vub.X(textView5, xtb.J6, null);
                    this.f.setGravity(1);
                    this.f.setTextSize(1, 14.0f);
                    this.f.setLineSpacing(ol.M(2.0f), 1.0f);
                    this.f.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
                    this.f.setText(pf6.M0(2131745790, null));
                    lubVar.addView(this.f, tye.t(-2, -2, 49, 0, 0, 0, 25));
                    this.f.setOnClickListener(new View.OnClickListener(this) {
                        public final pdc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b32 = r2;
                            pdc pdcVar = this.b;
                            switch (b32) {
                                case 0:
                                    pdcVar.H0();
                                    return;
                                case 1:
                                    byte b4 = pdcVar.P;
                                    pdcVar.N = true;
                                    TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                                    EditTextBoldCursor editTextBoldCursor32 = pdcVar.n;
                                    if (transformationMethod == null) {
                                        editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                        vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                            pdcVar.g0[3].K(-1);
                                            l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                            l79 l79Var = pdcVar.g0[3];
                                            if (animatedDrawable != l79Var) {
                                                pdcVar.a.setAnimation(l79Var);
                                                pdcVar.g0[3].I(18, false, false);
                                            }
                                            pdcVar.a.d();
                                        }
                                    } else {
                                        editTextBoldCursor32.setTransformationMethod(null);
                                        vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                            pdcVar.g0[3].K(18);
                                            l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                            l79 l79Var2 = pdcVar.g0[3];
                                            if (animatedDrawable2 != l79Var2) {
                                                pdcVar.a.setAnimation(l79Var2);
                                            }
                                            pdcVar.g0[3].O(false, 0.0f);
                                            pdcVar.a.d();
                                        }
                                    }
                                    EditTextBoldCursor editTextBoldCursor22 = pdcVar.n;
                                    editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                    pdcVar.N = false;
                                    return;
                                case 2:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                                    String M0 = pf6.M0(2131745807, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M0;
                                    pdVar.U = pf6.M0(2131745788, null);
                                    pdcVar.showDialog(pdVar);
                                    return;
                                case 3:
                                    pdcVar.n0();
                                    return;
                                case 4:
                                    if (pdcVar.h.getAlpha() >= 0.5f) {
                                        byte b5 = pdcVar.P;
                                        if (b5 == 0) {
                                            pdcVar.C0();
                                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                            tL_auth_recoverPassword.code = pdcVar.b0;
                                            pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                            return;
                                        } else if (b5 == 3) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                            String M02 = pf6.M0(2131742359, null);
                                            pd pdVar2 = alertDialog$Builder2.a;
                                            pdVar2.U = M02;
                                            pdVar2.S = pf6.M0(2131742360, null);
                                            alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                            alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                            pdcVar.showDialog(pdVar2);
                                            TextView textView22 = (TextView) pdVar2.c(-1);
                                            if (textView22 != null) {
                                                vub.X(textView22, xtb.q7, null);
                                                return;
                                            }
                                            return;
                                        } else if (b5 == 2) {
                                            pdcVar.F0();
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                case 5:
                                    if (pdcVar.P == 8) {
                                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                        twoStepVerificationActivity.X = true;
                                        twoStepVerificationActivity.J = pdcVar.V;
                                        twoStepVerificationActivity.K = false;
                                        twoStepVerificationActivity.Y = pdcVar.H;
                                        pdcVar.presentFragment(twoStepVerificationActivity, true);
                                        u96 u96Var = pdcVar.k0;
                                        if (u96Var != null) {
                                            ol.d3(u96Var);
                                            pdcVar.k0 = null;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    pdcVar.H0();
                                    return;
                            }
                        }
                    });
                }
                this.fragmentView = ndcVar;
                y81 y81Var = new y81(this, context);
                this.E = y81Var;
                y81Var.setAlpha(0.0f);
                ndcVar.addView(this.E);
                ndcVar.addView(this.actionBar);
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                this.M = radialProgressView;
                radialProgressView.setSize(ol.M(20.0f));
                this.M.setAlpha(0.0f);
                this.M.setScaleX(0.1f);
                this.M.setScaleY(0.1f);
                this.M.setProgressColor(xtb.w0(null, xtb.l6, false));
                bebVar.addView(this.M, tye.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                break;
            case 6:
            case 7:
            case 9:
                s8 s8Var = new s8(this, context, (byte) 1);
                s8Var.setOnTouchListener(new twb((byte) 3));
                s8Var.addView(this.actionBar);
                s8Var.addView(this.a);
                s8Var.addView(this.c);
                s8Var.addView(this.d);
                s8Var.addView(this.b);
                this.fragmentView = s8Var;
            default:
                c = 5;
                break;
        }
        vub.h(xtb.d6, null, this.fragmentView);
        String str = "";
        switch (b2) {
            case 0:
            case 1:
                int i9 = 2131746127;
                if (this.V.has_password) {
                    this.actionBar.setTitle(pf6.M0(2131746925, null));
                    this.c.setText(pf6.M0(2131746925, null));
                } else {
                    if (b2 == 0) {
                        i2 = 2131751662;
                    } else {
                        i2 = 2131746127;
                    }
                    String M0 = pf6.M0(i2, null);
                    this.actionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.b0)) {
                    this.h.setVisibility(0);
                    this.h.setText(pf6.M0(2131742361, null));
                }
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                iz7 iz7Var2 = this.s;
                if (b2 == 0) {
                    i3 = 2131751073;
                } else {
                    i3 = 2131746127;
                }
                iz7Var2.setText(pf6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor4 = this.n;
                if (b2 == 0) {
                    i9 = 2131751073;
                }
                editTextBoldCursor4.setContentDescription(pf6.M0(i9, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                if (b2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.G = z;
                ol.U3(this.F, false, 0.1f, true, false);
                l79[] l79VarArr = new l79[7];
                this.g0 = l79VarArr;
                l79VarArr[0] = new l79(2131624307, ol.M(120.0f), ol.M(120.0f), true, null);
                this.g0[1] = new l79(2131624308, ol.M(120.0f), ol.M(120.0f), true, null);
                this.g0[2] = new l79(2131624300, ol.M(120.0f), ol.M(120.0f), true, null);
                this.g0[3] = new l79(2131624309, ol.M(120.0f), ol.M(120.0f), true, null);
                this.g0[4] = new l79(2131624306, ol.M(120.0f), ol.M(120.0f), true, null);
                this.g0[c] = new l79(2131624305, ol.M(120.0f), ol.M(120.0f), true, null);
                this.g0[6] = new l79(2131624310, ol.M(120.0f), ol.M(120.0f), true, null);
                l79 l79Var = this.g0[6];
                l79Var.h = true;
                l79Var.K(19);
                this.g0[2].N(97, this.j0);
                K0(true);
                if (b2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    fdc fdcVar = this.h0;
                    if (fdcVar != null) {
                        ol.r(fdcVar);
                    }
                    this.a.setAnimation(this.g0[6]);
                    this.a.d();
                    b = 0;
                    break;
                } else {
                    EditTextBoldCursor editTextBoldCursor5 = this.n;
                    ArrayList arrayList = editTextBoldCursor5.g1;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        TextWatcher textWatcher = (TextWatcher) obj;
                        textWatcher.beforeTextChanged("", 0, editTextBoldCursor5.length(), editTextBoldCursor5.length());
                        textWatcher.onTextChanged(editTextBoldCursor5.getText(), 0, editTextBoldCursor5.length(), editTextBoldCursor5.length());
                        textWatcher.afterTextChanged(editTextBoldCursor5.getText());
                    }
                    b = 0;
                    K0(true);
                    break;
                }
            case 2:
                this.actionBar.setTitle(pf6.M0(2131747158, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.h.setVisibility(0);
                this.h.setText(pf6.M0(2131742361, null));
                this.c.setText(pf6.M0(2131747158, null));
                this.d.setText(pf6.M0(2131747157, null));
                this.d.setVisibility(0);
                this.s.setText(pf6.M0(2131747156, null));
                this.n.setContentDescription(pf6.M0(2131747156, null));
                this.n.setImeOptions(268435461);
                this.w.setVisibility(8);
                this.a.f(2131624302, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 3:
                this.actionBar.setTitle(pf6.M0(2131746058, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                if (!this.a0) {
                    this.h.setVisibility(0);
                    this.h.setAlpha(0.0f);
                    r12 = 0;
                    this.h.setText(pf6.M0(2131742361, null));
                } else {
                    r12 = 0;
                }
                this.c.setText(pf6.M0(2131746058, r12));
                this.d.setText(pf6.M0(2131746059, r12));
                this.d.setVisibility(0);
                this.s.setText(pf6.M0(2131747090, r12));
                this.n.setContentDescription(pf6.M0(2131747090, r12));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.w.setVisibility(8);
                this.a.f(2131624301, 120, 120, r12);
                this.a.d();
                b = 0;
                break;
            case 4:
                this.actionBar.setTitle(pf6.M0(2131747151, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(pf6.M0(2131747151, null));
                this.f0.setVisibility(0);
                this.s.setVisibility(8);
                String str2 = this.V.email_unconfirmed_pattern;
                if (str2 != null) {
                    str = str2;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                int indexOf = str.indexOf(42);
                int lastIndexOf = str.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj2 = new Object();
                    obj2.a |= 256;
                    obj2.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    obj2.c = i11;
                    r10 = 0;
                    valueOf.setSpan(new qsb(obj2, 0), indexOf, i11, 0);
                } else {
                    r10 = 0;
                }
                lva lvaVar2 = this.d;
                String M02 = pf6.M0(2131745794, null);
                CharSequence[] charSequenceArr = new CharSequence[1];
                charSequenceArr[r10] = valueOf;
                lvaVar2.setText(ol.n0(M02, charSequenceArr));
                this.d.setVisibility(r10);
                this.d0.e(r10, r10);
                this.x.setVisibility(r10);
                this.a.f(2131624304, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 5:
                this.actionBar.setTitle(pf6.M0(2131743260, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(pf6.M0(2131743260, null));
                this.s.setVisibility(8);
                this.f0.setVisibility(0);
                lva lvaVar3 = this.d;
                String str3 = this.V.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                lvaVar3.setText(pf6.a0("EmailPasswordConfirmText2", null, 2131751156, str));
                this.d.setVisibility(0);
                this.d0.e(false, false);
                this.h.setVisibility(0);
                this.h.setGravity(17);
                ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).bottomMargin = 0;
                this.h.setText(pf6.M0(2131745835, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final pdc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b32 = r2;
                        pdc pdcVar = this.b;
                        switch (b32) {
                            case 0:
                                pdcVar.H0();
                                return;
                            case 1:
                                byte b4 = pdcVar.P;
                                pdcVar.N = true;
                                TransformationMethod transformationMethod = pdcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor32 = pdcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    vub.s(pdcVar.F, xtb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                        pdcVar.g0[3].K(-1);
                                        l79 animatedDrawable = pdcVar.a.getAnimatedDrawable();
                                        l79 l79Var2 = pdcVar.g0[3];
                                        if (animatedDrawable != l79Var2) {
                                            pdcVar.a.setAnimation(l79Var2);
                                            pdcVar.g0[3].I(18, false, false);
                                        }
                                        pdcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor32.setTransformationMethod(null);
                                    vub.s(pdcVar.F, xtb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && pdcVar.n.length() > 0 && pdcVar.n.hasFocus()) {
                                        pdcVar.g0[3].K(18);
                                        l79 animatedDrawable2 = pdcVar.a.getAnimatedDrawable();
                                        l79 l79Var22 = pdcVar.g0[3];
                                        if (animatedDrawable2 != l79Var22) {
                                            pdcVar.a.setAnimation(l79Var22);
                                        }
                                        pdcVar.g0[3].O(false, 0.0f);
                                        pdcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = pdcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                pdcVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131745832, null), new gdc(pdcVar, (byte) 1));
                                String M03 = pf6.M0(2131745807, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M03;
                                pdVar.U = pf6.M0(2131745788, null);
                                pdcVar.showDialog(pdVar);
                                return;
                            case 3:
                                pdcVar.n0();
                                return;
                            case 4:
                                if (pdcVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = pdcVar.P;
                                    if (b5 == 0) {
                                        pdcVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = pdcVar.b0;
                                        pdcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new hdc(pdcVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdcVar.getParentActivity());
                                        String M022 = pf6.M0(2131742359, null);
                                        pd pdVar2 = alertDialog$Builder2.a;
                                        pdVar2.U = M022;
                                        pdVar2.S = pf6.M0(2131742360, null);
                                        alertDialog$Builder2.j(pf6.M0(2131742361, null), new gdc(pdcVar, (byte) 2));
                                        alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                                        pdcVar.showDialog(pdVar2);
                                        TextView textView22 = (TextView) pdVar2.c(-1);
                                        if (textView22 != null) {
                                            vub.X(textView22, xtb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        pdcVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (pdcVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = pdcVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = pdcVar.H;
                                    pdcVar.presentFragment(twoStepVerificationActivity, true);
                                    u96 u96Var = pdcVar.k0;
                                    if (u96Var != null) {
                                        ol.d3(u96Var);
                                        pdcVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                pdcVar.H0();
                                return;
                        }
                    }
                });
                this.x.setVisibility(0);
                this.a.f(2131624304, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 6:
                this.c.setText(pf6.M0(2131743572, null));
                this.d.setText(pf6.M0(2131745263, null));
                this.b.setText(pf6.M0(2131743574, null));
                this.d.setVisibility(0);
                this.a.f(2131624303, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            case 7:
                this.c.setText(pf6.M0(2131743576, null));
                this.d.setText(pf6.M0(2131743575, null));
                if (this.Z) {
                    this.b.setText(pf6.M0(2131743578, null));
                } else {
                    boolean z3 = this.I;
                    TextView textView6 = this.b;
                    if (z3) {
                        textView6.setText(pf6.M0(2131751728, null));
                    } else {
                        textView6.setText(pf6.M0(2131743577, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624351, 160, 160, null);
                this.a.d();
                b = 0;
                break;
            case 8:
                this.actionBar.setTitle(pf6.M0(2131746931, null));
                this.c.setText(pf6.M0(2131746931, null));
                this.d.setText(pf6.M0(2131752117, null));
                this.d.setVisibility(0);
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.e.setText(pf6.M0(2131750543, null));
                vub.X(this.e, xtb.o6, null);
                this.s.setText(pf6.M0(2131748469, null));
                this.n.setContentDescription(pf6.M0(2131748469, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624357, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 9:
                this.c.setText(pf6.M0(2131752116, null));
                this.d.setText(pf6.M0(2131752115, null));
                this.b.setText(pf6.M0(2131752118, null));
                this.d.setVisibility(0);
                this.a.f(2131624356, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            default:
                b = 0;
                break;
        }
        EditTextBoldCursor editTextBoldCursor6 = this.n;
        if (editTextBoldCursor6 != null) {
            editTextBoldCursor6.addTextChangedListener(new ldc(this, b));
        }
        return this.fragmentView;
    }

    @Override
    public final boolean finishFragment(boolean z) {
        for (e eVar : getParentLayout().getFragmentStack()) {
            if (eVar != this && (eVar instanceof pdc)) {
                ((ckc) ((pdc) eVar).c0.b).b = true;
            }
        }
        return super.finishFragment(z);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.a7));
        arrayList.add(new xub(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.D6));
        arrayList.add(new xub(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.H6));
        arrayList.add(new xub(this.n, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
        arrayList.add(new xub(this.n, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
        return arrayList;
    }

    @Override
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        byte b = this.P;
        if (b != 7 && b != 9) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lo2.h(xtb.w0(null, xtb.d6, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void l0(Runnable runnable) {
        int i = 0;
        while (true) {
            dj6 dj6Var = this.x;
            em2[] em2VarArr = dj6Var.f;
            if (i < em2VarArr.length) {
                em2 em2Var = em2VarArr[i];
                em2Var.postDelayed(new m38(em2Var, (byte) 1), i * 75);
                i++;
            } else {
                dj6Var.postDelayed(new cac(this, runnable, (byte) 5), (em2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean m0() {
        byte b = this.P;
        if ((b == 5 || b == 4) && !ol.P1()) {
            Point point = ol.q;
            if (point.x < point.y && !ol.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new ng2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(2131745834, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.U = M0;
        pdVar.S = pf6.M0(2131743572, null);
        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
        showDialog(pdVar);
    }

    public final void o0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        es7.f(this.currentAccount).k(es7.p0, new Object[0]);
        finishFragment();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            if (z) {
                N0();
                return false;
            }
            return false;
        }
        if (z) {
            finishFragment();
        }
        return true;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        int i2 = 0;
        if (this.a != null) {
            byte b = this.P;
            if (b == 2 && ol.N1()) {
                this.a.setVisibility(8);
            } else if (b != 6 && b != 9 && b != 7) {
                o79 o79Var = this.a;
                Point point = ol.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                o79Var.setVisibility(i);
            }
        }
        j73 j73Var = this.f0;
        if (j73Var != null) {
            if (!m0()) {
                i2 = 8;
            }
            j73Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.O = false;
        fdc fdcVar = this.h0;
        if (fdcVar != null) {
            ol.r(fdcVar);
            this.h0 = null;
        }
        if (this.g0 != null) {
            int i = 0;
            while (true) {
                l79[] l79VarArr = this.g0;
                if (i >= l79VarArr.length) {
                    break;
                }
                l79VarArr[i].x(false);
                i++;
            }
            this.g0 = null;
        }
        ol.z2(getParentActivity(), this.classGuid);
        if (m0()) {
            ol.A2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.T = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.T = false;
        ol.W2(getParentActivity(), this.classGuid);
        if (m0()) {
            ol.X2(getParentActivity(), this.classGuid);
            ol.u1(this.fragmentView);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            u8c u8cVar = this.e0;
            if (u8cVar != null) {
                u8cVar.setColor(xtb.w0(null, xtb.O9, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            int w0 = xtb.w0(null, xtb.l6, false);
            RadialProgressView radialProgressView = this.M;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(w0);
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                ol.e3(new fdc(this, (byte) 2), 200L);
            }
            dj6 dj6Var = this.x;
            if (dj6Var != null && dj6Var.getVisibility() == 0) {
                ol.e3(new fdc(this, (byte) 3), 200L);
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            if (!TwoStepVerificationActivity.b0(password, false)) {
                qj.u0(getParentActivity(), pf6.M0(2131743461, null), true);
                return;
            }
            this.U = !TextUtils.isEmpty(this.V.email_unconfirmed_pattern);
            TwoStepVerificationActivity.f0(this.V);
            if (!this.T && this.Z) {
                TL_account.Password password2 = this.V;
                if (password2.has_password) {
                    TLRPC.PasswordKdfAlgo passwordKdfAlgo = password2.current_algo;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password2.new_secure_algo;
                    byte[] bArr = password2.secure_random;
                    if (password2.has_recovery) {
                        str = "1";
                    } else {
                        str = null;
                    }
                    String str2 = password2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.U && passwordKdfAlgo != null) {
                        es7.f(this.currentAccount).k(es7.p0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.O) {
                B0();
                H0();
            }
            es7.f(this.currentAccount).k(es7.q0, this.V);
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.f0(password);
            es7.f(this.currentAccount).k(es7.q0, this.V);
            H0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new hdc(this, (byte) 4), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(pf6.M0(2131752114, null));
            vub.X(this.d, xtb.p7, null);
            E0(this.s, this.n, true);
            M0(false);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = pf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = pf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            L0(pf6.M0(2131689472, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            L0(pf6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void s0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.V.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = ox9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        zxa zxaVar = new zxa(this, bArr2, (byte) 20);
        TL_account.Password password = this.V;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = ox9.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                zxaVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, zxaVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        zxaVar.run(null, tL_error2);
    }

    public final void t0(String str) {
        pdc pdcVar = new pdc(this.currentAccount, 0, this.V);
        pdcVar.I = this.I;
        pdcVar.K.addAll(this.K);
        pdcVar.K.add(this);
        pdcVar.b0 = str;
        pdcVar.H = this.H;
        presentFragment(pdcVar, true);
    }

    public final void u0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        es7 f = es7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password = this.V;
        f.k(es7.p0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.S, this.R, null, this.Q);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.V;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.A0(password2, this.W, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        es7.f(this.currentAccount).k(es7.q0, this.V);
        u96 u96Var = this.k0;
        if (u96Var != null) {
            ol.d3(u96Var);
            this.k0 = null;
        }
    }

    public final void v0() {
        if (this.V.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(pf6.M0(2131747545, null), new gdc(this, (byte) 4));
            boolean z = this.V.has_recovery;
            pd pdVar = alertDialog$Builder.a;
            if (z) {
                pdVar.U = pf6.M0(2131742358, null);
            } else {
                pdVar.U = pf6.M0(2131742357, null);
            }
            pdVar.S = pf6.M0(2131742342, null);
            Dialog showDialog = showDialog(pdVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
                return;
            }
            return;
        }
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TL_account.Password password = this.V;
        password.has_password = true;
        password.has_recovery = true;
        password.email_unconfirmed_pattern = "";
        pdc pdcVar = new pdc(7, password);
        pdcVar.I = this.I;
        pdcVar.I0(this.W, this.X, this.Y, this.a0);
        pdcVar.K.addAll(arrayList);
        pdcVar.Z = this.Z;
        pdcVar.H = this.H;
        presentFragment(pdcVar, true);
        es7 f = es7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password2 = this.V;
        f.k(es7.p0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.S, this.R, null, this.Q);
        es7.f(this.currentAccount).k(es7.q0, this.V);
    }

    public final void w0(TLRPC.TL_error tL_error) {
        B0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.V;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.A0(password, this.W, this.X, this.Y);
            twoStepVerificationActivity.Y = this.H;
            presentFragment(twoStepVerificationActivity, true);
            es7.f(this.currentAccount).k(es7.r0, new Object[0]);
            u96 u96Var = this.k0;
            if (u96Var != null) {
                ol.d3(u96Var);
                this.k0 = null;
            }
        }
    }

    public final void x0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.f0(password);
            J0(z);
            es7.f(this.currentAccount).k(es7.q0, this.V);
        }
    }

    public final void y0(byte[] bArr) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password = this.V;
        password.has_password = true;
        if (!password.has_recovery) {
            password.has_recovery = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
        TL_account.Password password2 = this.V;
        if (bArr == null) {
            bArr = this.W;
        }
        twoStepVerificationActivity.A0(password2, bArr, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        es7.f(this.currentAccount).k(es7.q0, this.V);
        u96 u96Var = this.k0;
        if (u96Var != null) {
            ol.d3(u96Var);
            this.k0 = null;
        }
    }

    public final void z0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new q91((byte) 11, this, z), 8);
            return;
        }
        B0();
        int i = es7.p0;
        ArrayList arrayList = this.K;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                int i2 = es7.q0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    es7.f(this.currentAccount).k(es7.r0, new Object[0]);
                    es7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.V.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(pf6.M0(2131747545, null), new k2a(this, bArr, (byte) 17));
                        pd pdVar = alertDialog$Builder.a;
                        if (str == null && (password = this.V) != null && password.has_password) {
                            pdVar.U = pf6.M0(2131742357, null);
                        } else {
                            pdVar.U = pf6.M0(2131742348, null);
                        }
                        pdVar.S = pf6.M0(2131742342, null);
                        Dialog showDialog = showDialog(pdVar);
                        if (showDialog != null) {
                            showDialog.setCanceledOnTouchOutside(false);
                            showDialog.setCancelable(false);
                            return;
                        }
                        return;
                    }
                    int size2 = arrayList.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        ((e) arrayList.get(i4)).removeSelfFromStack();
                    }
                    TL_account.Password password2 = this.V;
                    password2.has_password = true;
                    if (!password2.has_recovery) {
                        password2.has_recovery = !TextUtils.isEmpty(password2.email_unconfirmed_pattern);
                    }
                    if (this.Z) {
                        es7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    pdc pdcVar = new pdc(7, this.V);
                    pdcVar.I = this.I;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.W;
                    }
                    pdcVar.I0(bArr3, this.X, this.Y, this.a0);
                    pdcVar.Z = this.Z;
                    pdcVar.H = this.H;
                    presentFragment(pdcVar, true);
                    es7.f(this.currentAccount).k(i2, this.V);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                L0(pf6.M0(2131689472, null), pf6.M0(2131747159, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                L0(pf6.M0(2131689472, null), pf6.M0(2131751157, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = pf6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = pf6.G(intValue / 60, "Minutes", new Object[0]);
                }
                L0(pf6.M0(2131689472, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
            } else {
                L0(pf6.M0(2131689472, null), tL_error.text);
            }
        } else {
            es7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            es7 f = es7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.V;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.S;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.R, str2, this.Q);
            TL_account.Password password4 = this.V;
            password4.email_unconfirmed_pattern = this.S;
            pdc pdcVar2 = new pdc(5, password4);
            pdcVar2.I = this.I;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.W;
            }
            pdcVar2.I0(bArr2, this.X, this.Y, this.a0);
            pdcVar2.Z = this.Z;
            pdcVar2.H = this.H;
            presentFragment(pdcVar2, true);
        }
    }

    public void G0() {
    }

    @Override
    public final void finishFragment() {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle l = wt2.l("afterSignup", true);
            fn6 fn6Var = new fn6();
            fn6Var.t0(l);
            presentFragment(fn6Var, true);
            return;
        }
        super.finishFragment();
    }

    public pdc(int i, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new fdc(this, (byte) 0);
        this.j0 = new fdc(this, (byte) 1);
        this.P = i;
        this.V = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new hdc(this, (byte) 0), 10);
            return;
        }
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
