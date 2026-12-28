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
public final class u98 extends e implements uv7 {
    public TextView A0;
    public HashMap A1;
    public rhe B0;
    public HashMap B1;
    public rhe C0;
    public final HashMap C1;
    public yka D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public l01 F1;
    public TextView G0;
    public boolean G1;
    public x2d H;
    public TextView H0;
    public final z88 H1;
    public final cnc I;
    public TextView I0;
    public String I1;
    public cnc J;
    public g64 J0;
    public su7 J1;
    public ArrayList K;
    public jge K0;
    public jf4 K1;
    public final fnc L;
    public jge L0;
    public l01 L1;
    public final fnc M;
    public ImageView M0;
    public byte M1;
    public p3d N;
    public TextView N0;
    public final fva[] N1;
    public e6d O;
    public TextView O0;
    public ze O1;
    public r7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public ry2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public ry2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public rhe V;
    public v22 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public ege Y;
    public final ArrayList Y0;
    public ege Z;
    public final HashMap Z0;
    public String a;
    public ege a0;
    public final HashMap a1;
    public final int b;
    public rhe b0;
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
    public u98 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public zl5 n0;
    public r6a n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public yka p0;
    public r6a p1;
    public yka q0;
    public r6a q1;
    public final String r;
    public jge r0;
    public final HashMap r1;
    public String s;
    public jge s0;
    public final HashMap s1;
    public jge t0;
    public final HashMap t1;
    public jge u0;
    public final HashMap u1;
    public rhe v0;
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

