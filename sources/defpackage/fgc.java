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
public class fgc extends e {
    public k91 E;
    public e7 F;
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
    public la9 a;
    public boolean a0;
    public TextView b;
    public String b0;
    public TextView c;
    public kv9 c0;
    public dya d;
    public it4 d0;
    public TextView e;
    public ibc e0;
    public TextView f;
    public t73 f0;
    public ia9[] g0;
    public TextView h;
    public vfc h0;
    public final Runnable i0;
    public final Runnable j0;
    public qb6 k0;
    public EditTextBoldCursor n;
    public EditTextBoldCursor r;
    public c28 s;
    public c28 w;
    public yk6 x;
    public egc y;

    public fgc(int i, int i2, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new vfc(this, (byte) 0);
        this.j0 = new vfc(this, (byte) 1);
        this.currentAccount = i;
        this.P = i2;
        this.V = password;
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.V == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new xfc(this, (byte) 0), 10);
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
                    tL_inputCheckPasswordSRP = b0a.d(this.W, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                updatepasswordsettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] j1 = bm.j1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.V.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = j1;
                bArr = b0a.c(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = j1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        fi2 fi2Var = new fi2(this, z, bArr, str, passwordinputsettings, (byte) 5);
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
                    byte[] b = b0a.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        fi2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, fi2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            fi2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, fi2Var, 10);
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
        nm2[] nm2VarArr;
        for (nm2 nm2Var : this.x.f) {
            nm2Var.setText("");
            nm2Var.B(1.0f);
        }
        this.x.f[0].requestFocus();
        bm.D3(8.0f, this.x, new vfc(this, (byte) 6));
    }

    public final void E0(c28 c28Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        bm.D3(5.0f, c28Var, null);
    }

    public final void F0() {
        TL_account.Password password = this.V;
        if (!password.has_recovery) {
            fgc fgcVar = new fgc(this.currentAccount, 3, password);
            fgcVar.I = this.I;
            fgcVar.I0(this.W, this.X, this.Y, this.a0);
            fgcVar.Q = this.Q;
            fgcVar.R = this.R;
            ArrayList arrayList = this.K;
            ArrayList arrayList2 = fgcVar.K;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            fgcVar.Z = this.Z;
            fgcVar.H = this.H;
            presentFragment(fgcVar);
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
                        bm.D3(5.0f, this.s, null);
                        try {
                            this.s.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), kh6.M0(2131747112, null), 0).show();
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.P == 0) {
                            i = 1;
                        }
                        fgc fgcVar = new fgc(i2, i, this.V);
                        fgcVar.I = this.I;
                        fgcVar.Q = this.n.getText().toString();
                        fgcVar.I0(this.W, this.X, this.Y, this.a0);
                        fgcVar.b0 = this.b0;
                        fgcVar.K.addAll(this.K);
                        fgcVar.K.add(this);
                        fgcVar.Z = this.Z;
                        fgcVar.H = this.H;
                        presentFragment(fgcVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.R = obj;
                    if (obj.equalsIgnoreCase(this.Q)) {
                        try {
                            Toast.makeText(getParentActivity(), kh6.M0(2131747114, null), 0).show();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new u0b(this, code, (byte) 19), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.x.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new xfc(this, (byte) 2), 10);
                    C0();
                    return;
                case 6:
                    TL_account.Password password = this.V;
                    if (password == null) {
                        C0();
                        this.O = true;
                        return;
                    }
                    fgc fgcVar2 = new fgc(this.currentAccount, 0, password);
                    fgcVar2.I = this.I;
                    fgcVar2.Z = this.Z;
                    fgcVar2.H = this.H;
                    presentFragment(fgcVar2, true);
                    return;
                case 7:
                    if (this.Z) {
                        finishFragment();
                        return;
                    } else if (this.I) {
                        Bundle k = lu2.k("afterSignup", true);
                        cp6 cp6Var = new cp6();
                        cp6Var.t0(k);
                        presentFragment(cp6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.A0(this.V, this.W, this.X, this.Y);
                        twoStepVerificationActivity.Y = this.H;
                        presentFragment(twoStepVerificationActivity, true);
                        qb6 qb6Var = this.k0;
                        if (qb6Var != null) {
                            bm.f3(qb6Var);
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
                    byte[] j1 = bm.j1(obj3);
                    C0();
                    Utilities.e.b(new yfc(this, j1, (byte) 0));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new xfc(this, (byte) 3));
            return;
        }
        String str = this.Q;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            njc.h(this.currentAccount).t();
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
        Utilities.e.b(new vg7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void K0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fgc.K0(boolean):void");
    }

    public final void L0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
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
        this.J.addListener(new h9a((byte) 12, this, z));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void N0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131742439, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.G(this.H, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(kh6.M0(2131743521, null), null);
        alertDialog$Builder.g(kh6.M0(2131750547, null), new wfc(this, (byte) 0));
        lxb.X((TextView) alertDialog$Builder.o().d(-2), nwb.q7, null);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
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
        int i4 = nwb.G6;
        lxb.l(aVar, 5, i4, null);
        lxb.l(this.actionBar, 1, i4, null);
        lxb.l(this.actionBar, 3, nwb.u8, null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new cgc(this));
        byte b2 = this.P;
        if (b2 == 5) {
            this.actionBar.x().a(0, 2131231250).g(1, kh6.M0(2131754943, null));
        }
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.d0 = it4Var;
        this.c0 = new kv9(it4Var);
        this.d0.setOnClickListener(new View.OnClickListener(this) {
            public final fgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                fgc fgcVar = this.b;
                switch (b3) {
                    case 0:
                        fgcVar.H0();
                        return;
                    case 1:
                        byte b4 = fgcVar.P;
                        fgcVar.N = true;
                        TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = fgcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(-1);
                                ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var = fgcVar.g0[3];
                                if (animatedDrawable != ia9Var) {
                                    fgcVar.a.setAnimation(ia9Var);
                                    fgcVar.g0[3].J(18, false, false);
                                }
                                fgcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(18);
                                ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var2 = fgcVar.g0[3];
                                if (animatedDrawable2 != ia9Var2) {
                                    fgcVar.a.setAnimation(ia9Var2);
                                }
                                fgcVar.g0[3].P(false, 0.0f);
                                fgcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = fgcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        fgcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                        String M0 = kh6.M0(2131745756, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131745737, null);
                        fgcVar.showDialog(deVar);
                        return;
                    case 3:
                        fgcVar.n0();
                        return;
                    case 4:
                        if (fgcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = fgcVar.P;
                            if (b5 == 0) {
                                fgcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = fgcVar.b0;
                                fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                String M02 = kh6.M0(2131742306, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.U = M02;
                                deVar2.S = kh6.M0(2131742307, null);
                                alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                fgcVar.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                fgcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (fgcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = fgcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = fgcVar.H;
                            fgcVar.presentFragment(twoStepVerificationActivity, true);
                            qb6 qb6Var = fgcVar.k0;
                            if (qb6Var != null) {
                                bm.f3(qb6Var);
                                fgcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fgcVar.H0();
                        return;
                }
            }
        });
        ibc ibcVar = new ibc(context);
        this.e0 = ibcVar;
        ibcVar.setTransformType(1);
        this.e0.setProgress(0.0f);
        this.e0.setColor(nwb.x0(null, nwb.O9, false));
        this.e0.setDrawBackground(false);
        this.d0.setContentDescription(kh6.M0(2131747920, null));
        this.d0.addView(this.e0, k1f.e(56, 56, 17));
        this.d0.a(this.e0);
        TextView textView = new TextView(context);
        this.h = textView;
        lxb.X(textView, nwb.o6, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(19);
        this.h.setVisibility(8);
        kv9.d(this.h);
        this.h.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final fgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                fgc fgcVar = this.b;
                switch (b3) {
                    case 0:
                        fgcVar.H0();
                        return;
                    case 1:
                        byte b4 = fgcVar.P;
                        fgcVar.N = true;
                        TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = fgcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(-1);
                                ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var = fgcVar.g0[3];
                                if (animatedDrawable != ia9Var) {
                                    fgcVar.a.setAnimation(ia9Var);
                                    fgcVar.g0[3].J(18, false, false);
                                }
                                fgcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(18);
                                ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var2 = fgcVar.g0[3];
                                if (animatedDrawable2 != ia9Var2) {
                                    fgcVar.a.setAnimation(ia9Var2);
                                }
                                fgcVar.g0[3].P(false, 0.0f);
                                fgcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = fgcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        fgcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                        String M0 = kh6.M0(2131745756, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131745737, null);
                        fgcVar.showDialog(deVar);
                        return;
                    case 3:
                        fgcVar.n0();
                        return;
                    case 4:
                        if (fgcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = fgcVar.P;
                            if (b5 == 0) {
                                fgcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = fgcVar.b0;
                                fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                String M02 = kh6.M0(2131742306, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.U = M02;
                                deVar2.S = kh6.M0(2131742307, null);
                                alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                fgcVar.showDialog(deVar2);
                                TextView textView2 = (TextView) deVar2.d(-1);
                                if (textView2 != null) {
                                    lxb.X(textView2, nwb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                fgcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (fgcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = fgcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = fgcVar.H;
                            fgcVar.presentFragment(twoStepVerificationActivity, true);
                            qb6 qb6Var = fgcVar.k0;
                            if (qb6Var != null) {
                                bm.f3(qb6Var);
                                fgcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fgcVar.H0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (b2 == 2 && bm.P1()) {
            this.a.setVisibility(8);
        } else if (b2 != 6 && b2 != 9 && b2 != 7) {
            la9 la9Var = this.a;
            Point point = bm.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            la9Var.setVisibility(i);
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        lxb.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.c.setTextSize(1, 24.0f);
        dya dyaVar = new dya(context);
        this.d = dyaVar;
        int i5 = nwb.D6;
        lxb.X(dyaVar, i5, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(bm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        TextView textView3 = new TextView(context);
        this.e = textView3;
        lxb.X(textView3, i5, null);
        this.e.setGravity(1);
        this.e.setTextSize(1, 14.0f);
        this.e.setLineSpacing(bm.M(2.0f), 1.0f);
        this.e.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.e.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final fgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                fgc fgcVar = this.b;
                switch (b3) {
                    case 0:
                        fgcVar.H0();
                        return;
                    case 1:
                        byte b4 = fgcVar.P;
                        fgcVar.N = true;
                        TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = fgcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(-1);
                                ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var = fgcVar.g0[3];
                                if (animatedDrawable != ia9Var) {
                                    fgcVar.a.setAnimation(ia9Var);
                                    fgcVar.g0[3].J(18, false, false);
                                }
                                fgcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(18);
                                ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var2 = fgcVar.g0[3];
                                if (animatedDrawable2 != ia9Var2) {
                                    fgcVar.a.setAnimation(ia9Var2);
                                }
                                fgcVar.g0[3].P(false, 0.0f);
                                fgcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = fgcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        fgcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                        String M0 = kh6.M0(2131745756, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131745737, null);
                        fgcVar.showDialog(deVar);
                        return;
                    case 3:
                        fgcVar.n0();
                        return;
                    case 4:
                        if (fgcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = fgcVar.P;
                            if (b5 == 0) {
                                fgcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = fgcVar.b0;
                                fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                String M02 = kh6.M0(2131742306, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.U = M02;
                                deVar2.S = kh6.M0(2131742307, null);
                                alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                fgcVar.showDialog(deVar2);
                                TextView textView22 = (TextView) deVar2.d(-1);
                                if (textView22 != null) {
                                    lxb.X(textView22, nwb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                fgcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (fgcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = fgcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = fgcVar.H;
                            fgcVar.presentFragment(twoStepVerificationActivity, true);
                            qb6 qb6Var = fgcVar.k0;
                            if (qb6Var != null) {
                                bm.f3(qb6Var);
                                fgcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fgcVar.H0();
                        return;
                }
            }
        });
        TextView textView4 = new TextView(context);
        this.b = textView4;
        textView4.setMinWidth(bm.M(220.0f));
        this.b.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.b.setGravity(17);
        lxb.X(this.b, nwb.Hi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(bm.o());
        this.b.setBackground(ewb.f(nwb.Di, 24.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final fgc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                fgc fgcVar = this.b;
                switch (b3) {
                    case 0:
                        fgcVar.H0();
                        return;
                    case 1:
                        byte b4 = fgcVar.P;
                        fgcVar.N = true;
                        TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = fgcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(-1);
                                ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var = fgcVar.g0[3];
                                if (animatedDrawable != ia9Var) {
                                    fgcVar.a.setAnimation(ia9Var);
                                    fgcVar.g0[3].J(18, false, false);
                                }
                                fgcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                fgcVar.g0[3].L(18);
                                ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                ia9 ia9Var2 = fgcVar.g0[3];
                                if (animatedDrawable2 != ia9Var2) {
                                    fgcVar.a.setAnimation(ia9Var2);
                                }
                                fgcVar.g0[3].P(false, 0.0f);
                                fgcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = fgcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        fgcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                        String M0 = kh6.M0(2131745756, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131745737, null);
                        fgcVar.showDialog(deVar);
                        return;
                    case 3:
                        fgcVar.n0();
                        return;
                    case 4:
                        if (fgcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = fgcVar.P;
                            if (b5 == 0) {
                                fgcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = fgcVar.b0;
                                fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                String M02 = kh6.M0(2131742306, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.U = M02;
                                deVar2.S = kh6.M0(2131742307, null);
                                alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                fgcVar.showDialog(deVar2);
                                TextView textView22 = (TextView) deVar2.d(-1);
                                if (textView22 != null) {
                                    lxb.X(textView22, nwb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                fgcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (fgcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = fgcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = fgcVar.H;
                            fgcVar.presentFragment(twoStepVerificationActivity, true);
                            qb6 qb6Var = fgcVar.k0;
                            if (qb6Var != null) {
                                bm.f3(qb6Var);
                                fgcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fgcVar.H0();
                        return;
                }
            }
        });
        if (b2 != 6 && b2 != 7 && b2 != 9) {
            this.c.setTypeface(bm.o());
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
                rcb rcbVar = new rcb((byte) 7, context, this);
                j68 j68Var = new j68(this, context, rcbVar, (byte) 1);
                j68Var.addView(rcbVar);
                dgc dgcVar = new dgc(this, context, j68Var);
                egc egcVar = new egc(this, context);
                this.y = egcVar;
                egcVar.setVerticalScrollBarEnabled(false);
                rcbVar.addView(this.y, k1f.c(-1.0f, -1));
                rcbVar.addView(this.h, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                rcbVar.addView(this.d0, it4.b());
                dgcVar.addView(j68Var, k1f.c(-1.0f, -1));
                bxb bxbVar = new bxb((byte) 22, context, this);
                bxbVar.setOrientation(1);
                this.y.addView(bxbVar, k1f.x(-1, -1, 51));
                bxbVar.addView(this.a, k1f.t(-2, -2, 49, 0, 69, 0, 0));
                bxbVar.addView(this.c, k1f.t(-2, -2, 49, 0, 8, 0, 0));
                bxbVar.addView(this.d, k1f.t(-2, -2, 49, 0, 9, 0, 0));
                c28 c28Var = new c28(context, null);
                this.s = c28Var;
                c28Var.b(1.0f, 1.0f, false);
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.n = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                int M = bm.M(16.0f);
                this.n.setPadding(M, M, M, M);
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                int i6 = nwb.l6;
                lxb.v(editTextBoldCursor2, i6, null);
                lxb.X(this.n, i4, null);
                this.n.setBackground(null);
                this.n.setMaxLines(1);
                this.n.setLines(1);
                this.n.setGravity(3);
                this.n.setCursorSize(bm.M(20.0f));
                this.n.setSingleLine(true);
                this.n.setCursorWidth(1.5f);
                this.n.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final fgc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i7, KeyEvent keyEvent) {
                        byte b3 = r2;
                        fgc fgcVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                fgcVar.H0();
                                return true;
                            default:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                if (fgcVar.w.getVisibility() == 0) {
                                    fgcVar.r.requestFocus();
                                } else {
                                    fgcVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.s.e(this.n);
                this.n.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final fgc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        fgc fgcVar = this.b;
                        switch (b3) {
                            case 0:
                                c28 c28Var2 = fgcVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                c28Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    fgcVar.f0.setEditText((EditText) view);
                                    fgcVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                c28 c28Var3 = fgcVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                c28Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.addView(this.n, k1f.l(1.0f, 0, -2));
                e7 e7Var = new e7((byte) 4, context, this);
                this.F = e7Var;
                e7Var.setImageResource(2131232234);
                this.F.setScaleType(scaleType);
                this.F.setContentDescription(kh6.M0(2131743520, null));
                e7 e7Var2 = this.F;
                int i7 = nwb.i6;
                lxb.R(e7Var2, nwb.f0(nwb.x0(null, i7, false), 1, -1), null, lxb.M(i7), null);
                lxb.s(this.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                bm.W3(this.F, false, 0.1f, true, false);
                this.F.setOnClickListener(new View.OnClickListener(this) {
                    public final fgc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        fgc fgcVar = this.b;
                        switch (b3) {
                            case 0:
                                fgcVar.H0();
                                return;
                            case 1:
                                byte b4 = fgcVar.P;
                                fgcVar.N = true;
                                TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor3 = fgcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor3.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                        fgcVar.g0[3].L(-1);
                                        ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                        ia9 ia9Var = fgcVar.g0[3];
                                        if (animatedDrawable != ia9Var) {
                                            fgcVar.a.setAnimation(ia9Var);
                                            fgcVar.g0[3].J(18, false, false);
                                        }
                                        fgcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor3.setTransformationMethod(null);
                                    lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                        fgcVar.g0[3].L(18);
                                        ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                        ia9 ia9Var2 = fgcVar.g0[3];
                                        if (animatedDrawable2 != ia9Var2) {
                                            fgcVar.a.setAnimation(ia9Var2);
                                        }
                                        fgcVar.g0[3].P(false, 0.0f);
                                        fgcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = fgcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                fgcVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                                String M0 = kh6.M0(2131745756, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = kh6.M0(2131745737, null);
                                fgcVar.showDialog(deVar);
                                return;
                            case 3:
                                fgcVar.n0();
                                return;
                            case 4:
                                if (fgcVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = fgcVar.P;
                                    if (b5 == 0) {
                                        fgcVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = fgcVar.b0;
                                        fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                        String M02 = kh6.M0(2131742306, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.U = M02;
                                        deVar2.S = kh6.M0(2131742307, null);
                                        alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                        alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                        fgcVar.showDialog(deVar2);
                                        TextView textView22 = (TextView) deVar2.d(-1);
                                        if (textView22 != null) {
                                            lxb.X(textView22, nwb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        fgcVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (fgcVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = fgcVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = fgcVar.H;
                                    fgcVar.presentFragment(twoStepVerificationActivity, true);
                                    qb6 qb6Var = fgcVar.k0;
                                    if (qb6Var != null) {
                                        bm.f3(qb6Var);
                                        fgcVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                fgcVar.H0();
                                return;
                        }
                    }
                });
                linearLayout.addView(this.F, k1f.t(24, 24, 16, 0, 0, 16, 0));
                this.n.addTextChangedListener(new bgc(this, (byte) 1));
                this.s.addView(linearLayout, k1f.c(-2.0f, -1));
                bxbVar.addView(this.s, k1f.d(-1, -2.0f, 49, 24.0f, 32.0f, 24.0f, 32.0f));
                this.w = new c28(context, null);
                EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor3;
                editTextBoldCursor3.setTextSize(1, 18.0f);
                int M2 = bm.M(16.0f);
                this.r.setPadding(M2, M2, M2, M2);
                lxb.v(this.r, i6, null);
                lxb.X(this.r, i4, null);
                this.r.setBackground(null);
                this.r.setMaxLines(1);
                this.r.setLines(1);
                this.r.setGravity(3);
                this.r.setCursorSize(bm.M(20.0f));
                this.r.setSingleLine(true);
                this.r.setCursorWidth(1.5f);
                this.r.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final fgc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i72, KeyEvent keyEvent) {
                        byte b3 = r2;
                        fgc fgcVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                fgcVar.H0();
                                return true;
                            default:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                if (fgcVar.w.getVisibility() == 0) {
                                    fgcVar.r.requestFocus();
                                } else {
                                    fgcVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.w.e(this.r);
                this.r.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final fgc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        fgc fgcVar = this.b;
                        switch (b3) {
                            case 0:
                                c28 c28Var2 = fgcVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                c28Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    fgcVar.f0.setEditText((EditText) view);
                                    fgcVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                c28 c28Var3 = fgcVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                c28Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                this.w.addView(this.r, k1f.c(-2.0f, -1));
                bxbVar.addView(this.w, k1f.d(-1, -2.0f, 49, 24.0f, 16.0f, 24.0f, 0.0f));
                this.w.setVisibility(8);
                t73 t73Var = new t73(context);
                this.f0 = t73Var;
                t73Var.setVisibility(8);
                j68Var.addView(this.f0);
                yk6 yk6Var = new yk6((byte) 3, context, this);
                this.x = yk6Var;
                final byte b3 = 1;
                yk6Var.b(6, 1);
                nm2[] nm2VarArr = this.x.f;
                int length = nm2VarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    nm2 nm2Var = nm2VarArr[i8];
                    nm2Var.setShowSoftInputOnFocusCompat(m0() ^ b3);
                    nm2Var.addTextChangedListener(new qj1(this));
                    nm2Var.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                        public final fgc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFocusChange(View view, boolean z3) {
                            byte b32 = b3;
                            float f = 0.0f;
                            fgc fgcVar = this.b;
                            switch (b32) {
                                case 0:
                                    c28 c28Var2 = fgcVar.w;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    c28Var2.b(f, f, true);
                                    return;
                                case 1:
                                    if (z3) {
                                        fgcVar.f0.setEditText((EditText) view);
                                        fgcVar.f0.setDispatchBackWhenEmpty(true);
                                        return;
                                    }
                                    return;
                                default:
                                    c28 c28Var3 = fgcVar.s;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    c28Var3.b(f, f, true);
                                    return;
                            }
                        }
                    });
                    i8++;
                    b3 = 1;
                }
                this.x.setVisibility(8);
                bxbVar.addView(this.x, k1f.t(-2, -2, 1, 0, 32, 0, 0));
                FrameLayout frameLayout = new FrameLayout(context);
                bxbVar.addView(frameLayout, k1f.t(-1, -2, 51, 0, 36, 0, 22));
                frameLayout.addView(this.e, k1f.e(-2, -2, 49));
                if (b2 == 4) {
                    TextView textView5 = new TextView(context);
                    this.f = textView5;
                    lxb.X(textView5, nwb.J6, null);
                    this.f.setGravity(1);
                    this.f.setTextSize(1, 14.0f);
                    this.f.setLineSpacing(bm.M(2.0f), 1.0f);
                    this.f.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
                    this.f.setText(kh6.M0(2131745739, null));
                    bxbVar.addView(this.f, k1f.t(-2, -2, 49, 0, 0, 0, 25));
                    this.f.setOnClickListener(new View.OnClickListener(this) {
                        public final fgc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b32 = r2;
                            fgc fgcVar = this.b;
                            switch (b32) {
                                case 0:
                                    fgcVar.H0();
                                    return;
                                case 1:
                                    byte b4 = fgcVar.P;
                                    fgcVar.N = true;
                                    TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                                    EditTextBoldCursor editTextBoldCursor32 = fgcVar.n;
                                    if (transformationMethod == null) {
                                        editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                        lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                            fgcVar.g0[3].L(-1);
                                            ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                            ia9 ia9Var = fgcVar.g0[3];
                                            if (animatedDrawable != ia9Var) {
                                                fgcVar.a.setAnimation(ia9Var);
                                                fgcVar.g0[3].J(18, false, false);
                                            }
                                            fgcVar.a.d();
                                        }
                                    } else {
                                        editTextBoldCursor32.setTransformationMethod(null);
                                        lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                            fgcVar.g0[3].L(18);
                                            ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                            ia9 ia9Var2 = fgcVar.g0[3];
                                            if (animatedDrawable2 != ia9Var2) {
                                                fgcVar.a.setAnimation(ia9Var2);
                                            }
                                            fgcVar.g0[3].P(false, 0.0f);
                                            fgcVar.a.d();
                                        }
                                    }
                                    EditTextBoldCursor editTextBoldCursor22 = fgcVar.n;
                                    editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                    fgcVar.N = false;
                                    return;
                                case 2:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                                    String M0 = kh6.M0(2131745756, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M0;
                                    deVar.U = kh6.M0(2131745737, null);
                                    fgcVar.showDialog(deVar);
                                    return;
                                case 3:
                                    fgcVar.n0();
                                    return;
                                case 4:
                                    if (fgcVar.h.getAlpha() >= 0.5f) {
                                        byte b5 = fgcVar.P;
                                        if (b5 == 0) {
                                            fgcVar.C0();
                                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                            tL_auth_recoverPassword.code = fgcVar.b0;
                                            fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                            return;
                                        } else if (b5 == 3) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                            String M02 = kh6.M0(2131742306, null);
                                            de deVar2 = alertDialog$Builder2.a;
                                            deVar2.U = M02;
                                            deVar2.S = kh6.M0(2131742307, null);
                                            alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                            fgcVar.showDialog(deVar2);
                                            TextView textView22 = (TextView) deVar2.d(-1);
                                            if (textView22 != null) {
                                                lxb.X(textView22, nwb.q7, null);
                                                return;
                                            }
                                            return;
                                        } else if (b5 == 2) {
                                            fgcVar.F0();
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                case 5:
                                    if (fgcVar.P == 8) {
                                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                        twoStepVerificationActivity.X = true;
                                        twoStepVerificationActivity.J = fgcVar.V;
                                        twoStepVerificationActivity.K = false;
                                        twoStepVerificationActivity.Y = fgcVar.H;
                                        fgcVar.presentFragment(twoStepVerificationActivity, true);
                                        qb6 qb6Var = fgcVar.k0;
                                        if (qb6Var != null) {
                                            bm.f3(qb6Var);
                                            fgcVar.k0 = null;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    fgcVar.H0();
                                    return;
                            }
                        }
                    });
                }
                this.fragmentView = dgcVar;
                k91 k91Var = new k91(this, context);
                this.E = k91Var;
                k91Var.setAlpha(0.0f);
                dgcVar.addView(this.E);
                dgcVar.addView(this.actionBar);
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                this.M = radialProgressView;
                radialProgressView.setSize(bm.M(20.0f));
                this.M.setAlpha(0.0f);
                this.M.setScaleX(0.1f);
                this.M.setScaleY(0.1f);
                this.M.setProgressColor(nwb.x0(null, nwb.l6, false));
                rcbVar.addView(this.M, k1f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                break;
            case 6:
            case 7:
            case 9:
                u8 u8Var = new u8(this, context, (byte) 1);
                u8Var.setOnTouchListener(new kzb((byte) 3));
                u8Var.addView(this.actionBar);
                u8Var.addView(this.a);
                u8Var.addView(this.c);
                u8Var.addView(this.d);
                u8Var.addView(this.b);
                this.fragmentView = u8Var;
            default:
                c = 5;
                break;
        }
        lxb.h(nwb.d6, null, this.fragmentView);
        String str = "";
        switch (b2) {
            case 0:
            case 1:
                int i9 = 2131746079;
                if (this.V.has_password) {
                    this.actionBar.setTitle(kh6.M0(2131746877, null));
                    this.c.setText(kh6.M0(2131746877, null));
                } else {
                    if (b2 == 0) {
                        i2 = 2131751663;
                    } else {
                        i2 = 2131746079;
                    }
                    String M0 = kh6.M0(i2, null);
                    this.actionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.b0)) {
                    this.h.setVisibility(0);
                    this.h.setText(kh6.M0(2131742308, null));
                }
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                c28 c28Var2 = this.s;
                if (b2 == 0) {
                    i3 = 2131751074;
                } else {
                    i3 = 2131746079;
                }
                c28Var2.setText(kh6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor4 = this.n;
                if (b2 == 0) {
                    i9 = 2131751074;
                }
                editTextBoldCursor4.setContentDescription(kh6.M0(i9, null));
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
                bm.W3(this.F, false, 0.1f, true, false);
                ia9[] ia9VarArr = new ia9[7];
                this.g0 = ia9VarArr;
                ia9VarArr[0] = new ia9(2131624308, bm.M(120.0f), bm.M(120.0f), true, null);
                this.g0[1] = new ia9(2131624309, bm.M(120.0f), bm.M(120.0f), true, null);
                this.g0[2] = new ia9(2131624301, bm.M(120.0f), bm.M(120.0f), true, null);
                this.g0[3] = new ia9(2131624310, bm.M(120.0f), bm.M(120.0f), true, null);
                this.g0[4] = new ia9(2131624307, bm.M(120.0f), bm.M(120.0f), true, null);
                this.g0[c] = new ia9(2131624306, bm.M(120.0f), bm.M(120.0f), true, null);
                this.g0[6] = new ia9(2131624311, bm.M(120.0f), bm.M(120.0f), true, null);
                ia9 ia9Var = this.g0[6];
                ia9Var.h = true;
                ia9Var.L(19);
                this.g0[2].O(97, this.j0);
                K0(true);
                if (b2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    vfc vfcVar = this.h0;
                    if (vfcVar != null) {
                        bm.r(vfcVar);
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
                this.actionBar.setTitle(kh6.M0(2131747110, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.h.setVisibility(0);
                this.h.setText(kh6.M0(2131742308, null));
                this.c.setText(kh6.M0(2131747110, null));
                this.d.setText(kh6.M0(2131747109, null));
                this.d.setVisibility(0);
                this.s.setText(kh6.M0(2131747108, null));
                this.n.setContentDescription(kh6.M0(2131747108, null));
                this.n.setImeOptions(268435461);
                this.w.setVisibility(8);
                this.a.f(2131624303, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 3:
                this.actionBar.setTitle(kh6.M0(2131746010, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                if (!this.a0) {
                    this.h.setVisibility(0);
                    this.h.setAlpha(0.0f);
                    r12 = 0;
                    this.h.setText(kh6.M0(2131742308, null));
                } else {
                    r12 = 0;
                }
                this.c.setText(kh6.M0(2131746010, r12));
                this.d.setText(kh6.M0(2131746011, r12));
                this.d.setVisibility(0);
                this.s.setText(kh6.M0(2131747042, r12));
                this.n.setContentDescription(kh6.M0(2131747042, r12));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.w.setVisibility(8);
                this.a.f(2131624302, 120, 120, r12);
                this.a.d();
                b = 0;
                break;
            case 4:
                this.actionBar.setTitle(kh6.M0(2131747103, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(kh6.M0(2131747103, null));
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
                    valueOf.setSpan(new gvb(obj2, 0), indexOf, i11, 0);
                } else {
                    r10 = 0;
                }
                dya dyaVar2 = this.d;
                String M02 = kh6.M0(2131745743, null);
                CharSequence[] charSequenceArr = new CharSequence[1];
                charSequenceArr[r10] = valueOf;
                dyaVar2.setText(bm.n0(M02, charSequenceArr));
                this.d.setVisibility(r10);
                this.d0.e(r10, r10);
                this.x.setVisibility(r10);
                this.a.f(2131624305, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 5:
                this.actionBar.setTitle(kh6.M0(2131743207, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(kh6.M0(2131743207, null));
                this.s.setVisibility(8);
                this.f0.setVisibility(0);
                dya dyaVar3 = this.d;
                String str3 = this.V.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                dyaVar3.setText(kh6.a0("EmailPasswordConfirmText2", null, 2131751157, str));
                this.d.setVisibility(0);
                this.d0.e(false, false);
                this.h.setVisibility(0);
                this.h.setGravity(17);
                ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).bottomMargin = 0;
                this.h.setText(kh6.M0(2131745784, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final fgc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b32 = r2;
                        fgc fgcVar = this.b;
                        switch (b32) {
                            case 0:
                                fgcVar.H0();
                                return;
                            case 1:
                                byte b4 = fgcVar.P;
                                fgcVar.N = true;
                                TransformationMethod transformationMethod = fgcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor32 = fgcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    lxb.s(fgcVar.F, nwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                        fgcVar.g0[3].L(-1);
                                        ia9 animatedDrawable = fgcVar.a.getAnimatedDrawable();
                                        ia9 ia9Var2 = fgcVar.g0[3];
                                        if (animatedDrawable != ia9Var2) {
                                            fgcVar.a.setAnimation(ia9Var2);
                                            fgcVar.g0[3].J(18, false, false);
                                        }
                                        fgcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor32.setTransformationMethod(null);
                                    lxb.s(fgcVar.F, nwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && fgcVar.n.length() > 0 && fgcVar.n.hasFocus()) {
                                        fgcVar.g0[3].L(18);
                                        ia9 animatedDrawable2 = fgcVar.a.getAnimatedDrawable();
                                        ia9 ia9Var22 = fgcVar.g0[3];
                                        if (animatedDrawable2 != ia9Var22) {
                                            fgcVar.a.setAnimation(ia9Var22);
                                        }
                                        fgcVar.g0[3].P(false, 0.0f);
                                        fgcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = fgcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                fgcVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder.j(kh6.M0(2131745781, null), new wfc(fgcVar, (byte) 1));
                                String M03 = kh6.M0(2131745756, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M03;
                                deVar.U = kh6.M0(2131745737, null);
                                fgcVar.showDialog(deVar);
                                return;
                            case 3:
                                fgcVar.n0();
                                return;
                            case 4:
                                if (fgcVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = fgcVar.P;
                                    if (b5 == 0) {
                                        fgcVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = fgcVar.b0;
                                        fgcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new xfc(fgcVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fgcVar.getParentActivity());
                                        String M022 = kh6.M0(2131742306, null);
                                        de deVar2 = alertDialog$Builder2.a;
                                        deVar2.U = M022;
                                        deVar2.S = kh6.M0(2131742307, null);
                                        alertDialog$Builder2.j(kh6.M0(2131742308, null), new wfc(fgcVar, (byte) 2));
                                        alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                        fgcVar.showDialog(deVar2);
                                        TextView textView22 = (TextView) deVar2.d(-1);
                                        if (textView22 != null) {
                                            lxb.X(textView22, nwb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        fgcVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (fgcVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = fgcVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = fgcVar.H;
                                    fgcVar.presentFragment(twoStepVerificationActivity, true);
                                    qb6 qb6Var = fgcVar.k0;
                                    if (qb6Var != null) {
                                        bm.f3(qb6Var);
                                        fgcVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                fgcVar.H0();
                                return;
                        }
                    }
                });
                this.x.setVisibility(0);
                this.a.f(2131624305, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 6:
                this.c.setText(kh6.M0(2131743519, null));
                this.d.setText(kh6.M0(2131745212, null));
                this.b.setText(kh6.M0(2131743521, null));
                this.d.setVisibility(0);
                this.a.f(2131624304, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            case 7:
                this.c.setText(kh6.M0(2131743523, null));
                this.d.setText(kh6.M0(2131743522, null));
                if (this.Z) {
                    this.b.setText(kh6.M0(2131743525, null));
                } else {
                    boolean z3 = this.I;
                    TextView textView6 = this.b;
                    if (z3) {
                        textView6.setText(kh6.M0(2131751729, null));
                    } else {
                        textView6.setText(kh6.M0(2131743524, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624352, 160, 160, null);
                this.a.d();
                b = 0;
                break;
            case 8:
                this.actionBar.setTitle(kh6.M0(2131746883, null));
                this.c.setText(kh6.M0(2131746883, null));
                this.d.setText(kh6.M0(2131752118, null));
                this.d.setVisibility(0);
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.e.setText(kh6.M0(2131750544, null));
                lxb.X(this.e, nwb.o6, null);
                this.s.setText(kh6.M0(2131748461, null));
                this.n.setContentDescription(kh6.M0(2131748461, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624358, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 9:
                this.c.setText(kh6.M0(2131752117, null));
                this.d.setText(kh6.M0(2131752116, null));
                this.b.setText(kh6.M0(2131752119, null));
                this.d.setVisibility(0);
                this.a.f(2131624357, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            default:
                b = 0;
                break;
        }
        EditTextBoldCursor editTextBoldCursor6 = this.n;
        if (editTextBoldCursor6 != null) {
            editTextBoldCursor6.addTextChangedListener(new bgc(this, b));
        }
        return this.fragmentView;
    }

    @Override
    public final boolean finishFragment(boolean z) {
        for (e eVar : getParentLayout().getFragmentStack()) {
            if (eVar != this && (eVar instanceof fgc)) {
                ((smc) ((fgc) eVar).c0.b).b = true;
            }
        }
        return super.finishFragment(z);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        arrayList.add(new nxb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D6));
        arrayList.add(new nxb(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H6));
        arrayList.add(new nxb(this.n, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.n, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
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
        if (vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d) {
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
            yk6 yk6Var = this.x;
            nm2[] nm2VarArr = yk6Var.f;
            if (i < nm2VarArr.length) {
                nm2 nm2Var = nm2VarArr[i];
                nm2Var.postDelayed(new i68(nm2Var, (byte) 1), i * 75);
                i++;
            } else {
                yk6Var.postDelayed(new rqb(this, runnable, (byte) 26), (nm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean m0() {
        byte b = this.P;
        if ((b == 5 || b == 4) && !bm.R1()) {
            Point point = bm.q;
            if (point.x < point.y && !bm.D1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new wg2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131745783, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = kh6.M0(2131743519, null);
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        showDialog(deVar);
    }

    public final void o0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        dv7.f(this.currentAccount).k(dv7.r0, new Object[0]);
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
            if (b == 2 && bm.P1()) {
                this.a.setVisibility(8);
            } else if (b != 6 && b != 9 && b != 7) {
                la9 la9Var = this.a;
                Point point = bm.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                la9Var.setVisibility(i);
            }
        }
        t73 t73Var = this.f0;
        if (t73Var != null) {
            if (!m0()) {
                i2 = 8;
            }
            t73Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.O = false;
        vfc vfcVar = this.h0;
        if (vfcVar != null) {
            bm.r(vfcVar);
            this.h0 = null;
        }
        if (this.g0 != null) {
            int i = 0;
            while (true) {
                ia9[] ia9VarArr = this.g0;
                if (i >= ia9VarArr.length) {
                    break;
                }
                ia9VarArr[i].y(false);
                i++;
            }
            this.g0 = null;
        }
        bm.B2(getParentActivity(), this.classGuid);
        if (m0()) {
            bm.C2(getParentActivity(), this.classGuid);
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
        bm.Y2(getParentActivity(), this.classGuid);
        if (m0()) {
            bm.Z2(getParentActivity(), this.classGuid);
            bm.w1(this.fragmentView);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ibc ibcVar = this.e0;
            if (ibcVar != null) {
                ibcVar.setColor(nwb.x0(null, nwb.O9, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            int x0 = nwb.x0(null, nwb.l6, false);
            RadialProgressView radialProgressView = this.M;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(x0);
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                bm.g3(new vfc(this, (byte) 2), 200L);
            }
            yk6 yk6Var = this.x;
            if (yk6Var != null && yk6Var.getVisibility() == 0) {
                bm.g3(new vfc(this, (byte) 3), 200L);
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            if (!TwoStepVerificationActivity.b0(password, false)) {
                dk.u0(getParentActivity(), kh6.M0(2131743408, null), true);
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
                        dv7.f(this.currentAccount).k(dv7.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.O) {
                B0();
                H0();
            }
            dv7.f(this.currentAccount).k(dv7.s0, this.V);
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.f0(password);
            dv7.f(this.currentAccount).k(dv7.s0, this.V);
            H0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new xfc(this, (byte) 4), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(kh6.M0(2131752115, null));
            lxb.X(this.d, nwb.p7, null);
            E0(this.s, this.n, true);
            M0(false);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = kh6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = kh6.G(intValue / 60, "Minutes", new Object[0]);
            }
            L0(kh6.M0(2131689472, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
        } else {
            L0(kh6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void s0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.V.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = b0a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        u0b u0bVar = new u0b(this, bArr2, (byte) 20);
        TL_account.Password password = this.V;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = b0a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                u0bVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, u0bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        u0bVar.run(null, tL_error2);
    }

    public final void t0(String str) {
        fgc fgcVar = new fgc(this.currentAccount, 0, this.V);
        fgcVar.I = this.I;
        fgcVar.K.addAll(this.K);
        fgcVar.K.add(this);
        fgcVar.b0 = str;
        fgcVar.H = this.H;
        presentFragment(fgcVar, true);
    }

    public final void u0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        dv7 f = dv7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password = this.V;
        f.k(dv7.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.S, this.R, null, this.Q);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.V;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.A0(password2, this.W, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        dv7.f(this.currentAccount).k(dv7.s0, this.V);
        qb6 qb6Var = this.k0;
        if (qb6Var != null) {
            bm.f3(qb6Var);
            this.k0 = null;
        }
    }

    public final void v0() {
        if (this.V.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(kh6.M0(2131747497, null), new wfc(this, (byte) 4));
            boolean z = this.V.has_recovery;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.U = kh6.M0(2131742305, null);
            } else {
                deVar.U = kh6.M0(2131742304, null);
            }
            deVar.S = kh6.M0(2131742289, null);
            Dialog showDialog = showDialog(deVar);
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
        fgc fgcVar = new fgc(7, password);
        fgcVar.I = this.I;
        fgcVar.I0(this.W, this.X, this.Y, this.a0);
        fgcVar.K.addAll(arrayList);
        fgcVar.Z = this.Z;
        fgcVar.H = this.H;
        presentFragment(fgcVar, true);
        dv7 f = dv7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password2 = this.V;
        f.k(dv7.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.S, this.R, null, this.Q);
        dv7.f(this.currentAccount).k(dv7.s0, this.V);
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
            dv7.f(this.currentAccount).k(dv7.t0, new Object[0]);
            qb6 qb6Var = this.k0;
            if (qb6Var != null) {
                bm.f3(qb6Var);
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
            dv7.f(this.currentAccount).k(dv7.s0, this.V);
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
        dv7.f(this.currentAccount).k(dv7.s0, this.V);
        qb6 qb6Var = this.k0;
        if (qb6Var != null) {
            bm.f3(qb6Var);
            this.k0 = null;
        }
    }

    public final void z0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ca1((byte) 11, this, z), 8);
            return;
        }
        B0();
        int i = dv7.r0;
        ArrayList arrayList = this.K;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                int i2 = dv7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    dv7.f(this.currentAccount).k(dv7.t0, new Object[0]);
                    dv7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.V.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(kh6.M0(2131747497, null), new v7a(this, bArr, (byte) 17));
                        de deVar = alertDialog$Builder.a;
                        if (str == null && (password = this.V) != null && password.has_password) {
                            deVar.U = kh6.M0(2131742304, null);
                        } else {
                            deVar.U = kh6.M0(2131742295, null);
                        }
                        deVar.S = kh6.M0(2131742289, null);
                        Dialog showDialog = showDialog(deVar);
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
                        dv7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    fgc fgcVar = new fgc(7, this.V);
                    fgcVar.I = this.I;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.W;
                    }
                    fgcVar.I0(bArr3, this.X, this.Y, this.a0);
                    fgcVar.Z = this.Z;
                    fgcVar.H = this.H;
                    presentFragment(fgcVar, true);
                    dv7.f(this.currentAccount).k(i2, this.V);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                L0(kh6.M0(2131689472, null), kh6.M0(2131747111, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                L0(kh6.M0(2131689472, null), kh6.M0(2131751158, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = kh6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                }
                L0(kh6.M0(2131689472, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
            } else {
                L0(kh6.M0(2131689472, null), tL_error.text);
            }
        } else {
            dv7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            dv7 f = dv7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.V;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.S;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.R, str2, this.Q);
            TL_account.Password password4 = this.V;
            password4.email_unconfirmed_pattern = this.S;
            fgc fgcVar2 = new fgc(5, password4);
            fgcVar2.I = this.I;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.W;
            }
            fgcVar2.I0(bArr2, this.X, this.Y, this.a0);
            fgcVar2.Z = this.Z;
            fgcVar2.H = this.H;
            presentFragment(fgcVar2, true);
        }
    }

    public void G0() {
    }

    @Override
    public final void finishFragment() {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle k = lu2.k("afterSignup", true);
            cp6 cp6Var = new cp6();
            cp6Var.t0(k);
            presentFragment(cp6Var, true);
            return;
        }
        super.finishFragment();
    }

    public fgc(int i, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new vfc(this, (byte) 0);
        this.j0 = new vfc(this, (byte) 1);
        this.P = i;
        this.V = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new xfc(this, (byte) 0), 10);
            return;
        }
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
