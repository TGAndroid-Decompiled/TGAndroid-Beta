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
public class gac extends e {
    public b81 E;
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
    public m49 a;
    public boolean a0;
    public TextView b;
    public String b0;
    public TextView c;
    public uq9 c0;
    public fsa d;
    public wq4 d0;
    public TextView e;
    public n5c e0;
    public TextView f;
    public t53 f0;
    public j49[] g0;
    public TextView h;
    public w9c h0;
    public final Runnable i0;
    public final Runnable j0;
    public z66 k0;
    public EditTextBoldCursor n;
    public EditTextBoldCursor r;
    public hw7 s;
    public hw7 w;
    public gg6 x;
    public fac y;

    public gac(int i, int i2, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new w9c(this, (byte) 0);
        this.j0 = new w9c(this, (byte) 1);
        this.currentAccount = i;
        this.P = i2;
        this.V = password;
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.V == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new y9c(this, (byte) 0), 10);
            }
        }
    }

    public final void A0() {
        this.d0.f(false, true);
    }

    public final void B0() {
        if (getParentActivity() != null && !getParentActivity().isFinishing()) {
            this.d0.f(true, true);
        }
    }

    public final void C0() {
        xk2[] xk2VarArr;
        for (xk2 xk2Var : this.x.f) {
            xk2Var.setText("");
            xk2Var.A(1.0f);
        }
        this.x.f[0].requestFocus();
        gl.B3(8.0f, this.x, new w9c(this, (byte) 6));
    }

    public final void D0(hw7 hw7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        gl.B3(5.0f, hw7Var, null);
    }

    public final void E0() {
        TL_account.Password password = this.V;
        if (!password.has_recovery) {
            gac gacVar = new gac(this.currentAccount, 3, password);
            gacVar.I = this.I;
            gacVar.H0(this.W, this.X, this.Y, this.a0);
            gacVar.Q = this.Q;
            gacVar.R = this.R;
            ArrayList arrayList = this.K;
            ArrayList arrayList2 = gacVar.K;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            gacVar.Z = this.Z;
            gacVar.H = this.H;
            presentFragment(gacVar);
            return;
        }
        this.S = "";
        I0(false);
    }

    public final void G0() {
        if (getParentActivity() != null) {
            int i = 2;
            switch (this.P) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        D0(this.s, this.n, false);
                        return;
                    } else if (!this.n.getText().toString().equals(this.Q) && this.P == 1) {
                        gl.B3(5.0f, this.s, null);
                        try {
                            this.s.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), sc6.M0(2131747165, null), 0).show();
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.P == 0) {
                            i = 1;
                        }
                        gac gacVar = new gac(i2, i, this.V);
                        gacVar.I = this.I;
                        gacVar.Q = this.n.getText().toString();
                        gacVar.H0(this.W, this.X, this.Y, this.a0);
                        gacVar.b0 = this.b0;
                        gacVar.K.addAll(this.K);
                        gacVar.K.add(this);
                        gacVar.Z = this.Z;
                        gacVar.H = this.H;
                        presentFragment(gacVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.R = obj;
                    if (obj.equalsIgnoreCase(this.Q)) {
                        try {
                            Toast.makeText(getParentActivity(), sc6.M0(2131747167, null), 0).show();
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                        }
                        D0(this.s, this.n, false);
                        return;
                    }
                    E0();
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
                            I0(false);
                            return;
                        }
                    }
                    D0(this.s, this.n, false);
                    return;
                case 4:
                    String code = this.x.getCode();
                    TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
                    tL_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new tua(this, code, (byte) 19), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.x.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new y9c(this, (byte) 2), 10);
                    B0();
                    return;
                case 6:
                    TL_account.Password password = this.V;
                    if (password == null) {
                        B0();
                        this.O = true;
                        return;
                    }
                    gac gacVar2 = new gac(this.currentAccount, 0, password);
                    gacVar2.I = this.I;
                    gacVar2.Z = this.Z;
                    gacVar2.H = this.H;
                    presentFragment(gacVar2, true);
                    return;
                case 7:
                    if (this.Z) {
                        finishFragment();
                        return;
                    } else if (this.I) {
                        Bundle l = ks2.l("afterSignup", true);
                        kk6 kk6Var = new kk6();
                        kk6Var.r0(l);
                        presentFragment(kk6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.z0(this.V, this.W, this.X, this.Y);
                        twoStepVerificationActivity.Y = this.H;
                        presentFragment(twoStepVerificationActivity, true);
                        z66 z66Var = this.k0;
                        if (z66Var != null) {
                            gl.d3(z66Var);
                            this.k0 = null;
                            return;
                        }
                        return;
                    }
                case 8:
                    if (this.V == null) {
                        B0();
                        this.O = true;
                        return;
                    }
                    String obj3 = this.n.getText().toString();
                    if (obj3.length() == 0) {
                        D0(this.s, this.n, false);
                        return;
                    }
                    byte[] h1 = gl.h1(obj3);
                    B0();
                    Utilities.e.c(new z9c(this, h1, (byte) 0));
                    return;
                case 9:
                    finishFragment();
                    return;
                default:
                    return;
            }
        }
    }

    public final void H0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.W = bArr;
        this.Y = bArr2;
        this.X = j;
        this.a0 = z;
    }

    public final void I0(boolean z) {
        TL_account.Password password;
        TL_account.updatePasswordSettings updatepasswordsettings;
        if (z && this.U && this.V.has_password) {
            B0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new y9c(this, (byte) 3));
            return;
        }
        String str = this.Q;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            pdc.h(this.currentAccount).t();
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
        B0();
        Utilities.e.c(new dc7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void J0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gac.J0(boolean):void");
    }

    public final void K0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        showDialog(hdVar);
    }

    public final void L0(boolean z) {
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
        this.J.addListener(new t3a((byte) 12, this, z));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void M0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131742571, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.G(this.H, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(sc6.M0(2131743580, null), null);
        alertDialog$Builder.g(sc6.M0(2131750546, null), new x9c(this, (byte) 0));
        nrb.X((TextView) alertDialog$Builder.o().c(-2), pqb.q7, null);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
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
        int i4 = pqb.G6;
        nrb.l(aVar, 5, i4, null);
        nrb.l(this.actionBar, 1, i4, null);
        nrb.l(this.actionBar, 3, pqb.u8, null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new dac(this));
        byte b2 = this.P;
        if (b2 == 5) {
            this.actionBar.u().a(0, 2131231250).g(1, sc6.M0(2131754943, null));
        }
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.d0 = wq4Var;
        this.c0 = new uq9(wq4Var);
        this.d0.setOnClickListener(new View.OnClickListener(this) {
            public final gac b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                gac gacVar = this.b;
                switch (b3) {
                    case 0:
                        gacVar.G0();
                        return;
                    case 1:
                        byte b4 = gacVar.P;
                        gacVar.N = true;
                        TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = gacVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(-1);
                                j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                j49 j49Var = gacVar.g0[3];
                                if (animatedDrawable != j49Var) {
                                    gacVar.a.setAnimation(j49Var);
                                    gacVar.g0[3].I(18, false, false);
                                }
                                gacVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(18);
                                j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                j49 j49Var2 = gacVar.g0[3];
                                if (animatedDrawable2 != j49Var2) {
                                    gacVar.a.setAnimation(j49Var2);
                                }
                                gacVar.g0[3].O(false, 0.0f);
                                gacVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = gacVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        gacVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                        String M0 = sc6.M0(2131745812, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131745793, null);
                        gacVar.showDialog(hdVar);
                        return;
                    case 3:
                        gacVar.l0();
                        return;
                    case 4:
                        if (gacVar.h.getAlpha() >= 0.5f) {
                            byte b5 = gacVar.P;
                            if (b5 == 0) {
                                gacVar.B0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = gacVar.b0;
                                gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                String M02 = sc6.M0(2131742438, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = sc6.M0(2131742439, null);
                                alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                gacVar.showDialog(hdVar2);
                                TextView textView = (TextView) hdVar2.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                gacVar.E0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (gacVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = gacVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = gacVar.H;
                            gacVar.presentFragment(twoStepVerificationActivity, true);
                            z66 z66Var = gacVar.k0;
                            if (z66Var != null) {
                                gl.d3(z66Var);
                                gacVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gacVar.G0();
                        return;
                }
            }
        });
        n5c n5cVar = new n5c(context);
        this.e0 = n5cVar;
        n5cVar.setTransformType(1);
        this.e0.setProgress(0.0f);
        this.e0.setColor(pqb.w0(null, pqb.O9, false));
        this.e0.setDrawBackground(false);
        this.d0.setContentDescription(sc6.M0(2131747973, null));
        this.d0.addView(this.e0, que.e(56, 56, 17));
        this.d0.a(this.e0);
        TextView textView = new TextView(context);
        this.h = textView;
        nrb.X(textView, pqb.o6, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(19);
        this.h.setVisibility(8);
        uq9.c(this.h);
        this.h.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final gac b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                gac gacVar = this.b;
                switch (b3) {
                    case 0:
                        gacVar.G0();
                        return;
                    case 1:
                        byte b4 = gacVar.P;
                        gacVar.N = true;
                        TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = gacVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(-1);
                                j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                j49 j49Var = gacVar.g0[3];
                                if (animatedDrawable != j49Var) {
                                    gacVar.a.setAnimation(j49Var);
                                    gacVar.g0[3].I(18, false, false);
                                }
                                gacVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(18);
                                j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                j49 j49Var2 = gacVar.g0[3];
                                if (animatedDrawable2 != j49Var2) {
                                    gacVar.a.setAnimation(j49Var2);
                                }
                                gacVar.g0[3].O(false, 0.0f);
                                gacVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = gacVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        gacVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                        String M0 = sc6.M0(2131745812, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131745793, null);
                        gacVar.showDialog(hdVar);
                        return;
                    case 3:
                        gacVar.l0();
                        return;
                    case 4:
                        if (gacVar.h.getAlpha() >= 0.5f) {
                            byte b5 = gacVar.P;
                            if (b5 == 0) {
                                gacVar.B0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = gacVar.b0;
                                gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                String M02 = sc6.M0(2131742438, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = sc6.M0(2131742439, null);
                                alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                gacVar.showDialog(hdVar2);
                                TextView textView2 = (TextView) hdVar2.c(-1);
                                if (textView2 != null) {
                                    nrb.X(textView2, pqb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                gacVar.E0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (gacVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = gacVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = gacVar.H;
                            gacVar.presentFragment(twoStepVerificationActivity, true);
                            z66 z66Var = gacVar.k0;
                            if (z66Var != null) {
                                gl.d3(z66Var);
                                gacVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gacVar.G0();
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
            m49 m49Var = this.a;
            Point point = gl.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            m49Var.setVisibility(i);
        }
        TextView textView2 = new TextView(context);
        this.c = textView2;
        nrb.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.c.setTextSize(1, 24.0f);
        fsa fsaVar = new fsa(context);
        this.d = fsaVar;
        int i5 = pqb.D6;
        nrb.X(fsaVar, i5, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(gl.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        TextView textView3 = new TextView(context);
        this.e = textView3;
        nrb.X(textView3, i5, null);
        this.e.setGravity(1);
        this.e.setTextSize(1, 14.0f);
        this.e.setLineSpacing(gl.M(2.0f), 1.0f);
        this.e.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.e.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final gac b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                gac gacVar = this.b;
                switch (b3) {
                    case 0:
                        gacVar.G0();
                        return;
                    case 1:
                        byte b4 = gacVar.P;
                        gacVar.N = true;
                        TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = gacVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(-1);
                                j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                j49 j49Var = gacVar.g0[3];
                                if (animatedDrawable != j49Var) {
                                    gacVar.a.setAnimation(j49Var);
                                    gacVar.g0[3].I(18, false, false);
                                }
                                gacVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(18);
                                j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                j49 j49Var2 = gacVar.g0[3];
                                if (animatedDrawable2 != j49Var2) {
                                    gacVar.a.setAnimation(j49Var2);
                                }
                                gacVar.g0[3].O(false, 0.0f);
                                gacVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = gacVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        gacVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                        String M0 = sc6.M0(2131745812, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131745793, null);
                        gacVar.showDialog(hdVar);
                        return;
                    case 3:
                        gacVar.l0();
                        return;
                    case 4:
                        if (gacVar.h.getAlpha() >= 0.5f) {
                            byte b5 = gacVar.P;
                            if (b5 == 0) {
                                gacVar.B0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = gacVar.b0;
                                gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                String M02 = sc6.M0(2131742438, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = sc6.M0(2131742439, null);
                                alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                gacVar.showDialog(hdVar2);
                                TextView textView22 = (TextView) hdVar2.c(-1);
                                if (textView22 != null) {
                                    nrb.X(textView22, pqb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                gacVar.E0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (gacVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = gacVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = gacVar.H;
                            gacVar.presentFragment(twoStepVerificationActivity, true);
                            z66 z66Var = gacVar.k0;
                            if (z66Var != null) {
                                gl.d3(z66Var);
                                gacVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gacVar.G0();
                        return;
                }
            }
        });
        TextView textView4 = new TextView(context);
        this.b = textView4;
        textView4.setMinWidth(gl.M(220.0f));
        this.b.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.b.setGravity(17);
        nrb.X(this.b, pqb.Ji, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(gl.o());
        this.b.setBackground(gqb.f(pqb.Fi, 24.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final gac b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b3 = r2;
                gac gacVar = this.b;
                switch (b3) {
                    case 0:
                        gacVar.G0();
                        return;
                    case 1:
                        byte b4 = gacVar.P;
                        gacVar.N = true;
                        TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = gacVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(-1);
                                j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                j49 j49Var = gacVar.g0[3];
                                if (animatedDrawable != j49Var) {
                                    gacVar.a.setAnimation(j49Var);
                                    gacVar.g0[3].I(18, false, false);
                                }
                                gacVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                gacVar.g0[3].K(18);
                                j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                j49 j49Var2 = gacVar.g0[3];
                                if (animatedDrawable2 != j49Var2) {
                                    gacVar.a.setAnimation(j49Var2);
                                }
                                gacVar.g0[3].O(false, 0.0f);
                                gacVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = gacVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        gacVar.N = false;
                        return;
                    case 2:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                        String M0 = sc6.M0(2131745812, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131745793, null);
                        gacVar.showDialog(hdVar);
                        return;
                    case 3:
                        gacVar.l0();
                        return;
                    case 4:
                        if (gacVar.h.getAlpha() >= 0.5f) {
                            byte b5 = gacVar.P;
                            if (b5 == 0) {
                                gacVar.B0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = gacVar.b0;
                                gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                return;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                String M02 = sc6.M0(2131742438, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.U = M02;
                                hdVar2.S = sc6.M0(2131742439, null);
                                alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                gacVar.showDialog(hdVar2);
                                TextView textView22 = (TextView) hdVar2.c(-1);
                                if (textView22 != null) {
                                    nrb.X(textView22, pqb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b5 == 2) {
                                gacVar.E0();
                                return;
                            } else {
                                return;
                            }
                        }
                        return;
                    case 5:
                        if (gacVar.P == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.J = gacVar.V;
                            twoStepVerificationActivity.K = false;
                            twoStepVerificationActivity.Y = gacVar.H;
                            gacVar.presentFragment(twoStepVerificationActivity, true);
                            z66 z66Var = gacVar.k0;
                            if (z66Var != null) {
                                gl.d3(z66Var);
                                gacVar.k0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gacVar.G0();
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
                wab wabVar = new wab((byte) 6, context, this);
                m08 m08Var = new m08(this, context, wabVar, (byte) 1);
                m08Var.addView(wabVar);
                eac eacVar = new eac(this, context, m08Var);
                fac facVar = new fac(this, context);
                this.y = facVar;
                facVar.setVerticalScrollBarEnabled(false);
                wabVar.addView(this.y, que.c(-1.0f, -1));
                wabVar.addView(this.h, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                wabVar.addView(this.d0, wq4.b());
                eacVar.addView(m08Var, que.c(-1.0f, -1));
                drb drbVar = new drb((byte) 22, context, this);
                drbVar.setOrientation(1);
                this.y.addView(drbVar, que.x(-1, -1, 51));
                drbVar.addView(this.a, que.t(-2, -2, 49, 0, 69, 0, 0));
                drbVar.addView(this.c, que.t(-2, -2, 49, 0, 8, 0, 0));
                drbVar.addView(this.d, que.t(-2, -2, 49, 0, 9, 0, 0));
                hw7 hw7Var = new hw7(context, null);
                this.s = hw7Var;
                hw7Var.b(1.0f, 1.0f, false);
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.n = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                int M = gl.M(16.0f);
                this.n.setPadding(M, M, M, M);
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                int i6 = pqb.l6;
                nrb.v(editTextBoldCursor2, i6, null);
                nrb.X(this.n, i4, null);
                this.n.setBackground(null);
                this.n.setMaxLines(1);
                this.n.setLines(1);
                this.n.setGravity(3);
                this.n.setCursorSize(gl.M(20.0f));
                this.n.setSingleLine(true);
                this.n.setCursorWidth(1.5f);
                this.n.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final gac b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i7, KeyEvent keyEvent) {
                        byte b3 = r2;
                        gac gacVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                gacVar.G0();
                                return true;
                            default:
                                if (i7 != 5 && i7 != 6) {
                                    return false;
                                }
                                if (gacVar.w.getVisibility() == 0) {
                                    gacVar.r.requestFocus();
                                } else {
                                    gacVar.G0();
                                }
                                return true;
                        }
                    }
                });
                this.s.e(this.n);
                this.n.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final gac b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        gac gacVar = this.b;
                        switch (b3) {
                            case 0:
                                hw7 hw7Var2 = gacVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                hw7Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    gacVar.f0.setEditText((EditText) view);
                                    gacVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                hw7 hw7Var3 = gacVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                hw7Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                linearLayout.addView(this.n, que.l(1.0f, 0, -2));
                c7 c7Var = new c7((byte) 4, context, this);
                this.F = c7Var;
                c7Var.setImageResource(2131232232);
                this.F.setScaleType(scaleType);
                this.F.setContentDescription(sc6.M0(2131743579, null));
                c7 c7Var2 = this.F;
                int i7 = pqb.i6;
                nrb.R(c7Var2, pqb.f0(pqb.w0(null, i7, false), 1, -1), null, nrb.M(i7), null);
                nrb.s(this.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                gl.U3(this.F, false, 0.1f, true, false);
                this.F.setOnClickListener(new View.OnClickListener(this) {
                    public final gac b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b3 = r2;
                        gac gacVar = this.b;
                        switch (b3) {
                            case 0:
                                gacVar.G0();
                                return;
                            case 1:
                                byte b4 = gacVar.P;
                                gacVar.N = true;
                                TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor3 = gacVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor3.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                        gacVar.g0[3].K(-1);
                                        j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                        j49 j49Var = gacVar.g0[3];
                                        if (animatedDrawable != j49Var) {
                                            gacVar.a.setAnimation(j49Var);
                                            gacVar.g0[3].I(18, false, false);
                                        }
                                        gacVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor3.setTransformationMethod(null);
                                    nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                        gacVar.g0[3].K(18);
                                        j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                        j49 j49Var2 = gacVar.g0[3];
                                        if (animatedDrawable2 != j49Var2) {
                                            gacVar.a.setAnimation(j49Var2);
                                        }
                                        gacVar.g0[3].O(false, 0.0f);
                                        gacVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = gacVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                gacVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                                String M0 = sc6.M0(2131745812, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131745793, null);
                                gacVar.showDialog(hdVar);
                                return;
                            case 3:
                                gacVar.l0();
                                return;
                            case 4:
                                if (gacVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = gacVar.P;
                                    if (b5 == 0) {
                                        gacVar.B0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = gacVar.b0;
                                        gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                        String M02 = sc6.M0(2131742438, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.U = M02;
                                        hdVar2.S = sc6.M0(2131742439, null);
                                        alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                        gacVar.showDialog(hdVar2);
                                        TextView textView22 = (TextView) hdVar2.c(-1);
                                        if (textView22 != null) {
                                            nrb.X(textView22, pqb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        gacVar.E0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (gacVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = gacVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = gacVar.H;
                                    gacVar.presentFragment(twoStepVerificationActivity, true);
                                    z66 z66Var = gacVar.k0;
                                    if (z66Var != null) {
                                        gl.d3(z66Var);
                                        gacVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                gacVar.G0();
                                return;
                        }
                    }
                });
                linearLayout.addView(this.F, que.t(24, 24, 16, 0, 0, 16, 0));
                this.n.addTextChangedListener(new cac(this, (byte) 1));
                this.s.addView(linearLayout, que.c(-2.0f, -1));
                drbVar.addView(this.s, que.d(-1, -2.0f, 49, 24.0f, 32.0f, 24.0f, 32.0f));
                this.w = new hw7(context, null);
                EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor3;
                editTextBoldCursor3.setTextSize(1, 18.0f);
                int M2 = gl.M(16.0f);
                this.r.setPadding(M2, M2, M2, M2);
                nrb.v(this.r, i6, null);
                nrb.X(this.r, i4, null);
                this.r.setBackground(null);
                this.r.setMaxLines(1);
                this.r.setLines(1);
                this.r.setGravity(3);
                this.r.setCursorSize(gl.M(20.0f));
                this.r.setSingleLine(true);
                this.r.setCursorWidth(1.5f);
                this.r.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
                    public final gac b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final boolean onEditorAction(TextView textView5, int i72, KeyEvent keyEvent) {
                        byte b3 = r2;
                        gac gacVar = this.b;
                        switch (b3) {
                            case 0:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                gacVar.G0();
                                return true;
                            default:
                                if (i72 != 5 && i72 != 6) {
                                    return false;
                                }
                                if (gacVar.w.getVisibility() == 0) {
                                    gacVar.r.requestFocus();
                                } else {
                                    gacVar.G0();
                                }
                                return true;
                        }
                    }
                });
                this.w.e(this.r);
                this.r.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                    public final gac b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFocusChange(View view, boolean z3) {
                        byte b3 = r2;
                        float f = 0.0f;
                        gac gacVar = this.b;
                        switch (b3) {
                            case 0:
                                hw7 hw7Var2 = gacVar.w;
                                if (z3) {
                                    f = 1.0f;
                                }
                                hw7Var2.b(f, f, true);
                                return;
                            case 1:
                                if (z3) {
                                    gacVar.f0.setEditText((EditText) view);
                                    gacVar.f0.setDispatchBackWhenEmpty(true);
                                    return;
                                }
                                return;
                            default:
                                hw7 hw7Var3 = gacVar.s;
                                if (z3) {
                                    f = 1.0f;
                                }
                                hw7Var3.b(f, f, true);
                                return;
                        }
                    }
                });
                this.w.addView(this.r, que.c(-2.0f, -1));
                drbVar.addView(this.w, que.d(-1, -2.0f, 49, 24.0f, 16.0f, 24.0f, 0.0f));
                this.w.setVisibility(8);
                t53 t53Var = new t53(context);
                this.f0 = t53Var;
                t53Var.setVisibility(8);
                m08Var.addView(this.f0);
                gg6 gg6Var = new gg6((byte) 3, context, this);
                this.x = gg6Var;
                final byte b3 = 1;
                gg6Var.b(6, 1);
                xk2[] xk2VarArr = this.x.f;
                int length = xk2VarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    xk2 xk2Var = xk2VarArr[i8];
                    xk2Var.setShowSoftInputOnFocusCompat(k0() ^ b3);
                    xk2Var.addTextChangedListener(new hi1(this));
                    xk2Var.setOnFocusChangeListener(new View.OnFocusChangeListener(this) {
                        public final gac b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFocusChange(View view, boolean z3) {
                            byte b32 = b3;
                            float f = 0.0f;
                            gac gacVar = this.b;
                            switch (b32) {
                                case 0:
                                    hw7 hw7Var2 = gacVar.w;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    hw7Var2.b(f, f, true);
                                    return;
                                case 1:
                                    if (z3) {
                                        gacVar.f0.setEditText((EditText) view);
                                        gacVar.f0.setDispatchBackWhenEmpty(true);
                                        return;
                                    }
                                    return;
                                default:
                                    hw7 hw7Var3 = gacVar.s;
                                    if (z3) {
                                        f = 1.0f;
                                    }
                                    hw7Var3.b(f, f, true);
                                    return;
                            }
                        }
                    });
                    i8++;
                    b3 = 1;
                }
                this.x.setVisibility(8);
                drbVar.addView(this.x, que.t(-2, -2, 1, 0, 32, 0, 0));
                FrameLayout frameLayout = new FrameLayout(context);
                drbVar.addView(frameLayout, que.t(-1, -2, 51, 0, 36, 0, 22));
                frameLayout.addView(this.e, que.e(-2, -2, 49));
                if (b2 == 4) {
                    TextView textView5 = new TextView(context);
                    this.f = textView5;
                    nrb.X(textView5, pqb.J6, null);
                    this.f.setGravity(1);
                    this.f.setTextSize(1, 14.0f);
                    this.f.setLineSpacing(gl.M(2.0f), 1.0f);
                    this.f.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                    this.f.setText(sc6.M0(2131745795, null));
                    drbVar.addView(this.f, que.t(-2, -2, 49, 0, 0, 0, 25));
                    this.f.setOnClickListener(new View.OnClickListener(this) {
                        public final gac b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b32 = r2;
                            gac gacVar = this.b;
                            switch (b32) {
                                case 0:
                                    gacVar.G0();
                                    return;
                                case 1:
                                    byte b4 = gacVar.P;
                                    gacVar.N = true;
                                    TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                                    EditTextBoldCursor editTextBoldCursor32 = gacVar.n;
                                    if (transformationMethod == null) {
                                        editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                        nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                            gacVar.g0[3].K(-1);
                                            j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                            j49 j49Var = gacVar.g0[3];
                                            if (animatedDrawable != j49Var) {
                                                gacVar.a.setAnimation(j49Var);
                                                gacVar.g0[3].I(18, false, false);
                                            }
                                            gacVar.a.d();
                                        }
                                    } else {
                                        editTextBoldCursor32.setTransformationMethod(null);
                                        nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                        if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                            gacVar.g0[3].K(18);
                                            j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                            j49 j49Var2 = gacVar.g0[3];
                                            if (animatedDrawable2 != j49Var2) {
                                                gacVar.a.setAnimation(j49Var2);
                                            }
                                            gacVar.g0[3].O(false, 0.0f);
                                            gacVar.a.d();
                                        }
                                    }
                                    EditTextBoldCursor editTextBoldCursor22 = gacVar.n;
                                    editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                    gacVar.N = false;
                                    return;
                                case 2:
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                                    String M0 = sc6.M0(2131745812, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M0;
                                    hdVar.U = sc6.M0(2131745793, null);
                                    gacVar.showDialog(hdVar);
                                    return;
                                case 3:
                                    gacVar.l0();
                                    return;
                                case 4:
                                    if (gacVar.h.getAlpha() >= 0.5f) {
                                        byte b5 = gacVar.P;
                                        if (b5 == 0) {
                                            gacVar.B0();
                                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                            tL_auth_recoverPassword.code = gacVar.b0;
                                            gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                            return;
                                        } else if (b5 == 3) {
                                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                            String M02 = sc6.M0(2131742438, null);
                                            hd hdVar2 = alertDialog$Builder2.a;
                                            hdVar2.U = M02;
                                            hdVar2.S = sc6.M0(2131742439, null);
                                            alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                            gacVar.showDialog(hdVar2);
                                            TextView textView22 = (TextView) hdVar2.c(-1);
                                            if (textView22 != null) {
                                                nrb.X(textView22, pqb.q7, null);
                                                return;
                                            }
                                            return;
                                        } else if (b5 == 2) {
                                            gacVar.E0();
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                case 5:
                                    if (gacVar.P == 8) {
                                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                        twoStepVerificationActivity.X = true;
                                        twoStepVerificationActivity.J = gacVar.V;
                                        twoStepVerificationActivity.K = false;
                                        twoStepVerificationActivity.Y = gacVar.H;
                                        gacVar.presentFragment(twoStepVerificationActivity, true);
                                        z66 z66Var = gacVar.k0;
                                        if (z66Var != null) {
                                            gl.d3(z66Var);
                                            gacVar.k0 = null;
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    gacVar.G0();
                                    return;
                            }
                        }
                    });
                }
                this.fragmentView = eacVar;
                b81 b81Var = new b81(this, context);
                this.E = b81Var;
                b81Var.setAlpha(0.0f);
                eacVar.addView(this.E);
                eacVar.addView(this.actionBar);
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                this.M = radialProgressView;
                radialProgressView.setSize(gl.M(20.0f));
                this.M.setAlpha(0.0f);
                this.M.setScaleX(0.1f);
                this.M.setScaleY(0.1f);
                this.M.setProgressColor(pqb.w0(null, pqb.l6, false));
                wabVar.addView(this.M, que.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                break;
            case 6:
            case 7:
            case 9:
                s8 s8Var = new s8(this, context, (byte) 1);
                s8Var.setOnTouchListener(new ltb((byte) 3));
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
        nrb.h(pqb.d6, null, this.fragmentView);
        String str = "";
        switch (b2) {
            case 0:
            case 1:
                int i9 = 2131746132;
                if (this.V.has_password) {
                    this.actionBar.setTitle(sc6.M0(2131746930, null));
                    this.c.setText(sc6.M0(2131746930, null));
                } else {
                    if (b2 == 0) {
                        i2 = 2131751662;
                    } else {
                        i2 = 2131746132;
                    }
                    String M0 = sc6.M0(i2, null);
                    this.actionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.b0)) {
                    this.h.setVisibility(0);
                    this.h.setText(sc6.M0(2131742440, null));
                }
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                hw7 hw7Var2 = this.s;
                if (b2 == 0) {
                    i3 = 2131751073;
                } else {
                    i3 = 2131746132;
                }
                hw7Var2.setText(sc6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor4 = this.n;
                if (b2 == 0) {
                    i9 = 2131751073;
                }
                editTextBoldCursor4.setContentDescription(sc6.M0(i9, null));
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
                j49[] j49VarArr = new j49[7];
                this.g0 = j49VarArr;
                j49VarArr[0] = new j49(2131624307, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[1] = new j49(2131624308, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[2] = new j49(2131624300, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[3] = new j49(2131624309, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[4] = new j49(2131624306, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[c] = new j49(2131624305, gl.M(120.0f), gl.M(120.0f), true, null);
                this.g0[6] = new j49(2131624310, gl.M(120.0f), gl.M(120.0f), true, null);
                j49 j49Var = this.g0[6];
                j49Var.h = true;
                j49Var.K(19);
                this.g0[2].N(97, this.j0);
                J0(true);
                if (b2 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    w9c w9cVar = this.h0;
                    if (w9cVar != null) {
                        gl.r(w9cVar);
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
                    J0(true);
                    break;
                }
            case 2:
                this.actionBar.setTitle(sc6.M0(2131747163, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.h.setVisibility(0);
                this.h.setText(sc6.M0(2131742440, null));
                this.c.setText(sc6.M0(2131747163, null));
                this.d.setText(sc6.M0(2131747162, null));
                this.d.setVisibility(0);
                this.s.setText(sc6.M0(2131747161, null));
                this.n.setContentDescription(sc6.M0(2131747161, null));
                this.n.setImeOptions(268435461);
                this.w.setVisibility(8);
                this.a.f(2131624302, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 3:
                this.actionBar.setTitle(sc6.M0(2131746063, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                if (!this.a0) {
                    this.h.setVisibility(0);
                    this.h.setAlpha(0.0f);
                    r12 = 0;
                    this.h.setText(sc6.M0(2131742440, null));
                } else {
                    r12 = 0;
                }
                this.c.setText(sc6.M0(2131746063, r12));
                this.d.setText(sc6.M0(2131746064, r12));
                this.d.setVisibility(0);
                this.s.setText(sc6.M0(2131747095, r12));
                this.n.setContentDescription(sc6.M0(2131747095, r12));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.w.setVisibility(8);
                this.a.f(2131624301, 120, 120, r12);
                this.a.d();
                b = 0;
                break;
            case 4:
                this.actionBar.setTitle(sc6.M0(2131747156, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(sc6.M0(2131747156, null));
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
                    valueOf.setSpan(new ipb(obj2, 0), indexOf, i11, 0);
                } else {
                    r10 = 0;
                }
                fsa fsaVar2 = this.d;
                String M02 = sc6.M0(2131745799, null);
                CharSequence[] charSequenceArr = new CharSequence[1];
                charSequenceArr[r10] = valueOf;
                fsaVar2.setText(gl.n0(M02, charSequenceArr));
                this.d.setVisibility(r10);
                this.d0.e(r10, r10);
                this.x.setVisibility(r10);
                this.a.f(2131624304, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 5:
                this.actionBar.setTitle(sc6.M0(2131743266, null));
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.c.setText(sc6.M0(2131743266, null));
                this.s.setVisibility(8);
                this.f0.setVisibility(0);
                fsa fsaVar3 = this.d;
                String str3 = this.V.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                fsaVar3.setText(sc6.a0("EmailPasswordConfirmText2", null, 2131751156, str));
                this.d.setVisibility(0);
                this.d0.e(false, false);
                this.h.setVisibility(0);
                this.h.setGravity(17);
                ((ViewGroup.MarginLayoutParams) this.h.getLayoutParams()).bottomMargin = 0;
                this.h.setText(sc6.M0(2131745840, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final gac b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b32 = r2;
                        gac gacVar = this.b;
                        switch (b32) {
                            case 0:
                                gacVar.G0();
                                return;
                            case 1:
                                byte b4 = gacVar.P;
                                gacVar.N = true;
                                TransformationMethod transformationMethod = gacVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor32 = gacVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor32.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    nrb.s(gacVar.F, pqb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                        gacVar.g0[3].K(-1);
                                        j49 animatedDrawable = gacVar.a.getAnimatedDrawable();
                                        j49 j49Var2 = gacVar.g0[3];
                                        if (animatedDrawable != j49Var2) {
                                            gacVar.a.setAnimation(j49Var2);
                                            gacVar.g0[3].I(18, false, false);
                                        }
                                        gacVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor32.setTransformationMethod(null);
                                    nrb.s(gacVar.F, pqb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && gacVar.n.length() > 0 && gacVar.n.hasFocus()) {
                                        gacVar.g0[3].K(18);
                                        j49 animatedDrawable2 = gacVar.a.getAnimatedDrawable();
                                        j49 j49Var22 = gacVar.g0[3];
                                        if (animatedDrawable2 != j49Var22) {
                                            gacVar.a.setAnimation(j49Var22);
                                        }
                                        gacVar.g0[3].O(false, 0.0f);
                                        gacVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = gacVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                gacVar.N = false;
                                return;
                            case 2:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131745837, null), new x9c(gacVar, (byte) 1));
                                String M03 = sc6.M0(2131745812, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M03;
                                hdVar.U = sc6.M0(2131745793, null);
                                gacVar.showDialog(hdVar);
                                return;
                            case 3:
                                gacVar.l0();
                                return;
                            case 4:
                                if (gacVar.h.getAlpha() >= 0.5f) {
                                    byte b5 = gacVar.P;
                                    if (b5 == 0) {
                                        gacVar.B0();
                                        TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                        tL_auth_recoverPassword.code = gacVar.b0;
                                        gacVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new y9c(gacVar, (byte) 1));
                                        return;
                                    } else if (b5 == 3) {
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gacVar.getParentActivity());
                                        String M022 = sc6.M0(2131742438, null);
                                        hd hdVar2 = alertDialog$Builder2.a;
                                        hdVar2.U = M022;
                                        hdVar2.S = sc6.M0(2131742439, null);
                                        alertDialog$Builder2.j(sc6.M0(2131742440, null), new x9c(gacVar, (byte) 2));
                                        alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                        gacVar.showDialog(hdVar2);
                                        TextView textView22 = (TextView) hdVar2.c(-1);
                                        if (textView22 != null) {
                                            nrb.X(textView22, pqb.q7, null);
                                            return;
                                        }
                                        return;
                                    } else if (b5 == 2) {
                                        gacVar.E0();
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            case 5:
                                if (gacVar.P == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.J = gacVar.V;
                                    twoStepVerificationActivity.K = false;
                                    twoStepVerificationActivity.Y = gacVar.H;
                                    gacVar.presentFragment(twoStepVerificationActivity, true);
                                    z66 z66Var = gacVar.k0;
                                    if (z66Var != null) {
                                        gl.d3(z66Var);
                                        gacVar.k0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                gacVar.G0();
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
                this.c.setText(sc6.M0(2131743578, null));
                this.d.setText(sc6.M0(2131745268, null));
                this.b.setText(sc6.M0(2131743580, null));
                this.d.setVisibility(0);
                this.a.f(2131624303, 140, 140, null);
                this.a.d();
                b = 0;
                break;
            case 7:
                this.c.setText(sc6.M0(2131743582, null));
                this.d.setText(sc6.M0(2131743581, null));
                if (this.Z) {
                    this.b.setText(sc6.M0(2131743584, null));
                } else {
                    boolean z3 = this.I;
                    TextView textView6 = this.b;
                    if (z3) {
                        textView6.setText(sc6.M0(2131751728, null));
                    } else {
                        textView6.setText(sc6.M0(2131743583, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624351, 160, 160, null);
                this.a.d();
                b = 0;
                break;
            case 8:
                this.actionBar.setTitle(sc6.M0(2131746936, null));
                this.c.setText(sc6.M0(2131746936, null));
                this.d.setText(sc6.M0(2131752117, null));
                this.d.setVisibility(0);
                this.actionBar.getTitleTextView().setAlpha(0.0f);
                this.e.setText(sc6.M0(2131750543, null));
                nrb.X(this.e, pqb.o6, null);
                this.s.setText(sc6.M0(2131748472, null));
                this.n.setContentDescription(sc6.M0(2131748472, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624357, 120, 120, null);
                this.a.d();
                b = 0;
                break;
            case 9:
                this.c.setText(sc6.M0(2131752116, null));
                this.d.setText(sc6.M0(2131752115, null));
                this.b.setText(sc6.M0(2131752118, null));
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
            editTextBoldCursor6.addTextChangedListener(new cac(this, b));
        }
        return this.fragmentView;
    }

    @Override
    public final boolean finishFragment(boolean z) {
        for (e eVar : getParentLayout().getFragmentStack()) {
            if (eVar != this && (eVar instanceof gac)) {
                ((sgc) ((gac) eVar).c0.b).b = true;
            }
        }
        return super.finishFragment(z);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.fragmentView, 262145, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        arrayList.add(new prb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D6));
        arrayList.add(new prb(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.H6));
        arrayList.add(new prb(this.n, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.n, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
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
        if (en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d) {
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

    public final void j0(Runnable runnable) {
        int i = 0;
        while (true) {
            gg6 gg6Var = this.x;
            xk2[] xk2VarArr = gg6Var.f;
            if (i < xk2VarArr.length) {
                xk2 xk2Var = xk2VarArr[i];
                xk2Var.postDelayed(new l08(xk2Var, (byte) 1), i * 75);
                i++;
            } else {
                gg6Var.postDelayed(new n9c(this, runnable, (byte) 3), (xk2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean k0() {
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

    public final void l0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new gf2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131745839, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = sc6.M0(2131743578, null);
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        showDialog(hdVar);
    }

    public final void m0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ep7.f(this.currentAccount).k(ep7.p0, new Object[0]);
        finishFragment();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            if (!TwoStepVerificationActivity.Z(password, false)) {
                ij.u0(getParentActivity(), sc6.M0(2131743467, null), true);
                return;
            }
            this.U = !TextUtils.isEmpty(this.V.email_unconfirmed_pattern);
            TwoStepVerificationActivity.d0(this.V);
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
                        ep7.f(this.currentAccount).k(ep7.p0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.O) {
                A0();
                G0();
            }
            ep7.f(this.currentAccount).k(ep7.q0, this.V);
        }
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.V);
            G0();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            if (z) {
                M0();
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
                m49 m49Var = this.a;
                Point point = gl.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                m49Var.setVisibility(i);
            }
        }
        t53 t53Var = this.f0;
        if (t53Var != null) {
            if (!k0()) {
                i2 = 8;
            }
            t53Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.O = false;
        w9c w9cVar = this.h0;
        if (w9cVar != null) {
            gl.r(w9cVar);
            this.h0 = null;
        }
        if (this.g0 != null) {
            int i = 0;
            while (true) {
                j49[] j49VarArr = this.g0;
                if (i >= j49VarArr.length) {
                    break;
                }
                j49VarArr[i].x(false);
                i++;
            }
            this.g0 = null;
        }
        gl.z2(getParentActivity(), this.classGuid);
        if (k0()) {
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
        if (k0()) {
            gl.X2(getParentActivity(), this.classGuid);
            gl.u1(this.fragmentView);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n5c n5cVar = this.e0;
            if (n5cVar != null) {
                n5cVar.setColor(pqb.w0(null, pqb.O9, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            int w0 = pqb.w0(null, pqb.l6, false);
            RadialProgressView radialProgressView = this.M;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(w0);
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !k0()) {
                gl.e3(new w9c(this, (byte) 2), 200L);
            }
            gg6 gg6Var = this.x;
            if (gg6Var != null && gg6Var.getVisibility() == 0) {
                gl.e3(new w9c(this, (byte) 3), 200L);
            }
        }
    }

    public final void p0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new y9c(this, (byte) 4), 8);
            return;
        }
        A0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(sc6.M0(2131752114, null));
            nrb.X(this.d, pqb.p7, null);
            D0(this.s, this.n, true);
            L0(false);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = sc6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = sc6.G(intValue / 60, "Minutes", new Object[0]);
            }
            K0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
        } else {
            K0(sc6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void q0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.V.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = nu9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        tua tuaVar = new tua(this, bArr2, (byte) 20);
        TL_account.Password password = this.V;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = nu9.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                tuaVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, tuaVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        tuaVar.run(null, tL_error2);
    }

    public final void r0(String str) {
        gac gacVar = new gac(this.currentAccount, 0, this.V);
        gacVar.I = this.I;
        gacVar.K.addAll(this.K);
        gacVar.K.add(this);
        gacVar.b0 = str;
        gacVar.H = this.H;
        presentFragment(gacVar, true);
    }

    public final void s0() {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ep7 f = ep7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password = this.V;
        f.k(ep7.p0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.S, this.R, null, this.Q);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.V;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.z0(password2, this.W, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        ep7.f(this.currentAccount).k(ep7.q0, this.V);
        z66 z66Var = this.k0;
        if (z66Var != null) {
            gl.d3(z66Var);
            this.k0 = null;
        }
    }

    public final void t0() {
        if (this.V.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(sc6.M0(2131747550, null), new x9c(this, (byte) 4));
            boolean z = this.V.has_recovery;
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.U = sc6.M0(2131742437, null);
            } else {
                hdVar.U = sc6.M0(2131742436, null);
            }
            hdVar.S = sc6.M0(2131742421, null);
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
        gac gacVar = new gac(7, password);
        gacVar.I = this.I;
        gacVar.H0(this.W, this.X, this.Y, this.a0);
        gacVar.K.addAll(arrayList);
        gacVar.Z = this.Z;
        gacVar.H = this.H;
        presentFragment(gacVar, true);
        ep7 f = ep7.f(this.currentAccount);
        byte[] bArr = this.W;
        TL_account.Password password2 = this.V;
        f.k(ep7.p0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.S, this.R, null, this.Q);
        ep7.f(this.currentAccount).k(ep7.q0, this.V);
    }

    public final void u0(TLRPC.TL_error tL_error) {
        A0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.V;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.z0(password, this.W, this.X, this.Y);
            twoStepVerificationActivity.Y = this.H;
            presentFragment(twoStepVerificationActivity, true);
            ep7.f(this.currentAccount).k(ep7.r0, new Object[0]);
            z66 z66Var = this.k0;
            if (z66Var != null) {
                gl.d3(z66Var);
                this.k0 = null;
            }
        }
    }

    public final void w0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.V = password;
            TwoStepVerificationActivity.d0(password);
            I0(z);
            ep7.f(this.currentAccount).k(ep7.q0, this.V);
        }
    }

    public final void x0(byte[] bArr) {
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
        twoStepVerificationActivity.z0(password2, bArr, this.X, this.Y);
        twoStepVerificationActivity.Y = this.H;
        presentFragment(twoStepVerificationActivity, true);
        ep7.f(this.currentAccount).k(ep7.q0, this.V);
        z66 z66Var = this.k0;
        if (z66Var != null) {
            gl.d3(z66Var);
            this.k0 = null;
        }
    }

    public final void y0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new s81((byte) 11, this, z), 8);
            return;
        }
        A0();
        int i = ep7.p0;
        ArrayList arrayList = this.K;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                int i2 = ep7.q0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    ep7.f(this.currentAccount).k(ep7.r0, new Object[0]);
                    ep7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.V.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(sc6.M0(2131747550, null), new kz9(this, bArr, (byte) 17));
                        hd hdVar = alertDialog$Builder.a;
                        if (str == null && (password = this.V) != null && password.has_password) {
                            hdVar.U = sc6.M0(2131742436, null);
                        } else {
                            hdVar.U = sc6.M0(2131742427, null);
                        }
                        hdVar.S = sc6.M0(2131742421, null);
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
                        ep7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    gac gacVar = new gac(7, this.V);
                    gacVar.I = this.I;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.W;
                    }
                    gacVar.H0(bArr3, this.X, this.Y, this.a0);
                    gacVar.Z = this.Z;
                    gacVar.H = this.H;
                    presentFragment(gacVar, true);
                    ep7.f(this.currentAccount).k(i2, this.V);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                K0(sc6.M0(2131689472, null), sc6.M0(2131747164, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                K0(sc6.M0(2131689472, null), sc6.M0(2131751157, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = sc6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = sc6.G(intValue / 60, "Minutes", new Object[0]);
                }
                K0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
            } else {
                K0(sc6.M0(2131689472, null), tL_error.text);
            }
        } else {
            ep7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            ep7 f = ep7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.V;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.S;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.R, str2, this.Q);
            TL_account.Password password4 = this.V;
            password4.email_unconfirmed_pattern = this.S;
            gac gacVar2 = new gac(5, password4);
            gacVar2.I = this.I;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.W;
            }
            gacVar2.H0(bArr2, this.X, this.Y, this.a0);
            gacVar2.Z = this.Z;
            gacVar2.H = this.H;
            presentFragment(gacVar2, true);
        }
    }

    public final void z0(TLObject tLObject, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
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
                    tL_inputCheckPasswordSRP = nu9.d(this.W, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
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
                bArr = nu9.c(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = h1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        pg2 pg2Var = new pg2(this, z, bArr, str, passwordinputsettings, (byte) 5);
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
                    byte[] b = nu9.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        pg2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, pg2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            pg2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, pg2Var, 10);
    }

    public void F0() {
    }

    @Override
    public final void finishFragment() {
        if (this.H >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle l = ks2.l("afterSignup", true);
            kk6 kk6Var = new kk6();
            kk6Var.r0(l);
            presentFragment(kk6Var, true);
            return;
        }
        super.finishFragment();
    }

    public gac(int i, TL_account.Password password) {
        super(null);
        this.G = false;
        this.H = -1;
        this.K = new ArrayList();
        this.W = new byte[0];
        this.i0 = new w9c(this, (byte) 0);
        this.j0 = new w9c(this, (byte) 1);
        this.P = i;
        this.V = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new y9c(this, (byte) 0), 10);
            return;
        }
        this.U = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