    public u98(int i, long j, String str, String str2, String str3, String str4, String str5, x2d x2dVar, p3d p3dVar) {
        this(i, x2dVar, p3dVar, (cnc) null, (fnc) null, (cnc) null, (fnc) null, (HashMap) null, (HashMap) null);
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
        if (i == 0 && !x2dVar.errors.isEmpty()) {
            try {
                Collections.sort(x2dVar.errors, new u07(this));
                int size = x2dVar.errors.size();
                int i3 = 0;
                while (i3 < size) {
                    gnc gncVar = x2dVar.errors.get(i3);
                    byte[] bArr = null;
                    if (gncVar instanceof lnc) {
                        lnc lncVar = (lnc) gncVar;
                        q1 = q1(lncVar.type);
                        str6 = lncVar.text;
                        bArr = lncVar.file_hash;
                        str7 = null;
                        str8 = "front";
                    } else if (gncVar instanceof mnc) {
                        mnc mncVar = (mnc) gncVar;
                        q1 = q1(mncVar.type);
                        str6 = mncVar.text;
                        bArr = mncVar.file_hash;
                        str7 = null;
                        str8 = "reverse";
                    } else if (gncVar instanceof nnc) {
                        nnc nncVar = (nnc) gncVar;
                        q1 = q1(nncVar.type);
                        str6 = nncVar.text;
                        bArr = nncVar.file_hash;
                        str7 = null;
                        str8 = "selfie";
                    } else {
                        if (gncVar instanceof onc) {
                            onc oncVar = (onc) gncVar;
                            q1 = q1(oncVar.type);
                            str6 = oncVar.text;
                            bArr = oncVar.file_hash;
                            str7 = null;
                        } else if (gncVar instanceof pnc) {
                            pnc pncVar = (pnc) gncVar;
                            q1 = q1(pncVar.type);
                            str6 = pncVar.text;
                            str7 = null;
                        } else {
                            if (gncVar instanceof jnc) {
                                jnc jncVar = (jnc) gncVar;
                                q1 = q1(jncVar.type);
                                str6 = jncVar.text;
                                bArr = jncVar.file_hash;
                                str7 = null;
                            } else if (gncVar instanceof knc) {
                                knc kncVar = (knc) gncVar;
                                q1 = q1(kncVar.type);
                                str6 = kncVar.text;
                                str7 = null;
                            } else if (gncVar instanceof hnc) {
                                hnc hncVar = (hnc) gncVar;
                                q1 = q1(hncVar.type);
                                str6 = hncVar.text;
                                bArr = hncVar.hash;
                                str7 = null;
                                str8 = "error_all";
                            } else {
                                if (gncVar instanceof inc) {
                                    inc incVar = (inc) gncVar;
                                    int i4 = 0;
                                    while (i4 < x2dVar.values.size()) {
                                        pmc pmcVar = x2dVar.values.get(i4).data;
                                        if (pmcVar != null && Arrays.equals(pmcVar.data_hash, incVar.data_hash)) {
                                            q1 = q1(incVar.type);
                                            str6 = incVar.text;
                                            String str10 = incVar.field;
                                            bArr = incVar.data_hash;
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

    public static int H0(u98 u98Var) {
        return u98Var.currentAccount;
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
                    cke.l(editTextBoldCursor, 30, aje.A6, null);
                    if (z) {
                        cke.l(editTextBoldCursor, 34, aje.B6, null);
                        cke.l(editTextBoldCursor, 35, aje.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            cke.F(editTextBoldCursor, aje.e6, aje.f6, aje.j7, null);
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

    public static String o1(r6a r6aVar) {
        byte[] bArr;
        if (r6aVar != null) {
            rmc rmcVar = r6aVar.b;
            if (rmcVar != null && (bArr = rmcVar.file_hash) != null) {
                return Base64.encodeToString(bArr, 2);
            }
            byte[] bArr2 = r6aVar.f;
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

    public static String q1(rnc rncVar) {
        if (rncVar == rnc.secureValueTypePersonalDetails) {
            return "personal_details";
        }
        if (rncVar == rnc.secureValueTypePassport) {
            return "passport";
        }
        if (rncVar == rnc.secureValueTypeInternalPassport) {
            return "internal_passport";
        }
        if (rncVar == rnc.secureValueTypeDriverLicense) {
            return "driver_license";
        }
        if (rncVar == rnc.secureValueTypeIdentityCard) {
            return "identity_card";
        }
        if (rncVar == rnc.secureValueTypeUtilityBill) {
            return "utility_bill";
        }
        if (rncVar == rnc.secureValueTypeAddress) {
            return "address";
        }
        if (rncVar == rnc.secureValueTypeBankStatement) {
            return "bank_statement";
        }
        if (rncVar == rnc.secureValueTypeRentalAgreement) {
            return "rental_agreement";
        }
        if (rncVar == rnc.secureValueTypeTemporaryRegistration) {
            return "temporary_registration";
        }
        if (rncVar == rnc.secureValueTypePassportRegistration) {
            return "passport_registration";
        }
        if (rncVar == rnc.secureValueTypeEmail) {
            return "email";
        }
        if (rncVar == rnc.secureValueTypePhone) {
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

    public static String s1(rnc rncVar) {
        if (rncVar == rnc.secureValueTypePassport) {
            return ki6.M0(2131754671, null);
        }
        if (rncVar == rnc.secureValueTypeDriverLicense) {
            return ki6.M0(2131754676, null);
        }
        if (rncVar == rnc.secureValueTypeIdentityCard) {
            return ki6.M0(2131754673, null);
        }
        if (rncVar == rnc.secureValueTypeUtilityBill) {
            return ki6.M0(2131754666, null);
        }
        if (rncVar == rnc.secureValueTypeBankStatement) {
            return ki6.M0(2131754677, null);
        }
        if (rncVar == rnc.secureValueTypeRentalAgreement) {
            return ki6.M0(2131754668, null);
        }
        if (rncVar == rnc.secureValueTypeInternalPassport) {
            return ki6.M0(2131754672, null);
        }
        if (rncVar == rnc.secureValueTypePassportRegistration) {
            return ki6.M0(2131754670, null);
        }
        if (rncVar == rnc.secureValueTypeTemporaryRegistration) {
            return ki6.M0(2131754667, null);
        }
        if (rncVar == rnc.secureValueTypePhone) {
            return ki6.M0(2131754669, null);
        }
        if (rncVar == rnc.secureValueTypeEmail) {
            return ki6.M0(2131754675, null);
        }
        return "";
    }

    public static int u0(u98 u98Var) {
        return u98Var.currentAccount;
    }

    public static boolean v1(rnc rncVar) {
        if (rncVar != rnc.secureValueTypeUtilityBill && rncVar != rnc.secureValueTypeBankStatement && rncVar != rnc.secureValueTypePassportRegistration && rncVar != rnc.secureValueTypeTemporaryRegistration && rncVar != rnc.secureValueTypeRentalAgreement) {
            return false;
        }
        return true;
    }

    public static boolean w1(rnc rncVar) {
        if (rncVar != rnc.secureValueTypeDriverLicense && rncVar != rnc.secureValueTypePassport && rncVar != rnc.secureValueTypeInternalPassport && rncVar != rnc.secureValueTypeIdentityCard) {
            return false;
        }
        return true;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hkd((byte) 17), new q88(this, (byte) 0), 10), this.classGuid);
        } else if (getParentActivity() == null) {
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            alertDialog$Builder.g(ki6.M0(2131745631, null), new p88(this, (byte) 4));
            String M0 = ki6.M0(2131745632, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131745634, null);
            showDialog(zeVar);
        }
    }

    public final void B1() {
        q2f q2fVar = new q2f(this.currentAccount, 0, this.N);
        q2fVar.b0 = true;
        presentFragment(q2fVar);
    }

    public final void C1(q5d q5dVar) {
        p3d p3dVar = this.N;
        p3dVar.email_unconfirmed_pattern = q5dVar.email_pattern;
        presentFragment(new q2f(this.currentAccount, 4, p3dVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        cnc cncVar;
        cnc cncVar2;
        cnc cncVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            bnc bncVar = this.H.required_types.get(i3);
            if (bncVar instanceof cnc) {
                cncVar = (cnc) bncVar;
            } else {
                if (bncVar instanceof dnc) {
                    dnc dncVar = (dnc) bncVar;
                    if (dncVar.types.isEmpty()) {
                        continue;
                    } else {
                        bnc bncVar2 = dncVar.types.get(0);
                        if (bncVar2 instanceof cnc) {
                            cnc cncVar4 = (cnc) bncVar2;
                            int size2 = dncVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    bnc bncVar3 = dncVar.types.get(i4);
                                    if (bncVar3 instanceof cnc) {
                                        cnc cncVar5 = (cnc) bncVar3;
                                        if (t1(cncVar5, true) != null) {
                                            cncVar = cncVar5;
                                            break;
                                        }
                                    }
                                    i4++;
                                } else {
                                    cncVar = cncVar4;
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
            fnc t1 = t1(cncVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                t98 t98Var = (t98) hashMap2.get(cncVar);
                if (t98Var == null && (cncVar2 = (cnc) hashMap.get(cncVar)) != null) {
                    t98Var = (t98) hashMap2.get(cncVar2);
                }
                nm.E3(t98Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(cncVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                t98 t98Var2 = (t98) hashMap2.get(cncVar);
                if (t98Var2 == null && (cncVar3 = (cnc) hashMap.get(cncVar)) != null) {
                    t98Var2 = (t98) hashMap2.get(cncVar3);
                }
                nm.E3(t98Var2);
                return;
            }
            boolean z = cncVar.selfie_required;
            boolean z2 = cncVar.translation_required;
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
            a98 a98Var = (a98) arrayList2.get(i5);
            fnc fncVar = a98Var.a;
            JSONObject jSONObject2 = new JSONObject();
            ymc ymcVar = fncVar.plain_data;
            if (ymcVar != null) {
                if (ymcVar instanceof zmc) {
                    zmc zmcVar = (zmc) ymcVar;
                } else if (ymcVar instanceof anc) {
                    anc ancVar = (anc) ymcVar;
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    pmc pmcVar = fncVar.data;
                    if (pmcVar != null) {
                        byte[] j1 = j1(pmcVar.secret, pmcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(fncVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (!fncVar.files.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = fncVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            rmc rmcVar = (rmc) fncVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(rmcVar.secret, rmcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(rmcVar.file_hash, 2));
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
                    qmc qmcVar = fncVar.front_side;
                    if (qmcVar instanceof rmc) {
                        rmc rmcVar2 = (rmc) qmcVar;
                        byte[] j13 = j1(rmcVar2.secret, rmcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(rmcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    qmc qmcVar2 = fncVar.reverse_side;
                    if (qmcVar2 instanceof rmc) {
                        rmc rmcVar3 = (rmc) qmcVar2;
                        byte[] j14 = j1(rmcVar3.secret, rmcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(rmcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (a98Var.b) {
                        qmc qmcVar3 = fncVar.selfie;
                        if (qmcVar3 instanceof rmc) {
                            rmc rmcVar4 = (rmc) qmcVar3;
                            byte[] j15 = j1(rmcVar4.secret, rmcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(rmcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (a98Var.c && !fncVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = fncVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            rmc rmcVar5 = (rmc) fncVar.translation.get(i8);
                            byte[] j16 = j1(rmcVar5.secret, rmcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(rmcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(fncVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                ?? tLObject = new TLObject();
                tLObject.type = fncVar.type;
                tLObject.hash = fncVar.hash;
                tLMethod.value_hashes.add(tLObject);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            ?? tLObject2 = new TLObject();
            tLObject2.type = fncVar.type;
            tLObject2.hash = fncVar.hash;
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
        un2 l1 = l1(nm.k1(jSONObject9.toString()));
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
            tg4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new q88(this, b)), this.classGuid);
    }

    public final void E1(java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.E1(java.lang.String, boolean):void");
    }

    public final void F1(r6a r6aVar, int i) {
        String str = r6aVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            r6a r6aVar2 = this.n1;
            if (r6aVar2 != null) {
                s98 s98Var = (s98) hashMap.remove(r6aVar2);
                if (s98Var != null) {
                    this.k0.removeView(s98Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            r6a r6aVar3 = this.p1;
            if (r6aVar3 != null) {
                s98 s98Var2 = (s98) hashMap.remove(r6aVar3);
                if (s98Var2 != null) {
                    this.i0.removeView(s98Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            r6a r6aVar4 = this.q1;
            if (r6aVar4 != null) {
                s98 s98Var3 = (s98) hashMap.remove(r6aVar4);
                if (s98Var3 != null) {
                    this.j0.removeView(s98Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, r6aVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        og4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(r6aVar, i);
        e2(i);
    }

    public final void G1(TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, jmd jmdVar) {
        if (tL_error == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", str);
            u98 u98Var = new u98(7, this.H, this.N, this.I, (fnc) null, (cnc) null, (fnc) null, hashMap, (HashMap) null);
            u98Var.currentAccount = this.currentAccount;
            u98Var.i1 = this.i1;
            u98Var.g1 = this.g1;
            u98Var.F1 = l01Var;
            u98Var.O = (e6d) tLObject;
            presentFragment(u98Var, true);
            return;
        }
        qk.c0(this.currentAccount, tL_error, this, jmdVar, str);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new q88(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        ze zeVar = this.O1;
        if (zeVar == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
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
        Utilities.e.b(new dy6(this, z, obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rnc rncVar = rnc.secureValueTypePhone;
        if (u1(rncVar)) {
            arrayList.add(ki6.M0(2131754669, null));
            arrayList2.add(rncVar);
        }
        rnc rncVar2 = rnc.secureValueTypeEmail;
        if (u1(rncVar2)) {
            arrayList.add(ki6.M0(2131754675, null));
            arrayList2.add(rncVar2);
        }
        rnc rncVar3 = rnc.secureValueTypePersonalDetails;
        if (u1(rncVar3)) {
            arrayList.add(ki6.M0(2131754674, null));
            arrayList2.add(rncVar3);
        }
        rnc rncVar4 = rnc.secureValueTypePassport;
        if (u1(rncVar4)) {
            arrayList.add(ki6.M0(2131754671, null));
            arrayList2.add(rncVar4);
        }
        rnc rncVar5 = rnc.secureValueTypeInternalPassport;
        if (u1(rncVar5)) {
            arrayList.add(ki6.M0(2131754672, null));
            arrayList2.add(rncVar5);
        }
        rnc rncVar6 = rnc.secureValueTypePassportRegistration;
        if (u1(rncVar6)) {
            arrayList.add(ki6.M0(2131754670, null));
            arrayList2.add(rncVar6);
        }
        rnc rncVar7 = rnc.secureValueTypeTemporaryRegistration;
        if (u1(rncVar7)) {
            arrayList.add(ki6.M0(2131754667, null));
            arrayList2.add(rncVar7);
        }
        rnc rncVar8 = rnc.secureValueTypeIdentityCard;
        if (u1(rncVar8)) {
            arrayList.add(ki6.M0(2131754673, null));
            arrayList2.add(rncVar8);
        }
        rnc rncVar9 = rnc.secureValueTypeDriverLicense;
        if (u1(rncVar9)) {
            arrayList.add(ki6.M0(2131754676, null));
            arrayList2.add(rncVar9);
        }
        rnc rncVar10 = rnc.secureValueTypeAddress;
        if (u1(rncVar10)) {
            arrayList.add(ki6.M0(2131754678, null));
            arrayList2.add(rncVar10);
        }
        rnc rncVar11 = rnc.secureValueTypeUtilityBill;
        if (u1(rncVar11)) {
            arrayList.add(ki6.M0(2131754666, null));
            arrayList2.add(rncVar11);
        }
        rnc rncVar12 = rnc.secureValueTypeBankStatement;
        if (u1(rncVar12)) {
            arrayList.add(ki6.M0(2131754677, null));
            arrayList2.add(rncVar12);
        }
        rnc rncVar13 = rnc.secureValueTypeRentalAgreement;
        if (u1(rncVar13)) {
            arrayList.add(ki6.M0(2131754668, null));
            arrayList2.add(rncVar13);
        }
        if (getParentActivity() != null && !arrayList.isEmpty()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131747061, null);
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
            X1(ki6.M0(2131689472, null), ki6.a0("PassportUploadMaxReached", null, 2131747016, ki6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        v22 v22Var = this.V0;
        byte b2 = this.W0;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        v22Var.b3 = z;
        if (b2 == 0) {
            size = arrayList.size();
        } else {
            if (b2 == 4) {
                size = this.o1.size();
            }
            v22Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        i = 20 - size;
        v22Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
        showDialog(this.V0);
    }

    public final void P1(cnc cncVar, cnc cncVar2, ArrayList arrayList, boolean z) {
        int i;
        rnc rncVar;
        int i2;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        rnc rncVar2 = cncVar.type;
        if (cncVar2 != null) {
            rncVar = cncVar2.type;
        } else {
            rncVar = null;
        }
        if (rncVar2 == rnc.secureValueTypePersonalDetails) {
            i2 = 1;
        } else if (rncVar2 == rnc.secureValueTypeAddress) {
            i2 = 2;
        } else if (rncVar2 == rnc.secureValueTypePhone) {
            i2 = 3;
        } else if (rncVar2 == rnc.secureValueTypeEmail) {
            i2 = 4;
        } else {
            i2 = -1;
        }
        if (i2 != -1) {
            HashMap hashMap4 = this.y1;
            if (!z) {
                hashMap = (HashMap) hashMap4.get(q1(rncVar2));
            } else {
                hashMap = null;
            }
            HashMap hashMap5 = (HashMap) hashMap4.get(q1(rncVar));
            fnc t1 = t1(cncVar, false);
            fnc t12 = t1(cncVar2, false);
            HashMap hashMap6 = hashMap;
            x2d x2dVar = this.H;
            int i3 = i2;
            p3d p3dVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(cncVar);
            if (cncVar2 != null) {
                hashMap2 = hashMap5;
                hashMap3 = (HashMap) hashMap7.get(cncVar2);
            } else {
                hashMap2 = hashMap5;
                hashMap3 = null;
            }
            u98 u98Var = new u98(i3, x2dVar, p3dVar, cncVar, t1, cncVar2, t12, hashMap8, hashMap3);
            u98Var.F1 = new l01(this, rncVar2, z, i);
            u98Var.currentAccount = this.currentAccount;
            u98Var.i1 = this.i1;
            u98Var.g1 = this.g1;
            u98Var.c = this.c;
            u98Var.A1 = hashMap6;
            u98Var.z0 = z;
            u98Var.B1 = hashMap2;
            u98Var.K = arrayList;
            if (i3 == 4) {
                u98Var.h1 = this.h1;
            }
            presentFragment(u98Var);
        }
    }

    public final void Q0(final r6a r6aVar, final int i) {
        String M0;
        String str;
        String v;
        if (i == 1) {
            this.n1 = r6aVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(r6aVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = r6aVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = r6aVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(r6aVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final s98 s98Var = new s98(this, getParentActivity());
        s98Var.setTag(r6aVar);
        wu9 L0 = aje.L0(true);
        yje M = cke.M(aje.X5);
        yje M2 = cke.M(aje.c6);
        s98Var.setBackground(L0);
        cke.j(s98Var, L0, M, M2, null);
        this.r1.put(r6aVar, s98Var);
        String o1 = o1(r6aVar);
        if (i == 1) {
            M0 = ki6.M0(2131747028, null);
            this.k0.addView(s98Var, nqh.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = ki6.M0(2131753901, null);
            this.l0.addView(s98Var, nqh.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            rnc rncVar = this.J.type;
            if (rncVar != rnc.secureValueTypePassport && rncVar != rnc.secureValueTypeInternalPassport) {
                M0 = ki6.M0(2131747133, null);
            } else {
                M0 = ki6.M0(2131747075, null);
            }
            this.i0.addView(s98Var, nqh.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = ki6.M0(2131747037, null);
            this.j0.addView(s98Var, nqh.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = ki6.M0(2131753901, null);
            this.h0.addView(s98Var, nqh.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = s98Var.b;
        if (hashMap != null && (v = (String) hashMap.get(str)) != null) {
            cke.X(textView, aje.j7, null);
            this.C1.put(str, "");
        } else {
            v = ki6.v(r6aVar.b.date);
        }
        s98Var.a.setText(M0);
        textView.setText(v);
        cg0 cg0Var = s98Var.c;
        cg0Var.getClass();
        ?? obj = new Object();
        obj.h = r6aVar;
        cg0Var.l(obj, "48_48", null, null, null, null, 0, null);
        s98Var.f = r6aVar;
        s98Var.a(false);
        s98Var.setOnClickListener(new jb(this, i, (byte) 4));
        final String str2 = str;
        s98Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                final u98 u98Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                final byte b = i;
                ze zeVar = alertDialog$Builder.a;
                if (b == 1) {
                    zeVar.X = ki6.M0(2131747147, null);
                } else {
                    zeVar.X = ki6.M0(2131747149, null);
                }
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.V = ki6.M0(2131689472, null);
                String M02 = ki6.M0(2131747396, null);
                final s98 s98Var2 = s98Var;
                final r6a r6aVar2 = r6aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new re() {
                    @Override
                    public final void u(ze zeVar2, int i2) {
                        u98Var.x1(r6aVar2, b, s98Var2, str3);
                    }
                });
                u98Var.showDialog(zeVar);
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
                tg4.g(e, true);
            }
        }
    }

    public final void R0(rmc rmcVar, int i) {
        byte[] bArr = rmcVar.secret;
        byte[] bArr2 = rmcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new r6a(new s6a(bArr3, bArr4), rmcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == rnc.secureValueTypePersonalDetails) {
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
        Utilities.e.b(new iy6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qmc qmcVar = (qmc) arrayList.get(i);
            if (qmcVar instanceof rmc) {
                R0((rmc) qmcVar, 0);
            }
        }
    }

    public final void S1(cnc cncVar) {
        if (cncVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (cncVar.type == this.H.values.get(i).type) {
                    this.H.values.remove(i);
                    return;
                }
            }
        }
    }

    public final defpackage.t98 T0(android.content.Context r28, defpackage.cnc r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.T0(android.content.Context, cnc, java.util.ArrayList, boolean, boolean):t98");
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
            qmc qmcVar = (qmc) arrayList.get(i);
            if (qmcVar instanceof rmc) {
                R0((rmc) qmcVar, 4);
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
                        editTextBoldCursor.setText(ki6.M0(2131747073, null));
                        break;
                    } else if ("female".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(ki6.M0(2131747134, null));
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
                    editTextBoldCursor.setText(ki6.M0(2131747059, null));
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
                    e21.r(parentActivity, Uri.parse(str + "&tg_passport=success"), true, true);
                } else if (!this.j1 && (i2 == 5 || i2 == 0)) {
                    Activity parentActivity2 = getParentActivity();
                    e21.r(parentActivity2, Uri.parse(str + "&tg_passport=cancel"), true, true);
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
        fva[] fvaVarArr = this.N1;
        fva fvaVar = fvaVarArr[b];
        fva fvaVar2 = fvaVarArr[i];
        this.M1 = i;
        fvaVar2.m(bundle, false);
        fvaVar2.j();
        if (z) {
            Point point = nm.q;
            fvaVar2.setTranslationX(point.x);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(fvaVar, "translationX", -point.x), ObjectAnimator.ofFloat(fvaVar2, "translationX", 0.0f));
            animatorSet.addListener(new e98((Object) fvaVar2, (View) fvaVar, (byte) 0));
            animatorSet.start();
            return;
        }
        fvaVar2.setTranslationX(0.0f);
        fvaVar2.setVisibility(0);
        if (fvaVar != fvaVar2) {
            fvaVar.setVisibility(8);
        }
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str != null && !str.equals(n1())) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(ki6.M0(2131747145, null), new p88(this, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                String M0 = ki6.M0(2131751328, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131747144, null);
                showDialog(zeVar);
            }
            return true;
        }
        return false;
    }

    public final void W1(defpackage.cnc r35, java.lang.String r36, java.lang.String r37, defpackage.cnc r38, java.lang.String r39, boolean r40, int r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.W1(cnc, java.lang.String, java.lang.String, cnc, java.lang.String, boolean, int):void");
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
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final boolean Y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.Y0():boolean");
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
                ry2 ry2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ry2Var, property4, 0.1f);
                ry2 ry2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ry2Var2, property5, 0.1f);
                ry2 ry2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ry2Var3, property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), property6, 1.0f));
            }
            this.Q.addListener(new d98(this, z2, (byte) 0));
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
                ry2 ry2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ry2Var4, property10, 0.1f);
                ry2 ry2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ry2Var5, property11, 0.1f);
                ry2 ry2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ry2Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.S, property10, 1.0f), ObjectAnimator.ofFloat(this.S, property11, 1.0f), ObjectAnimator.ofFloat(this.S, property12, 1.0f));
            }
            this.Q.addListener(new d98(this, z2, (byte) 1));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        String str;
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str2 = (String) this.c1.get(this.w);
            String str3 = (String) fna.n().get(this.w);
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
                    cke.Z(this.q0, getParentActivity(), 2131231238, aje.V6);
                }
                this.u0.setText(ki6.a0("PassportNativeInfo", null, 2131747063, str2));
                if (str3 != null) {
                    str = ki6.K0("PassportLanguage_".concat(str3));
                } else {
                    str = null;
                }
                zl5 zl5Var = this.n0;
                if (str != null) {
                    zl5Var.setText(ki6.a0("PassportNativeHeaderLang", null, 2131747064, str));
                } else {
                    zl5Var.setText(ki6.M0(2131747065, null));
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                                if (str != null) {
                                    editTextBoldCursorArr2[i4].setHintText(ki6.M0(2131747023, null));
                                } else {
                                    editTextBoldCursorArr2[i4].setHintText(ki6.a0("PassportSurnameCountry", null, 2131747022, str2));
                                }
                            }
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                            if (str != null) {
                                editTextBoldCursorArr3[i4].setHintText(ki6.M0(2131747072, null));
                            } else {
                                editTextBoldCursorArr3[i4].setHintText(ki6.a0("PassportMidnameCountry", null, 2131747071, str2));
                            }
                        }
                    } else {
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                        if (str != null) {
                            editTextBoldCursorArr4[i4].setHintText(ki6.M0(2131747069, null));
                        } else {
                            editTextBoldCursorArr4[i4].setHintText(ki6.a0("PassportNameCountry", null, 2131747067, str2));
                        }
                    }
                }
                if (z) {
                    nm.h3(new m88(this, (byte) 2));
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
                    cke.Z(this.q0, getParentActivity(), 2131231238, aje.V6);
                } else {
                    cke.Z(this.q0, getParentActivity(), 2131231239, aje.V6);
                }
            }
        }
    }

    public final void Z1(boolean z, String str, su7 su7Var, jf4 jf4Var, l01 l01Var) {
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
                        alertDialog$Builder.a.V = ki6.M0(2131689472, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        String M0 = ki6.M0(2131754228, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        this.P1 = showDialog(zeVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = jf4Var;
                    this.J1 = su7Var;
                    this.L1 = l01Var;
                    return;
                }
            }
        } else {
            z3 = true;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.phone_number = str;
        lxb lxbVar = new lxb();
        tLMethod.settings = lxbVar;
        if (z2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        lxbVar.allow_flashcall = z4;
        lxbVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (tLMethod.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z5 = y21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (tLMethod.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                lxb lxbVar2 = tLMethod.settings;
                if (!isEmpty) {
                    lxbVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    lxb lxbVar3 = tLMethod.settings;
                    if (!lxbVar3.current_number) {
                        lxbVar3.allow_flashcall = false;
                    }
                } else {
                    lxbVar2.unknown_number = true;
                    lxbVar2.current_number = false;
                }
            } catch (Exception e) {
                tLMethod.settings.allow_flashcall = false;
                tg4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new rv0((Object) this, str, (Object) l01Var, (Object) tLMethod, (byte) 13), 2);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.y7));
        hashSet.add(Integer.valueOf(aje.x7));
        hashSet.add(Integer.valueOf(aje.vi));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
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
                spannableStringBuilder.setSpan(new at4(aje.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        cnc cncVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (cncVar != null) {
            aVar.setTitle(s1(cncVar.type));
        } else {
            aVar.setTitle(ki6.M0(2131747057, null));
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
        rnc rncVar;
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
            tg4.g(e, true);
        }
        jge jgeVar = new jge(context);
        this.t0 = jgeVar;
        int i2 = aje.V6;
        cke.Z(jgeVar, context, 2131231240, i2);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, nqh.o(-1, -2));
        b1(true);
        cnc cncVar = this.J;
        if (cncVar != null) {
            rnc rncVar2 = cncVar.type;
            rnc rncVar3 = rnc.secureValueTypeTemporaryRegistration;
            rnc rncVar4 = rnc.secureValueTypePassportRegistration;
            j = 0;
            rnc rncVar5 = rnc.secureValueTypeUtilityBill;
            rnc rncVar6 = rnc.secureValueTypeBankStatement;
            rnc rncVar7 = rnc.secureValueTypeRentalAgreement;
            if (rncVar2 == rncVar7) {
                this.actionBar.setTitle(ki6.M0(2131754668, null));
            } else if (rncVar2 == rncVar6) {
                this.actionBar.setTitle(ki6.M0(2131754677, null));
            } else if (rncVar2 == rncVar5) {
                this.actionBar.setTitle(ki6.M0(2131754666, null));
            } else if (rncVar2 == rncVar4) {
                this.actionBar.setTitle(ki6.M0(2131754670, null));
            } else if (rncVar2 == rncVar3) {
                this.actionBar.setTitle(ki6.M0(2131754667, null));
            }
            zl5 zl5Var = new zl5(context);
            this.n0 = zl5Var;
            zl5Var.setText(ki6.M0(2131747141, null));
            zl5 zl5Var2 = this.n0;
            int i3 = aje.X5;
            cke.h(i3, null, zl5Var2);
            this.g0.addView(this.n0, nqh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, nqh.o(-1, -2));
            rhe rheVar = new rhe(context);
            this.V = rheVar;
            wu9 L0 = aje.L0(true);
            yje M = cke.M(i3);
            int i4 = aje.c6;
            yje M2 = cke.M(i4);
            rheVar.setBackground(L0);
            cke.j(rheVar, L0, M, M2, null);
            this.g0.addView(this.V, nqh.o(-1, -2));
            this.V.setOnClickListener(new l88(this, (byte) 7));
            jge jgeVar2 = new jge(context);
            this.r0 = jgeVar2;
            cke.Z(jgeVar2, context, 2131231238, i2);
            if (this.c != 0) {
                String M0 = ki6.M0(2131747192, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                rnc rncVar8 = this.J.type;
                if (rncVar8 == rncVar7) {
                    String M02 = ki6.M0(2131747190, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (rncVar8 == rncVar5) {
                    String M03 = ki6.M0(2131747186, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (rncVar8 == rncVar4) {
                    String M04 = ki6.M0(2131747176, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (rncVar8 == rncVar3) {
                    String M05 = ki6.M0(2131747174, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (rncVar8 == rncVar6) {
                    String M06 = ki6.M0(2131747188, null);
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
                rncVar = rncVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                rncVar = rncVar6;
                spannableStringBuilder.setSpan(new at4(aje.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, nqh.o(-1, -2));
            if (this.J.translation_required) {
                zl5 zl5Var3 = new zl5(context);
                this.n0 = zl5Var3;
                zl5Var3.setText(ki6.M0(2131747020, null));
                cke.h(i3, null, this.n0);
                this.g0.addView(this.n0, nqh.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, nqh.o(-1, -2));
                rhe rheVar2 = new rhe(context);
                this.b0 = rheVar2;
                wu9 L02 = aje.L0(true);
                yje M3 = cke.M(i3);
                yje M4 = cke.M(i4);
                rheVar2.setBackground(L02);
                cke.j(rheVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, nqh.o(-1, -2));
                this.b0.setOnClickListener(new l88(this, (byte) 8));
                jge jgeVar3 = new jge(context);
                this.s0 = jgeVar3;
                cke.Z(jgeVar3, context, 2131231238, i2);
                if (this.c != 0) {
                    String M07 = ki6.M0(2131747168, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    rnc rncVar9 = this.J.type;
                    if (rncVar9 == rncVar7) {
                        String M08 = ki6.M0(2131747173, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (rncVar9 == rncVar5) {
                        String M09 = ki6.M0(2131747171, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (rncVar9 == rncVar4) {
                        String M010 = ki6.M0(2131747170, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (rncVar9 == rncVar3) {
                        String M011 = ki6.M0(2131747169, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (rncVar9 == rncVar) {
                        String M012 = ki6.M0(2131747172, null);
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
                        spannableStringBuilder2.setSpan(new at4(aje.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, nqh.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(ki6.M0(2131747167, null));
        }
        zl5 zl5Var4 = new zl5(context);
        this.n0 = zl5Var4;
        zl5Var4.setText(ki6.M0(2131747166, r9));
        cke.h(aje.X5, r9, this.n0);
        this.g0.addView(this.n0, nqh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        for (int i5 = 0; i5 < 6; i5++) {
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i5] = editTextBoldCursor;
            v88 v88Var = new v88(context, editTextBoldCursor, (byte) 0);
            v88Var.setWillNotDraw(false);
            this.g0.addView(v88Var, nqh.o(-1, -2));
            int i6 = aje.X5;
            cke.h(i6, null, v88Var);
            int i7 = 5;
            if (i5 == 5) {
                View view = new View(context);
                this.W = view;
                cke.h(i6, null, view);
                this.g0.addView(this.W, nqh.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                v88Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i5].setTag(Integer.valueOf(i5));
            this.c0[i5].setSupportRtlHint(true);
            this.c0[i5].setTextSize(1, 16.0f);
            cke.A(this.c0[i5], aje.B6, null);
            cke.z(this.c0[i5], aje.F6, null);
            this.c0[i5].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i5];
            int i8 = aje.A6;
            cke.X(editTextBoldCursor2, i8, null);
            this.c0[i5].setBackgroundDrawable(null);
            cke.v(this.c0[i5], i8, null);
            this.c0[i5].setCursorSize(nm.M(20.0f));
            this.c0[i5].setCursorWidth(1.5f);
            cke.F(this.c0[i5], aje.e6, aje.f6, aje.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i5 == 5) {
                editTextBoldCursorArr[i5].setOnTouchListener(new n88(this, (byte) 2));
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
                                    this.c0[i5].setHintText(ki6.M0(2131747159, null));
                                    str = "country_code";
                                }
                            } else {
                                this.c0[i5].setHintText(ki6.M0(2131747026, null));
                                str = "state";
                            }
                        } else {
                            this.c0[i5].setHintText(ki6.M0(2131747160, null));
                            str = "city";
                        }
                    } else {
                        this.c0[i5].setHintText(ki6.M0(2131747045, null));
                        str = "post_code";
                    }
                } else {
                    this.c0[i5].setHintText(ki6.M0(2131747024, null));
                    str = "street_line2";
                }
            } else {
                this.c0[i5].setHintText(ki6.M0(2131747025, null));
                str = "street_line1";
            }
            U1(this.w1, this.c0[i5], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i5 == 2) {
                editTextBoldCursorArr2[i5].addTextChangedListener(new w88(this, editTextBoldCursor, str));
                i = 0;
                this.c0[i5].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                i = 0;
                editTextBoldCursorArr2[i5].addTextChangedListener(new x88(this, editTextBoldCursor, str, (byte) 0));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i5];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i5].setPadding(i, i, i, i);
            EditTextBoldCursor editTextBoldCursor4 = this.c0[i5];
            if (!ki6.a0) {
                i7 = 3;
            }
            editTextBoldCursor4.setGravity(i7 | 16);
            v88Var.addView(this.c0[i5], nqh.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i5].setOnEditorActionListener(new o88(this, (byte) 3));
        }
        yka ykaVar = new yka(context, (g59) null);
        this.p0 = ykaVar;
        this.g0.addView(ykaVar, nqh.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        int i9 = (this.c > j ? 1 : (this.c == j ? 0 : -1));
        fnc fncVar = this.M;
        if (((i9 != 0 || this.J == null) && this.L != null && !this.z0) || fncVar != null) {
            if (fncVar != null) {
                S0(fncVar.files);
                U0(fncVar.translation);
            }
            yka ykaVar2 = this.p0;
            int i10 = aje.V6;
            cke.Z(ykaVar2, context, 2131231238, i10);
            rhe rheVar3 = new rhe(context);
            cke.X(rheVar3.getTextView(), aje.j7, null);
            wu9 L03 = aje.L0(true);
            yje M5 = cke.M(aje.X5);
            yje M6 = cke.M(aje.c6);
            rheVar3.setBackground(L03);
            cke.j(rheVar3, L03, M5, M6, null);
            if (this.J == null) {
                rheVar3.b(ki6.M0(2131747152, null), false);
            } else {
                rheVar3.b(ki6.M0(2131747157, null), false);
            }
            this.g0.addView(rheVar3, nqh.o(-1, -2));
            rheVar3.setOnClickListener(new l88(this, (byte) 10));
            yka ykaVar3 = new yka(context, (g59) null);
            this.p0 = ykaVar3;
            cke.Z(ykaVar3, context, 2131231239, i10);
            this.g0.addView(this.p0, nqh.o(-1, -2));
        } else {
            yka ykaVar4 = this.p0;
            int i11 = aje.V6;
            cke.Z(ykaVar4, context, 2131231239, i11);
            if (this.z0 && this.J != null) {
                cke.Z(this.r0, context, 2131231239, i11);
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
        if (!u1(rnc.secureValueTypePhone) && !u1(rnc.secureValueTypeEmail) && !u1(rnc.secureValueTypePersonalDetails) && !u1(rnc.secureValueTypePassport) && !u1(rnc.secureValueTypeInternalPassport) && !u1(rnc.secureValueTypeIdentityCard) && !u1(rnc.secureValueTypeDriverLicense) && !u1(rnc.secureValueTypeAddress) && !u1(rnc.secureValueTypeUtilityBill) && !u1(rnc.secureValueTypePassportRegistration) && !u1(rnc.secureValueTypeTemporaryRegistration) && !u1(rnc.secureValueTypeBankStatement) && !u1(rnc.secureValueTypeRentalAgreement)) {
            this.B0.setVisibility(8);
        } else {
            this.B0.setVisibility(0);
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.createView(android.content.Context):android.view.View");
    }

    public final void d1() {
        if (getParentActivity() != null && this.V0 == null) {
            v22 v22Var = new v22(getParentActivity(), this, false, false);
            this.V0 = v22Var;
            v22Var.g3 = new f98(this, (byte) 0);
        }
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            p3d p3dVar = this.N;
            if (p3dVar != null && this.R0 == 0) {
                boolean z = p3dVar.has_password;
                jge jgeVar = this.K0;
                if (!z) {
                    jgeVar.setVisibility(0);
                    this.M0.setVisibility(0);
                    this.N0.setVisibility(0);
                    this.O0.setVisibility(0);
                    this.P0.setVisibility(8);
                    this.d0[0].setVisibility(8);
                    this.P.setVisibility(8);
                    this.Q0.setVisibility(8);
                    this.L0.setVisibility(8);
                    this.K0.setLayoutParams(nqh.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                    this.J0.setVisibility(8);
                    return;
                }
                jgeVar.setVisibility(0);
                this.M0.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.J0.setVisibility(8);
                this.P0.setVisibility(0);
                this.d0[0].setVisibility(0);
                this.P.setVisibility(0);
                this.Q0.setVisibility(0);
                this.L0.setVisibility(0);
                this.K0.setLayoutParams(nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                if (this.c0 != null) {
                    p3d p3dVar2 = this.N;
                    if (p3dVar2 != null && !TextUtils.isEmpty(p3dVar2.hint)) {
                        this.c0[0].setHint(this.N.hint);
                        return;
                    } else {
                        this.c0[0].setHint(ki6.M0(2131748365, null));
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
        s98 s98Var;
        r7 r7Var;
        if (i == yv7.W1) {
            String str = (String) objArr[0];
            HashMap hashMap = this.s1;
            r6a r6aVar = (r6a) hashMap.get(str);
            if (r6aVar != null) {
                r6aVar.d = (y3c) objArr[1];
                hashMap.remove(str);
                if (hashMap.isEmpty() && (r7Var = this.P) != null) {
                    r7Var.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                HashMap hashMap2 = this.r1;
                if (hashMap2 != null && (s98Var = (s98) hashMap2.get(r6aVar)) != null) {
                    s98Var.a(true);
                }
                HashMap hashMap3 = this.C1;
                if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                    hashMap3.remove("error_document_all");
                    b1(false);
                }
                byte b = r6aVar.i;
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
        } else if (i != yv7.X1 && i == yv7.r0) {
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.c0[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    ?? tLObject = new TLObject();
                    this.N = tLObject;
                    tLObject.current_algo = (vhc) objArr[1];
                    tLObject.new_secure_algo = (umc) objArr[2];
                    tLObject.secure_random = (byte[]) objArr[3];
                    tLObject.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    p3d p3dVar = this.N;
                    p3dVar.hint = (String) objArr[5];
                    p3dVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    p3dVar.srp_B = bArr;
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
        v22 v22Var = this.V0;
        if (v22Var != null && this.visibleDialog == v22Var) {
            v22Var.s1.r0(false);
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
        alertDialog$Builder.j(ki6.M0(2131747396, null), new ln6(this, zArr, (byte) 17));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = this.z0;
        rnc rncVar = rnc.secureValueTypePersonalDetails;
        rnc rncVar2 = rnc.secureValueTypeAddress;
        cnc cncVar = this.I;
        if (z && this.J == null && cncVar.type == rncVar2) {
            zeVar.X = ki6.M0(2131747158, null);
        } else if (z && this.J == null && cncVar.type == rncVar) {
            zeVar.X = ki6.M0(2131747151, null);
        } else {
            zeVar.X = ki6.M0(2131747155, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            ni2 ni2Var = new ni2(getParentActivity(), 1);
            wu9 L0 = aje.L0(false);
            yje M3 = cke.M(aje.c6);
            ni2Var.setBackground(L0);
            cke.j(ni2Var, L0, null, M3, null);
            rnc rncVar3 = cncVar.type;
            if (rncVar3 == rncVar2) {
                ni2Var.e(ki6.M0(2131747156, null), "", true, false, false);
            } else if (rncVar3 == rncVar) {
                ni2Var.e(ki6.M0(2131747154, null), "", true, false, false);
            }
            if (ki6.a0) {
                M = nm.M(16.0f);
            } else {
                M = nm.M(8.0f);
            }
            if (ki6.a0) {
                M2 = nm.M(8.0f);
            } else {
                M2 = nm.M(16.0f);
            }
            ni2Var.setPadding(M, 0, M2, 0);
            frameLayout.addView(ni2Var, nqh.e(-1, 48, 51));
            ni2Var.setOnClickListener(new kf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(zeVar);
    }

    public final void e2(int i) {
        rnc rncVar;
        boolean z = true;
        int i2 = 0;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                rhe rheVar = this.V;
                if (size >= 1) {
                    rheVar.b(ki6.M0(2131747018, null), false);
                } else {
                    rheVar.b(ki6.M0(2131747017, null), false);
                }
            }
        } else if (i == 1) {
            ege egeVar = this.a0;
            if (egeVar != null) {
                if (this.n1 != null) {
                    i2 = 8;
                }
                egeVar.setVisibility(i2);
            }
        } else if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                rhe rheVar2 = this.b0;
                if (size2 >= 1) {
                    rheVar2.b(ki6.M0(2131747018, null), false);
                } else {
                    rheVar2.b(ki6.M0(2131747017, null), false);
                }
            }
        } else {
            rnc rncVar2 = rnc.secureValueTypeDriverLicense;
            rnc rncVar3 = rnc.secureValueTypeIdentityCard;
            if (i == 2) {
                ege egeVar2 = this.Y;
                if (egeVar2 != null) {
                    cnc cncVar = this.J;
                    if (cncVar == null || (!cncVar.selfie_required && (rncVar = cncVar.type) != rncVar3 && rncVar != rncVar2)) {
                        z = false;
                    }
                    rnc rncVar4 = cncVar.type;
                    if (rncVar4 != rnc.secureValueTypePassport && rncVar4 != rnc.secureValueTypeInternalPassport) {
                        egeVar2.a(ki6.M0(2131747133, null), ki6.M0(2131747132, null), z);
                    } else {
                        egeVar2.a(ki6.M0(2131747075, null), ki6.M0(2131747074, null), z);
                    }
                    ege egeVar3 = this.Y;
                    if (this.p1 != null) {
                        i2 = 8;
                    }
                    egeVar3.setVisibility(i2);
                }
            } else if (i == 3 && this.Z != null) {
                rnc rncVar5 = this.J.type;
                if (rncVar5 != rncVar3 && rncVar5 != rncVar2) {
                    this.j0.setVisibility(8);
                    this.Z.setVisibility(8);
                    return;
                }
                this.j0.setVisibility(0);
                ege egeVar4 = this.Z;
                if (this.q1 != null) {
                    i2 = 8;
                }
                egeVar4.setVisibility(i2);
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
            tg4.g(e, true);
        }
        jge jgeVar = new jge(context);
        this.t0 = jgeVar;
        int i5 = aje.V6;
        cke.Z(jgeVar, context, 2131231240, i5);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, nqh.o(-1, -2));
        b1(true);
        cnc cncVar = this.J;
        cnc cncVar2 = this.I;
        wie wieVar = null;
        if (cncVar != null) {
            zl5 zl5Var = new zl5(context);
            this.n0 = zl5Var;
            if (this.z0) {
                zl5Var.setText(ki6.M0(2131747141, null));
            } else {
                zl5Var.setText(ki6.M0(2131747040, null));
            }
            zl5 zl5Var2 = this.n0;
            i = aje.X5;
            cke.h(i, null, zl5Var2);
            this.g0.addView(this.n0, nqh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, nqh.o(-1, -2));
            ege egeVar = new ege(context);
            this.Y = egeVar;
            wu9 L0 = aje.L0(true);
            yje M = cke.M(i);
            int i6 = aje.c6;
            yje M2 = cke.M(i6);
            egeVar.setBackground(L0);
            cke.j(egeVar, L0, M, M2, null);
            this.g0.addView(this.Y, nqh.o(-1, -2));
            this.Y.setOnClickListener(new l88(this, (byte) 1));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, nqh.o(-1, -2));
            boolean z = this.J.selfie_required;
            ege egeVar2 = new ege(context);
            this.Z = egeVar2;
            wu9 L02 = aje.L0(true);
            yje M3 = cke.M(i);
            yje M4 = cke.M(i6);
            egeVar2.setBackground(L02);
            cke.j(egeVar2, L02, M3, M4, null);
            this.Z.a(ki6.M0(2131747037, null), ki6.M0(2131747036, null), z);
            this.g0.addView(this.Z, nqh.o(-1, -2));
            this.Z.setOnClickListener(new l88(this, (byte) 3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, nqh.o(-1, -2));
                ege egeVar3 = new ege(context);
                this.a0 = egeVar3;
                wu9 L03 = aje.L0(true);
                yje M5 = cke.M(i);
                yje M6 = cke.M(i6);
                egeVar3.setBackground(L03);
                cke.j(egeVar3, L03, M5, M6, null);
                this.a0.a(ki6.M0(2131747028, null), ki6.M0(2131747027, null), cncVar2.translation_required);
                this.g0.addView(this.a0, nqh.o(-1, -2));
                this.a0.setOnClickListener(new l88(this, (byte) 4));
            }
            jge jgeVar2 = new jge(context);
            this.r0 = jgeVar2;
            cke.Z(jgeVar2, context, 2131231238, i5);
            this.r0.setText(ki6.M0(2131747054, null));
            this.g0.addView(this.r0, nqh.o(-1, -2));
            if (this.J.translation_required) {
                zl5 zl5Var3 = new zl5(context);
                this.n0 = zl5Var3;
                zl5Var3.setText(ki6.M0(2131747020, null));
                cke.h(i, null, this.n0);
                this.g0.addView(this.n0, nqh.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, nqh.o(-1, -2));
                rhe rheVar = new rhe(context);
                this.b0 = rheVar;
                wu9 L04 = aje.L0(true);
                yje M7 = cke.M(i);
                yje M8 = cke.M(i6);
                rheVar.setBackground(L04);
                cke.j(rheVar, L04, M7, M8, null);
                this.g0.addView(this.b0, nqh.o(-1, -2));
                this.b0.setOnClickListener(new l88(this, (byte) 5));
                jge jgeVar3 = new jge(context);
                this.s0 = jgeVar3;
                cke.Z(jgeVar3, context, 2131231238, i5);
                if (this.c != 0) {
                    String M0 = ki6.M0(2131747168, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    rnc rncVar = this.J.type;
                    if (rncVar == rnc.secureValueTypePassport) {
                        String M02 = ki6.M0(2131747178, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (rncVar == rnc.secureValueTypeInternalPassport) {
                        String M03 = ki6.M0(2131747181, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (rncVar == rnc.secureValueTypeIdentityCard) {
                        String M04 = ki6.M0(2131747183, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (rncVar == rnc.secureValueTypeDriverLicense) {
                        String M05 = ki6.M0(2131747184, null);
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
                        spannableStringBuilder.setSpan(new at4(aje.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, nqh.o(-1, -2));
            }
        } else {
            rhe rheVar2 = new rhe(context);
            this.v0 = rheVar2;
            wu9 L05 = aje.L0(true);
            int i7 = aje.X5;
            yje M9 = cke.M(i7);
            yje M10 = cke.M(aje.c6);
            rheVar2.setBackground(L05);
            cke.j(rheVar2, L05, M9, M10, null);
            this.v0.b(ki6.M0(2131747035, null), false);
            this.g0.addView(this.v0, nqh.o(-1, -2));
            this.v0.setOnClickListener(new l88(this, (byte) 6));
            jge jgeVar4 = new jge(context);
            this.r0 = jgeVar4;
            cke.Z(jgeVar4, context, 2131231238, i5);
            this.r0.setText(ki6.M0(2131747034, null));
            this.g0.addView(this.r0, nqh.o(-1, -2));
            i = i7;
        }
        zl5 zl5Var4 = new zl5(context);
        this.n0 = zl5Var4;
        if (this.z0) {
            zl5Var4.setText(ki6.M0(2131747143, null));
        } else {
            zl5Var4.setText(ki6.M0(2131747057, null));
        }
        cke.h(i, null, this.n0);
        this.g0.addView(this.n0, nqh.o(-1, -2));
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
                v88 v88Var = new v88(context, editTextBoldCursor, (byte) 1);
                v88Var.setWillNotDraw(false);
                this.g0.addView(v88Var, nqh.o(-1, 64));
                int i10 = aje.X5;
                cke.h(i10, wieVar, v88Var);
                if (i9 == i2 - 1) {
                    View view = new View(context);
                    this.W = view;
                    cke.h(i10, wieVar, view);
                    this.g0.addView(this.W, nqh.o(-1, 6));
                }
                if (this.z0 && this.J != null && i9 < i8) {
                    v88Var.setVisibility(8);
                    View view2 = this.W;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                this.c0[i9].setTag(Integer.valueOf(i9));
                this.c0[i9].setSupportRtlHint(true);
                this.c0[i9].setTextSize(1, 16.0f);
                cke.A(this.c0[i9], aje.B6, null);
                EditTextBoldCursor editTextBoldCursor2 = this.c0[i9];
                int i11 = aje.A6;
                cke.X(editTextBoldCursor2, i11, null);
                cke.z(this.c0[i9], aje.F6, null);
                this.c0[i9].setTransformHintToHeader(true);
                this.c0[i9].setBackgroundDrawable(null);
                cke.v(this.c0[i9], i11, null);
                this.c0[i9].setCursorSize(nm.M(20.0f));
                this.c0[i9].setCursorWidth(1.5f);
                cke.F(this.c0[i9], aje.e6, aje.f6, aje.j7, null);
                if (i9 != 5 && i9 != 6) {
                    if (i9 != 3 && i9 != 8) {
                        EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                        if (i9 == 4) {
                            editTextBoldCursorArr[i9].setOnTouchListener(new n88(this, (byte) 1));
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
                    this.c0[i9].setOnTouchListener(new n88(this, (byte) 0));
                    this.c0[i9].setInputType(0);
                }
                HashMap hashMap3 = this.x1;
                switch (i9) {
                    case 0:
                        boolean z2 = cncVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                        if (z2) {
                            editTextBoldCursorArr2[i9].setHintText(ki6.M0(2131747066, null));
                        } else {
                            editTextBoldCursorArr2[i9].setHintText(ki6.M0(2131747069, null));
                        }
                        str2 = "first_name";
                        break;
                    case 1:
                        boolean z3 = cncVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                        if (z3) {
                            editTextBoldCursorArr3[i9].setHintText(ki6.M0(2131747070, null));
                        } else {
                            editTextBoldCursorArr3[i9].setHintText(ki6.M0(2131747072, null));
                        }
                        str2 = "middle_name";
                        break;
                    case 2:
                        boolean z4 = cncVar2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                        if (z4) {
                            editTextBoldCursorArr4[i9].setHintText(ki6.M0(2131747021, null));
                        } else {
                            editTextBoldCursorArr4[i9].setHintText(ki6.M0(2131747023, null));
                        }
                        str2 = "last_name";
                        break;
                    case 3:
                        this.c0[i9].setHintText(ki6.M0(2131747162, null));
                        str2 = "birth_date";
                        break;
                    case 4:
                        this.c0[i9].setHintText(ki6.M0(2131747131, null));
                        str2 = "gender";
                        break;
                    case 5:
                        this.c0[i9].setHintText(ki6.M0(2131747161, null));
                        str2 = "country_code";
                        break;
                    case 6:
                        this.c0[i9].setHintText(ki6.M0(2131747039, null));
                        str2 = "residence_country_code";
                        break;
                    case 7:
                        this.c0[i9].setHintText(ki6.M0(2131747142, null));
                        str3 = "document_no";
                        String str7 = str3;
                        hashMap2 = hashMap3;
                        str2 = str7;
                        break;
                    case 8:
                        this.c0[i9].setHintText(ki6.M0(2131747135, null));
                        str3 = "expiry_date";
                        String str72 = str3;
                        hashMap2 = hashMap3;
                        str2 = str72;
                        break;
                    default:
                        i9++;
                        i8 = 7;
                        wieVar = null;
                }
                U1(hashMap2, this.c0[i9], str2);
                EditTextBoldCursor editTextBoldCursor3 = this.c0[i9];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                if (i9 != 0 && i9 != 2 && i9 != 1) {
                    this.c0[i9].addTextChangedListener(new y88(this, editTextBoldCursor, str2, hashMap2));
                } else {
                    this.c0[i9].addTextChangedListener(new x88(this, editTextBoldCursor, str2, (byte) 1));
                }
                this.c0[i9].setPadding(0, 0, 0, 0);
                EditTextBoldCursor editTextBoldCursor4 = this.c0[i9];
                if (ki6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                editTextBoldCursor4.setGravity(i4 | 16);
                v88Var.addView(this.c0[i9], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                this.c0[i9].setOnEditorActionListener(new o88(this, (byte) 1));
                i9++;
                i8 = 7;
                wieVar = null;
            } else {
                yka ykaVar = new yka(context, (g59) null);
                this.q0 = ykaVar;
                this.g0.addView(ykaVar, nqh.o(-1, -2));
                zl5 zl5Var5 = new zl5(context);
                this.n0 = zl5Var5;
                cke.h(aje.X5, null, zl5Var5);
                this.g0.addView(this.n0, nqh.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
                    this.e0[i12] = editTextBoldCursor5;
                    v88 v88Var2 = new v88(context, editTextBoldCursor5, (byte) 2);
                    v88Var2.setWillNotDraw(false);
                    this.g0.addView(v88Var2, nqh.o(-1, 64));
                    int i14 = aje.X5;
                    cke.h(i14, null, v88Var2);
                    if (i12 == 2) {
                        View view3 = new View(context);
                        this.X = view3;
                        cke.h(i14, null, view3);
                        this.g0.addView(this.X, nqh.o(-1, 6));
                    }
                    this.e0[i12].setTag(Integer.valueOf(i12));
                    this.e0[i12].setSupportRtlHint(true);
                    this.e0[i12].setTextSize(1, 16.0f);
                    cke.A(this.e0[i12], aje.B6, null);
                    EditTextBoldCursor editTextBoldCursor6 = this.e0[i12];
                    int i15 = aje.A6;
                    cke.X(editTextBoldCursor6, i15, null);
                    cke.z(this.e0[i12], aje.F6, null);
                    this.e0[i12].setTransformHintToHeader(true);
                    this.e0[i12].setBackgroundDrawable(null);
                    cke.v(this.e0[i12], i15, null);
                    this.e0[i12].setCursorSize(nm.M(20.0f));
                    this.e0[i12].setCursorWidth(1.5f);
                    cke.F(this.e0[i12], aje.e6, aje.f6, aje.j7, null);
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
                        this.e0[i12].addTextChangedListener(new x88(this, editTextBoldCursor5, str, (byte) 2));
                    }
                    this.e0[i12].setPadding(0, 0, 0, 0);
                    EditTextBoldCursor editTextBoldCursor8 = this.e0[i12];
                    if (ki6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    editTextBoldCursor8.setGravity(i3 | 16);
                    v88Var2.addView(this.e0[i12], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i12].setOnEditorActionListener(new o88(this, (byte) 2));
                    i12++;
                }
                jge jgeVar5 = new jge(context);
                this.u0 = jgeVar5;
                this.g0.addView(jgeVar5, nqh.o(-1, -2));
                int i16 = (this.c > 0L ? 1 : (this.c == 0L ? 0 : -1));
                fnc fncVar = this.M;
                if (((i16 != 0 || this.J == null) && this.L != null && !this.z0) || fncVar != null) {
                    if (fncVar != null) {
                        S0(fncVar.files);
                        qmc qmcVar = fncVar.front_side;
                        if (qmcVar instanceof rmc) {
                            R0((rmc) qmcVar, 2);
                        }
                        qmc qmcVar2 = fncVar.reverse_side;
                        if (qmcVar2 instanceof rmc) {
                            R0((rmc) qmcVar2, 3);
                        }
                        qmc qmcVar3 = fncVar.selfie;
                        if (qmcVar3 instanceof rmc) {
                            R0((rmc) qmcVar3, 1);
                        }
                        U0(fncVar.translation);
                    }
                    rhe rheVar3 = new rhe(context);
                    cke.X(rheVar3.getTextView(), aje.j7, null);
                    wu9 L06 = aje.L0(true);
                    yje M11 = cke.M(aje.X5);
                    yje M12 = cke.M(aje.c6);
                    rheVar3.setBackground(L06);
                    cke.j(rheVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        rheVar3.b(ki6.M0(2131747152, null), false);
                    } else {
                        rheVar3.b(ki6.M0(2131747157, null), false);
                    }
                    this.g0.addView(rheVar3, nqh.o(-1, -2));
                    rheVar3.setOnClickListener(new l88(this, (byte) 2));
                    jge jgeVar6 = this.u0;
                    int i17 = aje.V6;
                    cke.Z(jgeVar6, context, 2131231238, i17);
                    yka ykaVar2 = new yka(context, (g59) null);
                    this.p0 = ykaVar2;
                    cke.Z(ykaVar2, context, 2131231239, i17);
                    this.g0.addView(this.p0, nqh.o(-1, -2));
                } else {
                    cke.Z(this.u0, context, 2131231239, aje.V6);
                }
                b2();
                Z0(false);
                return;
            }
        }
    }

    public final void g1(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u98.g1(android.content.Context):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new eke((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X6));
            i2++;
        }
        for (Map.Entry entry : this.r1.entrySet()) {
            arrayList.add(new eke((s98) entry.getValue(), 268435456, new Class[]{s98.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        }
        int i3 = aje.X5;
        arrayList.add(new eke(this.g0, 268435456, new Class[]{ege.class}, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.g0, 268435456, new Class[]{rhe.class}, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.g0, 268435456, new Class[]{t98.class}, (Paint) null, (Drawable[]) null, (dke) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eke((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                arrayList.add(new eke(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                arrayList.add(new eke(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
                arrayList.add(new eke(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
                arrayList.add(new eke(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
                i4++;
            }
        } else {
            arrayList.add(new eke((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
            arrayList.add(new eke((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
            arrayList.add(new eke((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
            arrayList.add(new eke((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
            arrayList.add(new eke((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new eke((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                arrayList.add(new eke(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                arrayList.add(new eke(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
                arrayList.add(new eke(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
                arrayList.add(new eke(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
                i++;
            }
        }
        arrayList.add(new eke(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.ai));
        arrayList.add(new eke(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(ki6.M0(2131747053, null));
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
            tg4.g(e, true);
        }
        Collections.sort(this.Y0, new ua((byte) 9));
        String str3 = b6f.h(this.currentAccount).f().phone;
        rhe rheVar = new rhe(context);
        cke.X(rheVar.getTextView(), aje.k6, null);
        wu9 L0 = aje.L0(true);
        int i = aje.X5;
        yje M = cke.M(i);
        yje M2 = cke.M(aje.c6);
        rheVar.setBackground(L0);
        cke.j(rheVar, L0, M, M2, null);
        rheVar.b(ki6.a0("PassportPhoneUseSame", null, 2131747049, sf8.g().f("+" + str3)), false);
        this.g0.addView(rheVar, nqh.o(-1, -2));
        rheVar.setOnClickListener(new l88(this, (byte) 16));
        jge jgeVar = new jge(context);
        this.r0 = jgeVar;
        cke.Z(jgeVar, context, 2131231239, aje.V6);
        this.r0.setText(ki6.M0(2131747047, null));
        this.g0.addView(this.r0, nqh.o(-1, -2));
        zl5 zl5Var = new zl5(context);
        this.n0 = zl5Var;
        zl5Var.setText(ki6.M0(2131747050, null));
        cke.h(i, null, this.n0);
        this.g0.addView(this.n0, nqh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new tm5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = g59.j(context, 0);
                this.g0.addView(frameLayout, nqh.o(-1, 50));
                cke.h(aje.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, nqh.o(-1, 50));
                cke.h(aje.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            cke.D(this.c0[i2], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = aje.A6;
            cke.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            cke.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(nm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new n88(this, (byte) 3));
                this.c0[i2].setText(ki6.M0(2131752057, null));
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
                cke.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, nqh.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(nm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], nqh.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new h98(this, (byte) 1));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(ki6.M0(2131746937, null));
                    frameLayout.addView(this.c0[i2], nqh.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new tl2(this, (byte) 3));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, nm.M(6.0f));
                    EditTextBoldCursor editTextBoldCursor3 = this.c0[i2];
                    if (!ki6.a0) {
                        i4 = 3;
                    }
                    editTextBoldCursor3.setGravity(i4);
                    frameLayout.addView(this.c0[i2], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new o88(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new x6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                cke.h(aje.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            jge jgeVar2 = new jge(context);
            this.r0 = jgeVar2;
            cke.Z(jgeVar2, context, 2131231239, aje.V6);
            this.r0.setText(ki6.M0(2131747051, null));
            this.g0.addView(this.r0, nqh.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        jge jgeVar22 = new jge(context);
        this.r0 = jgeVar22;
        cke.Z(jgeVar22, context, 2131231239, aje.V6);
        this.r0.setText(ki6.M0(2131747051, null));
        this.g0.addView(this.r0, nqh.o(-1, -2));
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

    public final void k1(final cnc cncVar, final cnc cncVar2, final ArrayList arrayList, final boolean z, final m88 m88Var, final p88 p88Var, final boolean z2) {
        if (cncVar == null) {
            return;
        }
        gkd gkdVar = new gkd();
        if (z2 && cncVar2 != null) {
            gkdVar.types.add(cncVar2.type);
        } else {
            if (z) {
                gkdVar.types.add(cncVar.type);
            }
            if (cncVar2 != null) {
                gkdVar.types.add(cncVar2.type);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gkdVar, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new ve7(u98.this, tL_error, p88Var, z2, cncVar2, cncVar, z, arrayList, m88Var));
            }
        });
    }

    public final un2 l1(byte[] bArr) {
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
        un2 un2Var = new un2((byte) 11, false);
        un2Var.d = bArr3;
        un2Var.b = bArr11;
        un2Var.e = o;
        un2Var.c = r1;
        un2Var.f = new s6a(bArr4, bArr5);
        return un2Var;
    }

    public final void m1(Bundle bundle, e6d e6dVar, boolean z) {
        bundle.putString("phoneHash", e6dVar.phone_code_hash);
        m5d m5dVar = e6dVar.next_type;
        if (m5dVar == m5d.codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (m5dVar == m5d.codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (m5dVar == m5d.codeTypeSms) {
            bundle.putInt("nextType", 2);
        }
        int i = e6dVar.timeout;
        if (i == 0) {
            i = 60;
            e6dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        s5d s5dVar = e6dVar.type;
        if (s5dVar instanceof u5d) {
            bundle.putInt("type", 4);
            bundle.putInt("length", e6dVar.type.length);
            V1(bundle, 2, z);
        } else if (s5dVar instanceof x5d) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", e6dVar.type.pattern);
            V1(bundle, 1, z);
        } else if (s5dVar instanceof b6d) {
            bundle.putInt("type", 2);
            bundle.putInt("length", e6dVar.type.length);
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
            sb.append(((r6a) arrayList.get(i3)).b.id);
        }
        r6a r6aVar = this.p1;
        if (r6aVar != null) {
            sb.append(r6aVar.b.id);
        }
        r6a r6aVar2 = this.q1;
        if (r6aVar2 != null) {
            sb.append(r6aVar2.b.id);
        }
        r6a r6aVar3 = this.n1;
        if (r6aVar3 != null) {
            sb.append(r6aVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((r6a) arrayList2.get(i4)).b.id);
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
                        Toast.makeText(getParentActivity(), ki6.M0(2131743282, null), 0).show();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            d1();
            v22 v22Var = this.V0;
            if (v22Var != null) {
                v22Var.s1.F0(i, intent, this.U0);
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
                fva[] fvaVarArr = this.N1;
                fvaVarArr[b].c(true);
                for (fva fvaVar : fvaVarArr) {
                    if (fvaVar != null) {
                        fvaVar.f();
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
        yv7.f(this.currentAccount).b(this, yv7.W1);
        yv7.f(this.currentAccount).b(this, yv7.X1);
        yv7.f(this.currentAccount).b(this, yv7.r0);
        yv7.f(this.currentAccount).b(this, yv7.t0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.W1);
        yv7.f(this.currentAccount).n(this, yv7.X1);
        yv7.f(this.currentAccount).n(this, yv7.r0);
        yv7.f(this.currentAccount).n(this, yv7.t0);
        int i = 0;
        V0(false);
        v22 v22Var = this.V0;
        if (v22Var != null) {
            v22Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                fva[] fvaVarArr = this.N1;
                if (i >= fvaVarArr.length) {
                    break;
                }
                fva fvaVar = fvaVarArr[i];
                if (fvaVar != null) {
                    fvaVar.f();
                }
                i++;
            }
            ze zeVar = this.O1;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        v22 v22Var = this.V0;
        if (v22Var != null) {
            v22Var.F0();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        v22 v22Var;
        rhe rheVar;
        int i2 = this.b;
        if ((i2 == 1 || i2 == 2) && (v22Var = this.V0) != null) {
            if (i == 17) {
                v22Var.s1.l0(false);
            } else if (i == 21) {
                if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131689472, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131746877, null);
                    alertDialog$Builder.g(ki6.M0(2131746865, null), new p88(this, (byte) 0));
                    alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    alertDialog$Builder.o();
                }
            } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                Q1(0);
            } else if (i == 22 && iArr != null && iArr.length > 0 && iArr[0] == 0 && (rheVar = this.v0) != null) {
                rheVar.callOnClick();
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
        v22 v22Var = this.V0;
        if (v22Var != null) {
            v22Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
            this.c0[0].requestFocus();
            nm.J3(this.c0[0]);
            nm.i3(new m88(this, (byte) 0), 200L);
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
                nm.z3(scrollView, aje.v0(null, aje.m8, false));
            }
            int i = this.b;
            if (i != 2 && i != 1) {
                z = false;
            } else {
                z = true;
            }
            int v0 = aje.v0(null, aje.e6, false);
            int v02 = aje.v0(null, aje.f6, false);
            int v03 = aje.v0(null, aje.j7, false);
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
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            nm.h3(new m88(this, (byte) 1));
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

    public final fnc t1(cnc cncVar, boolean z) {
        String[] strArr;
        if (cncVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                fnc fncVar = this.H.values.get(i);
                if (cncVar.type == fncVar.type) {
                    if (z) {
                        if (!cncVar.selfie_required || (fncVar.selfie instanceof rmc)) {
                            if (!cncVar.translation_required || !fncVar.translation.isEmpty()) {
                                if (!v1(cncVar.type) || !fncVar.files.isEmpty()) {
                                    if (!w1(cncVar.type) || (fncVar.front_side instanceof rmc)) {
                                        rnc rncVar = cncVar.type;
                                        if ((rncVar != rnc.secureValueTypeDriverLicense && rncVar != rnc.secureValueTypeIdentityCard) || (fncVar.reverse_side instanceof rmc)) {
                                            if (rncVar != rnc.secureValueTypePersonalDetails) {
                                                if (rncVar == rnc.secureValueTypeAddress) {
                                                    strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                                                }
                                            } else {
                                                strArr = cncVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                                            }
                                            try {
                                                pmc pmcVar = fncVar.data;
                                                JSONObject jSONObject = new JSONObject(i1(pmcVar.data, j1(pmcVar.secret, pmcVar.data_hash), fncVar.data.data_hash));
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
                    return fncVar;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean u1(rnc rncVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == rncVar) {
                return false;
            }
        }
        return true;
    }

    public final void x1(r6a r6aVar, int i, s98 s98Var, String str) {
        String str2 = r6aVar.c;
        this.r1.remove(r6aVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(s98Var);
        } else if (i == 4) {
            this.o1.remove(r6aVar);
            this.l0.removeView(s98Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(s98Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(s98Var);
        } else {
            this.m1.remove(r6aVar);
            this.h0.removeView(s98Var);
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
                og4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final void y1() {
        gkd gkdVar = new gkd();
        for (int i = 0; i < this.H.values.size(); i++) {
            gkdVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gkdVar, new q88(this, (byte) 2));
    }

    public final void z1() {
        e21.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(b6f.h(this.currentAccount).d()));
    }

    public u98(int i, x2d x2dVar, p3d p3dVar, cnc cncVar, fnc fncVar, cnc cncVar2, fnc fncVar2, HashMap hashMap, HashMap hashMap2) {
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
        this.H1 = new z88(this);
        this.b = i;
        this.H = x2dVar;
        this.I = cncVar;
        if (cncVar != null) {
            this.y0 = cncVar.native_names;
        }
        this.L = fncVar;
        this.J = cncVar2;
        this.M = fncVar2;
        this.N = p3dVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new fva[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        if (i == 5) {
            if (b6f.h(this.currentAccount).n0 != null && b6f.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = b6f.h(this.currentAccount).n0;
                this.T0 = b6f.h(this.currentAccount).o0;
            }
            p3d p3dVar2 = this.N;
            if (p3dVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.n0(p3dVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (fna.e0 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.hash = fna.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ag1((byte) 5));
            }
        }
    }
}
