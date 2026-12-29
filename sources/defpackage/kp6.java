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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class kp6 extends e implements ax7 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public am6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public y8d M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public c1f Q;
    public ru4 R;
    public cc7 S;
    public int T;
    public final boolean[] U;
    public ze V;
    public qa1 W;
    public ap6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final axa[] b;
    public j79 b0;
    public i73 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public tx5 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public zo6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public ok3 k0;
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
    public hz5 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public icd y0;
    public int z0;

    static {
        short s;
        if (apa.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        G0 = s;
    }

    public kp6(int i) {
        super(null);
        this.b = new axa[19];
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

    public static int A1(kp6 kp6Var) {
        return kp6Var.currentAccount;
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
                imageView.setBackground(yle.d0(i, 1, -1));
            } else if (i != i2) {
                yle.G1(background, i, true);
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
            ug4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, cl2 cl2Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.V = fj6.M0(2131745599, null);
                zeVar.X = fj6.M0(2131753679, "BannedPhoneNumber");
            } else if (cl2Var != null && (list = (List) cl2Var.d) != null && !list.isEmpty() && ((d03) cl2Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) cl2Var.d) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (kh8.i(str, false).length() - ((d03) cl2Var.b).c.length() < i) {
                    zeVar.V = fj6.M0(2131742168, null);
                    zeVar.X = nm.X2(fj6.a0("ShortNumberInfo", null, 2131744879, ((d03) cl2Var.b).a, (String) cl2Var.c));
                } else {
                    zeVar.V = fj6.M0(2131745599, null);
                    zeVar.X = fj6.M0(2131748821, null);
                }
            } else {
                zeVar.V = fj6.M0(2131745599, null);
                zeVar.X = fj6.M0(2131748821, null);
            }
            alertDialog$Builder.h(fj6.M0(2131753016, "BotHelp"), new ii(str, eVar, z));
            alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
            eVar.showDialog(zeVar);
        }
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(3.5f, view, null);
        if (z && (view instanceof w48)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            w48 w48Var = (w48) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = w48Var.getAttachedEditText();
            q00 q00Var = new q00(attachedEditText, atomicReference, false, (byte) 5);
            w48Var.a(1.0f);
            me5 me5Var = new me5(w48Var, view, attachedEditText, q00Var, (byte) 15);
            atomicReference.set(me5Var);
            view.postDelayed(me5Var, 2000L);
            view.setTag(2131296715, me5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(q00Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(zt6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(zt6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(zt6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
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

    public final void F1(final Bundle bundle, final l8d l8dVar, boolean z) {
        if (l8dVar instanceof z8d) {
            z8d z8dVar = (z8d) l8dVar;
            bundle.putString("product", z8dVar.store_product);
            bundle.putString("phoneHash", z8dVar.phone_code_hash);
            bundle.putString("support_email_address", z8dVar.support_email_address);
            bundle.putString("support_email_subject", z8dVar.support_email_subject);
            bundle.putString("currency", z8dVar.currency);
            bundle.putInt("premium_days", z8dVar.premium_days);
            bundle.putLong("amount", z8dVar.amount);
            a2(18, true, bundle, true);
            return;
        }
        m8d m8dVar = l8dVar.type;
        if ((m8dVar instanceof q8d) && !m8dVar.verifiedFirebase && !this.x0) {
            if (b.b.hasServices()) {
                q8d q8dVar = (q8d) l8dVar.type;
                R1(0, true);
                this.x0 = true;
                String string = bundle.getString("phoneFormated");
                if (q8dVar.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(q8dVar.play_integrity_nonce, 8));
                    ug4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(q8dVar.play_integrity_project_id).build()).addOnSuccessListener(new cm6(this, bundle, l8dVar, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final kp6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            l8d l8dVar2 = l8dVar;
                            Bundle bundle2 = bundle;
                            kp6 kp6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + kp6.E1(exc);
                                    ug4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    kp6Var.Y1(bundle2, l8dVar2, str2);
                                    return;
                                default:
                                    ug4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + kp6.E1(exc);
                                    ug4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    kp6Var.Y1(bundle2, l8dVar2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                u75 u75Var = new u75(a.b, o2a.a, (jp) null, new ll2((byte) 14));
                byte[] bArr = l8dVar.type.nonce;
                String str2 = z21.f;
                b8g b8gVar = u75Var.i;
                o6h o6hVar = new o6h(b8gVar, bArr, str2);
                b8gVar.b.d(0, o6hVar);
                iig.a(o6hVar, new ovf(new Object(), (byte) 4)).addOnSuccessListener(new cm6(this, string, l8dVar, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final kp6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        l8d l8dVar2 = l8dVar;
                        Bundle bundle2 = bundle;
                        kp6 kp6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + kp6.E1(exc);
                                ug4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                kp6Var.Y1(bundle2, l8dVar2, str22);
                                return;
                            default:
                                ug4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + kp6.E1(exc);
                                ug4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                kp6Var.Y1(bundle2, l8dVar2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            ug4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            Y1(bundle, l8dVar, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
            return;
        }
        bundle.putString("phoneHash", l8dVar.phone_code_hash);
        g8d g8dVar = l8dVar.next_type;
        if (g8dVar == g8d.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (g8dVar == g8d.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (g8dVar == g8d.codeTypeSms) {
            bundle.putInt("nextType", 2);
        } else if (g8dVar == g8d.codeTypeMissedCall) {
            bundle.putInt("nextType", 11);
        } else if (g8dVar == g8d.codeTypeFragmentSms) {
            bundle.putInt("nextType", 15);
        }
        if (l8dVar.type instanceof n8d) {
            bundle.putInt("type", 1);
            bundle.putInt("length", l8dVar.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = l8dVar.timeout;
        if (i == 0) {
            boolean z2 = z21.a;
            i = 60;
            l8dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        m8d m8dVar2 = l8dVar.type;
        if (m8dVar2 instanceof o8d) {
            bundle.putInt("type", 4);
            bundle.putInt("length", l8dVar.type.length);
            a2(4, z, bundle, false);
        } else if (m8dVar2 instanceof r8d) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", l8dVar.type.pattern);
            a2(3, z, bundle, false);
        } else if (!(m8dVar2 instanceof v8d) && !(m8dVar2 instanceof q8d)) {
            if (m8dVar2 instanceof s8d) {
                bundle.putInt("type", 15);
                bundle.putString("url", l8dVar.type.url);
                bundle.putInt("length", l8dVar.type.length);
                a2(15, z, bundle, false);
            } else if (m8dVar2 instanceof t8d) {
                bundle.putInt("type", 11);
                bundle.putInt("length", l8dVar.type.length);
                bundle.putString("prefix", l8dVar.type.prefix);
                a2(11, z, bundle, false);
            } else if (m8dVar2 instanceof u8d) {
                bundle.putBoolean("googleSignInAllowed", m8dVar2.google_signin_allowed);
                a2(12, z, bundle, false);
            } else if (m8dVar2 instanceof p8d) {
                bundle.putBoolean("googleSignInAllowed", m8dVar2.google_signin_allowed);
                bundle.putString("emailPattern", l8dVar.type.email_pattern);
                bundle.putInt("length", l8dVar.type.length);
                bundle.putInt("nextPhoneLoginDate", l8dVar.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", l8dVar.type.reset_available_period);
                bundle.putInt("resetPendingDate", l8dVar.type.reset_pending_date);
                a2(14, z, bundle, false);
            } else if (m8dVar2 instanceof x8d) {
                String str3 = m8dVar2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                a2(16, z, bundle, false);
            } else if (m8dVar2 instanceof w8d) {
                String str4 = m8dVar2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                a2(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", l8dVar.type.length);
            bundle.putBoolean("firebase", l8dVar.type instanceof q8d);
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
            ug4.g(e, true);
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
            ug4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        if (this.b[this.a].a() && !nm.E1()) {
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

    public final void J1(Bundle bundle, l8d l8dVar, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            ug4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, l8dVar, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        tLMethod.phone_code_hash = l8dVar.phone_code_hash;
        tLMethod.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gm6((byte) 0, this, l8dVar, bundle, z), 10);
    }

    public final void K1(String str, l8d l8dVar, Bundle bundle, boolean z, p2a p2aVar) {
        String str2;
        kp6 kp6Var;
        boolean optBoolean;
        boolean optBoolean2;
        yag yagVar = ((cdi) ((do9) p2aVar.a)).b;
        if (yagVar == null) {
            str2 = null;
        } else {
            str2 = yagVar.a;
        }
        if (str2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = str;
            tLMethod.phone_code_hash = l8dVar.phone_code_hash;
            tLMethod.safety_net_token = str2;
            String[] split = str2.split("\\.");
            if (split.length > 0) {
                try {
                    kp6Var = null;
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
                    optBoolean = jSONObject.optBoolean("basicIntegrity");
                    optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
                } catch (JSONException e) {
                    e = e;
                    kp6Var = this;
                }
                try {
                    if (optBoolean) {
                        if (optBoolean2) {
                            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new gm6((byte) 1, this, l8dVar, bundle, z), 10);
                            return;
                        } else if (!optBoolean2) {
                            ug4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                            Y1(bundle, l8dVar, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            return;
                        } else {
                            return;
                        }
                    } else if (!optBoolean2) {
                        ug4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        Y1(bundle, l8dVar, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    } else {
                        ug4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        Y1(bundle, l8dVar, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    }
                } catch (JSONException e2) {
                    e = e2;
                    ug4.g(e, true);
                    ug4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                    kp6Var.Y1(bundle, l8dVar, "SAFETYNET_JSON_EXCEPTION");
                    return;
                }
            }
            ug4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, l8dVar, "SAFETYNET_CANT_SPLIT");
            return;
        }
        ug4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
        Y1(bundle, l8dVar, "SAFETYNET_NULL_JWS");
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
            P1(fj6.M0(2131745599, null), fj6.M0(2131745643, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.A(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            a2(8, true, bundle2, false);
        } else {
            P1(fj6.M0(2131745599, null), tL_error.text);
        }
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        ?? tLMethod = new TLMethod();
        tLMethod.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new rv0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        ze zeVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (zeVar = this.V) != null) {
            zeVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 != null && getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = str;
            zeVar.X = str2;
            alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
            showDialog(zeVar);
        }
    }

    public final void R1(int i, boolean z) {
        byte b = this.J;
        if ((b == 1 || b == 4) && i == 0) {
            if (this.V == null && getParentActivity() != null && !getParentActivity().isFinishing()) {
                ze zeVar = new ze(3, null, getParentActivity());
                this.V = zeVar;
                zeVar.m0 = false;
                zeVar.show();
                return;
            }
            return;
        }
        this.T = i;
        c2(true, z, false);
    }

    public final void S1(d8d d8dVar, boolean z) {
        mk7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(d8dVar.user.id);
        t9f.h(this.currentAccount).b();
        mk7.w1(this.currentAccount).O();
        t9f.h(this.currentAccount).Y = this.H;
        t9f.h(this.currentAccount).v(d8dVar.user);
        t9f.h(this.currentAccount).u(true);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.a.b(new zl7(c0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(d8dVar.user);
        cn7.c0(this.currentAccount).s1(arrayList, null, true, true);
        mk7.w1(this.currentAccount).n4(d8dVar.user, false, false);
        jx2 r = jx2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new nw2(r, (byte) 0));
        Utilities.d.b(new ei7(mk7.w1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        yua n = yua.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new lk3(n, j, z, z2, str, i));
        mk7.w1(this.currentAccount).c3(true);
        mk7.w1(this.currentAccount).s3();
        mk7.w1(this.currentAccount).K(false);
        byte[] bArr = d8dVar.future_auth_token;
        if (bArr != null) {
            boolean z3 = z21.a;
            ug4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = eug.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, d8dVar);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((d8d) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((d8d) arrayList2.get(i3)).getObjectSize());
                    ((d8d) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            ug4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            mk7 w1 = mk7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        zz6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = d8dVar.setup_password_required;
        int i4 = d8dVar.otherwise_relogin_days;
        if (getParentActivity() != null) {
            nm.p3(getParentActivity(), false);
        }
        D1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.u0 = true;
                ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new w94((byte) 2, z));
                this.u0 = false;
                finishFragment();
                return;
            }
            if (z && z4) {
                i6f i6fVar = new i6f(6, null);
                i6fVar.M = i4;
                i6fVar.N = true;
                presentFragment(i6fVar, true);
            } else {
                Bundle m = eu2.m("afterSignup", z);
                yq6 yq6Var = new yq6();
                yq6Var.B0(m);
                presentFragment(yq6Var, true);
            }
            ex7.f(this.currentAccount).k(ex7.l0, new Object[0]);
            fj6.D0().V0(this.currentAccount, true);
            zn9.h0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Z();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Z();
            }
            uwa uwaVar = externalActionActivity.e;
            if (uwaVar != null) {
                uwaVar.setVisibility(0);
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
                String M0 = fj6.M0(2131744252, "StopLoadingTitle");
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131744253, "StopLoading");
                alertDialog$Builder.j(fj6.M0(2131742623, "WaitMore"), null);
                alertDialog$Builder.g(fj6.M0(2131744261, "Stop"), new em6(this, (byte) 0));
                showDialog(zeVar);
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
                axa axaVar = this.b[i2];
                if (axaVar instanceof jp6) {
                    int i3 = jp6.n0;
                    ((jp6) axaVar).t();
                }
            }
        }
    }

    public final void W1(String str, l8d l8dVar) {
        if (this.fragmentView == null) {
            this.w0 = new hz5(this, str, l8dVar, (byte) 26);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, l8dVar, true);
    }

    public final void Y1(Bundle bundle, l8d l8dVar, String str) {
        if (!this.x0) {
            return;
        }
        O1(false, true);
        this.x0 = false;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = bundle.getString("phoneFormated");
        tLMethod.phone_code_hash = l8dVar.phone_code_hash;
        tLMethod.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new j04(this, bundle, (byte) 20), 10);
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        if (nm.E1()) {
            z = false;
        }
        if (z) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
            if (z2) {
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                this.d = duration;
                duration.setInterpolator(i63.f);
                this.d.addUpdateListener(new bm6(this, (byte) 0));
                this.d.addListener(new km6(this, (byte) 0));
                this.d.start();
                return;
            }
            this.c.setVisibility(0);
            return;
        }
        nm.D2(getParentActivity(), this.classGuid);
        if (z2) {
            ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
            this.d = duration2;
            duration2.setInterpolator(tw3.e);
            this.d.addUpdateListener(new bm6(this, (byte) 1));
            this.d.addListener(new km6(this, (byte) 1));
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
        axa[] axaVarArr = this.b;
        if (z) {
            axa axaVar = axaVarArr[this.a];
            axa axaVar2 = axaVarArr[i];
            this.a = i;
            ImageView imageView = this.Y;
            if (axaVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            axaVar2.m(bundle, false);
            setParentActivityTitle(axaVar2.getHeaderName());
            axaVar2.j();
            Point point = nm.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            axaVar2.setX(i4);
            axaVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new yx(this, z3, axaVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(axaVar, property, i5), ObjectAnimator.ofFloat(axaVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            Z1(axaVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.Y;
        if (!axaVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        axaVarArr[this.a].setVisibility(8);
        axaVarArr[this.a].g();
        this.a = i;
        axaVarArr[i].m(bundle, false);
        axaVarArr[i].setVisibility(0);
        setParentActivityTitle(axaVarArr[i].getHeaderName());
        axaVarArr[i].j();
        Z1(axaVarArr[i].a(), false);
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
                animatorSetArr[this.N ? 1 : 0].addListener(new x5(this, z4, z, (byte) 4));
                int i = 150;
                if (!z3) {
                    if (z) {
                        timeInterpolator = nm.F;
                        i = 200;
                    } else {
                        timeInterpolator = nm.G;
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
            nm.h3(new fm6(this, z, z2, z3));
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
                    nm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    fm6 fm6Var = new fm6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = fm6Var;
                    nm.i3(fm6Var, 2000L);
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
            ofFloat.addListener(new wl4(this, z, (byte) 11));
            ofFloat.addUpdateListener(new bm6(this, (byte) 2));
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
                    ug4.g(e, true);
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
                    ug4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp6.createView(android.content.Context):android.view.View");
    }

    public final boolean d2(View view) {
        if (!H1()) {
            return nm.J3(view);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V1) {
            h2(true, false);
        } else if (i == ex7.u1 && this.n0) {
            mk7 messagesController = getMessagesController();
            if (!messagesController.A3.contains("SETUP_LOGIN_EMAIL") && !messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        am6 am6Var = this.F0;
        if (am6Var != null) {
            nm.r(am6Var);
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
            animate.alpha(f).withEndAction(new s9f(this, z, (byte) 27)).start();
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
        String M0 = fj6.M0(2131745625, "ResetMyAccountWarningText");
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = fj6.M0(2131745627, "ResetMyAccountWarning");
        alertDialog$Builder.j(fj6.M0(2131745626, "ResetMyAccountWarningReset"), new yu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
        showDialog(zeVar);
    }

    public final void g2() {
        boolean z;
        this.fragmentView.setBackgroundColor(yle.v0(null, yle.X5, false));
        ImageView imageView = this.Y;
        int i = yle.A6;
        int v0 = yle.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = yle.c6;
        int v02 = yle.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = yle.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = yle.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = yle.J9;
        radialProgressView.setProgressColor(yle.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(yle.v0(null, yle.I9, false));
        this.Q.setBackgroundColor(yle.v0(null, i3, false));
        for (axa axaVar : this.b) {
            axaVar.updateColors();
        }
        i73 i73Var = this.c;
        g73 g73Var = i73Var.a;
        int v05 = yle.v0(null, yle.A6, false);
        if (v05 != i73Var.s || g73Var.getColorFilter() == null) {
            i73Var.s = v05;
            g73Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = yle.v0(null, yle.c6, false);
        int p = so2.p(v06, 30);
        if (v06 != i73Var.w) {
            z = true;
        } else {
            z = false;
        }
        i73Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = i73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        yle.G1(view.getBackground(), v06, false);
                        yle.G1(view.getBackground(), p, true);
                    }
                } else {
                    i73.a(i4, view);
                }
                if (view instanceof h73) {
                    ((h73) view).updateColors();
                }
            }
            i4++;
        }
        zo6 zo6Var = this.f0;
        if (zo6Var != null) {
            int i5 = zo6.J;
            zo6Var.b();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 9), yle.A6, yle.x6, yle.B6, yle.c6, yle.J9, yle.I9, yle.e6, yle.f6, yle.C6, yle.k7, yle.s6, yle.c7, yle.k6, yle.Fi, yle.K9, yle.j7, yle.D6, yle.S6, yle.Q6, yle.R6, yle.b5, yle.k5, yle.d5);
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
                } else if ((getMessagesController().q3 && !apa.v1.isEmpty()) || z5) {
                    this.b0.b(true, z4, z);
                    if (this.E0) {
                        return;
                    }
                    am6 am6Var = this.F0;
                    if (am6Var != null) {
                        nm.r(am6Var);
                    }
                    this.E0 = true;
                    am6 am6Var2 = new am6(this, (byte) 1);
                    this.F0 = am6Var2;
                    nm.i3(am6Var2, 5000L);
                } else {
                    e2(false, z);
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d) {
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
        xn6 xn6Var = (xn6) this.b[5];
        if (xn6Var != null) {
            xn6Var.R.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            axa[] axaVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (axa axaVar : axaVarArr) {
                        if (axaVar != null) {
                            axaVar.f();
                        }
                    }
                    D1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    axaVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((xn6) axaVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            axaVarArr[i].c(true);
                            a2(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            axaVarArr[i].c(true);
                            a2(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            axaVarArr[i].c(true);
                            a2(12, true, null, true);
                            return false;
                        }
                    } else if (z && axaVarArr[i].c(true)) {
                        a2(0, true, null, true);
                        return false;
                    }
                } else if (z && axaVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (z) {
                axaVarArr[i].c(true);
                a2(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        zo6 zo6Var = this.f0;
        if (zo6Var != null) {
            int i = zo6.J;
            zo6Var.a();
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
                nm.i3(new am6(this, (byte) 0), 200L);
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
        getNotificationCenter().b(this, ex7.V1);
        getNotificationCenter().b(this, ex7.u1);
        if (this.J == 0) {
            mk7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new re7(messagesController, (byte) 25), 10);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            axa[] axaVarArr = this.b;
            if (i >= axaVarArr.length) {
                break;
            }
            axa axaVar = axaVarArr[i];
            if (axaVar != null) {
                axaVar.f();
            }
            i++;
        }
        ze zeVar = this.V;
        if (zeVar != null) {
            zeVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                nm.r(runnable);
            }
        }
        getNotificationCenter().n(this, ex7.V1);
        getNotificationCenter().n(this, ex7.u1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        nm.D2(getParentActivity(), this.classGuid);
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
                    jp6 jp6Var = (jp6) this.b[i2];
                    int i3 = jp6.n0;
                    Activity parentActivity = jp6Var.m0.getParentActivity();
                    if (parentActivity != null) {
                        if (t4.j(a.b)) {
                            jp6Var.R = true;
                            jp6Var.h(null);
                        } else if (!jp6Var.b0 && !parentActivity.shouldShowRequestPermissionRationale(t4.l())) {
                            try {
                                parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                    }
                }
            } else if (i == 6) {
                this.w = false;
                int i4 = this.a;
                if (i4 == 0) {
                    axa axaVar = this.b[i4];
                    ((jp6) axaVar).R = true;
                    axaVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i5 = this.a;
                if (i5 == 0) {
                    ((jp6) this.b[i5]).q();
                }
                V1();
            } else if (i == 20) {
                if (z) {
                    ((xn6) this.b[5]).R.l();
                }
            } else if (i == 151 && z) {
                xn6 xn6Var = (xn6) this.b[5];
                xn6Var.post(new jm6(xn6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        axa axaVar;
        int i;
        axa[] axaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        nm.a3(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                axa axaVar2 = axaVarArr[i2];
                if ((axaVar2 instanceof po6) && (i = ((po6) axaVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    axaVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (axaVar = axaVarArr[i3]) != null) {
            axaVar.j();
        }
        if (H1()) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < axaVarArr.length) {
            axaVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.Y != null && this.b0 != null && this.a0 != null && this.Z != null && this.R != null && this.Q != null && this.c != null) {
                for (axa axaVar : this.b) {
                    if (axaVar == null) {
                        return;
                    }
                }
                g2();
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
                axa axaVar = this.b[i];
                if (axaVar != null) {
                    axaVar.l(bundle2);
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
            ug4.g(e, true);
        }
    }

    public kp6() {
        super(null);
        this.b = new axa[19];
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
