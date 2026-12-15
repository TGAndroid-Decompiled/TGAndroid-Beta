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
public class thc extends e {
    public eva E;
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
    public gb9 a;
    public String a0;
    public TextView b;
    public f83 b0;
    public TextView c;
    public db9[] c0;
    public kza d;
    public lhc d0;
    public TextView e;
    public final Runnable e0;
    public TextView f;
    public final Runnable f0;
    public nc6 g0;
    public TextView h;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public vl6 s;
    public j7a w;
    public u1 x;
    public zla y;

    public thc(int i, int i2, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new lhc(this, (byte) 8);
        this.f0 = new lhc(this, (byte) 0);
        this.currentAccount = i;
        this.O = i2;
        this.U = password;
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
        if (this.U == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nhc(this, (byte) 0), 10);
            }
        }
    }

    public static uw5 c0(thc thcVar) {
        return thcVar.mSystemInsets;
    }

    public static uw5 d0(thc thcVar) {
        return thcVar.mSystemInsets;
    }

    public static TextView f0(Context context) {
        int i;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 16);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ezb.X(textView, cyb.k6, null);
        textView.setBackground(cyb.K0(false));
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
        bm.D3(5.0f, this.r, null);
    }

    public final void B0() {
        TL_account.Password password = this.U;
        if (!password.has_recovery) {
            thc thcVar = new thc(this.currentAccount, 3, password);
            thcVar.K = this.K;
            thcVar.E0(this.V, this.W, this.X, this.Z);
            thcVar.P = this.P;
            thcVar.Q = this.Q;
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = thcVar.L;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            thcVar.Y = this.Y;
            thcVar.J = this.J;
            presentFragment(thcVar);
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
                        bm.D3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), hi6.M0(2131747088, null), 0).show();
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.O == 0) {
                            i = 1;
                        }
                        thc thcVar = new thc(i2, i, this.U);
                        thcVar.K = this.K;
                        thcVar.P = this.n.getText().toString();
                        thcVar.E0(this.V, this.W, this.X, this.Z);
                        thcVar.a0 = this.a0;
                        thcVar.L.addAll(this.L);
                        thcVar.L.add(this);
                        thcVar.Y = this.Y;
                        thcVar.J = this.J;
                        presentFragment(thcVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.Q = obj;
                    if (obj.equalsIgnoreCase(this.P)) {
                        try {
                            Toast.makeText(getParentActivity(), hi6.M0(2131747090, null), 0).show();
                        } catch (Exception e2) {
                            bg4.g(e2, true);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_checkRecoveryPassword, new t2b(this, code, (byte) 18), 10);
                    return;
                case 5:
                    TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                    confirmpasswordemail.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new nhc(this, (byte) 2), 10);
                    y0();
                    return;
                case 6:
                    TL_account.Password password = this.U;
                    if (password == null) {
                        y0();
                        this.N = true;
                        return;
                    }
                    thc thcVar2 = new thc(this.currentAccount, 0, password);
                    thcVar2.K = this.K;
                    thcVar2.Y = this.Y;
                    thcVar2.J = this.J;
                    presentFragment(thcVar2, true);
                    return;
                case 7:
                    if (this.Y) {
                        finishFragment();
                        return;
                    } else if (this.K) {
                        Bundle j = zu2.j("afterSignup", true);
                        yp6 yp6Var = new yp6();
                        yp6Var.u0(j);
                        presentFragment(yp6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.B0(this.U, this.V, this.W, this.X);
                        twoStepVerificationActivity.Y = this.J;
                        presentFragment(twoStepVerificationActivity, true);
                        nc6 nc6Var = this.g0;
                        if (nc6Var != null) {
                            bm.f3(nc6Var);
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
                    byte[] j1 = bm.j1(obj3);
                    y0();
                    Utilities.e.b(new ohc(this, j1, (byte) 0));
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.cancelPasswordEmail(), new nhc(this, (byte) 3));
            return;
        }
        String str = this.P;
        TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
        String str2 = "";
        if (z) {
            dlc.h(this.currentAccount).t();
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
        Utilities.e.b(new ih7(this, updatepasswordsettings3, z, str, passwordinputsettings, (byte) 23));
    }

    public final void G0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.thc.G0(boolean):void");
    }

    public final void H0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void I0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = hi6.M0(2131742405, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.G(this.J, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(hi6.M0(2131743491, null), null);
        alertDialog$Builder.g(hi6.M0(2131750548, null), new mhc(this, (byte) 0));
        ezb.X((TextView) alertDialog$Builder.o().d(-2), cyb.k7, null);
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
                ofFloat.addUpdateListener(new tjb(this, (byte) 16));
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
        zla zlaVar = this.y;
        if (!z) {
            i = 8;
        }
        zlaVar.setVisibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        zm2[] zm2VarArr;
        int i2;
        int i3;
        boolean z;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new rhc(this));
        byte b = this.O;
        if (b == 5) {
            this.simpleActionBar.D().a(0, 2131231250).g(1, hi6.M0(2131754943, null));
        }
        if (!h0()) {
            eva C = this.simpleActionBar.C(2, hi6.M0(2131747896, null), null, null);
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
            public final thc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                thc thcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = thcVar.O;
                        if (b3 == 0) {
                            thcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = thcVar.a0;
                            thcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nhc(thcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                            String M0 = hi6.M0(2131742272, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = hi6.M0(2131742273, null);
                            alertDialog$Builder.j(hi6.M0(2131742274, null), new mhc(thcVar, (byte) 2));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            thcVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                ezb.X(textView, cyb.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            thcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (thcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = thcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = thcVar.J;
                            thcVar.presentFragment(twoStepVerificationActivity, true);
                            nc6 nc6Var = thcVar.g0;
                            if (nc6Var != null) {
                                bm.f3(nc6Var);
                                thcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        thcVar.D0();
                        return;
                    case 3:
                        byte b4 = thcVar.O;
                        thcVar.M = true;
                        TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = thcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            ezb.s(thcVar.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                thcVar.c0[3].L(-1);
                                db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                                db9 db9Var = thcVar.c0[3];
                                if (animatedDrawable != db9Var) {
                                    thcVar.a.setAnimation(db9Var);
                                    thcVar.c0[3].J(18, false, false);
                                }
                                thcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            ezb.s(thcVar.H, cyb.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                thcVar.c0[3].L(18);
                                db9 animatedDrawable2 = thcVar.a.getAnimatedDrawable();
                                db9 db9Var2 = thcVar.c0[3];
                                if (animatedDrawable2 != db9Var2) {
                                    thcVar.a.setAnimation(db9Var2);
                                }
                                thcVar.c0[3].P(false, 0.0f);
                                thcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = thcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        thcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(thcVar.getParentActivity());
                        alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(hi6.M0(2131745757, null), new mhc(thcVar, (byte) 1));
                        String M02 = hi6.M0(2131745732, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = hi6.M0(2131745713, null);
                        thcVar.showDialog(deVar2);
                        return;
                    default:
                        thcVar.i0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b == 2 && bm.P1()) {
            this.a.setVisibility(8);
        } else if (!h0()) {
            gb9 gb9Var = this.a;
            Point point = bm.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            gb9Var.setVisibility(i);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i4 = cyb.A6;
        ezb.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        kza kzaVar = new kza(context);
        this.d = kzaVar;
        kzaVar.setTag(-33024);
        ezb.X(this.d, cyb.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(bm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
        TextView f02 = f0(context);
        this.e = f02;
        f02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final thc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                thc thcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = thcVar.O;
                        if (b3 == 0) {
                            thcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = thcVar.a0;
                            thcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nhc(thcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                            String M0 = hi6.M0(2131742272, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = hi6.M0(2131742273, null);
                            alertDialog$Builder.j(hi6.M0(2131742274, null), new mhc(thcVar, (byte) 2));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            thcVar.showDialog(deVar);
                            TextView textView3 = (TextView) deVar.d(-1);
                            if (textView3 != null) {
                                ezb.X(textView3, cyb.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            thcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (thcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = thcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = thcVar.J;
                            thcVar.presentFragment(twoStepVerificationActivity, true);
                            nc6 nc6Var = thcVar.g0;
                            if (nc6Var != null) {
                                bm.f3(nc6Var);
                                thcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        thcVar.D0();
                        return;
                    case 3:
                        byte b4 = thcVar.O;
                        thcVar.M = true;
                        TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = thcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            ezb.s(thcVar.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                thcVar.c0[3].L(-1);
                                db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                                db9 db9Var = thcVar.c0[3];
                                if (animatedDrawable != db9Var) {
                                    thcVar.a.setAnimation(db9Var);
                                    thcVar.c0[3].J(18, false, false);
                                }
                                thcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            ezb.s(thcVar.H, cyb.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                thcVar.c0[3].L(18);
                                db9 animatedDrawable2 = thcVar.a.getAnimatedDrawable();
                                db9 db9Var2 = thcVar.c0[3];
                                if (animatedDrawable2 != db9Var2) {
                                    thcVar.a.setAnimation(db9Var2);
                                }
                                thcVar.c0[3].P(false, 0.0f);
                                thcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = thcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        thcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(thcVar.getParentActivity());
                        alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(hi6.M0(2131745757, null), new mhc(thcVar, (byte) 1));
                        String M02 = hi6.M0(2131745732, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = hi6.M0(2131745713, null);
                        thcVar.showDialog(deVar2);
                        return;
                    default:
                        thcVar.i0();
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.b.setGravity(17);
        ezb.X(this.b, cyb.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(bm.o());
        this.b.setBackground(uxb.f(cyb.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final thc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                thc thcVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = thcVar.O;
                        if (b3 == 0) {
                            thcVar.y0();
                            TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                            tL_auth_recoverPassword.code = thcVar.a0;
                            thcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nhc(thcVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                            String M0 = hi6.M0(2131742272, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.U = M0;
                            deVar.S = hi6.M0(2131742273, null);
                            alertDialog$Builder.j(hi6.M0(2131742274, null), new mhc(thcVar, (byte) 2));
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            thcVar.showDialog(deVar);
                            TextView textView32 = (TextView) deVar.d(-1);
                            if (textView32 != null) {
                                ezb.X(textView32, cyb.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            thcVar.B0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (thcVar.O == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.X = true;
                            twoStepVerificationActivity.E = thcVar.U;
                            twoStepVerificationActivity.F = false;
                            twoStepVerificationActivity.Y = thcVar.J;
                            thcVar.presentFragment(twoStepVerificationActivity, true);
                            nc6 nc6Var = thcVar.g0;
                            if (nc6Var != null) {
                                bm.f3(nc6Var);
                                thcVar.g0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        thcVar.D0();
                        return;
                    case 3:
                        byte b4 = thcVar.O;
                        thcVar.M = true;
                        TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = thcVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            ezb.s(thcVar.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                thcVar.c0[3].L(-1);
                                db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                                db9 db9Var = thcVar.c0[3];
                                if (animatedDrawable != db9Var) {
                                    thcVar.a.setAnimation(db9Var);
                                    thcVar.c0[3].J(18, false, false);
                                }
                                thcVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            ezb.s(thcVar.H, cyb.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                thcVar.c0[3].L(18);
                                db9 animatedDrawable2 = thcVar.a.getAnimatedDrawable();
                                db9 db9Var2 = thcVar.c0[3];
                                if (animatedDrawable2 != db9Var2) {
                                    thcVar.a.setAnimation(db9Var2);
                                }
                                thcVar.c0[3].P(false, 0.0f);
                                thcVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = thcVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        thcVar.M = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(thcVar.getParentActivity());
                        alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder2.j(hi6.M0(2131745757, null), new mhc(thcVar, (byte) 1));
                        String M02 = hi6.M0(2131745732, null);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = M02;
                        deVar2.U = hi6.M0(2131745713, null);
                        thcVar.showDialog(deVar2);
                        return;
                    default:
                        thcVar.i0();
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
        j7a j7aVar = new j7a(context, this.x, this.resourceProvider, false);
        this.w = j7aVar;
        j7aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (h0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, h3f.r(-2, -2, 1));
            this.x.addView(this.c, h3f.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, h3f.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), h3f.o(-1, 82));
            iib iibVar = new iib((byte) 6, context, this);
            iibVar.addView(this.w, h3f.c(-1.0f, -1));
            iibVar.addView(this.b, h3f.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = iibVar;
        } else {
            ka1 ka1Var = new ka1((byte) 10, context, this);
            ka1Var.addView(this.w);
            this.w.M.add(new lhc(this, (byte) 6));
            this.x.addView(this.a, h3f.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, h3f.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, h3f.t(-1, -2, 49, 0, 8, 0, 0));
            this.x.addView(new Space(context), h3f.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            ezb.v(this.n, cyb.f6, null);
            ezb.X(this.n, i4, null);
            ezb.D(this.n, cyb.B6, null);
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
            linearLayout.addView(this.n, h3f.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 4, context, this);
            this.H = e7Var;
            e7Var.setImageResource(2131232234);
            this.H.setScaleType(scaleType);
            this.H.setContentDescription(hi6.M0(2131743490, null));
            e7 e7Var2 = this.H;
            int i5 = cyb.c6;
            ezb.R(e7Var2, cyb.c0(cyb.v0(null, i5, false), 1, -1), null, ezb.M(i5), null);
            ezb.s(this.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
            bm.W3(this.H, false, 0.1f, true, false);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final thc b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r2;
                    thc thcVar = this.b;
                    switch (b2) {
                        case 0:
                            byte b3 = thcVar.O;
                            if (b3 == 0) {
                                thcVar.y0();
                                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                tL_auth_recoverPassword.code = thcVar.a0;
                                thcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nhc(thcVar, (byte) 1));
                                return;
                            } else if (b3 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                                String M0 = hi6.M0(2131742272, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.U = M0;
                                deVar.S = hi6.M0(2131742273, null);
                                alertDialog$Builder.j(hi6.M0(2131742274, null), new mhc(thcVar, (byte) 2));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                thcVar.showDialog(deVar);
                                TextView textView32 = (TextView) deVar.d(-1);
                                if (textView32 != null) {
                                    ezb.X(textView32, cyb.k7, null);
                                    return;
                                }
                                return;
                            } else if (b3 == 2) {
                                thcVar.B0();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            if (thcVar.O == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.X = true;
                                twoStepVerificationActivity.E = thcVar.U;
                                twoStepVerificationActivity.F = false;
                                twoStepVerificationActivity.Y = thcVar.J;
                                thcVar.presentFragment(twoStepVerificationActivity, true);
                                nc6 nc6Var = thcVar.g0;
                                if (nc6Var != null) {
                                    bm.f3(nc6Var);
                                    thcVar.g0 = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            thcVar.D0();
                            return;
                        case 3:
                            byte b4 = thcVar.O;
                            thcVar.M = true;
                            TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = thcVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                ezb.s(thcVar.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                    thcVar.c0[3].L(-1);
                                    db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                                    db9 db9Var = thcVar.c0[3];
                                    if (animatedDrawable != db9Var) {
                                        thcVar.a.setAnimation(db9Var);
                                        thcVar.c0[3].J(18, false, false);
                                    }
                                    thcVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                ezb.s(thcVar.H, cyb.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                    thcVar.c0[3].L(18);
                                    db9 animatedDrawable2 = thcVar.a.getAnimatedDrawable();
                                    db9 db9Var2 = thcVar.c0[3];
                                    if (animatedDrawable2 != db9Var2) {
                                        thcVar.a.setAnimation(db9Var2);
                                    }
                                    thcVar.c0[3].P(false, 0.0f);
                                    thcVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = thcVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            thcVar.M = false;
                            return;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(thcVar.getParentActivity());
                            alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                            alertDialog$Builder2.j(hi6.M0(2131745757, null), new mhc(thcVar, (byte) 1));
                            String M02 = hi6.M0(2131745732, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = hi6.M0(2131745713, null);
                            thcVar.showDialog(deVar2);
                            return;
                        default:
                            thcVar.i0();
                            return;
                    }
                }
            });
            linearLayout.addView(this.H, h3f.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new shc(this, (byte) 0));
            this.r.addView(linearLayout, h3f.e(-1, -2, 16));
            this.x.addView(this.r, h3f.o(-1, -2));
            f83 f83Var = new f83(context);
            this.b0 = f83Var;
            f83Var.setVisibility(8);
            ka1Var.addView(this.b0);
            vl6 vl6Var = new vl6((byte) 3, context, this);
            this.s = vl6Var;
            vl6Var.setTag(-33024);
            this.s.b(6, 1);
            for (zm2 zm2Var : this.s.f) {
                zm2Var.setShowSoftInputOnFocusCompat(!g0());
                zm2Var.addTextChangedListener(new db2(this));
                zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 20));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, h3f.t(-2, -2, 1, 0, 4, 0, 8));
            zla zlaVar = new zla(context, (ps9) null);
            this.y = zlaVar;
            this.x.addView(zlaVar, h3f.o(-1, -2));
            this.x.addView(this.e, h3f.o(-1, 50));
            if (b == 4) {
                TextView f03 = f0(context);
                this.f = f03;
                f03.setText(hi6.M0(2131745715, null));
                this.x.addView(this.f, h3f.o(-1, 50));
                this.f.setOnClickListener(new View.OnClickListener(this) {
                    public final thc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        thc thcVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = thcVar.O;
                                if (b3 == 0) {
                                    thcVar.y0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = thcVar.a0;
                                    thcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nhc(thcVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                                    String M0 = hi6.M0(2131742272, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = M0;
                                    deVar.S = hi6.M0(2131742273, null);
                                    alertDialog$Builder.j(hi6.M0(2131742274, null), new mhc(thcVar, (byte) 2));
                                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                    thcVar.showDialog(deVar);
                                    TextView textView32 = (TextView) deVar.d(-1);
                                    if (textView32 != null) {
                                        ezb.X(textView32, cyb.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    thcVar.B0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (thcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = thcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = thcVar.J;
                                    thcVar.presentFragment(twoStepVerificationActivity, true);
                                    nc6 nc6Var = thcVar.g0;
                                    if (nc6Var != null) {
                                        bm.f3(nc6Var);
                                        thcVar.g0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                thcVar.D0();
                                return;
                            case 3:
                                byte b4 = thcVar.O;
                                thcVar.M = true;
                                TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = thcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    ezb.s(thcVar.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                        thcVar.c0[3].L(-1);
                                        db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                                        db9 db9Var = thcVar.c0[3];
                                        if (animatedDrawable != db9Var) {
                                            thcVar.a.setAnimation(db9Var);
                                            thcVar.c0[3].J(18, false, false);
                                        }
                                        thcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    ezb.s(thcVar.H, cyb.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                        thcVar.c0[3].L(18);
                                        db9 animatedDrawable2 = thcVar.a.getAnimatedDrawable();
                                        db9 db9Var2 = thcVar.c0[3];
                                        if (animatedDrawable2 != db9Var2) {
                                            thcVar.a.setAnimation(db9Var2);
                                        }
                                        thcVar.c0[3].P(false, 0.0f);
                                        thcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = thcVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                thcVar.M = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(thcVar.getParentActivity());
                                alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(hi6.M0(2131745757, null), new mhc(thcVar, (byte) 1));
                                String M02 = hi6.M0(2131745732, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = hi6.M0(2131745713, null);
                                thcVar.showDialog(deVar2);
                                return;
                            default:
                                thcVar.i0();
                                return;
                        }
                    }
                });
            }
            this.x.addView(this.h, h3f.o(-1, 50));
            this.fragmentView = ka1Var;
        }
        ezb.h(cyb.U6, null, this.fragmentView);
        String str = "";
        switch (b) {
            case 0:
            case 1:
                int i6 = 2131746055;
                if (this.U.has_password) {
                    this.simpleActionBar.setTitle(hi6.M0(2131746853, null));
                    this.c.setText(hi6.M0(2131746853, null));
                } else {
                    if (b == 0) {
                        i2 = 2131751664;
                    } else {
                        i2 = 2131746055;
                    }
                    String M0 = hi6.M0(i2, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.a0)) {
                    this.h.setVisibility(0);
                    this.h.setText(hi6.M0(2131742274, null));
                }
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                if (b == 0) {
                    i3 = 2131751075;
                } else {
                    i3 = 2131746055;
                }
                editTextBoldCursor2.setHint(hi6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor3 = this.n;
                if (b == 0) {
                    i6 = 2131751075;
                }
                editTextBoldCursor3.setContentDescription(hi6.M0(i6, null));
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
                bm.W3(this.H, false, 0.1f, true, false);
                db9[] db9VarArr = new db9[7];
                this.c0 = db9VarArr;
                db9VarArr[0] = new db9(2131624308, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[1] = new db9(2131624309, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[c] = new db9(2131624301, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[3] = new db9(2131624310, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[4] = new db9(2131624307, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[5] = new db9(2131624306, bm.M(120.0f), bm.M(120.0f), true, null);
                this.c0[6] = new db9(2131624311, bm.M(120.0f), bm.M(120.0f), true, null);
                db9 db9Var = this.c0[6];
                db9Var.h = true;
                db9Var.L(19);
                this.c0[c].O(97, this.f0);
                G0(true);
                if (b == 1) {
                    lhc lhcVar = this.d0;
                    if (lhcVar != null) {
                        bm.r(lhcVar);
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
                this.simpleActionBar.setTitle(hi6.M0(2131747086, null));
                this.h.setVisibility(0);
                this.h.setText(hi6.M0(2131742274, null));
                this.c.setText(hi6.M0(2131747086, null));
                this.d.setText(hi6.M0(2131747085, null));
                this.d.setVisibility(0);
                this.n.setHint(hi6.M0(2131747084, null));
                this.n.setContentDescription(hi6.M0(2131747084, null));
                this.n.setImeOptions(268435461);
                this.a.f(2131624303, 120, 120, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(hi6.M0(2131745986, null));
                if (!this.Z) {
                    this.h.setText(hi6.M0(2131742274, null));
                }
                this.c.setText(hi6.M0(2131745986, null));
                this.d.setText(hi6.M0(2131745987, null));
                this.d.setVisibility(0);
                this.n.setHint(hi6.M0(2131747018, null));
                this.n.setContentDescription(hi6.M0(2131747018, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(2131624302, 120, 120, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(hi6.M0(2131747079, null));
                this.c.setText(hi6.M0(2131747079, null));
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
                    valueOf.setSpan(new wwb(obj2, 0), indexOf, i8, 0);
                }
                this.d.setText(bm.n0(hi6.M0(2131745719, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(2131624305, 120, 120, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(hi6.M0(2131743177, null));
                this.c.setText(hi6.M0(2131743177, null));
                this.r.setVisibility(8);
                this.b0.setVisibility(0);
                kza kzaVar2 = this.d;
                String str3 = this.U.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                kzaVar2.setText(hi6.a0("EmailPasswordConfirmText2", null, 2131751158, str));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(hi6.M0(2131745760, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final thc b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        thc thcVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = thcVar.O;
                                if (b3 == 0) {
                                    thcVar.y0();
                                    TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = new TLRPC.TL_auth_recoverPassword();
                                    tL_auth_recoverPassword.code = thcVar.a0;
                                    thcVar.getConnectionsManager().sendRequest(tL_auth_recoverPassword, new nhc(thcVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                                    String M02 = hi6.M0(2131742272, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.U = M02;
                                    deVar.S = hi6.M0(2131742273, null);
                                    alertDialog$Builder.j(hi6.M0(2131742274, null), new mhc(thcVar, (byte) 2));
                                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                    thcVar.showDialog(deVar);
                                    TextView textView32 = (TextView) deVar.d(-1);
                                    if (textView32 != null) {
                                        ezb.X(textView32, cyb.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    thcVar.B0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (thcVar.O == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.X = true;
                                    twoStepVerificationActivity.E = thcVar.U;
                                    twoStepVerificationActivity.F = false;
                                    twoStepVerificationActivity.Y = thcVar.J;
                                    thcVar.presentFragment(twoStepVerificationActivity, true);
                                    nc6 nc6Var = thcVar.g0;
                                    if (nc6Var != null) {
                                        bm.f3(nc6Var);
                                        thcVar.g0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                thcVar.D0();
                                return;
                            case 3:
                                byte b4 = thcVar.O;
                                thcVar.M = true;
                                TransformationMethod transformationMethod = thcVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = thcVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    ezb.s(thcVar.H, cyb.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                        thcVar.c0[3].L(-1);
                                        db9 animatedDrawable = thcVar.a.getAnimatedDrawable();
                                        db9 db9Var2 = thcVar.c0[3];
                                        if (animatedDrawable != db9Var2) {
                                            thcVar.a.setAnimation(db9Var2);
                                            thcVar.c0[3].J(18, false, false);
                                        }
                                        thcVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    ezb.s(thcVar.H, cyb.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && thcVar.n.length() > 0 && thcVar.n.hasFocus()) {
                                        thcVar.c0[3].L(18);
                                        db9 animatedDrawable2 = thcVar.a.getAnimatedDrawable();
                                        db9 db9Var22 = thcVar.c0[3];
                                        if (animatedDrawable2 != db9Var22) {
                                            thcVar.a.setAnimation(db9Var22);
                                        }
                                        thcVar.c0[3].P(false, 0.0f);
                                        thcVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = thcVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                thcVar.M = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(thcVar.getParentActivity());
                                alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(hi6.M0(2131745757, null), new mhc(thcVar, (byte) 1));
                                String M022 = hi6.M0(2131745732, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M022;
                                deVar2.U = hi6.M0(2131745713, null);
                                thcVar.showDialog(deVar2);
                                return;
                            default:
                                thcVar.i0();
                                return;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(2131624305, 120, 120, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(hi6.M0(2131743489, null));
                this.d.setText(hi6.M0(2131745182, null));
                this.b.setText(hi6.M0(2131743491, null));
                this.d.setVisibility(0);
                this.a.f(2131624304, 140, 140, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(hi6.M0(2131743493, null));
                this.d.setText(hi6.M0(2131743492, null));
                if (this.Y) {
                    this.b.setText(hi6.M0(2131743495, null));
                } else {
                    boolean z2 = this.K;
                    TextView textView4 = this.b;
                    if (z2) {
                        textView4.setText(hi6.M0(2131751730, null));
                    } else {
                        textView4.setText(hi6.M0(2131743494, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624352, 160, 160, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(hi6.M0(2131746859, null));
                this.c.setText(hi6.M0(2131746859, null));
                this.d.setText(hi6.M0(2131752119, null));
                this.d.setVisibility(0);
                this.e.setText(hi6.M0(2131750545, null));
                this.e.setVisibility(0);
                this.n.setHint(hi6.M0(2131748444, null));
                this.n.setContentDescription(hi6.M0(2131748444, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624358, 120, 120, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(hi6.M0(2131752118, null));
                this.d.setText(hi6.M0(2131752117, null));
                this.b.setText(hi6.M0(2131752120, null));
                this.d.setVisibility(0);
                this.a.f(2131624357, 140, 140, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor5 = this.n;
        if (editTextBoldCursor5 != null) {
            editTextBoldCursor5.addTextChangedListener(new shc(this, (byte) 1));
        }
        K0();
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    public final void e0(Runnable runnable) {
        int i = 0;
        while (true) {
            vl6 vl6Var = this.s;
            zm2[] zm2VarArr = vl6Var.f;
            if (i < zm2VarArr.length) {
                zm2 zm2Var = zm2VarArr[i];
                zm2Var.postDelayed(new b78(zm2Var, (byte) 1), i * 75);
                i++;
            } else {
                vl6Var.postDelayed(new gsb(this, runnable, (byte) 26), (zm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    @Override
    public final void finishFragment() {
        if (this.J >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle j = zu2.j("afterSignup", true);
            yp6 yp6Var = new yp6();
            yp6Var.u0(j);
            presentFragment(yp6Var, true);
            return;
        }
        super.finishFragment();
    }

    public final boolean g0() {
        byte b = this.O;
        if ((b == 5 || b == 4) && !bm.R1()) {
            Point point = bm.q;
            if (point.x < point.y && !bm.D1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final j7a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.B6));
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new eh2((byte) 0));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = hi6.M0(2131745759, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = hi6.M0(2131743489, null);
        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
        showDialog(deVar);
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
        rv7.f(this.currentAccount).k(rv7.r0, new Object[0]);
        finishFragment();
    }

    public final void k0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            if (!TwoStepVerificationActivity.c0(password, false)) {
                dk.u0(getParentActivity(), hi6.M0(2131743378, null), true);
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
                        rv7.f(this.currentAccount).k(rv7.r0, null, passwordKdfAlgo, securePasswordKdfAlgo, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.N) {
                x0();
                D0();
            }
            rv7.f(this.currentAccount).k(rv7.s0, this.U);
        }
    }

    public final void l0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.U = password;
            TwoStepVerificationActivity.g0(password);
            rv7.f(this.currentAccount).k(rv7.s0, this.U);
            D0();
        }
    }

    public final void m0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nhc(this, (byte) 4), 8);
            return;
        }
        x0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(hi6.M0(2131752116, null));
            ezb.X(this.d, cyb.j7, null);
            A0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = hi6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = hi6.G(intValue / 60, "Minutes", new Object[0]);
            }
            H0(hi6.M0(2131689472, null), hi6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            H0(hi6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void n0(byte[] bArr) {
        byte[] bArr2;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.U.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            bArr2 = b1a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        } else {
            bArr2 = null;
        }
        t2b t2bVar = new t2b(this, bArr2, (byte) 19);
        TL_account.Password password = this.U;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_inputCheckPasswordSRP d = b1a.d(bArr2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            getpasswordsettings.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                t2bVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, t2bVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        t2bVar.run(null, tL_error2);
    }

    public final void o0(String str) {
        thc thcVar = new thc(this.currentAccount, 0, this.U);
        thcVar.K = this.K;
        thcVar.L.addAll(this.L);
        thcVar.L.add(this);
        thcVar.a0 = str;
        thcVar.J = this.J;
        presentFragment(thcVar, true);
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
            if (this.O == 2 && bm.P1()) {
                this.a.setVisibility(8);
            } else if (!h0()) {
                gb9 gb9Var = this.a;
                Point point = bm.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                gb9Var.setVisibility(i);
            }
        }
        f83 f83Var = this.b0;
        if (f83Var != null) {
            if (!g0()) {
                i2 = 8;
            }
            f83Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = false;
        lhc lhcVar = this.d0;
        if (lhcVar != null) {
            bm.r(lhcVar);
            this.d0 = null;
        }
        if (this.c0 != null) {
            int i = 0;
            while (true) {
                db9[] db9VarArr = this.c0;
                if (i >= db9VarArr.length) {
                    break;
                }
                db9VarArr[i].y(false);
                i++;
            }
            this.c0 = null;
        }
        bm.B2(getParentActivity(), this.classGuid);
        if (g0()) {
            bm.C2(getParentActivity(), this.classGuid);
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
        bm.Y2(getParentActivity(), this.classGuid);
        if (g0()) {
            bm.Z2(getParentActivity(), this.classGuid);
            bm.w1(this.fragmentView);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !g0()) {
                bm.g3(new lhc(this, (byte) 1), 200L);
            }
            vl6 vl6Var = this.s;
            if (vl6Var != null && vl6Var.getVisibility() == 0) {
                bm.g3(new lhc(this, (byte) 2), 200L);
            }
        }
    }

    public final void p0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        rv7 f = rv7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password = this.U;
        f.k(rv7.r0, bArr, password.new_algo, password.new_secure_algo, password.secure_random, this.R, this.Q, null, this.P);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        TL_account.Password password2 = this.U;
        password2.has_password = true;
        password2.has_recovery = true;
        password2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.B0(password2, this.V, this.W, this.X);
        twoStepVerificationActivity.Y = this.J;
        presentFragment(twoStepVerificationActivity, true);
        rv7.f(this.currentAccount).k(rv7.s0, this.U);
        nc6 nc6Var = this.g0;
        if (nc6Var != null) {
            bm.f3(nc6Var);
            this.g0 = null;
        }
    }

    public final void q0() {
        if (this.U.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(hi6.M0(2131747473, null), new mhc(this, (byte) 4));
            boolean z = this.U.has_recovery;
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.U = hi6.M0(2131742271, null);
            } else {
                deVar.U = hi6.M0(2131742270, null);
            }
            deVar.S = hi6.M0(2131742255, null);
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
        thc thcVar = new thc(7, password);
        thcVar.K = this.K;
        thcVar.E0(this.V, this.W, this.X, this.Z);
        thcVar.L.addAll(arrayList);
        thcVar.Y = this.Y;
        thcVar.J = this.J;
        presentFragment(thcVar, true);
        rv7 f = rv7.f(this.currentAccount);
        byte[] bArr = this.V;
        TL_account.Password password2 = this.U;
        f.k(rv7.r0, bArr, password2.new_algo, password2.new_secure_algo, password2.secure_random, this.R, this.Q, null, this.P);
        rv7.f(this.currentAccount).k(rv7.s0, this.U);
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
            rv7.f(this.currentAccount).k(rv7.t0, new Object[0]);
            nc6 nc6Var = this.g0;
            if (nc6Var != null) {
                bm.f3(nc6Var);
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
            rv7.f(this.currentAccount).k(rv7.s0, this.U);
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
        rv7.f(this.currentAccount).k(rv7.s0, this.U);
        nc6 nc6Var = this.g0;
        if (nc6Var != null) {
            bm.f3(nc6Var);
            this.g0 = null;
        }
    }

    public final void u0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        TL_account.Password password;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new fa1((byte) 11, this, z), 8);
            return;
        }
        x0();
        int i = rv7.r0;
        ArrayList arrayList = this.L;
        if (tL_error == null) {
            if ((tLObject instanceof TLRPC.TL_boolTrue) || (tLObject instanceof TLRPC.auth_Authorization)) {
                getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                int i2 = rv7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    rv7.f(this.currentAccount).k(rv7.t0, new Object[0]);
                    rv7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.U.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(hi6.M0(2131747473, null), new x0a(this, bArr, (byte) 20));
                        de deVar = alertDialog$Builder.a;
                        if (str == null && (password = this.U) != null && password.has_password) {
                            deVar.U = hi6.M0(2131742270, null);
                        } else {
                            deVar.U = hi6.M0(2131742261, null);
                        }
                        deVar.S = hi6.M0(2131742255, null);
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
                        rv7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    thc thcVar = new thc(7, this.U);
                    thcVar.K = this.K;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.V;
                    }
                    thcVar.E0(bArr3, this.W, this.X, this.Z);
                    thcVar.Y = this.Y;
                    thcVar.J = this.J;
                    presentFragment(thcVar, true);
                    rv7.f(this.currentAccount).k(i2, this.U);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                H0(hi6.M0(2131689472, null), hi6.M0(2131747087, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                H0(hi6.M0(2131689472, null), hi6.M0(2131751159, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    G = hi6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = hi6.G(intValue / 60, "Minutes", new Object[0]);
                }
                H0(hi6.M0(2131689472, null), hi6.a0("FloodWaitTime", null, 2131750640, G));
            } else {
                H0(hi6.M0(2131689472, null), tL_error.text);
            }
        } else {
            rv7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            rv7 f = rv7.f(this.currentAccount);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo = passwordinputsettings.new_algo;
            TL_account.Password password3 = this.U;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password3.new_secure_algo;
            byte[] bArr4 = password3.secure_random;
            String str2 = this.R;
            f.k(i, bArr, passwordKdfAlgo, securePasswordKdfAlgo, bArr4, str2, this.Q, str2, this.P);
            TL_account.Password password4 = this.U;
            password4.email_unconfirmed_pattern = this.R;
            thc thcVar2 = new thc(5, password4);
            thcVar2.K = this.K;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.V;
            }
            thcVar2.E0(bArr2, this.W, this.X, this.Z);
            thcVar2.Y = this.Y;
            thcVar2.J = this.J;
            presentFragment(thcVar2, true);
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
                    tL_inputCheckPasswordSRP = b1a.d(this.V, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                } else {
                    tL_inputCheckPasswordSRP = null;
                }
                updatepasswordsettings.password = tL_inputCheckPasswordSRP;
            }
        }
        if (!z && str != null) {
            byte[] j1 = bm.j1(str);
            TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = this.U.new_algo;
            if (passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                bArr2 = j1;
                bArr = b1a.c(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
            } else {
                bArr2 = j1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        qi2 qi2Var = new qi2(this, z, bArr, str, passwordinputsettings, (byte) 5);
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
                    byte[] b = b1a.b(bArr2, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo3);
                    passwordinputsettings.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        qi2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, qi2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            qi2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLObject, qi2Var, 10);
    }

    public final void w0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void x0() {
        eva evaVar = this.E;
        if (evaVar != null) {
            evaVar.b(false);
        }
    }

    public final void y0() {
        eva evaVar;
        if (getParentActivity() != null && !getParentActivity().isFinishing() && (evaVar = this.E) != null) {
            evaVar.b(true);
        }
    }

    public final void z0() {
        zm2[] zm2VarArr;
        for (zm2 zm2Var : this.s.f) {
            zm2Var.setText("");
            zm2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        bm.D3(8.0f, this.s, new lhc(this, (byte) 5));
    }

    public void C0() {
    }

    public thc(int i, TL_account.Password password) {
        super(null);
        this.I = false;
        this.J = -1;
        this.L = new ArrayList();
        this.V = new byte[0];
        this.e0 = new lhc(this, (byte) 8);
        this.f0 = new lhc(this, (byte) 0);
        this.O = i;
        this.U = password;
        if (password == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new nhc(this, (byte) 0), 10);
            return;
        }
        this.T = !TextUtils.isEmpty(password.email_unconfirmed_pattern);
    }
}
