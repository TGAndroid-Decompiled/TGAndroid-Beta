package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class vi6 extends e implements ap7 {
    public static final short A0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public n5c N;
    public wq4 O;
    public uq9 P;
    public int Q;
    public final boolean[] R;
    public hd S;
    public y81 T;
    public ki6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public iz8 Y;
    public LinearLayout Z;
    public int a;
    public f36 a0;
    public final ppa[] b;
    public boolean b0;
    public t53 c;
    public ji6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public Runnable e0;
    public boolean f;
    public lh3 f0;
    public TextView g0;
    public Dialog h;
    public boolean h0;
    public boolean i0;
    public final boolean[] j0;
    public final Runnable[] k0;
    public final boolean[] l0;
    public boolean m0;
    public Dialog n;
    public Space n0;
    public View o0;
    public boolean p0;
    public lt5 q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public TLRPC.TL_help_termsOfService s0;
    public int t0;
    public int u0;
    public int v0;
    public boolean w;
    public int w0;
    public boolean x;
    public int x0;
    public boolean y;
    public boolean y0;
    public nf6 z0;

    static {
        short s;
        if (kha.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        A0 = s;
    }

    public vi6(int i) {
        super(null);
        this.b = new ppa[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.E = true;
        this.F = false;
        this.G = (byte) 0;
        this.L = new AnimatorSet[2];
        this.R = new boolean[]{true, false};
        this.b0 = false;
        this.j0 = new boolean[2];
        this.k0 = new Runnable[2];
        this.l0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static void D1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        gl.B3(3.5f, view, null);
        if (z && (view instanceof hw7)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            hw7 hw7Var = (hw7) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = hw7Var.getAttachedEditText();
            qy qyVar = new qy(attachedEditText, atomicReference, false, (byte) 5);
            hw7Var.a(1.0f);
            d75 d75Var = new d75(hw7Var, view, attachedEditText, qyVar, (byte) 15);
            atomicReference.set(d75Var);
            view.postDelayed(d75Var, 2000L);
            view.setTag(2131296715, d75Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(qyVar);
            }
        }
    }

    public static void F1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(me4.y(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(me4.y(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(me4.y(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                F1((Bundle) obj, editor, str2);
            }
        }
    }

    public static void l1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void m1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(pqb.f0(i, 1, -1));
            } else if (i != i2) {
                pqb.F1(background, i, true);
            }
        }
    }

    public static String o1(Exception exc) {
        if (exc == null) {
            return "NULL";
        }
        String simpleName = exc.getClass().getSimpleName();
        if (exc.getMessage() != null) {
            if (simpleName.length() > 0) {
                simpleName = simpleName.concat(" ");
            }
            simpleName = simpleName + exc.getMessage();
        }
        return simpleName.toUpperCase().replaceAll(" ", "_");
    }

    public static Bundle w1(int i, boolean z) {
        String str;
        try {
            Bundle bundle = new Bundle();
            Context context = a.b;
            if (z) {
                str = "_" + i;
            } else {
                str = "";
            }
            for (Map.Entry<String, ?> entry : context.getSharedPreferences("logininfo2".concat(str), 0).getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                String[] split = key.split("_\\|_");
                if (split.length == 1) {
                    if (value instanceof String) {
                        bundle.putString(key, (String) value);
                    } else if (value instanceof Integer) {
                        bundle.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean(key, ((Boolean) value).booleanValue());
                    }
                } else if (split.length == 2) {
                    Bundle bundle2 = bundle.getBundle(split[0]);
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(split[0], bundle2);
                    }
                    if (value instanceof String) {
                        bundle2.putString(split[1], (String) value);
                    } else if (value instanceof Integer) {
                        bundle2.putInt(split[1], ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle2.putBoolean(split[1], ((Boolean) value).booleanValue());
                    }
                }
            }
            return bundle;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    public static int z0(vi6 vi6Var) {
        return vi6Var.currentAccount;
    }

    public static void z1(e eVar, String str, zm3 zm3Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            hd hdVar = alertDialog$Builder.a;
            if (z) {
                hdVar.S = sc6.M0(2131745790, null);
                hdVar.U = sc6.M0(2131753710, "BannedPhoneNumber");
            } else if (zm3Var != null && (list = (List) zm3Var.d) != null && !list.isEmpty() && ((py2) zm3Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) zm3Var.d) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (d98.h(str, false).length() - ((py2) zm3Var.b).c.length() < i) {
                    hdVar.S = sc6.M0(2131742480, null);
                    hdVar.U = gl.T2(sc6.a0("ShortNumberInfo", null, 2131745076, ((py2) zm3Var.b).a, (String) zm3Var.c));
                } else {
                    hdVar.S = sc6.M0(2131745790, null);
                    hdVar.U = sc6.M0(2131748925, null);
                }
            } else {
                hdVar.S = sc6.M0(2131745790, null);
                hdVar.U = sc6.M0(2131748925, null);
            }
            alertDialog$Builder.h(sc6.M0(2131753046, "BotHelp"), new ah(str, eVar, z));
            alertDialog$Builder.j(sc6.M0(2131747550, "OK"), null);
            eVar.showDialog(hdVar);
        }
    }

    public final void A1(int i, boolean z) {
        if (this.G == 1 && i == 0) {
            if (this.S == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                hd hdVar = new hd(3, null, getParentActivity());
                this.S = hdVar;
                hdVar.j0 = false;
                hdVar.show();
                return;
            }
            return;
        }
        this.Q = i;
        K1(true, z, false);
    }

    public final void B1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        ce7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        pdc.h(this.currentAccount).b();
        ce7.s1(this.currentAccount).O();
        pdc.h(this.currentAccount).V = this.E;
        pdc.h(this.currentAccount).v(tL_auth_authorization.user);
        pdc.h(this.currentAccount).u(true);
        rg7 a0 = rg7.a0(this.currentAccount);
        a0.a.c(new rf7(a0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        rg7.a0(this.currentAccount).n1(arrayList, null, true, true);
        ce7.s1(this.currentAccount).i4(tL_auth_authorization.user, false, false);
        uv2 r = uv2.r(this.currentAccount);
        r.a = null;
        Utilities.e.c(new yu2(r, (byte) 0));
        Utilities.d.c(new xb7(ce7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        ce7.s1(this.currentAccount).a3(true);
        ce7.s1(this.currentAccount).p3();
        ce7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = g11.a;
            yc4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = q40.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, tL_auth_authorization);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i = 0; i < Math.min(20, b.size()); i++) {
                arrayList2.add((TLRPC.TL_auth_authorization) b.get(i));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    SerializedData serializedData = new SerializedData(((TLRPC.TL_auth_authorization) arrayList2.get(i2)).getObjectSize());
                    ((TLRPC.TL_auth_authorization) arrayList2.get(i2)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i2, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            yc4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            ce7 s1 = ce7.s1(this.currentAccount);
            s1.U1.put(0, true);
            s1.V1.put(0, true);
        }
        ot6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            gl.l3(getParentActivity(), false);
        }
        n1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.p0 = true;
                ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new t64((byte) 2, z));
                this.p0 = false;
                finishFragment();
                return;
            }
            if (z && z3) {
                gac gacVar = new gac(6, null);
                gacVar.H = i3;
                gacVar.I = true;
                presentFragment(gacVar, true);
            } else {
                Bundle l = ks2.l("afterSignup", z);
                kk6 kk6Var = new kk6();
                kk6Var.r0(l);
                presentFragment(kk6Var, true);
            }
            ep7.f(this.currentAccount).k(ep7.j0, new Object[0]);
            sc6.D0().V0(this.currentAccount, true);
            og9.X(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Z();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Z();
            }
            jpa jpaVar = externalActionActivity.e;
            if (jpaVar != null) {
                jpaVar.setVisibility(0);
            }
        }
    }

    public final void C1() {
        if (this.R[this.K ? 1 : 0]) {
            if (this.W.getTag() != null) {
                if (getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131744481, "StopLoadingTitle");
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131744482, "StopLoading");
                alertDialog$Builder.j(sc6.M0(2131742857, "WaitMore"), null);
                alertDialog$Builder.g(sc6.M0(2131744490, "Stop"), new pf6(this, (byte) 0));
                showDialog(hdVar);
                return;
            }
            this.b[this.a].h(null);
        }
    }

    public final void E1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.q0 = new lt5(this, str, auth_sentcode, (byte) 21);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        p1(bundle, auth_sentcode, true);
    }

    public final void G1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (!this.r0) {
            return;
        }
        x1(false, true);
        this.r0 = false;
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
        tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_resendCode.flags |= 1;
        tL_auth_resendCode.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new vw3(this, bundle, (byte) 19), 10);
    }

    public final void H1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        if (gl.B1()) {
            z = false;
        }
        if (z) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(t43.f);
                this.d.addUpdateListener(new of6(this, (byte) 0));
                this.d.addListener(new xf6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        gl.A2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(nt3.e);
            this.d.addUpdateListener(new of6(this, (byte) 1));
            this.d.addListener(new xf6(this, (byte) 1));
            this.d.start();
            return;
        }
        this.c.setVisibility(8);
    }

    public final void I1(int i, boolean z, Bundle bundle, boolean z2) {
        boolean z3;
        int i2;
        if (i != 0 && i != 5 && i != 6 && i != 9 && i != 10 && i != 12 && i != 17 && i != 16) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (i == this.a) {
            z = false;
        }
        int i3 = 8;
        if (z3) {
            if (i == 0) {
                this.w = true;
                this.x = true;
            }
            this.K = true;
            J1(false, z);
            K1(false, z, false);
            this.K = false;
            K1(false, z, false);
            if (!z) {
                J1(true, false);
            }
        } else {
            this.K = false;
            J1(false, z);
            K1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        ppa[] ppaVarArr = this.b;
        if (z) {
            ppa ppaVar = ppaVarArr[this.a];
            ppa ppaVar2 = ppaVarArr[i];
            this.a = i;
            ImageView imageView = this.V;
            if (ppaVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            ppaVar2.m(bundle, false);
            setParentActivityTitle(ppaVar2.getHeaderName());
            ppaVar2.j();
            Point point = gl.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            ppaVar2.setX(i4);
            ppaVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new qw(this, z3, ppaVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(ppaVar, property, i5), ObjectAnimator.ofFloat(ppaVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            H1(ppaVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.V;
        if (!ppaVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        ppaVarArr[this.a].setVisibility(8);
        ppaVarArr[this.a].g();
        this.a = i;
        ppaVarArr[i].m(bundle, false);
        ppaVarArr[i].setVisibility(0);
        setParentActivityTitle(ppaVarArr[i].getHeaderName());
        ppaVarArr[i].j();
        H1(ppaVarArr[i].a(), false);
    }

    public final void J1(boolean z, boolean z2) {
        TimeInterpolator timeInterpolator;
        boolean z3 = this.K;
        boolean z4 = !z3 ? 1 : 0;
        boolean[] zArr = this.R;
        if (zArr[z3 ? 1 : 0] != z) {
            AnimatorSet[] animatorSetArr = this.L;
            AnimatorSet animatorSet = animatorSetArr[z3 ? 1 : 0];
            if (animatorSet != null) {
                if (z2) {
                    animatorSet.removeAllListeners();
                }
                animatorSetArr[this.K ? 1 : 0].cancel();
            }
            boolean z5 = this.K;
            zArr[z5 ? 1 : 0] = z;
            if (z2) {
                animatorSetArr[z5 ? 1 : 0] = new AnimatorSet();
                if (!z3) {
                    this.O.e(z, z2);
                }
                animatorSetArr[this.K ? 1 : 0].addListener(new y5(this, z4, z, (byte) 4));
                int i = 150;
                if (!z3) {
                    if (z) {
                        timeInterpolator = gl.F;
                        i = 200;
                    } else {
                        timeInterpolator = gl.G;
                    }
                } else {
                    timeInterpolator = null;
                }
                animatorSetArr[this.K ? 1 : 0].setDuration(i);
                animatorSetArr[this.K ? 1 : 0].setInterpolator(timeInterpolator);
                animatorSetArr[this.K ? 1 : 0].start();
            } else if (!z3) {
                this.O.e(z, z2);
            }
        }
    }

    public final void K1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.j0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            gl.d3(new sf6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.K;
        boolean[] zArr2 = this.l0;
        if (!z3 && z4) {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.k0;
                if (z5) {
                    gl.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    sf6 sf6Var = new sf6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = sf6Var;
                    gl.e3(sf6Var, 2000L);
                    zArr2[this.K ? 1 : 0] = true;
                    return;
                }
            }
        } else {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        }
        AnimatorSet animatorSet = this.M;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z4) {
            this.O.f(z, z2);
            return;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            this.M = new AnimatorSet();
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addListener(new dg4((byte) 12, this, z));
            ofFloat.addUpdateListener(new of6(this, (byte) 2));
            this.M.playTogether(ofFloat);
            this.M.setDuration(150L);
            this.M.start();
            return;
        }
        RadialProgressView radialProgressView = this.W;
        if (z) {
            radialProgressView.setVisibility(0);
            this.W.setScaleX(1.0f);
            this.W.setScaleY(1.0f);
            this.W.setAlpha(1.0f);
            return;
        }
        radialProgressView.setTag(null);
        this.W.setVisibility(4);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.W.setAlpha(0.0f);
    }

    public final boolean L1(View view) {
        if (!r1()) {
            return gl.F3(view);
        }
        return true;
    }

    public final void M1(boolean z, boolean z2) {
        if (z == this.y0) {
            return;
        }
        nf6 nf6Var = this.z0;
        if (nf6Var != null) {
            gl.r(nf6Var);
            this.z0 = null;
        }
        this.y0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        float f = 0.0f;
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = this.X.animate();
            if (z) {
                f = 1.0f;
            }
            animate.alpha(f).withEndAction(new odc((byte) 26, this, z)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.X;
        if (z) {
            f = 1.0f;
        }
        imageView2.setAlpha(f);
    }

    public final void N1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131745816, "ResetMyAccountWarningText");
        hd hdVar = alertDialog$Builder.a;
        hdVar.U = M0;
        hdVar.S = sc6.M0(2131745818, "ResetMyAccountWarning");
        alertDialog$Builder.j(sc6.M0(2131745817, "ResetMyAccountWarningReset"), new ot((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
        showDialog(hdVar);
    }

    public final void O1() {
        boolean z;
        this.fragmentView.setBackgroundColor(pqb.w0(null, pqb.d6, false));
        ImageView imageView = this.V;
        int i = pqb.G6;
        int w0 = pqb.w0(null, i, false);
        l1(imageView, w0, this.t0, PorterDuff.Mode.SRC_ATOP);
        this.t0 = w0;
        ImageView imageView2 = this.V;
        int i2 = pqb.i6;
        int w02 = pqb.w0(null, i2, false);
        m1(imageView2, w02, this.u0);
        this.u0 = w02;
        int w03 = pqb.w0(null, i, false);
        if (w03 != this.v0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.SRC_IN));
            this.v0 = w03;
        }
        ImageView imageView3 = this.X;
        int w04 = pqb.w0(null, i2, false);
        m1(imageView3, w04, this.w0);
        this.w0 = w04;
        RadialProgressView radialProgressView = this.W;
        int i3 = pqb.P9;
        radialProgressView.setProgressColor(pqb.w0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(pqb.w0(null, pqb.O9, false));
        this.N.setBackgroundColor(pqb.w0(null, i3, false));
        for (ppa ppaVar : this.b) {
            ppaVar.updateColors();
        }
        t53 t53Var = this.c;
        r53 r53Var = t53Var.a;
        int w05 = pqb.w0(null, pqb.G6, false);
        if (w05 != t53Var.s || r53Var.getColorFilter() == null) {
            t53Var.s = w05;
            r53Var.setColorFilter(w05, PorterDuff.Mode.SRC_ATOP);
        }
        int w06 = pqb.w0(null, pqb.i6, false);
        int o = en2.o(w06, 30);
        if (w06 != t53Var.w) {
            z = true;
        } else {
            z = false;
        }
        t53Var.w = w06;
        int i4 = 0;
        while (true) {
            View[] viewArr = t53Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        pqb.F1(view.getBackground(), w06, false);
                        pqb.F1(view.getBackground(), o, true);
                    }
                } else {
                    t53.a(i4, view);
                }
                if (view instanceof s53) {
                    ((s53) view).updateColors();
                }
            }
            i4++;
        }
        ji6 ji6Var = this.c0;
        if (ji6Var != null) {
            int i5 = ji6.G;
            ji6Var.b();
        }
    }

    public final void P1(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.Y != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.x0 != connectionState || z2) {
                this.x0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                String string = sharedPreferences.getString("proxy_ip", "");
                if (sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i = this.x0;
                if (i != 3 && i != 5) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (i != 1 && i != 2 && i != 4) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z3) {
                    this.Y.b(true, z4, z);
                    M1(true, z);
                } else if ((getMessagesController().l3 && !kha.v1.isEmpty()) || z5) {
                    this.Y.b(true, z4, z);
                    if (this.y0) {
                        return;
                    }
                    nf6 nf6Var = this.z0;
                    if (nf6Var != null) {
                        gl.r(nf6Var);
                    }
                    this.y0 = true;
                    nf6 nf6Var2 = new nf6(this, (byte) 1);
                    this.z0 = nf6Var2;
                    gl.e3(nf6Var2, 5000L);
                } else {
                    M1(false, z);
                }
            }
        }
    }

    @Override
    public final void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            if (this.p0) {
                this.o0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.p0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.T1) {
            P1(true, false);
        } else if (i == ep7.s1 && this.i0) {
            ce7 messagesController = getMessagesController();
            if (!messagesController.v3.contains("SETUP_LOGIN_EMAIL") && !messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 9), pqb.G6, pqb.D6, pqb.H6, pqb.i6, pqb.P9, pqb.O9, pqb.k6, pqb.l6, pqb.I6, pqb.q7, pqb.y6, pqb.i7, pqb.q6, pqb.Ni, pqb.Q9, pqb.p7, pqb.J6, pqb.Y6, pqb.W6, pqb.X6, pqb.h5, pqb.q5, pqb.j5);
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
        return !this.i0;
    }

    public final void n1() {
        String str;
        Context context = a.b;
        if (this.y) {
            str = "_" + this.currentAccount;
        } else {
            str = "";
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("logininfo2".concat(str), 0).edit();
        edit.clear();
        edit.commit();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        hh6 hh6Var = (hh6) this.b[5];
        if (hh6Var != null) {
            hh6Var.N.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.i0 || this.a != 12) {
            int i = this.a;
            ppa[] ppaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (ppa ppaVar : ppaVarArr) {
                        if (ppaVar != null) {
                            ppaVar.e();
                        }
                    }
                    n1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    ppaVarArr[i].c(true);
                    I1(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((hh6) ppaVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            ppaVarArr[i].c(true);
                            I1(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            ppaVarArr[i].c(true);
                            I1(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            ppaVarArr[i].c(true);
                            I1(12, true, null, true);
                            return false;
                        }
                    } else if (z && ppaVarArr[i].c(true)) {
                        I1(0, true, null, true);
                        return false;
                    }
                } else if (z && ppaVarArr[i].c(false)) {
                    I1(0, true, null, true);
                    return false;
                }
            } else if (z) {
                ppaVarArr[i].c(true);
                I1(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        H1(this.b[this.a].a(), false);
        ji6 ji6Var = this.c0;
        if (ji6Var != null) {
            int i = ji6.G;
            ji6Var.a();
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        try {
            if (dialog == this.h) {
                ArrayList arrayList = this.r;
                if (!arrayList.isEmpty() && getParentActivity() != null) {
                    getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
                    return;
                }
            }
            if (dialog == this.n) {
                ArrayList arrayList2 = this.s;
                if (!arrayList2.isEmpty() && getParentActivity() != null) {
                    gl.e3(new nf6(this, (byte) 0), 200L);
                    getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.T1);
        getNotificationCenter().b(this, ep7.s1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            ppa[] ppaVarArr = this.b;
            if (i >= ppaVarArr.length) {
                break;
            }
            ppa ppaVar = ppaVarArr[i];
            if (ppaVar != null) {
                ppaVar.e();
            }
            i++;
        }
        hd hdVar = this.S;
        if (hdVar != null) {
            hdVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.k0) {
            if (runnable != null) {
                gl.r(runnable);
            }
        }
        getNotificationCenter().n(this, ep7.T1);
        getNotificationCenter().n(this, ep7.s1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        gl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (strArr.length != 0 && iArr.length != 0) {
            if (iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            ppa[] ppaVarArr = this.b;
            if (i == 6) {
                this.w = false;
                int i2 = this.a;
                if (i2 == 0) {
                    ppa ppaVar = ppaVarArr[i2];
                    ((ui6) ppaVar).O = true;
                    ppaVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i3 = this.a;
                if (i3 == 0) {
                    ((ui6) ppaVarArr[i3]).p();
                }
            } else if (i == 20) {
                if (z) {
                    ((hh6) ppaVarArr[5]).N.l();
                }
            } else if (i == 151 && z) {
                hh6 hh6Var = (hh6) ppaVarArr[5];
                hh6Var.post(new wf6(hh6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        ppa ppaVar;
        int i;
        ppa[] ppaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        gl.W2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                ppa ppaVar2 = ppaVarArr[i2];
                if ((ppaVar2 instanceof yh6) && (i = ((yh6) ppaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    ppaVarArr[this.a].c(true);
                    I1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (ppaVar = ppaVarArr[i3]) != null) {
            ppaVar.j();
        }
        if (r1()) {
            gl.u1(this.fragmentView);
            gl.X2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < ppaVarArr.length) {
            ppaVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.V != null && this.Y != null && this.X != null && this.W != null && this.O != null && this.N != null && this.c != null) {
                for (ppa ppaVar : this.b) {
                    if (ppaVar == null) {
                        return;
                    }
                }
                O1();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            I1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.r0) {
            if (b.b.hasServices()) {
                TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
                A1(0, true);
                this.r0 = true;
                String string = bundle.getString("phoneFormated");
                if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                    yc4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new qf6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final vi6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                            Bundle bundle2 = bundle;
                            vi6 vi6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + vi6.o1(exc);
                                    yc4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    vi6Var.G1(bundle2, auth_sentcode2, str2);
                                    return;
                                default:
                                    yc4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + vi6.o1(exc);
                                    yc4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    vi6Var.G1(bundle2, auth_sentcode2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                e15 e15Var = new e15(a.b, bv9.a, (vn) null, new rlf((byte) 13));
                byte[] bArr = auth_sentcode.type.nonce;
                String str2 = g11.f;
                l9d l9dVar = e15Var.i;
                d8e d8eVar = new d8e(l9dVar, bArr, str2);
                l9dVar.b.d(0, d8eVar);
                mjd.a(d8eVar, new r29(new Object(), (byte) 26)).addOnSuccessListener(new qf6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final vi6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        vi6 vi6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + vi6.o1(exc);
                                yc4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                vi6Var.G1(bundle2, auth_sentcode2, str22);
                                return;
                            default:
                                yc4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + vi6.o1(exc);
                                yc4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                vi6Var.G1(bundle2, auth_sentcode2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            yc4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            G1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
            return;
        }
        bundle.putString("phoneHash", auth_sentcode.phone_code_hash);
        TLRPC.auth_CodeType auth_codetype = auth_sentcode.next_type;
        if (auth_codetype instanceof TLRPC.TL_auth_codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeSms) {
            bundle.putInt("nextType", 2);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeMissedCall) {
            bundle.putInt("nextType", 11);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFragmentSms) {
            bundle.putInt("nextType", 15);
        }
        if (auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeApp) {
            bundle.putInt("type", 1);
            bundle.putInt("length", auth_sentcode.type.length);
            I1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = g11.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", auth_sentcode.type.length);
            I1(4, z, bundle, false);
        } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            I1(3, z, bundle, false);
        } else if (!(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) && !(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
                bundle.putInt("type", 15);
                bundle.putString("url", auth_sentcode.type.url);
                bundle.putInt("length", auth_sentcode.type.length);
                I1(15, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
                bundle.putInt("type", 11);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putString("prefix", auth_sentcode.type.prefix);
                I1(11, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                I1(12, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
                bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
                I1(14, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                String str3 = auth_sentcodetype2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                I1(16, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                String str4 = auth_sentcodetype2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                I1(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            I1(2, z, bundle, false);
        }
    }

    public final HashSet q1() {
        List<SubscriptionInfo> list;
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            SubscriptionManager from = SubscriptionManager.from(getParentActivity());
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                list = from.getCompleteActiveSubscriptionInfoList();
            } else {
                list = null;
            }
            if ((list == null || list.isEmpty()) && i >= 28) {
                list = from.getAccessibleSubscriptionInfoList();
            }
            if (list == null || list.isEmpty()) {
                list = from.getActiveSubscriptionInfoList();
            }
            if (list != null) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    String number = list.get(i2).getNumber();
                    if (!TextUtils.isEmpty(number)) {
                        hashSet.add(number);
                    }
                }
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean r1() {
        if (this.b[this.a].a() && !gl.B1()) {
            return true;
        }
        return false;
    }

    public final void s1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            yc4.b("Resend firebase sms because integrity token = null");
            G1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new tf6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                ppa ppaVar = this.b[i];
                if (ppaVar != null) {
                    ppaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            if (this.y) {
                str = "_" + this.currentAccount;
            } else {
                str = "";
            }
            sb.append(str);
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            F1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void t1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, cv9 cv9Var) {
        String str2;
        icd icdVar = ((wef) ((sg9) cv9Var.a)).b;
        if (icdVar == null) {
            str2 = null;
        } else {
            str2 = icdVar.a;
        }
        if (str2 != null) {
            TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
            tL_auth_requestFirebaseSms.phone_number = str;
            tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
            tL_auth_requestFirebaseSms.safety_net_token = str2;
            tL_auth_requestFirebaseSms.flags |= 1;
            String[] split = str2.split("\\.");
            if (split.length > 0) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
                    boolean optBoolean = jSONObject.optBoolean("basicIntegrity");
                    boolean optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
                    try {
                        if (optBoolean) {
                            if (optBoolean2) {
                                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new tf6((byte) 0, this, bundle, auth_sentcode, z), 10);
                            } else if (!optBoolean2) {
                                yc4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                                G1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            }
                        } else if (!optBoolean2) {
                            yc4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                            G1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        } else {
                            yc4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                            G1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        }
                    } catch (JSONException e) {
                        e = e;
                        yc4.g(e, true);
                        yc4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                        G1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            } else {
                yc4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
                G1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            }
        } else {
            yc4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            G1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
        }
    }

    public final void u1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        x1(false, true);
        if (tL_error == null) {
            if (str != null && str2 != null && str3 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", str);
                bundle.putString("phoneHash", str2);
                bundle.putString("code", str3);
                I1(5, true, bundle, false);
                return;
            }
            I1(0, true, null, true);
        } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            y1(sc6.M0(2131745790, null), sc6.M0(2131745834, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            I1(8, true, bundle2, false);
        } else {
            y1(sc6.M0(2131745790, null), tL_error.text);
        }
    }

    public final void v1(String str, String str2, String str3) {
        A1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new au0(this, str, str2, str3), 10);
    }

    public final void x1(boolean z, boolean z2) {
        hd hdVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (hdVar = this.S) != null) {
            hdVar.dismiss();
            this.S = null;
        }
        K1(false, z2, false);
    }

    public final void y1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = str;
            hdVar.U = str2;
            alertDialog$Builder.j(sc6.M0(2131747550, "OK"), null);
            showDialog(hdVar);
        }
    }

    public vi6() {
        super(null);
        this.b = new ppa[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.E = true;
        this.F = false;
        this.G = (byte) 0;
        this.L = new AnimatorSet[2];
        this.R = new boolean[]{true, false};
        this.b0 = false;
        this.j0 = new boolean[2];
        this.k0 = new Runnable[2];
        this.l0 = new boolean[2];
    }
}
