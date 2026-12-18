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
import org.telegram.ui.ProxyListActivity;
public final class ut6 extends e implements r18 {
    public static final short F0;
    public int A0;
    public int B0;
    public int C0;
    public boolean D0;
    public kq6 E0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public TLRPC.TL_auth_sentCode M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public plc Q;
    public sx4 R;
    public e29 S;
    public int T;
    public final boolean[] U;
    public ee V;
    public bb1 W;
    public jt6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final r4b[] b;
    public cd9 b0;
    public i93 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public la6 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public it6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public lm3 k0;
    public TextView l0;
    public boolean m0;
    public Dialog n;
    public boolean n0;
    public final boolean[] o0;
    public final Runnable[] p0;
    public final boolean[] q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public Space s0;
    public View t0;
    public boolean u0;
    public t46 v0;
    public boolean w;
    public boolean w0;
    public boolean x;
    public TLRPC.TL_help_termsOfService x0;
    public boolean y;
    public int y0;
    public int z0;

    static {
        short s;
        if (hwa.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        F0 = s;
    }

    public ut6(int i) {
        super(null);
        this.b = new r4b[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static Bundle F1(int i, boolean z) {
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
            pj4.g(e, true);
            return null;
        }
    }

    public static int G0(ut6 ut6Var) {
        return ut6Var.currentAccount;
    }

    public static int I0(ut6 ut6Var) {
        return ut6Var.currentAccount;
    }

    public static void I1(e eVar, String str, re3 re3Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            ee eeVar = alertDialog$Builder.a;
            if (z) {
                eeVar.V = on6.M0(2131745674, null);
                eeVar.X = on6.M0(2131753711, "BannedPhoneNumber");
            } else if (re3Var != null && (list = (List) re3Var.c) != null && !list.isEmpty() && ((c23) re3Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) re3Var.c) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (om8.i(str, false).length() - ((c23) re3Var.b).c.length() < i) {
                    eeVar.V = on6.M0(2131742276, null);
                    eeVar.X = cm.V2(on6.a0("ShortNumberInfo", null, 2131744954, ((c23) re3Var.b).a, (String) re3Var.d));
                } else {
                    eeVar.V = on6.M0(2131745674, null);
                    eeVar.X = on6.M0(2131748864, null);
                }
            } else {
                eeVar.V = on6.M0(2131745674, null);
                eeVar.X = on6.M0(2131748864, null);
            }
            alertDialog$Builder.h(on6.M0(2131753048, "BotHelp"), new wh(str, eVar, z));
            alertDialog$Builder.j(on6.M0(2131747437, "OK"), null);
            eVar.showDialog(eeVar);
        }
    }

