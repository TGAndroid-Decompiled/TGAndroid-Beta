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
import android.net.Uri;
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
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_auth_requestFirebaseSms;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class ev6 extends e implements f38 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public tr6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public TLRPC.TL_auth_sentCode M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public tnc Q;
    public wy4 R;
    public xh8 S;
    public int T;
    public final boolean[] U;
    public ef V;
    public ac1 W;
    public tu6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final o6b[] b;
    public ue9 b0;
    public ma3 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public if6 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public su6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public rn3 k0;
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
    public k56 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public TLRPC.TL_help_termsOfService y0;
    public int z0;

    static {
        short s;
        if (yxa.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        G0 = s;
    }

    public ev6(int i) {
        super(null);
        this.b = new o6b[19];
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

    public static int A1(ev6 ev6Var) {
        return ev6Var.currentAccount;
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
                imageView.setBackground(l8c.d0(i, 1, -1));
            } else if (i != i2) {
                l8c.G1(background, i, true);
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
            tk4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, b73 b73Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            ef efVar = alertDialog$Builder.a;
            if (z) {
                efVar.V = xo6.M0(2131745629, null);
                efVar.X = xo6.M0(2131753679, "BannedPhoneNumber");
            } else if (b73Var != null && (list = (List) b73Var.c) != null && !list.isEmpty() && ((e33) b73Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) b73Var.c) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (ao8.i(str, false).length() - ((e33) b73Var.b).c.length() < i) {
                    efVar.V = xo6.M0(2131742200, null);
                    efVar.X = cn.W2(xo6.a0("ShortNumberInfo", null, 2131744909, ((e33) b73Var.b).a, (String) b73Var.d));
                } else {
                    efVar.V = xo6.M0(2131745629, null);
                    efVar.X = xo6.M0(2131748818, null);
                }
            } else {
                efVar.V = xo6.M0(2131745629, null);
                efVar.X = xo6.M0(2131748818, null);
            }
            alertDialog$Builder.h(xo6.M0(2131753016, "BotHelp"), new wi(str, eVar, z));
            alertDialog$Builder.j(xo6.M0(2131747393, "OK"), null);
            eVar.showDialog(efVar);
        }
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        cn.E3(3.5f, view, null);
        if (z && (view instanceof ab8)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            ab8 ab8Var = (ab8) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = ab8Var.getAttachedEditText();
            h10 h10Var = new h10(attachedEditText, atomicReference, false, (byte) 5);
            ab8Var.a(1.0f);
            xi5 xi5Var = new xi5(ab8Var, view, attachedEditText, h10Var, (byte) 14);
            atomicReference.set(xi5Var);
            view.postDelayed(xi5Var, 2000L);
            view.setTag(2131296715, xi5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(h10Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(yz6.m(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(yz6.m(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(yz6.m(str, "_|_", str2), ((Boolean) obj).booleanValue());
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

    public final void F1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            a2(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.x0) {
            if (b.b.hasServices()) {
                TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
                R1(0, true);
                this.x0 = true;
                String string = bundle.getString("phoneFormated");
                if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                    tk4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new wr6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final ev6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                            Bundle bundle2 = bundle;
                            ev6 ev6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + ev6.E1(exc);
                                    tk4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    ev6Var.Y1(bundle2, auth_sentcode2, str2);
                                    return;
                                default:
                                    tk4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + ev6.E1(exc);
                                    tk4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    ev6Var.Y1(bundle2, auth_sentcode2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                bc5 bc5Var = new bc5(a.b, saa.a, (yp) null, new ho2((byte) 14));
                byte[] bArr = auth_sentcode.type.nonce;
                String str2 = g41.f;
                rud rudVar = bc5Var.i;
                gte gteVar = new gte(rudVar, bArr, str2);
                rudVar.b.d(0, gteVar);
                u4e.a(gteVar, new vld(new Object(), (byte) 3)).addOnSuccessListener(new wr6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final ev6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        ev6 ev6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + ev6.E1(exc);
                                tk4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                ev6Var.Y1(bundle2, auth_sentcode2, str22);
                                return;
                            default:
                                tk4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + ev6.E1(exc);
                                tk4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                ev6Var.Y1(bundle2, auth_sentcode2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            tk4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            Y1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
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
            a2(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = g41.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", auth_sentcode.type.length);
            a2(4, z, bundle, false);
        } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            a2(3, z, bundle, false);
        } else if (!(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) && !(auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
                bundle.putInt("type", 15);
                bundle.putString("url", auth_sentcode.type.url);
                bundle.putInt("length", auth_sentcode.type.length);
                a2(15, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
                bundle.putInt("type", 11);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putString("prefix", auth_sentcode.type.prefix);
                a2(11, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                a2(12, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
                bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
                bundle.putInt("length", auth_sentcode.type.length);
                bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
                bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
                a2(14, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                String str3 = auth_sentcodetype2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                a2(16, z, bundle, false);
            } else if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                String str4 = auth_sentcodetype2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                a2(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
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
            tk4.g(e, true);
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
            tk4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        if (this.b[this.a].a() && !cn.E1()) {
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

    public final void J1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            tk4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLMethod_auth_requestFirebaseSms tLMethod_auth_requestFirebaseSms = new TLMethod_auth_requestFirebaseSms();
        tLMethod_auth_requestFirebaseSms.phone_number = str;
        tLMethod_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tLMethod_auth_requestFirebaseSms.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_requestFirebaseSms, new zr6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void K1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, taa taaVar) {
        String str2;
        ev6 ev6Var;
        boolean optBoolean;
        boolean optBoolean2;
        rxd rxdVar = ((vzf) ((vv9) taaVar.a)).b;
        if (rxdVar == null) {
            str2 = null;
        } else {
            str2 = rxdVar.a;
        }
        if (str2 != null) {
            TLMethod_auth_requestFirebaseSms tLMethod_auth_requestFirebaseSms = new TLMethod_auth_requestFirebaseSms();
            tLMethod_auth_requestFirebaseSms.phone_number = str;
            tLMethod_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
            tLMethod_auth_requestFirebaseSms.safety_net_token = str2;
            String[] split = str2.split("\\.");
            if (split.length > 0) {
                try {
                    ev6Var = null;
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
                    optBoolean = jSONObject.optBoolean("basicIntegrity");
                    optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
                } catch (JSONException e) {
                    e = e;
                    ev6Var = this;
                }
                try {
                    if (optBoolean) {
                        if (optBoolean2) {
                            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_requestFirebaseSms, new zr6((byte) 0, this, bundle, auth_sentcode, z), 10);
                            return;
                        } else if (!optBoolean2) {
                            tk4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                            Y1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            return;
                        } else {
                            return;
                        }
                    } else if (!optBoolean2) {
                        tk4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        Y1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    } else {
                        tk4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        Y1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    }
                } catch (JSONException e2) {
                    e = e2;
                    tk4.g(e, true);
                    tk4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                    ev6Var.Y1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
                    return;
                }
            }
            tk4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        tk4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
        Y1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
    }

    public final void L1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        O1(false, true);
        if (tL_error == null) {
            if (str != null && str2 != null && str3 != null) {
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", str);
                bundle.putString("phoneHash", str2);
                bundle.putString("code", str3);
                a2(5, true, bundle, false);
                return;
            }
            a2(0, true, null, true);
        } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            P1(xo6.M0(2131745629, null), xo6.M0(2131745673, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            a2(8, true, bundle2, false);
        } else {
            P1(xo6.M0(2131745629, null), tL_error.text);
        }
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
        tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_deleteAccount_layer142, new ww0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        ef efVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (efVar = this.V) != null) {
            efVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            ef efVar = alertDialog$Builder.a;
            efVar.V = str;
            efVar.X = str2;
            alertDialog$Builder.j(xo6.M0(2131747393, "OK"), null);
            showDialog(efVar);
        }
    }

    public final void R1(int i, boolean z) {
        byte b = this.J;
        if ((b == 1 || b == 4) && i == 0) {
            if (this.V == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                ef efVar = new ef(3, null, getParentActivity());
                this.V = efVar;
                efVar.m0 = false;
                efVar.show();
                return;
            }
            return;
        }
        this.T = i;
        c2(true, z, false);
    }

    public final void S1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        pq7.v1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        hwc.h(this.currentAccount).b();
        pq7.v1(this.currentAccount).O();
        hwc.h(this.currentAccount).Y = this.H;
        hwc.h(this.currentAccount).v(tL_auth_authorization.user);
        hwc.h(this.currentAccount).u(true);
        et7 a0 = et7.a0(this.currentAccount);
        a0.a.b(new fs7(a0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        et7.a0(this.currentAccount).q1(arrayList, null, true, true);
        pq7.v1(this.currentAccount).n4(tL_auth_authorization.user, false, false);
        j03 r = j03.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new oz2(r, (byte) 0));
        Utilities.d.b(new co7(pq7.v1(this.currentAccount), (byte) 10));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        k4b n = k4b.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new tn3(n, j, z, z2, str, i));
        pq7.v1(this.currentAccount).d3(true);
        pq7.v1(this.currentAccount).t3();
        pq7.v1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z3 = g41.a;
            tk4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = k70.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, tL_auth_authorization);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((TLRPC.TL_auth_authorization) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((TLRPC.TL_auth_authorization) arrayList2.get(i3)).getObjectSize());
                    ((TLRPC.TL_auth_authorization) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            tk4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            pq7 v1 = pq7.v1(this.currentAccount);
            v1.Z1.put(0, true);
            v1.a2.put(0, true);
        }
        x57.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = tL_auth_authorization.setup_password_required;
        int i4 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            cn.o3(getParentActivity(), false);
        }
        D1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.u0 = true;
                ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new rd4((byte) 2, z));
                this.u0 = false;
                finishFragment();
                return;
            }
            if (z && z4) {
                usc uscVar = new usc(6, null);
                uscVar.M = i4;
                uscVar.N = true;
                presentFragment(uscVar, true);
            } else {
                Bundle m = ax2.m("afterSignup", z);
                sw6 sw6Var = new sw6();
                sw6Var.B0(m);
                presentFragment(sw6Var, true);
            }
            j38.f(this.currentAccount).k(j38.l0, new Object[0]);
            xo6.D0().V0(this.currentAccount, true);
            rv9.g0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Z();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Z();
            }
            i6b i6bVar = externalActionActivity.e;
            if (i6bVar != null) {
                i6bVar.setVisibility(0);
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
                String M0 = xo6.M0(2131744282, "StopLoadingTitle");
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131744283, "StopLoading");
                alertDialog$Builder.j(xo6.M0(2131742655, "WaitMore"), null);
                alertDialog$Builder.g(xo6.M0(2131744291, "Stop"), new vr6(this, (byte) 0));
                showDialog(efVar);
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
                o6b o6bVar = this.b[i2];
                if (o6bVar instanceof dv6) {
                    int i3 = dv6.n0;
                    ((dv6) o6bVar).s();
                }
            }
        }
    }

    public final void W1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.w0 = new k56(this, str, auth_sentcode, (byte) 25);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, auth_sentcode, true);
    }

    public final void Y1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (!this.x0) {
            return;
        }
        O1(false, true);
        this.x0 = false;
        TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
        tLMethod_auth_resendCode.phone_number = bundle.getString("phoneFormated");
        tLMethod_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
        tLMethod_auth_resendCode.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_resendCode, new q34(this, bundle, (byte) 20), 10);
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        if (cn.E1()) {
            z = false;
        }
        if (z) {
            cn.x1(this.fragmentView);
            cn.a3(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(m93.f);
                this.d.addUpdateListener(new ur6(this, (byte) 0));
                this.d.addListener(new ds6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        cn.D2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(zz3.e);
            this.d.addUpdateListener(new ur6(this, (byte) 1));
            this.d.addListener(new ds6(this, (byte) 1));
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
        o6b[] o6bVarArr = this.b;
        if (z) {
            o6b o6bVar = o6bVarArr[this.a];
            o6b o6bVar2 = o6bVarArr[i];
            this.a = i;
            ImageView imageView = this.Y;
            if (o6bVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            o6bVar2.m(bundle, false);
            setParentActivityTitle(o6bVar2.getHeaderName());
            o6bVar2.j();
            Point point = cn.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            o6bVar2.setX(i4);
            o6bVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new qy(this, z3, o6bVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(o6bVar, property, i5), ObjectAnimator.ofFloat(o6bVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            Z1(o6bVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.Y;
        if (!o6bVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        o6bVarArr[this.a].setVisibility(8);
        o6bVarArr[this.a].g();
        this.a = i;
        o6bVarArr[i].m(bundle, false);
        o6bVarArr[i].setVisibility(0);
        setParentActivityTitle(o6bVarArr[i].getHeaderName());
        o6bVarArr[i].j();
        Z1(o6bVarArr[i].a(), false);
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
                animatorSetArr[this.N ? 1 : 0].addListener(new y5(this, z4, z, (byte) 4));
                int i = 150;
                if (!z3) {
                    if (z) {
                        timeInterpolator = cn.F;
                        i = 200;
                    } else {
                        timeInterpolator = cn.G;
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
            cn.g3(new yr6(this, z, z2, z3));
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
                    cn.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    yr6 yr6Var = new yr6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = yr6Var;
                    cn.h3(yr6Var, 2000L);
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
            ofFloat.addListener(new yp4((byte) 11, this, z));
            ofFloat.addUpdateListener(new ur6(this, (byte) 2));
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
                    tk4.g(e, true);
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
                    tk4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev6.createView(android.content.Context):android.view.View");
    }

    public final boolean d2(View view) {
        if (!H1()) {
            return cn.I3(view);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V1) {
            h2(true, false);
        } else if (i == j38.u1 && this.n0) {
            pq7 messagesController = getMessagesController();
            if (!messagesController.A3.contains("SETUP_LOGIN_EMAIL") && !messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        tr6 tr6Var = this.F0;
        if (tr6Var != null) {
            cn.r(tr6Var);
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
            animate.alpha(f).withEndAction(new gwc((byte) 26, this, z)).start();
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
        String M0 = xo6.M0(2131745655, "ResetMyAccountWarningText");
        ef efVar = alertDialog$Builder.a;
        efVar.X = M0;
        efVar.V = xo6.M0(2131745657, "ResetMyAccountWarning");
        alertDialog$Builder.j(xo6.M0(2131745656, "ResetMyAccountWarningReset"), new ov((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
        showDialog(efVar);
    }

    public final void g2() {
        boolean z;
        this.fragmentView.setBackgroundColor(l8c.v0(null, l8c.X5, false));
        ImageView imageView = this.Y;
        int i = l8c.A6;
        int v0 = l8c.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = l8c.c6;
        int v02 = l8c.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = l8c.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = l8c.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = l8c.J9;
        radialProgressView.setProgressColor(l8c.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(l8c.v0(null, l8c.I9, false));
        this.Q.setBackgroundColor(l8c.v0(null, i3, false));
        for (o6b o6bVar : this.b) {
            o6bVar.updateColors();
        }
        ma3 ma3Var = this.c;
        ka3 ka3Var = ma3Var.a;
        int v05 = l8c.v0(null, l8c.A6, false);
        if (v05 != ma3Var.s || ka3Var.getColorFilter() == null) {
            ma3Var.s = v05;
            ka3Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = l8c.v0(null, l8c.c6, false);
        int p = or2.p(v06, 30);
        if (v06 != ma3Var.w) {
            z = true;
        } else {
            z = false;
        }
        ma3Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = ma3Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        l8c.G1(view.getBackground(), v06, false);
                        l8c.G1(view.getBackground(), p, true);
                    }
                } else {
                    ma3.a(i4, view);
                }
                if (view instanceof la3) {
                    ((la3) view).updateColors();
                }
            }
            i4++;
        }
        su6 su6Var = this.f0;
        if (su6Var != null) {
            int i5 = su6.J;
            su6Var.b();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 9), l8c.A6, l8c.x6, l8c.B6, l8c.c6, l8c.J9, l8c.I9, l8c.e6, l8c.f6, l8c.C6, l8c.k7, l8c.s6, l8c.c7, l8c.k6, l8c.Fi, l8c.K9, l8c.j7, l8c.D6, l8c.S6, l8c.Q6, l8c.R6, l8c.b5, l8c.k5, l8c.d5);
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
                } else if ((getMessagesController().q3 && !yxa.v1.isEmpty()) || z5) {
                    this.b0.b(true, z4, z);
                    if (this.E0) {
                        return;
                    }
                    tr6 tr6Var = this.F0;
                    if (tr6Var != null) {
                        cn.r(tr6Var);
                    }
                    this.E0 = true;
                    tr6 tr6Var2 = new tr6(this, (byte) 1);
                    this.F0 = tr6Var2;
                    cn.h3(tr6Var2, 5000L);
                } else {
                    e2(false, z);
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (or2.h(l8c.v0(null, l8c.X5, true)) > 0.699999988079071d) {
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
        qt6 qt6Var = (qt6) this.b[5];
        if (qt6Var != null) {
            qt6Var.R.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            o6b[] o6bVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (o6b o6bVar : o6bVarArr) {
                        if (o6bVar != null) {
                            o6bVar.e();
                        }
                    }
                    D1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    o6bVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((qt6) o6bVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            o6bVarArr[i].c(true);
                            a2(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            o6bVarArr[i].c(true);
                            a2(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            o6bVarArr[i].c(true);
                            a2(12, true, null, true);
                            return false;
                        }
                    } else if (z && o6bVarArr[i].c(true)) {
                        a2(0, true, null, true);
                        return false;
                    }
                } else if (z && o6bVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (z) {
                o6bVarArr[i].c(true);
                a2(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        su6 su6Var = this.f0;
        if (su6Var != null) {
            int i = su6.J;
            su6Var.a();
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
                cn.h3(new tr6(this, (byte) 0), 200L);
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
        getNotificationCenter().b(this, j38.V1);
        getNotificationCenter().b(this, j38.u1);
        if (this.J == 0) {
            pq7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new zk7(messagesController, (byte) 24), 10);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            o6b[] o6bVarArr = this.b;
            if (i >= o6bVarArr.length) {
                break;
            }
            o6b o6bVar = o6bVarArr[i];
            if (o6bVar != null) {
                o6bVar.e();
            }
            i++;
        }
        ef efVar = this.V;
        if (efVar != null) {
            efVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                cn.r(runnable);
            }
        }
        getNotificationCenter().n(this, j38.V1);
        getNotificationCenter().n(this, j38.u1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        cn.D2(getParentActivity(), this.classGuid);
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
                    dv6 dv6Var = (dv6) this.b[i2];
                    int i3 = dv6.n0;
                    Activity parentActivity = dv6Var.m0.getParentActivity();
                    if (parentActivity != null) {
                        if (p4b.b(a.b)) {
                            dv6Var.R = true;
                            dv6Var.h(null);
                        } else if (!dv6Var.b0 && !parentActivity.shouldShowRequestPermissionRationale(p4b.c())) {
                            try {
                                parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                        }
                    }
                }
            } else if (i == 6) {
                this.w = false;
                int i4 = this.a;
                if (i4 == 0) {
                    o6b o6bVar = this.b[i4];
                    ((dv6) o6bVar).R = true;
                    o6bVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i5 = this.a;
                if (i5 == 0) {
                    ((dv6) this.b[i5]).p();
                }
                V1();
            } else if (i == 20) {
                if (z) {
                    ((qt6) this.b[5]).R.l();
                }
            } else if (i == 151 && z) {
                qt6 qt6Var = (qt6) this.b[5];
                qt6Var.post(new cs6(qt6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        o6b o6bVar;
        int i;
        o6b[] o6bVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        cn.Z2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                o6b o6bVar2 = o6bVarArr[i2];
                if ((o6bVar2 instanceof iu6) && (i = ((iu6) o6bVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    o6bVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (o6bVar = o6bVarArr[i3]) != null) {
            o6bVar.j();
        }
        if (H1()) {
            cn.x1(this.fragmentView);
            cn.a3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < o6bVarArr.length) {
            o6bVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.Y != null && this.b0 != null && this.a0 != null && this.Z != null && this.R != null && this.Q != null && this.c != null) {
                for (o6b o6bVar : this.b) {
                    if (o6bVar == null) {
                        return;
                    }
                }
                g2();
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
                o6b o6bVar = this.b[i];
                if (o6bVar != null) {
                    o6bVar.l(bundle2);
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
            tk4.g(e, true);
        }
    }

    public ev6() {
        super(null);
        this.b = new o6b[19];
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
