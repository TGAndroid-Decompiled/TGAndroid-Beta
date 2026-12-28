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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public class q2f extends e {
    public pta H;
    public ValueAnimator I;
    public boolean J;
    public c7 K;
    public boolean L;
    public int M;
    public boolean N;
    public final ArrayList O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public String S;
    public String T;
    public String U;
    public boolean V;
    public boolean W;
    public p3d X;
    public byte[] Y;
    public long Z;
    public sa9 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public vxa d;
    public String d0;
    public TextView e;
    public h73 e0;
    public TextView f;
    public pa9[] f0;
    public i2f g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public tc6 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public zl6 s;
    public q6a w;
    public t1 x;
    public yka y;

    public q2f(int i, int i2, p3d p3dVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new i2f(this, (byte) 2);
        this.i0 = new i2f(this, (byte) 3);
        this.currentAccount = i;
        this.R = i2;
        this.X = p3dVar;
        this.W = !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new k2f(this, (byte) 0), 10);
            }
        }
    }

    public static jr5 h0(q2f q2fVar) {
        return q2fVar.parentLayout;
    }

    public static dx5 j0(q2f q2fVar) {
        return q2fVar.mSystemInsets;
    }

    public static dx5 k0(q2f q2fVar) {
        return q2fVar.mSystemInsets;
    }

    public static TextView m0(Context context) {
        int i;
        TextView k = g59.k(context, 1, 16.0f);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        k.setGravity(i | 16);
        k.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(k, aje.k6, null);
        k.setBackground(aje.L0(false));
        return k;
    }

    public final void A0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        p3d p3dVar = this.X;
        p3dVar.has_password = true;
        if (!p3dVar.has_recovery) {
            p3dVar.has_recovery = !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern);
        }
        p3d p3dVar2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(p3dVar2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        yv7.f(this.currentAccount).k(yv7.s0, this.X);
        tc6 tc6Var = this.j0;
        if (tc6Var != null) {
            nm.h3(tc6Var);
            this.j0 = null;
        }
    }

    public final void B0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, q3d q3dVar) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        p3d p3dVar;
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ka1(this, z, (byte) 11), 8);
            return;
        }
        E0();
        int i = yv7.r0;
        ArrayList arrayList = this.O;
        if (tL_error == null) {
            if (emb.d(hqb.boolTrue, tLObject) || (tLObject instanceof i5d)) {
                getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                int i2 = yv7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    yv7.f(this.currentAccount).k(yv7.t0, new Object[0]);
                    yv7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.X.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(ki6.M0(2131747396, null), new dx9(this, bArr, (byte) 23));
                        ze zeVar = alertDialog$Builder.a;
                        if (str == null && (p3dVar = this.X) != null && p3dVar.has_password) {
                            zeVar.X = ki6.M0(2131742159, null);
                        } else {
                            zeVar.X = ki6.M0(2131742150, null);
                        }
                        zeVar.V = ki6.M0(2131742144, null);
                        Dialog showDialog = showDialog(zeVar);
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
                    p3d p3dVar2 = this.X;
                    p3dVar2.has_password = true;
                    if (!p3dVar2.has_recovery) {
                        p3dVar2.has_recovery = !TextUtils.isEmpty(p3dVar2.email_unconfirmed_pattern);
                    }
                    if (this.b0) {
                        yv7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    q2f q2fVar = new q2f(7, this.X);
                    q2fVar.N = this.N;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.Y;
                    }
                    q2fVar.L0(bArr3, this.Z, this.a0, this.c0);
                    q2fVar.b0 = this.b0;
                    q2fVar.M = this.M;
                    presentFragment(q2fVar, true);
                    yv7.f(this.currentAccount).k(i2, this.X);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(tL_error.text) && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(tL_error.text)) {
                O0(ki6.M0(2131689472, null), ki6.M0(2131747010, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(tL_error.text)) {
                O0(ki6.M0(2131689472, null), ki6.M0(2131751123, null));
            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.A(tL_error.text).intValue();
                if (intValue < 60) {
                    G = ki6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = ki6.G(intValue / 60, "Minutes", new Object[0]);
                }
                O0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
            } else {
                O0(ki6.M0(2131689472, null), tL_error.text);
            }
        } else {
            yv7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            yv7 f = yv7.f(this.currentAccount);
            vhc vhcVar = q3dVar.new_algo;
            p3d p3dVar3 = this.X;
            umc umcVar = p3dVar3.new_secure_algo;
            byte[] bArr4 = p3dVar3.secure_random;
            String str2 = this.U;
            f.k(i, bArr, vhcVar, umcVar, bArr4, str2, this.T, str2, this.S);
            p3d p3dVar4 = this.X;
            p3dVar4.email_unconfirmed_pattern = this.U;
            q2f q2fVar2 = new q2f(5, p3dVar4);
            q2fVar2.N = this.N;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.Y;
            }
            q2fVar2.L0(bArr2, this.Z, this.a0, this.c0);
            q2fVar2.b0 = this.b0;
            q2fVar2.M = this.M;
            presentFragment(q2fVar2, true);
        }
    }

    public final void C0(TLMethod tLMethod, boolean z, String str, q3d q3dVar) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        y2c y2cVar;
        if (tLMethod instanceof ind) {
            ind indVar = (ind) tLMethod;
            if (indVar.password == null) {
                p3d p3dVar = this.X;
                vhc vhcVar = p3dVar.current_algo;
                if (vhcVar instanceof whc) {
                    y2cVar = qwh.d(this.Y, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar);
                } else {
                    y2cVar = null;
                }
                indVar.password = y2cVar;
            }
        }
        if (!z && str != null) {
            byte[] k1 = nm.k1(str);
            vhc vhcVar2 = this.X.new_algo;
            if (vhcVar2 instanceof whc) {
                bArr2 = k1;
                bArr = qwh.c(k1, (whc) vhcVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        bi2 bi2Var = new bi2(this, z, bArr, str, q3dVar, (byte) 6);
        if (!z) {
            if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
                umc umcVar = this.X.new_secure_algo;
                if (umcVar instanceof vmc) {
                    vmc vmcVar = (vmc) umcVar;
                    byte[] m = Utilities.m(bArr2, vmcVar.salt);
                    byte[] bArr4 = new byte[32];
                    System.arraycopy(m, 0, bArr4, 0, 32);
                    byte[] bArr5 = new byte[16];
                    System.arraycopy(m, 32, bArr5, 0, 16);
                    byte[] bArr6 = new byte[32];
                    System.arraycopy(this.a0, 0, bArr6, 0, 32);
                    Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                    ?? tLObject = new TLObject();
                    q3dVar.new_secure_settings = tLObject;
                    tLObject.secure_algo = vmcVar;
                    tLObject.secure_secret = bArr6;
                    tLObject.secure_secret_id = this.Z;
                    q3dVar.flags |= 4;
                }
            }
            vhc vhcVar3 = this.X.new_algo;
            if (vhcVar3 instanceof whc) {
                if (str != null) {
                    byte[] b = qwh.b(bArr2, (whc) vhcVar3);
                    q3dVar.new_password_hash = b;
                    if (b == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "ALGO_INVALID";
                        bi2Var.run(null, tL_error);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, bi2Var, 10);
                return;
            }
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "PASSWORD_HASH_INVALID";
            bi2Var.run(null, tL_error2);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, bi2Var, 10);
    }

    public final void D0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void E0() {
        pta ptaVar = this.H;
        if (ptaVar != null) {
            ptaVar.b(false);
        }
    }

    public final void F0() {
        pta ptaVar;
        if (getParentActivity() != null && !getParentActivity().isFinishing() && (ptaVar = this.H) != null) {
            ptaVar.b(true);
        }
    }

    public final void G0() {
        hm2[] hm2VarArr;
        for (hm2 hm2Var : this.s.f) {
            hm2Var.setText("");
            hm2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        nm.F3(8.0f, this.s, new i2f(this, (byte) 6));
    }

    public final void H0(boolean z) {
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
        nm.F3(5.0f, this.r, null);
    }

    public final void I0() {
        p3d p3dVar = this.X;
        if (!p3dVar.has_recovery) {
            q2f q2fVar = new q2f(this.currentAccount, 3, p3dVar);
            q2fVar.N = this.N;
            q2fVar.L0(this.Y, this.Z, this.a0, this.c0);
            q2fVar.S = this.S;
            q2fVar.T = this.T;
            ArrayList arrayList = this.O;
            ArrayList arrayList2 = q2fVar.O;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            q2fVar.b0 = this.b0;
            q2fVar.M = this.M;
            presentFragment(q2fVar);
            return;
        }
        this.U = "";
        M0(false);
    }

    public final void K0() {
        if (getParentActivity() != null) {
            int i = 2;
            switch (this.R) {
                case 0:
                case 1:
                    if (this.n.length() == 0) {
                        H0(false);
                        return;
                    } else if (!this.n.getText().toString().equals(this.S) && this.R == 1) {
                        nm.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), ki6.M0(2131747011, null), 0).show();
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.R == 0) {
                            i = 1;
                        }
                        q2f q2fVar = new q2f(i2, i, this.X);
                        q2fVar.N = this.N;
                        q2fVar.S = this.n.getText().toString();
                        q2fVar.L0(this.Y, this.Z, this.a0, this.c0);
                        q2fVar.d0 = this.d0;
                        q2fVar.O.addAll(this.O);
                        q2fVar.O.add(this);
                        q2fVar.b0 = this.b0;
                        q2fVar.M = this.M;
                        presentFragment(q2fVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.T = obj;
                    if (obj.equalsIgnoreCase(this.S)) {
                        try {
                            Toast.makeText(getParentActivity(), ki6.M0(2131747013, null), 0).show();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        H0(false);
                        return;
                    }
                    I0();
                    return;
                case 3:
                    if (!this.c0 && this.h.getVisibility() != 0) {
                        this.h.setVisibility(0);
                        R0();
                    }
                    String obj2 = this.n.getText().toString();
                    this.U = obj2;
                    if (obj2 != null && obj2.length() >= 3) {
                        int lastIndexOf = obj2.lastIndexOf(46);
                        int lastIndexOf2 = obj2.lastIndexOf(64);
                        if (lastIndexOf2 >= 0 && lastIndexOf >= lastIndexOf2) {
                            M0(false);
                            return;
                        }
                    }
                    H0(false);
                    return;
                case 4:
                    String code = this.s.getCode();
                    ?? tLMethod = new TLMethod();
                    tLMethod.code = code;
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ata(this, code, (byte) 23), 10);
                    return;
                case 5:
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new k2f(this, (byte) 2), 10);
                    F0();
                    return;
                case 6:
                    p3d p3dVar = this.X;
                    if (p3dVar == null) {
                        F0();
                        this.Q = true;
                        return;
                    }
                    q2f q2fVar2 = new q2f(this.currentAccount, 0, p3dVar);
                    q2fVar2.N = this.N;
                    q2fVar2.b0 = this.b0;
                    q2fVar2.M = this.M;
                    presentFragment(q2fVar2, true);
                    return;
                case 7:
                    if (this.b0) {
                        finishFragment();
                        return;
                    } else if (this.N) {
                        Bundle m = du2.m("afterSignup", true);
                        dq6 dq6Var = new dq6();
                        dq6Var.B0(m);
                        presentFragment(dq6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.I0(this.X, this.Y, this.Z, this.a0);
                        twoStepVerificationActivity.b0 = this.M;
                        presentFragment(twoStepVerificationActivity, true);
                        tc6 tc6Var = this.j0;
                        if (tc6Var != null) {
                            nm.h3(tc6Var);
                            this.j0 = null;
                            return;
                        }
                        return;
                    }
                case 8:
                    if (this.X == null) {
                        F0();
                        this.Q = true;
                        return;
                    }
                    String obj3 = this.n.getText().toString();
                    if (obj3.length() == 0) {
                        H0(false);
                        return;
                    }
                    byte[] k1 = nm.k1(obj3);
                    F0();
                    Utilities.e.b(new l2f(this, k1, (byte) 0));
                    return;
                case 9:
                    finishFragment();
                    return;
                default:
                    return;
            }
        }
    }

    public final void L0(byte[] bArr, long j, byte[] bArr2, boolean z) {
        this.Y = bArr;
        this.a0 = bArr2;
        this.Z = j;
        this.c0 = z;
    }

    public final void M0(boolean z) {
        p3d p3dVar;
        Object obj;
        if (z && this.W && this.X.has_password) {
            F0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new k2f(this, (byte) 3));
            return;
        }
        String str = this.S;
        ?? tLObject = new TLObject();
        String str2 = "";
        if (z) {
            b6f.h(this.currentAccount).t();
            this.a0 = null;
            if (this.W) {
                tLObject.flags = 2;
                tLObject.email = "";
            } else {
                tLObject.flags = 3;
                tLObject.hint = "";
                tLObject.new_password_hash = new byte[0];
                tLObject.new_algo = new TLObject();
                tLObject.email = "";
            }
        } else {
            String str3 = this.T;
            if (str3 == null && (p3dVar = this.X) != null) {
                str3 = p3dVar.hint;
                this.T = str3;
            }
            if (str3 == null) {
                this.T = "";
            } else {
                str2 = str3;
            }
            if (str != null) {
                tLObject.flags |= 1;
                tLObject.hint = str2;
                tLObject.new_algo = this.X.new_algo;
            }
            if (this.U.length() > 0) {
                tLObject.flags |= 2;
                tLObject.email = this.U.trim();
            }
        }
        if (this.d0 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.code = this.d0;
            tLMethod.new_settings = tLObject;
            obj = tLMethod;
        } else {
            ?? tLMethod2 = new TLMethod();
            byte[] bArr = this.Y;
            if (bArr == null || bArr.length == 0 || (z && this.W)) {
                tLMethod2.password = new TLObject();
            }
            tLMethod2.new_settings = tLObject;
            obj = tLMethod2;
        }
        Object obj2 = obj;
        F0();
        Utilities.e.b(new gh7(this, obj2, z, str, (Object) tLObject, (byte) 24));
    }

    public final void N0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q2f.N0(boolean):void");
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131742294, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ki6.M0(2131743382, null), null);
        alertDialog$Builder.g(ki6.M0(2131750512, null), new j2f(this, (byte) 4));
        cke.X((TextView) alertDialog$Builder.o().d(-2), aje.k7, null);
    }

    public final void Q0() {
        boolean z;
        if (this.c != null && this.simpleActionBar != null) {
            if (this.w.getScrollY() > this.c.getBottom() - nm.M(8.0f)) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.J) {
                this.J = z;
                ValueAnimator valueAnimator = this.I;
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
                this.I = ofFloat;
                ofFloat.addUpdateListener(new ogb(this, (byte) 19));
                this.I.setDuration(150L);
                this.I.start();
            }
        }
    }

    public final void R0() {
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
        yka ykaVar = this.y;
        if (!z) {
            i = 8;
        }
        ykaVar.setVisibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        hm2[] hm2VarArr;
        int i2;
        int i3;
        boolean z;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 28));
        byte b = this.R;
        if (b == 5) {
            this.simpleActionBar.E().a(0, 2131231253).g(1, ki6.M0(2131754943, null));
        }
        if (!o0()) {
            pta D = this.simpleActionBar.D(2, ki6.M0(2131747819, null), null, null);
            this.H = D;
            if (b != 5 && b != 4) {
                if (b != 2) {
                    D.a(false, false);
                }
            } else {
                D.c(false, false);
            }
        }
        TextView m0 = m0(context);
        this.h = m0;
        m0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final q2f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                q2f q2fVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = q2fVar.R;
                        if (b3 == 0) {
                            q2fVar.F0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = q2fVar.d0;
                            q2fVar.getConnectionsManager().sendRequest(tLMethod, new k2f(q2fVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                            String M0 = ki6.M0(2131742161, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.X = M0;
                            zeVar.V = ki6.M0(2131742162, null);
                            alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            q2fVar.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            q2fVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (q2fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = q2fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = q2fVar.M;
                            q2fVar.presentFragment(twoStepVerificationActivity, true);
                            tc6 tc6Var = q2fVar.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                q2fVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        q2fVar.K0();
                        return;
                    case 3:
                        byte b4 = q2fVar.R;
                        q2fVar.P = true;
                        TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(-1);
                                pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var = q2fVar.f0[3];
                                if (animatedDrawable != pa9Var) {
                                    q2fVar.a.setAnimation(pa9Var);
                                    q2fVar.f0[3].J(18, false, false);
                                }
                                q2fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(18);
                                pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var2 = q2fVar.f0[3];
                                if (animatedDrawable2 != pa9Var2) {
                                    q2fVar.a.setAnimation(pa9Var2);
                                }
                                q2fVar.f0[3].P(false, 0.0f);
                                q2fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        q2fVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                        String M02 = ki6.M0(2131745654, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131745635, null);
                        q2fVar.showDialog(zeVar2);
                        return;
                    default:
                        q2fVar.p0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b == 2 && nm.Q1()) {
            this.a.setVisibility(8);
        } else if (!o0()) {
            sa9 sa9Var = this.a;
            Point point = nm.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            sa9Var.setVisibility(i);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i4 = aje.A6;
        cke.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        vxa vxaVar = new vxa(context);
        this.d = vxaVar;
        vxaVar.setTag(-33024);
        cke.X(this.d, aje.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(nm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        TextView m02 = m0(context);
        this.e = m02;
        m02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final q2f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                q2f q2fVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = q2fVar.R;
                        if (b3 == 0) {
                            q2fVar.F0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = q2fVar.d0;
                            q2fVar.getConnectionsManager().sendRequest(tLMethod, new k2f(q2fVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                            String M0 = ki6.M0(2131742161, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.X = M0;
                            zeVar.V = ki6.M0(2131742162, null);
                            alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            q2fVar.showDialog(zeVar);
                            TextView textView3 = (TextView) zeVar.d(-1);
                            if (textView3 != null) {
                                cke.X(textView3, aje.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            q2fVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (q2fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = q2fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = q2fVar.M;
                            q2fVar.presentFragment(twoStepVerificationActivity, true);
                            tc6 tc6Var = q2fVar.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                q2fVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        q2fVar.K0();
                        return;
                    case 3:
                        byte b4 = q2fVar.R;
                        q2fVar.P = true;
                        TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(-1);
                                pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var = q2fVar.f0[3];
                                if (animatedDrawable != pa9Var) {
                                    q2fVar.a.setAnimation(pa9Var);
                                    q2fVar.f0[3].J(18, false, false);
                                }
                                q2fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(18);
                                pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var2 = q2fVar.f0[3];
                                if (animatedDrawable2 != pa9Var2) {
                                    q2fVar.a.setAnimation(pa9Var2);
                                }
                                q2fVar.f0[3].P(false, 0.0f);
                                q2fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        q2fVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                        String M02 = ki6.M0(2131745654, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131745635, null);
                        q2fVar.showDialog(zeVar2);
                        return;
                    default:
                        q2fVar.p0();
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        this.b.setGravity(17);
        cke.X(this.b, aje.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(nm.o());
        this.b.setBackground(sie.f(aje.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final q2f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                q2f q2fVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = q2fVar.R;
                        if (b3 == 0) {
                            q2fVar.F0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = q2fVar.d0;
                            q2fVar.getConnectionsManager().sendRequest(tLMethod, new k2f(q2fVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                            String M0 = ki6.M0(2131742161, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.X = M0;
                            zeVar.V = ki6.M0(2131742162, null);
                            alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            q2fVar.showDialog(zeVar);
                            TextView textView32 = (TextView) zeVar.d(-1);
                            if (textView32 != null) {
                                cke.X(textView32, aje.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            q2fVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (q2fVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = q2fVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = q2fVar.M;
                            q2fVar.presentFragment(twoStepVerificationActivity, true);
                            tc6 tc6Var = q2fVar.j0;
                            if (tc6Var != null) {
                                nm.h3(tc6Var);
                                q2fVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        q2fVar.K0();
                        return;
                    case 3:
                        byte b4 = q2fVar.R;
                        q2fVar.P = true;
                        TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = q2fVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(-1);
                                pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var = q2fVar.f0[3];
                                if (animatedDrawable != pa9Var) {
                                    q2fVar.a.setAnimation(pa9Var);
                                    q2fVar.f0[3].J(18, false, false);
                                }
                                q2fVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                q2fVar.f0[3].L(18);
                                pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                pa9 pa9Var2 = q2fVar.f0[3];
                                if (animatedDrawable2 != pa9Var2) {
                                    q2fVar.a.setAnimation(pa9Var2);
                                }
                                q2fVar.f0[3].P(false, 0.0f);
                                q2fVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        q2fVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                        String M02 = ki6.M0(2131745654, null);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131745635, null);
                        q2fVar.showDialog(zeVar2);
                        return;
                    default:
                        q2fVar.p0();
                        return;
                }
            }
        });
        if (b != 6 && b != 7 && b != 9) {
            c = 2;
            this.c.setTypeface(nm.o());
            this.c.setTextSize(1, 20.0f);
        } else {
            c = 2;
            this.c.setTypeface(nm.o());
            this.c.setTextSize(1, 24.0f);
        }
        t1 t1Var = new t1(context, (byte) 12);
        this.x = t1Var;
        t1Var.setOrientation(1);
        q6a q6aVar = new q6a(context, this.x, this.resourceProvider, false);
        this.w = q6aVar;
        q6aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (o0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, nqh.r(-2, -2, 1));
            this.x.addView(this.c, nqh.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, nqh.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), nqh.o(-1, 82));
            j1b j1bVar = new j1b((byte) 10, context, this);
            j1bVar.addView(this.w, nqh.c(-1.0f, -1));
            j1bVar.addView(this.b, nqh.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = j1bVar;
        } else {
            pa1 pa1Var = new pa1((byte) 10, context, this);
            pa1Var.addView(this.w);
            this.w.P.add(new i2f(this, (byte) 7));
            this.x.addView(this.a, nqh.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, nqh.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, nqh.t(-1, -2, 49, 0, 8, 0, 0));
            this.x.addView(new Space(context), nqh.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            cke.v(this.n, aje.f6, null);
            cke.X(this.n, i4, null);
            cke.D(this.n, aje.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(nm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new o2f(this, (byte) 0));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, nqh.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            c7 c7Var = new c7((byte) 5, context, this);
            this.K = c7Var;
            c7Var.setImageResource(2131232239);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(ki6.M0(2131743381, null));
            c7 c7Var2 = this.K;
            int i5 = aje.c6;
            cke.R(c7Var2, aje.d0(aje.v0(null, i5, false), 1, -1), null, cke.M(i5), null);
            cke.s(this.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
            nm.Y3(this.K, false, 0.1f, true, false);
            this.K.setOnClickListener(new View.OnClickListener(this) {
                public final q2f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r2;
                    q2f q2fVar = this.b;
                    switch (b2) {
                        case 0:
                            byte b3 = q2fVar.R;
                            if (b3 == 0) {
                                q2fVar.F0();
                                ?? tLMethod = new TLMethod();
                                tLMethod.code = q2fVar.d0;
                                q2fVar.getConnectionsManager().sendRequest(tLMethod, new k2f(q2fVar, (byte) 1));
                                return;
                            } else if (b3 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                String M0 = ki6.M0(2131742161, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.X = M0;
                                zeVar.V = ki6.M0(2131742162, null);
                                alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                q2fVar.showDialog(zeVar);
                                TextView textView32 = (TextView) zeVar.d(-1);
                                if (textView32 != null) {
                                    cke.X(textView32, aje.k7, null);
                                    return;
                                }
                                return;
                            } else if (b3 == 2) {
                                q2fVar.I0();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            if (q2fVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = q2fVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = q2fVar.M;
                                q2fVar.presentFragment(twoStepVerificationActivity, true);
                                tc6 tc6Var = q2fVar.j0;
                                if (tc6Var != null) {
                                    nm.h3(tc6Var);
                                    q2fVar.j0 = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            q2fVar.K0();
                            return;
                        case 3:
                            byte b4 = q2fVar.R;
                            q2fVar.P = true;
                            TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                    q2fVar.f0[3].L(-1);
                                    pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                    pa9 pa9Var = q2fVar.f0[3];
                                    if (animatedDrawable != pa9Var) {
                                        q2fVar.a.setAnimation(pa9Var);
                                        q2fVar.f0[3].J(18, false, false);
                                    }
                                    q2fVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                    q2fVar.f0[3].L(18);
                                    pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                    pa9 pa9Var2 = q2fVar.f0[3];
                                    if (animatedDrawable2 != pa9Var2) {
                                        q2fVar.a.setAnimation(pa9Var2);
                                    }
                                    q2fVar.f0[3].P(false, 0.0f);
                                    q2fVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = q2fVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            q2fVar.P = false;
                            return;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                            String M02 = ki6.M0(2131745654, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = ki6.M0(2131745635, null);
                            q2fVar.showDialog(zeVar2);
                            return;
                        default:
                            q2fVar.p0();
                            return;
                    }
                }
            });
            linearLayout.addView(this.K, nqh.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new p2f(this, (byte) 0));
            this.r.addView(linearLayout, nqh.e(-1, -2, 16));
            this.x.addView(this.r, nqh.o(-1, -2));
            h73 h73Var = new h73(context);
            this.e0 = h73Var;
            h73Var.setVisibility(8);
            pa1Var.addView(this.e0);
            zl6 zl6Var = new zl6((byte) 3, context, this);
            this.s = zl6Var;
            zl6Var.setTag(-33024);
            this.s.b(6, 1);
            for (hm2 hm2Var : this.s.f) {
                hm2Var.setShowSoftInputOnFocusCompat(!n0());
                hm2Var.addTextChangedListener(new ya2(this));
                hm2Var.setOnFocusChangeListener(new lu0(this, (byte) 20));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, nqh.t(-2, -2, 1, 0, 4, 0, 8));
            yka ykaVar = new yka(context, (g59) null);
            this.y = ykaVar;
            this.x.addView(ykaVar, nqh.o(-1, -2));
            this.x.addView(this.e, nqh.o(-1, 50));
            if (b == 4) {
                TextView m03 = m0(context);
                this.f = m03;
                m03.setText(ki6.M0(2131745637, null));
                this.x.addView(this.f, nqh.o(-1, 50));
                this.f.setOnClickListener(new View.OnClickListener(this) {
                    public final q2f b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        q2f q2fVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = q2fVar.R;
                                if (b3 == 0) {
                                    q2fVar.F0();
                                    ?? tLMethod = new TLMethod();
                                    tLMethod.code = q2fVar.d0;
                                    q2fVar.getConnectionsManager().sendRequest(tLMethod, new k2f(q2fVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                    String M0 = ki6.M0(2131742161, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = M0;
                                    zeVar.V = ki6.M0(2131742162, null);
                                    alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    q2fVar.showDialog(zeVar);
                                    TextView textView32 = (TextView) zeVar.d(-1);
                                    if (textView32 != null) {
                                        cke.X(textView32, aje.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    q2fVar.I0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (q2fVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = q2fVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = q2fVar.M;
                                    q2fVar.presentFragment(twoStepVerificationActivity, true);
                                    tc6 tc6Var = q2fVar.j0;
                                    if (tc6Var != null) {
                                        nm.h3(tc6Var);
                                        q2fVar.j0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                q2fVar.K0();
                                return;
                            case 3:
                                byte b4 = q2fVar.R;
                                q2fVar.P = true;
                                TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = q2fVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(-1);
                                        pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var = q2fVar.f0[3];
                                        if (animatedDrawable != pa9Var) {
                                            q2fVar.a.setAnimation(pa9Var);
                                            q2fVar.f0[3].J(18, false, false);
                                        }
                                        q2fVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(18);
                                        pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var2 = q2fVar.f0[3];
                                        if (animatedDrawable2 != pa9Var2) {
                                            q2fVar.a.setAnimation(pa9Var2);
                                        }
                                        q2fVar.f0[3].P(false, 0.0f);
                                        q2fVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = q2fVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                q2fVar.P = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                                String M02 = ki6.M0(2131745654, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = ki6.M0(2131745635, null);
                                q2fVar.showDialog(zeVar2);
                                return;
                            default:
                                q2fVar.p0();
                                return;
                        }
                    }
                });
            }
            this.x.addView(this.h, nqh.o(-1, 50));
            this.fragmentView = pa1Var;
        }
        cke.h(aje.U6, null, this.fragmentView);
        String str = "";
        switch (b) {
            case 0:
            case 1:
                int i6 = 2131745977;
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(ki6.M0(2131746775, null));
                    this.c.setText(ki6.M0(2131746775, null));
                } else {
                    if (b == 0) {
                        i2 = 2131751628;
                    } else {
                        i2 = 2131745977;
                    }
                    String M0 = ki6.M0(i2, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    this.h.setText(ki6.M0(2131742163, null));
                }
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                if (b == 0) {
                    i3 = 2131751039;
                } else {
                    i3 = 2131745977;
                }
                editTextBoldCursor2.setHint(ki6.M0(i3, null));
                EditTextBoldCursor editTextBoldCursor3 = this.n;
                if (b == 0) {
                    i6 = 2131751039;
                }
                editTextBoldCursor3.setContentDescription(ki6.M0(i6, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                if (b == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                nm.Y3(this.K, false, 0.1f, true, false);
                pa9[] pa9VarArr = new pa9[7];
                this.f0 = pa9VarArr;
                pa9VarArr[0] = new pa9(2131624322, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[1] = new pa9(2131624323, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[c] = new pa9(2131624315, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[3] = new pa9(2131624324, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[4] = new pa9(2131624321, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[5] = new pa9(2131624320, nm.M(120.0f), nm.M(120.0f), true, null);
                this.f0[6] = new pa9(2131624325, nm.M(120.0f), nm.M(120.0f), true, null);
                pa9 pa9Var = this.f0[6];
                pa9Var.h = true;
                pa9Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b == 1) {
                    i2f i2fVar = this.g0;
                    if (i2fVar != null) {
                        nm.r(i2fVar);
                    }
                    this.a.setAnimation(this.f0[6]);
                    this.a.d();
                    break;
                } else {
                    EditTextBoldCursor editTextBoldCursor4 = this.n;
                    ArrayList arrayList = editTextBoldCursor4.j1;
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
                    N0(true);
                    break;
                }
            case 2:
                this.simpleActionBar.setTitle(ki6.M0(2131747009, null));
                this.h.setVisibility(0);
                this.h.setText(ki6.M0(2131742163, null));
                this.c.setText(ki6.M0(2131747009, null));
                this.d.setText(ki6.M0(2131747008, null));
                this.d.setVisibility(0);
                this.n.setHint(ki6.M0(2131747007, null));
                this.n.setContentDescription(ki6.M0(2131747007, null));
                this.n.setImeOptions(268435461);
                this.a.f(2131624317, 120, 120, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(ki6.M0(2131745908, null));
                if (!this.c0) {
                    this.h.setText(ki6.M0(2131742163, null));
                }
                this.c.setText(ki6.M0(2131745908, null));
                this.d.setText(ki6.M0(2131745909, null));
                this.d.setVisibility(0);
                this.n.setHint(ki6.M0(2131746941, null));
                this.n.setContentDescription(ki6.M0(2131746941, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(2131624316, 120, 120, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(ki6.M0(2131747002, null));
                this.c.setText(ki6.M0(2131747002, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str2 = this.X.email_unconfirmed_pattern;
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
                    valueOf.setSpan(new the(obj2, 0), indexOf, i8, 0);
                }
                this.d.setText(nm.n0(ki6.M0(2131745641, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(2131624319, 120, 120, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(ki6.M0(2131743068, null));
                this.c.setText(ki6.M0(2131743068, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                vxa vxaVar2 = this.d;
                String str3 = this.X.email_unconfirmed_pattern;
                if (str3 != null) {
                    str = str3;
                }
                vxaVar2.setText(ki6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(ki6.M0(2131745682, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final q2f b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        q2f q2fVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = q2fVar.R;
                                if (b3 == 0) {
                                    q2fVar.F0();
                                    ?? tLMethod = new TLMethod();
                                    tLMethod.code = q2fVar.d0;
                                    q2fVar.getConnectionsManager().sendRequest(tLMethod, new k2f(q2fVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                                    String M02 = ki6.M0(2131742161, null);
                                    ze zeVar = alertDialog$Builder.a;
                                    zeVar.X = M02;
                                    zeVar.V = ki6.M0(2131742162, null);
                                    alertDialog$Builder.j(ki6.M0(2131742163, null), new j2f(q2fVar, (byte) 1));
                                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                                    q2fVar.showDialog(zeVar);
                                    TextView textView32 = (TextView) zeVar.d(-1);
                                    if (textView32 != null) {
                                        cke.X(textView32, aje.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    q2fVar.I0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (q2fVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = q2fVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = q2fVar.M;
                                    q2fVar.presentFragment(twoStepVerificationActivity, true);
                                    tc6 tc6Var = q2fVar.j0;
                                    if (tc6Var != null) {
                                        nm.h3(tc6Var);
                                        q2fVar.j0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                q2fVar.K0();
                                return;
                            case 3:
                                byte b4 = q2fVar.R;
                                q2fVar.P = true;
                                TransformationMethod transformationMethod = q2fVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = q2fVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    cke.s(q2fVar.K, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(-1);
                                        pa9 animatedDrawable = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var2 = q2fVar.f0[3];
                                        if (animatedDrawable != pa9Var2) {
                                            q2fVar.a.setAnimation(pa9Var2);
                                            q2fVar.f0[3].J(18, false, false);
                                        }
                                        q2fVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    cke.s(q2fVar.K, aje.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && q2fVar.n.length() > 0 && q2fVar.n.hasFocus()) {
                                        q2fVar.f0[3].L(18);
                                        pa9 animatedDrawable2 = q2fVar.a.getAnimatedDrawable();
                                        pa9 pa9Var22 = q2fVar.f0[3];
                                        if (animatedDrawable2 != pa9Var22) {
                                            q2fVar.a.setAnimation(pa9Var22);
                                        }
                                        q2fVar.f0[3].P(false, 0.0f);
                                        q2fVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = q2fVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                q2fVar.P = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(ki6.M0(2131745679, null), new j2f(q2fVar, (byte) 0));
                                String M022 = ki6.M0(2131745654, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M022;
                                zeVar2.X = ki6.M0(2131745635, null);
                                q2fVar.showDialog(zeVar2);
                                return;
                            default:
                                q2fVar.p0();
                                return;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(2131624319, 120, 120, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(ki6.M0(2131743380, null));
                this.d.setText(ki6.M0(2131745104, null));
                this.b.setText(ki6.M0(2131743382, null));
                this.d.setVisibility(0);
                this.a.f(2131624318, 140, 140, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(ki6.M0(2131743384, null));
                this.d.setText(ki6.M0(2131743383, null));
                if (this.b0) {
                    this.b.setText(ki6.M0(2131743386, null));
                } else {
                    boolean z2 = this.N;
                    TextView textView4 = this.b;
                    if (z2) {
                        textView4.setText(ki6.M0(2131751694, null));
                    } else {
                        textView4.setText(ki6.M0(2131743385, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624369, 160, 160, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(ki6.M0(2131746781, null));
                this.c.setText(ki6.M0(2131746781, null));
                this.d.setText(ki6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(ki6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(ki6.M0(2131748365, null));
                this.n.setContentDescription(ki6.M0(2131748365, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624375, 120, 120, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(ki6.M0(2131752082, null));
                this.d.setText(ki6.M0(2131752081, null));
                this.b.setText(ki6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(2131624374, 140, 140, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor5 = this.n;
        if (editTextBoldCursor5 != null) {
            editTextBoldCursor5.addTextChangedListener(new p2f(this, (byte) 1));
        }
        R0();
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override
    public final void finishFragment() {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle m = du2.m("afterSignup", true);
            dq6 dq6Var = new dq6();
            dq6Var.B0(m);
            presentFragment(dq6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        return arrayList;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        byte b = this.R;
        if (b != 7 && b != 9) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void l0(Runnable runnable) {
        int i = 0;
        while (true) {
            zl6 zl6Var = this.s;
            hm2[] hm2VarArr = zl6Var.f;
            if (i < hm2VarArr.length) {
                hm2 hm2Var = hm2VarArr[i];
                hm2Var.postDelayed(new i78(hm2Var, (byte) 1), i * 75);
                i++;
            } else {
                zl6Var.postDelayed(new joe(this, runnable, (byte) 18), (hm2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean n0() {
        byte b = this.R;
        if ((b == 5 || b == 4) && !nm.S1()) {
            Point point = nm.q;
            if (point.x < point.y && !nm.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o0() {
        byte b = this.R;
        if (b != 6 && b != 9 && b != 7) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            if (z) {
                P0();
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
            if (this.R == 2 && nm.Q1()) {
                this.a.setVisibility(8);
            } else if (!o0()) {
                sa9 sa9Var = this.a;
                Point point = nm.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                sa9Var.setVisibility(i);
            }
        }
        h73 h73Var = this.e0;
        if (h73Var != null) {
            if (!n0()) {
                i2 = 8;
            }
            h73Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        i2f i2fVar = this.g0;
        if (i2fVar != null) {
            nm.r(i2fVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                pa9[] pa9VarArr = this.f0;
                if (i >= pa9VarArr.length) {
                    break;
                }
                pa9VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        nm.C2(getParentActivity(), this.classGuid);
        if (n0()) {
            nm.D2(getParentActivity(), this.classGuid);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.V = true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.V = false;
        nm.a3(getParentActivity(), this.classGuid);
        if (n0()) {
            nm.b3(getParentActivity(), this.classGuid);
            nm.x1(this.fragmentView);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !n0()) {
                nm.i3(new i2f(this, (byte) 0), 200L);
            }
            zl6 zl6Var = this.s;
            if (zl6Var != null && zl6Var.getVisibility() == 0) {
                nm.i3(new i2f(this, (byte) 1), 200L);
            }
        }
    }

    public final void p0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ag1((byte) 2));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131745681, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = ki6.M0(2131743380, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        showDialog(zeVar);
    }

    public final void q0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        yv7.f(this.currentAccount).k(yv7.r0, new Object[0]);
        finishFragment();
    }

    public final void r0(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.X = p3dVar;
            if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.n0(this.X);
            if (!this.V && this.b0) {
                p3d p3dVar2 = this.X;
                if (p3dVar2.has_password) {
                    vhc vhcVar = p3dVar2.current_algo;
                    umc umcVar = p3dVar2.new_secure_algo;
                    byte[] bArr = p3dVar2.secure_random;
                    if (p3dVar2.has_recovery) {
                        str = "1";
                    } else {
                        str = null;
                    }
                    String str2 = p3dVar2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && vhcVar != null) {
                        yv7.f(this.currentAccount).k(yv7.r0, null, vhcVar, umcVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                E0();
                K0();
            }
            yv7.f(this.currentAccount).k(yv7.s0, this.X);
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.X = p3dVar;
            TwoStepVerificationActivity.n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.X);
            K0();
        }
    }

    public final void t0(TLRPC.TL_error tL_error) {
        String G;
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new k2f(this, (byte) 4), 8);
            return;
        }
        E0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            this.d.setText(ki6.M0(2131752080, null));
            cke.X(this.d, aje.j7, null);
            H0(true);
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(tL_error.text).intValue();
            if (intValue < 60) {
                G = ki6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = ki6.G(intValue / 60, "Minutes", new Object[0]);
            }
            O0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            O0(ki6.M0(2131689472, null), tL_error.text);
        }
    }

    public final void u0(byte[] bArr) {
        byte[] bArr2;
        ?? tLMethod = new TLMethod();
        vhc vhcVar = this.X.current_algo;
        if (vhcVar instanceof whc) {
            bArr2 = qwh.c(bArr, (whc) vhcVar);
        } else {
            bArr2 = null;
        }
        ata ataVar = new ata(this, bArr2, (byte) 24);
        p3d p3dVar = this.X;
        vhc vhcVar2 = p3dVar.current_algo;
        if (vhcVar2 instanceof whc) {
            y2c d = qwh.d(bArr2, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar2);
            tLMethod.password = d;
            if (d == null) {
                TLRPC.TL_error tL_error = new TLRPC.TL_error();
                tL_error.text = "ALGO_INVALID";
                ataVar.run(null, tL_error);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, ataVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "PASSWORD_HASH_INVALID";
        ataVar.run(null, tL_error2);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(String str) {
        q2f q2fVar = new q2f(this.currentAccount, 0, this.X);
        q2fVar.N = this.N;
        q2fVar.O.addAll(this.O);
        q2fVar.O.add(this);
        q2fVar.d0 = str;
        q2fVar.M = this.M;
        presentFragment(q2fVar, true);
    }

    public final void w0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        yv7 f = yv7.f(this.currentAccount);
        byte[] bArr = this.Y;
        p3d p3dVar = this.X;
        f.k(yv7.r0, bArr, p3dVar.new_algo, p3dVar.new_secure_algo, p3dVar.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        p3d p3dVar2 = this.X;
        p3dVar2.has_password = true;
        p3dVar2.has_recovery = true;
        p3dVar2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(p3dVar2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        yv7.f(this.currentAccount).k(yv7.s0, this.X);
        tc6 tc6Var = this.j0;
        if (tc6Var != null) {
            nm.h3(tc6Var);
            this.j0 = null;
        }
    }

    public final void x0() {
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ki6.M0(2131747396, null), new j2f(this, (byte) 3));
            boolean z = this.X.has_recovery;
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.X = ki6.M0(2131742160, null);
            } else {
                zeVar.X = ki6.M0(2131742159, null);
            }
            zeVar.V = ki6.M0(2131742144, null);
            Dialog showDialog = showDialog(zeVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
                return;
            }
            return;
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        p3d p3dVar = this.X;
        p3dVar.has_password = true;
        p3dVar.has_recovery = true;
        p3dVar.email_unconfirmed_pattern = "";
        q2f q2fVar = new q2f(7, p3dVar);
        q2fVar.N = this.N;
        q2fVar.L0(this.Y, this.Z, this.a0, this.c0);
        q2fVar.O.addAll(arrayList);
        q2fVar.b0 = this.b0;
        q2fVar.M = this.M;
        presentFragment(q2fVar, true);
        yv7 f = yv7.f(this.currentAccount);
        byte[] bArr = this.Y;
        p3d p3dVar2 = this.X;
        f.k(yv7.r0, bArr, p3dVar2.new_algo, p3dVar2.new_secure_algo, p3dVar2.secure_random, this.U, this.T, null, this.S);
        yv7.f(this.currentAccount).k(yv7.s0, this.X);
    }

    public final void y0(TLRPC.TL_error tL_error) {
        E0();
        if (tL_error == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            p3d p3dVar = this.X;
            p3dVar.has_recovery = false;
            p3dVar.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(p3dVar, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            yv7.f(this.currentAccount).k(yv7.t0, new Object[0]);
            tc6 tc6Var = this.j0;
            if (tc6Var != null) {
                nm.h3(tc6Var);
                this.j0 = null;
            }
        }
    }

    public final void z0(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.X = p3dVar;
            TwoStepVerificationActivity.n0(p3dVar);
            M0(z);
            yv7.f(this.currentAccount).k(yv7.s0, this.X);
        }
    }

    public void J0() {
    }

    public q2f(int i, p3d p3dVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new i2f(this, (byte) 2);
        this.i0 = new i2f(this, (byte) 3);
        this.R = i;
        this.X = p3dVar;
        if (p3dVar == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new k2f(this, (byte) 0), 10);
            return;
        }
        this.W = !TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern);
    }
}
