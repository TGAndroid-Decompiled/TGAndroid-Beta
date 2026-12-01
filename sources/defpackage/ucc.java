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
public class ucc extends e {
    public m81 E;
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
    public w69 a;
    public boolean a0;
    public TextView b;
    public String b0;
    public TextView c;
    public is9 c0;
    public sua d;
    public xr4 d0;
    public TextView e;
    public b8c e0;
    public TextView f;
    public q63 f0;
    public t69[] g0;
    public TextView h;
    public kcc h0;
    public final Runnable i0;
    public final Runnable j0;
    public z86 k0;
    public EditTextBoldCursor n;
    public EditTextBoldCursor r;
    public sy7 s;
    public sy7 w;
    public ii6 x;
    public tcc y;

    public ucc(int i, int i2, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new kcc(this, (byte) 0);
        this.j0 = new kcc(this, (byte) 1);
        this.currentAccount = i;
        this.P = i2;
        this.V = password;
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.V == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new mcc(this, (byte) 0), 10);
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
                    tL_inputCheckPasswordSRP = yw9.d(this.W, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                updatepasswordsettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] h1 = gl.h1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.V.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = h1;
                bArr = yw9.c(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = h1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        jh2 jh2Var = new jh2(this, z, bArr, str, passwordinputsettings, (byte) 5);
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
                    byte[] b = yw9.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        jh2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, jh2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            jh2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, jh2Var, 10);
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
        rl2[] rl2VarArr;
        for (rl2 rl2Var : this.x.f) {
            rl2Var.setText("");
            rl2Var.A(1.0f);
        }
        this.x.f[0].requestFocus();
        gl.B3(8.0f, this.x, new kcc(this, (byte) 6));
    }

    public final void E0(sy7 sy7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        gl.B3(5.0f, sy7Var, null);
    }

    public final void F0() {
        TL_account.Password password = this.V;
        if (!password.has_recovery) {
            ucc uccVar = new ucc(this.currentAccount, 3, password);
            uccVar.I = this.I;
            uccVar.I0(this.W, this.X, this.Y, this.a0);
            uccVar.Q = this.Q;
            uccVar.R = this.R;
            ArrayList arrayList = this.K;
            ArrayList arrayList2 = uccVar.K;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            uccVar.Z = this.Z;
            uccVar.H = this.H;
            presentFragment(uccVar);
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
                        gl.B3(5.0f, this.s, null);
                        try {
                            this.s.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), ue6.M0(2131747163, null), 0).show();
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.P == 0) {
                            i = 1;
                        }
                        ucc uccVar = new ucc(i2, i, this.V);
                        uccVar.I = this.I;
                        uccVar.Q = this.n.getText().toString();
                        uccVar.I0(this.W, this.X, this.Y, this.a0);
                        uccVar.b0 = this.b0;
                        uccVar.K.addAll(this.K);
                        uccVar.K.add(this);
                        uccVar.Z = this.Z;
                        uccVar.H = this.H;
                        presentFragment(uccVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.R = obj;
                    if (obj.equalsIgnoreCase(this.Q)) {
                        try {
                            Toast.makeText(getParentActivity(), ue6.M0(2131747165, null), 0).show();
                        } catch (Exception e2) {
                            zd4.g(e2, true);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new gxa(this, code, (byte) 19), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.x.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new mcc(this, (byte) 2), 10);
                    C0();
                    return;
                case 6:
                    TL_account.Password password = this.V;
                    if (password == null) {
                        C0();
                        this.O = true;
                        return;
                    }
                    ucc uccVar2 = new ucc(this.currentAccount, 0, password);
                    uccVar2.I = this.I;
                    uccVar2.Z = this.Z;
                    uccVar2.H = this.H;
                    presentFragment(uccVar2, true);
                    return;
                case 7:
                    if (this.Z) {
                        finishFragment();
                        return;
                    } else if (this.I) {
                        Bundle l = et2.l("afterSignup", true);
                        lm6 lm6Var = new lm6();
                        lm6Var.t0(l);
                        presentFragment(lm6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.A0(this.V, this.W, this.X, this.Y);
                        twoStepVerificationActivity.Y = this.H;
                        presentFragment(twoStepVerificationActivity, true);
                        z86 z86Var = this.k0;
                        if (z86Var != null) {
                            gl.d3(z86Var);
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
                    byte[] h1 = gl.h1(obj3);
                    C0();
                    Utilities.e.c(new ncc(this, h1, (byte) 0));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new mcc(this, (byte) 3));
            return;
        }
        String str = this.Q;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            dgc.h(this.currentAccount).t();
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
        Utilities.e.c(new ge7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void K0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ucc.K0(boolean):void");
    }

    public final void L0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        showDialog(hdVar);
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
        this.J.addListener(new d6a((byte) 12, this, z));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void N0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131742496, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.G(this.H, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ue6.M0(2131743578, null), null);
        alertDialog$Builder.g(ue6.M0(2131750546, null), new lcc(this, (byte) 0));
        cub.X((TextView) alertDialog$Builder.o().c(-2), etb.q7, null);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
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
        int i4 = etb.G6;
        cub.l(aVar, 5, i4, null);
        cub.l(this.actionBar, 1, i4, null);
        cub.l(this.actionBar, 3, etb.u8, null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new rcc(this));
        byte b2 = this.P;
        if (b2 == 5) {
            this.actionBar.x().a(0, 2131231250).g(1, ue6.M0(2131754943, null));
        }
        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
        this.d0 = xr4Var;
        this.c0 = new is9(xr4Var);
        this.d0.setOnClickListener(new View.OnClickListener(this) {
            public final ucc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                ucc uccVar = this.b;
                switch (b3) {
                    case 0:
                        uccVar.H0();
                        return;
                    case 1:
                        byte b4 = uccVar.P;
                        uccVar.N = true;
                        TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = uccVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(-1);
                                t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                t69 t69Var = uccVar.g0[3];
                                if (animatedDrawable != t69Var) {
                                    uccVar.a.setAnimation(t69Var);
                                    uccVar.g0[3].I(18, false, false);
                                }
                                uccVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(18);
                                t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                t69 t69Var2 = uccVar.g0[3];
                                if (animatedDrawable2 != t69Var2) {
                                    uccVar.a.setAnimation(t69Var2);
                                }
                                uccVar.g0[3].O(false, 0.0f);
                                uccVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = uccVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        uccVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                        String M0 = ue6.M0(2131745810, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131745791, null);
                        uccVar.showDialog(hdVar);
                        return;
                    case 3:
                        uccVar.n0();
                        return;
                    case 4:
                        if (uccVar.h.getAlpha() >= 0.5f) {
                            byte b5 = uccVar.P;
                            if (b5 == 0) {
                                uccVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = uccVar.b0;
                                uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                String M02 = ue6.M0(2131742363, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = ue6.M0(2131742364, null);
                                alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                uccVar.showDialog(hdVar2);
                                TextView textView = (TextView) hdVar2.c(-1);
                                if (textView != null) {
                                    cub.X(textView, etb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                uccVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (uccVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = uccVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = uccVar.H;
                            uccVar.presentFragment(twoStepVerificationActivity, true);
                            z86 z86Var = uccVar.k0;
                            if (z86Var != null) {
                                gl.d3(z86Var);
                                uccVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uccVar.H0();
                        return;
                }
            }
        });
        b8c b8cVar = new b8c(context);
        this.e0 = b8cVar;
        b8cVar.setTransformType(1);
        this.e0.setProgress(0.0f);
        this.e0.setColor(etb.w0(null, etb.O9, false));
        this.e0.setDrawBackground(false);
        this.d0.setContentDescription(ue6.M0(2131747971, null));
        this.d0.addView(this.e0, vxe.e(56, 56, 17));
        this.d0.a(this.e0);
        TextView textView = new TextView(context);
        this.h = textView;
        cub.X(textView, etb.o6, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(19);
        this.h.setVisibility(8);
        is9.b(this.h);
        this.h.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final ucc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                ucc uccVar = this.b;
                switch (b3) {
                    case 0:
                        uccVar.H0();
                        return;
                    case 1:
                        byte b4 = uccVar.P;
                        uccVar.N = true;
                        TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = uccVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(-1);
                                t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                t69 t69Var = uccVar.g0[3];
                                if (animatedDrawable != t69Var) {
                                    uccVar.a.setAnimation(t69Var);
                                    uccVar.g0[3].I(18, false, false);
                                }
                                uccVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(18);
                                t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                t69 t69Var2 = uccVar.g0[3];
                                if (animatedDrawable2 != t69Var2) {
                                    uccVar.a.setAnimation(t69Var2);
                                }
                                uccVar.g0[3].O(false, 0.0f);
                                uccVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = uccVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        uccVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                        String M0 = ue6.M0(2131745810, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131745791, null);
                        uccVar.showDialog(hdVar);
                        return;
                    case 3:
                        uccVar.n0();
                        return;
                    case 4:
                        if (uccVar.h.getAlpha() >= 0.5f) {
                            byte b5 = uccVar.P;
                            if (b5 == 0) {
                                uccVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = uccVar.b0;
                                uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                String M02 = ue6.M0(2131742363, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = ue6.M0(2131742364, null);
                                alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                uccVar.showDialog(hdVar2);
                                TextView textView2 = (TextView) hdVar2.c(-1);
                                if (textView2 != null) {
                                    cub.X(textView2, etb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                uccVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (uccVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = uccVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = uccVar.H;
                            uccVar.presentFragment(twoStepVerificationActivity, true);
                            z86 z86Var = uccVar.k0;
                            if (z86Var != null) {
                                gl.d3(z86Var);
                                uccVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uccVar.H0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (b2 == 2 && gl.N1()) {
            this.a.setVisibility(8);
        } else if (b2 != 6 && b2 != 9 && b2 != 7) {
            w69 w69Var = this.a;
            Point point = gl.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            w69Var.setVisibility(i);
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        cub.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.c.setTextSize(1, 24.0f);
        sua suaVar = new sua(context);
        this.d = suaVar;
        int i5 = etb.D6;
        cub.X(suaVar, i5, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(gl.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        TextView textView3 = new TextView(context);
        this.e = textView3;
        cub.X(textView3, i5, null);
        this.e.setGravity(1);
        this.e.setTextSize(1, 14.0f);
        this.e.setLineSpacing(gl.M(2.0f), 1.0f);
        this.e.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.e.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final ucc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                ucc uccVar = this.b;
                switch (b3) {
                    case 0:
                        uccVar.H0();
                        return;
                    case 1:
                        byte b4 = uccVar.P;
                        uccVar.N = true;
                        TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = uccVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(-1);
                                t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                t69 t69Var = uccVar.g0[3];
                                if (animatedDrawable != t69Var) {
                                    uccVar.a.setAnimation(t69Var);
                                    uccVar.g0[3].I(18, false, false);
                                }
                                uccVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(18);
                                t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                t69 t69Var2 = uccVar.g0[3];
                                if (animatedDrawable2 != t69Var2) {
                                    uccVar.a.setAnimation(t69Var2);
                                }
                                uccVar.g0[3].O(false, 0.0f);
                                uccVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = uccVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        uccVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                        String M0 = ue6.M0(2131745810, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131745791, null);
                        uccVar.showDialog(hdVar);
                        return;
                    case 3:
                        uccVar.n0();
                        return;
                    case 4:
                        if (uccVar.h.getAlpha() >= 0.5f) {
                            byte b5 = uccVar.P;
                            if (b5 == 0) {
                                uccVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = uccVar.b0;
                                uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                String M02 = ue6.M0(2131742363, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = ue6.M0(2131742364, null);
                                alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                uccVar.showDialog(hdVar2);
                                TextView textView22 = (TextView) hdVar2.c(-1);
                                if (textView22 != null) {
                                    cub.X(textView22, etb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                uccVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (uccVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = uccVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = uccVar.H;
                            uccVar.presentFragment(twoStepVerificationActivity, true);
                            z86 z86Var = uccVar.k0;
                            if (z86Var != null) {
                                gl.d3(z86Var);
                                uccVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uccVar.H0();
                        return;
                }
            }
        });
        TextView textView4 = new TextView(context);
        this.b = textView4;
        textView4.setMinWidth(gl.M(220.0f));
        this.b.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.b.setGravity(17);
        cub.X(this.b, etb.Ji, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(gl.o());
        this.b.setBackground(wsb.f(etb.Fi, 24.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final ucc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                ucc uccVar = this.b;
                switch (b3) {
                    case 0:
                        uccVar.H0();
                        return;
                    case 1:
                        byte b4 = uccVar.P;
                        uccVar.N = true;
                        TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = uccVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(-1);
                                t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                t69 t69Var = uccVar.g0[3];
                                if (animatedDrawable != t69Var) {
                                    uccVar.a.setAnimation(t69Var);
                                    uccVar.g0[3].I(18, false, false);
                                }
                                uccVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                uccVar.g0[3].K(18);
                                t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                t69 t69Var2 = uccVar.g0[3];
                                if (animatedDrawable2 != t69Var2) {
                                    uccVar.a.setAnimation(t69Var2);
                                }
                                uccVar.g0[3].O(false, 0.0f);
                                uccVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = uccVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        uccVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                        String M0 = ue6.M0(2131745810, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131745791, null);
                        uccVar.showDialog(hdVar);
                        return;
                    case 3:
                        uccVar.n0();
                        return;
                    case 4:
                        if (uccVar.h.getAlpha() >= 0.5f) {
                            byte b5 = uccVar.P;
                            if (b5 == 0) {
                                uccVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = uccVar.b0;
                                uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                String M02 = ue6.M0(2131742363, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = ue6.M0(2131742364, null);
                                alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                uccVar.showDialog(hdVar2);
                                TextView textView22 = (TextView) hdVar2.c(-1);
                                if (textView22 != null) {
                                    cub.X(textView22, etb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                uccVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (uccVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = uccVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = uccVar.H;
                            uccVar.presentFragment(twoStepVerificationActivity, true);
                            z86 z86Var = uccVar.k0;
                            if (z86Var != null) {
                                gl.d3(z86Var);
                                uccVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uccVar.H0();
                        return;
                }
            }
        });
        if (b2 != 6 && b2 != 7 && b2 != 9) {
            this.c.setTypeface(gl.o());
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
                idb idbVar = new idb((byte) 6, context, this);
                x28 x28Var = new x28(this, context, idbVar, (byte) 1);
                x28Var.addView(idbVar);
                scc sccVar = new scc(this, context, x28Var);
                tcc tccVar = new tcc(this, context);
                this.y = tccVar;
                tccVar.setVerticalScrollBarEnabled(false);
                idbVar.addView(this.y, vxe.c(-1.0f, -1));
                idbVar.addView(this.h, vxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                idbVar.addView(this.d0, xr4.b());
                sccVar.addView(x28Var, vxe.c(-1.0f, -1));
                stb stbVar = new stb((byte) 22, context, this);
                stbVar.setOrientation(1);
                this.y.addView(stbVar, vxe.x(-1, -1, 51));
                stbVar.addView(this.a, vxe.t(-2, -2, 49, 0, 69, 0, 0));
                stbVar.addView(this.c, vxe.t(-2, -2, 49, 0, 8, 0, 0));
                stbVar.addView(this.d, vxe.t(-2, -2, 49, 0, 9, 0, 0));
                sy7 sy7Var = new sy7(context, null);
                this.s = sy7Var;
                sy7Var.b(1.0f, 1.0f, false);
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.n = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                int M = gl.M(16.0f);
                this.n.setPadding(M, M, M, M);
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                int i6 = etb.l6;
                cub.v(editTextBoldCursor2, i6, null);
                cub.X(this.n, i4, null);
                this.n.setBackground(null);
                this.n.setMaxLines(1);
                this.n.setLines(1);
                this.n.setGravity(3);
                this.n.setCursorSize(gl.M(20.0f));
                this.n.setSingleLine(true);
                this.n.setCursorWidth(1.5f);
                this.n.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final ucc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i7, KeyEvent keyEvent) {
                        byte b3 = r2;
                        ucc uccVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                uccVar.H0();
                                return true;
                            default:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                if (uccVar.w.getVisibility() == 0) {
                                    uccVar.r.requestFocus();
                                } else {
                                    uccVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.s.e(this.n);
                this.n.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final ucc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        ucc uccVar = this.b;
                        switch (b3) {
                            case 0:
                                sy7 sy7Var2 = uccVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                sy7Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    uccVar.f0.setEditText((EditText) view);
                                    uccVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                sy7 sy7Var3 = uccVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                sy7Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.addView(this.n, vxe.l(1.0f, 0, -2));
                c7 c7Var = new c7((byte) 4, context, this);
                this.F = c7Var;
                c7Var.setImageResource(2131232232);
                this.F.setScaleType(scaleType);
                this.F.setContentDescription(ue6.M0(2131743577, null));
                c7 c7Var2 = this.F;
                int i7 = etb.i6;
                cub.R(c7Var2, etb.f0(etb.w0(null, i7, false), 1, -1), null, cub.M(i7), null);
                cub.s(this.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                gl.U3(this.F, false, 0.1f, true, false);
                this.F.setOnClickListener(new View.OnClickListener(this) {
                    public final ucc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        ucc uccVar = this.b;
                        switch (b3) {
                            case 0:
                                uccVar.H0();
                                return;
                            case 1:
                                byte b4 = uccVar.P;
                                uccVar.N = true;
                                TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor3 = uccVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor3.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                        uccVar.g0[3].K(-1);
                                        t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                        t69 t69Var = uccVar.g0[3];
                                        if (animatedDrawable != t69Var) {
                                            uccVar.a.setAnimation(t69Var);
                                            uccVar.g0[3].I(18, false, false);
                                        }
                                        uccVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor3.setTransformationMethod(null);
                                    cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                        uccVar.g0[3].K(18);
                                        t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                        t69 t69Var2 = uccVar.g0[3];
                                        if (animatedDrawable2 != t69Var2) {
                                            uccVar.a.setAnimation(t69Var2);
                                        }
                                        uccVar.g0[3].O(false, 0.0f);
                                        uccVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = uccVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                uccVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                                String M0 = ue6.M0(2131745810, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131745791, null);
                                uccVar.showDialog(hdVar);
                                return;
                            case 3:
                                uccVar.n0();
                                return;
                            case 4:
                                if (uccVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = uccVar.P;
                                    if (b5 == 0) {
                                        uccVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = uccVar.b0;
                                        uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                        String M02 = ue6.M0(2131742363, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.U = M02;
                                        hdVar2.S = ue6.M0(2131742364, null);
                                        alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                        alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                        uccVar.showDialog(hdVar2);
                                        TextView textView22 = (TextView) hdVar2.c(-1);
                                        if (textView22 != null) {
                                            cub.X(textView22, etb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        uccVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (uccVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = uccVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = uccVar.H;
                                    uccVar.presentFragment(twoStepVerificationActivity, true);
                                    z86 z86Var = uccVar.k0;
                                    if (z86Var != null) {
                                        gl.d3(z86Var);
                                        uccVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                uccVar.H0();
                                return;
                        }
                    }
                });
                linearLayout.addView(this.F, vxe.t(24, 24, 16, 0, 0, 16, 0));
                this.n.addTextChangedListener(new qcc(this, (byte) 1));
                this.s.addView(linearLayout, vxe.c(-2.0f, -1));
                stbVar.addView(this.s, vxe.d(-1, -2.0f, 49, 24.0f, 32.0f, 24.0f, 32.0f));
                this.w = new sy7(context, null);
                EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor3;
                editTextBoldCursor3.setTextSize(1, 18.0f);
                int M2 = gl.M(16.0f);
                this.r.setPadding(M2, M2, M2, M2);
                cub.v(this.r, i6, null);
                cub.X(this.r, i4, null);
                this.r.setBackground(null);
                this.r.setMaxLines(1);
                this.r.setLines(1);
                this.r.setGravity(3);
                this.r.setCursorSize(gl.M(20.0f));
                this.r.setSingleLine(true);
                this.r.setCursorWidth(1.5f);
                this.r.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final ucc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i72, KeyEvent keyEvent) {
                        byte b3 = r2;
                        ucc uccVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                uccVar.H0();
                                return true;
                            default:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                if (uccVar.w.getVisibility() == 0) {
                                    uccVar.r.requestFocus();
                                } else {
                                    uccVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.w.e(this.r);
                this.r.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final ucc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        ucc uccVar = this.b;
                        switch (b3) {
                            case 0:
                                sy7 sy7Var2 = uccVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                sy7Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    uccVar.f0.setEditText((EditText) view);
                                    uccVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                sy7 sy7Var3 = uccVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                sy7Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                this.w.addView(this.r, vxe.c(-2.0f, -1));
                stbVar.addView(this.w, vxe.d(-1, -2.0f, 49, 24.0f, 16.0f, 24.0f, 0.0f));
                this.w.setVisibility(8);
                q63 q63Var = new q63(context);
                this.f0 = q63Var;
                q63Var.setVisibility(8);
                x28Var.addView(this.f0);
                ii6 ii6Var = new ii6((byte) 3, context, this);
                this.x = ii6Var;
                final byte b3 = 1;
                ii6Var.b(6, 1);
                rl2[] rl2VarArr = this.x.f;
                int length = rl2VarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    rl2 rl2Var = rl2VarArr[i8];
                    rl2Var.setShowSoftInputOnFocusCompat(m0() ^ b3);
                    rl2Var.addTextChangedListener(new ti1(this));
                    rl2Var.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                        public final ucc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFocusChange(View view, boolean z3) {
                            byte b32 = b3;
                            float f = 0.0f;
                            ucc uccVar = this.b;
                            switch (b32) {
                                case 0:
                                    sy7 sy7Var2 = uccVar.w;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    sy7Var2.b(f, f, true);
                                    return;
                                case 1:
                                    if (z3) {
                                        uccVar.f0.setEditText((EditText) view);
                                        uccVar.f0.setDispatchBackWhenEmpty(true);
                                        return;
                                    }
                                    return;
                                default:
                                    sy7 sy7Var3 = uccVar.s;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    sy7Var3.b(f, f, true);
                                    return;
                            }
                        }
                    });
                    i8++;
                    b3 = 1;
                }
                this.x.setVisibility(8);
                stbVar.addView(this.x, vxe.t(-2, -2, 1, 0, 32, 0, 0));
                FrameLayout frameLayout = new FrameLayout(context);
                stbVar.addView(frameLayout, vxe.t(-1, -2, 51, 0, 36, 0, 22));
                frameLayout.addView(this.e, vxe.e(-2, -2, 49));
                if (b2 == 4) {
                    TextView textView5 = new TextView(context);
                    this.f = textView5;
                    cub.X(textView5, etb.J6, null);
                    this.f.setGravity(1);
                    this.f.setTextSize(1, 14.0f);
                    this.f.setLineSpacing(gl.M(2.0f), 1.0f);
                    this.f.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                    this.f.setText(ue6.M0(2131745793, null));
                    stbVar.addView(this.f, vxe.t(-2, -2, 49, 0, 0, 0, 25));
                    this.f.setOnClickListener(new View.OnClickListener(this) {
                        public final ucc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b32 = r2;
                            ucc uccVar = this.b;
                            switch (b32) {
                                case 0:
                                    uccVar.H0();
                                    return;
                                case 1:
                                    byte b4 = uccVar.P;
                                    uccVar.N = true;
                                    TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                                    EditTextBoldCursor editTextBoldCursor32 = uccVar.n;
                                    if (transformationMethod == null) {
                                        editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                        cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                            uccVar.g0[3].K(-1);
                                            t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                            t69 t69Var = uccVar.g0[3];
                                            if (animatedDrawable != t69Var) {
                                                uccVar.a.setAnimation(t69Var);
                                                uccVar.g0[3].I(18, false, false);
                                            }
                                            uccVar.a.d();
                                        }
                                    } else {
                                        editTextBoldCursor32.setTransformationMethod(null);
                                        cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                            uccVar.g0[3].K(18);
                                            t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                            t69 t69Var2 = uccVar.g0[3];
                                            if (animatedDrawable2 != t69Var2) {
                                                uccVar.a.setAnimation(t69Var2);
                                            }
                                            uccVar.g0[3].O(false, 0.0f);
                                            uccVar.a.d();
                                        }
                                    }
                                    EditTextBoldCursor editTextBoldCursor22 = uccVar.n;
                                    editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                    uccVar.N = false;
                                    return;
                                case 2:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                                    String M0 = ue6.M0(2131745810, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = ue6.M0(2131745791, null);
                                    uccVar.showDialog(hdVar);
                                    return;
                                case 3:
                                    uccVar.n0();
                                    return;
                                case 4:
                                    if (uccVar.h.getAlpha() >= 0.5f) {
                                        byte b5 = uccVar.P;
                                        if (b5 == 0) {
                                            uccVar.C0();
                                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                            tL_auth_recoverPassword.code = uccVar.b0;
                                            uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                            return;
                                        } else if (b5 == 3) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                            String M02 = ue6.M0(2131742363, null);
                                            hd hdVar2 = alertDialog$Builder2.a;
                                            hdVar2.U = M02;
                                            hdVar2.S = ue6.M0(2131742364, null);
                                            alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                            alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                            uccVar.showDialog(hdVar2);
                                            TextView textView22 = (TextView) hdVar2.c(-1);
                                            if (textView22 != null) {
                                                cub.X(textView22, etb.q7, null);
                                                return;
                                            }
                                            return;
                                        } else if (b5 == 2) {
                                            uccVar.F0();
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                case 5:
                                    if (uccVar.P == 8) {
                                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                        twoStepVerificationActivity.X = true;
                                        twoStepVerificationActivity.J = uccVar.V;
                                        twoStepVerificationActivity.K = false;
                                        twoStepVerificationActivity.Y = uccVar.H;
                                        uccVar.presentFragment(twoStepVerificationActivity, true);
                                        z86 z86Var = uccVar.k0;
                                        if (z86Var != null) {
                                            gl.d3(z86Var);
                                            uccVar.k0 = null;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    uccVar.H0();
                                    return;
                            }
                        }
                    });
                }
                this.fragmentView = sccVar;
                m81 m81Var = new m81(this, context);
                this.E = m81Var;
                m81Var.setAlpha(0.0f);
                sccVar.addView(this.E);
                sccVar.addView(this.actionBar);
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                this.M = radialProgressView;
                radialProgressView.setSize(gl.M(20.0f));
                this.M.setAlpha(0.0f);
                this.M.setScaleX(0.1f);
                this.M.setScaleY(0.1f);
                this.M.setProgressColor(etb.w0(null, etb.l6, false));
                idbVar.addView(this.M, vxe.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                break;
            case 6:
            case 7:
            case 9:
                s8 s8Var = new s8(this, context, (byte) 1);
                s8Var.setOnTouchListener(new awb((byte) 3));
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
        cub.h(etb.d6, null, this.fragmentView);
        String str = "";
        switch (b2) {
            case 0:
            case 1:
                int i9 = 2131746130;
                if (this.V.has_password) {
                    this.actionBar.setTitle(ue6.M0(2131746928, null));
                    this.c.setText(ue6.M0(2131746928, null));
                } else {
                    if (b2 == 0) {
                        i2 = 2131751662;
                    } else {
                        i2 = 2131746130;
                    }
                    String M0 = ue6.M0(i2, null);
                    this.actionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.b0)) {
                    this.h.setVisibility(0);
                    this.h.setText(ue6.M0(2131742365, null));
                }
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                sy7 sy7Var2 = this.s;
                if (b2 == 0) {
                    i3 = 2131751073;
                } else {
                    i3 = 2131746130;
                }
                sy7Var2.setText(ue6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor4 = this.n;
                if (b2 == 0) {
                    i9 = 2131751073;
                }
                editTextBoldCursor4.setContentDescription(ue6.M0(i9, null));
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
                gl.U3(this.F, false, 0.1f, true, false);
                t69[] t69VarArr = new t69[7];
                this.g0 = t69VarArr;
                t69VarArr[0] = new t69(2131624307, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[1] = new t69(2131624308, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[2] = new t69(2131624300, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[3] = new t69(2131624309, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[4] = new t69(2131624306, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[c] = new t69(2131624305, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[6] = new t69(2131624310, gl.M(120.0f), gl.M(120.0f), true, null);
                t69 t69Var = this.g0[6];
                t69Var.h = true;
                t69Var.K(19);
                this.g0[2].N(97, this.j0);
                K0(true);
                if (b2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    kcc kccVar = this.h0;
                    if (kccVar != null) {
                        gl.r(kccVar);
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
                this.actionBar.setTitle(ue6.M0(2131747161, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.h.setVisibility(0);
                this.h.setText(ue6.M0(2131742365, null));
                this.c.setText(ue6.M0(2131747161, null));
                this.d.setText(ue6.M0(2131747160, null));
                this.d.setVisibility(0);
                this.s.setText(ue6.M0(2131747159, null));
                this.n.setContentDescription(ue6.M0(2131747159, null));
                this.n.setImeOptions(268435461);
                this.w.setVisibility(8);
                this.a.f(2131624302, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 3:
                this.actionBar.setTitle(ue6.M0(2131746061, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                if (!this.a0) {
                    this.h.setVisibility(0);
                    this.h.setAlpha(0.0f);
                    r12 = 0;
                    this.h.setText(ue6.M0(2131742365, null));
                } else {
                    r12 = 0;
                }
                this.c.setText(ue6.M0(2131746061, r12));
                this.d.setText(ue6.M0(2131746062, r12));
                this.d.setVisibility(0);
                this.s.setText(ue6.M0(2131747093, r12));
                this.n.setContentDescription(ue6.M0(2131747093, r12));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.w.setVisibility(8);
                this.a.f(2131624301, 120, 120, r12);
                this.a.d();
                b = 0;
                break;
            case 4:
                this.actionBar.setTitle(ue6.M0(2131747154, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(ue6.M0(2131747154, null));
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
                    valueOf.setSpan(new xrb(obj2, 0), indexOf, i11, 0);
                } else {
                    r10 = 0;
                }
                sua suaVar2 = this.d;
                String M02 = ue6.M0(2131745797, null);
                CharSequence[] charSequenceArr = new CharSequence[1];
                charSequenceArr[r10] = valueOf;
                suaVar2.setText(gl.n0(M02, charSequenceArr));
                this.d.setVisibility(r10);
                this.d0.e(r10, r10);
                this.x.setVisibility(r10);
                this.a.f(2131624304, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 5:
                this.actionBar.setTitle(ue6.M0(2131743264, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(ue6.M0(2131743264, null));
                this.s.setVisibility(8);
                this.f0.setVisibility(0);
                sua suaVar3 = this.d;
                String str3 = this.V.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                suaVar3.setText(ue6.a0("EmailPasswordConfirmText2", null, 2131751156, str));
                this.d.setVisibility(0);
                this.d0.e(false, false);
                this.h.setVisibility(0);
                this.h.setGravity(17);
                ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).bottomMargin = 0;
                this.h.setText(ue6.M0(2131745838, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final ucc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b32 = r2;
                        ucc uccVar = this.b;
                        switch (b32) {
                            case 0:
                                uccVar.H0();
                                return;
                            case 1:
                                byte b4 = uccVar.P;
                                uccVar.N = true;
                                TransformationMethod transformationMethod = uccVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor32 = uccVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    cub.s(uccVar.F, etb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                        uccVar.g0[3].K(-1);
                                        t69 animatedDrawable = uccVar.a.getAnimatedDrawable();
                                        t69 t69Var2 = uccVar.g0[3];
                                        if (animatedDrawable != t69Var2) {
                                            uccVar.a.setAnimation(t69Var2);
                                            uccVar.g0[3].I(18, false, false);
                                        }
                                        uccVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor32.setTransformationMethod(null);
                                    cub.s(uccVar.F, etb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && uccVar.n.length() > 0 && uccVar.n.hasFocus()) {
                                        uccVar.g0[3].K(18);
                                        t69 animatedDrawable2 = uccVar.a.getAnimatedDrawable();
                                        t69 t69Var22 = uccVar.g0[3];
                                        if (animatedDrawable2 != t69Var22) {
                                            uccVar.a.setAnimation(t69Var22);
                                        }
                                        uccVar.g0[3].O(false, 0.0f);
                                        uccVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = uccVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                uccVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131745835, null), new lcc(uccVar, (byte) 1));
                                String M03 = ue6.M0(2131745810, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M03;
                                hdVar.U = ue6.M0(2131745791, null);
                                uccVar.showDialog(hdVar);
                                return;
                            case 3:
                                uccVar.n0();
                                return;
                            case 4:
                                if (uccVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = uccVar.P;
                                    if (b5 == 0) {
                                        uccVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = uccVar.b0;
                                        uccVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new mcc(uccVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(uccVar.getParentActivity());
                                        String M022 = ue6.M0(2131742363, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.U = M022;
                                        hdVar2.S = ue6.M0(2131742364, null);
                                        alertDialog$Builder2.j(ue6.M0(2131742365, null), new lcc(uccVar, (byte) 2));
                                        alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                        uccVar.showDialog(hdVar2);
                                        TextView textView22 = (TextView) hdVar2.c(-1);
                                        if (textView22 != null) {
                                            cub.X(textView22, etb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        uccVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (uccVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = uccVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = uccVar.H;
                                    uccVar.presentFragment(twoStepVerificationActivity, true);
                                    z86 z86Var = uccVar.k0;
                                    if (z86Var != null) {
                                        gl.d3(z86Var);
                                        uccVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                uccVar.H0();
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
                this.c.setText(ue6.M0(2131743576, null));
                this.d.setText(ue6.M0(2131745266, null));
                this.b.setText(ue6.M0(2131743578, null));
                this.d.setVisibility(0);
                this.a.f(2131624303, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            case 7:
                this.c.setText(ue6.M0(2131743580, null));
                this.d.setText(ue6.M0(2131743579, null));
                if (this.Z) {
                    this.b.setText(ue6.M0(2131743582, null));
                } else {
                    boolean z3 = this.I;
                    TextView textView6 = this.b;
                    if (z3) {
                        textView6.setText(ue6.M0(2131751728, null));
                    } else {
                        textView6.setText(ue6.M0(2131743581, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624351, 160, 160, null);
                this.a.d();
                b = 0;
                break;
            case 8:
                this.actionBar.setTitle(ue6.M0(2131746934, null));
                this.c.setText(ue6.M0(2131746934, null));
                this.d.setText(ue6.M0(2131752117, null));
                this.d.setVisibility(0);
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.e.setText(ue6.M0(2131750543, null));
                cub.X(this.e, etb.o6, null);
                this.s.setText(ue6.M0(2131748472, null));
                this.n.setContentDescription(ue6.M0(2131748472, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624357, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 9:
                this.c.setText(ue6.M0(2131752116, null));
                this.d.setText(ue6.M0(2131752115, null));
                this.b.setText(ue6.M0(2131752118, null));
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
            editTextBoldCursor6.addTextChangedListener(new qcc(this, b));
        }
        return this.fragmentView;
    }

    @Override
    public final boolean finishFragment(boolean z) {
        for (e eVar : getParentLayout().getFragmentStack()) {
            if (eVar != this && (eVar instanceof ucc)) {
                ((ijc) ((ucc) eVar).c0.b).b = true;
            }
        }
        return super.finishFragment(z);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.a7));
        arrayList.add(new eub(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D6));
        arrayList.add(new eub(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.H6));
        arrayList.add(new eub(this.n, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.n, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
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
        if (yn2.h(etb.w0(null, etb.d6, true)) > 0.699999988079071d) {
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
            ii6 ii6Var = this.x;
            rl2[] rl2VarArr = ii6Var.f;
            if (i < rl2VarArr.length) {
                rl2 rl2Var = rl2VarArr[i];
                rl2Var.postDelayed(new w28(rl2Var, (byte) 1), i * 75);
                i++;
            } else {
                ii6Var.postDelayed(new j9c(this, runnable, (byte) 5), (rl2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean m0() {
        byte b = this.P;
        if ((b == 5 || b == 4) && !gl.P1()) {
            Point point = gl.q;
            if (point.x < point.y && !gl.B1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new ag2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131745837, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = ue6.M0(2131743576, null);
        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
        showDialog(hdVar);
    }

    public final void o0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        or7.f(this.currentAccount).k(or7.p0, new Object[0]);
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
            if (b == 2 && gl.N1()) {
                this.a.setVisibility(8);
            } else if (b != 6 && b != 9 && b != 7) {
                w69 w69Var = this.a;
                Point point = gl.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                w69Var.setVisibility(i);
            }
        }
        q63 q63Var = this.f0;
        if (q63Var != null) {
            if (!m0()) {
                i2 = 8;
            }
            q63Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.O = false;
        kcc kccVar = this.h0;
        if (kccVar != null) {
            gl.r(kccVar);
            this.h0 = null;
        }
        if (this.g0 != null) {
            int i = 0;
            while (true) {
                t69[] t69VarArr = this.g0;
                if (i >= t69VarArr.length) {
                    break;
                }
                t69VarArr[i].x(false);
                i++;
            }
            this.g0 = null;
        }
        gl.z2(getParentActivity(), this.classGuid);
        if (m0()) {
            gl.A2(getParentActivity(), this.classGuid);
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
        gl.W2(getParentActivity(), this.classGuid);
        if (m0()) {
            gl.X2(getParentActivity(), this.classGuid);
            gl.u1(this.fragmentView);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            b8c b8cVar = this.e0;
            if (b8cVar != null) {
                b8cVar.setColor(etb.w0(null, etb.O9, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            int w0 = etb.w0(null, etb.l6, false);
            RadialProgressView radialProgressView = this.M;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(w0);
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                gl.e3(new kcc(this, (byte) 2), 200L);
            }
            ii6 ii6Var = this.x;
            if (ii6Var != null && ii6Var.getVisibility() == 0) {
                gl.e3(new kcc(this, (byte) 3), 200L);
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            if (!TwoStepVerificationActivity.b0(password, false)) {
                ij.u0(getParentActivity(), ue6.M0(2131743465, null), true);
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
                        or7.f(this.currentAccount).k(or7.p0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.O) {
                B0();
                H0();
            }
            or7.f(this.currentAccount).k(or7.q0, this.V);
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.f0(password);
            or7.f(this.currentAccount).k(or7.q0, this.V);
            H0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new mcc(this, (byte) 4), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(ue6.M0(2131752114, null));
            cub.X(this.d, etb.p7, null);
            E0(this.s, this.n, true);
            M0(false);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = ue6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ue6.G(intValue / 60, "Minutes", new Object[0]);
            }
            L0(ue6.M0(2131689472, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            L0(ue6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void s0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.V.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = yw9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        gxa gxaVar = new gxa(this, bArr2, (byte) 20);
        TL_account.Password password = this.V;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = yw9.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                gxaVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, gxaVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        gxaVar.run(null, tL_error2);
    }

    public final void t0(String str) {
        ucc uccVar = new ucc(this.currentAccount, 0, this.V);
        uccVar.I = this.I;
        uccVar.K.addAll(this.K);
        uccVar.K.add(this);
        uccVar.b0 = str;
        uccVar.H = this.H;
        presentFragment(uccVar, true);
    }

    public final void u0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        or7 f = or7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password = this.V;
        f.k(or7.p0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.S, this.R, null, this.Q);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.V;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.A0(password2, this.W, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        or7.f(this.currentAccount).k(or7.q0, this.V);
        z86 z86Var = this.k0;
        if (z86Var != null) {
            gl.d3(z86Var);
            this.k0 = null;
        }
    }

    public final void v0() {
        if (this.V.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ue6.M0(2131747548, null), new lcc(this, (byte) 4));
            boolean z = this.V.has_recovery;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.U = ue6.M0(2131742362, null);
            } else {
                hdVar.U = ue6.M0(2131742361, null);
            }
            hdVar.S = ue6.M0(2131742346, null);
            Dialog showDialog = showDialog(hdVar);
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
        ucc uccVar = new ucc(7, password);
        uccVar.I = this.I;
        uccVar.I0(this.W, this.X, this.Y, this.a0);
        uccVar.K.addAll(arrayList);
        uccVar.Z = this.Z;
        uccVar.H = this.H;
        presentFragment(uccVar, true);
        or7 f = or7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password2 = this.V;
        f.k(or7.p0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.S, this.R, null, this.Q);
        or7.f(this.currentAccount).k(or7.q0, this.V);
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
            or7.f(this.currentAccount).k(or7.r0, new Object[0]);
            z86 z86Var = this.k0;
            if (z86Var != null) {
                gl.d3(z86Var);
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
            or7.f(this.currentAccount).k(or7.q0, this.V);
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
        or7.f(this.currentAccount).k(or7.q0, this.V);
        z86 z86Var = this.k0;
        if (z86Var != null) {
            gl.d3(z86Var);
            this.k0 = null;
        }
    }

    public final void z0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new e91((byte) 11, this, z), 8);
            return;
        }
        B0();
        int i = or7.p0;
        ArrayList arrayList = this.K;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                int i2 = or7.q0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    or7.f(this.currentAccount).k(or7.r0, new Object[0]);
                    or7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.V.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(ue6.M0(2131747548, null), new u1a(this, bArr, (byte) 17));
                        hd hdVar = alertDialog$Builder.a;
                        if (str == null && (password = this.V) != null && password.has_password) {
                            hdVar.U = ue6.M0(2131742361, null);
                        } else {
                            hdVar.U = ue6.M0(2131742352, null);
                        }
                        hdVar.S = ue6.M0(2131742346, null);
                        Dialog showDialog = showDialog(hdVar);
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
                        or7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    ucc uccVar = new ucc(7, this.V);
                    uccVar.I = this.I;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.W;
                    }
                    uccVar.I0(bArr3, this.X, this.Y, this.a0);
                    uccVar.Z = this.Z;
                    uccVar.H = this.H;
                    presentFragment(uccVar, true);
                    or7.f(this.currentAccount).k(i2, this.V);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                L0(ue6.M0(2131689472, null), ue6.M0(2131747162, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                L0(ue6.M0(2131689472, null), ue6.M0(2131751157, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ue6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ue6.G(intValue / 60, "Minutes", new Object[0]);
                }
                L0(ue6.M0(2131689472, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
            } else {
                L0(ue6.M0(2131689472, null), tL_error.text);
            }
        } else {
            or7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            or7 f = or7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.V;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.S;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.R, str2, this.Q);
            TL_account.Password password4 = this.V;
            password4.email_unconfirmed_pattern = this.S;
            ucc uccVar2 = new ucc(5, password4);
            uccVar2.I = this.I;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.W;
            }
            uccVar2.I0(bArr2, this.X, this.Y, this.a0);
            uccVar2.Z = this.Z;
            uccVar2.H = this.H;
            presentFragment(uccVar2, true);
        }
    }

    public void G0() {
    }

    @Override
    public final void finishFragment() {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle l = et2.l("afterSignup", true);
            lm6 lm6Var = new lm6();
            lm6Var.t0(l);
            presentFragment(lm6Var, true);
            return;
        }
        super.finishFragment();
    }

    public ucc(int i, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new kcc(this, (byte) 0);
        this.j0 = new kcc(this, (byte) 1);
        this.P = i;
        this.V = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new mcc(this, (byte) 0), 10);
            return;
        }
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
