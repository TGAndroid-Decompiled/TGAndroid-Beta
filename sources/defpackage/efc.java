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
public class efc extends e {
    public z81 E;
    public d7 F;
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
    public x89 a;
    public boolean a0;
    public TextView b;
    public String b0;
    public TextView c;
    public du9 c0;
    public ywa d;
    public at4 d0;
    public TextView e;
    public iac e0;
    public TextView f;
    public j73 f0;
    public u89[] g0;
    public TextView h;
    public uec h0;
    public final Runnable i0;
    public final Runnable j0;
    public fa6 k0;
    public EditTextBoldCursor n;
    public EditTextBoldCursor r;
    public q08 s;
    public q08 w;
    public oj6 x;
    public dfc y;

    public efc(int i, int i2, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new uec(this, (byte) 0);
        this.j0 = new uec(this, (byte) 1);
        this.currentAccount = i;
        this.P = i2;
        this.V = password;
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.V == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new wec(this, (byte) 0), 10);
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
                    tL_inputCheckPasswordSRP = vy9.d(this.W, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                updatepasswordsettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] i1 = pl.i1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.V.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = i1;
                bArr = vy9.c(i1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = i1;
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
                    byte[] b = vy9.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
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
        pl.C3(8.0f, this.x, new uec(this, (byte) 6));
    }

    public final void E0(q08 q08Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        pl.C3(5.0f, q08Var, null);
    }

