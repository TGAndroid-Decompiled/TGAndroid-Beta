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
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public class nef extends e {
    public soa H;
    public ValueAnimator I;
    public boolean J;
    public e7 K;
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
    public led X;
    public byte[] Y;
    public long Z;
    public d79 a;
    public byte[] a0;
    public TextView b;
    public boolean b0;
    public TextView c;
    public boolean c0;
    public ysa d;
    public String d0;
    public TextView e;
    public s53 e0;
    public TextView f;
    public a79[] f0;
    public fef g0;
    public TextView h;
    public final Runnable h0;
    public final Runnable i0;
    public j96 j0;
    public EditTextBoldCursor n;
    public FrameLayout r;
    public cj6 s;
    public l2a w;
    public t1 x;
    public iga y;

    public nef(int i, int i2, led ledVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new fef(this, (byte) 2);
        this.i0 = new fef(this, (byte) 3);
        this.currentAccount = i;
        this.R = i2;
        this.X = ledVar;
        this.W = !TextUtils.isEmpty(ledVar.email_unconfirmed_pattern);
        if (this.X == null) {
            if (i2 == 6 || i2 == 8) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new hef(this, (byte) 0), 10);
            }
        }
    }

    public static ut5 i0(nef nefVar) {
        return nefVar.mSystemInsets;
    }

    public static ut5 j0(nef nefVar) {
        return nefVar.mSystemInsets;
    }

    public static TextView l0(Context context) {
        int i;
        TextView k = dd8.k(context, 1, 16.0f);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        k.setGravity(i | 16);
        k.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        k.setSingleLine(true);
        k.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(k, ave.k6, null);
        k.setBackground(ave.L0(false));
        return k;
    }

    public final void A0(jxb jxbVar, boolean z, TLObject tLObject, byte[] bArr, String str, med medVar) {
        byte[] bArr2;
        String G;
        byte[] bArr3;
        led ledVar;
        if (jxbVar != null && "SRP_ID_INVALID".equals(jxbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new x91(this, z, (byte) 11), 8);
            return;
        }
        D0();
        int i = ws7.r0;
        ArrayList arrayList = this.O;
        if (jxbVar == null) {
            if (loa.d(flb.boolTrue, tLObject) || (tLObject instanceof egd)) {
                getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                int i2 = ws7.s0;
                if (z) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((e) arrayList.get(i3)).removeSelfFromStack();
                    }
                    ws7.f(this.currentAccount).k(ws7.t0, new Object[0]);
                    ws7.f(this.currentAccount).k(i2, new Object[0]);
                    finishFragment();
                } else if (getParentActivity() != null) {
                    if (this.X.has_password) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.j(rf6.M0(2131747363, null), new zs9(this, bArr, (byte) 23));
                        bf bfVar = alertDialog$Builder.a;
                        if (str == null && (ledVar = this.X) != null && ledVar.has_password) {
                            bfVar.X = rf6.M0(2131742122, null);
                        } else {
                            bfVar.X = rf6.M0(2131742113, null);
                        }
                        bfVar.V = rf6.M0(2131742107, null);
                        Dialog showDialog = showDialog(bfVar);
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
                    led ledVar2 = this.X;
                    ledVar2.has_password = true;
                    if (!ledVar2.has_recovery) {
                        ledVar2.has_recovery = !TextUtils.isEmpty(ledVar2.email_unconfirmed_pattern);
                    }
                    if (this.b0) {
                        ws7.f(this.currentAccount).k(i, new Object[0]);
                    }
                    nef nefVar = new nef(7, this.X);
                    nefVar.N = this.N;
                    if (bArr != null) {
                        bArr3 = bArr;
                    } else {
                        bArr3 = this.Y;
                    }
                    nefVar.L0(bArr3, this.Z, this.a0, this.c0);
                    nefVar.b0 = this.b0;
                    nefVar.M = this.M;
                    presentFragment(nefVar, true);
                    ws7.f(this.currentAccount).k(i2, this.X);
                }
            }
        } else if (!"EMAIL_UNCONFIRMED".equals(jxbVar.text) && !jxbVar.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if ("EMAIL_INVALID".equals(jxbVar.text)) {
                O0(rf6.M0(2131689472, null), rf6.M0(2131746977, null));
            } else if ("EMAIL_NOT_ALLOWED".equals(jxbVar.text)) {
                O0(rf6.M0(2131689472, null), rf6.M0(2131751123, null));
            } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                int intValue = Utilities.A(jxbVar.text).intValue();
                if (intValue < 60) {
                    G = rf6.G(intValue, "Seconds", new Object[0]);
                } else {
                    G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                }
                O0(rf6.M0(2131689472, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
            } else {
                O0(rf6.M0(2131689472, null), jxbVar.text);
            }
        } else {
            ws7.f(this.currentAccount).k(i, new Object[0]);
            int size3 = arrayList.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((e) arrayList.get(i5)).removeSelfFromStack();
            }
            ws7 f = ws7.f(this.currentAccount);
            umc umcVar = medVar.new_algo;
            led ledVar3 = this.X;
            vtc vtcVar = ledVar3.new_secure_algo;
            byte[] bArr4 = ledVar3.secure_random;
            String str2 = this.U;
            f.k(i, bArr, umcVar, vtcVar, bArr4, str2, this.T, str2, this.S);
            led ledVar4 = this.X;
            ledVar4.email_unconfirmed_pattern = this.U;
            nef nefVar2 = new nef(5, ledVar4);
            nefVar2.N = this.N;
            if (bArr != null) {
                bArr2 = bArr;
            } else {
                bArr2 = this.Y;
            }
            nefVar2.L0(bArr2, this.Z, this.a0, this.c0);
            nefVar2.b0 = this.b0;
            nefVar2.M = this.M;
            presentFragment(nefVar2, true);
        }
    }

    public final void B0(TLMethod tLMethod, boolean z, String str, med medVar) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        t0c t0cVar;
        if (tLMethod instanceof fzd) {
            fzd fzdVar = (fzd) tLMethod;
            if (fzdVar.password == null) {
                led ledVar = this.X;
                umc umcVar = ledVar.current_algo;
                if (umcVar instanceof vmc) {
                    t0cVar = k8i.d(this.Y, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
                } else {
                    t0cVar = null;
                }
                fzdVar.password = t0cVar;
            }
        }
        if (!z && str != null) {
            byte[] k1 = pm.k1(str);
            umc umcVar2 = this.X.new_algo;
            if (umcVar2 instanceof vmc) {
                bArr2 = k1;
                bArr = k8i.c(k1, (vmc) umcVar2);
            } else {
                bArr2 = k1;
                bArr = null;
            }
        } else {
            bArr = null;
            bArr2 = null;
        }
        RequestDelegate pg2Var = new pg2(this, z, bArr, str, medVar, (byte) 6);
        if (!z) {
            if (str != null && (bArr3 = this.a0) != null && bArr3.length == 32) {
                vtc vtcVar = this.X.new_secure_algo;
                if (vtcVar instanceof wtc) {
                    wtc wtcVar = (wtc) vtcVar;
                    byte[] m = Utilities.m(bArr2, wtcVar.salt);
                    byte[] bArr4 = new byte[32];
                    System.arraycopy(m, 0, bArr4, 0, 32);
                    byte[] bArr5 = new byte[16];
                    System.arraycopy(m, 32, bArr5, 0, 16);
                    byte[] bArr6 = new byte[32];
                    System.arraycopy(this.a0, 0, bArr6, 0, 32);
                    Utilities.b(bArr6, bArr4, bArr5, 0, 32, 0, 1);
                    ?? tLObject = new TLObject();
                    medVar.new_secure_settings = tLObject;
                    tLObject.secure_algo = wtcVar;
                    tLObject.secure_secret = bArr6;
                    tLObject.secure_secret_id = this.Z;
                    medVar.flags |= 4;
                }
            }
            umc umcVar3 = this.X.new_algo;
            if (umcVar3 instanceof vmc) {
                if (str != null) {
                    byte[] b = k8i.b(bArr2, (vmc) umcVar3);
                    medVar.new_password_hash = b;
                    if (b == null) {
                        ?? tLObject2 = new TLObject();
                        tLObject2.text = "ALGO_INVALID";
                        pg2Var.run(null, tLObject2);
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, pg2Var, 10);
                return;
            }
            ?? tLObject3 = new TLObject();
            tLObject3.text = "PASSWORD_HASH_INVALID";
            pg2Var.run(null, tLObject3);
            return;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, pg2Var, 10);
    }

    public final void C0(ValueAnimator valueAnimator) {
        this.simpleActionBar.setTitlesAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void D0() {
        soa soaVar = this.H;
        if (soaVar != null) {
            soaVar.b(false);
        }
    }

    public final void E0() {
        soa soaVar;
        if (getParentActivity() != null && !getParentActivity().isFinishing() && (soaVar = this.H) != null) {
            soaVar.b(true);
        }
    }

    public final void F0() {
        vk2[] vk2VarArr;
        for (vk2 vk2Var : this.s.f) {
            vk2Var.setText("");
            vk2Var.B(1.0f);
        }
        this.s.f[0].requestFocus();
        pm.F3(8.0f, this.s, new fef(this, (byte) 6));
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
        pm.F3(5.0f, this.r, null);
    }

    public final void I0() {
        led ledVar = this.X;
        if (!ledVar.has_recovery) {
            nef nefVar = new nef(this.currentAccount, 3, ledVar);
            nefVar.N = this.N;
            nefVar.L0(this.Y, this.Z, this.a0, this.c0);
            nefVar.S = this.S;
            nefVar.T = this.T;
            ArrayList arrayList = this.O;
            ArrayList arrayList2 = nefVar.O;
            arrayList2.addAll(arrayList);
            arrayList2.add(this);
            nefVar.b0 = this.b0;
            nefVar.M = this.M;
            presentFragment(nefVar);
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
                        pm.F3(5.0f, this.r, null);
                        try {
                            this.r.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        try {
                            Toast.makeText(getParentActivity(), rf6.M0(2131746978, null), 0).show();
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    } else {
                        int i2 = this.currentAccount;
                        if (this.R == 0) {
                            i = 1;
                        }
                        nef nefVar = new nef(i2, i, this.X);
                        nefVar.N = this.N;
                        nefVar.S = this.n.getText().toString();
                        nefVar.L0(this.Y, this.Z, this.a0, this.c0);
                        nefVar.d0 = this.d0;
                        nefVar.O.addAll(this.O);
                        nefVar.O.add(this);
                        nefVar.b0 = this.b0;
                        nefVar.M = this.M;
                        presentFragment(nefVar);
                        return;
                    }
                case 2:
                    String obj = this.n.getText().toString();
                    this.T = obj;
                    if (obj.equalsIgnoreCase(this.S)) {
                        try {
                            Toast.makeText(getParentActivity(), rf6.M0(2131746980, null), 0).show();
                        } catch (Exception e2) {
                            qe4.g(e2, true);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new boa(this, code, (byte) 24), 10);
                    return;
                case 5:
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.code = this.s.getCode();
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new hef(this, (byte) 2), 10);
                    E0();
                    return;
                case 6:
                    led ledVar = this.X;
                    if (ledVar == null) {
                        E0();
                        this.Q = true;
                        return;
                    }
                    nef nefVar2 = new nef(this.currentAccount, 0, ledVar);
                    nefVar2.N = this.N;
                    nefVar2.b0 = this.b0;
                    nefVar2.M = this.M;
                    presentFragment(nefVar2, true);
                    return;
                case 7:
                    if (this.b0) {
                        finishFragment();
                        return;
                    } else if (this.N) {
                        Bundle m = os2.m("afterSignup", true);
                        hn6 hn6Var = new hn6();
                        hn6Var.A0(m);
                        presentFragment(hn6Var, true);
                        return;
                    } else {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        twoStepVerificationActivity.I0(this.X, this.Y, this.Z, this.a0);
                        twoStepVerificationActivity.b0 = this.M;
                        presentFragment(twoStepVerificationActivity, true);
                        j96 j96Var = this.j0;
                        if (j96Var != null) {
                            pm.h3(j96Var);
                            this.j0 = null;
                            return;
                        }
                        return;
                    }
                case 8:
                    if (this.X == null) {
                        E0();
                        this.Q = true;
                        return;
                    }
                    String obj3 = this.n.getText().toString();
                    if (obj3.length() == 0) {
                        H0(false);
                        return;
                    }
                    byte[] k1 = pm.k1(obj3);
                    E0();
                    Utilities.e.b(new ief(this, k1, (byte) 0));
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
        led ledVar;
        Object obj;
        if (z && this.W && this.X.has_password) {
            E0();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new hef(this, (byte) 3));
            return;
        }
        String str = this.S;
        ?? tLObject = new TLObject();
        String str2 = "";
        if (z) {
            zhf.h(this.currentAccount).t();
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
            if (str3 == null && (ledVar = this.X) != null) {
                str3 = ledVar.hint;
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
        E0();
        Utilities.e.b(new sd7(this, obj2, z, str, (Object) tLObject, (byte) 24));
    }

    public final void N0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nef.N0(boolean):void");
    }

    public final void O0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final void P0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131742257, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.G(this.M, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(rf6.M0(2131743346, null), null);
        alertDialog$Builder.g(rf6.M0(2131750512, null), new gef(this, (byte) 4));
        bwe.X((TextView) alertDialog$Builder.o().d(-2), ave.k7, null);
    }

    public final void Q0() {
        boolean z;
        if (this.c != null && this.simpleActionBar != null) {
            if (this.w.getScrollY() > this.c.getBottom() - pm.M(8.0f)) {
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
                ofFloat.addUpdateListener(new fbb(this, (byte) 19));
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
        iga igaVar = this.y;
        if (!z) {
            i = 8;
        }
        igaVar.setVisibility(i);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        char c;
        vk2[] vk2VarArr;
        int i2;
        String str;
        int i3;
        boolean z;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 3));
        byte b = this.R;
        if (b == 5) {
            this.simpleActionBar.E().a(0, 2131231253).g(1, rf6.M0(2131754943, null));
        }
        if (!n0()) {
            soa D = this.simpleActionBar.D(2, rf6.M0(2131747786, null), null, null);
            this.H = D;
            if (b != 5 && b != 4) {
                if (b != 2) {
                    D.a(false, false);
                }
            } else {
                D.c(false, false);
            }
        }
        TextView l0 = l0(context);
        this.h = l0;
        l0.setVisibility(8);
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final nef b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                nef nefVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = nefVar.R;
                        if (b3 == 0) {
                            nefVar.E0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = nefVar.d0;
                            nefVar.getConnectionsManager().sendRequest(tLMethod, new hef(nefVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                            String M0 = rf6.M0(2131742124, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.X = M0;
                            bfVar.V = rf6.M0(2131742125, null);
                            alertDialog$Builder.j(rf6.M0(2131742126, null), new gef(nefVar, (byte) 1));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            nefVar.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            nefVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (nefVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = nefVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = nefVar.M;
                            nefVar.presentFragment(twoStepVerificationActivity, true);
                            j96 j96Var = nefVar.j0;
                            if (j96Var != null) {
                                pm.h3(j96Var);
                                nefVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nefVar.K0();
                        return;
                    case 3:
                        byte b4 = nefVar.R;
                        nefVar.P = true;
                        TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = nefVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            bwe.s(nefVar.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                nefVar.f0[3].L(-1);
                                a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                                a79 a79Var = nefVar.f0[3];
                                if (animatedDrawable != a79Var) {
                                    nefVar.a.setAnimation(a79Var);
                                    nefVar.f0[3].J(18, false, false);
                                }
                                nefVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            bwe.s(nefVar.K, ave.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                nefVar.f0[3].L(18);
                                a79 animatedDrawable2 = nefVar.a.getAnimatedDrawable();
                                a79 a79Var2 = nefVar.f0[3];
                                if (animatedDrawable2 != a79Var2) {
                                    nefVar.a.setAnimation(a79Var2);
                                }
                                nefVar.f0[3].P(false, 0.0f);
                                nefVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = nefVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        nefVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nefVar.getParentActivity());
                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(rf6.M0(2131745646, null), new gef(nefVar, (byte) 0));
                        String M02 = rf6.M0(2131745621, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = rf6.M0(2131745602, null);
                        nefVar.showDialog(bfVar2);
                        return;
                    default:
                        nefVar.o0();
                        return;
                }
            }
        });
        ?? imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.a.setTag(-33024);
        if (b == 2 && pm.Q1()) {
            this.a.setVisibility(8);
        } else if (!n0()) {
            d79 d79Var = this.a;
            Point point = pm.q;
            if (point.x > point.y) {
                i = 8;
            } else {
                i = 0;
            }
            d79Var.setVisibility(i);
        }
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTag(-33024);
        TextView textView2 = this.c;
        int i4 = ave.A6;
        bwe.X(textView2, i4, null);
        this.c.setGravity(1);
        this.c.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        ysa ysaVar = new ysa(context);
        this.d = ysaVar;
        ysaVar.setTag(-33024);
        bwe.X(this.d, ave.x6, null);
        this.d.setGravity(1);
        this.d.setLineSpacing(pm.M(2.0f), 1.0f);
        this.d.setTextSize(1, 15.0f);
        this.d.setVisibility(8);
        this.d.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        TextView l02 = l0(context);
        this.e = l02;
        l02.setVisibility(8);
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final nef b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                nef nefVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = nefVar.R;
                        if (b3 == 0) {
                            nefVar.E0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = nefVar.d0;
                            nefVar.getConnectionsManager().sendRequest(tLMethod, new hef(nefVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                            String M0 = rf6.M0(2131742124, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.X = M0;
                            bfVar.V = rf6.M0(2131742125, null);
                            alertDialog$Builder.j(rf6.M0(2131742126, null), new gef(nefVar, (byte) 1));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            nefVar.showDialog(bfVar);
                            TextView textView3 = (TextView) bfVar.d(-1);
                            if (textView3 != null) {
                                bwe.X(textView3, ave.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            nefVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (nefVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = nefVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = nefVar.M;
                            nefVar.presentFragment(twoStepVerificationActivity, true);
                            j96 j96Var = nefVar.j0;
                            if (j96Var != null) {
                                pm.h3(j96Var);
                                nefVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nefVar.K0();
                        return;
                    case 3:
                        byte b4 = nefVar.R;
                        nefVar.P = true;
                        TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = nefVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            bwe.s(nefVar.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                nefVar.f0[3].L(-1);
                                a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                                a79 a79Var = nefVar.f0[3];
                                if (animatedDrawable != a79Var) {
                                    nefVar.a.setAnimation(a79Var);
                                    nefVar.f0[3].J(18, false, false);
                                }
                                nefVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            bwe.s(nefVar.K, ave.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                nefVar.f0[3].L(18);
                                a79 animatedDrawable2 = nefVar.a.getAnimatedDrawable();
                                a79 a79Var2 = nefVar.f0[3];
                                if (animatedDrawable2 != a79Var2) {
                                    nefVar.a.setAnimation(a79Var2);
                                }
                                nefVar.f0[3].P(false, 0.0f);
                                nefVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = nefVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        nefVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nefVar.getParentActivity());
                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(rf6.M0(2131745646, null), new gef(nefVar, (byte) 0));
                        String M02 = rf6.M0(2131745621, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = rf6.M0(2131745602, null);
                        nefVar.showDialog(bfVar2);
                        return;
                    default:
                        nefVar.o0();
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        this.b.setGravity(17);
        bwe.X(this.b, ave.Bi, null);
        this.b.setTextSize(1, 15.0f);
        this.b.setTypeface(pm.o());
        this.b.setBackground(sue.f(ave.xi, 25.0f));
        this.b.setOnClickListener(new View.OnClickListener(this) {
            public final nef b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                nef nefVar = this.b;
                switch (b2) {
                    case 0:
                        byte b3 = nefVar.R;
                        if (b3 == 0) {
                            nefVar.E0();
                            ?? tLMethod = new TLMethod();
                            tLMethod.code = nefVar.d0;
                            nefVar.getConnectionsManager().sendRequest(tLMethod, new hef(nefVar, (byte) 1));
                            return;
                        } else if (b3 == 3) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                            String M0 = rf6.M0(2131742124, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.X = M0;
                            bfVar.V = rf6.M0(2131742125, null);
                            alertDialog$Builder.j(rf6.M0(2131742126, null), new gef(nefVar, (byte) 1));
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            nefVar.showDialog(bfVar);
                            TextView textView32 = (TextView) bfVar.d(-1);
                            if (textView32 != null) {
                                bwe.X(textView32, ave.k7, null);
                                return;
                            }
                            return;
                        } else if (b3 == 2) {
                            nefVar.I0();
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        if (nefVar.R == 8) {
                            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                            twoStepVerificationActivity.a0 = true;
                            twoStepVerificationActivity.H = nefVar.X;
                            twoStepVerificationActivity.I = false;
                            twoStepVerificationActivity.b0 = nefVar.M;
                            nefVar.presentFragment(twoStepVerificationActivity, true);
                            j96 j96Var = nefVar.j0;
                            if (j96Var != null) {
                                pm.h3(j96Var);
                                nefVar.j0 = null;
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        nefVar.K0();
                        return;
                    case 3:
                        byte b4 = nefVar.R;
                        nefVar.P = true;
                        TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                        EditTextBoldCursor editTextBoldCursor = nefVar.n;
                        if (transformationMethod == null) {
                            editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
                            bwe.s(nefVar.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                nefVar.f0[3].L(-1);
                                a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                                a79 a79Var = nefVar.f0[3];
                                if (animatedDrawable != a79Var) {
                                    nefVar.a.setAnimation(a79Var);
                                    nefVar.f0[3].J(18, false, false);
                                }
                                nefVar.a.d();
                            }
                        } else {
                            editTextBoldCursor.setTransformationMethod(null);
                            bwe.s(nefVar.K, ave.Je, null, PorterDuff.Mode.MULTIPLY);
                            if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                nefVar.f0[3].L(18);
                                a79 animatedDrawable2 = nefVar.a.getAnimatedDrawable();
                                a79 a79Var2 = nefVar.f0[3];
                                if (animatedDrawable2 != a79Var2) {
                                    nefVar.a.setAnimation(a79Var2);
                                }
                                nefVar.f0[3].P(false, 0.0f);
                                nefVar.a.d();
                            }
                        }
                        EditTextBoldCursor editTextBoldCursor2 = nefVar.n;
                        editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                        nefVar.P = false;
                        return;
                    case 4:
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nefVar.getParentActivity());
                        alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder2.j(rf6.M0(2131745646, null), new gef(nefVar, (byte) 0));
                        String M02 = rf6.M0(2131745621, null);
                        bf bfVar2 = alertDialog$Builder2.a;
                        bfVar2.V = M02;
                        bfVar2.X = rf6.M0(2131745602, null);
                        nefVar.showDialog(bfVar2);
                        return;
                    default:
                        nefVar.o0();
                        return;
                }
            }
        });
        if (b != 6 && b != 7 && b != 9) {
            c = 2;
            this.c.setTypeface(pm.o());
            this.c.setTextSize(1, 20.0f);
        } else {
            c = 2;
            this.c.setTypeface(pm.o());
            this.c.setTextSize(1, 24.0f);
        }
        t1 t1Var = new t1(context, (byte) 12);
        this.x = t1Var;
        t1Var.setOrientation(1);
        l2a l2aVar = new l2a(context, this.x, this.resourceProvider, false);
        this.w = l2aVar;
        l2aVar.setFillViewport(true);
        this.w.setDrawBackground(true);
        this.w.setVerticalScrollBarEnabled(false);
        this.w.setOverScrollMode(0);
        this.w.addView(this.x, new FrameLayout.LayoutParams(-1, -2));
        if (n0()) {
            this.x.setGravity(17);
            this.x.addView(this.a, g2i.r(-2, -2, 1));
            this.x.addView(this.c, g2i.t(-1, -2, 1, 0, 16, 0, 0));
            this.x.addView(this.d, g2i.t(-1, -2, 1, 0, 12, 0, 0));
            this.x.addView(new Space(context), g2i.o(-1, 82));
            kna knaVar = new kna((byte) 12, context, this);
            knaVar.addView(this.w, g2i.c(-1.0f, -1));
            knaVar.addView(this.b, g2i.d(-1, 50.0f, 80, 16.0f, 0.0f, 16.0f, 16.0f));
            this.fragmentView = knaVar;
        } else {
            ca1 ca1Var = new ca1((byte) 10, context, this);
            ca1Var.addView(this.w);
            this.w.P.add(new fef(this, (byte) 7));
            this.x.addView(this.a, g2i.t(-2, -2, 49, 0, 8, 0, 0));
            this.x.addView(this.c, g2i.t(-1, -2, 49, 0, 12, 0, 0));
            this.x.addView(this.d, g2i.t(-1, -2, 49, 0, 8, 0, 0));
            this.x.addView(new Space(context), g2i.o(-1, 20));
            this.r = new FrameLayout(context);
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.n = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 17.0f);
            this.n.setPadding(0, 0, 0, 0);
            bwe.v(this.n, ave.f6, null);
            bwe.X(this.n, i4, null);
            bwe.D(this.n, ave.B6, null);
            this.n.setBackground(null);
            this.n.setMaxLines(1);
            this.n.setLines(1);
            this.n.setGravity(19);
            this.n.setCursorSize(pm.M(20.0f));
            this.n.setSingleLine(true);
            this.n.setCursorWidth(1.5f);
            this.n.setOnEditorActionListener(new lef(this, (byte) 0));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.addView(this.n, g2i.q(0, -2, 1.0f, 16, 21, 15, 0, 15));
            e7 e7Var = new e7((byte) 5, context, this);
            this.K = e7Var;
            e7Var.setImageResource(2131232239);
            this.K.setScaleType(scaleType);
            this.K.setContentDescription(rf6.M0(2131743345, null));
            e7 e7Var2 = this.K;
            int i5 = ave.c6;
            bwe.R(e7Var2, ave.d0(ave.v0(null, i5, false), 1, -1), null, bwe.M(i5), null);
            bwe.s(this.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
            pm.Y3(this.K, false, 0.1f, true, false);
            this.K.setOnClickListener(new View.OnClickListener(this) {
                public final nef b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b2 = r2;
                    nef nefVar = this.b;
                    switch (b2) {
                        case 0:
                            byte b3 = nefVar.R;
                            if (b3 == 0) {
                                nefVar.E0();
                                ?? tLMethod = new TLMethod();
                                tLMethod.code = nefVar.d0;
                                nefVar.getConnectionsManager().sendRequest(tLMethod, new hef(nefVar, (byte) 1));
                                return;
                            } else if (b3 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                                String M0 = rf6.M0(2131742124, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = M0;
                                bfVar.V = rf6.M0(2131742125, null);
                                alertDialog$Builder.j(rf6.M0(2131742126, null), new gef(nefVar, (byte) 1));
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                nefVar.showDialog(bfVar);
                                TextView textView32 = (TextView) bfVar.d(-1);
                                if (textView32 != null) {
                                    bwe.X(textView32, ave.k7, null);
                                    return;
                                }
                                return;
                            } else if (b3 == 2) {
                                nefVar.I0();
                                return;
                            } else {
                                return;
                            }
                        case 1:
                            if (nefVar.R == 8) {
                                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                twoStepVerificationActivity.a0 = true;
                                twoStepVerificationActivity.H = nefVar.X;
                                twoStepVerificationActivity.I = false;
                                twoStepVerificationActivity.b0 = nefVar.M;
                                nefVar.presentFragment(twoStepVerificationActivity, true);
                                j96 j96Var = nefVar.j0;
                                if (j96Var != null) {
                                    pm.h3(j96Var);
                                    nefVar.j0 = null;
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            nefVar.K0();
                            return;
                        case 3:
                            byte b4 = nefVar.R;
                            nefVar.P = true;
                            TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                            EditTextBoldCursor editTextBoldCursor2 = nefVar.n;
                            if (transformationMethod == null) {
                                editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                bwe.s(nefVar.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                    nefVar.f0[3].L(-1);
                                    a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                                    a79 a79Var = nefVar.f0[3];
                                    if (animatedDrawable != a79Var) {
                                        nefVar.a.setAnimation(a79Var);
                                        nefVar.f0[3].J(18, false, false);
                                    }
                                    nefVar.a.d();
                                }
                            } else {
                                editTextBoldCursor2.setTransformationMethod(null);
                                bwe.s(nefVar.K, ave.Je, null, PorterDuff.Mode.MULTIPLY);
                                if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                    nefVar.f0[3].L(18);
                                    a79 animatedDrawable2 = nefVar.a.getAnimatedDrawable();
                                    a79 a79Var2 = nefVar.f0[3];
                                    if (animatedDrawable2 != a79Var2) {
                                        nefVar.a.setAnimation(a79Var2);
                                    }
                                    nefVar.f0[3].P(false, 0.0f);
                                    nefVar.a.d();
                                }
                            }
                            EditTextBoldCursor editTextBoldCursor22 = nefVar.n;
                            editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                            nefVar.P = false;
                            return;
                        case 4:
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nefVar.getParentActivity());
                            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder2.j(rf6.M0(2131745646, null), new gef(nefVar, (byte) 0));
                            String M02 = rf6.M0(2131745621, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = rf6.M0(2131745602, null);
                            nefVar.showDialog(bfVar2);
                            return;
                        default:
                            nefVar.o0();
                            return;
                    }
                }
            });
            linearLayout.addView(this.K, g2i.t(36, 36, 16, 6, 0, 12, 0));
            this.n.addTextChangedListener(new mef(this, (byte) 0));
            this.r.addView(linearLayout, g2i.e(-1, -2, 16));
            this.x.addView(this.r, g2i.o(-1, -2));
            s53 s53Var = new s53(context);
            this.e0 = s53Var;
            s53Var.setVisibility(8);
            ca1Var.addView(this.e0);
            cj6 cj6Var = new cj6((byte) 3, context, this);
            this.s = cj6Var;
            cj6Var.setTag(-33024);
            this.s.b(6, 1);
            for (vk2 vk2Var : this.s.f) {
                vk2Var.setShowSoftInputOnFocusCompat(!m0());
                vk2Var.addTextChangedListener(new s92(this));
                vk2Var.setOnFocusChangeListener(new au0(this, (byte) 20));
            }
            this.s.setVisibility(8);
            this.x.addView(this.s, g2i.t(-2, -2, 1, 0, 4, 0, 8));
            iga igaVar = new iga(context, (dd8) null);
            this.y = igaVar;
            this.x.addView(igaVar, g2i.o(-1, -2));
            this.x.addView(this.e, g2i.o(-1, 50));
            if (b == 4) {
                TextView l03 = l0(context);
                this.f = l03;
                l03.setText(rf6.M0(2131745604, null));
                this.x.addView(this.f, g2i.o(-1, 50));
                this.f.setOnClickListener(new View.OnClickListener(this) {
                    public final nef b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        nef nefVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = nefVar.R;
                                if (b3 == 0) {
                                    nefVar.E0();
                                    ?? tLMethod = new TLMethod();
                                    tLMethod.code = nefVar.d0;
                                    nefVar.getConnectionsManager().sendRequest(tLMethod, new hef(nefVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                                    String M0 = rf6.M0(2131742124, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = M0;
                                    bfVar.V = rf6.M0(2131742125, null);
                                    alertDialog$Builder.j(rf6.M0(2131742126, null), new gef(nefVar, (byte) 1));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    nefVar.showDialog(bfVar);
                                    TextView textView32 = (TextView) bfVar.d(-1);
                                    if (textView32 != null) {
                                        bwe.X(textView32, ave.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    nefVar.I0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (nefVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = nefVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = nefVar.M;
                                    nefVar.presentFragment(twoStepVerificationActivity, true);
                                    j96 j96Var = nefVar.j0;
                                    if (j96Var != null) {
                                        pm.h3(j96Var);
                                        nefVar.j0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                nefVar.K0();
                                return;
                            case 3:
                                byte b4 = nefVar.R;
                                nefVar.P = true;
                                TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor2 = nefVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    bwe.s(nefVar.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                        nefVar.f0[3].L(-1);
                                        a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                                        a79 a79Var = nefVar.f0[3];
                                        if (animatedDrawable != a79Var) {
                                            nefVar.a.setAnimation(a79Var);
                                            nefVar.f0[3].J(18, false, false);
                                        }
                                        nefVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor2.setTransformationMethod(null);
                                    bwe.s(nefVar.K, ave.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                        nefVar.f0[3].L(18);
                                        a79 animatedDrawable2 = nefVar.a.getAnimatedDrawable();
                                        a79 a79Var2 = nefVar.f0[3];
                                        if (animatedDrawable2 != a79Var2) {
                                            nefVar.a.setAnimation(a79Var2);
                                        }
                                        nefVar.f0[3].P(false, 0.0f);
                                        nefVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor22 = nefVar.n;
                                editTextBoldCursor22.setSelection(editTextBoldCursor22.length());
                                nefVar.P = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nefVar.getParentActivity());
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(rf6.M0(2131745646, null), new gef(nefVar, (byte) 0));
                                String M02 = rf6.M0(2131745621, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                bfVar2.X = rf6.M0(2131745602, null);
                                nefVar.showDialog(bfVar2);
                                return;
                            default:
                                nefVar.o0();
                                return;
                        }
                    }
                });
            }
            this.x.addView(this.h, g2i.o(-1, 50));
            this.fragmentView = ca1Var;
        }
        bwe.h(ave.U6, null, this.fragmentView);
        String str2 = "";
        switch (b) {
            case 0:
            case 1:
                int i6 = 2131745944;
                if (this.X.has_password) {
                    this.simpleActionBar.setTitle(rf6.M0(2131746742, null));
                    this.c.setText(rf6.M0(2131746742, null));
                } else {
                    if (b == 0) {
                        i2 = 2131751628;
                    } else {
                        i2 = 2131745944;
                    }
                    String M0 = rf6.M0(i2, null);
                    this.simpleActionBar.setTitle(M0);
                    this.c.setText(M0);
                }
                if (!TextUtils.isEmpty(this.d0)) {
                    this.h.setVisibility(0);
                    str = null;
                    this.h.setText(rf6.M0(2131742126, null));
                } else {
                    str = null;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.n;
                if (b == 0) {
                    i3 = 2131751039;
                } else {
                    i3 = 2131745944;
                }
                editTextBoldCursor2.setHint(rf6.M0(i3, str));
                EditTextBoldCursor editTextBoldCursor3 = this.n;
                if (b == 0) {
                    i6 = 2131751039;
                }
                editTextBoldCursor3.setContentDescription(rf6.M0(i6, str));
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
                pm.Y3(this.K, false, 0.1f, true, false);
                a79[] a79VarArr = new a79[7];
                this.f0 = a79VarArr;
                a79VarArr[0] = new a79(2131624322, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[1] = new a79(2131624323, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[c] = new a79(2131624315, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[3] = new a79(2131624324, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[4] = new a79(2131624321, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[5] = new a79(2131624320, pm.M(120.0f), pm.M(120.0f), true, null);
                this.f0[6] = new a79(2131624325, pm.M(120.0f), pm.M(120.0f), true, null);
                a79 a79Var = this.f0[6];
                a79Var.h = true;
                a79Var.L(19);
                this.f0[c].O(97, this.i0);
                N0(true);
                if (b == 1) {
                    fef fefVar = this.g0;
                    if (fefVar != null) {
                        pm.r(fefVar);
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
                this.simpleActionBar.setTitle(rf6.M0(2131746976, null));
                this.h.setVisibility(0);
                this.h.setText(rf6.M0(2131742126, null));
                this.c.setText(rf6.M0(2131746976, null));
                this.d.setText(rf6.M0(2131746975, null));
                this.d.setVisibility(0);
                this.n.setHint(rf6.M0(2131746974, null));
                this.n.setContentDescription(rf6.M0(2131746974, null));
                this.n.setImeOptions(268435461);
                this.a.f(2131624317, 120, 120, null);
                this.a.d();
                break;
            case 3:
                this.simpleActionBar.setTitle(rf6.M0(2131745875, null));
                if (!this.c0) {
                    this.h.setText(rf6.M0(2131742126, null));
                }
                this.c.setText(rf6.M0(2131745875, null));
                this.d.setText(rf6.M0(2131745876, null));
                this.d.setVisibility(0);
                this.n.setHint(rf6.M0(2131746908, null));
                this.n.setContentDescription(rf6.M0(2131746908, null));
                this.n.setImeOptions(268435461);
                this.n.setInputType(33);
                this.a.f(2131624316, 120, 120, null);
                this.a.d();
                break;
            case 4:
                this.simpleActionBar.setTitle(rf6.M0(2131746969, null));
                this.c.setText(rf6.M0(2131746969, null));
                this.e0.setVisibility(0);
                this.r.setVisibility(8);
                String str3 = this.X.email_unconfirmed_pattern;
                if (str3 != null) {
                    str2 = str3;
                }
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str2);
                int indexOf = str2.indexOf(42);
                int lastIndexOf = str2.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj2 = new Object();
                    obj2.a |= 256;
                    obj2.b = indexOf;
                    int i8 = lastIndexOf + 1;
                    obj2.c = i8;
                    valueOf.setSpan(new rte(obj2, 0), indexOf, i8, 0);
                }
                this.d.setText(pm.n0(rf6.M0(2131745608, null), valueOf));
                this.d.setVisibility(0);
                this.s.setVisibility(0);
                this.a.f(2131624319, 120, 120, null);
                this.a.d();
                break;
            case 5:
                this.simpleActionBar.setTitle(rf6.M0(2131743032, null));
                this.c.setText(rf6.M0(2131743032, null));
                this.r.setVisibility(8);
                this.e0.setVisibility(0);
                ysa ysaVar2 = this.d;
                String str4 = this.X.email_unconfirmed_pattern;
                if (str4 != null) {
                    str2 = str4;
                }
                ysaVar2.setText(rf6.a0("EmailPasswordConfirmText2", null, 2131751122, str2));
                this.d.setVisibility(0);
                this.h.setVisibility(0);
                this.h.setText(rf6.M0(2131745649, null));
                this.h.setOnClickListener(new View.OnClickListener(this) {
                    public final nef b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b2 = r2;
                        nef nefVar = this.b;
                        switch (b2) {
                            case 0:
                                byte b3 = nefVar.R;
                                if (b3 == 0) {
                                    nefVar.E0();
                                    ?? tLMethod = new TLMethod();
                                    tLMethod.code = nefVar.d0;
                                    nefVar.getConnectionsManager().sendRequest(tLMethod, new hef(nefVar, (byte) 1));
                                    return;
                                } else if (b3 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                                    String M02 = rf6.M0(2131742124, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = M02;
                                    bfVar.V = rf6.M0(2131742125, null);
                                    alertDialog$Builder.j(rf6.M0(2131742126, null), new gef(nefVar, (byte) 1));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    nefVar.showDialog(bfVar);
                                    TextView textView32 = (TextView) bfVar.d(-1);
                                    if (textView32 != null) {
                                        bwe.X(textView32, ave.k7, null);
                                        return;
                                    }
                                    return;
                                } else if (b3 == 2) {
                                    nefVar.I0();
                                    return;
                                } else {
                                    return;
                                }
                            case 1:
                                if (nefVar.R == 8) {
                                    TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                                    twoStepVerificationActivity.a0 = true;
                                    twoStepVerificationActivity.H = nefVar.X;
                                    twoStepVerificationActivity.I = false;
                                    twoStepVerificationActivity.b0 = nefVar.M;
                                    nefVar.presentFragment(twoStepVerificationActivity, true);
                                    j96 j96Var = nefVar.j0;
                                    if (j96Var != null) {
                                        pm.h3(j96Var);
                                        nefVar.j0 = null;
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                nefVar.K0();
                                return;
                            case 3:
                                byte b4 = nefVar.R;
                                nefVar.P = true;
                                TransformationMethod transformationMethod = nefVar.n.getTransformationMethod();
                                EditTextBoldCursor editTextBoldCursor22 = nefVar.n;
                                if (transformationMethod == null) {
                                    editTextBoldCursor22.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                    bwe.s(nefVar.K, ave.Ie, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                        nefVar.f0[3].L(-1);
                                        a79 animatedDrawable = nefVar.a.getAnimatedDrawable();
                                        a79 a79Var2 = nefVar.f0[3];
                                        if (animatedDrawable != a79Var2) {
                                            nefVar.a.setAnimation(a79Var2);
                                            nefVar.f0[3].J(18, false, false);
                                        }
                                        nefVar.a.d();
                                    }
                                } else {
                                    editTextBoldCursor22.setTransformationMethod(null);
                                    bwe.s(nefVar.K, ave.Je, null, PorterDuff.Mode.MULTIPLY);
                                    if (b4 == 0 && nefVar.n.length() > 0 && nefVar.n.hasFocus()) {
                                        nefVar.f0[3].L(18);
                                        a79 animatedDrawable2 = nefVar.a.getAnimatedDrawable();
                                        a79 a79Var22 = nefVar.f0[3];
                                        if (animatedDrawable2 != a79Var22) {
                                            nefVar.a.setAnimation(a79Var22);
                                        }
                                        nefVar.f0[3].P(false, 0.0f);
                                        nefVar.a.d();
                                    }
                                }
                                EditTextBoldCursor editTextBoldCursor222 = nefVar.n;
                                editTextBoldCursor222.setSelection(editTextBoldCursor222.length());
                                nefVar.P = false;
                                return;
                            case 4:
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nefVar.getParentActivity());
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(rf6.M0(2131745646, null), new gef(nefVar, (byte) 0));
                                String M022 = rf6.M0(2131745621, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M022;
                                bfVar2.X = rf6.M0(2131745602, null);
                                nefVar.showDialog(bfVar2);
                                return;
                            default:
                                nefVar.o0();
                                return;
                        }
                    }
                });
                this.s.setVisibility(0);
                this.a.f(2131624319, 120, 120, null);
                this.a.d();
                break;
            case 6:
                this.c.setText(rf6.M0(2131743344, null));
                this.d.setText(rf6.M0(2131745071, null));
                this.b.setText(rf6.M0(2131743346, null));
                this.d.setVisibility(0);
                this.a.f(2131624318, 140, 140, null);
                this.a.d();
                break;
            case 7:
                this.c.setText(rf6.M0(2131743348, null));
                this.d.setText(rf6.M0(2131743347, null));
                if (this.b0) {
                    this.b.setText(rf6.M0(2131743350, null));
                } else {
                    boolean z2 = this.N;
                    TextView textView4 = this.b;
                    if (z2) {
                        textView4.setText(rf6.M0(2131751694, null));
                    } else {
                        textView4.setText(rf6.M0(2131743349, null));
                    }
                }
                this.d.setVisibility(0);
                this.a.f(2131624369, 160, 160, null);
                this.a.d();
                break;
            case 8:
                this.simpleActionBar.setTitle(rf6.M0(2131746748, null));
                this.c.setText(rf6.M0(2131746748, null));
                this.d.setText(rf6.M0(2131752083, null));
                this.d.setVisibility(0);
                this.e.setText(rf6.M0(2131750509, null));
                this.e.setVisibility(0);
                this.n.setHint(rf6.M0(2131748332, null));
                this.n.setContentDescription(rf6.M0(2131748332, null));
                this.n.setImeOptions(268435462);
                this.n.setInputType(129);
                this.n.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.n.setTypeface(Typeface.DEFAULT);
                this.a.f(2131624375, 120, 120, null);
                this.a.d();
                break;
            case 9:
                this.c.setText(rf6.M0(2131752082, null));
                this.d.setText(rf6.M0(2131752081, null));
                this.b.setText(rf6.M0(2131752084, null));
                this.d.setVisibility(0);
                this.a.f(2131624374, 140, 140, null);
                this.a.d();
                break;
        }
        EditTextBoldCursor editTextBoldCursor5 = this.n;
        if (editTextBoldCursor5 != null) {
            editTextBoldCursor5.addTextChangedListener(new mef(this, (byte) 1));
        }
        R0();
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.setTitlesAlpha(0.0f);
        }
        return this.fragmentView;
    }

    @Override
    public final void finishFragment() {
        if (this.M >= 0 && this.parentLayout.getFragmentStack().size() == 1) {
            Bundle m = os2.m("afterSignup", true);
            hn6 hn6Var = new hn6();
            hn6Var.A0(m);
            presentFragment(hn6Var, true);
            return;
        }
        super.finishFragment();
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
        return this.w;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.n, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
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

    public final void k0(Runnable runnable) {
        int i = 0;
        while (true) {
            cj6 cj6Var = this.s;
            vk2[] vk2VarArr = cj6Var.f;
            if (i < vk2VarArr.length) {
                vk2 vk2Var = vk2VarArr[i];
                vk2Var.postDelayed(new q48(vk2Var, (byte) 1), i * 75);
                i++;
            } else {
                cj6Var.postDelayed(new mwe(this, runnable, (byte) 24), (vk2VarArr.length * 75) + 350);
                return;
            }
        }
    }

    public final boolean m0() {
        byte b = this.R;
        if ((b == 5 || b == 4) && !pm.S1()) {
            Point point = pm.q;
            if (point.x < point.y && !pm.E1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean n0() {
        byte b = this.R;
        if (b != 6 && b != 9 && b != 7) {
            return false;
        }
        return true;
    }

    public final void o0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new mf1((byte) 2));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131745648, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = rf6.M0(2131743344, null);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        showDialog(bfVar);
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
            if (this.R == 2 && pm.Q1()) {
                this.a.setVisibility(8);
            } else if (!n0()) {
                d79 d79Var = this.a;
                Point point = pm.q;
                if (point.x > point.y) {
                    i = 8;
                } else {
                    i = 0;
                }
                d79Var.setVisibility(i);
            }
        }
        s53 s53Var = this.e0;
        if (s53Var != null) {
            if (!m0()) {
                i2 = 8;
            }
            s53Var.setVisibility(i2);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = false;
        fef fefVar = this.g0;
        if (fefVar != null) {
            pm.r(fefVar);
            this.g0 = null;
        }
        if (this.f0 != null) {
            int i = 0;
            while (true) {
                a79[] a79VarArr = this.f0;
                if (i >= a79VarArr.length) {
                    break;
                }
                a79VarArr[i].y(false);
                i++;
            }
            this.f0 = null;
        }
        pm.C2(getParentActivity(), this.classGuid);
        if (m0()) {
            pm.D2(getParentActivity(), this.classGuid);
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
        pm.a3(getParentActivity(), this.classGuid);
        if (m0()) {
            pm.b3(getParentActivity(), this.classGuid);
            pm.x1(this.fragmentView);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            if (this.n != null && !m0()) {
                pm.i3(new fef(this, (byte) 0), 200L);
            }
            cj6 cj6Var = this.s;
            if (cj6Var != null && cj6Var.getVisibility() == 0) {
                pm.i3(new fef(this, (byte) 1), 200L);
            }
        }
    }

    public final void p0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ws7.f(this.currentAccount).k(ws7.r0, new Object[0]);
        finishFragment();
    }

    public final void q0(jxb jxbVar, TLObject tLObject) {
        String str;
        if (jxbVar == null) {
            led ledVar = (led) tLObject;
            this.X = ledVar;
            if (!TwoStepVerificationActivity.i0(ledVar, false)) {
                sk.u0(getParentActivity(), rf6.M0(2131743233, null), true);
                return;
            }
            this.W = !TextUtils.isEmpty(this.X.email_unconfirmed_pattern);
            TwoStepVerificationActivity.m0(this.X);
            if (!this.V && this.b0) {
                led ledVar2 = this.X;
                if (ledVar2.has_password) {
                    umc umcVar = ledVar2.current_algo;
                    vtc vtcVar = ledVar2.new_secure_algo;
                    byte[] bArr = ledVar2.secure_random;
                    if (ledVar2.has_recovery) {
                        str = "1";
                    } else {
                        str = null;
                    }
                    String str2 = ledVar2.hint;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (!this.W && umcVar != null) {
                        ws7.f(this.currentAccount).k(ws7.r0, null, umcVar, vtcVar, bArr, str, str2, null, null);
                        finishFragment();
                    }
                }
            }
            if (this.Q) {
                D0();
                K0();
            }
            ws7.f(this.currentAccount).k(ws7.s0, this.X);
        }
    }

    public final void r0(jxb jxbVar, TLObject tLObject) {
        if (jxbVar == null) {
            led ledVar = (led) tLObject;
            this.X = ledVar;
            TwoStepVerificationActivity.m0(ledVar);
            ws7.f(this.currentAccount).k(ws7.s0, this.X);
            K0();
        }
    }

    public final void s0(jxb jxbVar) {
        String G;
        if ("SRP_ID_INVALID".equals(jxbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new hef(this, (byte) 4), 8);
            return;
        }
        D0();
        if ("PASSWORD_HASH_INVALID".equals(jxbVar.text)) {
            this.d.setText(rf6.M0(2131752080, null));
            bwe.X(this.d, ave.j7, null);
            H0(true);
        } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.A(jxbVar.text).intValue();
            if (intValue < 60) {
                G = rf6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = rf6.G(intValue / 60, "Minutes", new Object[0]);
            }
            O0(rf6.M0(2131689472, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
        } else {
            O0(rf6.M0(2131689472, null), jxbVar.text);
        }
    }

    public final void t0(byte[] bArr) {
        byte[] bArr2;
        ?? tLMethod = new TLMethod();
        umc umcVar = this.X.current_algo;
        if (umcVar instanceof vmc) {
            bArr2 = k8i.c(bArr, (vmc) umcVar);
        } else {
            bArr2 = null;
        }
        boa boaVar = new boa(this, bArr2, (byte) 25);
        led ledVar = this.X;
        umc umcVar2 = ledVar.current_algo;
        if (umcVar2 instanceof vmc) {
            t0c d = k8i.d(bArr2, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar2);
            tLMethod.password = d;
            if (d == null) {
                ?? tLObject = new TLObject();
                tLObject.text = "ALGO_INVALID";
                boaVar.run(null, tLObject);
                return;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, boaVar, 10);
            return;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.text = "PASSWORD_HASH_INVALID";
        boaVar.run(null, tLObject2);
    }

    public final void u0(String str) {
        nef nefVar = new nef(this.currentAccount, 0, this.X);
        nefVar.N = this.N;
        nefVar.O.addAll(this.O);
        nefVar.O.add(this);
        nefVar.d0 = str;
        nefVar.M = this.M;
        presentFragment(nefVar, true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        ws7 f = ws7.f(this.currentAccount);
        byte[] bArr = this.Y;
        led ledVar = this.X;
        f.k(ws7.r0, bArr, ledVar.new_algo, ledVar.new_secure_algo, ledVar.secure_random, this.U, this.T, null, this.S);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        led ledVar2 = this.X;
        ledVar2.has_password = true;
        ledVar2.has_recovery = true;
        ledVar2.email_unconfirmed_pattern = "";
        twoStepVerificationActivity.I0(ledVar2, this.Y, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        ws7.f(this.currentAccount).k(ws7.s0, this.X);
        j96 j96Var = this.j0;
        if (j96Var != null) {
            pm.h3(j96Var);
            this.j0 = null;
        }
    }

    public final void w0() {
        if (this.X.has_password) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(rf6.M0(2131747363, null), new gef(this, (byte) 3));
            boolean z = this.X.has_recovery;
            bf bfVar = alertDialog$Builder.a;
            if (z) {
                bfVar.X = rf6.M0(2131742123, null);
            } else {
                bfVar.X = rf6.M0(2131742122, null);
            }
            bfVar.V = rf6.M0(2131742107, null);
            Dialog showDialog = showDialog(bfVar);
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
        led ledVar = this.X;
        ledVar.has_password = true;
        ledVar.has_recovery = true;
        ledVar.email_unconfirmed_pattern = "";
        nef nefVar = new nef(7, ledVar);
        nefVar.N = this.N;
        nefVar.L0(this.Y, this.Z, this.a0, this.c0);
        nefVar.O.addAll(arrayList);
        nefVar.b0 = this.b0;
        nefVar.M = this.M;
        presentFragment(nefVar, true);
        ws7 f = ws7.f(this.currentAccount);
        byte[] bArr = this.Y;
        led ledVar2 = this.X;
        f.k(ws7.r0, bArr, ledVar2.new_algo, ledVar2.new_secure_algo, ledVar2.secure_random, this.U, this.T, null, this.S);
        ws7.f(this.currentAccount).k(ws7.s0, this.X);
    }

    public final void x0(jxb jxbVar) {
        D0();
        if (jxbVar == null) {
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            led ledVar = this.X;
            ledVar.has_recovery = false;
            ledVar.email_unconfirmed_pattern = "";
            twoStepVerificationActivity.I0(ledVar, this.Y, this.Z, this.a0);
            twoStepVerificationActivity.b0 = this.M;
            presentFragment(twoStepVerificationActivity, true);
            ws7.f(this.currentAccount).k(ws7.t0, new Object[0]);
            j96 j96Var = this.j0;
            if (j96Var != null) {
                pm.h3(j96Var);
                this.j0 = null;
            }
        }
    }

    public final void y0(TLObject tLObject, jxb jxbVar, boolean z) {
        if (jxbVar == null) {
            led ledVar = (led) tLObject;
            this.X = ledVar;
            TwoStepVerificationActivity.m0(ledVar);
            M0(z);
            ws7.f(this.currentAccount).k(ws7.s0, this.X);
        }
    }

    public final void z0(byte[] bArr) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((e) arrayList.get(i)).removeSelfFromStack();
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        led ledVar = this.X;
        ledVar.has_password = true;
        if (!ledVar.has_recovery) {
            ledVar.has_recovery = !TextUtils.isEmpty(ledVar.email_unconfirmed_pattern);
        }
        led ledVar2 = this.X;
        if (bArr == null) {
            bArr = this.Y;
        }
        twoStepVerificationActivity.I0(ledVar2, bArr, this.Z, this.a0);
        twoStepVerificationActivity.b0 = this.M;
        presentFragment(twoStepVerificationActivity, true);
        ws7.f(this.currentAccount).k(ws7.s0, this.X);
        j96 j96Var = this.j0;
        if (j96Var != null) {
            pm.h3(j96Var);
            this.j0 = null;
        }
    }

    public void J0() {
    }

    public nef(int i, led ledVar) {
        super(null);
        this.L = false;
        this.M = -1;
        this.O = new ArrayList();
        this.Y = new byte[0];
        this.h0 = new fef(this, (byte) 2);
        this.i0 = new fef(this, (byte) 3);
        this.R = i;
        this.X = ledVar;
        if (ledVar == null && (i == 6 || i == 8)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new hef(this, (byte) 0), 10);
            return;
        }
        this.W = !TextUtils.isEmpty(ledVar.email_unconfirmed_pattern);
    }
}
