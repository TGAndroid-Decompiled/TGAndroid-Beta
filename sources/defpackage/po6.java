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
public final class po6 extends e implements uv7 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public fl6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public e6d M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public zxe Q;
    public qu4 R;
    public wa7 S;
    public int T;
    public final boolean[] U;
    public ze V;
    public pa1 W;
    public fo6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final fva[] b;
    public r59 b0;
    public h73 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public sx5 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public eo6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public nk3 k0;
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
    public oz5 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public o9d y0;
    public int z0;

    static {
        short s;
        if (fna.o() <= 1) {
            s = 150;
        } else {
            s = 100;
        }
        G0 = s;
    }

    public po6(int i) {
        super(null);
        this.b = new fva[19];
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

    public static int A1(po6 po6Var) {
        return po6Var.currentAccount;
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
                imageView.setBackground(aje.d0(i, 1, -1));
            } else if (i != i2) {
                aje.G1(background, i, true);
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
            tg4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, bl2 bl2Var, boolean z) {
        List list;
        if (eVar != null && eVar.getParentActivity() != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
            ze zeVar = alertDialog$Builder.a;
            if (z) {
                zeVar.V = ki6.M0(2131745632, null);
                zeVar.X = ki6.M0(2131753679, "BannedPhoneNumber");
            } else if (bl2Var != null && (list = (List) bl2Var.d) != null && !list.isEmpty() && ((b03) bl2Var.b) != null) {
                int i = Integer.MAX_VALUE;
                for (String str2 : (List) bl2Var.d) {
                    int length = str2.replace(" ", "").length();
                    if (length < i) {
                        i = length;
                    }
                }
                if (sf8.i(str, false).length() - ((b03) bl2Var.b).c.length() < i) {
                    zeVar.V = ki6.M0(2131742203, null);
                    zeVar.X = nm.X2(ki6.a0("ShortNumberInfo", null, 2131744912, ((b03) bl2Var.b).a, (String) bl2Var.c));
                } else {
                    zeVar.V = ki6.M0(2131745632, null);
                    zeVar.X = ki6.M0(2131748821, null);
                }
            } else {
                zeVar.V = ki6.M0(2131745632, null);
                zeVar.X = ki6.M0(2131748821, null);
            }
            alertDialog$Builder.h(ki6.M0(2131753016, "BotHelp"), new ii(str, eVar, z));
            alertDialog$Builder.j(ki6.M0(2131747396, "OK"), null);
            eVar.showDialog(zeVar);
        }
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(3.5f, view, null);
        if (z && (view instanceof f38)) {
            Runnable runnable = (Runnable) view.getTag(2131296715);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            f38 f38Var = (f38) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = f38Var.getAttachedEditText();
            q00 q00Var = new q00(attachedEditText, atomicReference, false, (byte) 5);
            f38Var.a(1.0f);
            ke5 ke5Var = new ke5(f38Var, view, attachedEditText, q00Var, (byte) 14);
            atomicReference.set(ke5Var);
            view.postDelayed(ke5Var, 2000L);
            view.setTag(2131296715, ke5Var);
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
                    editor.putString(ss6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(ss6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(ss6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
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

    public final void F1(final Bundle bundle, final r5d r5dVar, boolean z) {
        if (r5dVar instanceof f6d) {
            f6d f6dVar = (f6d) r5dVar;
            bundle.putString("product", f6dVar.store_product);
            bundle.putString("phoneHash", f6dVar.phone_code_hash);
            bundle.putString("support_email_address", f6dVar.support_email_address);
            bundle.putString("support_email_subject", f6dVar.support_email_subject);
            bundle.putString("currency", f6dVar.currency);
            bundle.putInt("premium_days", f6dVar.premium_days);
            bundle.putLong("amount", f6dVar.amount);
            a2(18, true, bundle, true);
            return;
        }
        s5d s5dVar = r5dVar.type;
        if ((s5dVar instanceof w5d) && !s5dVar.verifiedFirebase && !this.x0) {
            if (b.b.hasServices()) {
                w5d w5dVar = (w5d) r5dVar.type;
                R1(0, true);
                this.x0 = true;
                String string = bundle.getString("phoneFormated");
                if (w5dVar.play_integrity_nonce != null) {
                    IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                    String str = new String(Base64.encode(w5dVar.play_integrity_nonce, 8));
                    tg4.b("getting classic integrity with nonce = ".concat(str));
                    create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(w5dVar.play_integrity_project_id).build()).addOnSuccessListener(new hl6(this, bundle, r5dVar, string, z)).addOnFailureListener(new OnFailureListener(this) {
                        public final po6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onFailure(Exception exc) {
                            byte b = r4;
                            r5d r5dVar2 = r5dVar;
                            Bundle bundle2 = bundle;
                            po6 po6Var = this.b;
                            switch (b) {
                                case 0:
                                    String str2 = "PLAYINTEGRITY_EXCEPTION_" + po6.E1(exc);
                                    tg4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                    po6Var.Y1(bundle2, r5dVar2, str2);
                                    return;
                                default:
                                    tg4.g(exc, true);
                                    String str3 = "SAFETYNET_EXCEPTION_" + po6.E1(exc);
                                    tg4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                    po6Var.Y1(bundle2, r5dVar2, str3);
                                    return;
                            }
                        }
                    });
                    return;
                }
                t75 t75Var = new t75(a.b, v0a.a, (jp) null, new kl2((byte) 14));
                byte[] bArr = r5dVar.type.nonce;
                String str2 = y21.f;
                h4g h4gVar = t75Var.i;
                u2h u2hVar = new u2h(h4gVar, bArr, str2);
                h4gVar.b.d(0, u2hVar);
                peg.a(u2hVar, new vrf(new Object(), (byte) 4)).addOnSuccessListener(new hl6(this, string, r5dVar, bundle, z)).addOnFailureListener(new OnFailureListener(this) {
                    public final po6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onFailure(Exception exc) {
                        byte b = r4;
                        r5d r5dVar2 = r5dVar;
                        Bundle bundle2 = bundle;
                        po6 po6Var = this.b;
                        switch (b) {
                            case 0:
                                String str22 = "PLAYINTEGRITY_EXCEPTION_" + po6.E1(exc);
                                tg4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                                po6Var.Y1(bundle2, r5dVar2, str22);
                                return;
                            default:
                                tg4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + po6.E1(exc);
                                tg4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                po6Var.Y1(bundle2, r5dVar2, str3);
                                return;
                        }
                    }
                });
                return;
            }
            tg4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
            Y1(bundle, r5dVar, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
            return;
        }
        bundle.putString("phoneHash", r5dVar.phone_code_hash);
        m5d m5dVar = r5dVar.next_type;
        if (m5dVar == m5d.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (m5dVar == m5d.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (m5dVar == m5d.codeTypeSms) {
            bundle.putInt("nextType", 2);
        } else if (m5dVar == m5d.codeTypeMissedCall) {
            bundle.putInt("nextType", 11);
        } else if (m5dVar == m5d.codeTypeFragmentSms) {
            bundle.putInt("nextType", 15);
        }
        if (r5dVar.type instanceof t5d) {
            bundle.putInt("type", 1);
            bundle.putInt("length", r5dVar.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = r5dVar.timeout;
        if (i == 0) {
            boolean z2 = y21.a;
            i = 60;
            r5dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        s5d s5dVar2 = r5dVar.type;
        if (s5dVar2 instanceof u5d) {
            bundle.putInt("type", 4);
            bundle.putInt("length", r5dVar.type.length);
            a2(4, z, bundle, false);
        } else if (s5dVar2 instanceof x5d) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", r5dVar.type.pattern);
            a2(3, z, bundle, false);
        } else if (!(s5dVar2 instanceof b6d) && !(s5dVar2 instanceof w5d)) {
            if (s5dVar2 instanceof y5d) {
                bundle.putInt("type", 15);
                bundle.putString("url", r5dVar.type.url);
                bundle.putInt("length", r5dVar.type.length);
                a2(15, z, bundle, false);
            } else if (s5dVar2 instanceof z5d) {
                bundle.putInt("type", 11);
                bundle.putInt("length", r5dVar.type.length);
                bundle.putString("prefix", r5dVar.type.prefix);
                a2(11, z, bundle, false);
            } else if (s5dVar2 instanceof a6d) {
                bundle.putBoolean("googleSignInAllowed", s5dVar2.google_signin_allowed);
                a2(12, z, bundle, false);
            } else if (s5dVar2 instanceof v5d) {
                bundle.putBoolean("googleSignInAllowed", s5dVar2.google_signin_allowed);
                bundle.putString("emailPattern", r5dVar.type.email_pattern);
                bundle.putInt("length", r5dVar.type.length);
                bundle.putInt("nextPhoneLoginDate", r5dVar.type.next_phone_login_date);
                bundle.putInt("resetAvailablePeriod", r5dVar.type.reset_available_period);
                bundle.putInt("resetPendingDate", r5dVar.type.reset_pending_date);
                a2(14, z, bundle, false);
            } else if (s5dVar2 instanceof d6d) {
                String str3 = s5dVar2.beginning;
                if (str3 != null) {
                    bundle.putString("beginning", str3);
                }
                a2(16, z, bundle, false);
            } else if (s5dVar2 instanceof c6d) {
                String str4 = s5dVar2.beginning;
                if (str4 != null) {
                    bundle.putString("beginning", str4);
                }
                a2(17, z, bundle, false);
            }
        } else {
            bundle.putInt("type", 2);
            bundle.putInt("length", r5dVar.type.length);
            bundle.putBoolean("firebase", r5dVar.type instanceof w5d);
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
            tg4.g(e, true);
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
            tg4.g(e2, true);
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

    public final void J1(Bundle bundle, r5d r5dVar, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            tg4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, r5dVar, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        tLMethod.phone_code_hash = r5dVar.phone_code_hash;
        tLMethod.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ll6((byte) 0, this, r5dVar, bundle, z), 10);
    }

    public final void K1(String str, r5d r5dVar, Bundle bundle, boolean z, w0a w0aVar) {
        String str2;
        po6 po6Var;
        boolean optBoolean;
        boolean optBoolean2;
        e7g e7gVar = ((j9i) ((km9) w0aVar.a)).b;
        if (e7gVar == null) {
            str2 = null;
        } else {
            str2 = e7gVar.a;
        }
        if (str2 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = str;
            tLMethod.phone_code_hash = r5dVar.phone_code_hash;
            tLMethod.safety_net_token = str2;
            String[] split = str2.split("\\.");
            if (split.length > 0) {
                try {
                    po6Var = null;
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
                    optBoolean = jSONObject.optBoolean("basicIntegrity");
                    optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
                } catch (JSONException e) {
                    e = e;
                    po6Var = this;
                }
                try {
                    if (optBoolean) {
                        if (optBoolean2) {
                            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ll6((byte) 1, this, r5dVar, bundle, z), 10);
                            return;
                        } else if (!optBoolean2) {
                            tg4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                            Y1(bundle, r5dVar, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                            return;
                        } else {
                            return;
                        }
                    } else if (!optBoolean2) {
                        tg4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        Y1(bundle, r5dVar, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    } else {
                        tg4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        Y1(bundle, r5dVar, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    }
                } catch (JSONException e2) {
                    e = e2;
                    tg4.g(e, true);
                    tg4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                    po6Var.Y1(bundle, r5dVar, "SAFETYNET_JSON_EXCEPTION");
                    return;
                }
            }
            tg4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, r5dVar, "SAFETYNET_CANT_SPLIT");
            return;
        }
        tg4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
        Y1(bundle, r5dVar, "SAFETYNET_NULL_JWS");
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
            P1(ki6.M0(2131745632, null), ki6.M0(2131745676, "ResetAccountCancelledAlert"));
        } else if (tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("phoneFormated", str);
            bundle2.putString("phoneHash", str2);
            bundle2.putString("code", str3);
            bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
            bundle2.putInt("waitTime", Utilities.A(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
            a2(8, true, bundle2, false);
        } else {
            P1(ki6.M0(2131745632, null), tL_error.text);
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
            alertDialog$Builder.j(ki6.M0(2131747396, "OK"), null);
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

    public final void S1(j5d j5dVar, boolean z) {
        gj7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(j5dVar.user.id);
        b6f.h(this.currentAccount).b();
        gj7.w1(this.currentAccount).O();
        b6f.h(this.currentAccount).Y = this.H;
        b6f.h(this.currentAccount).v(j5dVar.user);
        b6f.h(this.currentAccount).u(true);
        xl7 b0 = xl7.b0(this.currentAccount);
        b0.a.b(new tk7(b0, true, (byte) 1));
        ArrayList arrayList = new ArrayList();
        arrayList.add(j5dVar.user);
        xl7.b0(this.currentAccount).r1(arrayList, null, true, true);
        gj7.w1(this.currentAccount).p4(j5dVar.user, false, false);
        hx2 r = hx2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new mw2(r, (byte) 0));
        Utilities.d.b(new yg7(gj7.w1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        eta n = eta.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new kk3(n, j, z, z2, str, i));
        gj7.w1(this.currentAccount).e3(true);
        gj7.w1(this.currentAccount).u3();
        gj7.w1(this.currentAccount).K(false);
        byte[] bArr = j5dVar.future_auth_token;
        if (bArr != null) {
            boolean z3 = y21.a;
            tg4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = qqg.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, j5dVar);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((j5d) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((j5d) arrayList2.get(i3)).getObjectSize());
                    ((j5d) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            tg4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            gj7 w1 = gj7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        sy6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = j5dVar.setup_password_required;
        int i4 = j5dVar.otherwise_relogin_days;
        if (getParentActivity() != null) {
            nm.p3(getParentActivity(), false);
        }
        D1();
        if (getParentActivity() instanceof LaunchActivity) {
            if (this.y) {
                this.y = false;
                this.u0 = true;
                ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new v94((byte) 2, z));
                this.u0 = false;
                finishFragment();
                return;
            }
            if (z && z4) {
                q2f q2fVar = new q2f(6, null);
                q2fVar.M = i4;
                q2fVar.N = true;
                presentFragment(q2fVar, true);
            } else {
                Bundle m = du2.m("afterSignup", z);
                dq6 dq6Var = new dq6();
                dq6Var.B0(m);
                presentFragment(dq6Var, true);
            }
            yv7.f(this.currentAccount).k(yv7.l0, new Object[0]);
            ki6.D0().V0(this.currentAccount, true);
            gm9.h0(true);
        } else if (getParentActivity() instanceof ExternalActionActivity) {
            ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
            externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
            externalActionActivity.c.Z();
            ActionBarLayout actionBarLayout = externalActionActivity.d;
            if (actionBarLayout != null) {
                actionBarLayout.Z();
            }
            zua zuaVar = externalActionActivity.e;
            if (zuaVar != null) {
                zuaVar.setVisibility(0);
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
                String M0 = ki6.M0(2131744285, "StopLoadingTitle");
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131744286, "StopLoading");
                alertDialog$Builder.j(ki6.M0(2131742658, "WaitMore"), null);
                alertDialog$Builder.g(ki6.M0(2131744294, "Stop"), new jl6(this, (byte) 0));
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
                fva fvaVar = this.b[i2];
                if (fvaVar instanceof oo6) {
                    int i3 = oo6.n0;
                    ((oo6) fvaVar).t();
                }
            }
        }
    }

    public final void W1(String str, r5d r5dVar) {
        if (this.fragmentView == null) {
            this.w0 = new oz5(this, str, r5dVar, (byte) 25);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, r5dVar, true);
    }

    public final void Y1(Bundle bundle, r5d r5dVar, String str) {
        if (!this.x0) {
            return;
        }
        O1(false, true);
        this.x0 = false;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = bundle.getString("phoneFormated");
        tLMethod.phone_code_hash = r5dVar.phone_code_hash;
        tLMethod.reason = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new i04(this, bundle, (byte) 20), 10);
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
                duration.setInterpolator(h63.f);
                this.d.addUpdateListener(new gl6(this, (byte) 0));
                this.d.addListener(new pl6(this, (byte) 0));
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
            duration2.setInterpolator(sw3.e);
            this.d.addUpdateListener(new gl6(this, (byte) 1));
            this.d.addListener(new pl6(this, (byte) 1));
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
        fva[] fvaVarArr = this.b;
        if (z) {
            fva fvaVar = fvaVarArr[this.a];
            fva fvaVar2 = fvaVarArr[i];
            this.a = i;
            ImageView imageView = this.Y;
            if (fvaVar2.b() || this.y) {
                i3 = 0;
            }
            imageView.setVisibility(i3);
            fvaVar2.m(bundle, false);
            setParentActivityTitle(fvaVar2.getHeaderName());
            fvaVar2.j();
            Point point = nm.q;
            int i4 = point.x;
            if (z2) {
                i4 = -i4;
            }
            fvaVar2.setX(i4);
            fvaVar2.setVisibility(0);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(new yx(this, z3, fvaVar, (byte) 6));
            Property property = View.TRANSLATION_X;
            int i5 = point.x;
            if (!z2) {
                i5 = -i5;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(fvaVar, property, i5), ObjectAnimator.ofFloat(fvaVar2, property, 0.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            Z1(fvaVar2.a(), true);
            return;
        }
        ImageView imageView2 = this.Y;
        if (!fvaVarArr[i].b() && !this.y) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        imageView2.setVisibility(i2);
        fvaVarArr[this.a].setVisibility(8);
        fvaVarArr[this.a].g();
        this.a = i;
        fvaVarArr[i].m(bundle, false);
        fvaVarArr[i].setVisibility(0);
        setParentActivityTitle(fvaVarArr[i].getHeaderName());
        fvaVarArr[i].j();
        Z1(fvaVarArr[i].a(), false);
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
            nm.h3(new kl6(this, z, z2, z3));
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
                    kl6 kl6Var = new kl6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = kl6Var;
                    nm.i3(kl6Var, 2000L);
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
            ofFloat.addListener(new vl4(this, z, (byte) 11));
            ofFloat.addUpdateListener(new gl6(this, (byte) 2));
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
                    tg4.g(e, true);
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
                    tg4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override
    public final android.view.View createView(android.content.Context r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.createView(android.content.Context):android.view.View");
    }

    public final boolean d2(View view) {
        if (!H1()) {
            return nm.J3(view);
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V1) {
            h2(true, false);
        } else if (i == yv7.u1 && this.n0) {
            gj7 messagesController = getMessagesController();
            if (!messagesController.A3.contains("SETUP_LOGIN_EMAIL") && !messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                finishFragment();
            }
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        fl6 fl6Var = this.F0;
        if (fl6Var != null) {
            nm.r(fl6Var);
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
            animate.alpha(f).withEndAction(new a6f(this, z, (byte) 26)).start();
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
        String M0 = ki6.M0(2131745658, "ResetMyAccountWarningText");
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = ki6.M0(2131745660, "ResetMyAccountWarning");
        alertDialog$Builder.j(ki6.M0(2131745659, "ResetMyAccountWarningReset"), new yu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
        showDialog(zeVar);
    }

    public final void g2() {
        boolean z;
        this.fragmentView.setBackgroundColor(aje.v0(null, aje.X5, false));
        ImageView imageView = this.Y;
        int i = aje.A6;
        int v0 = aje.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = aje.c6;
        int v02 = aje.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = aje.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = aje.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = aje.J9;
        radialProgressView.setProgressColor(aje.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(aje.v0(null, aje.I9, false));
        this.Q.setBackgroundColor(aje.v0(null, i3, false));
        for (fva fvaVar : this.b) {
            fvaVar.updateColors();
        }
        h73 h73Var = this.c;
        f73 f73Var = h73Var.a;
        int v05 = aje.v0(null, aje.A6, false);
        if (v05 != h73Var.s || f73Var.getColorFilter() == null) {
            h73Var.s = v05;
            f73Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = aje.v0(null, aje.c6, false);
        int p = ro2.p(v06, 30);
        if (v06 != h73Var.w) {
            z = true;
        } else {
            z = false;
        }
        h73Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = h73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() != null) {
                    if (z) {
                        aje.G1(view.getBackground(), v06, false);
                        aje.G1(view.getBackground(), p, true);
                    }
                } else {
                    h73.a(i4, view);
                }
                if (view instanceof g73) {
                    ((g73) view).updateColors();
                }
            }
            i4++;
        }
        eo6 eo6Var = this.f0;
        if (eo6Var != null) {
            int i5 = eo6.J;
            eo6Var.b();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return sxh.a(new v20(this, (byte) 9), aje.A6, aje.x6, aje.B6, aje.c6, aje.J9, aje.I9, aje.e6, aje.f6, aje.C6, aje.k7, aje.s6, aje.c7, aje.k6, aje.Fi, aje.K9, aje.j7, aje.D6, aje.S6, aje.Q6, aje.R6, aje.b5, aje.k5, aje.d5);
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
                } else if ((getMessagesController().q3 && !fna.v1.isEmpty()) || z5) {
                    this.b0.b(true, z4, z);
                    if (this.E0) {
                        return;
                    }
                    fl6 fl6Var = this.F0;
                    if (fl6Var != null) {
                        nm.r(fl6Var);
                    }
                    this.E0 = true;
                    fl6 fl6Var2 = new fl6(this, (byte) 1);
                    this.F0 = fl6Var2;
                    nm.i3(fl6Var2, 5000L);
                } else {
                    e2(false, z);
                }
            }
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ro2.h(aje.v0(null, aje.X5, true)) > 0.699999988079071d) {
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
        bn6 bn6Var = (bn6) this.b[5];
        if (bn6Var != null) {
            bn6Var.R.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            fva[] fvaVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (fva fvaVar : fvaVarArr) {
                        if (fvaVar != null) {
                            fvaVar.f();
                        }
                    }
                    D1();
                }
                return true;
            } else if (i == 6) {
                if (z) {
                    fvaVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i != 7 && i != 8) {
                if ((i < 1 || i > 4) && i != 11 && i != 15) {
                    if (i == 5) {
                        if (z) {
                            ((bn6) fvaVarArr[i]).x.callOnClick();
                            return false;
                        }
                    } else if (i == 9) {
                        if (z) {
                            fvaVarArr[i].c(true);
                            a2(7, true, null, true);
                            return false;
                        }
                    } else if (i == 10) {
                        if (z) {
                            fvaVarArr[i].c(true);
                            a2(9, true, null, true);
                            return false;
                        }
                    } else if (i == 13) {
                        if (z) {
                            fvaVarArr[i].c(true);
                            a2(12, true, null, true);
                            return false;
                        }
                    } else if (z && fvaVarArr[i].c(true)) {
                        a2(0, true, null, true);
                        return false;
                    }
                } else if (z && fvaVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (z) {
                fvaVarArr[i].c(true);
                a2(6, true, null, true);
            }
        }
        return false;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        eo6 eo6Var = this.f0;
        if (eo6Var != null) {
            int i = eo6.J;
            eo6Var.a();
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
                nm.i3(new fl6(this, (byte) 0), 200L);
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
        getNotificationCenter().b(this, yv7.V1);
        getNotificationCenter().b(this, yv7.u1);
        if (this.J == 0) {
            gj7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new TLMethod<>(), new ld7(messagesController, (byte) 25), 10);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        Runnable[] runnableArr;
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            fva[] fvaVarArr = this.b;
            if (i >= fvaVarArr.length) {
                break;
            }
            fva fvaVar = fvaVarArr[i];
            if (fvaVar != null) {
                fvaVar.f();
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
        getNotificationCenter().n(this, yv7.V1);
        getNotificationCenter().n(this, yv7.u1);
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
                    oo6 oo6Var = (oo6) this.b[i2];
                    int i3 = oo6.n0;
                    Activity parentActivity = oo6Var.m0.getParentActivity();
                    if (parentActivity != null) {
                        if (t4.j(a.b)) {
                            oo6Var.R = true;
                            oo6Var.h(null);
                        } else if (!oo6Var.b0 && !parentActivity.shouldShowRequestPermissionRationale(t4.l())) {
                            try {
                                parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        }
                    }
                }
            } else if (i == 6) {
                this.w = false;
                int i4 = this.a;
                if (i4 == 0) {
                    fva fvaVar = this.b[i4];
                    ((oo6) fvaVar).R = true;
                    fvaVar.h(null);
                }
            } else if (i == 7) {
                this.x = false;
                int i5 = this.a;
                if (i5 == 0) {
                    ((oo6) this.b[i5]).q();
                }
                V1();
            } else if (i == 20) {
                if (z) {
                    ((bn6) this.b[5]).R.l();
                }
            } else if (i == 151 && z) {
                bn6 bn6Var = (bn6) this.b[5];
                bn6Var.post(new ol6(bn6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void onResume() {
        fva fvaVar;
        int i;
        fva[] fvaVarArr = this.b;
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
                fva fvaVar2 = fvaVarArr[i2];
                if ((fvaVar2 instanceof un6) && (i = ((un6) fvaVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    fvaVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (fvaVar = fvaVarArr[i3]) != null) {
            fvaVar.j();
        }
        if (H1()) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 >= 0 && i4 < fvaVarArr.length) {
            fvaVarArr[i4].i();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView != null && this.Y != null && this.b0 != null && this.a0 != null && this.Z != null && this.R != null && this.Q != null && this.c != null) {
                for (fva fvaVar : this.b) {
                    if (fvaVar == null) {
                        return;
                    }
                }
                g2();
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
                fva fvaVar = this.b[i];
                if (fvaVar != null) {
                    fvaVar.l(bundle2);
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
            tg4.g(e, true);
        }
    }

    public po6() {
        super(null);
        this.b = new fva[19];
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
