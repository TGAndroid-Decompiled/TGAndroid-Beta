package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mb8 extends e implements ax7 {
    public TextView A0;
    public HashMap A1;
    public nke B0;
    public HashMap B1;
    public nke C0;
    public final HashMap C1;
    public tma D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public l01 F1;
    public TextView G0;
    public boolean G1;
    public r5d H;
    public TextView H0;
    public final ra8 H1;
    public final upc I;
    public TextView I0;
    public String I1;
    public upc J;
    public h64 J0;
    public kv7 J1;
    public ArrayList K;
    public fje K0;
    public kf4 K1;
    public final xpc L;
    public fje L0;
    public l01 L1;
    public final xpc M;
    public ImageView M0;
    public byte M1;
    public j6d N;
    public TextView N0;
    public final axa[] N1;
    public y8d O;
    public TextView O0;
    public ze O1;
    public r7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public ty2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public ty2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public nke V;
    public w22 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public aje Y;
    public final ArrayList Y0;
    public aje Z;
    public final HashMap Z0;
    public String a;
    public aje a0;
    public final HashMap a1;
    public final int b;
    public nke b0;
    public final HashMap b1;
    public long c;
    public EditTextBoldCursor[] c0;
    public HashMap c1;
    public final String d;
    public ViewGroup[] d0;
    public boolean d1;
    public final String e;
    public EditTextBoldCursor[] e0;
    public boolean e1;
    public boolean f;
    public ScrollView f0;
    public long f1;
    public LinearLayout g0;
    public byte[] g1;
    public final String h;
    public LinearLayout h0;
    public String h1;
    public LinearLayout i0;
    public byte[] i1;
    public LinearLayout j0;
    public boolean j1;
    public LinearLayout k0;
    public boolean k1;
    public LinearLayout l0;
    public mb8 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public bm5 n0;
    public n8a n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public tma p0;
    public n8a p1;
    public tma q0;
    public n8a q1;
    public final String r;
    public fje r0;
    public final HashMap r1;
    public String s;
    public fje s0;
    public final HashMap s1;
    public fje t0;
    public final HashMap t1;
    public fje u0;
    public final HashMap u1;
    public nke v0;
    public final HashMap v1;
    public String w;
    public int w0;
    public final HashMap w1;
    public String x;
    public final boolean[] x0;
    public final HashMap x1;
    public final int[] y;
    public boolean y0;
    public final HashMap y1;
    public boolean z0;
    public final HashMap z1;

    public mb8(int i, long j, String str, String str2, String str3, String str4, String str5, r5d r5dVar, j6d j6dVar) {
        this(i, r5dVar, j6dVar, (upc) null, (xpc) null, (upc) null, (xpc) null, (HashMap) null, (HashMap) null);
        int i2;
        String q1;
        String str6;
        String str7;
        String str8;
        String str9;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.h = str;
        this.r = str2;
        this.n = str5;
        if (i == 0 && !r5dVar.errors.isEmpty()) {
            try {
                Collections.sort(r5dVar.errors, new b27(this));
                int size = r5dVar.errors.size();
                int i3 = 0;
                while (i3 < size) {
                    ypc ypcVar = r5dVar.errors.get(i3);
                    byte[] bArr = null;
                    if (ypcVar instanceof dqc) {
                        dqc dqcVar = (dqc) ypcVar;
                        q1 = q1(dqcVar.type);
                        str6 = dqcVar.text;
                        bArr = dqcVar.file_hash;
                        str7 = null;
                        str8 = "front";
                    } else if (ypcVar instanceof eqc) {
                        eqc eqcVar = (eqc) ypcVar;
                        q1 = q1(eqcVar.type);
                        str6 = eqcVar.text;
                        bArr = eqcVar.file_hash;
                        str7 = null;
                        str8 = "reverse";
                    } else if (ypcVar instanceof fqc) {
                        fqc fqcVar = (fqc) ypcVar;
                        q1 = q1(fqcVar.type);
                        str6 = fqcVar.text;
                        bArr = fqcVar.file_hash;
                        str7 = null;
                        str8 = "selfie";
                    } else {
                        if (ypcVar instanceof gqc) {
                            gqc gqcVar = (gqc) ypcVar;
                            q1 = q1(gqcVar.type);
                            str6 = gqcVar.text;
                            bArr = gqcVar.file_hash;
                            str7 = null;
                        } else if (ypcVar instanceof hqc) {
                            hqc hqcVar = (hqc) ypcVar;
                            q1 = q1(hqcVar.type);
                            str6 = hqcVar.text;
                            str7 = null;
                        } else {
                            if (ypcVar instanceof bqc) {
                                bqc bqcVar = (bqc) ypcVar;
                                q1 = q1(bqcVar.type);
                                str6 = bqcVar.text;
                                bArr = bqcVar.file_hash;
                                str7 = null;
                            } else if (ypcVar instanceof cqc) {
                                cqc cqcVar = (cqc) ypcVar;
                                q1 = q1(cqcVar.type);
                                str6 = cqcVar.text;
                                str7 = null;
                            } else if (ypcVar instanceof zpc) {
                                zpc zpcVar = (zpc) ypcVar;
                                q1 = q1(zpcVar.type);
                                str6 = zpcVar.text;
                                bArr = zpcVar.hash;
                                str7 = null;
                                str8 = "error_all";
                            } else {
                                if (ypcVar instanceof aqc) {
                                    aqc aqcVar = (aqc) ypcVar;
                                    int i4 = 0;
                                    while (i4 < r5dVar.values.size()) {
                                        hpc hpcVar = r5dVar.values.get(i4).data;
                                        if (hpcVar != null && Arrays.equals(hpcVar.data_hash, aqcVar.data_hash)) {
                                            q1 = q1(aqcVar.type);
                                            str6 = aqcVar.text;
                                            String str10 = aqcVar.field;
                                            bArr = aqcVar.data_hash;
                                            str7 = str10;
                                            str8 = "data";
                                        } else {
                                            i4++;
                                            size = size;
                                        }
                                    }
                                }
                                i2 = size;
                                i3++;
                                size = i2;
                            }
                            str8 = "files";
                        }
                        str8 = "translation";
                    }
                    HashMap hashMap = (HashMap) this.y1.get(q1);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        i2 = size;
                        this.y1.put(q1, hashMap);
                        this.z1.put(q1, str6);
                    } else {
                        i2 = size;
                    }
                    if (bArr != null) {
                        str9 = Base64.encodeToString(bArr, 2);
                    } else {
                        str9 = "";
                    }
                    switch (str8.hashCode()) {
                        case -1840647503:
                            if (!str8.equals("translation")) {
                                continue;
                            } else if (bArr != null) {
                                hashMap.put("translation" + str9, str6);
                                break;
                            } else {
                                hashMap.put("translation_all", str6);
                                break;
                            }
                        case -906020504:
                            if (str8.equals("selfie")) {
                                hashMap.put("selfie" + str9, str6);
                                break;
                            } else {
                                continue;
                            }
                        case 3076010:
                            if (!str8.equals("data")) {
                                continue;
                            } else if (str7 == null) {
                                break;
                            } else {
                                hashMap.put(str7, str6);
                                break;
                            }
                        case 97434231:
                            if (!str8.equals("files")) {
                                continue;
                            } else if (bArr != null) {
                                hashMap.put("files" + str9, str6);
                                break;
                            } else {
                                hashMap.put("files_all", str6);
                                break;
                            }
                        case 97705513:
                            if (str8.equals("front")) {
                                hashMap.put("front" + str9, str6);
                                break;
                            } else {
                                continue;
                            }
                        case 329856746:
                            if (str8.equals("error_all")) {
                                hashMap.put("error_all", str6);
                                break;
                            } else {
                                continue;
                            }
                        case 1099846370:
                            if (str8.equals("reverse")) {
                                hashMap.put("reverse" + str9, str6);
                                break;
                            } else {
                                continue;
                            }
                        default:
                            continue;
                    }
                    i3++;
                    size = i2;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static int H0(mb8 mb8Var) {
        return mb8Var.currentAccount;
    }

    public static boolean a1(byte[] bArr, Long l) {
        if (bArr == null || bArr.length != 32) {
            return false;
        }
        int i = 0;
        for (byte b : bArr) {
            i += b & 255;
        }
        if (i % 255 != 239) {
            return false;
        }
        if (l != null && Utilities.g(Utilities.o(bArr.length, bArr, 0)) != l.longValue()) {
            return false;
        }
        return true;
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    ane.l(editTextBoldCursor, 30, yle.A6, null);
                    if (z) {
                        ane.l(editTextBoldCursor, 34, yle.B6, null);
                        ane.l(editTextBoldCursor, 35, yle.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            ane.F(editTextBoldCursor, yle.e6, yle.f6, yle.j7, null);
                            if (editTextBoldCursor.getPaddingLeft() != paddingLeft || editTextBoldCursor.getPaddingTop() != paddingTop || editTextBoldCursor.getPaddingRight() != paddingRight || editTextBoldCursor.getPaddingBottom() != paddingBottom) {
                                editTextBoldCursor.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static String i1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr != null && bArr2 != null && bArr2.length == 32 && bArr3 != null && bArr3.length == 32) {
            byte[] s = Utilities.s(bArr2, bArr3);
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            int length = bArr.length;
            byte[] bArr6 = new byte[length];
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
            if (Arrays.equals(Utilities.o(length, bArr6, 0), bArr3)) {
                int i = bArr6[0] & 255;
                return new String(bArr6, i, length - i);
            }
            return null;
        }
        return null;
    }

    public static String o1(n8a n8aVar) {
        byte[] bArr;
        if (n8aVar != null) {
            jpc jpcVar = n8aVar.b;
            if (jpcVar != null && (bArr = jpcVar.file_hash) != null) {
                return Base64.encodeToString(bArr, 2);
            }
            byte[] bArr2 = n8aVar.f;
            if (bArr2 != null) {
                return Base64.encodeToString(bArr2, 2);
            }
            return "";
        }
        return "";
    }

    public static int p1(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2006252145:
                if (str.equals("residence_country_code")) {
                    c = 0;
                    break;
                }
                break;
            case -1537298398:
                if (str.equals("last_name_native")) {
                    c = 1;
                    break;
                }
                break;
            case -1249512767:
                if (str.equals("gender")) {
                    c = 2;
                    break;
                }
                break;
            case -796150911:
                if (str.equals("street_line1")) {
                    c = 3;
                    break;
                }
                break;
            case -796150910:
                if (str.equals("street_line2")) {
                    c = 4;
                    break;
                }
                break;
            case -160985414:
                if (str.equals("first_name")) {
                    c = 5;
                    break;
                }
                break;
            case 3053931:
                if (str.equals("city")) {
                    c = 6;
                    break;
                }
                break;
            case 109757585:
                if (str.equals("state")) {
                    c = 7;
                    break;
                }
                break;
            case 421072629:
                if (str.equals("middle_name")) {
                    c = '\b';
                    break;
                }
                break;
            case 451516732:
                if (str.equals("first_name_native")) {
                    c = '\t';
                    break;
                }
                break;
            case 475919162:
                if (str.equals("expiry_date")) {
                    c = '\n';
                    break;
                }
                break;
            case 506677093:
                if (str.equals("document_no")) {
                    c = 11;
                    break;
                }
                break;
            case 1168724782:
                if (str.equals("birth_date")) {
                    c = '\f';
                    break;
                }
                break;
            case 1181577377:
                if (str.equals("middle_name_native")) {
                    c = '\r';
                    break;
                }
                break;
            case 1481071862:
                if (str.equals("country_code")) {
                    c = 14;
                    break;
                }
                break;
            case 2002465324:
                if (str.equals("post_code")) {
                    c = 15;
                    break;
                }
                break;
            case 2013122196:
                if (str.equals("last_name")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 26;
            case 1:
            case 16:
                return 22;
            case 2:
                return 24;
            case 3:
                return 29;
            case 4:
                return 30;
            case 5:
            case '\t':
                return 20;
            case 6:
                return 32;
            case 7:
                return 33;
            case '\b':
            case '\r':
                return 21;
            case '\n':
                return 28;
            case 11:
                return 27;
            case '\f':
                return 23;
            case 14:
                return 25;
            case 15:
                return 31;
            default:
                return 100;
        }
    }

    public static String q1(jqc jqcVar) {
        if (jqcVar == jqc.secureValueTypePersonalDetails) {
            return "personal_details";
        }
        if (jqcVar == jqc.secureValueTypePassport) {
            return "passport";
        }
        if (jqcVar == jqc.secureValueTypeInternalPassport) {
            return "internal_passport";
        }
        if (jqcVar == jqc.secureValueTypeDriverLicense) {
            return "driver_license";
        }
        if (jqcVar == jqc.secureValueTypeIdentityCard) {
            return "identity_card";
        }
        if (jqcVar == jqc.secureValueTypeUtilityBill) {
            return "utility_bill";
        }
        if (jqcVar == jqc.secureValueTypeAddress) {
            return "address";
        }
        if (jqcVar == jqc.secureValueTypeBankStatement) {
            return "bank_statement";
        }
        if (jqcVar == jqc.secureValueTypeRentalAgreement) {
            return "rental_agreement";
        }
        if (jqcVar == jqc.secureValueTypeTemporaryRegistration) {
            return "temporary_registration";
        }
        if (jqcVar == jqc.secureValueTypePassportRegistration) {
            return "passport_registration";
        }
        if (jqcVar == jqc.secureValueTypeEmail) {
            return "email";
        }
        if (jqcVar == jqc.secureValueTypePhone) {
            return "phone";
        }
        return "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % 255;
        if (i3 != 239) {
            int nextInt = Utilities.b.nextInt(32);
            int i4 = (bArr[nextInt] & 255) + (239 - i3);
            if (i4 < 255) {
                i4 += 255;
            }
            bArr[nextInt] = (byte) (i4 % 255);
        }
        return bArr;
    }

    public static String s1(jqc jqcVar) {
        if (jqcVar == jqc.secureValueTypePassport) {
            return fj6.M0(2131754671, null);
        }
        if (jqcVar == jqc.secureValueTypeDriverLicense) {
            return fj6.M0(2131754676, null);
        }
        if (jqcVar == jqc.secureValueTypeIdentityCard) {
            return fj6.M0(2131754673, null);
        }
        if (jqcVar == jqc.secureValueTypeUtilityBill) {
            return fj6.M0(2131754666, null);
        }
        if (jqcVar == jqc.secureValueTypeBankStatement) {
            return fj6.M0(2131754677, null);
        }
        if (jqcVar == jqc.secureValueTypeRentalAgreement) {
            return fj6.M0(2131754668, null);
        }
        if (jqcVar == jqc.secureValueTypeInternalPassport) {
            return fj6.M0(2131754672, null);
        }
        if (jqcVar == jqc.secureValueTypePassportRegistration) {
            return fj6.M0(2131754670, null);
        }
        if (jqcVar == jqc.secureValueTypeTemporaryRegistration) {
            return fj6.M0(2131754667, null);
        }
        if (jqcVar == jqc.secureValueTypePhone) {
            return fj6.M0(2131754669, null);
        }
        if (jqcVar == jqc.secureValueTypeEmail) {
            return fj6.M0(2131754675, null);
        }
        return "";
    }

    public static int u0(mb8 mb8Var) {
        return mb8Var.currentAccount;
    }

    public static boolean v1(jqc jqcVar) {
        if (jqcVar != jqc.secureValueTypeUtilityBill && jqcVar != jqc.secureValueTypeBankStatement && jqcVar != jqc.secureValueTypePassportRegistration && jqcVar != jqc.secureValueTypeTemporaryRegistration && jqcVar != jqc.secureValueTypeRentalAgreement) {
            return false;
        }
        return true;
    }

    public static boolean w1(jqc jqcVar) {
        if (jqcVar != jqc.secureValueTypeDriverLicense && jqcVar != jqc.secureValueTypePassport && jqcVar != jqc.secureValueTypeInternalPassport && jqcVar != jqc.secureValueTypeIdentityCard) {
            return false;
        }
        return true;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 17), new ia8(this, (byte) 0), 10), this.classGuid);
        } else if (getParentActivity() == null) {
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            alertDialog$Builder.g(fj6.M0(2131745598, null), new ha8(this, (byte) 4));
            String M0 = fj6.M0(2131745599, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131745601, null);
            showDialog(zeVar);
        }
    }

    public final void B1() {
        i6f i6fVar = new i6f(this.currentAccount, 0, this.N);
        i6fVar.b0 = true;
        presentFragment(i6fVar);
    }

    public final void C1(k8d k8dVar) {
        j6d j6dVar = this.N;
        j6dVar.email_unconfirmed_pattern = k8dVar.email_pattern;
        presentFragment(new i6f(this.currentAccount, 4, j6dVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        upc upcVar;
        upc upcVar2;
        upc upcVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            tpc tpcVar = this.H.required_types.get(i3);
            if (tpcVar instanceof upc) {
                upcVar = (upc) tpcVar;
            } else {
                if (tpcVar instanceof vpc) {
                    vpc vpcVar = (vpc) tpcVar;
                    if (vpcVar.types.isEmpty()) {
                        continue;
                    } else {
                        tpc tpcVar2 = vpcVar.types.get(0);
                        if (tpcVar2 instanceof upc) {
                            upc upcVar4 = (upc) tpcVar2;
                            int size2 = vpcVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    tpc tpcVar3 = vpcVar.types.get(i4);
                                    if (tpcVar3 instanceof upc) {
                                        upc upcVar5 = (upc) tpcVar3;
                                        if (t1(upcVar5, true) != null) {
                                            upcVar = upcVar5;
                                            break;
                                        }
                                    }
                                    i4++;
                                } else {
                                    upcVar = upcVar4;
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    continue;
                }
            }
            xpc t1 = t1(upcVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                lb8 lb8Var = (lb8) hashMap2.get(upcVar);
                if (lb8Var == null && (upcVar2 = (upc) hashMap.get(upcVar)) != null) {
                    lb8Var = (lb8) hashMap2.get(upcVar2);
                }
                nm.E3(lb8Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(upcVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                lb8 lb8Var2 = (lb8) hashMap2.get(upcVar);
                if (lb8Var2 == null && (upcVar3 = (upc) hashMap.get(upcVar)) != null) {
                    lb8Var2 = (lb8) hashMap2.get(upcVar3);
                }
                nm.E3(lb8Var2);
                return;
            }
            boolean z = upcVar.selfie_required;
            boolean z2 = upcVar.translation_required;
            ?? obj = new Object();
            obj.a = t1;
            obj.b = z;
            obj.c = z2;
            arrayList2.add(obj);
        }
        Y1(false, true);
        ?? tLMethod = new TLMethod();
        tLMethod.value_hashes = new ArrayList<>();
        tLMethod.bot_id = this.c;
        tLMethod.scope = this.h;
        String str = this.r;
        tLMethod.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            sa8 sa8Var = (sa8) arrayList2.get(i5);
            xpc xpcVar = sa8Var.a;
            JSONObject jSONObject2 = new JSONObject();
            qpc qpcVar = xpcVar.plain_data;
            if (qpcVar != null) {
                if (qpcVar instanceof rpc) {
                    rpc rpcVar = (rpc) qpcVar;
                } else if (qpcVar instanceof spc) {
                    spc spcVar = (spc) qpcVar;
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    hpc hpcVar = xpcVar.data;
                    if (hpcVar != null) {
                        byte[] j1 = j1(hpcVar.secret, hpcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(xpcVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (!xpcVar.files.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = xpcVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            jpc jpcVar = (jpc) xpcVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(jpcVar.secret, jpcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(jpcVar.file_hash, 2));
                                    jSONObject4.put("secret", Base64.encodeToString(j12, 2));
                                    jSONArray.put(jSONObject4);
                                    i6++;
                                    size4 = i7;
                                    size3 = i;
                                    i5 = i2;
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        i = size3;
                        i2 = i5;
                        jSONObject3.put("files", jSONArray);
                    } else {
                        i = size3;
                        i2 = i5;
                    }
                    ipc ipcVar = xpcVar.front_side;
                    if (ipcVar instanceof jpc) {
                        jpc jpcVar2 = (jpc) ipcVar;
                        byte[] j13 = j1(jpcVar2.secret, jpcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(jpcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    ipc ipcVar2 = xpcVar.reverse_side;
                    if (ipcVar2 instanceof jpc) {
                        jpc jpcVar3 = (jpc) ipcVar2;
                        byte[] j14 = j1(jpcVar3.secret, jpcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(jpcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (sa8Var.b) {
                        ipc ipcVar3 = xpcVar.selfie;
                        if (ipcVar3 instanceof jpc) {
                            jpc jpcVar4 = (jpc) ipcVar3;
                            byte[] j15 = j1(jpcVar4.secret, jpcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(jpcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (sa8Var.c && !xpcVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = xpcVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            jpc jpcVar5 = (jpc) xpcVar.translation.get(i8);
                            byte[] j16 = j1(jpcVar5.secret, jpcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(jpcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(xpcVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                ?? tLObject = new TLObject();
                tLObject.type = xpcVar.type;
                tLObject.hash = xpcVar.hash;
                tLMethod.value_hashes.add(tLObject);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            ?? tLObject2 = new TLObject();
            tLObject2.type = xpcVar.type;
            tLObject2.hash = xpcVar.hash;
            tLMethod.value_hashes.add(tLObject2);
            i5 = i2 + 1;
            arrayList2 = arrayList;
            size3 = i;
        }
        JSONObject jSONObject9 = new JSONObject();
        try {
            jSONObject9.put("secure_data", jSONObject);
        } catch (Exception unused5) {
        }
        Object obj2 = this.d;
        if (obj2 != null) {
            try {
                jSONObject9.put("payload", obj2);
            } catch (Exception unused6) {
            }
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            try {
                jSONObject9.put("nonce", obj3);
            } catch (Exception unused7) {
            }
        }
        vn2 l1 = l1(nm.k1(jSONObject9.toString()));
        ?? tLObject3 = new TLObject();
        tLMethod.credentials = tLObject3;
        tLObject3.hash = (byte[]) l1.e;
        tLObject3.data = (byte[]) l1.d;
        try {
            String replace = str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "");
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(replace, 0))));
            tLMethod.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            ug4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ia8(this, b)), this.classGuid);
    }

    public final void E1(java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb8.E1(java.lang.String, boolean):void");
    }

    public final void F1(n8a n8aVar, int i) {
        String str = n8aVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            n8a n8aVar2 = this.n1;
            if (n8aVar2 != null) {
                kb8 kb8Var = (kb8) hashMap.remove(n8aVar2);
                if (kb8Var != null) {
                    this.k0.removeView(kb8Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            n8a n8aVar3 = this.p1;
            if (n8aVar3 != null) {
                kb8 kb8Var2 = (kb8) hashMap.remove(n8aVar3);
                if (kb8Var2 != null) {
                    this.i0.removeView(kb8Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            n8a n8aVar4 = this.q1;
            if (n8aVar4 != null) {
                kb8 kb8Var3 = (kb8) hashMap.remove(n8aVar4);
                if (kb8Var3 != null) {
                    this.j0.removeView(kb8Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, n8aVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        pg4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(n8aVar, i);
        e2(i);
    }

    public final void G1(TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, epd epdVar) {
        if (tL_error == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", str);
            mb8 mb8Var = new mb8(7, this.H, this.N, this.I, (xpc) null, (upc) null, (xpc) null, hashMap, (HashMap) null);
            mb8Var.currentAccount = this.currentAccount;
            mb8Var.i1 = this.i1;
            mb8Var.g1 = this.g1;
            mb8Var.F1 = l01Var;
            mb8Var.O = (y8d) tLObject;
            presentFragment(mb8Var, true);
            return;
        }
        qk.c0(this.currentAccount, tL_error, this, epdVar, str);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ia8(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        ze zeVar = this.O1;
        if (zeVar == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.O1 == null) {
            ze zeVar = new ze(3, null, getParentActivity());
            this.O1 = zeVar;
            zeVar.m0 = false;
            zeVar.show();
        }
    }

    public final void K1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        nm.E3(view);
        T1(view);
    }

    public final void L1(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        if (z) {
            this.c0[0].setText("");
        }
        nm.E3(this.c0[0]);
    }

    public final void M1(boolean z) {
        String obj;
        if (z) {
            obj = null;
        } else {
            obj = this.c0[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                L1(false);
                return;
            }
            Y1(true, true);
        }
        Utilities.e.b(new kz6(this, z, obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jqc jqcVar = jqc.secureValueTypePhone;
        if (u1(jqcVar)) {
            arrayList.add(fj6.M0(2131754669, null));
            arrayList2.add(jqcVar);
        }
        jqc jqcVar2 = jqc.secureValueTypeEmail;
        if (u1(jqcVar2)) {
            arrayList.add(fj6.M0(2131754675, null));
            arrayList2.add(jqcVar2);
        }
        jqc jqcVar3 = jqc.secureValueTypePersonalDetails;
        if (u1(jqcVar3)) {
            arrayList.add(fj6.M0(2131754674, null));
            arrayList2.add(jqcVar3);
        }
        jqc jqcVar4 = jqc.secureValueTypePassport;
        if (u1(jqcVar4)) {
            arrayList.add(fj6.M0(2131754671, null));
            arrayList2.add(jqcVar4);
        }
        jqc jqcVar5 = jqc.secureValueTypeInternalPassport;
        if (u1(jqcVar5)) {
            arrayList.add(fj6.M0(2131754672, null));
            arrayList2.add(jqcVar5);
        }
        jqc jqcVar6 = jqc.secureValueTypePassportRegistration;
        if (u1(jqcVar6)) {
            arrayList.add(fj6.M0(2131754670, null));
            arrayList2.add(jqcVar6);
        }
        jqc jqcVar7 = jqc.secureValueTypeTemporaryRegistration;
        if (u1(jqcVar7)) {
            arrayList.add(fj6.M0(2131754667, null));
            arrayList2.add(jqcVar7);
        }
        jqc jqcVar8 = jqc.secureValueTypeIdentityCard;
        if (u1(jqcVar8)) {
            arrayList.add(fj6.M0(2131754673, null));
            arrayList2.add(jqcVar8);
        }
        jqc jqcVar9 = jqc.secureValueTypeDriverLicense;
        if (u1(jqcVar9)) {
            arrayList.add(fj6.M0(2131754676, null));
            arrayList2.add(jqcVar9);
        }
        jqc jqcVar10 = jqc.secureValueTypeAddress;
        if (u1(jqcVar10)) {
            arrayList.add(fj6.M0(2131754678, null));
            arrayList2.add(jqcVar10);
        }
        jqc jqcVar11 = jqc.secureValueTypeUtilityBill;
        if (u1(jqcVar11)) {
            arrayList.add(fj6.M0(2131754666, null));
            arrayList2.add(jqcVar11);
        }
        jqc jqcVar12 = jqc.secureValueTypeBankStatement;
        if (u1(jqcVar12)) {
            arrayList.add(fj6.M0(2131754677, null));
            arrayList2.add(jqcVar12);
        }
        jqc jqcVar13 = jqc.secureValueTypeRentalAgreement;
        if (u1(jqcVar13)) {
            arrayList.add(fj6.M0(2131754668, null));
            arrayList2.add(jqcVar13);
        }
        if (getParentActivity() != null && !arrayList.isEmpty()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131747028, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new zi((Object) this, arrayList2, (byte) 7));
            showDialog(zeVar);
        }
    }

    public final void O1() {
        boolean z;
        int size;
        if (getParentActivity() == null) {
            return;
        }
        byte b = this.W0;
        ArrayList arrayList = this.m1;
        int i = 1;
        if (b == 0 && arrayList.size() >= 20) {
            X1(fj6.M0(2131689472, null), fj6.a0("PassportUploadMaxReached", null, 2131746983, fj6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        w22 w22Var = this.V0;
        byte b2 = this.W0;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        w22Var.b3 = z;
        if (b2 == 0) {
            size = arrayList.size();
        } else {
            if (b2 == 4) {
                size = this.o1.size();
            }
            w22Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        i = 20 - size;
        w22Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
        showDialog(this.V0);
    }

    public final void P1(upc upcVar, upc upcVar2, ArrayList arrayList, boolean z) {
        int i;
        jqc jqcVar;
        int i2;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        jqc jqcVar2 = upcVar.type;
        if (upcVar2 != null) {
            jqcVar = upcVar2.type;
        } else {
            jqcVar = null;
        }
        if (jqcVar2 == jqc.secureValueTypePersonalDetails) {
            i2 = 1;
        } else if (jqcVar2 == jqc.secureValueTypeAddress) {
            i2 = 2;
        } else if (jqcVar2 == jqc.secureValueTypePhone) {
            i2 = 3;
        } else if (jqcVar2 == jqc.secureValueTypeEmail) {
            i2 = 4;
        } else {
            i2 = -1;
        }
        if (i2 != -1) {
            HashMap hashMap4 = this.y1;
            if (!z) {
                hashMap = (HashMap) hashMap4.get(q1(jqcVar2));
            } else {
                hashMap = null;
            }
            HashMap hashMap5 = (HashMap) hashMap4.get(q1(jqcVar));
            xpc t1 = t1(upcVar, false);
            xpc t12 = t1(upcVar2, false);
            HashMap hashMap6 = hashMap;
            r5d r5dVar = this.H;
            int i3 = i2;
            j6d j6dVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(upcVar);
            if (upcVar2 != null) {
                hashMap2 = hashMap5;
                hashMap3 = (HashMap) hashMap7.get(upcVar2);
            } else {
                hashMap2 = hashMap5;
                hashMap3 = null;
            }
            mb8 mb8Var = new mb8(i3, r5dVar, j6dVar, upcVar, t1, upcVar2, t12, hashMap8, hashMap3);
            mb8Var.F1 = new l01(this, jqcVar2, z, i);
            mb8Var.currentAccount = this.currentAccount;
            mb8Var.i1 = this.i1;
            mb8Var.g1 = this.g1;
            mb8Var.c = this.c;
            mb8Var.A1 = hashMap6;
            mb8Var.z0 = z;
            mb8Var.B1 = hashMap2;
            mb8Var.K = arrayList;
            if (i3 == 4) {
                mb8Var.h1 = this.h1;
            }
            presentFragment(mb8Var);
        }
    }

    public final void Q0(final n8a n8aVar, final int i) {
        String M0;
        String str;
        String v;
        if (i == 1) {
            this.n1 = n8aVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(n8aVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = n8aVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = n8aVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(n8aVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final kb8 kb8Var = new kb8(this, getParentActivity());
        kb8Var.setTag(n8aVar);
        qw9 L0 = yle.L0(true);
        wme M = ane.M(yle.X5);
        wme M2 = ane.M(yle.c6);
        kb8Var.setBackground(L0);
        ane.j(kb8Var, L0, M, M2, null);
        this.r1.put(n8aVar, kb8Var);
        String o1 = o1(n8aVar);
        if (i == 1) {
            M0 = fj6.M0(2131746995, null);
            this.k0.addView(kb8Var, euh.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = fj6.M0(2131753901, null);
            this.l0.addView(kb8Var, euh.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            jqc jqcVar = this.J.type;
            if (jqcVar != jqc.secureValueTypePassport && jqcVar != jqc.secureValueTypeInternalPassport) {
                M0 = fj6.M0(2131747100, null);
            } else {
                M0 = fj6.M0(2131747042, null);
            }
            this.i0.addView(kb8Var, euh.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = fj6.M0(2131747004, null);
            this.j0.addView(kb8Var, euh.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = fj6.M0(2131753901, null);
            this.h0.addView(kb8Var, euh.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = kb8Var.b;
        if (hashMap != null && (v = (String) hashMap.get(str)) != null) {
            ane.X(textView, yle.j7, null);
            this.C1.put(str, "");
        } else {
            v = fj6.v(n8aVar.b.date);
        }
        kb8Var.a.setText(M0);
        textView.setText(v);
        cg0 cg0Var = kb8Var.c;
        cg0Var.getClass();
        ?? obj = new Object();
        obj.h = n8aVar;
        cg0Var.l(obj, "48_48", null, null, null, null, 0, null);
        kb8Var.f = n8aVar;
        kb8Var.a(false);
        kb8Var.setOnClickListener(new jb(this, i, (byte) 4));
        final String str2 = str;
        kb8Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                final mb8 mb8Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                final byte b = i;
                ze zeVar = alertDialog$Builder.a;
                if (b == 1) {
                    zeVar.X = fj6.M0(2131747114, null);
                } else {
                    zeVar.X = fj6.M0(2131747116, null);
                }
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.V = fj6.M0(2131689472, null);
                String M02 = fj6.M0(2131747363, null);
                final kb8 kb8Var2 = kb8Var;
                final n8a n8aVar2 = n8aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new re() {
                    @Override
                    public final void u(ze zeVar2, int i2) {
                        mb8Var.x1(n8aVar2, b, kb8Var2, str3);
                    }
                });
                mb8Var.showDialog(zeVar);
                return true;
            }
        });
    }

    public final void Q1(int i) {
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = nm.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.U0 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void R0(jpc jpcVar, int i) {
        byte[] bArr = jpcVar.secret;
        byte[] bArr2 = jpcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new n8a(new o8a(bArr3, bArr4), jpcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == jqc.secureValueTypePersonalDetails) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i < editTextBoldCursorArr.length) {
                    if (i != 5 && i != 8 && i != 4 && i != 6 && editTextBoldCursorArr[i].length() > 0) {
                        z = false;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            z2 = z;
        }
        Utilities.e.b(new pz6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ipc ipcVar = (ipc) arrayList.get(i);
            if (ipcVar instanceof jpc) {
                R0((jpc) ipcVar, 0);
            }
        }
    }

    public final void S1(upc upcVar) {
        if (upcVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (upcVar.type == this.H.values.get(i).type) {
                    this.H.values.remove(i);
                    return;
                }
            }
        }
    }

    public final defpackage.lb8 T0(android.content.Context r28, defpackage.upc r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb8.T0(android.content.Context, upc, java.util.ArrayList, boolean, boolean):lb8");
    }

    public final void T1(View view) {
        while (view != null) {
            if (this.g0.indexOfChild(view) < 0) {
                view = (View) view.getParent();
            } else {
                this.f0.smoothScrollTo(0, view.getTop() - ((this.f0.getMeasuredHeight() - view.getMeasuredHeight()) / 2));
                return;
            }
        }
    }

    public final void U0(ArrayList arrayList) {
        this.o1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ipc ipcVar = (ipc) arrayList.get(i);
            if (ipcVar instanceof jpc) {
                R0((jpc) ipcVar, 4);
            }
        }
    }

    public final void U1(HashMap hashMap, EditTextBoldCursor editTextBoldCursor, String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -2006252145:
                    if (str.equals("residence_country_code")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1249512767:
                    if (str.equals("gender")) {
                        c = 1;
                        break;
                    }
                    break;
                case 475919162:
                    if (str.equals("expiry_date")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1481071862:
                    if (str.equals("country_code")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.w = str2;
                    CharSequence charSequence3 = (String) this.c1.get(str2);
                    if (charSequence3 != null) {
                        editTextBoldCursor.setText(charSequence3);
                        break;
                    }
                    break;
                case 1:
                    if ("male".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(fj6.M0(2131747040, null));
                        break;
                    } else if ("female".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(fj6.M0(2131747101, null));
                        break;
                    }
                    break;
                case 2:
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.A(split[2]).intValue();
                            iArr[1] = Utilities.A(split[1]).intValue();
                            iArr[2] = Utilities.A(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(fj6.M0(2131747026, null));
                    break;
                case 3:
                    this.s = str2;
                    CharSequence charSequence4 = (String) this.c1.get(str2);
                    if (charSequence4 != null) {
                        editTextBoldCursor.setText(charSequence4);
                        break;
                    }
                    break;
                default:
                    editTextBoldCursor.setText(str2);
                    break;
            }
        }
        HashMap hashMap2 = this.A1;
        HashMap hashMap3 = this.C1;
        if (hashMap2 != null && (charSequence2 = (String) hashMap2.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence2);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
            return;
        }
        HashMap hashMap4 = this.B1;
        if (hashMap4 != null && (charSequence = (String) hashMap4.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
        }
    }

    public final void V0(boolean z) {
        int i;
        if (!this.k1) {
            String str = this.n;
            boolean isEmpty = TextUtils.isEmpty(str);
            int i2 = this.b;
            if (!isEmpty) {
                if (z) {
                    Activity parentActivity = getParentActivity();
                    f21.r(parentActivity, Uri.parse(str + "&tg_passport=success"), true, true);
                } else if (!this.j1 && (i2 == 5 || i2 == 0)) {
                    Activity parentActivity2 = getParentActivity();
                    f21.r(parentActivity2, Uri.parse(str + "&tg_passport=cancel"), true, true);
                }
                this.k1 = true;
            } else if (this.G1) {
                if (z || (!this.j1 && (i2 == 5 || i2 == 0))) {
                    Activity parentActivity3 = getParentActivity();
                    if (z) {
                        i = -1;
                    } else {
                        i = 0;
                    }
                    parentActivity3.setResult(i);
                }
                this.k1 = true;
            }
        }
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        axa[] axaVarArr = this.N1;
        axa axaVar = axaVarArr[b];
        axa axaVar2 = axaVarArr[i];
        this.M1 = i;
        axaVar2.m(bundle, false);
        axaVar2.j();
        if (z) {
            Point point = nm.q;
            axaVar2.setTranslationX(point.x);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(axaVar, "translationX", -point.x), ObjectAnimator.ofFloat(axaVar2, "translationX", 0.0f));
            animatorSet.addListener(new wa8((Object) axaVar2, (View) axaVar, (byte) 0));
            animatorSet.start();
            return;
        }
        axaVar2.setTranslationX(0.0f);
        axaVar2.setVisibility(0);
        if (axaVar != axaVar2) {
            axaVar.setVisibility(8);
        }
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str != null && !str.equals(n1())) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(fj6.M0(2131747112, null), new ha8(this, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                String M0 = fj6.M0(2131751328, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131747111, null);
                showDialog(zeVar);
            }
            return true;
        }
        return false;
    }

    public final void W1(defpackage.upc r35, java.lang.String r36, java.lang.String r37, defpackage.upc r38, java.lang.String r39, boolean r40, int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb8.W1(upc, java.lang.String, java.lang.String, upc, java.lang.String, boolean, int):void");
    }

    public final void X0(EditTextBoldCursor editTextBoldCursor, String str, Editable editable, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        HashMap hashMap = this.C1;
        if (hashMap != null && (str3 = (String) hashMap.get(str)) != null) {
            if (TextUtils.equals(str3, editable)) {
                HashMap hashMap2 = this.A1;
                if (hashMap2 != null && (str5 = (String) hashMap2.get(str)) != null) {
                    editTextBoldCursor.setErrorText(str5);
                } else {
                    HashMap hashMap3 = this.B1;
                    if (hashMap3 != null && (str4 = (String) hashMap3.get(str)) != null) {
                        editTextBoldCursor.setErrorText(str4);
                    }
                }
            } else {
                editTextBoldCursor.setErrorText(null);
            }
        } else {
            editTextBoldCursor.setErrorText(null);
        }
        if (z) {
            str2 = "error_document_all";
        } else {
            str2 = "error_all";
        }
        if (hashMap != null && hashMap.containsKey(str2)) {
            hashMap.remove(str2);
            b1(false);
        }
    }

    public final void X1(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final boolean Y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb8.Y0():boolean");
    }

    public final void Y1(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z && this.P != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.R.setVisibility(0);
                this.P.setEnabled(false);
                AnimatorSet animatorSet2 = this.Q;
                View contentView = this.P.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, property, 0.1f);
                View contentView2 = this.P.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, property2, 0.1f);
                View contentView3 = this.P.getContentView();
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, property3, 0.0f), ObjectAnimator.ofFloat(this.R, property, 1.0f), ObjectAnimator.ofFloat(this.R, property2, 1.0f), ObjectAnimator.ofFloat(this.R, property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                ty2 ty2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ty2Var, property4, 0.1f);
                ty2 ty2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ty2Var2, property5, 0.1f);
                ty2 ty2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ty2Var3, property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property6, 1.0f));
            }
            this.Q.addListener(new va8(this, z2, (byte) 0));
            this.Q.setDuration(150L);
            this.Q.start();
        } else if (this.S != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.T.setVisibility(0);
                this.U.setEnabled(false);
                AnimatorSet animatorSet4 = this.Q;
                TextView textView = this.S;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, property7, 0.1f);
                TextView textView2 = this.S;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, property8, 0.1f);
                TextView textView3 = this.S;
                Property property9 = View.ALPHA;
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, property9, 0.0f), ObjectAnimator.ofFloat(this.T, property7, 1.0f), ObjectAnimator.ofFloat(this.T, property8, 1.0f), ObjectAnimator.ofFloat(this.T, property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                ty2 ty2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ty2Var4, property10, 0.1f);
                ty2 ty2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ty2Var5, property11, 0.1f);
                ty2 ty2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ty2Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.S, property10, 1.0f), ObjectAnimator.ofFloat(this.S, property11, 1.0f), ObjectAnimator.ofFloat(this.S, property12, 1.0f));
            }
            this.Q.addListener(new va8(this, z2, (byte) 1));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        String str;
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str2 = (String) this.c1.get(this.w);
            String str3 = (String) apa.n().get(this.w);
            int i = 0;
            if (this.I.native_names && !TextUtils.isEmpty(this.w) && !"EN".equals(str3)) {
                if (this.u0.getVisibility() != 0) {
                    this.u0.setVisibility(0);
                    this.n0.setVisibility(0);
                    this.X.setVisibility(0);
                    int i2 = 0;
                    while (true) {
                        editTextBoldCursorArr = this.e0;
                        if (i2 >= editTextBoldCursorArr.length) {
                            break;
                        }
                        ((View) editTextBoldCursorArr[i2].getParent()).setVisibility(0);
                        i2++;
                    }
                    if (editTextBoldCursorArr[0].length() == 0 && this.e0[1].length() == 0 && this.e0[2].length() == 0) {
                        int i3 = 0;
                        while (true) {
                            boolean[] zArr = this.x0;
                            if (i3 >= zArr.length) {
                                break;
                            } else if (zArr[i3]) {
                                this.e0[0].setText(this.c0[0].getText());
                                this.e0[1].setText(this.c0[1].getText());
                                this.e0[2].setText(this.c0[2].getText());
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                    ane.Z(this.q0, getParentActivity(), 2131231238, yle.V6);
                }
                this.u0.setText(fj6.a0("PassportNativeInfo", null, 2131747030, str2));
                if (str3 != null) {
                    str = fj6.K0("PassportLanguage_".concat(str3));
                } else {
                    str = null;
                }
                bm5 bm5Var = this.n0;
                if (str != null) {
                    bm5Var.setText(fj6.a0("PassportNativeHeaderLang", null, 2131747031, str));
                } else {
                    bm5Var.setText(fj6.M0(2131747032, null));
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                                if (str != null) {
                                    editTextBoldCursorArr2[i4].setHintText(fj6.M0(2131746990, null));
                                } else {
                                    editTextBoldCursorArr2[i4].setHintText(fj6.a0("PassportSurnameCountry", null, 2131746989, str2));
                                }
                            }
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                            if (str != null) {
                                editTextBoldCursorArr3[i4].setHintText(fj6.M0(2131747039, null));
                            } else {
                                editTextBoldCursorArr3[i4].setHintText(fj6.a0("PassportMidnameCountry", null, 2131747038, str2));
                            }
                        }
                    } else {
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                        if (str != null) {
                            editTextBoldCursorArr4[i4].setHintText(fj6.M0(2131747036, null));
                        } else {
                            editTextBoldCursorArr4[i4].setHintText(fj6.a0("PassportNameCountry", null, 2131747034, str2));
                        }
                    }
                }
                if (z) {
                    nm.h3(new ea8(this, (byte) 2));
                }
            } else if (this.u0.getVisibility() != 8) {
                this.u0.setVisibility(8);
                this.n0.setVisibility(8);
                this.X.setVisibility(8);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (i >= editTextBoldCursorArr5.length) {
                        break;
                    }
                    ((View) editTextBoldCursorArr5[i].getParent()).setVisibility(8);
                    i++;
                }
                if (((this.c != 0 || this.J == null) && this.L != null && !this.z0) || this.M != null) {
                    ane.Z(this.q0, getParentActivity(), 2131231238, yle.V6);
                } else {
                    ane.Z(this.q0, getParentActivity(), 2131231239, yle.V6);
                }
            }
        }
    }

    public final void Z1(boolean z, String str, kv7 kv7Var, kf4 kf4Var, l01 l01Var) {
        boolean z2;
        boolean z3;
        boolean z4;
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        if (telephonyManager.getSimState() != 1 && telephonyManager.getPhoneType() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getParentActivity() != null && z2) {
            if (getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                this.Q1.clear();
                if (!z3) {
                    this.Q1.add("android.permission.READ_PHONE_STATE");
                }
                if (!this.Q1.isEmpty()) {
                    if (getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.a.V = fj6.M0(2131689472, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        String M0 = fj6.M0(2131754228, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        this.P1 = showDialog(zeVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = kf4Var;
                    this.J1 = kv7Var;
                    this.L1 = l01Var;
                    return;
                }
            }
        } else {
            z3 = true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        tzb tzbVar = new tzb();
        tLMethod.settings = tzbVar;
        if (z2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        tzbVar.allow_flashcall = z4;
        tzbVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (tLMethod.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z5 = z21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (tLMethod.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                tzb tzbVar2 = tLMethod.settings;
                if (!isEmpty) {
                    tzbVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    tzb tzbVar3 = tLMethod.settings;
                    if (!tzbVar3.current_number) {
                        tzbVar3.allow_flashcall = false;
                    }
                } else {
                    tzbVar2.unknown_number = true;
                    tzbVar2.current_number = false;
                }
            } catch (Exception e) {
                tLMethod.settings.allow_flashcall = false;
                ug4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new rv0((Object) this, str, (Object) l01Var, (Object) tLMethod, (byte) 13), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.y7));
        hashSet.add(Integer.valueOf(yle.x7));
        hashSet.add(Integer.valueOf(yle.vi));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    public final void b1(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        if (this.t0 != null) {
            HashMap hashMap = this.A1;
            HashMap hashMap2 = this.C1;
            if (hashMap != null && ((z || hashMap2.containsKey("error_all")) && (str2 = (String) this.A1.get("error_all")) != null)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                if (z) {
                    hashMap2.put("error_all", "");
                }
            } else {
                spannableStringBuilder = null;
            }
            if (this.B1 != null && ((z || hashMap2.containsKey("error_document_all")) && (str = (String) this.B1.get("error_all")) != null)) {
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder(str);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) str);
                }
                if (z) {
                    hashMap2.put("error_document_all", "");
                }
            }
            if (spannableStringBuilder != null) {
                spannableStringBuilder.setSpan(new bt4(yle.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        upc upcVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (upcVar != null) {
            aVar.setTitle(s1(upcVar.type));
        } else {
            aVar.setTitle(fj6.M0(2131747024, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    public final void c1(Context context) {
        long j;
        ?? r9;
        String str;
        int i;
        String str2;
        CharSequence charSequence;
        jqc jqcVar;
        String str3;
        String str4;
        String str5;
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        fje fjeVar = new fje(context);
        this.t0 = fjeVar;
        int i2 = yle.V6;
        ane.Z(fjeVar, context, 2131231240, i2);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, euh.o(-1, -2));
        b1(true);
        upc upcVar = this.J;
        if (upcVar != null) {
            jqc jqcVar2 = upcVar.type;
            jqc jqcVar3 = jqc.secureValueTypeTemporaryRegistration;
            jqc jqcVar4 = jqc.secureValueTypePassportRegistration;
            j = 0;
            jqc jqcVar5 = jqc.secureValueTypeUtilityBill;
            jqc jqcVar6 = jqc.secureValueTypeBankStatement;
            jqc jqcVar7 = jqc.secureValueTypeRentalAgreement;
            if (jqcVar2 == jqcVar7) {
                this.actionBar.setTitle(fj6.M0(2131754668, null));
            } else if (jqcVar2 == jqcVar6) {
                this.actionBar.setTitle(fj6.M0(2131754677, null));
            } else if (jqcVar2 == jqcVar5) {
                this.actionBar.setTitle(fj6.M0(2131754666, null));
            } else if (jqcVar2 == jqcVar4) {
                this.actionBar.setTitle(fj6.M0(2131754670, null));
            } else if (jqcVar2 == jqcVar3) {
                this.actionBar.setTitle(fj6.M0(2131754667, null));
            }
            bm5 bm5Var = new bm5(context);
            this.n0 = bm5Var;
            bm5Var.setText(fj6.M0(2131747108, null));
            bm5 bm5Var2 = this.n0;
            int i3 = yle.X5;
            ane.h(i3, null, bm5Var2);
            this.g0.addView(this.n0, euh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, euh.o(-1, -2));
            nke nkeVar = new nke(context);
            this.V = nkeVar;
            qw9 L0 = yle.L0(true);
            wme M = ane.M(i3);
            int i4 = yle.c6;
            wme M2 = ane.M(i4);
            nkeVar.setBackground(L0);
            ane.j(nkeVar, L0, M, M2, null);
            this.g0.addView(this.V, euh.o(-1, -2));
            this.V.setOnClickListener(new da8(this, (byte) 7));
            fje fjeVar2 = new fje(context);
            this.r0 = fjeVar2;
            ane.Z(fjeVar2, context, 2131231238, i2);
            if (this.c != 0) {
                String M0 = fj6.M0(2131747159, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                jqc jqcVar8 = this.J.type;
                if (jqcVar8 == jqcVar7) {
                    String M02 = fj6.M0(2131747157, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (jqcVar8 == jqcVar5) {
                    String M03 = fj6.M0(2131747153, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (jqcVar8 == jqcVar4) {
                    String M04 = fj6.M0(2131747143, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (jqcVar8 == jqcVar3) {
                    String M05 = fj6.M0(2131747141, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (jqcVar8 == jqcVar6) {
                    String M06 = fj6.M0(2131747155, null);
                    this.D1 = M06;
                    str2 = M06;
                } else {
                    this.D1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.B1;
            HashMap hashMap2 = this.C1;
            if (hashMap == null || (str5 = (String) hashMap.get("files_all")) == null) {
                charSequence = "\n\n";
                jqcVar = jqcVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                jqcVar = jqcVar6;
                spannableStringBuilder.setSpan(new bt4(yle.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, euh.o(-1, -2));
            if (this.J.translation_required) {
                bm5 bm5Var3 = new bm5(context);
                this.n0 = bm5Var3;
                bm5Var3.setText(fj6.M0(2131746987, null));
                ane.h(i3, null, this.n0);
                this.g0.addView(this.n0, euh.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, euh.o(-1, -2));
                nke nkeVar2 = new nke(context);
                this.b0 = nkeVar2;
                qw9 L02 = yle.L0(true);
                wme M3 = ane.M(i3);
                wme M4 = ane.M(i4);
                nkeVar2.setBackground(L02);
                ane.j(nkeVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, euh.o(-1, -2));
                this.b0.setOnClickListener(new da8(this, (byte) 8));
                fje fjeVar3 = new fje(context);
                this.s0 = fjeVar3;
                ane.Z(fjeVar3, context, 2131231238, i2);
                if (this.c != 0) {
                    String M07 = fj6.M0(2131747135, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    jqc jqcVar9 = this.J.type;
                    if (jqcVar9 == jqcVar7) {
                        String M08 = fj6.M0(2131747140, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (jqcVar9 == jqcVar5) {
                        String M09 = fj6.M0(2131747138, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (jqcVar9 == jqcVar4) {
                        String M010 = fj6.M0(2131747137, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (jqcVar9 == jqcVar3) {
                        String M011 = fj6.M0(2131747136, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (jqcVar9 == jqcVar) {
                        String M012 = fj6.M0(2131747139, null);
                        this.E1 = M012;
                        str4 = M012;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap3 = this.B1;
                String str6 = str4;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str4;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append(charSequence);
                        spannableStringBuilder2.append((CharSequence) this.E1);
                        spannableStringBuilder2.setSpan(new bt4(yle.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, euh.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(fj6.M0(2131747134, null));
        }
        bm5 bm5Var4 = new bm5(context);
        this.n0 = bm5Var4;
        bm5Var4.setText(fj6.M0(2131747133, r9));
        ane.h(yle.X5, r9, this.n0);
        this.g0.addView(this.n0, euh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        for (int i5 = 0; i5 < 6; i5++) {
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i5] = editTextBoldCursor;
            na8 na8Var = new na8(context, editTextBoldCursor, (byte) 0);
            na8Var.setWillNotDraw(false);
            this.g0.addView(na8Var, euh.o(-1, -2));
            int i6 = yle.X5;
            ane.h(i6, null, na8Var);
            int i7 = 5;
            if (i5 == 5) {
                View view = new View(context);
                this.W = view;
                ane.h(i6, null, view);
                this.g0.addView(this.W, euh.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                na8Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i5].setTag(Integer.valueOf(i5));
            this.c0[i5].setSupportRtlHint(true);
            this.c0[i5].setTextSize(1, 16.0f);
            ane.A(this.c0[i5], yle.B6, null);
            ane.z(this.c0[i5], yle.F6, null);
            this.c0[i5].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i5];
            int i8 = yle.A6;
            ane.X(editTextBoldCursor2, i8, null);
            this.c0[i5].setBackgroundDrawable(null);
            ane.v(this.c0[i5], i8, null);
            this.c0[i5].setCursorSize(nm.M(20.0f));
            this.c0[i5].setCursorWidth(1.5f);
            ane.F(this.c0[i5], yle.e6, yle.f6, yle.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i5 == 5) {
                editTextBoldCursorArr[i5].setOnTouchListener(new fa8(this, (byte) 2));
                this.c0[i5].setInputType(0);
                this.c0[i5].setFocusable(false);
            } else {
                editTextBoldCursorArr[i5].setInputType(16385);
                this.c0[i5].setImeOptions(268435461);
            }
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    this.c0[i5].setHintText(fj6.M0(2131747126, null));
                                    str = "country_code";
                                }
                            } else {
                                this.c0[i5].setHintText(fj6.M0(2131746993, null));
                                str = "state";
                            }
                        } else {
                            this.c0[i5].setHintText(fj6.M0(2131747127, null));
                            str = "city";
                        }
                    } else {
                        this.c0[i5].setHintText(fj6.M0(2131747012, null));
                        str = "post_code";
                    }
                } else {
                    this.c0[i5].setHintText(fj6.M0(2131746991, null));
                    str = "street_line2";
                }
            } else {
                this.c0[i5].setHintText(fj6.M0(2131746992, null));
                str = "street_line1";
            }
            U1(this.w1, this.c0[i5], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i5 == 2) {
                editTextBoldCursorArr2[i5].addTextChangedListener(new oa8(this, editTextBoldCursor, str));
                i = 0;
                this.c0[i5].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                i = 0;
                editTextBoldCursorArr2[i5].addTextChangedListener(new pa8(this, editTextBoldCursor, str, (byte) 0));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i5];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i5].setPadding(i, i, i, i);
            EditTextBoldCursor editTextBoldCursor4 = this.c0[i5];
            if (!fj6.a0) {
                i7 = 3;
            }
            editTextBoldCursor4.setGravity(i7 | 16);
            na8Var.addView(this.c0[i5], euh.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i5].setOnEditorActionListener(new ga8(this, (byte) 3));
        }
        tma tmaVar = new tma(context, (y69) null);
        this.p0 = tmaVar;
        this.g0.addView(tmaVar, euh.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        int i9 = (this.c > j ? 1 : (this.c == j ? 0 : -1));
        xpc xpcVar = this.M;
        if (((i9 != 0 || this.J == null) && this.L != null && !this.z0) || xpcVar != null) {
            if (xpcVar != null) {
                S0(xpcVar.files);
                U0(xpcVar.translation);
            }
            tma tmaVar2 = this.p0;
            int i10 = yle.V6;
            ane.Z(tmaVar2, context, 2131231238, i10);
            nke nkeVar3 = new nke(context);
            ane.X(nkeVar3.getTextView(), yle.j7, null);
            qw9 L03 = yle.L0(true);
            wme M5 = ane.M(yle.X5);
            wme M6 = ane.M(yle.c6);
            nkeVar3.setBackground(L03);
            ane.j(nkeVar3, L03, M5, M6, null);
            if (this.J == null) {
                nkeVar3.b(fj6.M0(2131747119, null), false);
            } else {
                nkeVar3.b(fj6.M0(2131747124, null), false);
            }
            this.g0.addView(nkeVar3, euh.o(-1, -2));
            nkeVar3.setOnClickListener(new da8(this, (byte) 10));
            tma tmaVar3 = new tma(context, (y69) null);
            this.p0 = tmaVar3;
            ane.Z(tmaVar3, context, 2131231239, i10);
            this.g0.addView(this.p0, euh.o(-1, -2));
        } else {
            tma tmaVar4 = this.p0;
            int i11 = yle.V6;
            ane.Z(tmaVar4, context, 2131231239, i11);
            if (this.z0 && this.J != null) {
                ane.Z(this.r0, context, 2131231239, i11);
            }
        }
        e2(0);
        e2(4);
    }

    public final void c2() {
        boolean isEmpty = this.H.values.isEmpty();
        LinearLayout linearLayout = this.E0;
        if (isEmpty) {
            linearLayout.setVisibility(0);
            this.p0.setVisibility(8);
            this.n0.setVisibility(8);
            this.B0.setVisibility(8);
            this.C0.setVisibility(8);
            this.D0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(8);
        this.p0.setVisibility(0);
        this.n0.setVisibility(0);
        this.C0.setVisibility(0);
        this.D0.setVisibility(0);
        if (!u1(jqc.secureValueTypePhone) && !u1(jqc.secureValueTypeEmail) && !u1(jqc.secureValueTypePersonalDetails) && !u1(jqc.secureValueTypePassport) && !u1(jqc.secureValueTypeInternalPassport) && !u1(jqc.secureValueTypeIdentityCard) && !u1(jqc.secureValueTypeDriverLicense) && !u1(jqc.secureValueTypeAddress) && !u1(jqc.secureValueTypeUtilityBill) && !u1(jqc.secureValueTypePassportRegistration) && !u1(jqc.secureValueTypeTemporaryRegistration) && !u1(jqc.secureValueTypeBankStatement) && !u1(jqc.secureValueTypeRentalAgreement)) {
            this.B0.setVisibility(8);
        } else {
            this.B0.setVisibility(0);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb8.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        if (getParentActivity() != null && this.V0 == null) {
            w22 w22Var = new w22(getParentActivity(), this, false, false);
            this.V0 = w22Var;
            w22Var.g3 = new xa8(this, (byte) 0);
        }
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            j6d j6dVar = this.N;
            if (j6dVar != null && this.R0 == 0) {
                boolean z = j6dVar.has_password;
                fje fjeVar = this.K0;
                if (!z) {
                    fjeVar.setVisibility(0);
                    this.M0.setVisibility(0);
                    this.N0.setVisibility(0);
                    this.O0.setVisibility(0);
                    this.P0.setVisibility(8);
                    this.d0[0].setVisibility(8);
                    this.P.setVisibility(8);
                    this.Q0.setVisibility(8);
                    this.L0.setVisibility(8);
                    this.K0.setLayoutParams(euh.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                    this.J0.setVisibility(8);
                    return;
                }
                fjeVar.setVisibility(0);
                this.M0.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.J0.setVisibility(8);
                this.P0.setVisibility(0);
                this.d0[0].setVisibility(0);
                this.P.setVisibility(0);
                this.Q0.setVisibility(0);
                this.L0.setVisibility(0);
                this.K0.setLayoutParams(euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                if (this.c0 != null) {
                    j6d j6dVar2 = this.N;
                    if (j6dVar2 != null && !TextUtils.isEmpty(j6dVar2.hint)) {
                        this.c0[0].setHint(this.N.hint);
                        return;
                    } else {
                        this.c0[0].setHint(fj6.M0(2131748332, null));
                        return;
                    }
                }
                return;
            }
            imageView.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.P0.setVisibility(8);
            this.d0[0].setVisibility(8);
            this.P.setVisibility(8);
            this.Q0.setVisibility(8);
            this.L0.setVisibility(8);
            this.K0.setVisibility(8);
            this.J0.setVisibility(0);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        kb8 kb8Var;
        r7 r7Var;
        if (i == ex7.W1) {
            String str = (String) objArr[0];
            HashMap hashMap = this.s1;
            n8a n8aVar = (n8a) hashMap.get(str);
            if (n8aVar != null) {
                n8aVar.d = (p6c) objArr[1];
                hashMap.remove(str);
                if (hashMap.isEmpty() && (r7Var = this.P) != null) {
                    r7Var.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                HashMap hashMap2 = this.r1;
                if (hashMap2 != null && (kb8Var = (kb8) hashMap2.get(n8aVar)) != null) {
                    kb8Var.a(true);
                }
                HashMap hashMap3 = this.C1;
                if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                    hashMap3.remove("error_document_all");
                    b1(false);
                }
                byte b = n8aVar.i;
                if (b == 0) {
                    if (this.r0 != null && !TextUtils.isEmpty(this.D1)) {
                        this.r0.setText(this.D1);
                    }
                    hashMap3.remove("files_all");
                } else if (b == 4) {
                    if (this.s0 != null && !TextUtils.isEmpty(this.E1)) {
                        this.s0.setText(this.E1);
                    }
                    hashMap3.remove("translation_all");
                }
            }
        } else if (i != ex7.X1 && i == ex7.r0) {
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.c0[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    ?? tLObject = new TLObject();
                    this.N = tLObject;
                    tLObject.current_algo = (nkc) objArr[1];
                    tLObject.new_secure_algo = (mpc) objArr[2];
                    tLObject.secure_random = (byte[]) objArr[3];
                    tLObject.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    j6d j6dVar = this.N;
                    j6dVar.hint = (String) objArr[5];
                    j6dVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    j6dVar.srp_B = bArr;
                    Utilities.b.nextBytes(bArr);
                    EditTextBoldCursor editTextBoldCursor2 = this.c0[0];
                    if (editTextBoldCursor2 != null && editTextBoldCursor2.length() > 0) {
                        this.R0 = (byte) 2;
                    }
                }
            } else {
                this.N = null;
                H1();
            }
            d2();
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        w22 w22Var = this.V0;
        if (w22Var != null && this.visibleDialog == w22Var) {
            w22Var.s1.r0(false);
            this.V0.d();
            this.V0.s1.A0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.V0 && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e1() {
        int M;
        int M2;
        boolean[] zArr = {true};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ao6(this, zArr, (byte) 18));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = this.z0;
        jqc jqcVar = jqc.secureValueTypePersonalDetails;
        jqc jqcVar2 = jqc.secureValueTypeAddress;
        upc upcVar = this.I;
        if (z && this.J == null && upcVar.type == jqcVar2) {
            zeVar.X = fj6.M0(2131747125, null);
        } else if (z && this.J == null && upcVar.type == jqcVar) {
            zeVar.X = fj6.M0(2131747118, null);
        } else {
            zeVar.X = fj6.M0(2131747122, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            oi2 oi2Var = new oi2(getParentActivity(), 1);
            qw9 L0 = yle.L0(false);
            wme M3 = ane.M(yle.c6);
            oi2Var.setBackground(L0);
            ane.j(oi2Var, L0, null, M3, null);
            jqc jqcVar3 = upcVar.type;
            if (jqcVar3 == jqcVar2) {
                oi2Var.e(fj6.M0(2131747123, null), "", true, false, false);
            } else if (jqcVar3 == jqcVar) {
                oi2Var.e(fj6.M0(2131747121, null), "", true, false, false);
            }
            if (fj6.a0) {
                M = nm.M(16.0f);
            } else {
                M = nm.M(8.0f);
            }
            if (fj6.a0) {
                M2 = nm.M(8.0f);
            } else {
                M2 = nm.M(16.0f);
            }
            oi2Var.setPadding(M, 0, M2, 0);
            frameLayout.addView(oi2Var, euh.e(-1, 48, 51));
            oi2Var.setOnClickListener(new kf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(zeVar);
    }

    public final void e2(int i) {
        jqc jqcVar;
        boolean z = true;
        int i2 = 0;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                nke nkeVar = this.V;
                if (size >= 1) {
                    nkeVar.b(fj6.M0(2131746985, null), false);
                } else {
                    nkeVar.b(fj6.M0(2131746984, null), false);
                }
            }
        } else if (i == 1) {
            aje ajeVar = this.a0;
            if (ajeVar != null) {
                if (this.n1 != null) {
                    i2 = 8;
                }
                ajeVar.setVisibility(i2);
            }
        } else if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                nke nkeVar2 = this.b0;
                if (size2 >= 1) {
                    nkeVar2.b(fj6.M0(2131746985, null), false);
                } else {
                    nkeVar2.b(fj6.M0(2131746984, null), false);
                }
            }
        } else {
            jqc jqcVar2 = jqc.secureValueTypeDriverLicense;
            jqc jqcVar3 = jqc.secureValueTypeIdentityCard;
            if (i == 2) {
                aje ajeVar2 = this.Y;
                if (ajeVar2 != null) {
                    upc upcVar = this.J;
                    if (upcVar == null || (!upcVar.selfie_required && (jqcVar = upcVar.type) != jqcVar3 && jqcVar != jqcVar2)) {
                        z = false;
                    }
                    jqc jqcVar4 = upcVar.type;
                    if (jqcVar4 != jqc.secureValueTypePassport && jqcVar4 != jqc.secureValueTypeInternalPassport) {
                        ajeVar2.a(fj6.M0(2131747100, null), fj6.M0(2131747099, null), z);
                    } else {
                        ajeVar2.a(fj6.M0(2131747042, null), fj6.M0(2131747041, null), z);
                    }
                    aje ajeVar3 = this.Y;
                    if (this.p1 != null) {
                        i2 = 8;
                    }
                    ajeVar3.setVisibility(i2);
                }
            } else if (i == 3 && this.Z != null) {
                jqc jqcVar5 = this.J.type;
                if (jqcVar5 != jqcVar3 && jqcVar5 != jqcVar2) {
                    this.j0.setVisibility(8);
                    this.Z.setVisibility(8);
                    return;
                }
                this.j0.setVisibility(0);
                aje ajeVar4 = this.Z;
                if (this.q1 != null) {
                    i2 = 8;
                }
                ajeVar4.setVisibility(i2);
            }
        }
    }

    public final void f1(Context context) {
        int i;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        int i4;
        String str4;
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        fje fjeVar = new fje(context);
        this.t0 = fjeVar;
        int i5 = yle.V6;
        ane.Z(fjeVar, context, 2131231240, i5);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, euh.o(-1, -2));
        b1(true);
        upc upcVar = this.J;
        upc upcVar2 = this.I;
        ule uleVar = null;
        if (upcVar != null) {
            bm5 bm5Var = new bm5(context);
            this.n0 = bm5Var;
            if (this.z0) {
                bm5Var.setText(fj6.M0(2131747108, null));
            } else {
                bm5Var.setText(fj6.M0(2131747007, null));
            }
            bm5 bm5Var2 = this.n0;
            i = yle.X5;
            ane.h(i, null, bm5Var2);
            this.g0.addView(this.n0, euh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, euh.o(-1, -2));
            aje ajeVar = new aje(context);
            this.Y = ajeVar;
            qw9 L0 = yle.L0(true);
            wme M = ane.M(i);
            int i6 = yle.c6;
            wme M2 = ane.M(i6);
            ajeVar.setBackground(L0);
            ane.j(ajeVar, L0, M, M2, null);
            this.g0.addView(this.Y, euh.o(-1, -2));
            this.Y.setOnClickListener(new da8(this, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, euh.o(-1, -2));
            boolean z = this.J.selfie_required;
            aje ajeVar2 = new aje(context);
            this.Z = ajeVar2;
            qw9 L02 = yle.L0(true);
            wme M3 = ane.M(i);
            wme M4 = ane.M(i6);
            ajeVar2.setBackground(L02);
            ane.j(ajeVar2, L02, M3, M4, null);
            this.Z.a(fj6.M0(2131747004, null), fj6.M0(2131747003, null), z);
            this.g0.addView(this.Z, euh.o(-1, -2));
            this.Z.setOnClickListener(new da8(this, (byte) 3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, euh.o(-1, -2));
                aje ajeVar3 = new aje(context);
                this.a0 = ajeVar3;
                qw9 L03 = yle.L0(true);
                wme M5 = ane.M(i);
                wme M6 = ane.M(i6);
                ajeVar3.setBackground(L03);
                ane.j(ajeVar3, L03, M5, M6, null);
                this.a0.a(fj6.M0(2131746995, null), fj6.M0(2131746994, null), upcVar2.translation_required);
                this.g0.addView(this.a0, euh.o(-1, -2));
                this.a0.setOnClickListener(new da8(this, (byte) 4));
            }
            fje fjeVar2 = new fje(context);
            this.r0 = fjeVar2;
            ane.Z(fjeVar2, context, 2131231238, i5);
            this.r0.setText(fj6.M0(2131747021, null));
            this.g0.addView(this.r0, euh.o(-1, -2));
            if (this.J.translation_required) {
                bm5 bm5Var3 = new bm5(context);
                this.n0 = bm5Var3;
                bm5Var3.setText(fj6.M0(2131746987, null));
                ane.h(i, null, this.n0);
                this.g0.addView(this.n0, euh.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, euh.o(-1, -2));
                nke nkeVar = new nke(context);
                this.b0 = nkeVar;
                qw9 L04 = yle.L0(true);
                wme M7 = ane.M(i);
                wme M8 = ane.M(i6);
                nkeVar.setBackground(L04);
                ane.j(nkeVar, L04, M7, M8, null);
                this.g0.addView(this.b0, euh.o(-1, -2));
                this.b0.setOnClickListener(new da8(this, (byte) 5));
                fje fjeVar3 = new fje(context);
                this.s0 = fjeVar3;
                ane.Z(fjeVar3, context, 2131231238, i5);
                if (this.c != 0) {
                    String M0 = fj6.M0(2131747135, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    jqc jqcVar = this.J.type;
                    if (jqcVar == jqc.secureValueTypePassport) {
                        String M02 = fj6.M0(2131747145, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (jqcVar == jqc.secureValueTypeInternalPassport) {
                        String M03 = fj6.M0(2131747148, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (jqcVar == jqc.secureValueTypeIdentityCard) {
                        String M04 = fj6.M0(2131747150, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (jqcVar == jqc.secureValueTypeDriverLicense) {
                        String M05 = fj6.M0(2131747151, null);
                        this.E1 = M05;
                        str4 = M05;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap = this.B1;
                String str5 = str4;
                if (hashMap != null) {
                    String str6 = (String) hashMap.get("translation_all");
                    str5 = str4;
                    if (str6 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) this.E1);
                        spannableStringBuilder.setSpan(new bt4(yle.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, euh.o(-1, -2));
            }
        } else {
            nke nkeVar2 = new nke(context);
            this.v0 = nkeVar2;
            qw9 L05 = yle.L0(true);
            int i7 = yle.X5;
            wme M9 = ane.M(i7);
            wme M10 = ane.M(yle.c6);
            nkeVar2.setBackground(L05);
            ane.j(nkeVar2, L05, M9, M10, null);
            this.v0.b(fj6.M0(2131747002, null), false);
            this.g0.addView(this.v0, euh.o(-1, -2));
            this.v0.setOnClickListener(new da8(this, (byte) 6));
            fje fjeVar4 = new fje(context);
            this.r0 = fjeVar4;
            ane.Z(fjeVar4, context, 2131231238, i5);
            this.r0.setText(fj6.M0(2131747001, null));
            this.g0.addView(this.r0, euh.o(-1, -2));
            i = i7;
        }
        bm5 bm5Var4 = new bm5(context);
        this.n0 = bm5Var4;
        if (this.z0) {
            bm5Var4.setText(fj6.M0(2131747110, null));
        } else {
            bm5Var4.setText(fj6.M0(2131747024, null));
        }
        ane.h(i, null, this.n0);
        this.g0.addView(this.n0, euh.o(-1, -2));
        int i8 = 7;
        if (this.J != null) {
            i2 = 9;
        } else {
            i2 = 7;
        }
        this.c0 = new EditTextBoldCursor[i2];
        int i9 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i9 < i2) {
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.c0[i9] = editTextBoldCursor;
                na8 na8Var = new na8(context, editTextBoldCursor, (byte) 1);
                na8Var.setWillNotDraw(false);
                this.g0.addView(na8Var, euh.o(-1, 64));
                int i10 = yle.X5;
                ane.h(i10, uleVar, na8Var);
                if (i9 == i2 - 1) {
                    View view = new View(context);
                    this.W = view;
                    ane.h(i10, uleVar, view);
                    this.g0.addView(this.W, euh.o(-1, 6));
                }
                if (this.z0 && this.J != null && i9 < i8) {
                    na8Var.setVisibility(8);
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                this.c0[i9].setTag(Integer.valueOf(i9));
                this.c0[i9].setSupportRtlHint(true);
                this.c0[i9].setTextSize(1, 16.0f);
                ane.A(this.c0[i9], yle.B6, null);
                EditTextBoldCursor editTextBoldCursor2 = this.c0[i9];
                int i11 = yle.A6;
                ane.X(editTextBoldCursor2, i11, null);
                ane.z(this.c0[i9], yle.F6, null);
                this.c0[i9].setTransformHintToHeader(true);
                this.c0[i9].setBackgroundDrawable(null);
                ane.v(this.c0[i9], i11, null);
                this.c0[i9].setCursorSize(nm.M(20.0f));
                this.c0[i9].setCursorWidth(1.5f);
                ane.F(this.c0[i9], yle.e6, yle.f6, yle.j7, null);
                if (i9 != 5 && i9 != 6) {
                    if (i9 != 3 && i9 != 8) {
                        EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                        if (i9 == 4) {
                            editTextBoldCursorArr[i9].setOnTouchListener(new fa8(this, (byte) 1));
                            this.c0[i9].setInputType(0);
                            this.c0[i9].setFocusable(false);
                        } else {
                            editTextBoldCursorArr[i9].setInputType(16385);
                            this.c0[i9].setImeOptions(268435461);
                        }
                    } else {
                        this.c0[i9].setOnTouchListener(new f8(this, context, (byte) 6));
                        this.c0[i9].setInputType(0);
                        this.c0[i9].setFocusable(false);
                    }
                } else {
                    this.c0[i9].setOnTouchListener(new fa8(this, (byte) 0));
                    this.c0[i9].setInputType(0);
                }
                HashMap hashMap3 = this.x1;
                switch (i9) {
                    case 0:
                        boolean z2 = upcVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                        if (z2) {
                            editTextBoldCursorArr2[i9].setHintText(fj6.M0(2131747033, null));
                        } else {
                            editTextBoldCursorArr2[i9].setHintText(fj6.M0(2131747036, null));
                        }
                        str2 = "first_name";
                        break;
                    case 1:
                        boolean z3 = upcVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                        if (z3) {
                            editTextBoldCursorArr3[i9].setHintText(fj6.M0(2131747037, null));
                        } else {
                            editTextBoldCursorArr3[i9].setHintText(fj6.M0(2131747039, null));
                        }
                        str2 = "middle_name";
                        break;
                    case 2:
                        boolean z4 = upcVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                        if (z4) {
                            editTextBoldCursorArr4[i9].setHintText(fj6.M0(2131746988, null));
                        } else {
                            editTextBoldCursorArr4[i9].setHintText(fj6.M0(2131746990, null));
                        }
                        str2 = "last_name";
                        break;
                    case 3:
                        this.c0[i9].setHintText(fj6.M0(2131747129, null));
                        str2 = "birth_date";
                        break;
                    case 4:
                        this.c0[i9].setHintText(fj6.M0(2131747098, null));
                        str2 = "gender";
                        break;
                    case 5:
                        this.c0[i9].setHintText(fj6.M0(2131747128, null));
                        str2 = "country_code";
                        break;
                    case 6:
                        this.c0[i9].setHintText(fj6.M0(2131747006, null));
                        str2 = "residence_country_code";
                        break;
                    case 7:
                        this.c0[i9].setHintText(fj6.M0(2131747109, null));
                        str3 = "document_no";
                        String str7 = str3;
                        hashMap2 = hashMap3;
                        str2 = str7;
                        break;
                    case 8:
                        this.c0[i9].setHintText(fj6.M0(2131747102, null));
                        str3 = "expiry_date";
                        String str72 = str3;
                        hashMap2 = hashMap3;
                        str2 = str72;
                        break;
                    default:
                        i9++;
                        i8 = 7;
                        uleVar = null;
                }
                U1(hashMap2, this.c0[i9], str2);
                EditTextBoldCursor editTextBoldCursor3 = this.c0[i9];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                if (i9 != 0 && i9 != 2 && i9 != 1) {
                    this.c0[i9].addTextChangedListener(new qa8(this, editTextBoldCursor, str2, hashMap2));
                } else {
                    this.c0[i9].addTextChangedListener(new pa8(this, editTextBoldCursor, str2, (byte) 1));
                }
                this.c0[i9].setPadding(0, 0, 0, 0);
                EditTextBoldCursor editTextBoldCursor4 = this.c0[i9];
                if (fj6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                editTextBoldCursor4.setGravity(i4 | 16);
                na8Var.addView(this.c0[i9], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                this.c0[i9].setOnEditorActionListener(new ga8(this, (byte) 1));
                i9++;
                i8 = 7;
                uleVar = null;
            } else {
                tma tmaVar = new tma(context, (y69) null);
                this.q0 = tmaVar;
                this.g0.addView(tmaVar, euh.o(-1, -2));
                bm5 bm5Var5 = new bm5(context);
                this.n0 = bm5Var5;
                ane.h(yle.X5, null, bm5Var5);
                this.g0.addView(this.n0, euh.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
                    this.e0[i12] = editTextBoldCursor5;
                    na8 na8Var2 = new na8(context, editTextBoldCursor5, (byte) 2);
                    na8Var2.setWillNotDraw(false);
                    this.g0.addView(na8Var2, euh.o(-1, 64));
                    int i14 = yle.X5;
                    ane.h(i14, null, na8Var2);
                    if (i12 == 2) {
                        View view3 = new View(context);
                        this.X = view3;
                        ane.h(i14, null, view3);
                        this.g0.addView(this.X, euh.o(-1, 6));
                    }
                    this.e0[i12].setTag(Integer.valueOf(i12));
                    this.e0[i12].setSupportRtlHint(true);
                    this.e0[i12].setTextSize(1, 16.0f);
                    ane.A(this.e0[i12], yle.B6, null);
                    EditTextBoldCursor editTextBoldCursor6 = this.e0[i12];
                    int i15 = yle.A6;
                    ane.X(editTextBoldCursor6, i15, null);
                    ane.z(this.e0[i12], yle.F6, null);
                    this.e0[i12].setTransformHintToHeader(true);
                    this.e0[i12].setBackgroundDrawable(null);
                    ane.v(this.e0[i12], i15, null);
                    this.e0[i12].setCursorSize(nm.M(20.0f));
                    this.e0[i12].setCursorWidth(1.5f);
                    ane.F(this.e0[i12], yle.e6, yle.f6, yle.j7, null);
                    this.e0[i12].setInputType(16385);
                    this.e0[i12].setImeOptions(268435461);
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2) {
                                str = "last_name_native";
                            } else {
                                i12++;
                            }
                        } else {
                            str = "middle_name_native";
                        }
                    } else {
                        str = "first_name_native";
                    }
                    U1(hashMap2, this.e0[i12], str);
                    EditTextBoldCursor editTextBoldCursor7 = this.e0[i12];
                    editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
                    if (i12 == 0 || i12 == 2 || i12 == 1) {
                        this.e0[i12].addTextChangedListener(new pa8(this, editTextBoldCursor5, str, (byte) 2));
                    }
                    this.e0[i12].setPadding(0, 0, 0, 0);
                    EditTextBoldCursor editTextBoldCursor8 = this.e0[i12];
                    if (fj6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    editTextBoldCursor8.setGravity(i3 | 16);
                    na8Var2.addView(this.e0[i12], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i12].setOnEditorActionListener(new ga8(this, (byte) 2));
                    i12++;
                }
                fje fjeVar5 = new fje(context);
                this.u0 = fjeVar5;
                this.g0.addView(fjeVar5, euh.o(-1, -2));
                int i16 = (this.c > 0L ? 1 : (this.c == 0L ? 0 : -1));
                xpc xpcVar = this.M;
                if (((i16 != 0 || this.J == null) && this.L != null && !this.z0) || xpcVar != null) {
                    if (xpcVar != null) {
                        S0(xpcVar.files);
                        ipc ipcVar = xpcVar.front_side;
                        if (ipcVar instanceof jpc) {
                            R0((jpc) ipcVar, 2);
                        }
                        ipc ipcVar2 = xpcVar.reverse_side;
                        if (ipcVar2 instanceof jpc) {
                            R0((jpc) ipcVar2, 3);
                        }
                        ipc ipcVar3 = xpcVar.selfie;
                        if (ipcVar3 instanceof jpc) {
                            R0((jpc) ipcVar3, 1);
                        }
                        U0(xpcVar.translation);
                    }
                    nke nkeVar3 = new nke(context);
                    ane.X(nkeVar3.getTextView(), yle.j7, null);
                    qw9 L06 = yle.L0(true);
                    wme M11 = ane.M(yle.X5);
                    wme M12 = ane.M(yle.c6);
                    nkeVar3.setBackground(L06);
                    ane.j(nkeVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        nkeVar3.b(fj6.M0(2131747119, null), false);
                    } else {
                        nkeVar3.b(fj6.M0(2131747124, null), false);
                    }
                    this.g0.addView(nkeVar3, euh.o(-1, -2));
                    nkeVar3.setOnClickListener(new da8(this, (byte) 2));
                    fje fjeVar6 = this.u0;
                    int i17 = yle.V6;
                    ane.Z(fjeVar6, context, 2131231238, i17);
                    tma tmaVar2 = new tma(context, (y69) null);
                    this.p0 = tmaVar2;
                    ane.Z(tmaVar2, context, 2131231239, i17);
                    this.g0.addView(this.p0, euh.o(-1, -2));
                } else {
                    ane.Z(this.u0, context, 2131231239, yle.V6);
                }
                b2();
                Z0(false);
                return;
            }
        }
    }

    public final void g1(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb8.g1(android.content.Context):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new cne((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X6));
            i2++;
        }
        for (Map.Entry entry : this.r1.entrySet()) {
            arrayList.add(new cne((kb8) entry.getValue(), 268435456, new Class[]{kb8.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        }
        int i3 = yle.X5;
        arrayList.add(new cne(this.g0, 268435456, new Class[]{aje.class}, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.g0, 268435456, new Class[]{nke.class}, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.g0, 268435456, new Class[]{lb8.class}, (Paint) null, (Drawable[]) null, (bne) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cne((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                arrayList.add(new cne(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                arrayList.add(new cne(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
                arrayList.add(new cne(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
                arrayList.add(new cne(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
                i4++;
            }
        } else {
            arrayList.add(new cne((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
            arrayList.add(new cne((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
            arrayList.add(new cne((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
            arrayList.add(new cne((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
            arrayList.add(new cne((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new cne((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                arrayList.add(new cne(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                arrayList.add(new cne(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
                arrayList.add(new cne(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
                arrayList.add(new cne(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
                i++;
            }
        }
        arrayList.add(new cne(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.ai));
        arrayList.add(new cne(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(fj6.M0(2131747020, null));
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Y0.add(0, split[2]);
                this.Z0.put(split[2], split[0]);
                this.a1.put(split[0], split[2]);
                if (split.length > 3) {
                    this.b1.put(split[0], split[3]);
                }
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        Collections.sort(this.Y0, new ua((byte) 9));
        String str3 = t9f.h(this.currentAccount).f().phone;
        nke nkeVar = new nke(context);
        ane.X(nkeVar.getTextView(), yle.k6, null);
        qw9 L0 = yle.L0(true);
        int i = yle.X5;
        wme M = ane.M(i);
        wme M2 = ane.M(yle.c6);
        nkeVar.setBackground(L0);
        ane.j(nkeVar, L0, M, M2, null);
        nkeVar.b(fj6.a0("PassportPhoneUseSame", null, 2131747016, kh8.g().f("+" + str3)), false);
        this.g0.addView(nkeVar, euh.o(-1, -2));
        nkeVar.setOnClickListener(new da8(this, (byte) 16));
        fje fjeVar = new fje(context);
        this.r0 = fjeVar;
        ane.Z(fjeVar, context, 2131231239, yle.V6);
        this.r0.setText(fj6.M0(2131747014, null));
        this.g0.addView(this.r0, euh.o(-1, -2));
        bm5 bm5Var = new bm5(context);
        this.n0 = bm5Var;
        bm5Var.setText(fj6.M0(2131747017, null));
        ane.h(i, null, this.n0);
        this.g0.addView(this.n0, euh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new vm5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = y69.j(context, 0);
                this.g0.addView(frameLayout, euh.o(-1, 50));
                ane.h(yle.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, euh.o(-1, 50));
                ane.h(yle.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            ane.D(this.c0[i2], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = yle.A6;
            ane.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            ane.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(nm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new fa8(this, (byte) 3));
                this.c0[i2].setText(fj6.M0(2131752057, null));
                this.c0[i2].setInputType(0);
                this.c0[i2].setFocusable(false);
            } else {
                editTextBoldCursorArr2[i2].setInputType(3);
                EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr3[i2].setImeOptions(268435462);
                } else {
                    editTextBoldCursorArr3[i2].setImeOptions(268435461);
                }
            }
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i2];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            int i4 = 5;
            if (i2 == 1) {
                TextView textView = new TextView(context);
                this.A0 = textView;
                textView.setText("+");
                ane.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, euh.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(nm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], euh.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new za8(this, (byte) 1));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(fj6.M0(2131746904, null));
                    frameLayout.addView(this.c0[i2], euh.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new ul2(this, (byte) 3));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, nm.M(6.0f));
                    EditTextBoldCursor editTextBoldCursor3 = this.c0[i2];
                    if (!fj6.a0) {
                        i4 = 3;
                    }
                    editTextBoldCursor3.setGravity(i4);
                    frameLayout.addView(this.c0[i2], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new ga8(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new x6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                ane.h(yle.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            fje fjeVar2 = new fje(context);
            this.r0 = fjeVar2;
            ane.Z(fjeVar2, context, 2131231239, yle.V6);
            this.r0.setText(fj6.M0(2131747018, null));
            this.g0.addView(this.r0, euh.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        fje fjeVar22 = new fje(context);
        this.r0 = fjeVar22;
        ane.Z(fjeVar22, context, 2131231239, yle.V6);
        this.r0.setText(fj6.M0(2131747018, null));
        this.g0.addView(this.r0, euh.o(-1, -2));
    }

    public final byte[] j1(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.i1, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(this.i1, 32, bArr4, 0, 16);
        byte[] bArr5 = new byte[32];
        System.arraycopy(this.g1, 0, bArr5, 0, 32);
        Utilities.b(bArr5, bArr3, bArr4, 0, 32, 0, 0);
        if (!a1(bArr5, null)) {
            return null;
        }
        byte[] s = Utilities.s(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(s, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(s, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void k1(final upc upcVar, final upc upcVar2, final ArrayList arrayList, final boolean z, final ea8 ea8Var, final ha8 ha8Var, final boolean z2) {
        if (upcVar == null) {
            return;
        }
        bnd bndVar = new bnd();
        if (z2 && upcVar2 != null) {
            bndVar.types.add(upcVar2.type);
        } else {
            if (z) {
                bndVar.types.add(upcVar.type);
            }
            if (upcVar2 != null) {
                bndVar.types.add(upcVar2.type);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bndVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new cg7(mb8.this, tL_error, ha8Var, z2, upcVar2, upcVar, z, arrayList, ea8Var));
            }
        });
    }

    public final vn2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(208) + 32;
        while ((bArr.length + nextInt) % 16 != 0) {
            nextInt++;
        }
        byte[] bArr2 = new byte[nextInt];
        Utilities.b.nextBytes(bArr2);
        bArr2[0] = (byte) nextInt;
        int length = nextInt + bArr.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, 0, bArr3, 0, nextInt);
        System.arraycopy(bArr, 0, bArr3, nextInt, bArr.length);
        byte[] o = Utilities.o(length, bArr3, 0);
        byte[] s = Utilities.s(r1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(s, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(s, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.i1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.i1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.g1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] s2 = Utilities.s(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(s2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(s2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(r1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        vn2 vn2Var = new vn2((byte) 11, false);
        vn2Var.d = bArr3;
        vn2Var.b = bArr11;
        vn2Var.e = o;
        vn2Var.c = r1;
        vn2Var.f = new o8a(bArr4, bArr5);
        return vn2Var;
    }

    public final void m1(Bundle bundle, y8d y8dVar, boolean z) {
        bundle.putString("phoneHash", y8dVar.phone_code_hash);
        g8d g8dVar = y8dVar.next_type;
        if (g8dVar == g8d.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (g8dVar == g8d.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (g8dVar == g8d.codeTypeSms) {
            bundle.putInt("nextType", 2);
        }
        int i = y8dVar.timeout;
        if (i == 0) {
            i = 60;
            y8dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        m8d m8dVar = y8dVar.type;
        if (m8dVar instanceof o8d) {
            bundle.putInt("type", 4);
            bundle.putInt("length", y8dVar.type.length);
            V1(bundle, 2, z);
        } else if (m8dVar instanceof r8d) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", y8dVar.type.pattern);
            V1(bundle, 1, z);
        } else if (m8dVar instanceof v8d) {
            bundle.putInt("type", 2);
            bundle.putInt("length", y8dVar.type.length);
            V1(bundle, 0, z);
        }
    }

    public final String n1() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            sb.append((CharSequence) editTextBoldCursorArr[i].getText());
            sb.append(",");
            i++;
        }
        if (this.e0 != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i2 >= editTextBoldCursorArr2.length) {
                    break;
                }
                sb.append((CharSequence) editTextBoldCursorArr2[i2].getText());
                sb.append(",");
                i2++;
            }
        }
        ArrayList arrayList = this.m1;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(((n8a) arrayList.get(i3)).b.id);
        }
        n8a n8aVar = this.p1;
        if (n8aVar != null) {
            sb.append(n8aVar.b.id);
        }
        n8a n8aVar2 = this.q1;
        if (n8aVar2 != null) {
            sb.append(n8aVar2.b.id);
        }
        n8a n8aVar3 = this.n1;
        if (n8aVar3 != null) {
            sb.append(n8aVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((n8a) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 0 && i != 2) {
                if (i == 1) {
                    if (intent != null && intent.getData() != null) {
                        ArrayList arrayList = new ArrayList();
                        ?? obj = new Object();
                        obj.a = intent.getData();
                        arrayList.add(obj);
                        R1(arrayList);
                        return;
                    } else if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), fj6.M0(2131743248, null), 0).show();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            d1();
            w22 w22Var = this.V0;
            if (w22Var != null) {
                w22Var.s1.F0(i, intent, this.U0);
            }
            this.U0 = null;
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        int i = this.b;
        if (i == 7) {
            if (z) {
                byte b = this.M1;
                axa[] axaVarArr = this.N1;
                axaVarArr[b].c(true);
                for (axa axaVar : axaVarArr) {
                    if (axaVar != null) {
                        axaVar.f();
                    }
                }
            }
        } else if (i != 0 && i != 5) {
            if (i == 1 || i == 2) {
                return !W0(z);
            }
        } else if (z) {
            V0(false);
        }
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        if (this.b == 3 && dialog == this.P1) {
            ArrayList arrayList = this.Q1;
            if (!arrayList.isEmpty()) {
                getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.W1);
        ex7.f(this.currentAccount).b(this, ex7.X1);
        ex7.f(this.currentAccount).b(this, ex7.r0);
        ex7.f(this.currentAccount).b(this, ex7.t0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.W1);
        ex7.f(this.currentAccount).n(this, ex7.X1);
        ex7.f(this.currentAccount).n(this, ex7.r0);
        ex7.f(this.currentAccount).n(this, ex7.t0);
        int i = 0;
        V0(false);
        w22 w22Var = this.V0;
        if (w22Var != null) {
            w22Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                axa[] axaVarArr = this.N1;
                if (i >= axaVarArr.length) {
                    break;
                }
                axa axaVar = axaVarArr[i];
                if (axaVar != null) {
                    axaVar.f();
                }
                i++;
            }
            ze zeVar = this.O1;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        w22 w22Var = this.V0;
        if (w22Var != null) {
            w22Var.F0();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        w22 w22Var;
        nke nkeVar;
        int i2 = this.b;
        if ((i2 == 1 || i2 == 2) && (w22Var = this.V0) != null) {
            if (i == 17) {
                w22Var.s1.l0(false);
            } else if (i == 21) {
                if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131689472, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131746844, null);
                    alertDialog$Builder.g(fj6.M0(2131746832, null), new ha8(this, (byte) 0));
                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    alertDialog$Builder.o();
                }
            } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                Q1(0);
            } else if (i == 22 && iArr != null && iArr.length > 0 && iArr[0] == 0 && (nkeVar = this.v0) != null) {
                nkeVar.callOnClick();
            }
        } else if (i2 == 3 && i == 6) {
            Z1(false, this.I1, this.J1, this.K1, this.L1);
        }
    }

    @Override
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        ViewGroup viewGroup;
        super.onResume();
        w22 w22Var = this.V0;
        if (w22Var != null) {
            w22Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
            this.c0[0].requestFocus();
            nm.J3(this.c0[0]);
            nm.i3(new ea8(this, (byte) 0), 200L);
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        try {
            ScrollView scrollView = this.f0;
            boolean z2 = false;
            if (scrollView != null) {
                nm.z3(scrollView, yle.v0(null, yle.m8, false));
            }
            int i = this.b;
            if (i != 2 && i != 1) {
                z = false;
            } else {
                z = true;
            }
            int v0 = yle.v0(null, yle.e6, false);
            int v02 = yle.v0(null, yle.f6, false);
            int v03 = yle.v0(null, yle.j7, false);
            if (z && (v0 != this.R1 || v02 != this.S1 || v03 != this.T1)) {
                z2 = true;
            }
            a2(this.c0, z, z2);
            a2(this.e0, z, z2);
            if (z2) {
                this.R1 = v0;
                this.S1 = v02;
                this.T1 = v03;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            nm.h3(new ea8(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    nm.J3(this.c0[0]);
                }
                if (this.R0 == 2) {
                    M1(false);
                }
            }
        } else if (i == 7) {
            if (z) {
                this.N1[this.M1].j();
            }
        } else if (i == 4) {
            if (z) {
                this.c0[0].requestFocus();
                nm.J3(this.c0[0]);
            }
        } else if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                nm.J3(this.c0[0]);
            }
        } else if (i != 2 && i != 1) {
        } else {
            d1();
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.U0 = bundle.getString("path");
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.U0;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final xpc t1(upc upcVar, boolean z) {
        String[] strArr;
        if (upcVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                xpc xpcVar = this.H.values.get(i);
                if (upcVar.type == xpcVar.type) {
                    if (z) {
                        if (!upcVar.selfie_required || (xpcVar.selfie instanceof jpc)) {
                            if (!upcVar.translation_required || !xpcVar.translation.isEmpty()) {
                                if (!v1(upcVar.type) || !xpcVar.files.isEmpty()) {
                                    if (!w1(upcVar.type) || (xpcVar.front_side instanceof jpc)) {
                                        jqc jqcVar = upcVar.type;
                                        if ((jqcVar != jqc.secureValueTypeDriverLicense && jqcVar != jqc.secureValueTypeIdentityCard) || (xpcVar.reverse_side instanceof jpc)) {
                                            if (jqcVar != jqc.secureValueTypePersonalDetails) {
                                                if (jqcVar == jqc.secureValueTypeAddress) {
                                                    strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                                                }
                                            } else {
                                                strArr = upcVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                                            }
                                            try {
                                                hpc hpcVar = xpcVar.data;
                                                JSONObject jSONObject = new JSONObject(i1(hpcVar.data, j1(hpcVar.secret, hpcVar.data_hash), xpcVar.data.data_hash));
                                                for (int i2 = 0; i2 < strArr.length; i2++) {
                                                    if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                                        return null;
                                                    }
                                                }
                                            } catch (Throwable unused) {
                                                return null;
                                            }
                                        } else {
                                            return null;
                                        }
                                    } else {
                                        return null;
                                    }
                                } else {
                                    return null;
                                }
                            } else {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                    return xpcVar;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean u1(jqc jqcVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == jqcVar) {
                return false;
            }
        }
        return true;
    }

    public final void x1(n8a n8aVar, int i, kb8 kb8Var, String str) {
        String str2 = n8aVar.c;
        this.r1.remove(n8aVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(kb8Var);
        } else if (i == 4) {
            this.o1.remove(n8aVar);
            this.l0.removeView(kb8Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(kb8Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(kb8Var);
        } else {
            this.m1.remove(n8aVar);
            this.h0.removeView(kb8Var);
        }
        HashMap hashMap = this.B1;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.C1;
        if (hashMap2 != null) {
            hashMap2.remove(str);
        }
        e2(i);
        if (str2 != null) {
            HashMap hashMap3 = this.s1;
            if (hashMap3.remove(str2) != null) {
                if (hashMap3.isEmpty()) {
                    this.P.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                pg4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final void y1() {
        bnd bndVar = new bnd();
        for (int i = 0; i < this.H.values.size(); i++) {
            bndVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bndVar, new ia8(this, (byte) 2));
    }

    public final void z1() {
        f21.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(t9f.h(this.currentAccount).d()));
    }

    public mb8(int i, r5d r5dVar, j6d j6dVar, upc upcVar, xpc xpcVar, upc upcVar2, xpc xpcVar2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        this.y = new int[3];
        this.o0 = new ArrayList();
        this.x0 = new boolean[3];
        this.y0 = true;
        this.Y0 = new ArrayList();
        this.Z0 = new HashMap();
        this.a1 = new HashMap();
        this.b1 = new HashMap();
        this.m1 = new ArrayList();
        this.o1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.t1 = new HashMap();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.y1 = new HashMap();
        this.z1 = new HashMap();
        this.C1 = new HashMap();
        this.H1 = new ra8(this);
        this.b = i;
        this.H = r5dVar;
        this.I = upcVar;
        if (upcVar != null) {
            this.y0 = upcVar.native_names;
        }
        this.L = xpcVar;
        this.J = upcVar2;
        this.M = xpcVar2;
        this.N = j6dVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new axa[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        if (i == 5) {
            if (t9f.h(this.currentAccount).n0 != null && t9f.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = t9f.h(this.currentAccount).n0;
                this.T0 = t9f.h(this.currentAccount).o0;
            }
            j6d j6dVar2 = this.N;
            if (j6dVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.n0(j6dVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (apa.e0 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.hash = apa.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new bg1((byte) 5));
            }
        }
    }
}