    public final void F0() {
        TL_account.Password password = this.V;
        if (!password.has_recovery) {
            efc efcVar = new efc(this.currentAccount, 3, password);
            efcVar.I = this.I;
            efcVar.I0(this.W, this.X, this.Y, this.a0);
            efcVar.Q = this.Q;
            efcVar.R = this.R;
            ArrayList arrayList = this.K;
            ArrayList arrayList2 = efcVar.K;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            efcVar.Z = this.Z;
            efcVar.H = this.H;
            presentFragment(efcVar);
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
                        pl.C3(5.0f, this.s, null);
                        try {
                            this.s.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), ag6.M0(2131747120, null), 0).show();
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.P == 0) {
                            i = 1;
                        }
                        efc efcVar = new efc(i2, i, this.V);
                        efcVar.I = this.I;
                        efcVar.Q = this.n.getText().toString();
                        efcVar.I0(this.W, this.X, this.Y, this.a0);
                        efcVar.b0 = this.b0;
                        efcVar.K.addAll(this.K);
                        efcVar.K.add(this);
                        efcVar.Z = this.Z;
                        efcVar.H = this.H;
                        presentFragment(efcVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.R = obj;
                    if (obj.equalsIgnoreCase(this.Q)) {
                        try {
                            Toast.makeText(getParentActivity(), ag6.M0(2131747122, null), 0).show();
                        } catch (Exception e2) {
                            ef4.g(e2, true);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new oza(this, code, (byte) 19), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.x.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new wec(this, (byte) 2), 10);
                    C0();
                    return;
                case 6:
                    TL_account.Password password = this.V;
                    if (password == null) {
                        C0();
                        this.O = true;
                        return;
                    }
                    efc efcVar2 = new efc(this.currentAccount, 0, password);
                    efcVar2.I = this.I;
                    efcVar2.Z = this.Z;
                    efcVar2.H = this.H;
                    presentFragment(efcVar2, true);
                    return;
                case 7:
                    if (this.Z) {
                        finishFragment();
                        return;
                    } else if (this.I) {
                        Bundle l = zt2.l("afterSignup", true);
                        qn6 qn6Var = new qn6();
                        qn6Var.t0(l);
                        presentFragment(qn6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.A0(this.V, this.W, this.X, this.Y);
                        twoStepVerificationActivity.Y = this.H;
                        presentFragment(twoStepVerificationActivity, true);
                        fa6 fa6Var = this.k0;
                        if (fa6Var != null) {
                            pl.e3(fa6Var);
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
                    byte[] i1 = pl.i1(obj3);
                    C0();
                    Utilities.e.b(new xec(this, i1, (byte) 0));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new wec(this, (byte) 3));
            return;
        }
        String str = this.Q;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            nic.h(this.currentAccount).t();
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
        Utilities.e.b(new kf7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void K0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.efc.K0(boolean):void");
    }

    public final void L0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = str2;
        showDialog(qdVar);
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
        this.J.addListener(new b8a((byte) 12, this, z));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void N0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ag6.M0(2131742447, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.G(this.H, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ag6.M0(2131743529, null), null);
        alertDialog$Builder.g(ag6.M0(2131750546, null), new vec(this, (byte) 0));
        jwb.X((TextView) alertDialog$Builder.o().c(-2), lvb.q7, null);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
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
        int i4 = lvb.G6;
        jwb.l(aVar, 5, i4, null);
        jwb.l(this.actionBar, 1, i4, null);
        jwb.l(this.actionBar, 3, lvb.u8, null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new bfc(this));
        byte b2 = this.P;
        if (b2 == 5) {
            this.actionBar.w().a(0, 2131231250).g(1, ag6.M0(2131754943, null));
        }
        at4 at4Var = new at4(this.resourceProvider, context, false);
        this.d0 = at4Var;
        this.c0 = new du9(at4Var);
        this.d0.setOnClickListener(new View.OnClickListener(this) {
            public final efc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                efc efcVar = this.b;
                switch (b3) {
                    case 0:
                        efcVar.H0();
                        return;
                    case 1:
                        byte b4 = efcVar.P;
                        efcVar.N = true;
                        TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = efcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(-1);
                                u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                u89 u89Var = efcVar.g0[3];
                                if (animatedDrawable != u89Var) {
                                    efcVar.a.setAnimation(u89Var);
                                    efcVar.g0[3].J(18, false, false);
                                }
                                efcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(18);
                                u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                u89 u89Var2 = efcVar.g0[3];
                                if (animatedDrawable2 != u89Var2) {
                                    efcVar.a.setAnimation(u89Var2);
                                }
                                efcVar.g0[3].P(false, 0.0f);
                                efcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = efcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        efcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                        String M0 = ag6.M0(2131745764, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131745745, null);
                        efcVar.showDialog(qdVar);
                        return;
                    case 3:
                        efcVar.n0();
                        return;
                    case 4:
                        if (efcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = efcVar.P;
                            if (b5 == 0) {
                                efcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = efcVar.b0;
                                efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                String M02 = ag6.M0(2131742314, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.U = M02;
                                qdVar2.S = ag6.M0(2131742315, null);
                                alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                efcVar.showDialog(qdVar2);
                                TextView textView = (TextView) qdVar2.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                efcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (efcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = efcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = efcVar.H;
                            efcVar.presentFragment(twoStepVerificationActivity, true);
                            fa6 fa6Var = efcVar.k0;
                            if (fa6Var != null) {
                                pl.e3(fa6Var);
                                efcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        efcVar.H0();
                        return;
                }
            }
        });
        iac iacVar = new iac(context);
        this.e0 = iacVar;
        iacVar.setTransformType(1);
        this.e0.setProgress(0.0f);
        this.e0.setColor(lvb.w0(null, lvb.O9, false));
        this.e0.setDrawBackground(false);
        this.d0.setContentDescription(ag6.M0(2131747928, null));
        this.d0.addView(this.e0, j0f.e(56, 56, 17));
        this.d0.a(this.e0);
        TextView textView = new TextView(context);
        this.h = textView;
        jwb.X(textView, lvb.o6, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(19);
        this.h.setVisibility(8);
        du9.d(this.h);
        this.h.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final efc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                efc efcVar = this.b;
                switch (b3) {
                    case 0:
                        efcVar.H0();
                        return;
                    case 1:
                        byte b4 = efcVar.P;
                        efcVar.N = true;
                        TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = efcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(-1);
                                u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                u89 u89Var = efcVar.g0[3];
                                if (animatedDrawable != u89Var) {
                                    efcVar.a.setAnimation(u89Var);
                                    efcVar.g0[3].J(18, false, false);
                                }
                                efcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(18);
                                u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                u89 u89Var2 = efcVar.g0[3];
                                if (animatedDrawable2 != u89Var2) {
                                    efcVar.a.setAnimation(u89Var2);
                                }
                                efcVar.g0[3].P(false, 0.0f);
                                efcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = efcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        efcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                        String M0 = ag6.M0(2131745764, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131745745, null);
                        efcVar.showDialog(qdVar);
                        return;
                    case 3:
                        efcVar.n0();
                        return;
                    case 4:
                        if (efcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = efcVar.P;
                            if (b5 == 0) {
                                efcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = efcVar.b0;
                                efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                String M02 = ag6.M0(2131742314, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.U = M02;
                                qdVar2.S = ag6.M0(2131742315, null);
                                alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                efcVar.showDialog(qdVar2);
                                TextView textView2 = (TextView) qdVar2.c(-1);
                                if (textView2 != null) {
                                    jwb.X(textView2, lvb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                efcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (efcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = efcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = efcVar.H;
                            efcVar.presentFragment(twoStepVerificationActivity, true);
                            fa6 fa6Var = efcVar.k0;
                            if (fa6Var != null) {
                                pl.e3(fa6Var);
                                efcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        efcVar.H0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        if (b2 == 2 && pl.O1()) {
            this.a.setVisibility(8);
        } else if (b2 != 6 && b2 != 9 && b2 != 7) {
            x89 x89Var = this.a;
            Point point = pl.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            x89Var.setVisibility(i);
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        jwb.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.c.setTextSize(1, 24.0f);
        ywa ywaVar = new ywa(context);
        this.d = ywaVar;
        int i5 = lvb.D6;
        jwb.X(ywaVar, i5, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(pl.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        TextView textView3 = new TextView(context);
        this.e = textView3;
        jwb.X(textView3, i5, null);
        this.e.setGravity(1);
        this.e.setTextSize(1, 14.0f);
        this.e.setLineSpacing(pl.M(2.0f), 1.0f);
        this.e.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.e.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final efc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                efc efcVar = this.b;
                switch (b3) {
                    case 0:
                        efcVar.H0();
                        return;
                    case 1:
                        byte b4 = efcVar.P;
                        efcVar.N = true;
                        TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = efcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(-1);
                                u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                u89 u89Var = efcVar.g0[3];
                                if (animatedDrawable != u89Var) {
                                    efcVar.a.setAnimation(u89Var);
                                    efcVar.g0[3].J(18, false, false);
                                }
                                efcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(18);
                                u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                u89 u89Var2 = efcVar.g0[3];
                                if (animatedDrawable2 != u89Var2) {
                                    efcVar.a.setAnimation(u89Var2);
                                }
                                efcVar.g0[3].P(false, 0.0f);
                                efcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = efcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        efcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                        String M0 = ag6.M0(2131745764, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131745745, null);
                        efcVar.showDialog(qdVar);
                        return;
                    case 3:
                        efcVar.n0();
                        return;
                    case 4:
                        if (efcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = efcVar.P;
                            if (b5 == 0) {
                                efcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = efcVar.b0;
                                efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                String M02 = ag6.M0(2131742314, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.U = M02;
                                qdVar2.S = ag6.M0(2131742315, null);
                                alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                efcVar.showDialog(qdVar2);
                                TextView textView22 = (TextView) qdVar2.c(-1);
                                if (textView22 != null) {
                                    jwb.X(textView22, lvb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                efcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (efcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = efcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = efcVar.H;
                            efcVar.presentFragment(twoStepVerificationActivity, true);
                            fa6 fa6Var = efcVar.k0;
                            if (fa6Var != null) {
                                pl.e3(fa6Var);
                                efcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        efcVar.H0();
                        return;
                }
            }
        });
        TextView textView4 = new TextView(context);
        this.b = textView4;
        textView4.setMinWidth(pl.M(220.0f));
        this.b.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        this.b.setGravity(17);
        jwb.X(this.b, lvb.Ji, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(pl.o());
        this.b.setBackground(dvb.f(lvb.Fi, 24.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final efc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                efc efcVar = this.b;
                switch (b3) {
                    case 0:
                        efcVar.H0();
                        return;
                    case 1:
                        byte b4 = efcVar.P;
                        efcVar.N = true;
                        TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = efcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(-1);
                                u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                u89 u89Var = efcVar.g0[3];
                                if (animatedDrawable != u89Var) {
                                    efcVar.a.setAnimation(u89Var);
                                    efcVar.g0[3].J(18, false, false);
                                }
                                efcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                efcVar.g0[3].L(18);
                                u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                u89 u89Var2 = efcVar.g0[3];
                                if (animatedDrawable2 != u89Var2) {
                                    efcVar.a.setAnimation(u89Var2);
                                }
                                efcVar.g0[3].P(false, 0.0f);
                                efcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = efcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        efcVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                        String M0 = ag6.M0(2131745764, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131745745, null);
                        efcVar.showDialog(qdVar);
                        return;
                    case 3:
                        efcVar.n0();
                        return;
                    case 4:
                        if (efcVar.h.getAlpha() >= 0.5f) {
                            byte b5 = efcVar.P;
                            if (b5 == 0) {
                                efcVar.C0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = efcVar.b0;
                                efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                String M02 = ag6.M0(2131742314, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.U = M02;
                                qdVar2.S = ag6.M0(2131742315, null);
                                alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                efcVar.showDialog(qdVar2);
                                TextView textView22 = (TextView) qdVar2.c(-1);
                                if (textView22 != null) {
                                    jwb.X(textView22, lvb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                efcVar.F0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (efcVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = efcVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = efcVar.H;
                            efcVar.presentFragment(twoStepVerificationActivity, true);
                            fa6 fa6Var = efcVar.k0;
                            if (fa6Var != null) {
                                pl.e3(fa6Var);
                                efcVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        efcVar.H0();
                        return;
                }
            }
        });
        if (b2 != 6 && b2 != 7 && b2 != 9) {
            this.c.setTypeface(pl.o());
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
                qfb qfbVar = new qfb((byte) 6, context, this);
                v48 v48Var = new v48(this, context, qfbVar, (byte) 1);
                v48Var.addView(qfbVar);
                cfc cfcVar = new cfc(this, context, v48Var);
                dfc dfcVar = new dfc(this, context);
                this.y = dfcVar;
                dfcVar.setVerticalScrollBarEnabled(false);
                qfbVar.addView(this.y, j0f.c(-1.0f, -1));
                qfbVar.addView(this.h, j0f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                qfbVar.addView(this.d0, at4.b());
                cfcVar.addView(v48Var, j0f.c(-1.0f, -1));
                zvb zvbVar = new zvb((byte) 22, context, this);
                zvbVar.setOrientation(1);
                this.y.addView(zvbVar, j0f.x(-1, -1, 51));
                zvbVar.addView(this.a, j0f.t(-2, -2, 49, 0, 69, 0, 0));
                zvbVar.addView(this.c, j0f.t(-2, -2, 49, 0, 8, 0, 0));
                zvbVar.addView(this.d, j0f.t(-2, -2, 49, 0, 9, 0, 0));
                q08 q08Var = new q08(context, null);
                this.s = q08Var;
                q08Var.b(1.0f, 1.0f, false);
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.n = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                int M = pl.M(16.0f);
                this.n.setPadding(M, M, M, M);
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                int i6 = lvb.l6;
                jwb.v(editTextBoldCursor2, i6, null);
                jwb.X(this.n, i4, null);
                this.n.setBackground(null);
                this.n.setMaxLines(1);
                this.n.setLines(1);
                this.n.setGravity(3);
                this.n.setCursorSize(pl.M(20.0f));
                this.n.setSingleLine(true);
                this.n.setCursorWidth(1.5f);
                this.n.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final efc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i7, KeyEvent keyEvent) {
                        byte b3 = r2;
                        efc efcVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                efcVar.H0();
                                return true;
                            default:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                if (efcVar.w.getVisibility() == 0) {
                                    efcVar.r.requestFocus();
                                } else {
                                    efcVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.s.e(this.n);
                this.n.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final efc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        efc efcVar = this.b;
                        switch (b3) {
                            case 0:
                                q08 q08Var2 = efcVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                q08Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    efcVar.f0.setEditText((EditText) view);
                                    efcVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                q08 q08Var3 = efcVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                q08Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.addView(this.n, j0f.l(1.0f, 0, -2));
                d7 d7Var = new d7((byte) 4, context, this);
                this.F = d7Var;
                d7Var.setImageResource(2131232232);
                this.F.setScaleType(scaleType);
                this.F.setContentDescription(ag6.M0(2131743528, null));
                d7 d7Var2 = this.F;
                int i7 = lvb.i6;
                jwb.R(d7Var2, lvb.f0(lvb.w0(null, i7, false), 1, -1), null, jwb.M(i7), null);
                jwb.s(this.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                pl.V3(this.F, false, 0.1f, true, false);
                this.F.setOnClickListener(new View.OnClickListener(this) {
                    public final efc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        efc efcVar = this.b;
                        switch (b3) {
                            case 0:
                                efcVar.H0();
                                return;
                            case 1:
                                byte b4 = efcVar.P;
                                efcVar.N = true;
                                TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor3 = efcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor3.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                        efcVar.g0[3].L(-1);
                                        u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                        u89 u89Var = efcVar.g0[3];
                                        if (animatedDrawable != u89Var) {
                                            efcVar.a.setAnimation(u89Var);
                                            efcVar.g0[3].J(18, false, false);
                                        }
                                        efcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor3.setTransformationMethod(null);
                                    jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                        efcVar.g0[3].L(18);
                                        u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                        u89 u89Var2 = efcVar.g0[3];
                                        if (animatedDrawable2 != u89Var2) {
                                            efcVar.a.setAnimation(u89Var2);
                                        }
                                        efcVar.g0[3].P(false, 0.0f);
                                        efcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = efcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                efcVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                                String M0 = ag6.M0(2131745764, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = ag6.M0(2131745745, null);
                                efcVar.showDialog(qdVar);
                                return;
                            case 3:
                                efcVar.n0();
                                return;
                            case 4:
                                if (efcVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = efcVar.P;
                                    if (b5 == 0) {
                                        efcVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = efcVar.b0;
                                        efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                        String M02 = ag6.M0(2131742314, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.U = M02;
                                        qdVar2.S = ag6.M0(2131742315, null);
                                        alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                        alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                        efcVar.showDialog(qdVar2);
                                        TextView textView22 = (TextView) qdVar2.c(-1);
                                        if (textView22 != null) {
                                            jwb.X(textView22, lvb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        efcVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (efcVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = efcVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = efcVar.H;
                                    efcVar.presentFragment(twoStepVerificationActivity, true);
                                    fa6 fa6Var = efcVar.k0;
                                    if (fa6Var != null) {
                                        pl.e3(fa6Var);
                                        efcVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                efcVar.H0();
                                return;
                        }
                    }
                });
                linearLayout.addView(this.F, j0f.t(24, 24, 16, 0, 0, 16, 0));
                this.n.addTextChangedListener(new afc(this, (byte) 1));
                this.s.addView(linearLayout, j0f.c(-2.0f, -1));
                zvbVar.addView(this.s, j0f.d(-1, -2.0f, 49, 24.0f, 32.0f, 24.0f, 32.0f));
                this.w = new q08(context, null);
                EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor3;
                editTextBoldCursor3.setTextSize(1, 18.0f);
                int M2 = pl.M(16.0f);
                this.r.setPadding(M2, M2, M2, M2);
                jwb.v(this.r, i6, null);
                jwb.X(this.r, i4, null);
                this.r.setBackground(null);
                this.r.setMaxLines(1);
                this.r.setLines(1);
                this.r.setGravity(3);
                this.r.setCursorSize(pl.M(20.0f));
                this.r.setSingleLine(true);
                this.r.setCursorWidth(1.5f);
                this.r.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final efc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i72, KeyEvent keyEvent) {
                        byte b3 = r2;
                        efc efcVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                efcVar.H0();
                                return true;
                            default:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                if (efcVar.w.getVisibility() == 0) {
                                    efcVar.r.requestFocus();
                                } else {
                                    efcVar.H0();
                                }
                                return true;
                        }
                    }
                });
                this.w.e(this.r);
                this.r.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final efc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        efc efcVar = this.b;
                        switch (b3) {
                            case 0:
                                q08 q08Var2 = efcVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                q08Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    efcVar.f0.setEditText((EditText) view);
                                    efcVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                q08 q08Var3 = efcVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                q08Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                this.w.addView(this.r, j0f.c(-2.0f, -1));
                zvbVar.addView(this.w, j0f.d(-1, -2.0f, 49, 24.0f, 16.0f, 24.0f, 0.0f));
                this.w.setVisibility(8);
                j73 j73Var = new j73(context);
                this.f0 = j73Var;
                j73Var.setVisibility(8);
                v48Var.addView(this.f0);
                oj6 oj6Var = new oj6((byte) 3, context, this);
                this.x = oj6Var;
                final byte b3 = 1;
                oj6Var.b(6, 1);
                em2[] em2VarArr = this.x.f;
                int length = em2VarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    em2 em2Var = em2VarArr[i8];
                    em2Var.setShowSoftInputOnFocusCompat(m0() ^ b3);
                    em2Var.addTextChangedListener(new gj1(this));
                    em2Var.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                        public final efc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFocusChange(View view, boolean z3) {
                            byte b32 = b3;
                            float f = 0.0f;
                            efc efcVar = this.b;
                            switch (b32) {
                                case 0:
                                    q08 q08Var2 = efcVar.w;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    q08Var2.b(f, f, true);
                                    return;
                                case 1:
                                    if (z3) {
                                        efcVar.f0.setEditText((EditText) view);
                                        efcVar.f0.setDispatchBackWhenEmpty(true);
                                        return;
                                    }
                                    return;
                                default:
                                    q08 q08Var3 = efcVar.s;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    q08Var3.b(f, f, true);
                                    return;
                            }
                        }
                    });
                    i8++;
                    b3 = 1;
                }
                this.x.setVisibility(8);
                zvbVar.addView(this.x, j0f.t(-2, -2, 1, 0, 32, 0, 0));
                FrameLayout frameLayout = new FrameLayout(context);
                zvbVar.addView(frameLayout, j0f.t(-1, -2, 51, 0, 36, 0, 22));
                frameLayout.addView(this.e, j0f.e(-2, -2, 49));
                if (b2 == 4) {
                    TextView textView5 = new TextView(context);
                    this.f = textView5;
                    jwb.X(textView5, lvb.J6, null);
                    this.f.setGravity(1);
                    this.f.setTextSize(1, 14.0f);
                    this.f.setLineSpacing(pl.M(2.0f), 1.0f);
                    this.f.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
                    this.f.setText(ag6.M0(2131745747, null));
                    zvbVar.addView(this.f, j0f.t(-2, -2, 49, 0, 0, 0, 25));
                    this.f.setOnClickListener(new View.OnClickListener(this) {
                        public final efc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b32 = r2;
                            efc efcVar = this.b;
                            switch (b32) {
                                case 0:
                                    efcVar.H0();
                                    return;
                                case 1:
                                    byte b4 = efcVar.P;
                                    efcVar.N = true;
                                    TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                                    EditTextBoldCursor editTextBoldCursor32 = efcVar.n;
                                    if (transformationMethod == null) {
                                        editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                        jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                            efcVar.g0[3].L(-1);
                                            u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                            u89 u89Var = efcVar.g0[3];
                                            if (animatedDrawable != u89Var) {
                                                efcVar.a.setAnimation(u89Var);
                                                efcVar.g0[3].J(18, false, false);
                                            }
                                            efcVar.a.d();
                                        }
                                    } else {
                                        editTextBoldCursor32.setTransformationMethod(null);
                                        jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                            efcVar.g0[3].L(18);
                                            u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                            u89 u89Var2 = efcVar.g0[3];
                                            if (animatedDrawable2 != u89Var2) {
                                                efcVar.a.setAnimation(u89Var2);
                                            }
                                            efcVar.g0[3].P(false, 0.0f);
                                            efcVar.a.d();
                                        }
                                    }
                                    EditTextBoldCursor editTextBoldCursor22 = efcVar.n;
                                    editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                    efcVar.N = false;
                                    return;
                                case 2:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                                    String M0 = ag6.M0(2131745764, null);
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.S = M0;
                                    qdVar.U = ag6.M0(2131745745, null);
                                    efcVar.showDialog(qdVar);
                                    return;
                                case 3:
                                    efcVar.n0();
                                    return;
                                case 4:
                                    if (efcVar.h.getAlpha() >= 0.5f) {
                                        byte b5 = efcVar.P;
                                        if (b5 == 0) {
                                            efcVar.C0();
                                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                            tL_auth_recoverPassword.code = efcVar.b0;
                                            efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                            return;
                                        } else if (b5 == 3) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                            String M02 = ag6.M0(2131742314, null);
                                            qd qdVar2 = alertDialog$Builder2.a;
                                            qdVar2.U = M02;
                                            qdVar2.S = ag6.M0(2131742315, null);
                                            alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                            alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                            efcVar.showDialog(qdVar2);
                                            TextView textView22 = (TextView) qdVar2.c(-1);
                                            if (textView22 != null) {
                                                jwb.X(textView22, lvb.q7, null);
                                                return;
                                            }
                                            return;
                                        } else if (b5 == 2) {
                                            efcVar.F0();
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                case 5:
                                    if (efcVar.P == 8) {
                                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                        twoStepVerificationActivity.X = true;
                                        twoStepVerificationActivity.J = efcVar.V;
                                        twoStepVerificationActivity.K = false;
                                        twoStepVerificationActivity.Y = efcVar.H;
                                        efcVar.presentFragment(twoStepVerificationActivity, true);
                                        fa6 fa6Var = efcVar.k0;
                                        if (fa6Var != null) {
                                            pl.e3(fa6Var);
                                            efcVar.k0 = null;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    efcVar.H0();
                                    return;
                            }
                        }
                    });
                }
                this.fragmentView = cfcVar;
                z81 z81Var = new z81(this, context);
                this.E = z81Var;
                z81Var.setAlpha(0.0f);
                cfcVar.addView(this.E);
                cfcVar.addView(this.actionBar);
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                this.M = radialProgressView;
                radialProgressView.setSize(pl.M(20.0f));
                this.M.setAlpha(0.0f);
                this.M.setScaleX(0.1f);
                this.M.setScaleY(0.1f);
                this.M.setProgressColor(lvb.w0(null, lvb.l6, false));
                qfbVar.addView(this.M, j0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                break;
            case 6:
            case 7:
            case 9:
                t8 t8Var = new t8(this, context, (byte) 1);
                t8Var.setOnTouchListener(new jyb((byte) 3));
                t8Var.addView(this.actionBar);
                t8Var.addView(this.a);
                t8Var.addView(this.c);
                t8Var.addView(this.d);
                t8Var.addView(this.b);
                this.fragmentView = t8Var;
            default:
                c = 5;
                break;
        }
        jwb.h(lvb.d6, null, this.fragmentView);
        String str = "";
        switch (b2) {
            case 0:
            case 1:
                int i9 = 2131746087;
                if (this.V.has_password) {
                    this.actionBar.setTitle(ag6.M0(2131746885, null));
                    this.c.setText(ag6.M0(2131746885, null));
                } else {
                    if (b2 == 0) {
                        i2 = 2131751662;
                    } else {
                        i2 = 2131746087;
                    }
                    String M0 = ag6.M0(i2, null);
                    this.actionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.b0)) {
                    this.h.setVisibility(0);
                    this.h.setText(ag6.M0(2131742316, null));
                }
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                q08 q08Var2 = this.s;
                if (b2 == 0) {
                    i3 = 2131751073;
                } else {
                    i3 = 2131746087;
                }
                q08Var2.setText(ag6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor4 = this.n;
                if (b2 == 0) {
                    i9 = 2131751073;
                }
                editTextBoldCursor4.setContentDescription(ag6.M0(i9, null));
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
                pl.V3(this.F, false, 0.1f, true, false);
                u89[] u89VarArr = new u89[7];
                this.g0 = u89VarArr;
                u89VarArr[0] = new u89(2131624307, pl.M(120.0f), pl.M(120.0f), true, null);
                this.g0[1] = new u89(2131624308, pl.M(120.0f), pl.M(120.0f), true, null);
                this.g0[2] = new u89(2131624300, pl.M(120.0f), pl.M(120.0f), true, null);
                this.g0[3] = new u89(2131624309, pl.M(120.0f), pl.M(120.0f), true, null);
                this.g0[4] = new u89(2131624306, pl.M(120.0f), pl.M(120.0f), true, null);
                this.g0[c] = new u89(2131624305, pl.M(120.0f), pl.M(120.0f), true, null);
                this.g0[6] = new u89(2131624310, pl.M(120.0f), pl.M(120.0f), true, null);
                u89 u89Var = this.g0[6];
                u89Var.h = true;
                u89Var.L(19);
                this.g0[2].O(97, this.j0);
                K0(true);
                if (b2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    uec uecVar = this.h0;
                    if (uecVar != null) {
                        pl.r(uecVar);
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
                this.actionBar.setTitle(ag6.M0(2131747118, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.h.setVisibility(0);
                this.h.setText(ag6.M0(2131742316, null));
                this.c.setText(ag6.M0(2131747118, null));
                this.d.setText(ag6.M0(2131747117, null));
                this.d.setVisibility(0);
                this.s.setText(ag6.M0(2131747116, null));
                this.n.setContentDescription(ag6.M0(2131747116, null));
                this.n.setImeOptions(268435461);
                this.w.setVisibility(8);
                this.a.f(2131624302, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 3:
                this.actionBar.setTitle(ag6.M0(2131746018, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                if (!this.a0) {
                    this.h.setVisibility(0);
                    this.h.setAlpha(0.0f);
                    r12 = 0;
                    this.h.setText(ag6.M0(2131742316, null));
                } else {
                    r12 = 0;
                }
                this.c.setText(ag6.M0(2131746018, r12));
                this.d.setText(ag6.M0(2131746019, r12));
                this.d.setVisibility(0);
                this.s.setText(ag6.M0(2131747050, r12));
                this.n.setContentDescription(ag6.M0(2131747050, r12));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.w.setVisibility(8);
                this.a.f(2131624301, 120, 120, r12);
                this.a.d();
                b = 0;
                break;
            case 4:
                this.actionBar.setTitle(ag6.M0(2131747111, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(ag6.M0(2131747111, null));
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
                    valueOf.setSpan(new dub(obj2, 0), indexOf, i11, 0);
                } else {
                    r10 = 0;
                }
                ywa ywaVar2 = this.d;
                String M02 = ag6.M0(2131745751, null);
                CharSequence[] charSequenceArr = new CharSequence[1];
                charSequenceArr[r10] = valueOf;
                ywaVar2.setText(pl.n0(M02, charSequenceArr));
                this.d.setVisibility(r10);
                this.d0.e(r10, r10);
                this.x.setVisibility(r10);
                this.a.f(2131624304, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 5:
                this.actionBar.setTitle(ag6.M0(2131743215, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(ag6.M0(2131743215, null));
                this.s.setVisibility(8);
                this.f0.setVisibility(0);
                ywa ywaVar3 = this.d;
                String str3 = this.V.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                ywaVar3.setText(ag6.a0("EmailPasswordConfirmText2", null, 2131751156, str));
                this.d.setVisibility(0);
                this.d0.e(false, false);
                this.h.setVisibility(0);
                this.h.setGravity(17);
                ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).bottomMargin = 0;
                this.h.setText(ag6.M0(2131745792, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final efc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b32 = r2;
                        efc efcVar = this.b;
                        switch (b32) {
                            case 0:
                                efcVar.H0();
                                return;
                            case 1:
                                byte b4 = efcVar.P;
                                efcVar.N = true;
                                TransformationMethod transformationMethod = efcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor32 = efcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    jwb.s(efcVar.F, lvb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                        efcVar.g0[3].L(-1);
                                        u89 animatedDrawable = efcVar.a.getAnimatedDrawable();
                                        u89 u89Var2 = efcVar.g0[3];
                                        if (animatedDrawable != u89Var2) {
                                            efcVar.a.setAnimation(u89Var2);
                                            efcVar.g0[3].J(18, false, false);
                                        }
                                        efcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor32.setTransformationMethod(null);
                                    jwb.s(efcVar.F, lvb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && efcVar.n.length() > 0 && efcVar.n.hasFocus()) {
                                        efcVar.g0[3].L(18);
                                        u89 animatedDrawable2 = efcVar.a.getAnimatedDrawable();
                                        u89 u89Var22 = efcVar.g0[3];
                                        if (animatedDrawable2 != u89Var22) {
                                            efcVar.a.setAnimation(u89Var22);
                                        }
                                        efcVar.g0[3].P(false, 0.0f);
                                        efcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = efcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                efcVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ag6.M0(2131745789, null), new vec(efcVar, (byte) 1));
                                String M03 = ag6.M0(2131745764, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M03;
                                qdVar.U = ag6.M0(2131745745, null);
                                efcVar.showDialog(qdVar);
                                return;
                            case 3:
                                efcVar.n0();
                                return;
                            case 4:
                                if (efcVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = efcVar.P;
                                    if (b5 == 0) {
                                        efcVar.C0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = efcVar.b0;
                                        efcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new wec(efcVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(efcVar.getParentActivity());
                                        String M022 = ag6.M0(2131742314, null);
                                        qd qdVar2 = alertDialog$Builder2.a;
                                        qdVar2.U = M022;
                                        qdVar2.S = ag6.M0(2131742315, null);
                                        alertDialog$Builder2.j(ag6.M0(2131742316, null), new vec(efcVar, (byte) 2));
                                        alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
                                        efcVar.showDialog(qdVar2);
                                        TextView textView22 = (TextView) qdVar2.c(-1);
                                        if (textView22 != null) {
                                            jwb.X(textView22, lvb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        efcVar.F0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (efcVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = efcVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = efcVar.H;
                                    efcVar.presentFragment(twoStepVerificationActivity, true);
                                    fa6 fa6Var = efcVar.k0;
                                    if (fa6Var != null) {
                                        pl.e3(fa6Var);
                                        efcVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                efcVar.H0();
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
                this.c.setText(ag6.M0(2131743527, null));
                this.d.setText(ag6.M0(2131745220, null));
                this.b.setText(ag6.M0(2131743529, null));
                this.d.setVisibility(0);
                this.a.f(2131624303, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            case 7:
                this.c.setText(ag6.M0(2131743531, null));
                this.d.setText(ag6.M0(2131743530, null));
                if (this.Z) {
                    this.b.setText(ag6.M0(2131743533, null));
                } else {
                    boolean z3 = this.I;
                    TextView textView6 = this.b;
                    if (z3) {
                        textView6.setText(ag6.M0(2131751728, null));
                    } else {
                        textView6.setText(ag6.M0(2131743532, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624351, 160, 160, null);
                this.a.d();
                b = 0;
                break;
            case 8:
                this.actionBar.setTitle(ag6.M0(2131746891, null));
                this.c.setText(ag6.M0(2131746891, null));
                this.d.setText(ag6.M0(2131752117, null));
                this.d.setVisibility(0);
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.e.setText(ag6.M0(2131750543, null));
                jwb.X(this.e, lvb.o6, null);
                this.s.setText(ag6.M0(2131748469, null));
                this.n.setContentDescription(ag6.M0(2131748469, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624357, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 9:
                this.c.setText(ag6.M0(2131752116, null));
                this.d.setText(ag6.M0(2131752115, null));
                this.b.setText(ag6.M0(2131752118, null));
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
            editTextBoldCursor6.addTextChangedListener(new afc(this, b));
        }
        return this.fragmentView;
    }

    @Override
    public final boolean finishFragment(boolean z) {
        for (e eVar : getParentLayout().getFragmentStack()) {
            if (eVar != this && (eVar instanceof efc)) {
                ((rlc) ((efc) eVar).c0.b).b = true;
            }
        }
        return super.finishFragment(z);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        arrayList.add(new lwb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D6));
        arrayList.add(new lwb(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.H6));
        arrayList.add(new lwb(this.n, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.n, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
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
        if (mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d) {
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
            oj6 oj6Var = this.x;
            em2[] em2VarArr = oj6Var.f;
            if (i < em2VarArr.length) {
                em2 em2Var = em2VarArr[i];
                em2Var.postDelayed(new u48(em2Var, (byte) 1), i * 75);
                i++;
            } else {
                oj6Var.postDelayed(new q0c(this, runnable, (byte) 16), (em2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean m0() {
        byte b = this.P;
        if ((b == 5 || b == 4) && !pl.Q1()) {
            Point point = pl.q;
            if (point.x < point.y && !pl.C1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void n0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new ng2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ag6.M0(2131745791, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = M0;
        qdVar.S = ag6.M0(2131743527, null);
        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
        showDialog(qdVar);
    }

    public final void o0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        rt7.f(this.currentAccount).k(rt7.r0, new Object[0]);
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
            if (b == 2 && pl.O1()) {
                this.a.setVisibility(8);
            } else if (b != 6 && b != 9 && b != 7) {
                x89 x89Var = this.a;
                Point point = pl.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                x89Var.setVisibility(i);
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
        uec uecVar = this.h0;
        if (uecVar != null) {
            pl.r(uecVar);
            this.h0 = null;
        }
        if (this.g0 != null) {
            int i = 0;
            while (true) {
                u89[] u89VarArr = this.g0;
                if (i >= u89VarArr.length) {
                    break;
                }
                u89VarArr[i].y(false);
                i++;
            }
            this.g0 = null;
        }
        pl.A2(getParentActivity(), this.classGuid);
        if (m0()) {
            pl.B2(getParentActivity(), this.classGuid);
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
        pl.X2(getParentActivity(), this.classGuid);
        if (m0()) {
            pl.Y2(getParentActivity(), this.classGuid);
            pl.v1(this.fragmentView);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            iac iacVar = this.e0;
            if (iacVar != null) {
                iacVar.setColor(lvb.w0(null, lvb.O9, false));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            int w0 = lvb.w0(null, lvb.l6, false);
            RadialProgressView radialProgressView = this.M;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(w0);
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                pl.f3(new uec(this, (byte) 2), 200L);
            }
            oj6 oj6Var = this.x;
            if (oj6Var != null && oj6Var.getVisibility() == 0) {
                pl.f3(new uec(this, (byte) 3), 200L);
            }
        }
    }

    public final void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            if (!TwoStepVerificationActivity.b0(password, false)) {
                rj.u0(getParentActivity(), ag6.M0(2131743416, null), true);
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
                        rt7.f(this.currentAccount).k(rt7.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.O) {
                B0();
                H0();
            }
            rt7.f(this.currentAccount).k(rt7.s0, this.V);
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.f0(password);
            rt7.f(this.currentAccount).k(rt7.s0, this.V);
            H0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new wec(this, (byte) 4), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(ag6.M0(2131752114, null));
            jwb.X(this.d, lvb.p7, null);
            E0(this.s, this.n, true);
            M0(false);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = ag6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ag6.G(intValue / 60, "Minutes", new Object[0]);
            }
            L0(ag6.M0(2131689472, null), ag6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            L0(ag6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void s0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.V.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = vy9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        oza ozaVar = new oza(this, bArr2, (byte) 20);
        TL_account.Password password = this.V;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = vy9.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                ozaVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, ozaVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        ozaVar.run(null, tL_error2);
    }

    public final void t0(String str) {
        efc efcVar = new efc(this.currentAccount, 0, this.V);
        efcVar.I = this.I;
        efcVar.K.addAll(this.K);
        efcVar.K.add(this);
        efcVar.b0 = str;
        efcVar.H = this.H;
        presentFragment(efcVar, true);
    }

    public final void u0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        rt7 f = rt7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password = this.V;
        f.k(rt7.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.S, this.R, null, this.Q);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.V;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.A0(password2, this.W, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        rt7.f(this.currentAccount).k(rt7.s0, this.V);
        fa6 fa6Var = this.k0;
        if (fa6Var != null) {
            pl.e3(fa6Var);
            this.k0 = null;
        }
    }

    public final void v0() {
        if (this.V.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ag6.M0(2131747505, null), new vec(this, (byte) 4));
            boolean z = this.V.has_recovery;
            qd qdVar = alertDialog$Builder.a;
            if (z) {
                qdVar.U = ag6.M0(2131742313, null);
            } else {
                qdVar.U = ag6.M0(2131742312, null);
            }
            qdVar.S = ag6.M0(2131742297, null);
            Dialog showDialog = showDialog(qdVar);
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
        efc efcVar = new efc(7, password);
        efcVar.I = this.I;
        efcVar.I0(this.W, this.X, this.Y, this.a0);
        efcVar.K.addAll(arrayList);
        efcVar.Z = this.Z;
        efcVar.H = this.H;
        presentFragment(efcVar, true);
        rt7 f = rt7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password2 = this.V;
        f.k(rt7.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.S, this.R, null, this.Q);
        rt7.f(this.currentAccount).k(rt7.s0, this.V);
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
            rt7.f(this.currentAccount).k(rt7.t0, new Object[0]);
            fa6 fa6Var = this.k0;
            if (fa6Var != null) {
                pl.e3(fa6Var);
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
            rt7.f(this.currentAccount).k(rt7.s0, this.V);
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
        rt7.f(this.currentAccount).k(rt7.s0, this.V);
        fa6 fa6Var = this.k0;
        if (fa6Var != null) {
            pl.e3(fa6Var);
            this.k0 = null;
        }
    }

    public final void z0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new r91((byte) 11, this, z), 8);
            return;
        }
        B0();
        int i = rt7.r0;
        ArrayList arrayList = this.K;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                int i2 = rt7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    rt7.f(this.currentAccount).k(rt7.t0, new Object[0]);
                    rt7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.V.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(ag6.M0(2131747505, null), new q3a(this, bArr, (byte) 17));
                        qd qdVar = alertDialog$Builder.a;
                        if (str == null && (password = this.V) != null && password.has_password) {
                            qdVar.U = ag6.M0(2131742312, null);
                        } else {
                            qdVar.U = ag6.M0(2131742303, null);
                        }
                        qdVar.S = ag6.M0(2131742297, null);
                        Dialog showDialog = showDialog(qdVar);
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
                        rt7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    efc efcVar = new efc(7, this.V);
                    efcVar.I = this.I;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.W;
                    }
                    efcVar.I0(bArr3, this.X, this.Y, this.a0);
                    efcVar.Z = this.Z;
                    efcVar.H = this.H;
                    presentFragment(efcVar, true);
                    rt7.f(this.currentAccount).k(i2, this.V);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                L0(ag6.M0(2131689472, null), ag6.M0(2131747119, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                L0(ag6.M0(2131689472, null), ag6.M0(2131751157, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ag6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ag6.G(intValue / 60, "Minutes", new Object[0]);
                }
                L0(ag6.M0(2131689472, null), ag6.a0("FloodWaitTime", null, 2131750638, G));
            } else {
                L0(ag6.M0(2131689472, null), tL_error.text);
            }
        } else {
            rt7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            rt7 f = rt7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.V;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.S;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.R, str2, this.Q);
            TL_account.Password password4 = this.V;
            password4.email_unconfirmed_pattern = this.S;
            efc efcVar2 = new efc(5, password4);
            efcVar2.I = this.I;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.W;
            }
            efcVar2.I0(bArr2, this.X, this.Y, this.a0);
            efcVar2.Z = this.Z;
            efcVar2.H = this.H;
            presentFragment(efcVar2, true);
        }
    }

    public void G0() {
    }

    @Override
    public final void finishFragment() {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle l = zt2.l("afterSignup", true);
            qn6 qn6Var = new qn6();
            qn6Var.t0(l);
            presentFragment(qn6Var, true);
            return;
        }
        super.finishFragment();
    }

    public efc(int i, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new uec(this, (byte) 0);
        this.j0 = new uec(this, (byte) 1);
        this.P = i;
        this.V = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new wec(this, (byte) 0), 10);
            return;
        }
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
