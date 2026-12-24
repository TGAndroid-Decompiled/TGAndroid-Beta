package defpackage;

import android.animation.ValueAnimator;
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
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_cancelPasswordEmail;
import org.telegram.tlgen.TLMethod_account_confirmPasswordEmail;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_getPasswordSettings;
import org.telegram.tlgen.TLMethod_account_resendPasswordEmail;
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_auth_checkRecoveryPassword;
import org.telegram.tlgen.TLMethod_auth_recoverPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public class lkc extends e {
    public gxa E;
    public ValueAnimator F;
    public boolean G;
    public e7 H;
    public boolean I;
    public int J;
    public boolean K;
    public final ArrayList L;
    public boolean M;
    public boolean N;
    public final byte O;
    public String P;
    public String Q;
    public String R;
    public boolean S;
    public boolean T;
    public TL_account.Password U;
    public byte[] V;
    public long W;
    public byte[] X;
    public boolean Y;
    public boolean Z;
    public fd9 a;
    public String a0;
    public TextView b;
    public a83 b0;
    public TextView c;
    public cd9[] c0;
    public j1b d;
    public dkc d0;
    public TextView e;
    public final Runnable e0;
    public TextView f;
    public final Runnable f0;
    public cd6 g0;
    public TextView h;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public lm6 s;
    public h9a w;
    public u1 x;
    public aoa y;

    public lkc(int i, int i2, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new dkc(this, (byte) 8);
        this.f0 = new dkc(this, (byte) 0);
        this.currentAccount = i;
        this.O = i2;
        this.U = password;
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.U == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new fkc(this, (byte) 0), 10);
            }
        }
    }

    public static hx5 b0(lkc lkcVar) {
        return lkcVar.mSystemInsets;
    }

    public static hx5 c0(lkc lkcVar) {
        return lkcVar.mSystemInsets;
    }

    public static TextView e0(Context context) {
        int i;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(textView, p0c.k6, null);
        textView.setBackground(p0c.L0(false));
        return textView;
    }

    public final void A0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.n.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.n.setText("");
        }
        bm.E3(5.0f, this.r, null);
    }

    public final void B0() {
        TL_account.Password password = this.U;
        if (!password.has_recovery) {
            lkc lkcVar = new lkc(this.currentAccount, 3, password);
            lkcVar.K = this.K;
            lkcVar.E0(this.V, this.W, this.X, this.Z);
            lkcVar.P = this.P;
            lkcVar.Q = this.Q;
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = lkcVar.L;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            lkcVar.Y = this.Y;
            lkcVar.J = this.J;
            presentFragment(lkcVar);
            return;
        }
        this.R = "";
        F0(false);
    }

    public final void D0() {
        if (getParentActivity() != null) {
            int i = 2;
            switch (this.O) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        A0(false);
                        return;
                    } else if (!this.n.getText().toString().equals(this.P) && this.O == 1) {
                        bm.E3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), wi6.M0(2131747039, null), 0).show();
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.O == 0) {
                            i = 1;
                        }
                        lkc lkcVar = new lkc(i2, i, this.U);
                        lkcVar.K = this.K;
                        lkcVar.P = this.n.getText().toString();
                        lkcVar.E0(this.V, this.W, this.X, this.Z);
                        lkcVar.a0 = this.a0;
                        lkcVar.L.addAll(this.L);
                        lkcVar.L.add(this);
                        lkcVar.Y = this.Y;
                        lkcVar.J = this.J;
                        presentFragment(lkcVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.Q = obj;
                    if (obj.equalsIgnoreCase(this.P)) {
                        try {
                            Toast.makeText(getParentActivity(), wi6.M0(2131747041, null), 0).show();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        A0(false);
                        return;
                    }
                    B0();
                    return;
                case 3:
                    if (!this.Z && this.h.getVisibility() != 0) {
                        this.h.setVisibility(0);
                        K0();
                    }
                    String obj2 = this.n.getText().toString();
                    this.R = obj2;
                    if (obj2 != null && obj2.length() >= 3) {
                        int lastIndexOf = obj2.lastIndexOf(46);
                        int lastIndexOf2 = obj2.lastIndexOf(64);
                        if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                            F0(false);
                            return;
                        }
                    }
                    A0(false);
                    return;
                case 4:
                    String code = this.s.getCode();
                    TLMethod_auth_checkRecoveryPassword tLMethod_auth_checkRecoveryPassword = new TLMethod_auth_checkRecoveryPassword();
                    tLMethod_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_checkRecoveryPassword, new nwa(this, code, (byte) 24), 10);
                    return;
                case 5:
                    TLMethod_account_confirmPasswordEmail tLMethod_account_confirmPasswordEmail = new TLMethod_account_confirmPasswordEmail();
                    tLMethod_account_confirmPasswordEmail.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_confirmPasswordEmail, new fkc(this, (byte) 2), 10);
                    y0();
                    return;
                case 6:
                    TL_account.Password password = this.U;
                    if (password == null) {
                        y0();
                        this.N = true;
                        return;
                    }
                    lkc lkcVar2 = new lkc(this.currentAccount, 0, password);
                    lkcVar2.K = this.K;
                    lkcVar2.Y = this.Y;
                    lkcVar2.J = this.J;
                    presentFragment(lkcVar2, true);
                    return;
                case 7:
                    if (this.Y) {
                        finishFragment();
                        return;
                    } else if (this.K) {
                        Bundle j = xu2.j("afterSignup", true);
                        qq6 qq6Var = new qq6();
                        qq6Var.u0(j);
                        presentFragment(qq6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.B0(this.U, this.V, this.W, this.X);
                        twoStepVerificationActivity.Y = this.J;
                        presentFragment(twoStepVerificationActivity, true);
                        cd6 cd6Var = this.g0;
                        if (cd6Var != null) {
                            bm.g3(cd6Var);
                            this.g0 = null;
                            return;
                        }
                        return;
                    }
                case 8:
                    if (this.U == null) {
                        y0();
                        this.N = true;
                        return;
                    }
                    String obj3 = this.n.getText().toString();
                    if (obj3.length() == 0) {
                        A0(false);
                        return;
                    }
                    byte[] k1 = bm.k1(obj3);
                    y0();
                    Utilities.e.b(new gkc(this, k1, (byte) 0));
                    return;
                case 9:
                    finishFragment();
                    return;
                default:
                    return;
            }
        }
    }

    public final void E0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.V = bArr;
        this.X = bArr2;
        this.W = j;
        this.Z = z;
    }

    public final void F0(boolean z) {
        TL_account.Password password;
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings;
        if (z && this.T && this.U.has_password) {
            y0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_cancelPasswordEmail(), new fkc(this, (byte) 3));
            return;
        }
        String str = this.P;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            znc.h(this.currentAccount).t();
            this.X = null;
            if (this.T) {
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
            String str3 = this.Q;
            if (str3 == null && (password = this.U) != null) {
                str3 = password.hint;
                this.Q = str3;
            }
            if (str3 == null) {
                this.Q = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                passwordinputsettings.flags |= 1;
                passwordinputsettings.hint = str2;
                passwordinputsettings.new_algo = this.U.new_algo;
            }
            if (this.R.length() > 0) {
                passwordinputsettings.flags |= 2;
                passwordinputsettings.email = this.R.trim();
            }
        }
        if (this.a0 != null) {
            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
            tLMethod_auth_recoverPassword.code = this.a0;
            tLMethod_auth_recoverPassword.new_settings = passwordinputsettings;
            tLMethod_account_updatePasswordSettings = tLMethod_auth_recoverPassword;
        } else {
            TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings2 = new TLMethod_account_updatePasswordSettings();
            byte[] bArr = this.V;
            if (bArr == null || bArr.length == 0 || (z && this.T)) {
                tLMethod_account_updatePasswordSettings2.password = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_account_updatePasswordSettings2.new_settings = passwordinputsettings;
            tLMethod_account_updatePasswordSettings = tLMethod_account_updatePasswordSettings2;
        }
        TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings3 = tLMethod_account_updatePasswordSettings;
        y0();
        Utilities.e.b(new oi7(this, tLMethod_account_updatePasswordSettings3, z, str, passwordinputsettings, (byte) 24));
    }

    public final void G0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkc.G0(boolean):void");
    }

    public final void H0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void I0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131742322, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.G(this.J, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(wi6.M0(2131743410, null), null);
        alertDialog$Builder.g(wi6.M0(2131750545, null), new ekc(this, (byte) 0));
        r1c.X((TextView) alertDialog$Builder.o().d(-2), p0c.k7, null);
    }

    public final void J0() {
        boolean z;
        if (this.c != null && this.simpleActionBar != null) {
            if (this.w.getScrollY() > this.c.getBottom() - bm.M(8.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.G) {
                this.G = z;
                ValueAnimator valueAnimator = this.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = 1.0f;
                float f2 = 0.0f;
                if (!z) {
                    f2 = 1.0f;
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.F = ofFloat;
                ofFloat.addUpdateListener(new wlb(this, (byte) 16));
                this.F.setDuration(150L);
                this.F.start();
            }
        }
    }

    public final void K0() {
        boolean z;
        TextView textView;
        if (this.y == null) {
            return;
        }
        int i = 0;
        if (this.e.getVisibility() != 0 && this.h.getVisibility() != 0 && ((textView = this.f) == null || textView.getVisibility() != 0)) {
            z = false;
        } else {
            z = true;
        }
        aoa aoaVar = this.y;
        if (!z) {
            i = 8;
        }
        aoaVar.setVisibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        ym2[] ym2VarArr;
        int i2;
        int i3;
        boolean z;
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new jkc(this));
        byte b = this.O;
        if (b == 5) {
            this.simpleActionBar.D().a(0, 2131231252).g(1, wi6.M0(2131754943, null));
        }
        if (!g0()) {
            gxa C = this.simpleActionBar.C(2, wi6.M0(2131747847, null), null, null);
            this.E = C;
            if (b != 5 && b != 4) {
                if (b != 2) {
                    C.a(false, false);
                }
            } else {
                C.c(false, false);
            }
        }
        TextView e0 = e0(context);
        this.h = e0;
        e0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final lkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                lkc lkcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = lkcVar.O;
                        if (b3 == 0) {
                            lkcVar.y0();
                            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                            tLMethod_auth_recoverPassword.code = lkcVar.a0;
                            lkcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new fkc(lkcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                            String M0 = wi6.M0(2131742189, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = wi6.M0(2131742190, null);
                            alertDialog$Builder.j(wi6.M0(2131742191, null), new ekc(lkcVar, (byte) 2));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            lkcVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            lkcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (lkcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = lkcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = lkcVar.J;
                            lkcVar.presentFragment(twoStepVerificationActivity, true);
                            cd6 cd6Var = lkcVar.g0;
                            if (cd6Var != null) {
                                bm.g3(cd6Var);
                                lkcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lkcVar.D0();
                        return;
                    case 3:
                        byte b4 = lkcVar.O;
                        lkcVar.M = true;
                        TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = lkcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            r1c.s(lkcVar.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                lkcVar.c0[3].L(-1);
                                cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                                cd9 cd9Var = lkcVar.c0[3];
                                if (animatedDrawable != cd9Var) {
                                    lkcVar.a.setAnimation(cd9Var);
                                    lkcVar.c0[3].J(18, false, false);
                                }
                                lkcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            r1c.s(lkcVar.H, p0c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                lkcVar.c0[3].L(18);
                                cd9 animatedDrawable2 = lkcVar.a.getAnimatedDrawable();
                                cd9 cd9Var2 = lkcVar.c0[3];
                                if (animatedDrawable2 != cd9Var2) {
                                    lkcVar.a.setAnimation(cd9Var2);
                                }
                                lkcVar.c0[3].P(false, 0.0f);
                                lkcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = lkcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        lkcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lkcVar.getParentActivity());
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(wi6.M0(2131745707, null), new ekc(lkcVar, (byte) 1));
                        String M02 = wi6.M0(2131745682, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = wi6.M0(2131745663, null);
                        lkcVar.showDialog(deVar2);
                        return;
                    default:
                        lkcVar.h0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b == 2 && bm.Q1()) {
            this.a.setVisibility(8);
        } else if (!g0()) {
            fd9 fd9Var = this.a;
            Point point = bm.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            fd9Var.setVisibility(i);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i4 = p0c.A6;
        r1c.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        j1b j1bVar = new j1b(context);
        this.d = j1bVar;
        j1bVar.setTag(-33024);
        r1c.X(this.d, p0c.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(bm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        TextView e02 = e0(context);
        this.e = e02;
        e02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final lkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                lkc lkcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = lkcVar.O;
                        if (b3 == 0) {
                            lkcVar.y0();
                            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                            tLMethod_auth_recoverPassword.code = lkcVar.a0;
                            lkcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new fkc(lkcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                            String M0 = wi6.M0(2131742189, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = wi6.M0(2131742190, null);
                            alertDialog$Builder.j(wi6.M0(2131742191, null), new ekc(lkcVar, (byte) 2));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            lkcVar.showDialog(deVar);
                            TextView textView3 = (TextView) deVar.d(-1);
                            if (textView3 != null) {
                                r1c.X(textView3, p0c.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            lkcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (lkcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = lkcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = lkcVar.J;
                            lkcVar.presentFragment(twoStepVerificationActivity, true);
                            cd6 cd6Var = lkcVar.g0;
                            if (cd6Var != null) {
                                bm.g3(cd6Var);
                                lkcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lkcVar.D0();
                        return;
                    case 3:
                        byte b4 = lkcVar.O;
                        lkcVar.M = true;
                        TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = lkcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            r1c.s(lkcVar.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                lkcVar.c0[3].L(-1);
                                cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                                cd9 cd9Var = lkcVar.c0[3];
                                if (animatedDrawable != cd9Var) {
                                    lkcVar.a.setAnimation(cd9Var);
                                    lkcVar.c0[3].J(18, false, false);
                                }
                                lkcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            r1c.s(lkcVar.H, p0c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                lkcVar.c0[3].L(18);
                                cd9 animatedDrawable2 = lkcVar.a.getAnimatedDrawable();
                                cd9 cd9Var2 = lkcVar.c0[3];
                                if (animatedDrawable2 != cd9Var2) {
                                    lkcVar.a.setAnimation(cd9Var2);
                                }
                                lkcVar.c0[3].P(false, 0.0f);
                                lkcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = lkcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        lkcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lkcVar.getParentActivity());
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(wi6.M0(2131745707, null), new ekc(lkcVar, (byte) 1));
                        String M02 = wi6.M0(2131745682, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = wi6.M0(2131745663, null);
                        lkcVar.showDialog(deVar2);
                        return;
                    default:
                        lkcVar.h0();
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.b.setGravity(17);
        r1c.X(this.b, p0c.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(bm.o());
        this.b.setBackground(g0c.f(p0c.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final lkc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                lkc lkcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = lkcVar.O;
                        if (b3 == 0) {
                            lkcVar.y0();
                            TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                            tLMethod_auth_recoverPassword.code = lkcVar.a0;
                            lkcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new fkc(lkcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                            String M0 = wi6.M0(2131742189, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = wi6.M0(2131742190, null);
                            alertDialog$Builder.j(wi6.M0(2131742191, null), new ekc(lkcVar, (byte) 2));
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            lkcVar.showDialog(deVar);
                            TextView textView32 = (TextView) deVar.d(-1);
                            if (textView32 != null) {
                                r1c.X(textView32, p0c.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            lkcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (lkcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = lkcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = lkcVar.J;
                            lkcVar.presentFragment(twoStepVerificationActivity, true);
                            cd6 cd6Var = lkcVar.g0;
                            if (cd6Var != null) {
                                bm.g3(cd6Var);
                                lkcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        lkcVar.D0();
                        return;
                    case 3:
                        byte b4 = lkcVar.O;
                        lkcVar.M = true;
                        TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = lkcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            r1c.s(lkcVar.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                lkcVar.c0[3].L(-1);
                                cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                                cd9 cd9Var = lkcVar.c0[3];
                                if (animatedDrawable != cd9Var) {
                                    lkcVar.a.setAnimation(cd9Var);
                                    lkcVar.c0[3].J(18, false, false);
                                }
                                lkcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            r1c.s(lkcVar.H, p0c.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                lkcVar.c0[3].L(18);
                                cd9 animatedDrawable2 = lkcVar.a.getAnimatedDrawable();
                                cd9 cd9Var2 = lkcVar.c0[3];
                                if (animatedDrawable2 != cd9Var2) {
                                    lkcVar.a.setAnimation(cd9Var2);
                                }
                                lkcVar.c0[3].P(false, 0.0f);
                                lkcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = lkcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        lkcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lkcVar.getParentActivity());
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(wi6.M0(2131745707, null), new ekc(lkcVar, (byte) 1));
                        String M02 = wi6.M0(2131745682, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = wi6.M0(2131745663, null);
                        lkcVar.showDialog(deVar2);
                        return;
                    default:
                        lkcVar.h0();
                        return;
                }
            }
        });
        if (b != 6 && b != 7 && b != 9) {
            c = 2;
            this.c.setTypeface(bm.o());
            this.c.setTextSize(1, 20.0f);
        } else {
            c = 2;
            this.c.setTypeface(bm.o());
            this.c.setTextSize(1, 24.0f);
        }
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        u1Var.setOrientation(1);
        h9a h9aVar = new h9a(context, this.x, this.resourceProvider, false);
        this.w = h9aVar;
        h9aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (g0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, o6f.r(-2, -2, 1));
            this.x.addView(this.c, o6f.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, o6f.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), o6f.o(-1, 82));
            lnb lnbVar = new lnb((byte) 5, context, this);
            lnbVar.addView(this.w, o6f.c(-1.0f, -1));
            lnbVar.addView(this.b, o6f.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = lnbVar;
        } else {
            ha1 ha1Var = new ha1((byte) 10, context, this);
            ha1Var.addView(this.w);
            this.w.M.add(new dkc(this, (byte) 6));
            this.x.addView(this.a, o6f.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, o6f.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, o6f.t(-1, -2, 49, 0, 8, 0, 0));
            this.x.addView(new Space(context), o6f.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            r1c.v(this.n, p0c.f6, null);
            r1c.X(this.n, i4, null);
            r1c.D(this.n, p0c.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(bm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new t6(this, (byte) 29));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, o6f.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.H = e7Var;
            e7Var.setImageResource(2131232238);
            this.H.setScaleType(scaleType);
            this.H.setContentDescription(wi6.M0(2131743409, null));
            e7 e7Var2 = this.H;
            int i5 = p0c.c6;
            r1c.R(e7Var2, p0c.d0(p0c.v0(null, i5, false), 1, -1), null, r1c.M(i5), null);
            r1c.s(this.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
            bm.X3(this.H, false, 0.1f, true, false);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final lkc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r2;
                    lkc lkcVar = this.b;
                    switch (b2) {
                        case 0:
                            byte b3 = lkcVar.O;
                            if (b3 == 0) {
                                lkcVar.y0();
                                TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                                tLMethod_auth_recoverPassword.code = lkcVar.a0;
                                lkcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new fkc(lkcVar, (byte) 1));
                                return;
                            } else if (b3 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                                String M0 = wi6.M0(2131742189, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.U = M0;
                                deVar.S = wi6.M0(2131742190, null);
                                alertDialog$Builder.j(wi6.M0(2131742191, null), new ekc(lkcVar, (byte) 2));
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                lkcVar.showDialog(deVar);
                                TextView textView32 = (TextView) deVar.d(-1);
                                if (textView32 != null) {
                                    r1c.X(textView32, p0c.k7, null);
                                    return;
                                }
                                return;
                            } else if (b3 == 2) {
                                lkcVar.B0();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            if (lkcVar.O == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.X = true;
                                twoStepVerificationActivity.E = lkcVar.U;
                                twoStepVerificationActivity.F = false;
                                twoStepVerificationActivity.Y = lkcVar.J;
                                lkcVar.presentFragment(twoStepVerificationActivity, true);
                                cd6 cd6Var = lkcVar.g0;
                                if (cd6Var != null) {
                                    bm.g3(cd6Var);
                                    lkcVar.g0 = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            lkcVar.D0();
                            return;
                        case 3:
                            byte b4 = lkcVar.O;
                            lkcVar.M = true;
                            TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = lkcVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                r1c.s(lkcVar.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                    lkcVar.c0[3].L(-1);
                                    cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                                    cd9 cd9Var = lkcVar.c0[3];
                                    if (animatedDrawable != cd9Var) {
                                        lkcVar.a.setAnimation(cd9Var);
                                        lkcVar.c0[3].J(18, false, false);
                                    }
                                    lkcVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                r1c.s(lkcVar.H, p0c.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                    lkcVar.c0[3].L(18);
                                    cd9 animatedDrawable2 = lkcVar.a.getAnimatedDrawable();
                                    cd9 cd9Var2 = lkcVar.c0[3];
                                    if (animatedDrawable2 != cd9Var2) {
                                        lkcVar.a.setAnimation(cd9Var2);
                                    }
                                    lkcVar.c0[3].P(false, 0.0f);
                                    lkcVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = lkcVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            lkcVar.M = false;
                            return;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lkcVar.getParentActivity());
                            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder2.j(wi6.M0(2131745707, null), new ekc(lkcVar, (byte) 1));
                            String M02 = wi6.M0(2131745682, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = wi6.M0(2131745663, null);
                            lkcVar.showDialog(deVar2);
                            return;
                        default:
                            lkcVar.h0();
                            return;
                    }
                }
            });
            linearLayout.addView(this.H, o6f.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new kkc(this, (byte) 0));
            this.r.addView(linearLayout, o6f.e(-1, -2, 16));
            this.x.addView(this.r, o6f.o(-1, -2));
            a83 a83Var = new a83(context);
            this.b0 = a83Var;
            a83Var.setVisibility(8);
            ha1Var.addView(this.b0);
            lm6 lm6Var = new lm6((byte) 3, context, this);
            this.s = lm6Var;
            lm6Var.setTag(-33024);
            this.s.b(6, 1);
            for (ym2 ym2Var : this.s.f) {
                ym2Var.setShowSoftInputOnFocusCompat(!f0());
                ym2Var.addTextChangedListener(new cb2(this));
                ym2Var.setOnFocusChangeListener(new yt0(this, (byte) 20));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, o6f.t(-2, -2, 1, 0, 4, 0, 8));
            aoa aoaVar = new aoa(context, (nu9) null);
            this.y = aoaVar;
            this.x.addView(aoaVar, o6f.o(-1, -2));
            this.x.addView(this.e, o6f.o(-1, 50));
            if (b == 4) {
                TextView e03 = e0(context);
                this.f = e03;
                e03.setText(wi6.M0(2131745665, null));
                this.x.addView(this.f, o6f.o(-1, 50));
                this.f.setOnClickListener(new View.OnClickListener(this) {
                    public final lkc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        lkc lkcVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = lkcVar.O;
                                if (b3 == 0) {
                                    lkcVar.y0();
                                    TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                                    tLMethod_auth_recoverPassword.code = lkcVar.a0;
                                    lkcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new fkc(lkcVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                                    String M0 = wi6.M0(2131742189, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = M0;
                                    deVar.S = wi6.M0(2131742190, null);
                                    alertDialog$Builder.j(wi6.M0(2131742191, null), new ekc(lkcVar, (byte) 2));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    lkcVar.showDialog(deVar);
                                    TextView textView32 = (TextView) deVar.d(-1);
                                    if (textView32 != null) {
                                        r1c.X(textView32, p0c.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    lkcVar.B0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (lkcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = lkcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = lkcVar.J;
                                    lkcVar.presentFragment(twoStepVerificationActivity, true);
                                    cd6 cd6Var = lkcVar.g0;
                                    if (cd6Var != null) {
                                        bm.g3(cd6Var);
                                        lkcVar.g0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                lkcVar.D0();
                                return;
                            case 3:
                                byte b4 = lkcVar.O;
                                lkcVar.M = true;
                                TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = lkcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    r1c.s(lkcVar.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                        lkcVar.c0[3].L(-1);
                                        cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                                        cd9 cd9Var = lkcVar.c0[3];
                                        if (animatedDrawable != cd9Var) {
                                            lkcVar.a.setAnimation(cd9Var);
                                            lkcVar.c0[3].J(18, false, false);
                                        }
                                        lkcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    r1c.s(lkcVar.H, p0c.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                        lkcVar.c0[3].L(18);
                                        cd9 animatedDrawable2 = lkcVar.a.getAnimatedDrawable();
                                        cd9 cd9Var2 = lkcVar.c0[3];
                                        if (animatedDrawable2 != cd9Var2) {
                                            lkcVar.a.setAnimation(cd9Var2);
                                        }
                                        lkcVar.c0[3].P(false, 0.0f);
                                        lkcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = lkcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                lkcVar.M = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lkcVar.getParentActivity());
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(wi6.M0(2131745707, null), new ekc(lkcVar, (byte) 1));
                                String M02 = wi6.M0(2131745682, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = wi6.M0(2131745663, null);
                                lkcVar.showDialog(deVar2);
                                return;
                            default:
                                lkcVar.h0();
                                return;
                        }
                    }
                });
            }
            this.x.addView(this.h, o6f.o(-1, 50));
            this.fragmentView = ha1Var;
        }
        r1c.h(p0c.U6, null, this.fragmentView);
        String str = "";
        switch (b) {
            case 0:
            case 1:
                int i6 = 2131746005;
                if (this.U.has_password) {
                    this.simpleActionBar.setTitle(wi6.M0(2131746803, null));
                    this.c.setText(wi6.M0(2131746803, null));
                } else {
                    if (b == 0) {
                        i2 = 2131751661;
                    } else {
                        i2 = 2131746005;
                    }
                    String M0 = wi6.M0(i2, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.a0)) {
                    this.h.setVisibility(0);
                    this.h.setText(wi6.M0(2131742191, null));
                }
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                if (b == 0) {
                    i3 = 2131751072;
                } else {
                    i3 = 2131746005;
                }
                editTextBoldCursor2.setHint(wi6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor3 = this.n;
                if (b == 0) {
                    i6 = 2131751072;
                }
                editTextBoldCursor3.setContentDescription(wi6.M0(i6, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                if (b == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.I = z;
                bm.X3(this.H, false, 0.1f, true, false);
                cd9[] cd9VarArr = new cd9[7];
                this.c0 = cd9VarArr;
                cd9VarArr[0] = new cd9(2131624309, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[1] = new cd9(2131624310, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[c] = new cd9(2131624302, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[3] = new cd9(2131624311, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[4] = new cd9(2131624308, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[5] = new cd9(2131624307, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[6] = new cd9(2131624312, bm.M(120.0f), bm.M(120.0f), true, null);
                cd9 cd9Var = this.c0[6];
                cd9Var.h = true;
                cd9Var.L(19);
                this.c0[c].O(97, this.f0);
                G0(true);
                if (b == 1) {
                    dkc dkcVar = this.d0;
                    if (dkcVar != null) {
                        bm.r(dkcVar);
                    }
                    this.a.setAnimation(this.c0[6]);
                    this.a.d();
                    break;
                } else {
                    EditTextBoldCursor editTextBoldCursor4 = this.n;
                    ArrayList arrayList = editTextBoldCursor4.g1;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TextWatcher textWatcher = (TextWatcher) obj;
                        textWatcher.beforeTextChanged("", 0, editTextBoldCursor4.length(), editTextBoldCursor4.length());
                        textWatcher.onTextChanged(editTextBoldCursor4.getText(), 0, editTextBoldCursor4.length(), editTextBoldCursor4.length());
                        textWatcher.afterTextChanged(editTextBoldCursor4.getText());
                    }
                    G0(true);
                    break;
                }
            case 2:
                this.simpleActionBar.setTitle(wi6.M0(2131747037, null));
                this.h.setVisibility(0);
                this.h.setText(wi6.M0(2131742191, null));
                this.c.setText(wi6.M0(2131747037, null));
                this.d.setText(wi6.M0(2131747036, null));
                this.d.setVisibility(0);
                this.n.setHint(wi6.M0(2131747035, null));
                this.n.setContentDescription(wi6.M0(2131747035, null));
                this.n.setImeOptions(268435461);
                this.a.f(2131624304, 120, 120, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(wi6.M0(2131745936, null));
                if (!this.Z) {
                    this.h.setText(wi6.M0(2131742191, null));
                }
                this.c.setText(wi6.M0(2131745936, null));
                this.d.setText(wi6.M0(2131745937, null));
                this.d.setVisibility(0);
                this.n.setHint(wi6.M0(2131746969, null));
                this.n.setContentDescription(wi6.M0(2131746969, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(2131624303, 120, 120, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(wi6.M0(2131747030, null));
                this.c.setText(wi6.M0(2131747030, null));
                this.b0.setVisibility(0);
                this.r.setVisibility(8);
                String str2 = this.U.email_unconfirmed_pattern;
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
                    int i8 = lastIndexOf + 1;
                    obj2.c = i8;
                    valueOf.setSpan(new hzb(obj2, 0), indexOf, i8, 0);
                }
                this.d.setText(bm.n0(wi6.M0(2131745669, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(2131624306, 120, 120, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(wi6.M0(2131743096, null));
                this.c.setText(wi6.M0(2131743096, null));
                this.r.setVisibility(8);
                this.b0.setVisibility(0);
                j1b j1bVar2 = this.d;
                String str3 = this.U.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                j1bVar2.setText(wi6.a0("EmailPasswordConfirmText2", null, 2131751155, str));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(wi6.M0(2131745710, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final lkc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        lkc lkcVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = lkcVar.O;
                                if (b3 == 0) {
                                    lkcVar.y0();
                                    TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = new TLMethod_auth_recoverPassword();
                                    tLMethod_auth_recoverPassword.code = lkcVar.a0;
                                    lkcVar.getConnectionsManager().sendRequest(tLMethod_auth_recoverPassword, new fkc(lkcVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                                    String M02 = wi6.M0(2131742189, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = M02;
                                    deVar.S = wi6.M0(2131742190, null);
                                    alertDialog$Builder.j(wi6.M0(2131742191, null), new ekc(lkcVar, (byte) 2));
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    lkcVar.showDialog(deVar);
                                    TextView textView32 = (TextView) deVar.d(-1);
                                    if (textView32 != null) {
                                        r1c.X(textView32, p0c.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    lkcVar.B0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (lkcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = lkcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = lkcVar.J;
                                    lkcVar.presentFragment(twoStepVerificationActivity, true);
                                    cd6 cd6Var = lkcVar.g0;
                                    if (cd6Var != null) {
                                        bm.g3(cd6Var);
                                        lkcVar.g0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                lkcVar.D0();
                                return;
                            case 3:
                                byte b4 = lkcVar.O;
                                lkcVar.M = true;
                                TransformationMethod transformationMethod = lkcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = lkcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    r1c.s(lkcVar.H, p0c.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                        lkcVar.c0[3].L(-1);
                                        cd9 animatedDrawable = lkcVar.a.getAnimatedDrawable();
                                        cd9 cd9Var2 = lkcVar.c0[3];
                                        if (animatedDrawable != cd9Var2) {
                                            lkcVar.a.setAnimation(cd9Var2);
                                            lkcVar.c0[3].J(18, false, false);
                                        }
                                        lkcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    r1c.s(lkcVar.H, p0c.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && lkcVar.n.length() > 0 && lkcVar.n.hasFocus()) {
                                        lkcVar.c0[3].L(18);
                                        cd9 animatedDrawable2 = lkcVar.a.getAnimatedDrawable();
                                        cd9 cd9Var22 = lkcVar.c0[3];
                                        if (animatedDrawable2 != cd9Var22) {
                                            lkcVar.a.setAnimation(cd9Var22);
                                        }
                                        lkcVar.c0[3].P(false, 0.0f);
                                        lkcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = lkcVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                lkcVar.M = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lkcVar.getParentActivity());
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(wi6.M0(2131745707, null), new ekc(lkcVar, (byte) 1));
                                String M022 = wi6.M0(2131745682, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M022;
                                deVar2.U = wi6.M0(2131745663, null);
                                lkcVar.showDialog(deVar2);
                                return;
                            default:
                                lkcVar.h0();
                                return;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(2131624306, 120, 120, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(wi6.M0(2131743408, null));
                this.d.setText(wi6.M0(2131745132, null));
                this.b.setText(wi6.M0(2131743410, null));
                this.d.setVisibility(0);
                this.a.f(2131624305, 140, 140, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(wi6.M0(2131743412, null));
                this.d.setText(wi6.M0(2131743411, null));
                if (this.Y) {
                    this.b.setText(wi6.M0(2131743414, null));
                } else {
                    boolean z2 = this.K;
                    TextView textView4 = this.b;
                    if (z2) {
                        textView4.setText(wi6.M0(2131751727, null));
                    } else {
                        textView4.setText(wi6.M0(2131743413, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624353, 160, 160, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(wi6.M0(2131746809, null));
                this.c.setText(wi6.M0(2131746809, null));
                this.d.setText(wi6.M0(2131752116, null));
                this.d.setVisibility(0);
                this.e.setText(wi6.M0(2131750542, null));
                this.e.setVisibility(0);
                this.n.setHint(wi6.M0(2131748395, null));
                this.n.setContentDescription(wi6.M0(2131748395, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624359, 120, 120, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(wi6.M0(2131752115, null));
                this.d.setText(wi6.M0(2131752114, null));
                this.b.setText(wi6.M0(2131752117, null));
                this.d.setVisibility(0);
                this.a.f(2131624358, 140, 140, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor5 = this.n;
        if (editTextBoldCursor5 != null) {
            editTextBoldCursor5.addTextChangedListener(new kkc(this, (byte) 1));
        }
        K0();
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    public final void d0(Runnable runnable) {
        int i = 0;
        while (true) {
            lm6 lm6Var = this.s;
            ym2[] ym2VarArr = lm6Var.f;
            if (i < ym2VarArr.length) {
                ym2 ym2Var = ym2VarArr[i];
                ym2Var.postDelayed(new v88(ym2Var, (byte) 1), i * 75);
                i++;
            } else {
                lm6Var.postDelayed(new pfc(this, runnable, (byte) 8), (ym2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean f0() {
        byte b = this.O;
        if ((b == 5 || b == 4) && !bm.S1()) {
            Point point = bm.q;
            if (point.x < point.y && !bm.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void finishFragment() {
        if (this.J >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle j = xu2.j("afterSignup", true);
            qq6 qq6Var = new qq6();
            qq6Var.u0(j);
            presentFragment(qq6Var, true);
            return;
        }
        super.finishFragment();
    }

    public final boolean g0() {
        byte b = this.O;
        if (b != 6 && b != 9 && b != 7) {
            return false;
        }
        return true;
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.B6));
        return arrayList;
    }

    public final void h0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_resendPasswordEmail(), new eh2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131745709, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = wi6.M0(2131743408, null);
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        showDialog(deVar);
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        byte b = this.O;
        if (b != 7 && b != 9) {
            return false;
        }
        return true;
    }

    public final void i0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        xw7.f(this.currentAccount).k(xw7.r0, new Object[0]);
        finishFragment();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.J >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            if (!TwoStepVerificationActivity.b0(password, false)) {
                dk.u0(getParentActivity(), wi6.M0(2131743297, null), true);
                return;
            }
            this.T = !TextUtils.isEmpty(this.U.email_unconfirmed_pattern);
            TwoStepVerificationActivity.f0(this.U);
            if (!this.S && this.Y) {
                TL_account.Password password2 = this.U;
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
                    if (!this.T && passwordKdfAlgo != null) {
                        xw7.f(this.currentAccount).k(xw7.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.N) {
                x0();
                D0();
            }
            xw7.f(this.currentAccount).k(xw7.s0, this.U);
        }
    }

    public final void k0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.f0(password);
            xw7.f(this.currentAccount).k(xw7.s0, this.U);
            D0();
        }
    }

    public final void l0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new fkc(this, (byte) 4), 8);
            return;
        }
        x0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(wi6.M0(2131752113, null));
            r1c.X(this.d, p0c.j7, null);
            A0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = wi6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = wi6.G(intValue / 60, "Minutes", new Object[0]);
            }
            H0(wi6.M0(2131689472, null), wi6.a0("FloodWaitTime", null, 2131750637, G));
        } else {
            H0(wi6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void m0(byte[] bArr) {
        byte[] bArr2;
        TLMethod_account_getPasswordSettings tLMethod_account_getPasswordSettings = new TLMethod_account_getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.U.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = x2a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        nwa nwaVar = new nwa(this, bArr2, (byte) 25);
        TL_account.Password password = this.U;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = x2a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            tLMethod_account_getPasswordSettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                nwaVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_getPasswordSettings, nwaVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        nwaVar.run(null, tL_error2);
    }

    public final void n0(String str) {
        lkc lkcVar = new lkc(this.currentAccount, 0, this.U);
        lkcVar.K = this.K;
        lkcVar.L.addAll(this.L);
        lkcVar.L.add(this);
        lkcVar.a0 = str;
        lkcVar.J = this.J;
        presentFragment(lkcVar, true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.J >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            if (z) {
                I0();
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
            if (this.O == 2 && bm.Q1()) {
                this.a.setVisibility(8);
            } else if (!g0()) {
                fd9 fd9Var = this.a;
                Point point = bm.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                fd9Var.setVisibility(i);
            }
        }
        a83 a83Var = this.b0;
        if (a83Var != null) {
            if (!f0()) {
                i2 = 8;
            }
            a83Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = false;
        dkc dkcVar = this.d0;
        if (dkcVar != null) {
            bm.r(dkcVar);
            this.d0 = null;
        }
        if (this.c0 != null) {
            int i = 0;
            while (true) {
                cd9[] cd9VarArr = this.c0;
                if (i >= cd9VarArr.length) {
                    break;
                }
                cd9VarArr[i].y(false);
                i++;
            }
            this.c0 = null;
        }
        bm.C2(getParentActivity(), this.classGuid);
        if (f0()) {
            bm.D2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.S = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.S = false;
        bm.Z2(getParentActivity(), this.classGuid);
        if (f0()) {
            bm.a3(getParentActivity(), this.classGuid);
            bm.x1(this.fragmentView);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !f0()) {
                bm.h3(new dkc(this, (byte) 1), 200L);
            }
            lm6 lm6Var = this.s;
            if (lm6Var != null && lm6Var.getVisibility() == 0) {
                bm.h3(new dkc(this, (byte) 2), 200L);
            }
        }
    }

    public final void p0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        xw7 f = xw7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password = this.U;
        f.k(xw7.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.R, this.Q, null, this.P);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.U;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.B0(password2, this.V, this.W, this.X);
        twoStepVerificationActivity.Y = this.J;
        presentFragment(twoStepVerificationActivity, true);
        xw7.f(this.currentAccount).k(xw7.s0, this.U);
        cd6 cd6Var = this.g0;
        if (cd6Var != null) {
            bm.g3(cd6Var);
            this.g0 = null;
        }
    }

    public final void q0() {
        if (this.U.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(wi6.M0(2131747424, null), new ekc(this, (byte) 4));
            boolean z = this.U.has_recovery;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.U = wi6.M0(2131742188, null);
            } else {
                deVar.U = wi6.M0(2131742187, null);
            }
            deVar.S = wi6.M0(2131742172, null);
            Dialog showDialog = showDialog(deVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
                return;
            }
            return;
        }
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TL_account.Password password = this.U;
        password.has_password = true;
        password.has_recovery = true;
        password.email_unconfirmed_pattern = "";
        lkc lkcVar = new lkc(7, password);
        lkcVar.K = this.K;
        lkcVar.E0(this.V, this.W, this.X, this.Z);
        lkcVar.L.addAll(arrayList);
        lkcVar.Y = this.Y;
        lkcVar.J = this.J;
        presentFragment(lkcVar, true);
        xw7 f = xw7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password2 = this.U;
        f.k(xw7.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.R, this.Q, null, this.P);
        xw7.f(this.currentAccount).k(xw7.s0, this.U);
    }

    public final void r0(TLRPC.TL_error tL_error) {
        x0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            TL_account.Password password = this.U;
            password.has_recovery = false;
            password.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.B0(password, this.V, this.W, this.X);
            twoStepVerificationActivity.Y = this.J;
            presentFragment(twoStepVerificationActivity, true);
            xw7.f(this.currentAccount).k(xw7.t0, new Object[0]);
            cd6 cd6Var = this.g0;
            if (cd6Var != null) {
                bm.g3(cd6Var);
                this.g0 = null;
            }
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.f0(password);
            F0(z);
            xw7.f(this.currentAccount).k(xw7.s0, this.U);
        }
    }

    public final void t0(byte[] bArr) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password = this.U;
        password.has_password = true;
        if (!password.has_recovery) {
            password.has_recovery = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        }
        TL_account.Password password2 = this.U;
        if (bArr == null) {
            bArr = this.V;
        }
        twoStepVerificationActivity.B0(password2, bArr, this.W, this.X);
        twoStepVerificationActivity.Y = this.J;
        presentFragment(twoStepVerificationActivity, true);
        xw7.f(this.currentAccount).k(xw7.s0, this.U);
        cd6 cd6Var = this.g0;
        if (cd6Var != null) {
            bm.g3(cd6Var);
            this.g0 = null;
        }
    }

    public final void u0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new ca1((byte) 11, this, z), 8);
            return;
        }
        x0();
        int i = xw7.r0;
        ArrayList arrayList = this.L;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                int i2 = xw7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    xw7.f(this.currentAccount).k(xw7.t0, new Object[0]);
                    xw7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.U.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(wi6.M0(2131747424, null), new n2a(this, bArr, (byte) 20));
                        de deVar = alertDialog$Builder.a;
                        if (str == null && (password = this.U) != null && password.has_password) {
                            deVar.U = wi6.M0(2131742187, null);
                        } else {
                            deVar.U = wi6.M0(2131742178, null);
                        }
                        deVar.S = wi6.M0(2131742172, null);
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
                    TL_account.Password password2 = this.U;
                    password2.has_password = true;
                    if (!password2.has_recovery) {
                        password2.has_recovery = !TextUtils.isEmpty(password2.email_unconfirmed_pattern);
                    }
                    if (this.Y) {
                        xw7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    lkc lkcVar = new lkc(7, this.U);
                    lkcVar.K = this.K;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.V;
                    }
                    lkcVar.E0(bArr3, this.W, this.X, this.Z);
                    lkcVar.Y = this.Y;
                    lkcVar.J = this.J;
                    presentFragment(lkcVar, true);
                    xw7.f(this.currentAccount).k(i2, this.U);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                H0(wi6.M0(2131689472, null), wi6.M0(2131747038, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                H0(wi6.M0(2131689472, null), wi6.M0(2131751156, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = wi6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = wi6.G(intValue / 60, "Minutes", new Object[0]);
                }
                H0(wi6.M0(2131689472, null), wi6.a0("FloodWaitTime", null, 2131750637, G));
            } else {
                H0(wi6.M0(2131689472, null), tL_error.text);
            }
        } else {
            xw7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            xw7 f = xw7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.U;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.R;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.Q, str2, this.P);
            TL_account.Password password4 = this.U;
            password4.email_unconfirmed_pattern = this.R;
            lkc lkcVar2 = new lkc(5, password4);
            lkcVar2.K = this.K;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.V;
            }
            lkcVar2.E0(bArr2, this.W, this.X, this.Z);
            lkcVar2.Y = this.Y;
            lkcVar2.J = this.J;
            presentFragment(lkcVar2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TLMethod tLMethod, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP;
        if (tLMethod instanceof TLMethod_account_updatePasswordSettings) {
            TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = (TLMethod_account_updatePasswordSettings) tLMethod;
            if (tLMethod_account_updatePasswordSettings.password == null) {
                TL_account.Password password = this.U;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    tL_inputCheckPasswordSRP = x2a.d(this.V, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                tLMethod_account_updatePasswordSettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] k1 = bm.k1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.U.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = k1;
                bArr = x2a.c(k1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        qi2 qi2Var = new qi2(this, z, bArr, str, passwordinputsettings, (byte) 6);
        if (!z) {
            if (str != null && (bArr3 = this.X) != null && bArr3.length == 32) {
                TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = this.U.new_secure_algo;
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                    TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                    byte[] m = Utilities.m(bArr2, tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                    byte[] bArr4 = new byte[32];
                    System.arraycopy(m, 0, bArr4, 0, 32);
                    byte[] bArr5 = new byte[16];
                    System.arraycopy(m, 32, bArr5, 0, 16);
                    byte[] bArr6 = new byte[32];
                    System.arraycopy(this.X, 0, bArr6, 0, 32);
                    Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                    TLRPC.TL_secureSecretSettings tL_secureSecretSettings = new TLRPC.TL_secureSecretSettings();
                    passwordinputsettings.new_secure_settings = tL_secureSecretSettings;
                    tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                    tL_secureSecretSettings.secure_secret = bArr6;
                    tL_secureSecretSettings.secure_secret_id = this.W;
                    passwordinputsettings.flags |= 4;
                }
            }
            TLRPC.PasswordKdfAlgo passwordKdfAlgo3 = this.U.new_algo;
            if (passwordKdfAlgo3 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                if (str != null) {
                    byte[] b = x2a.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        qi2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, qi2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            qi2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, qi2Var, 10);
    }

    public final void w0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void x0() {
        gxa gxaVar = this.E;
        if (gxaVar != null) {
            gxaVar.b(false);
        }
    }

    public final void y0() {
        gxa gxaVar;
        if (getParentActivity() != null && !getParentActivity().isFinishing() && (gxaVar = this.E) != null) {
            gxaVar.b(true);
        }
    }

    public final void z0() {
        ym2[] ym2VarArr;
        for (ym2 ym2Var : this.s.f) {
            ym2Var.setText("");
            ym2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        bm.E3(8.0f, this.s, new dkc(this, (byte) 5));
    }

    public void C0() {
    }

    public lkc(int i, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new dkc(this, (byte) 8);
        this.f0 = new dkc(this, (byte) 0);
        this.O = i;
        this.U = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new fkc(this, (byte) 0), 10);
            return;
        }
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
