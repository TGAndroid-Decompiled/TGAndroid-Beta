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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public class tfc extends e {
    public tta E;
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
    public ca9 a;
    public String a0;
    public TextView b;
    public r73 b0;
    public TextView c;
    public z99[] c0;
    public xxa d;
    public lfc d0;
    public TextView e;
    public final Runnable e0;
    public TextView f;
    public final Runnable f0;
    public pb6 g0;
    public TextView h;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public xk6 s;
    public c6a w;
    public u1 x;
    public mka y;

    public tfc(int i, int i2, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new lfc(this, (byte) 8);
        this.f0 = new lfc(this, (byte) 0);
        this.currentAccount = i;
        this.O = i2;
        this.U = password;
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.U == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nfc(this, (byte) 0), 10);
            }
        }
    }

    public static xv5 c0(tfc tfcVar) {
        return tfcVar.mSystemInsets;
    }

    public static xv5 d0(tfc tfcVar) {
        return tfcVar.mSystemInsets;
    }

    public static TextView f0(Context context) {
        int i;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        textView.setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(textView, jwb.q6, null);
        textView.setBackground(jwb.M0(false));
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
        am.D3(5.0f, this.r, null);
    }

    public final void B0() {
        TL_account.Password password = this.U;
        if (!password.has_recovery) {
            tfc tfcVar = new tfc(this.currentAccount, 3, password);
            tfcVar.K = this.K;
            tfcVar.E0(this.V, this.W, this.X, this.Z);
            tfcVar.P = this.P;
            tfcVar.Q = this.Q;
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = tfcVar.L;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            tfcVar.Y = this.Y;
            tfcVar.J = this.J;
            presentFragment(tfcVar);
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
                        am.D3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), jh6.M0(2131747104, null), 0).show();
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.O == 0) {
                            i = 1;
                        }
                        tfc tfcVar = new tfc(i2, i, this.U);
                        tfcVar.K = this.K;
                        tfcVar.P = this.n.getText().toString();
                        tfcVar.E0(this.V, this.W, this.X, this.Z);
                        tfcVar.a0 = this.a0;
                        tfcVar.L.addAll(this.L);
                        tfcVar.L.add(this);
                        tfcVar.Y = this.Y;
                        tfcVar.J = this.J;
                        presentFragment(tfcVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.Q = obj;
                    if (obj.equalsIgnoreCase(this.P)) {
                        try {
                            Toast.makeText(getParentActivity(), jh6.M0(2131747106, null), 0).show();
                        } catch (Exception e2) {
                            lf4.g(e2, true);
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
                    TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
                    tL_auth_checkRecoveryPassword.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new g1b(this, code, (byte) 18), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new nfc(this, (byte) 2), 10);
                    y0();
                    return;
                case 6:
                    TL_account.Password password = this.U;
                    if (password == null) {
                        y0();
                        this.N = true;
                        return;
                    }
                    tfc tfcVar2 = new tfc(this.currentAccount, 0, password);
                    tfcVar2.K = this.K;
                    tfcVar2.Y = this.Y;
                    tfcVar2.J = this.J;
                    presentFragment(tfcVar2, true);
                    return;
                case 7:
                    if (this.Y) {
                        finishFragment();
                        return;
                    } else if (this.K) {
                        Bundle k = ku2.k("afterSignup", true);
                        bp6 bp6Var = new bp6();
                        bp6Var.u0(k);
                        presentFragment(bp6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.B0(this.U, this.V, this.W, this.X);
                        twoStepVerificationActivity.Y = this.J;
                        presentFragment(twoStepVerificationActivity, true);
                        pb6 pb6Var = this.g0;
                        if (pb6Var != null) {
                            am.f3(pb6Var);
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
                    byte[] j1 = am.j1(obj3);
                    y0();
                    Utilities.e.b(new ofc(this, j1, (byte) 0));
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
        TL_account.updatePasswordSettings updatepasswordsettings;
        if (z && this.T && this.U.has_password) {
            y0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new nfc(this, (byte) 3));
            return;
        }
        String str = this.P;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            djc.h(this.currentAccount).t();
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
            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
            tL_auth_recoverPassword.code = this.a0;
            tL_auth_recoverPassword.new_settings = passwordinputsettings;
            tL_auth_recoverPassword.flags |= 1;
            updatepasswordsettings = tL_auth_recoverPassword;
        } else {
            TL_account.updatePasswordSettings updatepasswordsettings2 = new TL_account.updatePasswordSettings();
            byte[] bArr = this.V;
            if (bArr == null || bArr.length == 0 || (z && this.T)) {
                updatepasswordsettings2.password = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            updatepasswordsettings2.new_settings = passwordinputsettings;
            updatepasswordsettings = updatepasswordsettings2;
        }
        TL_account.updatePasswordSettings updatepasswordsettings3 = updatepasswordsettings;
        y0();
        Utilities.e.b(new ig7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void G0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tfc.G0(boolean):void");
    }

    public final void H0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        showDialog(ceVar);
    }

    public final void I0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131742425, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.G(this.J, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(jh6.M0(2131743507, null), null);
        alertDialog$Builder.g(jh6.M0(2131750548, null), new mfc(this, (byte) 0));
        hxb.X((TextView) alertDialog$Builder.o().d(-2), jwb.q7, null);
    }

    public final void J0() {
        boolean z;
        if (this.c != null && this.simpleActionBar != null) {
            if (this.w.getScrollY() > this.c.getBottom() - am.M(8.0f)) {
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
                ofFloat.addUpdateListener(new pmb(this, (byte) 14));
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
        mka mkaVar = this.y;
        if (!z) {
            i = 8;
        }
        mkaVar.setVisibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        nm2[] nm2VarArr;
        int i2;
        int i3;
        boolean z;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new rfc(this));
        byte b = this.O;
        if (b == 5) {
            this.simpleActionBar.D().a(0, 2131231250).g(1, jh6.M0(2131754943, null));
        }
        if (!h0()) {
            tta C = this.simpleActionBar.C(2, jh6.M0(2131747912, null), null, null);
            this.E = C;
            if (b != 5 && b != 4) {
                if (b != 2) {
                    C.a(false, false);
                }
            } else {
                C.c(false, false);
            }
        }
        TextView f0 = f0(context);
        this.h = f0;
        f0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final tfc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                tfc tfcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = tfcVar.O;
                        if (b3 == 0) {
                            tfcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = tfcVar.a0;
                            tfcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nfc(tfcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                            String M0 = jh6.M0(2131742292, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.U = M0;
                            ceVar.S = jh6.M0(2131742293, null);
                            alertDialog$Builder.j(jh6.M0(2131742294, null), new mfc(tfcVar, (byte) 2));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            tfcVar.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            tfcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (tfcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = tfcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = tfcVar.J;
                            tfcVar.presentFragment(twoStepVerificationActivity, true);
                            pb6 pb6Var = tfcVar.g0;
                            if (pb6Var != null) {
                                am.f3(pb6Var);
                                tfcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tfcVar.D0();
                        return;
                    case 3:
                        byte b4 = tfcVar.O;
                        tfcVar.M = true;
                        TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = tfcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            hxb.s(tfcVar.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                tfcVar.c0[3].L(-1);
                                z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                                z99 z99Var = tfcVar.c0[3];
                                if (animatedDrawable != z99Var) {
                                    tfcVar.a.setAnimation(z99Var);
                                    tfcVar.c0[3].J(18, false, false);
                                }
                                tfcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            hxb.s(tfcVar.H, jwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                tfcVar.c0[3].L(18);
                                z99 animatedDrawable2 = tfcVar.a.getAnimatedDrawable();
                                z99 z99Var2 = tfcVar.c0[3];
                                if (animatedDrawable2 != z99Var2) {
                                    tfcVar.a.setAnimation(z99Var2);
                                }
                                tfcVar.c0[3].P(false, 0.0f);
                                tfcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        tfcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tfcVar.getParentActivity());
                        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(jh6.M0(2131745773, null), new mfc(tfcVar, (byte) 1));
                        String M02 = jh6.M0(2131745748, null);
                        ce ceVar2 = alertDialog$Builder2.a;
                        ceVar2.S = M02;
                        ceVar2.U = jh6.M0(2131745729, null);
                        tfcVar.showDialog(ceVar2);
                        return;
                    default:
                        tfcVar.i0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b == 2 && am.P1()) {
            this.a.setVisibility(8);
        } else if (!h0()) {
            ca9 ca9Var = this.a;
            Point point = am.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            ca9Var.setVisibility(i);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i4 = jwb.G6;
        hxb.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(am.M(20.0f), 0, am.M(20.0f), 0);
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xxaVar.setTag(-33024);
        hxb.X(this.d, jwb.D6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(am.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(am.M(20.0f), 0, am.M(20.0f), 0);
        TextView f02 = f0(context);
        this.e = f02;
        f02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final tfc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                tfc tfcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = tfcVar.O;
                        if (b3 == 0) {
                            tfcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = tfcVar.a0;
                            tfcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nfc(tfcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                            String M0 = jh6.M0(2131742292, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.U = M0;
                            ceVar.S = jh6.M0(2131742293, null);
                            alertDialog$Builder.j(jh6.M0(2131742294, null), new mfc(tfcVar, (byte) 2));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            tfcVar.showDialog(ceVar);
                            TextView textView3 = (TextView) ceVar.d(-1);
                            if (textView3 != null) {
                                hxb.X(textView3, jwb.q7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            tfcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (tfcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = tfcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = tfcVar.J;
                            tfcVar.presentFragment(twoStepVerificationActivity, true);
                            pb6 pb6Var = tfcVar.g0;
                            if (pb6Var != null) {
                                am.f3(pb6Var);
                                tfcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tfcVar.D0();
                        return;
                    case 3:
                        byte b4 = tfcVar.O;
                        tfcVar.M = true;
                        TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = tfcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            hxb.s(tfcVar.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                tfcVar.c0[3].L(-1);
                                z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                                z99 z99Var = tfcVar.c0[3];
                                if (animatedDrawable != z99Var) {
                                    tfcVar.a.setAnimation(z99Var);
                                    tfcVar.c0[3].J(18, false, false);
                                }
                                tfcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            hxb.s(tfcVar.H, jwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                tfcVar.c0[3].L(18);
                                z99 animatedDrawable2 = tfcVar.a.getAnimatedDrawable();
                                z99 z99Var2 = tfcVar.c0[3];
                                if (animatedDrawable2 != z99Var2) {
                                    tfcVar.a.setAnimation(z99Var2);
                                }
                                tfcVar.c0[3].P(false, 0.0f);
                                tfcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        tfcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tfcVar.getParentActivity());
                        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(jh6.M0(2131745773, null), new mfc(tfcVar, (byte) 1));
                        String M02 = jh6.M0(2131745748, null);
                        ce ceVar2 = alertDialog$Builder2.a;
                        ceVar2.S = M02;
                        ceVar2.U = jh6.M0(2131745729, null);
                        tfcVar.showDialog(ceVar2);
                        return;
                    default:
                        tfcVar.i0();
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        this.b.setGravity(17);
        hxb.X(this.b, jwb.Hi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(am.o());
        this.b.setBackground(awb.f(jwb.Di, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final tfc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                tfc tfcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = tfcVar.O;
                        if (b3 == 0) {
                            tfcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = tfcVar.a0;
                            tfcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nfc(tfcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                            String M0 = jh6.M0(2131742292, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.U = M0;
                            ceVar.S = jh6.M0(2131742293, null);
                            alertDialog$Builder.j(jh6.M0(2131742294, null), new mfc(tfcVar, (byte) 2));
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            tfcVar.showDialog(ceVar);
                            TextView textView32 = (TextView) ceVar.d(-1);
                            if (textView32 != null) {
                                hxb.X(textView32, jwb.q7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            tfcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (tfcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = tfcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = tfcVar.J;
                            tfcVar.presentFragment(twoStepVerificationActivity, true);
                            pb6 pb6Var = tfcVar.g0;
                            if (pb6Var != null) {
                                am.f3(pb6Var);
                                tfcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tfcVar.D0();
                        return;
                    case 3:
                        byte b4 = tfcVar.O;
                        tfcVar.M = true;
                        TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = tfcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            hxb.s(tfcVar.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                tfcVar.c0[3].L(-1);
                                z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                                z99 z99Var = tfcVar.c0[3];
                                if (animatedDrawable != z99Var) {
                                    tfcVar.a.setAnimation(z99Var);
                                    tfcVar.c0[3].J(18, false, false);
                                }
                                tfcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            hxb.s(tfcVar.H, jwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                tfcVar.c0[3].L(18);
                                z99 animatedDrawable2 = tfcVar.a.getAnimatedDrawable();
                                z99 z99Var2 = tfcVar.c0[3];
                                if (animatedDrawable2 != z99Var2) {
                                    tfcVar.a.setAnimation(z99Var2);
                                }
                                tfcVar.c0[3].P(false, 0.0f);
                                tfcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        tfcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tfcVar.getParentActivity());
                        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(jh6.M0(2131745773, null), new mfc(tfcVar, (byte) 1));
                        String M02 = jh6.M0(2131745748, null);
                        ce ceVar2 = alertDialog$Builder2.a;
                        ceVar2.S = M02;
                        ceVar2.U = jh6.M0(2131745729, null);
                        tfcVar.showDialog(ceVar2);
                        return;
                    default:
                        tfcVar.i0();
                        return;
                }
            }
        });
        if (b != 6 && b != 7 && b != 9) {
            c = 2;
            this.c.setTypeface(am.o());
            this.c.setTextSize(1, 20.0f);
        } else {
            c = 2;
            this.c.setTypeface(am.o());
            this.c.setTextSize(1, 24.0f);
        }
        u1 u1Var = new u1(context, (byte) 9);
        this.x = u1Var;
        u1Var.setOrientation(1);
        c6a c6aVar = new c6a(context, this.x, this.resourceProvider, false);
        this.w = c6aVar;
        c6aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (h0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, b1f.r(-2, -2, 1));
            this.x.addView(this.c, b1f.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, b1f.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), b1f.o(-1, 82));
            pgb pgbVar = new pgb((byte) 6, context, this);
            pgbVar.addView(this.w, b1f.c(-1.0f, -1));
            pgbVar.addView(this.b, b1f.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = pgbVar;
        } else {
            ha1 ha1Var = new ha1((byte) 10, context, this);
            ha1Var.addView(this.w);
            this.w.M.add(new lfc(this, (byte) 6));
            this.x.addView(this.a, b1f.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, b1f.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, b1f.t(-1, -2, 49, 0, 8, 0, 0));
            this.x.addView(new Space(context), b1f.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            hxb.v(this.n, jwb.l6, null);
            hxb.X(this.n, i4, null);
            hxb.D(this.n, jwb.H6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(am.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new t6(this, (byte) 29));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, b1f.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.H = e7Var;
            e7Var.setImageResource(2131232234);
            this.H.setScaleType(scaleType);
            this.H.setContentDescription(jh6.M0(2131743506, null));
            e7 e7Var2 = this.H;
            int i5 = jwb.i6;
            hxb.R(e7Var2, jwb.f0(jwb.x0(null, i5, false), 1, -1), null, hxb.M(i5), null);
            hxb.s(this.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
            am.W3(this.H, false, 0.1f, true, false);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final tfc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r2;
                    tfc tfcVar = this.b;
                    switch (b2) {
                        case 0:
                            byte b3 = tfcVar.O;
                            if (b3 == 0) {
                                tfcVar.y0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = tfcVar.a0;
                                tfcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nfc(tfcVar, (byte) 1));
                                return;
                            } else if (b3 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                                String M0 = jh6.M0(2131742292, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.U = M0;
                                ceVar.S = jh6.M0(2131742293, null);
                                alertDialog$Builder.j(jh6.M0(2131742294, null), new mfc(tfcVar, (byte) 2));
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                tfcVar.showDialog(ceVar);
                                TextView textView32 = (TextView) ceVar.d(-1);
                                if (textView32 != null) {
                                    hxb.X(textView32, jwb.q7, null);
                                    return;
                                }
                                return;
                            } else if (b3 == 2) {
                                tfcVar.B0();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            if (tfcVar.O == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.X = true;
                                twoStepVerificationActivity.E = tfcVar.U;
                                twoStepVerificationActivity.F = false;
                                twoStepVerificationActivity.Y = tfcVar.J;
                                tfcVar.presentFragment(twoStepVerificationActivity, true);
                                pb6 pb6Var = tfcVar.g0;
                                if (pb6Var != null) {
                                    am.f3(pb6Var);
                                    tfcVar.g0 = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            tfcVar.D0();
                            return;
                        case 3:
                            byte b4 = tfcVar.O;
                            tfcVar.M = true;
                            TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                hxb.s(tfcVar.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                    tfcVar.c0[3].L(-1);
                                    z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                                    z99 z99Var = tfcVar.c0[3];
                                    if (animatedDrawable != z99Var) {
                                        tfcVar.a.setAnimation(z99Var);
                                        tfcVar.c0[3].J(18, false, false);
                                    }
                                    tfcVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                hxb.s(tfcVar.H, jwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                    tfcVar.c0[3].L(18);
                                    z99 animatedDrawable2 = tfcVar.a.getAnimatedDrawable();
                                    z99 z99Var2 = tfcVar.c0[3];
                                    if (animatedDrawable2 != z99Var2) {
                                        tfcVar.a.setAnimation(z99Var2);
                                    }
                                    tfcVar.c0[3].P(false, 0.0f);
                                    tfcVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = tfcVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            tfcVar.M = false;
                            return;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tfcVar.getParentActivity());
                            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder2.j(jh6.M0(2131745773, null), new mfc(tfcVar, (byte) 1));
                            String M02 = jh6.M0(2131745748, null);
                            ce ceVar2 = alertDialog$Builder2.a;
                            ceVar2.S = M02;
                            ceVar2.U = jh6.M0(2131745729, null);
                            tfcVar.showDialog(ceVar2);
                            return;
                        default:
                            tfcVar.i0();
                            return;
                    }
                }
            });
            linearLayout.addView(this.H, b1f.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new sfc(this, (byte) 0));
            this.r.addView(linearLayout, b1f.e(-1, -2, 16));
            this.x.addView(this.r, b1f.o(-1, -2));
            r73 r73Var = new r73(context);
            this.b0 = r73Var;
            r73Var.setVisibility(8);
            ha1Var.addView(this.b0);
            xk6 xk6Var = new xk6((byte) 3, context, this);
            this.s = xk6Var;
            xk6Var.setTag(-33024);
            this.s.b(6, 1);
            for (nm2 nm2Var : this.s.f) {
                nm2Var.setShowSoftInputOnFocusCompat(!g0());
                nm2Var.addTextChangedListener(new ab2(this));
                nm2Var.setOnFocusChangeListener(new cu0(this, (byte) 20));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, b1f.t(-2, -2, 1, 0, 4, 0, 8));
            mka mkaVar = new mka(context, (gp9) null);
            this.y = mkaVar;
            this.x.addView(mkaVar, b1f.o(-1, -2));
            this.x.addView(this.e, b1f.o(-1, 50));
            if (b == 4) {
                TextView f03 = f0(context);
                this.f = f03;
                f03.setText(jh6.M0(2131745731, null));
                this.x.addView(this.f, b1f.o(-1, 50));
                this.f.setOnClickListener(new View.OnClickListener(this) {
                    public final tfc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        tfc tfcVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = tfcVar.O;
                                if (b3 == 0) {
                                    tfcVar.y0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = tfcVar.a0;
                                    tfcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nfc(tfcVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                                    String M0 = jh6.M0(2131742292, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.U = M0;
                                    ceVar.S = jh6.M0(2131742293, null);
                                    alertDialog$Builder.j(jh6.M0(2131742294, null), new mfc(tfcVar, (byte) 2));
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                    tfcVar.showDialog(ceVar);
                                    TextView textView32 = (TextView) ceVar.d(-1);
                                    if (textView32 != null) {
                                        hxb.X(textView32, jwb.q7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    tfcVar.B0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tfcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = tfcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = tfcVar.J;
                                    tfcVar.presentFragment(twoStepVerificationActivity, true);
                                    pb6 pb6Var = tfcVar.g0;
                                    if (pb6Var != null) {
                                        am.f3(pb6Var);
                                        tfcVar.g0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                tfcVar.D0();
                                return;
                            case 3:
                                byte b4 = tfcVar.O;
                                tfcVar.M = true;
                                TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = tfcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    hxb.s(tfcVar.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                        tfcVar.c0[3].L(-1);
                                        z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                                        z99 z99Var = tfcVar.c0[3];
                                        if (animatedDrawable != z99Var) {
                                            tfcVar.a.setAnimation(z99Var);
                                            tfcVar.c0[3].J(18, false, false);
                                        }
                                        tfcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    hxb.s(tfcVar.H, jwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                        tfcVar.c0[3].L(18);
                                        z99 animatedDrawable2 = tfcVar.a.getAnimatedDrawable();
                                        z99 z99Var2 = tfcVar.c0[3];
                                        if (animatedDrawable2 != z99Var2) {
                                            tfcVar.a.setAnimation(z99Var2);
                                        }
                                        tfcVar.c0[3].P(false, 0.0f);
                                        tfcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = tfcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                tfcVar.M = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tfcVar.getParentActivity());
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(jh6.M0(2131745773, null), new mfc(tfcVar, (byte) 1));
                                String M02 = jh6.M0(2131745748, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M02;
                                ceVar2.U = jh6.M0(2131745729, null);
                                tfcVar.showDialog(ceVar2);
                                return;
                            default:
                                tfcVar.i0();
                                return;
                        }
                    }
                });
            }
            this.x.addView(this.h, b1f.o(-1, 50));
            this.fragmentView = ha1Var;
        }
        hxb.h(jwb.a7, null, this.fragmentView);
        String str = "";
        switch (b) {
            case 0:
            case 1:
                int i6 = 2131746071;
                if (this.U.has_password) {
                    this.simpleActionBar.setTitle(jh6.M0(2131746869, null));
                    this.c.setText(jh6.M0(2131746869, null));
                } else {
                    if (b == 0) {
                        i2 = 2131751664;
                    } else {
                        i2 = 2131746071;
                    }
                    String M0 = jh6.M0(i2, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.a0)) {
                    this.h.setVisibility(0);
                    this.h.setText(jh6.M0(2131742294, null));
                }
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                if (b == 0) {
                    i3 = 2131751075;
                } else {
                    i3 = 2131746071;
                }
                editTextBoldCursor2.setHint(jh6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor3 = this.n;
                if (b == 0) {
                    i6 = 2131751075;
                }
                editTextBoldCursor3.setContentDescription(jh6.M0(i6, null));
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
                am.W3(this.H, false, 0.1f, true, false);
                z99[] z99VarArr = new z99[7];
                this.c0 = z99VarArr;
                z99VarArr[0] = new z99(2131624308, am.M(120.0f), am.M(120.0f), true, null);
                this.c0[1] = new z99(2131624309, am.M(120.0f), am.M(120.0f), true, null);
                this.c0[c] = new z99(2131624301, am.M(120.0f), am.M(120.0f), true, null);
                this.c0[3] = new z99(2131624310, am.M(120.0f), am.M(120.0f), true, null);
                this.c0[4] = new z99(2131624307, am.M(120.0f), am.M(120.0f), true, null);
                this.c0[5] = new z99(2131624306, am.M(120.0f), am.M(120.0f), true, null);
                this.c0[6] = new z99(2131624311, am.M(120.0f), am.M(120.0f), true, null);
                z99 z99Var = this.c0[6];
                z99Var.h = true;
                z99Var.L(19);
                this.c0[c].O(97, this.f0);
                G0(true);
                if (b == 1) {
                    lfc lfcVar = this.d0;
                    if (lfcVar != null) {
                        am.r(lfcVar);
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
                this.simpleActionBar.setTitle(jh6.M0(2131747102, null));
                this.h.setVisibility(0);
                this.h.setText(jh6.M0(2131742294, null));
                this.c.setText(jh6.M0(2131747102, null));
                this.d.setText(jh6.M0(2131747101, null));
                this.d.setVisibility(0);
                this.n.setHint(jh6.M0(2131747100, null));
                this.n.setContentDescription(jh6.M0(2131747100, null));
                this.n.setImeOptions(268435461);
                this.a.f(2131624303, 120, 120, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(jh6.M0(2131746002, null));
                if (!this.Z) {
                    this.h.setText(jh6.M0(2131742294, null));
                }
                this.c.setText(jh6.M0(2131746002, null));
                this.d.setText(jh6.M0(2131746003, null));
                this.d.setVisibility(0);
                this.n.setHint(jh6.M0(2131747034, null));
                this.n.setContentDescription(jh6.M0(2131747034, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(2131624302, 120, 120, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(jh6.M0(2131747095, null));
                this.c.setText(jh6.M0(2131747095, null));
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
                    valueOf.setSpan(new cvb(obj2, 0), indexOf, i8, 0);
                }
                this.d.setText(am.n0(jh6.M0(2131745735, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(2131624305, 120, 120, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(jh6.M0(2131743193, null));
                this.c.setText(jh6.M0(2131743193, null));
                this.r.setVisibility(8);
                this.b0.setVisibility(0);
                xxa xxaVar2 = this.d;
                String str3 = this.U.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                xxaVar2.setText(jh6.a0("EmailPasswordConfirmText2", null, 2131751158, str));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(jh6.M0(2131745776, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final tfc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        tfc tfcVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = tfcVar.O;
                                if (b3 == 0) {
                                    tfcVar.y0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = tfcVar.a0;
                                    tfcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nfc(tfcVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                                    String M02 = jh6.M0(2131742292, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.U = M02;
                                    ceVar.S = jh6.M0(2131742293, null);
                                    alertDialog$Builder.j(jh6.M0(2131742294, null), new mfc(tfcVar, (byte) 2));
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                    tfcVar.showDialog(ceVar);
                                    TextView textView32 = (TextView) ceVar.d(-1);
                                    if (textView32 != null) {
                                        hxb.X(textView32, jwb.q7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    tfcVar.B0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (tfcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = tfcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = tfcVar.J;
                                    tfcVar.presentFragment(twoStepVerificationActivity, true);
                                    pb6 pb6Var = tfcVar.g0;
                                    if (pb6Var != null) {
                                        am.f3(pb6Var);
                                        tfcVar.g0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                tfcVar.D0();
                                return;
                            case 3:
                                byte b4 = tfcVar.O;
                                tfcVar.M = true;
                                TransformationMethod transformationMethod = tfcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = tfcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    hxb.s(tfcVar.H, jwb.Oe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                        tfcVar.c0[3].L(-1);
                                        z99 animatedDrawable = tfcVar.a.getAnimatedDrawable();
                                        z99 z99Var2 = tfcVar.c0[3];
                                        if (animatedDrawable != z99Var2) {
                                            tfcVar.a.setAnimation(z99Var2);
                                            tfcVar.c0[3].J(18, false, false);
                                        }
                                        tfcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    hxb.s(tfcVar.H, jwb.Pe, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && tfcVar.n.length() > 0 && tfcVar.n.hasFocus()) {
                                        tfcVar.c0[3].L(18);
                                        z99 animatedDrawable2 = tfcVar.a.getAnimatedDrawable();
                                        z99 z99Var22 = tfcVar.c0[3];
                                        if (animatedDrawable2 != z99Var22) {
                                            tfcVar.a.setAnimation(z99Var22);
                                        }
                                        tfcVar.c0[3].P(false, 0.0f);
                                        tfcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = tfcVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                tfcVar.M = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tfcVar.getParentActivity());
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(jh6.M0(2131745773, null), new mfc(tfcVar, (byte) 1));
                                String M022 = jh6.M0(2131745748, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M022;
                                ceVar2.U = jh6.M0(2131745729, null);
                                tfcVar.showDialog(ceVar2);
                                return;
                            default:
                                tfcVar.i0();
                                return;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(2131624305, 120, 120, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(jh6.M0(2131743505, null));
                this.d.setText(jh6.M0(2131745198, null));
                this.b.setText(jh6.M0(2131743507, null));
                this.d.setVisibility(0);
                this.a.f(2131624304, 140, 140, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(jh6.M0(2131743509, null));
                this.d.setText(jh6.M0(2131743508, null));
                if (this.Y) {
                    this.b.setText(jh6.M0(2131743511, null));
                } else {
                    boolean z2 = this.K;
                    TextView textView4 = this.b;
                    if (z2) {
                        textView4.setText(jh6.M0(2131751730, null));
                    } else {
                        textView4.setText(jh6.M0(2131743510, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624352, 160, 160, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(jh6.M0(2131746875, null));
                this.c.setText(jh6.M0(2131746875, null));
                this.d.setText(jh6.M0(2131752119, null));
                this.d.setVisibility(0);
                this.e.setText(jh6.M0(2131750545, null));
                this.e.setVisibility(0);
                this.n.setHint(jh6.M0(2131748453, null));
                this.n.setContentDescription(jh6.M0(2131748453, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624358, 120, 120, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(jh6.M0(2131752118, null));
                this.d.setText(jh6.M0(2131752117, null));
                this.b.setText(jh6.M0(2131752120, null));
                this.d.setVisibility(0);
                this.a.f(2131624357, 140, 140, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor5 = this.n;
        if (editTextBoldCursor5 != null) {
            editTextBoldCursor5.addTextChangedListener(new sfc(this, (byte) 1));
        }
        K0();
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    public final void e0(Runnable runnable) {
        int i = 0;
        while (true) {
            xk6 xk6Var = this.s;
            nm2[] nm2VarArr = xk6Var.f;
            if (i < nm2VarArr.length) {
                nm2 nm2Var = nm2VarArr[i];
                nm2Var.postDelayed(new x58(nm2Var, (byte) 1), i * 75);
                i++;
            } else {
                xk6Var.postDelayed(new nqb(this, runnable, (byte) 26), (nm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    @Override
    public final void finishFragment() {
        if (this.J >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle k = ku2.k("afterSignup", true);
            bp6 bp6Var = new bp6();
            bp6Var.u0(k);
            presentFragment(bp6Var, true);
            return;
        }
        super.finishFragment();
    }

    public final boolean g0() {
        byte b = this.O;
        if ((b == 5 || b == 4) && !am.R1()) {
            Point point = am.q;
            if (point.x < point.y && !am.D1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.H6));
        return arrayList;
    }

    public final boolean h0() {
        byte b = this.O;
        if (b != 6 && b != 9 && b != 7) {
            return false;
        }
        return true;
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new vg2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131745775, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = M0;
        ceVar.S = jh6.M0(2131743505, null);
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        showDialog(ceVar);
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

    public final void j0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ru7.f(this.currentAccount).k(ru7.r0, new Object[0]);
        finishFragment();
    }

    public final void k0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            if (!TwoStepVerificationActivity.c0(password, false)) {
                ck.u0(getParentActivity(), jh6.M0(2131743394, null), true);
                return;
            }
            this.T = !TextUtils.isEmpty(this.U.email_unconfirmed_pattern);
            TwoStepVerificationActivity.g0(this.U);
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
                        ru7.f(this.currentAccount).k(ru7.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.N) {
                x0();
                D0();
            }
            ru7.f(this.currentAccount).k(ru7.s0, this.U);
        }
    }

    public final void l0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.g0(password);
            ru7.f(this.currentAccount).k(ru7.s0, this.U);
            D0();
        }
    }

    public final void m0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nfc(this, (byte) 4), 8);
            return;
        }
        x0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(jh6.M0(2131752116, null));
            hxb.X(this.d, jwb.p7, null);
            A0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = jh6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = jh6.G(intValue / 60, "Minutes", new Object[0]);
            }
            H0(jh6.M0(2131689472, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            H0(jh6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void n0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.U.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = sz9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        g1b g1bVar = new g1b(this, bArr2, (byte) 19);
        TL_account.Password password = this.U;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = sz9.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                g1bVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, g1bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        g1bVar.run(null, tL_error2);
    }

    public final void o0(String str) {
        tfc tfcVar = new tfc(this.currentAccount, 0, this.U);
        tfcVar.K = this.K;
        tfcVar.L.addAll(this.L);
        tfcVar.L.add(this);
        tfcVar.a0 = str;
        tfcVar.J = this.J;
        presentFragment(tfcVar, true);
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
            if (this.O == 2 && am.P1()) {
                this.a.setVisibility(8);
            } else if (!h0()) {
                ca9 ca9Var = this.a;
                Point point = am.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                ca9Var.setVisibility(i);
            }
        }
        r73 r73Var = this.b0;
        if (r73Var != null) {
            if (!g0()) {
                i2 = 8;
            }
            r73Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = false;
        lfc lfcVar = this.d0;
        if (lfcVar != null) {
            am.r(lfcVar);
            this.d0 = null;
        }
        if (this.c0 != null) {
            int i = 0;
            while (true) {
                z99[] z99VarArr = this.c0;
                if (i >= z99VarArr.length) {
                    break;
                }
                z99VarArr[i].y(false);
                i++;
            }
            this.c0 = null;
        }
        am.B2(getParentActivity(), this.classGuid);
        if (g0()) {
            am.C2(getParentActivity(), this.classGuid);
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
        am.Y2(getParentActivity(), this.classGuid);
        if (g0()) {
            am.Z2(getParentActivity(), this.classGuid);
            am.w1(this.fragmentView);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !g0()) {
                am.g3(new lfc(this, (byte) 1), 200L);
            }
            xk6 xk6Var = this.s;
            if (xk6Var != null && xk6Var.getVisibility() == 0) {
                am.g3(new lfc(this, (byte) 2), 200L);
            }
        }
    }

    public final void p0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ru7 f = ru7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password = this.U;
        f.k(ru7.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.R, this.Q, null, this.P);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.U;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.B0(password2, this.V, this.W, this.X);
        twoStepVerificationActivity.Y = this.J;
        presentFragment(twoStepVerificationActivity, true);
        ru7.f(this.currentAccount).k(ru7.s0, this.U);
        pb6 pb6Var = this.g0;
        if (pb6Var != null) {
            am.f3(pb6Var);
            this.g0 = null;
        }
    }

    public final void q0() {
        if (this.U.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(jh6.M0(2131747489, null), new mfc(this, (byte) 4));
            boolean z = this.U.has_recovery;
            ce ceVar = alertDialog$Builder.a;
            if (z) {
                ceVar.U = jh6.M0(2131742291, null);
            } else {
                ceVar.U = jh6.M0(2131742290, null);
            }
            ceVar.S = jh6.M0(2131742275, null);
            Dialog showDialog = showDialog(ceVar);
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
        tfc tfcVar = new tfc(7, password);
        tfcVar.K = this.K;
        tfcVar.E0(this.V, this.W, this.X, this.Z);
        tfcVar.L.addAll(arrayList);
        tfcVar.Y = this.Y;
        tfcVar.J = this.J;
        presentFragment(tfcVar, true);
        ru7 f = ru7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password2 = this.U;
        f.k(ru7.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.R, this.Q, null, this.P);
        ru7.f(this.currentAccount).k(ru7.s0, this.U);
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
            ru7.f(this.currentAccount).k(ru7.t0, new Object[0]);
            pb6 pb6Var = this.g0;
            if (pb6Var != null) {
                am.f3(pb6Var);
                this.g0 = null;
            }
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.g0(password);
            F0(z);
            ru7.f(this.currentAccount).k(ru7.s0, this.U);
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
        ru7.f(this.currentAccount).k(ru7.s0, this.U);
        pb6 pb6Var = this.g0;
        if (pb6Var != null) {
            am.f3(pb6Var);
            this.g0 = null;
        }
    }

    public final void u0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ca1((byte) 11, this, z), 8);
            return;
        }
        x0();
        int i = ru7.r0;
        ArrayList arrayList = this.L;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                int i2 = ru7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    ru7.f(this.currentAccount).k(ru7.t0, new Object[0]);
                    ru7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.U.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(jh6.M0(2131747489, null), new n4a(this, bArr, (byte) 18));
                        ce ceVar = alertDialog$Builder.a;
                        if (str == null && (password = this.U) != null && password.has_password) {
                            ceVar.U = jh6.M0(2131742290, null);
                        } else {
                            ceVar.U = jh6.M0(2131742281, null);
                        }
                        ceVar.S = jh6.M0(2131742275, null);
                        Dialog showDialog = showDialog(ceVar);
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
                        ru7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    tfc tfcVar = new tfc(7, this.U);
                    tfcVar.K = this.K;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.V;
                    }
                    tfcVar.E0(bArr3, this.W, this.X, this.Z);
                    tfcVar.Y = this.Y;
                    tfcVar.J = this.J;
                    presentFragment(tfcVar, true);
                    ru7.f(this.currentAccount).k(i2, this.U);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                H0(jh6.M0(2131689472, null), jh6.M0(2131747103, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                H0(jh6.M0(2131689472, null), jh6.M0(2131751159, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = jh6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                }
                H0(jh6.M0(2131689472, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
            } else {
                H0(jh6.M0(2131689472, null), tL_error.text);
            }
        } else {
            ru7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            ru7 f = ru7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.U;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.R;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.Q, str2, this.P);
            TL_account.Password password4 = this.U;
            password4.email_unconfirmed_pattern = this.R;
            tfc tfcVar2 = new tfc(5, password4);
            tfcVar2.K = this.K;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.V;
            }
            tfcVar2.E0(bArr2, this.W, this.X, this.Z);
            tfcVar2.Y = this.Y;
            tfcVar2.J = this.J;
            presentFragment(tfcVar2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TLObject tLObject, boolean z, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP;
        if (tLObject instanceof TL_account.updatePasswordSettings) {
            TL_account.updatePasswordSettings updatepasswordsettings = (TL_account.updatePasswordSettings) tLObject;
            if (updatepasswordsettings.password == null) {
                TL_account.Password password = this.U;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    tL_inputCheckPasswordSRP = sz9.d(this.V, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                updatepasswordsettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] j1 = am.j1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.U.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = j1;
                bArr = sz9.c(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = j1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        ei2 ei2Var = new ei2(this, z, bArr, str, passwordinputsettings, (byte) 5);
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
                    byte[] b = sz9.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        ei2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, ei2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            ei2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, ei2Var, 10);
    }

    public final void w0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void x0() {
        tta ttaVar = this.E;
        if (ttaVar != null) {
            ttaVar.b(false);
        }
    }

    public final void y0() {
        tta ttaVar;
        if (getParentActivity() != null && !getParentActivity().isFinishing() && (ttaVar = this.E) != null) {
            ttaVar.b(true);
        }
    }

    public final void z0() {
        nm2[] nm2VarArr;
        for (nm2 nm2Var : this.s.f) {
            nm2Var.setText("");
            nm2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        am.D3(8.0f, this.s, new lfc(this, (byte) 5));
    }

    public void C0() {
    }

    public tfc(int i, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new lfc(this, (byte) 8);
        this.f0 = new lfc(this, (byte) 0);
        this.O = i;
        this.U = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nfc(this, (byte) 0), 10);
            return;
        }
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