    public static void M1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        cm.D3(3.5f, view, null);
        if (z && (view instanceof l98)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            l98 l98Var = (l98) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = l98Var.getAttachedEditText();
            h00 h00Var = new h00(attachedEditText, atomicReference, false, (byte) 5);
            l98Var.a(1.0f);
            yf5 yf5Var = new yf5(l98Var, view, attachedEditText, h00Var, (byte) 16);
            atomicReference.set(yf5Var);
            view.postDelayed(yf5Var, 2000L);
            view.setTag(2131296715, yf5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(h00Var);
            }
        }
    }

    public static void P1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(ny6.m(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(ny6.m(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(ny6.m(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                P1((Bundle) obj, editor, str2);
            }
        }
    }

    public static int s1(ut6 ut6Var) {
        return ut6Var.currentAccount;
    }

    public static void u1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void v1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(j6c.c0(i, 1, -1));
            } else if (i != i2) {
                j6c.F1(background, i, true);
            }
        }
    }

    public static String x1(Exception exc) {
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

    public final boolean A1() {
        if (this.b[this.a].a() && !cm.D1()) {
            return true;
        }
        return false;
    }

    public final void B1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            pj4.b("Resend firebase sms because integrity token = null");
            Q1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new qq6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void C1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, f9a f9aVar) {
        String str2;
        dvd dvdVar = ((ixf) ((eu9) f9aVar.a)).b;
        if (dvdVar == null) {
            str2 = null;
        } else {
            str2 = dvdVar.a;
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
                                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new qq6((byte) 0, this, bundle, auth_sentcode, z), 10);
                            } else if (!optBoolean2) {
                                pj4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                                Q1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            }
                        } else if (!optBoolean2) {
                            pj4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                            Q1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        } else {
                            pj4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                            Q1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        }
                    } catch (JSONException e) {
                        e = e;
                        pj4.g(e, true);
                        pj4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                        Q1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
                    }
                } catch (JSONException e2) {
                    e = e2;
                }
            } else {
                pj4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
                Q1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            }
        } else {
            pj4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            Q1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
        }
    }

    public final void D1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        G1(false, true);
        if (tL_error == null) {
            if (str != null && str2 != null && str3 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", str);
                bundle.putString("phoneHash", str2);
                bundle.putString("code", str3);
                S1(5, true, bundle, false);
                return;
            }
            S1(0, true, null, true);
        } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            H1(on6.M0(2131745674, null), on6.M0(2131745718, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            S1(8, true, bundle2, false);
        } else {
            H1(on6.M0(2131745674, null), tL_error.text);
        }
    }

    public final void E1(String str, String str2, String str3) {
        J1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new xv0(this, str, str2, str3), 10);
    }

    public final void G1(boolean z, boolean z2) {
        ee eeVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        if (this.J == 1 && (eeVar = this.V) != null) {
            eeVar.dismiss();
            this.V = null;
        }
        U1(false, z2, false);
    }

    public final void H1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = str;
            eeVar.X = str2;
            alertDialog$Builder.j(on6.M0(2131747437, "OK"), null);
            showDialog(eeVar);
        }
    }

    public final void J1(int i, boolean z) {
        if (this.J == 1 && i == 0) {
            if (this.V == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                ee eeVar = new ee(3, null, getParentActivity());
                this.V = eeVar;
                eeVar.m0 = false;
                eeVar.show();
                return;
            }
            return;
        }
        this.T = i;
        U1(true, z, false);
    }

    public final void K1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        ep7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        ztc.h(this.currentAccount).b();
        ep7.s1(this.currentAccount).O();
        ztc.h(this.currentAccount).Y = this.H;
        ztc.h(this.currentAccount).v(tL_auth_authorization.user);
        ztc.h(this.currentAccount).u(true);
        sr7 a0 = sr7.a0(this.currentAccount);
        a0.a.b(new tq7(a0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        sr7.a0(this.currentAccount).q1(arrayList, null, true, true);
        ep7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        gz2 r = gz2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new ly2(r, (byte) 0));
        Utilities.d.b(new pm7(ep7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new o2b(q2b.b(this.currentAccount), (byte) 3));
        ep7.s1(this.currentAccount).a3(true);
        ep7.s1(this.currentAccount).p3();
        ep7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = g31.a;
            pj4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = k60.b();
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
            pj4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            ep7 s1 = ep7.s1(this.currentAccount);
            s1.Z1.put(0, true);
            s1.a2.put(0, true);
        }
        l47.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            cm.n3(getParentActivity(), false);
        }
        w1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.u0 = true;
                ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new mc4((byte) 2, z));
                this.u0 = false;
                finishFragment();
                return;
            }
            if (z && z3) {
                mqc mqcVar = new mqc(6, null);
                mqcVar.M = i3;
                mqcVar.N = true;
                presentFragment(mqcVar, true);
            } else {
                Bundle m = xv2.m("afterSignup", z);
                iv6 iv6Var = new iv6();
                iv6Var.B0(m);
                presentFragment(iv6Var, true);
            }
            v18.f(this.currentAccount).k(v18.l0, new Object[0]);
            on6.D0().V0(this.currentAccount, true);
            au9.g0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Y();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Y();
            }
            l4b l4bVar = externalActionActivity.e;
            if (l4bVar != null) {
                l4bVar.setVisibility(0);
            }
        }
    }

    public final void L1() {
        if (this.U[this.N ? 1 : 0]) {
            if (this.Z.getTag() != null) {
                if (getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = on6.M0(2131744356, "StopLoadingTitle");
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131744357, "StopLoading");
                alertDialog$Builder.j(on6.M0(2131742731, "WaitMore"), null);
                alertDialog$Builder.g(on6.M0(2131744365, "Stop"), new mq6(this, (byte) 0));
                showDialog(eeVar);
                return;
            }
            this.b[this.a].h(null);
        }
    }

    public final void N1() {
        int i = this.i0;
        if (i > 0) {
            i--;
            this.i0 = i;
        }
        if (i <= 0 && this.h0) {
            this.h0 = false;
            int i2 = this.a;
            if (i2 == 0) {
                r4b r4bVar = this.b[i2];
                if (r4bVar instanceof tt6) {
                    int i3 = tt6.l0;
                    ((tt6) r4bVar).s();
                }
            }
        }
    }

    public final void O1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.v0 = new t46(this, str, auth_sentcode, (byte) 23);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        y1(bundle, auth_sentcode, true);
    }

    public final void Q1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (!this.w0) {
            return;
        }
        G1(false, true);
        this.w0 = false;
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
        tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_resendCode.flags |= 1;
        tL_auth_resendCode.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new i24(this, bundle, (byte) 19), 10);
    }

    public final void R1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        if (cm.D1()) {
            z = false;
        }
        if (z) {
            cm.w1(this.fragmentView);
            cm.Z2(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(i83.f);
                this.d.addUpdateListener(new lq6(this, (byte) 0));
                this.d.addListener(new uq6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        cm.C2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(ry3.e);
            this.d.addUpdateListener(new lq6(this, (byte) 1));
            this.d.addListener(new uq6(this, (byte) 1));
            this.d.start();
            return;
        }
        this.c.setVisibility(8);
    }

    public final void S1(int i, boolean z, Bundle bundle, boolean z2) {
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
            this.N = true;
            T1(false, z);
            U1(false, z, false);
            this.N = false;
            U1(false, z, false);
            if (!z) {
                T1(true, false);
            }
        } else {
            this.N = false;
            T1(false, z);
            U1(false, z, false);
            if (i != 8) {
                this.N = true;
            }
        }
        r4b[] r4bVarArr = this.b;
        if (z) {
            r4b r4bVar = r4bVarArr[this.a];
            r4b r4bVar2 = r4bVarArr[i];
            this.a = i;
            ImageView imageView = this.Y;
            if (r4bVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            r4bVar2.m(bundle, false);
            setParentActivityTitle(r4bVar2.getHeaderName());
            r4bVar2.j();
            Point point = cm.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            r4bVar2.setX(i4);
            r4bVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new px(this, z3, r4bVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(r4bVar, property, i5), ObjectAnimator.ofFloat(r4bVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            R1(r4bVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.Y;
        if (!r4bVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        r4bVarArr[this.a].setVisibility(8);
        r4bVarArr[this.a].g();
        this.a = i;
        r4bVarArr[i].m(bundle, false);
        r4bVarArr[i].setVisibility(0);
        setParentActivityTitle(r4bVarArr[i].getHeaderName());
        r4bVarArr[i].j();
        R1(r4bVarArr[i].a(), false);
    }

    public final void T1(boolean z, boolean z2) {
        TimeInterpolator timeInterpolator;
        boolean z3 = this.N;
        boolean z4 = !z3 ? 1 : 0;
        boolean[] zArr = this.U;
        if (zArr[z3 ? 1 : 0] != z) {
            AnimatorSet[] animatorSetArr = this.O;
            AnimatorSet animatorSet = animatorSetArr[z3 ? 1 : 0];
            if (animatorSet != null) {
                if (z2) {
                    animatorSet.removeAllListeners();
                }
                animatorSetArr[this.N ? 1 : 0].cancel();
            }
            boolean z5 = this.N;
            zArr[z5 ? 1 : 0] = z;
            if (z2) {
                animatorSetArr[z5 ? 1 : 0] = new AnimatorSet();
                if (!z3) {
                    this.R.e(z, z2);
                }
                animatorSetArr[this.N ? 1 : 0].addListener(new y5(this, z4, z, (byte) 4));
                int i = 150;
                if (!z3) {
                    if (z) {
                        timeInterpolator = cm.F;
                        i = 200;
                    } else {
                        timeInterpolator = cm.G;
                    }
                } else {
                    timeInterpolator = null;
                }
                animatorSetArr[this.N ? 1 : 0].setDuration(i);
                animatorSetArr[this.N ? 1 : 0].setInterpolator(timeInterpolator);
                animatorSetArr[this.N ? 1 : 0].start();
            } else if (!z3) {
                this.R.e(z, z2);
            }
        }
    }

    public final void U1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.o0;
        if (z2 && zArr[this.N ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            cm.f3(new pq6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.N;
        boolean[] zArr2 = this.q0;
        if (!z3 && z4) {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.p0;
                if (z5) {
                    cm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    pq6 pq6Var = new pq6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = pq6Var;
                    cm.g3(pq6Var, 2000L);
                    zArr2[this.N ? 1 : 0] = true;
                    return;
                }
            }
        } else {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        }
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z4) {
            this.R.b.a(z, z2);
            return;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            this.P = new AnimatorSet();
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addListener(new ro4((byte) 11, this, z));
            ofFloat.addUpdateListener(new lq6(this, (byte) 2));
            this.P.playTogether(ofFloat);
            this.P.setDuration(150L);
            this.P.start();
            return;
        }
        RadialProgressView radialProgressView = this.Z;
        if (z) {
            radialProgressView.setVisibility(0);
            this.Z.setScaleX(1.0f);
            this.Z.setScaleY(1.0f);
            this.Z.setAlpha(1.0f);
            return;
        }
        radialProgressView.setTag(null);
        this.Z.setVisibility(4);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setAlpha(0.0f);
    }

    public final boolean V1(View view) {
        if (!A1()) {
            return cm.H3(view);
        }
        return true;
    }

    public final void W1(boolean z, boolean z2) {
        if (z == this.D0) {
            return;
        }
        kq6 kq6Var = this.E0;
        if (kq6Var != null) {
            cm.r(kq6Var);
            this.E0 = null;
        }
        this.D0 = z;
        this.a0.clearAnimation();
        ImageView imageView = this.a0;
        float f = 0.0f;
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = this.a0.animate();
            if (z) {
                f = 1.0f;
            }
            animate.alpha(f).withEndAction(new ytc((byte) 26, this, z)).start();
            return;
        }
        if (!z) {
            i = 8;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.a0;
        if (z) {
            f = 1.0f;
        }
        imageView2.setAlpha(f);
    }

    public final void X1(String str, String str2, String str3) {
        if (this.Z.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131745700, "ResetMyAccountWarningText");
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(2131745702, "ResetMyAccountWarning");
        alertDialog$Builder.j(on6.M0(2131745701, "ResetMyAccountWarningReset"), new ou((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
        showDialog(eeVar);
    }

    public final void Y1() {
        boolean z;
        this.fragmentView.setBackgroundColor(j6c.v0(null, j6c.X5, false));
        ImageView imageView = this.Y;
        int i = j6c.A6;
        int v0 = j6c.v0(null, i, false);
        u1(imageView, v0, this.y0, PorterDuff.Mode.SRC_ATOP);
        this.y0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = j6c.c6;
        int v02 = j6c.v0(null, i2, false);
        v1(imageView2, v02, this.z0);
        this.z0 = v02;
        int v03 = j6c.v0(null, i, false);
        if (v03 != this.A0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.A0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = j6c.v0(null, i2, false);
        v1(imageView3, v04, this.B0);
        this.B0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = j6c.J9;
        radialProgressView.setProgressColor(j6c.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(j6c.v0(null, j6c.I9, false));
        this.Q.setBackgroundColor(j6c.v0(null, i3, false));
        for (r4b r4bVar : this.b) {
            r4bVar.updateColors();
        }
        i93 i93Var = this.c;
        g93 g93Var = i93Var.a;
        int v05 = j6c.v0(null, j6c.A6, false);
        if (v05 != i93Var.s || g93Var.getColorFilter() == null) {
            i93Var.s = v05;
            g93Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = j6c.v0(null, j6c.c6, false);
        int o = lq2.o(v06, 30);
        if (v06 != i93Var.w) {
            z = true;
        } else {
            z = false;
        }
        i93Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = i93Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        j6c.F1(view.getBackground(), v06, false);
                        j6c.F1(view.getBackground(), o, true);
                    }
                } else {
                    i93.a(i4, view);
                }
                if (view instanceof h93) {
                    ((h93) view).updateColors();
                }
            }
            i4++;
        }
        it6 it6Var = this.f0;
        if (it6Var != null) {
            int i5 = it6.J;
            it6Var.b();
        }
    }

    public final void Z1(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.b0 != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.C0 != connectionState || z2) {
                this.C0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                String string = sharedPreferences.getString("proxy_ip", "");
                if (sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i = this.C0;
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
                    this.b0.b(true, z4, z);
                    W1(true, z);
                } else if ((getMessagesController().q3 && !hwa.v1.isEmpty()) || z5) {
                    this.b0.b(true, z4, z);
                    if (this.D0) {
                        return;
                    }
                    kq6 kq6Var = this.E0;
                    if (kq6Var != null) {
                        cm.r(kq6Var);
                    }
                    this.D0 = true;
                    kq6 kq6Var2 = new kq6(this, (byte) 1);
                    this.E0 = kq6Var2;
                    cm.g3(kq6Var2, 5000L);
                } else {
                    W1(false, z);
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
                    pj4.g(e, true);
                }
            }
            if (this.u0) {
                this.t0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.u0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final View createView(Context context) {
        int i;
        Bundle bundle;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        float f;
        float f2;
        float f3;
        View view = this.t0;
        if (view != null) {
            this.fragmentView = view;
            this.t0 = null;
            return view;
        }
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 5));
        this.N = false;
        boolean[] zArr = this.U;
        zArr[0] = true;
        zArr[1] = false;
        bb1 bb1Var = new bb1((byte) 5, context, this);
        this.W = bb1Var;
        bb1Var.setDelegate(new ux0(this, (byte) 1));
        this.fragmentView = this.W;
        kd kdVar = new kd(this, context, (byte) 4);
        kdVar.setFillViewport(true);
        this.W.addView(kdVar, zdf.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c0 = linearLayout;
        linearLayout.setOrientation(1);
        kdVar.addView(this.c0, zdf.x(-1, -2, 51));
        Space space = new Space(context);
        this.s0 = space;
        if (cm.R1()) {
            i = 0;
        } else {
            i = cm.m;
        }
        space.setMinimumHeight(i);
        this.c0.addView(this.s0);
        la6 la6Var = new la6((byte) 2, context, this);
        this.d0 = la6Var;
        this.c0.addView(la6Var, zdf.l(1.0f, -1, 0));
        i93 i93Var = new i93(context);
        this.c = i93Var;
        i93Var.setViewToFindFocus(this.d0);
        this.c0.addView(this.c, zdf.o(-1, 230));
        tt6 tt6Var = new tt6(this, context);
        r4b[] r4bVarArr = this.b;
        r4bVarArr[0] = tt6Var;
        r4bVarArr[1] = new ys6(this, context, 1);
        r4bVarArr[2] = new ys6(this, context, 2);
        r4bVarArr[3] = new ys6(this, context, 3);
        r4bVarArr[4] = new ys6(this, context, 4);
        r4bVarArr[5] = new fs6(this, context);
        r4bVarArr[6] = new nr6(this, context);
        r4bVarArr[7] = new yr6(this, context);
        r4bVarArr[8] = new gs6(this, context);
        r4bVarArr[9] = new kr6(this, context, 0);
        r4bVarArr[10] = new kr6(this, context, 1);
        r4bVarArr[11] = new ys6(this, context, 11);
        r4bVarArr[12] = new is6(this, context);
        r4bVarArr[13] = new fr6(this, context, true);
        r4bVarArr[14] = new fr6(this, context, false);
        r4bVarArr[15] = new ys6(this, context, 15);
        r4bVarArr[16] = new ur6(this, context, 16);
        r4bVarArr[17] = new ur6(this, context, 17);
        int i6 = 18;
        r4bVarArr[18] = new dt6(this, context);
        int i7 = 0;
        while (i7 < r4bVarArr.length) {
            r4b r4bVar = r4bVarArr[i7];
            if (i7 == 0) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            r4bVar.setVisibility(i5);
            if (i7 != i6) {
                z3 = true;
            } else {
                z3 = false;
            }
            la6 la6Var2 = this.d0;
            r4b r4bVar2 = r4bVarArr[i7];
            if (cm.R1()) {
                f = 26.0f;
            } else {
                f = 18.0f;
            }
            if (z3) {
                f2 = 30.0f;
            } else {
                f2 = 0.0f;
            }
            if (cm.R1()) {
                f3 = 26.0f;
            } else {
                f3 = 18.0f;
            }
            la6Var2.addView(r4bVar2, zdf.d(-1, -1.0f, 17, f, f2, f3, 0.0f));
            i7++;
            i6 = 18;
        }
        if (this.J == 0) {
            bundle = F1(this.currentAccount, this.y);
        } else {
            bundle = null;
        }
        if (bundle != null && ((i4 = bundle.getInt("currentViewNum", 0)) < 0 || i4 >= r4bVarArr.length)) {
            bundle = null;
        }
        if (bundle != null) {
            this.a = bundle.getInt("currentViewNum", 0);
            if (bundle.getInt("syncContacts", 1) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.H = z2;
            int i8 = this.a;
            if (i8 >= 1 && i8 <= 4) {
                int i9 = bundle.getInt("open");
                if (i9 != 0 && Math.abs((System.currentTimeMillis() / 1000) - i9) >= 86400) {
                    this.a = 0;
                    w1();
                    bundle = null;
                }
            } else if (i8 == 6) {
                if (((nr6) r4bVarArr[6]).n == null) {
                    this.a = 0;
                    w1();
                    bundle = null;
                }
            } else if (i8 == 7 && ((yr6) r4bVarArr[7]).h == null) {
                this.a = 0;
                w1();
                bundle = null;
            }
        }
        sx4 sx4Var = new sx4(this.resourceProvider, context, false);
        this.R = sx4Var;
        sx4Var.e(zArr[0], false);
        this.S = new e29(this.R);
        bb1 bb1Var2 = this.W;
        sx4 sx4Var2 = this.R;
        if (on6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        bb1Var2.addView(sx4Var2, zdf.d(56, 56.0f, i2 | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.R.setOnClickListener(new View.OnClickListener(this) {
            public final ut6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ut6 ut6Var = this.b;
                switch (b) {
                    case 0:
                        ut6Var.L1();
                        return;
                    case 1:
                        if (ut6Var.onBackPressed(true)) {
                            ut6Var.finishFragment();
                            return;
                        }
                        return;
                    case 2:
                        lm3 lm3Var = ut6Var.k0;
                        if (lm3Var != null) {
                            lm3Var.run();
                        }
                        ut6Var.finishFragment();
                        return;
                    default:
                        ut6Var.presentFragment(new ProxyListActivity());
                        return;
                }
            }
        });
        ((j7b) this.S.c).b(new z20(this, (byte) 6));
        ImageView imageView = new ImageView(context);
        this.Y = imageView;
        imageView.setImageResource(2131231248);
        this.Y.setOnClickListener(new View.OnClickListener(this) {
            public final ut6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ut6 ut6Var = this.b;
                switch (b) {
                    case 0:
                        ut6Var.L1();
                        return;
                    case 1:
                        if (ut6Var.onBackPressed(true)) {
                            ut6Var.finishFragment();
                            return;
                        }
                        return;
                    case 2:
                        lm3 lm3Var = ut6Var.k0;
                        if (lm3Var != null) {
                            lm3Var.run();
                        }
                        ut6Var.finishFragment();
                        return;
                    default:
                        ut6Var.presentFragment(new ProxyListActivity());
                        return;
                }
            }
        });
        this.Y.setContentDescription(on6.M0(2131754874, null));
        int M = cm.M(4.0f);
        this.Y.setPadding(M, M, M, M);
        this.W.addView(this.Y, zdf.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.k0 != null && !this.m0 && this.n0) {
            TextView textView = new TextView(context);
            this.l0 = textView;
            textView.setGravity(19);
            this.l0.setTextSize(1, 15.0f);
            this.l0.setLineSpacing(cm.M(2.0f), 1.0f);
            this.l0.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
            this.l0.setText(on6.M0(2131742236, null));
            m7c.X(this.l0, j6c.k6, null);
            this.W.addView(this.l0, zdf.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
            this.l0.setOnClickListener(new View.OnClickListener(this) {
                public final ut6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ut6 ut6Var = this.b;
                    switch (b) {
                        case 0:
                            ut6Var.L1();
                            return;
                        case 1:
                            if (ut6Var.onBackPressed(true)) {
                                ut6Var.finishFragment();
                                return;
                            }
                            return;
                        case 2:
                            lm3 lm3Var = ut6Var.k0;
                            if (lm3Var != null) {
                                lm3Var.run();
                            }
                            ut6Var.finishFragment();
                            return;
                        default:
                            ut6Var.presentFragment(new ProxyListActivity());
                            return;
                    }
                }
            });
        }
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        cd9 cd9Var = new cd9(context);
        this.b0 = cd9Var;
        imageView2.setImageDrawable(cd9Var);
        this.a0.setOnClickListener(new View.OnClickListener(this) {
            public final ut6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ut6 ut6Var = this.b;
                switch (b) {
                    case 0:
                        ut6Var.L1();
                        return;
                    case 1:
                        if (ut6Var.onBackPressed(true)) {
                            ut6Var.finishFragment();
                            return;
                        }
                        return;
                    case 2:
                        lm3 lm3Var = ut6Var.k0;
                        if (lm3Var != null) {
                            lm3Var.run();
                        }
                        ut6Var.finishFragment();
                        return;
                    default:
                        ut6Var.presentFragment(new ProxyListActivity());
                        return;
                }
            }
        });
        this.a0.setAlpha(0.0f);
        this.a0.setVisibility(8);
        this.W.addView(this.a0, zdf.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        Z1(false, true);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.Z = radialProgressView;
        radialProgressView.setSize(cm.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.W.addView(this.Z, zdf.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        plc plcVar = new plc(context);
        this.Q = plcVar;
        plcVar.setTransformType(0);
        this.Q.setProgress(1.0f);
        this.Q.setDrawBackground(false);
        this.R.setContentDescription(on6.M0(2131751313, null));
        this.R.addView(this.Q, zdf.e(56, 56, 17));
        this.R.a(this.Q);
        if (bundle != null) {
            this.f = true;
        }
        for (int i10 = 0; i10 < r4bVarArr.length; i10++) {
            r4b r4bVar3 = r4bVarArr[i10];
            if (bundle != null) {
                if (i10 >= 1 && i10 <= 4) {
                    if (i10 == this.a) {
                        r4bVar3.k(bundle);
                    }
                } else {
                    r4bVar3.k(bundle);
                }
            }
            if (this.a == i10) {
                ImageView imageView3 = this.Y;
                if (!r4bVar3.b() && !this.y && this.J != 2) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                imageView3.setVisibility(i3);
                r4bVar3.setVisibility(0);
                r4bVar3.j();
                R1(r4bVar3.a(), false);
                this.N = false;
                if (i10 != 0 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 10 && i10 != 12) {
                    z = false;
                } else {
                    z = true;
                }
                T1(z, false);
                if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                    this.N = true;
                }
            } else if (r4bVar3.getVisibility() != 8) {
                r4bVar3.setVisibility(8);
                r4bVar3.g();
            }
        }
        this.f = false;
        Y1();
        if (this.J == 1) {
            y1(this.L, this.M, false);
        }
        t46 t46Var = this.v0;
        if (t46Var != null) {
            this.v0 = null;
            t46Var.run();
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V1) {
            Z1(true, false);
        } else if (i == v18.u1 && this.n0) {
            ep7 messagesController = getMessagesController();
            if (!messagesController.A3.contains("SETUP_LOGIN_EMAIL") && !messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 9), j6c.A6, j6c.x6, j6c.B6, j6c.c6, j6c.J9, j6c.I9, j6c.e6, j6c.f6, j6c.C6, j6c.k7, j6c.s6, j6c.c7, j6c.k6, j6c.Fi, j6c.K9, j6c.j7, j6c.D6, j6c.S6, j6c.Q6, j6c.R6, j6c.b5, j6c.k5, j6c.d5);
    }

    @Override
    public final boolean isLightStatusBar() {
        if (lq2.h(j6c.v0(null, j6c.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.n0;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        fs6 fs6Var = (fs6) this.b[5];
        if (fs6Var != null) {
            fs6Var.Q.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            r4b[] r4bVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (r4b r4bVar : r4bVarArr) {
                        if (r4bVar != null) {
                            r4bVar.e();
                        }
                    }
                    w1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    r4bVarArr[i].c(true);
                    S1(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((fs6) r4bVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            r4bVarArr[i].c(true);
                            S1(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            r4bVarArr[i].c(true);
                            S1(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            r4bVarArr[i].c(true);
                            S1(12, true, null, true);
                            return false;
                        }
                    } else if (z && r4bVarArr[i].c(true)) {
                        S1(0, true, null, true);
                        return false;
                    }
                } else if (z && r4bVarArr[i].c(false)) {
                    S1(0, true, null, true);
                    return false;
                }
            } else if (z) {
                r4bVarArr[i].c(true);
                S1(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        R1(this.b[this.a].a(), false);
        it6 it6Var = this.f0;
        if (it6Var != null) {
            int i = it6.J;
            it6Var.a();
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
                cm.g3(new kq6(this, (byte) 0), 200L);
                this.i0++;
                try {
                    getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                } catch (Exception unused2) {
                    N1();
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.V1);
        getNotificationCenter().b(this, v18.u1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            r4b[] r4bVarArr = this.b;
            if (i >= r4bVarArr.length) {
                break;
            }
            r4b r4bVar = r4bVarArr[i];
            if (r4bVar != null) {
                r4bVar.e();
            }
            i++;
        }
        ee eeVar = this.V;
        if (eeVar != null) {
            eeVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                cm.r(runnable);
            }
        }
        getNotificationCenter().n(this, v18.V1);
        getNotificationCenter().n(this, v18.u1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        cm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            N1();
        } else if (strArr.length != 0 && iArr.length != 0) {
            if (iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            r4b[] r4bVarArr = this.b;
            if (i == 6) {
                this.w = false;
                int i2 = this.a;
                if (i2 == 0) {
                    r4b r4bVar = r4bVarArr[i2];
                    ((tt6) r4bVar).R = true;
                    r4bVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i3 = this.a;
                if (i3 == 0) {
                    ((tt6) r4bVarArr[i3]).p();
                }
                N1();
            } else if (i == 20) {
                if (z) {
                    ((fs6) r4bVarArr[5]).Q.l();
                }
            } else if (i == 151 && z) {
                fs6 fs6Var = (fs6) r4bVarArr[5];
                fs6Var.post(new tq6(fs6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        r4b r4bVar;
        int i;
        r4b[] r4bVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        cm.Y2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                r4b r4bVar2 = r4bVarArr[i2];
                if ((r4bVar2 instanceof ys6) && (i = ((ys6) r4bVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    r4bVarArr[this.a].c(true);
                    S1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (r4bVar = r4bVarArr[i3]) != null) {
            r4bVar.j();
        }
        if (A1()) {
            cm.w1(this.fragmentView);
            cm.Z2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < r4bVarArr.length) {
            r4bVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.Y != null && this.b0 != null && this.a0 != null && this.Z != null && this.R != null && this.Q != null && this.c != null) {
                for (r4b r4bVar : this.b) {
                    if (r4bVar == null) {
                        return;
                    }
                }
                Y1();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.H ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                r4b r4bVar = this.b[i];
                if (r4bVar != null) {
                    r4bVar.l(bundle2);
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
            P1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void w1() {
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

    public final void y1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            S1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.w0) {
            if (b.b.hasServices()) {
                TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
                J1(0, true);
                this.w0 = true;
                String string = bundle.getString("phoneFormated");
                if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                    pj4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new nq6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final ut6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                            Bundle bundle2 = bundle;
                            ut6 ut6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + ut6.x1(exc);
                                    pj4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    ut6Var.Q1(bundle2, auth_sentcode2, str2);
                                    return;
                                default:
                                    pj4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + ut6.x1(exc);
                                    pj4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    ut6Var.Q1(bundle2, auth_sentcode2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                ta5 ta5Var = new ta5(a.b, e9a.a, (yo) null, new en2((byte) 14));
                byte[] bArr = auth_sentcode.type.nonce;
                String str2 = g31.f;
                esd esdVar = ta5Var.i;
                rqe rqeVar = new rqe(esdVar, bArr, str2);
                esdVar.b.d(0, rqeVar);
                g2e.a(rqeVar, new grd(new Object(), (byte) 2)).addOnSuccessListener(new nq6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final ut6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        ut6 ut6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + ut6.x1(exc);
                                pj4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                ut6Var.Q1(bundle2, auth_sentcode2, str22);
                                return;
                            default:
                                pj4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + ut6.x1(exc);
                                pj4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                ut6Var.Q1(bundle2, auth_sentcode2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            pj4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            Q1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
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
            S1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = g31.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", auth_sentcode.type.length);
            S1(4, z, bundle, false);
        } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            S1(3, z, bundle, false);
        } else if (!(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) && !(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
                bundle.putInt("type", 15);
                bundle.putString("url", auth_sentcode.type.url);
                bundle.putInt("length", auth_sentcode.type.length);
                S1(15, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
                bundle.putInt("type", 11);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putString("prefix", auth_sentcode.type.prefix);
                S1(11, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                S1(12, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
                bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
                S1(14, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                String str3 = auth_sentcodetype2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                S1(16, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                String str4 = auth_sentcodetype2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                S1(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            S1(2, z, bundle, false);
        }
    }

    public final HashSet z1() {
        List<SubscriptionInfo> list;
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
            pj4.g(e2, true);
        }
        return hashSet;
    }

    public ut6() {
        super(null);
        this.b = new r4b[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
    }
}
