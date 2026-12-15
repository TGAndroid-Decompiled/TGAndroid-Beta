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
public final class no6 extends e implements qv7 {
    public static final short C0;
    public boolean A0;
    public fl6 B0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public gdc N;
    public wt4 O;
    public en9 P;
    public int Q;
    public final boolean[] R;
    public de S;
    public ka1 T;
    public do6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public k69 Y;
    public LinearLayout Z;
    public int a;
    public v86 a0;
    public final vwa[] b;
    public boolean b0;
    public f83 c;
    public co6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public int f0;
    public Runnable g0;
    public Dialog h;
    public yj3 h0;
    public TextView i0;
    public boolean j0;
    public boolean k0;
    public final boolean[] l0;
    public final Runnable[] m0;
    public Dialog n;
    public final boolean[] n0;
    public boolean o0;
    public Space p0;
    public View q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public uz5 s0;
    public boolean t0;
    public TLRPC.TL_help_termsOfService u0;
    public int v0;
    public boolean w;
    public int w0;
    public boolean x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    static {
        short s;
        if (joa.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        C0 = s;
    }

    public no6(int i) {
        super(null);
        this.b = new vwa[19];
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
        this.l0 = new boolean[2];
        this.m0 = new Runnable[2];
        this.n0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static int B0(no6 no6Var) {
        return no6Var.currentAccount;
    }

    public static void B1(e eVar, String str, lp3 lp3Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            de deVar = alertDialog$Builder.a;
            if (z) {
                deVar.S = ki6.M0(2131745710, null);
                deVar.U = ki6.M0(2131753711, "BannedPhoneNumber");
            } else if (lp3Var != null && (list = (List) lp3Var.d) != null && !list.isEmpty() && ((x03) lp3Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) lp3Var.d) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (yf8.i(str, false).length() - ((x03) lp3Var.b).c.length() < i) {
                    deVar.S = ki6.M0(2131742314, null);
                    deVar.U = bm.V2(ki6.a0("ShortNumberInfo", null, 2131744990, ((x03) lp3Var.b).a, (String) lp3Var.c));
                } else {
                    deVar.S = ki6.M0(2131745710, null);
                    deVar.U = ki6.M0(2131748900, null);
                }
            } else {
                deVar.S = ki6.M0(2131745710, null);
                deVar.U = ki6.M0(2131748900, null);
            }
            alertDialog$Builder.h(ki6.M0(2131753048, "BotHelp"), new vh(str, eVar, z));
            alertDialog$Builder.j(ki6.M0(2131747473, "OK"), null);
            eVar.showDialog(deVar);
        }
    }

