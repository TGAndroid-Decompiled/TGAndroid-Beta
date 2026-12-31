package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class tl6 extends e implements ss7 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public ji6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public ahd M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public m9f Q;
    public ds4 R;
    public c27 S;
    public int T;
    public final boolean[] U;
    public bf V;
    public ca1 W;
    public jl6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final iqa[] b;
    public b29 b0;
    public s53 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public ju5 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public il6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public xi3 k0;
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
    public boolean v0;
    public boolean w;
    public vv5 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public okd y0;
    public int z0;

    static {
        short s;
        if (oia.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        G0 = s;
    }

    public tl6(int i) {
        super(null);
        this.b = new iqa[19];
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

    public static int A1(tl6 tl6Var) {
        return tl6Var.currentAccount;
    }

    public static void B1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void C1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(ave.d0(i, 1, -1));
            } else if (i != i2) {
                ave.G1(background, i, true);
            }
        }
    }

    public static String E1(Exception exc) {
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

    public static int N0(tl6 tl6Var) {
        return tl6Var.currentAccount;
    }

    public static Bundle N1(int i, boolean z) {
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
            qe4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, oh2 oh2Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            bf bfVar = alertDialog$Builder.a;
            if (z) {
                bfVar.V = rf6.M0(2131745599, null);
                bfVar.X = rf6.M0(2131753679, "BannedPhoneNumber");
            } else if (oh2Var != null && (list = (List) oh2Var.c) != null && !list.isEmpty() && ((oy2) oh2Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) oh2Var.c) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (oc8.i(str, false).length() - ((oy2) oh2Var.b).c.length() < i) {
                    bfVar.V = rf6.M0(2131742166, null);
                    bfVar.X = pm.X2(rf6.a0("ShortNumberInfo", null, 2131744879, ((oy2) oh2Var.b).a, (String) oh2Var.d));
                } else {
                    bfVar.V = rf6.M0(2131745599, null);
                    bfVar.X = rf6.M0(2131748821, null);
                }
            } else {
                bfVar.V = rf6.M0(2131745599, null);
                bfVar.X = rf6.M0(2131748821, null);
            }
            alertDialog$Builder.h(rf6.M0(2131753016, "BotHelp"), new li(str, eVar, z));
            alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
            eVar.showDialog(bfVar);
        }
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pm.F3(3.5f, view, null);
        if (z && (view instanceof m08)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            m08 m08Var = (m08) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = m08Var.getAttachedEditText();
            m00 m00Var = new m00(attachedEditText, atomicReference, false, (byte) 5);
            m08Var.a(1.0f);
            tb5 tb5Var = new tb5(m08Var, view, attachedEditText, m00Var, (byte) 15);
            atomicReference.set(tb5Var);
            view.postDelayed(tb5Var, 2000L);
            view.setTag(2131296715, tb5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(m00Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(zo6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(zo6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(zo6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                X1((Bundle) obj, editor, str2);
            }
        }
    }

    public final void D1() {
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

    public final void F1(final Bundle bundle, final ngd ngdVar, boolean z) {
        if (ngdVar instanceof bhd) {
            bhd bhdVar = (bhd) ngdVar;
            bundle.putString("product", bhdVar.store_product);
            bundle.putString("phoneHash", bhdVar.phone_code_hash);
            bundle.putString("support_email_address", bhdVar.support_email_address);
            bundle.putString("support_email_subject", bhdVar.support_email_subject);
            bundle.putString("currency", bhdVar.currency);
            bundle.putInt("premium_days", bhdVar.premium_days);
            bundle.putLong("amount", bhdVar.amount);
            a2(18, true, bundle, true);
            return;
        }
        ogd ogdVar = ngdVar.type;
        if ((ogdVar instanceof sgd) && !ogdVar.verifiedFirebase && !this.x0) {
            if (b.b.hasServices()) {
                sgd sgdVar = (sgd) ngdVar.type;
                R1(0, true);
                this.x0 = true;
                String string = bundle.getString("phoneFormated");
                if (sgdVar.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(sgdVar.play_integrity_nonce, 8));
                    qe4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(sgdVar.play_integrity_project_id).build()).addOnSuccessListener(new li6(this, bundle, ngdVar, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final tl6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            ngd ngdVar2 = ngdVar;
                            Bundle bundle2 = bundle;
                            tl6 tl6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + tl6.E1(exc);
                                    qe4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    tl6Var.Y1(bundle2, ngdVar2, str2);
                                    return;
                                default:
                                    qe4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + tl6.E1(exc);
                                    qe4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    tl6Var.Y1(bundle2, ngdVar2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                z45 z45Var = new z45(a.b, qw9.a, (lp) null, new yj2((byte) 14));
                byte[] bArr = ngdVar.type.nonce;
                String str2 = n21.f;
                rfg rfgVar = z45Var.i;
                ceh cehVar = new ceh(rfgVar, bArr, str2);
                rfgVar.b.d(0, cehVar);
                zpg.a(cehVar, new w6b(new Object(), (byte) 12)).addOnSuccessListener(new li6(this, string, ngdVar, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final tl6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        ngd ngdVar2 = ngdVar;
                        Bundle bundle2 = bundle;
                        tl6 tl6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + tl6.E1(exc);
                                qe4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                tl6Var.Y1(bundle2, ngdVar2, str22);
                                return;
                            default:
                                qe4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + tl6.E1(exc);
                                qe4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                tl6Var.Y1(bundle2, ngdVar2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            qe4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            Y1(bundle, ngdVar, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
            return;
        }
        bundle.putString("phoneHash", ngdVar.phone_code_hash);
        igd igdVar = ngdVar.next_type;
        if (igdVar == igd.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (igdVar == igd.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (igdVar == igd.codeTypeSms) {
            bundle.putInt("nextType", 2);
        } else if (igdVar == igd.codeTypeMissedCall) {
            bundle.putInt("nextType", 11);
        } else if (igdVar == igd.codeTypeFragmentSms) {
            bundle.putInt("nextType", 15);
        }
        if (ngdVar.type instanceof pgd) {
            bundle.putInt("type", 1);
            bundle.putInt("length", ngdVar.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = ngdVar.timeout;
        if (i == 0) {
            boolean z2 = n21.a;
            i = 60;
            ngdVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        ogd ogdVar2 = ngdVar.type;
        if (ogdVar2 instanceof qgd) {
            bundle.putInt("type", 4);
            bundle.putInt("length", ngdVar.type.length);
            a2(4, z, bundle, false);
        } else if (ogdVar2 instanceof tgd) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", ngdVar.type.pattern);
            a2(3, z, bundle, false);
        } else if (!(ogdVar2 instanceof xgd) && !(ogdVar2 instanceof sgd)) {
            if (ogdVar2 instanceof ugd) {
                bundle.putInt("type", 15);
                bundle.putString("url", ngdVar.type.url);
                bundle.putInt("length", ngdVar.type.length);
                a2(15, z, bundle, false);
            } else if (ogdVar2 instanceof vgd) {
                bundle.putInt("type", 11);
                bundle.putInt("length", ngdVar.type.length);
                bundle.putString("prefix", ngdVar.type.prefix);
                a2(11, z, bundle, false);
            } else if (ogdVar2 instanceof wgd) {
                bundle.putBoolean("googleSignInAllowed", ogdVar2.google_signin_allowed);
                a2(12, z, bundle, false);
            } else if (ogdVar2 instanceof rgd) {
                bundle.putBoolean("googleSignInAllowed", ogdVar2.google_signin_allowed);
                bundle.putString("emailPattern", ngdVar.type.email_pattern);
                bundle.putInt("length", ngdVar.type.length);
                bundle.putInt("nextPhoneLoginDate", ngdVar.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", ngdVar.type.reset_available_period);
                bundle.putInt("resetPendingDate", ngdVar.type.reset_pending_date);
                a2(14, z, bundle, false);
            } else if (ogdVar2 instanceof zgd) {
                String str3 = ogdVar2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                a2(16, z, bundle, false);
            } else if (ogdVar2 instanceof ygd) {
                String str4 = ogdVar2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                a2(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", ngdVar.type.length);
            bundle.putBoolean("firebase", ngdVar.type instanceof sgd);
            a2(2, z, bundle, false);
        }
    }

    public final HashSet G1() {
        List<SubscriptionInfo> list;
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
            qe4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        if (this.b[this.a].a() && !pm.E1()) {
            return true;
        }
        return false;
    }

    public final boolean I1() {
        if (this.J == 4 && !getConnectionsManager().isTestBackend()) {
            return true;
        }
        return false;
    }

    public final void J1(Bundle bundle, ngd ngdVar, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            qe4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, ngdVar, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        tLMethod.phone_code_hash = ngdVar.phone_code_hash;
        tLMethod.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pi6((byte) 0, this, ngdVar, bundle, z), 10);
    }

    public final void K1(String str, ngd ngdVar, Bundle bundle, boolean z, rw9 rw9Var) {
        String str2;
        tl6 tl6Var;
        boolean optBoolean;
        boolean optBoolean2;
        oig oigVar = ((pki) ((qi9) rw9Var.a)).b;
        if (oigVar == null) {
            str2 = null;
        } else {
            str2 = oigVar.a;
        }
        if (str2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = str;
            tLMethod.phone_code_hash = ngdVar.phone_code_hash;
            tLMethod.safety_net_token = str2;
            String[] split = str2.split("\\.");
            if (split.length > 0) {
                try {
                    tl6Var = null;
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
                    optBoolean = jSONObject.optBoolean("basicIntegrity");
                    optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
                } catch (JSONException e) {
                    e = e;
                    tl6Var = this;
                }
                try {
                    if (optBoolean) {
                        if (optBoolean2) {
                            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pi6((byte) 1, this, ngdVar, bundle, z), 10);
                            return;
                        } else if (!optBoolean2) {
                            qe4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                            Y1(bundle, ngdVar, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            return;
                        } else {
                            return;
                        }
                    } else if (!optBoolean2) {
                        qe4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        Y1(bundle, ngdVar, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    } else {
                        qe4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        Y1(bundle, ngdVar, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    }
                } catch (JSONException e2) {
                    e = e2;
                    qe4.g(e, true);
                    qe4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                    tl6Var.Y1(bundle, ngdVar, "SAFETYNET_JSON_EXCEPTION");
                    return;
                }
            }
            qe4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, ngdVar, "SAFETYNET_CANT_SPLIT");
            return;
        }
        qe4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
        Y1(bundle, ngdVar, "SAFETYNET_NULL_JWS");
    }

    public final void L1(jxb jxbVar, String str, String str2, String str3) {
        O1(false, true);
        if (jxbVar == null) {
            if (str != null && str2 != null && str3 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", str);
                bundle.putString("phoneHash", str2);
                bundle.putString("code", str3);
                a2(5, true, bundle, false);
                return;
            }
            a2(0, true, null, true);
        } else if (jxbVar.text.equals("2FA_RECENT_CONFIRM")) {
            P1(rf6.M0(2131745599, null), rf6.M0(2131745643, "ResetAccountCancelledAlert"));
        } else if (jxbVar.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.A(jxbVar.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            a2(8, true, bundle2, false);
        } else {
            P1(rf6.M0(2131745599, null), jxbVar.text);
        }
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gv0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        bf bfVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (bfVar = this.V) != null) {
            bfVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = str;
            bfVar.X = str2;
            alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
            showDialog(bfVar);
        }
    }

    public final void R1(int i, boolean z) {
        byte b = this.J;
        if ((b == 1 || b == 4) && i == 0) {
            if (this.V == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                bf bfVar = new bf(3, null, getParentActivity());
                this.V = bfVar;
                bfVar.m0 = false;
                bfVar.show();
                return;
            }
            return;
        }
        this.T = i;
        c2(true, z, false);
    }

    public final void S1(fgd fgdVar, boolean z) {
        gg7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(fgdVar.user.id);
        zhf.h(this.currentAccount).b();
        gg7.w1(this.currentAccount).O();
        zhf.h(this.currentAccount).Y = this.H;
        zhf.h(this.currentAccount).v(fgdVar.user);
        zhf.h(this.currentAccount).u(true);
        wi7 c0 = wi7.c0(this.currentAccount);
        c0.a.b(new wh7(c0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(fgdVar.user);
        wi7.c0(this.currentAccount).s1(arrayList, null, true, true);
        gg7.w1(this.currentAccount).n4(fgdVar.user, false, false);
        uv2 r = uv2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new yu2(r, (byte) 0));
        Utilities.d.b(new je7(gg7.w1(this.currentAccount), (byte) 5));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        hoa n = hoa.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new ui3(n, j, z, z2, str, i));
        gg7.w1(this.currentAccount).c3(true);
        gg7.w1(this.currentAccount).s3();
        gg7.w1(this.currentAccount).K(false);
        byte[] bArr = fgdVar.future_auth_token;
        if (bArr != null) {
            boolean z3 = n21.a;
            qe4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = z1h.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, fgdVar);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((fgd) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((fgd) arrayList2.get(i3)).getObjectSize());
                    ((fgd) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            qe4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            gg7 w1 = gg7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        cw6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = fgdVar.setup_password_required;
        int i4 = fgdVar.otherwise_relogin_days;
        if (getParentActivity() != null) {
            pm.p3(getParentActivity(), false);
        }
        D1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.u0 = true;
                ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new v74((byte) 2, z));
                this.u0 = false;
                finishFragment();
                return;
            }
            if (z && z4) {
                nef nefVar = new nef(6, null);
                nefVar.M = i4;
                nefVar.N = true;
                presentFragment(nefVar, true);
            } else {
                Bundle m = os2.m("afterSignup", z);
                hn6 hn6Var = new hn6();
                hn6Var.A0(m);
                presentFragment(hn6Var, true);
            }
            ws7.f(this.currentAccount).k(ws7.l0, new Object[0]);
            rf6.D0().V0(this.currentAccount, true);
            mi9.e0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Z();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Z();
            }
            cqa cqaVar = externalActionActivity.e;
            if (cqaVar != null) {
                cqaVar.setVisibility(0);
            }
        }
    }

    public final void T1() {
        if (this.U[this.N ? 1 : 0]) {
            if (this.Z.getTag() != null) {
                if (getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131744250, "StopLoadingTitle");
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131744251, "StopLoading");
                alertDialog$Builder.j(rf6.M0(2131742621, "WaitMore"), null);
                alertDialog$Builder.g(rf6.M0(2131744259, "Stop"), new ni6(this, (byte) 0));
                showDialog(bfVar);
                return;
            }
            this.b[this.a].h(null);
        }
    }

    public final void V1() {
        int i = this.i0;
        if (i > 0) {
            i--;
            this.i0 = i;
        }
        if (i <= 0 && this.h0) {
            this.h0 = false;
            int i2 = this.a;
            if (i2 == 0) {
                iqa iqaVar = this.b[i2];
                if (iqaVar instanceof sl6) {
                    int i3 = sl6.o0;
                    ((sl6) iqaVar).s();
                }
            }
        }
    }

    public final void W1(String str, ngd ngdVar) {
        if (this.fragmentView == null) {
            this.w0 = new vv5(this, str, ngdVar, (byte) 26);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, ngdVar, true);
    }

    public final void Y1(Bundle bundle, ngd ngdVar, String str) {
        if (!this.x0) {
            return;
        }
        O1(false, true);
        this.x0 = false;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = bundle.getString("phoneFormated");
        tLMethod.phone_code_hash = ngdVar.phone_code_hash;
        tLMethod.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sy3(this, bundle, (byte) 20), 10);
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        if (pm.E1()) {
            z = false;
        }
        if (z) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(t43.f);
                this.d.addUpdateListener(new ki6(this, (byte) 0));
                this.d.addListener(new ti6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        pm.D2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(dv3.e);
            this.d.addUpdateListener(new ki6(this, (byte) 1));
            this.d.addListener(new ti6(this, (byte) 1));
            this.d.start();
            return;
        }
        this.c.setVisibility(8);
    }

    public final void a2(int i, boolean z, Bundle bundle, boolean z2) {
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
            b2(false, z);
            c2(false, z, false);
            this.N = false;
            c2(false, z, false);
            if (!z) {
                b2(true, false);
            }
        } else {
            this.N = false;
            b2(false, z);
            c2(false, z, false);
            if (i != 8) {
                this.N = true;
            }
        }
        iqa[] iqaVarArr = this.b;
        if (z) {
            iqa iqaVar = iqaVarArr[this.a];
            iqa iqaVar2 = iqaVarArr[i];
            this.a = i;
            ImageView imageView = this.Y;
            if (iqaVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            iqaVar2.m(bundle, false);
            setParentActivityTitle(iqaVar2.getHeaderName());
            iqaVar2.j();
            Point point = pm.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            iqaVar2.setX(i4);
            iqaVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new ux(this, z3, iqaVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(iqaVar, property, i5), ObjectAnimator.ofFloat(iqaVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            Z1(iqaVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.Y;
        if (!iqaVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        iqaVarArr[this.a].setVisibility(8);
        iqaVarArr[this.a].g();
        this.a = i;
        iqaVarArr[i].m(bundle, false);
        iqaVarArr[i].setVisibility(0);
        setParentActivityTitle(iqaVarArr[i].getHeaderName());
        iqaVarArr[i].j();
        Z1(iqaVarArr[i].a(), false);
    }

    public final void b2(boolean z, boolean z2) {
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
                animatorSetArr[this.N ? 1 : 0].addListener(new z5(this, z4, z, (byte) 4));
                int i = 150;
                if (!z3) {
                    if (z) {
                        timeInterpolator = pm.F;
                        i = 200;
                    } else {
                        timeInterpolator = pm.G;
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

    public final void c2(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.o0;
        if (z2 && zArr[this.N ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(new oi6(this, z, z2, z3));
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
                    pm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    oi6 oi6Var = new oi6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = oi6Var;
                    pm.i3(oi6Var, 2000L);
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
            ofFloat.addListener(new ij4(this, z, (byte) 11));
            ofFloat.addUpdateListener(new ki6(this, (byte) 2));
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
                    qe4.g(e, true);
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
                    qe4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl6.createView(android.content.Context):android.view.View");
    }

    public final boolean d2(View view) {
        if (!H1()) {
            return pm.J3(view);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V1) {
            h2(true, false);
        } else if (i == ws7.u1 && this.n0) {
            gg7 messagesController = getMessagesController();
            if (!messagesController.A3.contains("SETUP_LOGIN_EMAIL") && !messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        ji6 ji6Var = this.F0;
        if (ji6Var != null) {
            pm.r(ji6Var);
            this.F0 = null;
        }
        this.E0 = z;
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
            animate.alpha(f).withEndAction(new yhf(this, z, (byte) 27)).start();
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

    public final void f2(String str, String str2, String str3) {
        if (this.Z.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131745625, "ResetMyAccountWarningText");
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = rf6.M0(2131745627, "ResetMyAccountWarning");
        alertDialog$Builder.j(rf6.M0(2131745626, "ResetMyAccountWarningReset"), new zu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
        showDialog(bfVar);
    }

    public final void g2() {
        boolean z;
        this.fragmentView.setBackgroundColor(ave.v0(null, ave.X5, false));
        ImageView imageView = this.Y;
        int i = ave.A6;
        int v0 = ave.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = ave.c6;
        int v02 = ave.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = ave.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = ave.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = ave.J9;
        radialProgressView.setProgressColor(ave.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(ave.v0(null, ave.I9, false));
        this.Q.setBackgroundColor(ave.v0(null, i3, false));
        for (iqa iqaVar : this.b) {
            iqaVar.updateColors();
        }
        s53 s53Var = this.c;
        q53 q53Var = s53Var.a;
        int v05 = ave.v0(null, ave.A6, false);
        if (v05 != s53Var.s || q53Var.getColorFilter() == null) {
            s53Var.s = v05;
            q53Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = ave.v0(null, ave.c6, false);
        int p = en2.p(v06, 30);
        if (v06 != s53Var.w) {
            z = true;
        } else {
            z = false;
        }
        s53Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = s53Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        ave.G1(view.getBackground(), v06, false);
                        ave.G1(view.getBackground(), p, true);
                    }
                } else {
                    s53.a(i4, view);
                }
                if (view instanceof r53) {
                    ((r53) view).updateColors();
                }
            }
            i4++;
        }
        il6 il6Var = this.f0;
        if (il6Var != null) {
            int i5 = il6.J;
            il6Var.b();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 9), ave.A6, ave.x6, ave.B6, ave.c6, ave.J9, ave.I9, ave.e6, ave.f6, ave.C6, ave.k7, ave.s6, ave.c7, ave.k6, ave.Fi, ave.K9, ave.j7, ave.D6, ave.S6, ave.Q6, ave.R6, ave.b5, ave.k5, ave.d5);
    }

    public final void h2(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.b0 != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.D0 != connectionState || z2) {
                this.D0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                String string = sharedPreferences.getString("proxy_ip", "");
                if (sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(string)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i = this.D0;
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
                    e2(true, z);
                } else if ((getMessagesController().q3 && !oia.v1.isEmpty()) || z5) {
                    this.b0.b(true, z4, z);
                    if (this.E0) {
                        return;
                    }
                    ji6 ji6Var = this.F0;
                    if (ji6Var != null) {
                        pm.r(ji6Var);
                    }
                    this.E0 = true;
                    ji6 ji6Var2 = new ji6(this, (byte) 1);
                    this.F0 = ji6Var2;
                    pm.i3(ji6Var2, 5000L);
                } else {
                    e2(false, z);
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d) {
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
        gk6 gk6Var = (gk6) this.b[5];
        if (gk6Var != null) {
            gk6Var.R.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            iqa[] iqaVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (iqa iqaVar : iqaVarArr) {
                        if (iqaVar != null) {
                            iqaVar.f();
                        }
                    }
                    D1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    iqaVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((gk6) iqaVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            iqaVarArr[i].c(true);
                            a2(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            iqaVarArr[i].c(true);
                            a2(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            iqaVarArr[i].c(true);
                            a2(12, true, null, true);
                            return false;
                        }
                    } else if (z && iqaVarArr[i].c(true)) {
                        a2(0, true, null, true);
                        return false;
                    }
                } else if (z && iqaVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (z) {
                iqaVarArr[i].c(true);
                a2(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        il6 il6Var = this.f0;
        if (il6Var != null) {
            int i = il6.J;
            il6Var.a();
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
                pm.i3(new ji6(this, (byte) 0), 200L);
                this.i0++;
                try {
                    getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                } catch (Exception unused2) {
                    V1();
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.V1);
        getNotificationCenter().b(this, ws7.u1);
        if (this.J == 0) {
            gg7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ja7(messagesController, (byte) 0), 10);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            iqa[] iqaVarArr = this.b;
            if (i >= iqaVarArr.length) {
                break;
            }
            iqa iqaVar = iqaVarArr[i];
            if (iqaVar != null) {
                iqaVar.f();
            }
            i++;
        }
        bf bfVar = this.V;
        if (bfVar != null) {
            bfVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                pm.r(runnable);
            }
        }
        getNotificationCenter().n(this, ws7.V1);
        getNotificationCenter().n(this, ws7.u1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        pm.D2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            V1();
        } else if (strArr.length != 0 && iArr.length != 0) {
            if (iArr[0] == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i == 241) {
                int i2 = this.a;
                if (i2 == 0) {
                    sl6 sl6Var = (sl6) this.b[i2];
                    int i3 = sl6.o0;
                    Activity parentActivity = sl6Var.n0.getParentActivity();
                    if (parentActivity != null) {
                        if (v4.j(a.b)) {
                            sl6Var.R = true;
                            sl6Var.h(null);
                        } else if (!parentActivity.shouldShowRequestPermissionRationale(v4.l())) {
                            sl6Var.b0 = true;
                            sl6Var.v();
                        }
                    }
                }
            } else if (i == 6) {
                this.w = false;
                int i4 = this.a;
                if (i4 == 0) {
                    iqa iqaVar = this.b[i4];
                    ((sl6) iqaVar).R = true;
                    iqaVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i5 = this.a;
                if (i5 == 0) {
                    ((sl6) this.b[i5]).p();
                }
                V1();
            } else if (i == 20) {
                if (z) {
                    ((gk6) this.b[5]).R.l();
                }
            } else if (i == 151 && z) {
                gk6 gk6Var = (gk6) this.b[5];
                gk6Var.post(new si6(gk6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        iqa iqaVar;
        int i;
        iqa[] iqaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        pm.a3(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                iqa iqaVar2 = iqaVarArr[i2];
                if ((iqaVar2 instanceof yk6) && (i = ((yk6) iqaVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    iqaVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (iqaVar = iqaVarArr[i3]) != null) {
            iqaVar.j();
        }
        if (H1()) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < iqaVarArr.length) {
            iqaVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.Y != null && this.b0 != null && this.a0 != null && this.Z != null && this.R != null && this.Q != null && this.c != null) {
                for (iqa iqaVar : this.b) {
                    if (iqaVar == null) {
                        return;
                    }
                }
                g2();
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
                iqa iqaVar = this.b[i];
                if (iqaVar != null) {
                    iqaVar.l(bundle2);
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
            X1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public tl6() {
        super(null);
        this.b = new iqa[19];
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