    public static void F1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.D3(3.5f, view, null);
        if (z && (view instanceof b38)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            b38 b38Var = (b38) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = b38Var.getAttachedEditText();
            b00 b00Var = new b00(attachedEditText, atomicReference, false, (byte) 5);
            b38Var.a(1.0f);
            kb5 kb5Var = new kb5(b38Var, view, attachedEditText, b00Var, (byte) 16);
            atomicReference.set(kb5Var);
            view.postDelayed(kb5Var, 2000L);
            view.setTag(2131296715, kb5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(b00Var);
            }
        }
    }

    public static void I1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(jo4.x(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(jo4.x(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(jo4.x(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                I1((Bundle) obj, editor, str2);
            }
        }
    }

    public static void n1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void o1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(gyb.c0(i, 1, -1));
            } else if (i != i2) {
                gyb.F1(background, i, true);
            }
        }
    }

    public static String q1(Exception exc) {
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

    public static Bundle y1(int i, boolean z) {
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
            cg4.g(e, true);
            return null;
        }
    }

    public static int z0(no6 no6Var) {
        return no6Var.currentAccount;
    }

    public final void A1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            de deVar = alertDialog$Builder.a;
            deVar.S = str;
            deVar.U = str2;
            alertDialog$Builder.j(ki6.M0(2131747473, "OK"), null);
            showDialog(deVar);
        }
    }

    public final void C1(int i, boolean z) {
        if (this.G == 1 && i == 0) {
            if (this.S == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                de deVar = new de(3, null, getParentActivity());
                this.S = deVar;
                deVar.j0 = false;
                deVar.show();
                return;
            }
            return;
        }
        this.Q = i;
        N1(true, z, false);
    }

    public final void D1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        oj7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        ilc.h(this.currentAccount).b();
        oj7.s1(this.currentAccount).O();
        ilc.h(this.currentAccount).V = this.E;
        ilc.h(this.currentAccount).v(tL_auth_authorization.user);
        ilc.h(this.currentAccount).u(true);
        cm7 a0 = cm7.a0(this.currentAccount);
        a0.a.b(new cl7(a0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        cm7.a0(this.currentAccount).q1(arrayList, null, true, true);
        oj7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        by2 r = by2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new hx2(r, (byte) 0));
        Utilities.d.b(new ah7(oj7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new tua(vua.b(this.currentAccount), (byte) 3));
        oj7.s1(this.currentAccount).a3(true);
        oj7.s1(this.currentAccount).p3();
        oj7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = o21.a;
            cg4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = z50.b();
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
            cg4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            oj7 s1 = oj7.s1(this.currentAccount);
            s1.W1.put(0, true);
            s1.X1.put(0, true);
        }
        sy6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            bm.n3(getParentActivity(), false);
        }
        p1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.r0 = true;
                ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new j94((byte) 2, z));
                this.r0 = false;
                finishFragment();
                return;
            }
            if (z && z3) {
                xhc xhcVar = new xhc(6, null);
                xhcVar.J = i3;
                xhcVar.K = true;
                presentFragment(xhcVar, true);
            } else {
                Bundle j = zu2.j("afterSignup", z);
                bq6 bq6Var = new bq6();
                bq6Var.u0(j);
                presentFragment(bq6Var, true);
            }
            uv7.f(this.currentAccount).k(uv7.l0, new Object[0]);
            ki6.D0().V0(this.currentAccount, true);
            bn9.a0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Y();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Y();
            }
            pwa pwaVar = externalActionActivity.e;
            if (pwaVar != null) {
                pwaVar.setVisibility(0);
            }
        }
    }

    public final void E1() {
        if (this.R[this.K ? 1 : 0]) {
            if (this.W.getTag() != null) {
                if (getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131744392, "StopLoadingTitle");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131744393, "StopLoading");
                alertDialog$Builder.j(ki6.M0(2131742767, "WaitMore"), null);
                alertDialog$Builder.g(ki6.M0(2131744401, "Stop"), new hl6(this, (byte) 0));
                showDialog(deVar);
                return;
            }
            this.b[this.a].h(null);
        }
    }

    public final void G1() {
        int i = this.f0;
        if (i > 0) {
            i--;
            this.f0 = i;
        }
        if (i <= 0 && this.e0) {
            this.e0 = false;
            int i2 = this.a;
            if (i2 == 0) {
                vwa vwaVar = this.b[i2];
                if (vwaVar instanceof mo6) {
                    int i3 = mo6.i0;
                    ((mo6) vwaVar).s();
                }
            }
        }
    }

    public final void H1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.s0 = new uz5(this, str, auth_sentcode, (byte) 22);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        r1(bundle, auth_sentcode, true);
    }

    public final void J1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (!this.t0) {
            return;
        }
        z1(false, true);
        this.t0 = false;
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
        tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_resendCode.flags |= 1;
        tL_auth_resendCode.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new oz3(this, bundle, (byte) 19), 10);
    }

    public final void K1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        if (bm.D1()) {
            z = false;
        }
        if (z) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(f73.f);
                this.d.addUpdateListener(new gl6(this, (byte) 0));
                this.d.addListener(new pl6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        bm.C2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(ew3.e);
            this.d.addUpdateListener(new gl6(this, (byte) 1));
            this.d.addListener(new pl6(this, (byte) 1));
            this.d.start();
            return;
        }
        this.c.setVisibility(8);
    }

    public final void L1(int i, boolean z, Bundle bundle, boolean z2) {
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
            M1(false, z);
            N1(false, z, false);
            this.K = false;
            N1(false, z, false);
            if (!z) {
                M1(true, false);
            }
        } else {
            this.K = false;
            M1(false, z);
            N1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        vwa[] vwaVarArr = this.b;
        if (z) {
            vwa vwaVar = vwaVarArr[this.a];
            vwa vwaVar2 = vwaVarArr[i];
            this.a = i;
            ImageView imageView = this.V;
            if (vwaVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            vwaVar2.m(bundle, false);
            setParentActivityTitle(vwaVar2.getHeaderName());
            vwaVar2.j();
            Point point = bm.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            vwaVar2.setX(i4);
            vwaVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new nx(this, z3, vwaVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(vwaVar, property, i5), ObjectAnimator.ofFloat(vwaVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            K1(vwaVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.V;
        if (!vwaVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        vwaVarArr[this.a].setVisibility(8);
        vwaVarArr[this.a].g();
        this.a = i;
        vwaVarArr[i].m(bundle, false);
        vwaVarArr[i].setVisibility(0);
        setParentActivityTitle(vwaVarArr[i].getHeaderName());
        vwaVarArr[i].j();
        K1(vwaVarArr[i].a(), false);
    }

    public final void M1(boolean z, boolean z2) {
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
                        timeInterpolator = bm.F;
                        i = 200;
                    } else {
                        timeInterpolator = bm.G;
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

    public final void N1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.l0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.f3(new kl6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.K;
        boolean[] zArr2 = this.n0;
        if (!z3 && z4) {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.m0;
                if (z5) {
                    bm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    kl6 kl6Var = new kl6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = kl6Var;
                    bm.g3(kl6Var, 2000L);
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
            this.O.b.a(z, z2);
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
            ofFloat.addListener(new gj4((byte) 12, this, z));
            ofFloat.addUpdateListener(new gl6(this, (byte) 2));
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

    public final boolean O1(View view) {
        if (!t1()) {
            return bm.H3(view);
        }
        return true;
    }

    public final void P1(boolean z, boolean z2) {
        if (z == this.A0) {
            return;
        }
        fl6 fl6Var = this.B0;
        if (fl6Var != null) {
            bm.r(fl6Var);
            this.B0 = null;
        }
        this.A0 = z;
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
            animate.alpha(f).withEndAction(new glc((byte) 26, this, z)).start();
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

    public final void Q1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131745736, "ResetMyAccountWarningText");
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ki6.M0(2131745738, "ResetMyAccountWarning");
        alertDialog$Builder.j(ki6.M0(2131745737, "ResetMyAccountWarningReset"), new mu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(ki6.M0(2131752564, "Cancel"), null);
        showDialog(deVar);
    }

    public final void R1() {
        boolean z;
        this.fragmentView.setBackgroundColor(gyb.v0(null, gyb.X5, false));
        ImageView imageView = this.V;
        int i = gyb.A6;
        int v0 = gyb.v0(null, i, false);
        n1(imageView, v0, this.v0, PorterDuff.Mode.SRC_ATOP);
        this.v0 = v0;
        ImageView imageView2 = this.V;
        int i2 = gyb.c6;
        int v02 = gyb.v0(null, i2, false);
        o1(imageView2, v02, this.w0);
        this.w0 = v02;
        int v03 = gyb.v0(null, i, false);
        if (v03 != this.x0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.x0 = v03;
        }
        ImageView imageView3 = this.X;
        int v04 = gyb.v0(null, i2, false);
        o1(imageView3, v04, this.y0);
        this.y0 = v04;
        RadialProgressView radialProgressView = this.W;
        int i3 = gyb.J9;
        radialProgressView.setProgressColor(gyb.v0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(gyb.v0(null, gyb.I9, false));
        this.N.setBackgroundColor(gyb.v0(null, i3, false));
        for (vwa vwaVar : this.b) {
            vwaVar.updateColors();
        }
        f83 f83Var = this.c;
        d83 d83Var = f83Var.a;
        int v05 = gyb.v0(null, gyb.A6, false);
        if (v05 != f83Var.s || d83Var.getColorFilter() == null) {
            f83Var.s = v05;
            d83Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = gyb.v0(null, gyb.c6, false);
        int o = hp2.o(v06, 30);
        if (v06 != f83Var.w) {
            z = true;
        } else {
            z = false;
        }
        f83Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = f83Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        gyb.F1(view.getBackground(), v06, false);
                        gyb.F1(view.getBackground(), o, true);
                    }
                } else {
                    f83.a(i4, view);
                }
                if (view instanceof e83) {
                    ((e83) view).updateColors();
                }
            }
            i4++;
        }
        co6 co6Var = this.c0;
        if (co6Var != null) {
            int i5 = co6.G;
            co6Var.b();
        }
    }

    public final void S1(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.Y != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.z0 != connectionState || z2) {
                this.z0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                String string = sharedPreferences.getString("proxy_ip", "");
                if (sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i = this.z0;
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
                    P1(true, z);
                } else if ((getMessagesController().n3 && !joa.v1.isEmpty()) || z5) {
                    this.Y.b(true, z4, z);
                    if (this.A0) {
                        return;
                    }
                    fl6 fl6Var = this.B0;
                    if (fl6Var != null) {
                        bm.r(fl6Var);
                    }
                    this.A0 = true;
                    fl6 fl6Var2 = new fl6(this, (byte) 1);
                    this.B0 = fl6Var2;
                    bm.g3(fl6Var2, 5000L);
                } else {
                    P1(false, z);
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
                    cg4.g(e, true);
                }
            }
            if (this.r0) {
                this.q0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.r0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.V1) {
            S1(true, false);
        } else if (i == uv7.u1 && this.k0) {
            oj7 messagesController = getMessagesController();
            if (!messagesController.x3.contains("SETUP_LOGIN_EMAIL") && !messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return naf.a(new b20(this, (byte) 9), gyb.A6, gyb.x6, gyb.B6, gyb.c6, gyb.J9, gyb.I9, gyb.e6, gyb.f6, gyb.C6, gyb.k7, gyb.s6, gyb.c7, gyb.k6, gyb.Fi, gyb.K9, gyb.j7, gyb.D6, gyb.S6, gyb.Q6, gyb.R6, gyb.b5, gyb.k5, gyb.d5);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(gyb.v0(null, gyb.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.k0;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        an6 an6Var = (an6) this.b[5];
        if (an6Var != null) {
            an6Var.N.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.k0 || this.a != 12) {
            int i = this.a;
            vwa[] vwaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (vwa vwaVar : vwaVarArr) {
                        if (vwaVar != null) {
                            vwaVar.f();
                        }
                    }
                    p1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    vwaVarArr[i].c(true);
                    L1(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((an6) vwaVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            vwaVarArr[i].c(true);
                            L1(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            vwaVarArr[i].c(true);
                            L1(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            vwaVarArr[i].c(true);
                            L1(12, true, null, true);
                            return false;
                        }
                    } else if (z && vwaVarArr[i].c(true)) {
                        L1(0, true, null, true);
                        return false;
                    }
                } else if (z && vwaVarArr[i].c(false)) {
                    L1(0, true, null, true);
                    return false;
                }
            } else if (z) {
                vwaVarArr[i].c(true);
                L1(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        K1(this.b[this.a].a(), false);
        co6 co6Var = this.c0;
        if (co6Var != null) {
            int i = co6.G;
            co6Var.a();
        }
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        if (dialog == this.h) {
            ArrayList arrayList = this.r;
            if (!arrayList.isEmpty() && getParentActivity() != null) {
                try {
                    getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
        if (dialog == this.n) {
            ArrayList arrayList2 = this.s;
            if (!arrayList2.isEmpty() && getParentActivity() != null) {
                bm.g3(new fl6(this, (byte) 0), 200L);
                this.f0++;
                try {
                    getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                } catch (Exception unused2) {
                    G1();
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, uv7.V1);
        getNotificationCenter().b(this, uv7.u1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            vwa[] vwaVarArr = this.b;
            if (i >= vwaVarArr.length) {
                break;
            }
            vwa vwaVar = vwaVarArr[i];
            if (vwaVar != null) {
                vwaVar.f();
            }
            i++;
        }
        de deVar = this.S;
        if (deVar != null) {
            deVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.m0) {
            if (runnable != null) {
                bm.r(runnable);
            }
        }
        getNotificationCenter().n(this, uv7.V1);
        getNotificationCenter().n(this, uv7.u1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            G1();
        } else if (strArr.length != 0 && iArr.length != 0) {
            if (iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            vwa[] vwaVarArr = this.b;
            if (i == 6) {
                this.w = false;
                int i2 = this.a;
                if (i2 == 0) {
                    vwa vwaVar = vwaVarArr[i2];
                    ((mo6) vwaVar).O = true;
                    vwaVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i3 = this.a;
                if (i3 == 0) {
                    ((mo6) vwaVarArr[i3]).p();
                }
                G1();
            } else if (i == 20) {
                if (z) {
                    ((an6) vwaVarArr[5]).N.l();
                }
            } else if (i == 151 && z) {
                an6 an6Var = (an6) vwaVarArr[5];
                an6Var.post(new ol6(an6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        vwa vwaVar;
        int i;
        vwa[] vwaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                vwa vwaVar2 = vwaVarArr[i2];
                if ((vwaVar2 instanceof rn6) && (i = ((rn6) vwaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    vwaVarArr[this.a].c(true);
                    L1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (vwaVar = vwaVarArr[i3]) != null) {
            vwaVar.j();
        }
        if (t1()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < vwaVarArr.length) {
            vwaVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.V != null && this.Y != null && this.X != null && this.W != null && this.O != null && this.N != null && this.c != null) {
                for (vwa vwaVar : this.b) {
                    if (vwaVar == null) {
                        return;
                    }
                }
                R1();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p1() {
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

    public final void r1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            L1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.t0) {
            if (b.b.hasServices()) {
                TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
                C1(0, true);
                this.t0 = true;
                String string = bundle.getString("phoneFormated");
                if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                    cg4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new il6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final no6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                            Bundle bundle2 = bundle;
                            no6 no6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + no6.q1(exc);
                                    cg4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    no6Var.J1(bundle2, auth_sentcode2, str2);
                                    return;
                                default:
                                    cg4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + no6.q1(exc);
                                    cg4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    no6Var.J1(bundle2, auth_sentcode2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                f65 f65Var = new f65(a.b, s1a.a, (xo) null, new ytf((byte) 13));
                byte[] bArr = auth_sentcode.type.nonce;
                String str2 = o21.f;
                rhd rhdVar = f65Var.i;
                lge lgeVar = new lge(rhdVar, bArr, str2);
                rhdVar.b.d(0, lgeVar);
                yrd.a(lgeVar, new u89(new Object(), (byte) 24)).addOnSuccessListener(new il6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final no6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        no6 no6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + no6.q1(exc);
                                cg4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                no6Var.J1(bundle2, auth_sentcode2, str22);
                                return;
                            default:
                                cg4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + no6.q1(exc);
                                cg4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                no6Var.J1(bundle2, auth_sentcode2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            cg4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            J1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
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
            L1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = o21.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", auth_sentcode.type.length);
            L1(4, z, bundle, false);
        } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            L1(3, z, bundle, false);
        } else if (!(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) && !(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
                bundle.putInt("type", 15);
                bundle.putString("url", auth_sentcode.type.url);
                bundle.putInt("length", auth_sentcode.type.length);
                L1(15, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
                bundle.putInt("type", 11);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putString("prefix", auth_sentcode.type.prefix);
                L1(11, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                L1(12, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
                bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
                L1(14, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                String str3 = auth_sentcodetype2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                L1(16, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                String str4 = auth_sentcodetype2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                L1(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            L1(2, z, bundle, false);
        }
    }

    public final HashSet s1() {
        List<SubscriptionInfo> list;
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
            cg4.g(e2, true);
        }
        return hashSet;
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                vwa vwaVar = this.b[i];
                if (vwaVar != null) {
                    vwaVar.l(bundle2);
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
            I1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final boolean t1() {
        if (this.b[this.a].a() && !bm.D1()) {
            return true;
        }
        return false;
    }

    public final void u1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            cg4.b("Resend firebase sms because integrity token = null");
            J1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new ll6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void v1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, t1a t1aVar) {
        String str2;
        pkd pkdVar = ((cnf) ((gn9) t1aVar.a)).b;
        if (pkdVar == null) {
            str2 = null;
        } else {
            str2 = pkdVar.a;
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
                                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new ll6((byte) 0, this, bundle, auth_sentcode, z), 10);
                            } else if (!optBoolean2) {
                                cg4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                                J1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            }
                        } else if (!optBoolean2) {
                            cg4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                            J1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        } else {
                            cg4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                            J1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        }
                    } catch (JSONException e) {
                        e = e;
                        cg4.g(e, true);
                        cg4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                        J1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            } else {
                cg4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
                J1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            }
        } else {
            cg4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            J1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
        }
    }

    public final void w1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        z1(false, true);
        if (tL_error == null) {
            if (str != null && str2 != null && str3 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", str);
                bundle.putString("phoneHash", str2);
                bundle.putString("code", str3);
                L1(5, true, bundle, false);
                return;
            }
            L1(0, true, null, true);
        } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            A1(ki6.M0(2131745710, null), ki6.M0(2131745754, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            L1(8, true, bundle2, false);
        } else {
            A1(ki6.M0(2131745710, null), tL_error.text);
        }
    }

    public final void x1(String str, String str2, String str3) {
        C1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new jv0(this, str, str2, str3), 10);
    }

    public final void z1(boolean z, boolean z2) {
        de deVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (deVar = this.S) != null) {
            deVar.dismiss();
            this.S = null;
        }
        N1(false, z2, false);
    }

    public no6() {
        super(null);
        this.b = new vwa[19];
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
        this.l0 = new boolean[2];
        this.m0 = new Runnable[2];
        this.n0 = new boolean[2];
    }
}
