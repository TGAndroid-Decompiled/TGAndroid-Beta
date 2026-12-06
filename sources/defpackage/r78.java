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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
public final class r78 extends e implements ut7 {
    public xja A0;
    public String A1;
    public LinearLayout B0;
    public String B1;
    public ImageView C0;
    public z68 C1;
    public TextView D0;
    public boolean D1;
    public TL_account.authorizationForm E;
    public TextView E0;
    public final v68 E1;
    public final TLRPC.TL_secureRequiredType F;
    public TextView F0;
    public String F1;
    public TLRPC.TL_secureRequiredType G;
    public j54 G0;
    public k58 G1;
    public ArrayList H;
    public atb H0;
    public et4 H1;
    public final TLRPC.TL_secureValue I;
    public atb I0;
    public z68 I1;
    public final TLRPC.TL_secureValue J;
    public ImageView J0;
    public byte J1;
    public TL_account.Password K;
    public TextView K0;
    public final qua[] K1;
    public TLRPC.TL_auth_sentCode L;
    public TextView L0;
    public wd L1;
    public t7 M;
    public FrameLayout M0;
    public Dialog M1;
    public AnimatorSet N;
    public TextView N0;
    public final ArrayList N1;
    public yy2 O;
    public byte O0;
    public int O1;
    public TextView P;
    public final byte[] P0;
    public int P1;
    public yy2 Q;
    public final byte[] Q0;
    public int Q1;
    public FrameLayout R;
    public String R0;
    public iub S;
    public b32 S0;
    public View T;
    public byte T0;
    public View U;
    public int U0;
    public vsb V;
    public final ArrayList V0;
    public vsb W;
    public final HashMap W0;
    public vsb X;
    public final HashMap X0;
    public iub Y;
    public final HashMap Y0;
    public EditTextBoldCursor[] Z;
    public HashMap Z0;
    public String a;
    public ViewGroup[] a0;
    public boolean a1;
    public final int b;
    public EditTextBoldCursor[] b0;
    public boolean b1;
    public long c;
    public ScrollView c0;
    public long c1;
    public final String d;
    public LinearLayout d0;
    public byte[] d1;
    public final String e;
    public LinearLayout e0;
    public String e1;
    public boolean f;
    public LinearLayout f0;
    public byte[] f1;
    public LinearLayout g0;
    public boolean g1;
    public final String h;
    public LinearLayout h0;
    public boolean h1;
    public LinearLayout i0;
    public r78 i1;
    public LinearLayout j0;
    public final ArrayList j1;
    public vj5 k0;
    public r5a k1;
    public final ArrayList l0;
    public final ArrayList l1;
    public xja m0;
    public r5a m1;
    public final String n;
    public xja n0;
    public r5a n1;
    public atb o0;
    public final HashMap o1;
    public atb p0;
    public final HashMap p1;
    public atb q0;
    public final HashMap q1;
    public final String r;
    public atb r0;
    public final HashMap r1;
    public String s;
    public iub s0;
    public final HashMap s1;
    public int t0;
    public final HashMap t1;
    public final boolean[] u0;
    public final HashMap u1;
    public boolean v0;
    public final HashMap v1;
    public String w;
    public boolean w0;
    public final HashMap w1;
    public String x;
    public TextView x0;
    public HashMap x1;
    public final int[] y;
    public iub y0;
    public HashMap y1;
    public iub z0;
    public final HashMap z1;

    public r78(int i, long j, String str, String str2, String str3, String str4, String str5, TL_account.authorizationForm authorizationform, TL_account.Password password) {
        this(i, authorizationform, password, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, (HashMap) null, (HashMap) null);
        int i2;
        String i1;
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
        if (i == 0 && !authorizationform.errors.isEmpty()) {
            try {
                Collections.sort(authorizationform.errors, new Object());
                int size = authorizationform.errors.size();
                int i3 = 0;
                while (i3 < size) {
                    TLRPC.SecureValueError secureValueError = authorizationform.errors.get(i3);
                    byte[] bArr = null;
                    if (secureValueError instanceof TLRPC.TL_secureValueErrorFrontSide) {
                        TLRPC.TL_secureValueErrorFrontSide tL_secureValueErrorFrontSide = (TLRPC.TL_secureValueErrorFrontSide) secureValueError;
                        i1 = i1(tL_secureValueErrorFrontSide.type);
                        str6 = tL_secureValueErrorFrontSide.text;
                        bArr = tL_secureValueErrorFrontSide.file_hash;
                        str7 = null;
                        str8 = "front";
                    } else if (secureValueError instanceof TLRPC.TL_secureValueErrorReverseSide) {
                        TLRPC.TL_secureValueErrorReverseSide tL_secureValueErrorReverseSide = (TLRPC.TL_secureValueErrorReverseSide) secureValueError;
                        i1 = i1(tL_secureValueErrorReverseSide.type);
                        str6 = tL_secureValueErrorReverseSide.text;
                        bArr = tL_secureValueErrorReverseSide.file_hash;
                        str7 = null;
                        str8 = "reverse";
                    } else if (secureValueError instanceof TLRPC.TL_secureValueErrorSelfie) {
                        TLRPC.TL_secureValueErrorSelfie tL_secureValueErrorSelfie = (TLRPC.TL_secureValueErrorSelfie) secureValueError;
                        i1 = i1(tL_secureValueErrorSelfie.type);
                        str6 = tL_secureValueErrorSelfie.text;
                        bArr = tL_secureValueErrorSelfie.file_hash;
                        str7 = null;
                        str8 = "selfie";
                    } else {
                        if (secureValueError instanceof TLRPC.TL_secureValueErrorTranslationFile) {
                            TLRPC.TL_secureValueErrorTranslationFile tL_secureValueErrorTranslationFile = (TLRPC.TL_secureValueErrorTranslationFile) secureValueError;
                            i1 = i1(tL_secureValueErrorTranslationFile.type);
                            str6 = tL_secureValueErrorTranslationFile.text;
                            bArr = tL_secureValueErrorTranslationFile.file_hash;
                            str7 = null;
                        } else if (secureValueError instanceof TLRPC.TL_secureValueErrorTranslationFiles) {
                            TLRPC.TL_secureValueErrorTranslationFiles tL_secureValueErrorTranslationFiles = (TLRPC.TL_secureValueErrorTranslationFiles) secureValueError;
                            i1 = i1(tL_secureValueErrorTranslationFiles.type);
                            str6 = tL_secureValueErrorTranslationFiles.text;
                            str7 = null;
                        } else {
                            if (secureValueError instanceof TLRPC.TL_secureValueErrorFile) {
                                TLRPC.TL_secureValueErrorFile tL_secureValueErrorFile = (TLRPC.TL_secureValueErrorFile) secureValueError;
                                i1 = i1(tL_secureValueErrorFile.type);
                                str6 = tL_secureValueErrorFile.text;
                                bArr = tL_secureValueErrorFile.file_hash;
                                str7 = null;
                            } else if (secureValueError instanceof TLRPC.TL_secureValueErrorFiles) {
                                TLRPC.TL_secureValueErrorFiles tL_secureValueErrorFiles = (TLRPC.TL_secureValueErrorFiles) secureValueError;
                                i1 = i1(tL_secureValueErrorFiles.type);
                                str6 = tL_secureValueErrorFiles.text;
                                str7 = null;
                            } else if (secureValueError instanceof TLRPC.TL_secureValueError) {
                                TLRPC.TL_secureValueError tL_secureValueError = (TLRPC.TL_secureValueError) secureValueError;
                                i1 = i1(tL_secureValueError.type);
                                str6 = tL_secureValueError.text;
                                bArr = tL_secureValueError.hash;
                                str7 = null;
                                str8 = "error_all";
                            } else {
                                if (secureValueError instanceof TLRPC.TL_secureValueErrorData) {
                                    TLRPC.TL_secureValueErrorData tL_secureValueErrorData = (TLRPC.TL_secureValueErrorData) secureValueError;
                                    int i4 = 0;
                                    while (i4 < authorizationform.values.size()) {
                                        TLRPC.TL_secureData tL_secureData = authorizationform.values.get(i4).data;
                                        if (tL_secureData != null && Arrays.equals(tL_secureData.data_hash, tL_secureValueErrorData.data_hash)) {
                                            i1 = i1(tL_secureValueErrorData.type);
                                            str6 = tL_secureValueErrorData.text;
                                            String str10 = tL_secureValueErrorData.field;
                                            bArr = tL_secureValueErrorData.data_hash;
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
                    HashMap hashMap = (HashMap) this.v1.get(i1);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        i2 = size;
                        this.v1.put(i1, hashMap);
                        this.w1.put(i1, str6);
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

    public static boolean S0(byte[] bArr, Long l) {
        if (bArr != null && bArr.length == 32) {
            int i = 0;
            for (byte b : bArr) {
                i += b & 255;
            }
            if (i % 255 == 239 && (l == null || Utilities.g(Utilities.o(bArr.length, bArr)) == l.longValue())) {
                return true;
            }
        }
        return false;
    }

    public static void S1(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    qwb.l(editTextBoldCursor, 30, svb.G6, null);
                    if (z) {
                        qwb.l(editTextBoldCursor, 34, svb.H6, null);
                        qwb.l(editTextBoldCursor, 35, svb.L6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            qwb.F(editTextBoldCursor, svb.k6, svb.l6, svb.p7, null);
                            if (editTextBoldCursor.getPaddingLeft() != paddingLeft || editTextBoldCursor.getPaddingTop() != paddingTop || editTextBoldCursor.getPaddingRight() != paddingRight || editTextBoldCursor.getPaddingBottom() != paddingBottom) {
                                editTextBoldCursor.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static String a1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr != null && bArr2 != null && bArr2.length == 32 && bArr3 != null && bArr3.length == 32) {
            byte[] r = Utilities.r(bArr2, bArr3);
            byte[] bArr4 = new byte[32];
            System.arraycopy(r, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(r, 32, bArr5, 0, 16);
            int length = bArr.length;
            byte[] bArr6 = new byte[length];
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
            if (Arrays.equals(Utilities.o(length, bArr6), bArr3)) {
                int i = bArr6[0] & 255;
                return new String(bArr6, i, length - i);
            }
            return null;
        }
        return null;
    }

    public static String g1(r5a r5aVar) {
        byte[] bArr;
        if (r5aVar != null) {
            TLRPC.TL_secureFile tL_secureFile = r5aVar.b;
            if (tL_secureFile != null && (bArr = tL_secureFile.file_hash) != null) {
                return Base64.encodeToString(bArr, 2);
            }
            byte[] bArr2 = r5aVar.f;
            if (bArr2 != null) {
                return Base64.encodeToString(bArr2, 2);
            }
            return "";
        }
        return "";
    }

    public static int h1(String str) {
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

    public static String i1(TLRPC.SecureValueType secureValueType) {
        if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
            return "personal_details";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
            return "passport";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
            return "internal_passport";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
            return "driver_license";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
            return "identity_card";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
            return "utility_bill";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
            return "address";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
            return "bank_statement";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
            return "rental_agreement";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
            return "temporary_registration";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
            return "passport_registration";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            return "email";
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            return "phone";
        }
        return "";
    }

    public static byte[] j1() {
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

    public static String k1(TLRPC.SecureValueType secureValueType) {
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
            return fg6.M0(2131754671, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
            return fg6.M0(2131754676, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
            return fg6.M0(2131754673, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
            return fg6.M0(2131754666, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
            return fg6.M0(2131754677, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
            return fg6.M0(2131754668, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
            return fg6.M0(2131754672, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
            return fg6.M0(2131754670, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
            return fg6.M0(2131754667, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            return fg6.M0(2131754669, null);
        }
        if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            return fg6.M0(2131754675, null);
        }
        return "";
    }

    public static int m0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static boolean n1(TLRPC.SecureValueType secureValueType) {
        if (!(secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) && !(secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) && !(secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) && !(secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) && !(secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement)) {
            return false;
        }
        return true;
    }

    public static int o0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static boolean o1(TLRPC.SecureValueType secureValueType) {
        if (!(secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) && !(secureValueType instanceof TLRPC.TL_secureValueTypePassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
            return false;
        }
        return true;
    }

    public static void p0(r78 r78Var, int i) {
        r78Var.currentAccount = i;
    }

    public static int q0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static fp5 r0(r78 r78Var) {
        return r78Var.parentLayout;
    }

    public static fp5 s0(r78 r78Var) {
        return r78Var.parentLayout;
    }

    public static int t0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static int u0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static int v0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static int x0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static int y0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public static int z0(r78 r78Var) {
        return r78Var.currentAccount;
    }

    public final void A1() {
        wd wdVar = this.L1;
        if (wdVar == null) {
            return;
        }
        try {
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
        this.L1 = null;
    }

    public final void B1() {
        if (getParentActivity() != null && !getParentActivity().isFinishing() && this.L1 == null) {
            wd wdVar = new wd(3, null, getParentActivity());
            this.L1 = wdVar;
            wdVar.j0 = false;
            wdVar.show();
        }
    }

    public final void C1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        ul.B3(view);
        L1(view);
    }

    public final void D1(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        if (z) {
            this.Z[0].setText("");
        }
        ul.B3(this.Z[0]);
    }

    public final void E1(boolean z) {
        String obj;
        if (z) {
            obj = null;
        } else {
            obj = this.Z[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                D1(false);
                return;
            }
            Q1(true, true);
        }
        Utilities.e.b(new jw6(this, z, obj, (byte) 9));
    }

    public final void F1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (m1(TLRPC.TL_secureValueTypePhone.class)) {
            arrayList.add(fg6.M0(2131754669, null));
            arrayList2.add(TLRPC.TL_secureValueTypePhone.class);
        }
        if (m1(TLRPC.TL_secureValueTypeEmail.class)) {
            arrayList.add(fg6.M0(2131754675, null));
            arrayList2.add(TLRPC.TL_secureValueTypeEmail.class);
        }
        if (m1(TLRPC.TL_secureValueTypePersonalDetails.class)) {
            arrayList.add(fg6.M0(2131754674, null));
            arrayList2.add(TLRPC.TL_secureValueTypePersonalDetails.class);
        }
        if (m1(TLRPC.TL_secureValueTypePassport.class)) {
            arrayList.add(fg6.M0(2131754671, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassport.class);
        }
        if (m1(TLRPC.TL_secureValueTypeInternalPassport.class)) {
            arrayList.add(fg6.M0(2131754672, null));
            arrayList2.add(TLRPC.TL_secureValueTypeInternalPassport.class);
        }
        if (m1(TLRPC.TL_secureValueTypePassportRegistration.class)) {
            arrayList.add(fg6.M0(2131754670, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassportRegistration.class);
        }
        if (m1(TLRPC.TL_secureValueTypeTemporaryRegistration.class)) {
            arrayList.add(fg6.M0(2131754667, null));
            arrayList2.add(TLRPC.TL_secureValueTypeTemporaryRegistration.class);
        }
        if (m1(TLRPC.TL_secureValueTypeIdentityCard.class)) {
            arrayList.add(fg6.M0(2131754673, null));
            arrayList2.add(TLRPC.TL_secureValueTypeIdentityCard.class);
        }
        if (m1(TLRPC.TL_secureValueTypeDriverLicense.class)) {
            arrayList.add(fg6.M0(2131754676, null));
            arrayList2.add(TLRPC.TL_secureValueTypeDriverLicense.class);
        }
        if (m1(TLRPC.TL_secureValueTypeAddress.class)) {
            arrayList.add(fg6.M0(2131754678, null));
            arrayList2.add(TLRPC.TL_secureValueTypeAddress.class);
        }
        if (m1(TLRPC.TL_secureValueTypeUtilityBill.class)) {
            arrayList.add(fg6.M0(2131754666, null));
            arrayList2.add(TLRPC.TL_secureValueTypeUtilityBill.class);
        }
        if (m1(TLRPC.TL_secureValueTypeBankStatement.class)) {
            arrayList.add(fg6.M0(2131754677, null));
            arrayList2.add(TLRPC.TL_secureValueTypeBankStatement.class);
        }
        if (m1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            arrayList.add(fg6.M0(2131754668, null));
            arrayList2.add(TLRPC.TL_secureValueTypeRentalAgreement.class);
        }
        if (getParentActivity() != null && !arrayList.isEmpty()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131747171, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new ci((Object) this, arrayList2, (byte) 7));
            showDialog(wdVar);
        }
    }

    public final void G1() {
        boolean z;
        int size;
        if (getParentActivity() == null) {
            return;
        }
        byte b = this.T0;
        ArrayList arrayList = this.j1;
        int i = 1;
        if (b == 0 && arrayList.size() >= 20) {
            P1(fg6.M0(2131689472, null), fg6.a0("PassportUploadMaxReached", null, 2131747126, fg6.G(20, "Files", new Object[0])));
            return;
        }
        V0();
        b32 b32Var = this.S0;
        byte b2 = this.T0;
        if (b2 == 1) {
            z = true;
        } else {
            z = false;
        }
        b32Var.Y2 = z;
        if (b2 == 0) {
            size = arrayList.size();
        } else {
            if (b2 == 4) {
                size = this.l1.size();
            }
            b32Var.X0(i, false);
            this.S0.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            this.S0.v0();
            showDialog(this.S0);
        }
        i = 20 - size;
        b32Var.X0(i, false);
        this.S0.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.S0.v0();
        showDialog(this.S0);
    }

    public final void H1(TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, boolean z) {
        int i;
        TLRPC.SecureValueType secureValueType;
        int i2;
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType.type;
        if (tL_secureRequiredType2 != null) {
            secureValueType = tL_secureRequiredType2.type;
        } else {
            secureValueType = null;
        }
        if (secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails) {
            i2 = 1;
        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
            i2 = 2;
        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePhone) {
            i2 = 3;
        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeEmail) {
            i2 = 4;
        } else {
            i2 = -1;
        }
        if (i2 != -1) {
            HashMap hashMap4 = this.v1;
            if (!z) {
                hashMap = (HashMap) hashMap4.get(i1(secureValueType2));
            } else {
                hashMap = null;
            }
            HashMap hashMap5 = (HashMap) hashMap4.get(i1(secureValueType));
            TLRPC.TL_secureValue l1 = l1(tL_secureRequiredType, false);
            TLRPC.TL_secureValue l12 = l1(tL_secureRequiredType2, false);
            HashMap hashMap6 = hashMap;
            TL_account.authorizationForm authorizationform = this.E;
            int i3 = i2;
            TL_account.Password password = this.K;
            HashMap hashMap7 = this.q1;
            HashMap hashMap8 = (HashMap) hashMap7.get(tL_secureRequiredType);
            if (tL_secureRequiredType2 != null) {
                hashMap2 = hashMap5;
                hashMap3 = (HashMap) hashMap7.get(tL_secureRequiredType2);
            } else {
                hashMap2 = hashMap5;
                hashMap3 = null;
            }
            r78 r78Var = new r78(i3, authorizationform, password, tL_secureRequiredType, l1, tL_secureRequiredType2, l12, hashMap8, hashMap3);
            r78Var.C1 = new z68(this, secureValueType2, z, i);
            r78Var.currentAccount = this.currentAccount;
            r78Var.f1 = this.f1;
            r78Var.d1 = this.d1;
            r78Var.c = this.c;
            r78Var.x1 = hashMap6;
            r78Var.w0 = z;
            r78Var.y1 = hashMap2;
            r78Var.H = arrayList;
            if (i3 == 4) {
                r78Var.e1 = this.e1;
            }
            presentFragment(r78Var);
        }
    }

    public final void I0(final r5a r5aVar, final int i) {
        String M0;
        String str;
        String v;
        if (i == 1) {
            this.k1 = r5aVar;
            if (this.h0 == null) {
                return;
            }
        } else if (i == 4) {
            this.l1.add(r5aVar);
            if (this.i0 == null) {
                return;
            }
        } else if (i == 2) {
            this.m1 = r5aVar;
            if (this.f0 == null) {
                return;
            }
        } else if (i == 3) {
            this.n1 = r5aVar;
            if (this.g0 == null) {
                return;
            }
        } else {
            this.j1.add(r5aVar);
            if (this.e0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final p78 p78Var = new p78(this, getParentActivity());
        p78Var.setTag(r5aVar);
        kg0 M02 = svb.M0(true);
        mwb M = qwb.M(svb.d6);
        mwb M2 = qwb.M(svb.i6);
        p78Var.setBackground(M02);
        qwb.j(p78Var, M02, M, M2, null);
        this.o1.put(r5aVar, p78Var);
        String g1 = g1(r5aVar);
        if (i == 1) {
            M0 = fg6.M0(2131747138, null);
            this.h0.addView(p78Var, n0f.o(-1, -2));
            str = "selfie" + g1;
        } else if (i == 4) {
            M0 = fg6.M0(2131753933, null);
            this.i0.addView(p78Var, n0f.o(-1, -2));
            str = "translation" + g1;
        } else if (i == 2) {
            TLRPC.SecureValueType secureValueType = this.G.type;
            if (!(secureValueType instanceof TLRPC.TL_secureValueTypePassport) && !(secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                M0 = fg6.M0(2131747243, null);
            } else {
                M0 = fg6.M0(2131747185, null);
            }
            this.f0.addView(p78Var, n0f.o(-1, -2));
            str = "front" + g1;
        } else if (i == 3) {
            M0 = fg6.M0(2131747147, null);
            this.g0.addView(p78Var, n0f.o(-1, -2));
            str = "reverse" + g1;
        } else {
            M0 = fg6.M0(2131753933, null);
            this.e0.addView(p78Var, n0f.o(-1, -2));
            str = "files" + g1;
        }
        HashMap hashMap = this.y1;
        TextView textView = p78Var.b;
        if (hashMap != null && (v = (String) hashMap.get(str)) != null) {
            qwb.X(textView, svb.p7, null);
            this.z1.put(str, "");
        } else {
            v = fg6.v(r5aVar.b.date);
        }
        p78Var.a.setText(M0);
        textView.setText(v);
        gf0 gf0Var = p78Var.c;
        gf0Var.getClass();
        ?? obj = new Object();
        obj.h = r5aVar;
        gf0Var.l(obj, "48_48", null, null, null, null, 0, null);
        p78Var.f = r5aVar;
        p78Var.a(false);
        p78Var.setOnClickListener(new kb(this, i, (byte) 4));
        final String str2 = str;
        p78Var.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public final boolean onLongClick(View view) {
                final r78 r78Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r78Var.getParentActivity());
                final byte b = i;
                wd wdVar = alertDialog$Builder.a;
                if (b == 1) {
                    wdVar.U = fg6.M0(2131747257, null);
                } else {
                    wdVar.U = fg6.M0(2131747259, null);
                }
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.S = fg6.M0(2131689472, null);
                String M03 = fg6.M0(2131747506, null);
                final p78 p78Var2 = p78Var;
                final r5a r5aVar2 = r5aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M03, new td() {
                    @Override
                    public final void r(wd wdVar2, int i2) {
                        r78Var.p1(r5aVar2, b, p78Var2, str3);
                    }
                });
                r78Var.showDialog(wdVar);
                return true;
            }
        });
    }

    public final void I1(int i) {
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = ul.r0(null, false);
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
                    this.R0 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final void J0(TLRPC.TL_secureFile tL_secureFile, int i) {
        byte[] bArr = tL_secureFile.secret;
        byte[] bArr2 = tL_secureFile.file_hash;
        byte[] r = Utilities.r(b1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(r, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(r, 32, bArr4, 0, 16);
        I0(new r5a(new s5a(bArr3, bArr4), tL_secureFile, null, null, null), i);
    }

    public final void J1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.T0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && (this.F.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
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
        Utilities.e.b(new qw6(this, arrayList, this.T0, z2));
    }

    public final void K0(ArrayList arrayList) {
        this.j1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                J0((TLRPC.TL_secureFile) secureFile, 0);
            }
        }
    }

    public final void K1(TLRPC.TL_secureRequiredType tL_secureRequiredType) {
        if (tL_secureRequiredType != null) {
            int size = this.E.values.size();
            for (int i = 0; i < size; i++) {
                if (tL_secureRequiredType.type.getClass() == this.E.values.get(i).type.getClass()) {
                    this.E.values.remove(i);
                    return;
                }
            }
        }
    }

    public final defpackage.q78 L0(android.content.Context r28, org.telegram.tgnet.TLRPC.TL_secureRequiredType r29, java.util.ArrayList r30, boolean r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.L0(android.content.Context, org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.util.ArrayList, boolean, boolean):q78");
    }

    public final void L1(View view) {
        while (view != null) {
            if (this.d0.indexOfChild(view) < 0) {
                view = (View) view.getParent();
            } else {
                this.c0.smoothScrollTo(0, view.getTop() - ((this.c0.getMeasuredHeight() - view.getMeasuredHeight()) / 2));
                return;
            }
        }
    }

    public final void M0(ArrayList arrayList) {
        this.l1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                J0((TLRPC.TL_secureFile) secureFile, 4);
            }
        }
    }

    public final void M1(HashMap hashMap, EditTextBoldCursor editTextBoldCursor, String str) {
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
                    CharSequence charSequence3 = (String) this.Z0.get(str2);
                    if (charSequence3 != null) {
                        editTextBoldCursor.setText(charSequence3);
                        break;
                    }
                    break;
                case 1:
                    if ("male".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(fg6.M0(2131747183, null));
                        break;
                    } else if ("female".equals(str2)) {
                        this.x = str2;
                        editTextBoldCursor.setText(fg6.M0(2131747244, null));
                        break;
                    }
                    break;
                case 2:
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.z(split[2]).intValue();
                            iArr[1] = Utilities.z(split[1]).intValue();
                            iArr[2] = Utilities.z(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(fg6.M0(2131747169, null));
                    break;
                case 3:
                    this.s = str2;
                    CharSequence charSequence4 = (String) this.Z0.get(str2);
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
        HashMap hashMap2 = this.x1;
        HashMap hashMap3 = this.z1;
        if (hashMap2 != null && (charSequence2 = (String) hashMap2.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence2);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
            return;
        }
        HashMap hashMap4 = this.y1;
        if (hashMap4 != null && (charSequence = (String) hashMap4.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
        }
    }

    public final void N0(boolean z) {
        int i;
        if (!this.h1) {
            String str = this.n;
            boolean isEmpty = TextUtils.isEmpty(str);
            int i2 = this.b;
            if (!isEmpty) {
                if (z) {
                    Activity parentActivity = getParentActivity();
                    q11.r(parentActivity, Uri.parse(str + "&tg_passport=success"), true, true);
                } else if (!this.g1 && (i2 == 5 || i2 == 0)) {
                    Activity parentActivity2 = getParentActivity();
                    q11.r(parentActivity2, Uri.parse(str + "&tg_passport=cancel"), true, true);
                }
                this.h1 = true;
            } else if (this.D1) {
                if (z || (!this.g1 && (i2 == 5 || i2 == 0))) {
                    Activity parentActivity3 = getParentActivity();
                    if (z) {
                        i = -1;
                    } else {
                        i = 0;
                    }
                    parentActivity3.setResult(i);
                }
                this.h1 = true;
            }
        }
    }

    public final void N1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.M.setVisibility(8);
        }
        byte b = this.J1;
        qua[] quaVarArr = this.K1;
        qua quaVar = quaVarArr[b];
        qua quaVar2 = quaVarArr[i];
        this.J1 = i;
        quaVar2.m(bundle, false);
        quaVar2.j();
        if (z) {
            Point point = ul.q;
            quaVar2.setTranslationX(point.x);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.playTogether(ObjectAnimator.ofFloat(quaVar, "translationX", -point.x), ObjectAnimator.ofFloat(quaVar2, "translationX", 0.0f));
            animatorSet.addListener(new v5(quaVar2, quaVar, false, (byte) 29));
            animatorSet.start();
            return;
        }
        quaVar2.setTranslationX(0.0f);
        quaVar2.setVisibility(0);
        if (quaVar != quaVar2) {
            quaVar.setVisibility(8);
        }
    }

    public final boolean O0(boolean z) {
        String str = this.a;
        if (str != null && !str.equals(f1())) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(fg6.M0(2131747255, null), new l68(this, (byte) 1));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                String M0 = fg6.M0(2131751363, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131747254, null);
                showDialog(wdVar);
            }
            return true;
        }
        return false;
    }

    public final void O1(org.telegram.tgnet.TLRPC.TL_secureRequiredType r31, java.lang.String r32, java.lang.String r33, org.telegram.tgnet.TLRPC.TL_secureRequiredType r34, java.lang.String r35, boolean r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.O1(org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.lang.String, java.lang.String, org.telegram.tgnet.TLRPC$TL_secureRequiredType, java.lang.String, boolean, int):void");
    }

    public final void P0(EditTextBoldCursor editTextBoldCursor, String str, Editable editable, boolean z) {
        String str2;
        String str3;
        String str4;
        String str5;
        HashMap hashMap = this.z1;
        if (hashMap != null && (str3 = (String) hashMap.get(str)) != null) {
            if (TextUtils.equals(str3, editable)) {
                HashMap hashMap2 = this.x1;
                if (hashMap2 != null && (str5 = (String) hashMap2.get(str)) != null) {
                    editTextBoldCursor.setErrorText(str5);
                } else {
                    HashMap hashMap3 = this.y1;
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
            T0(false);
        }
    }

    public final void P1(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = str2;
        showDialog(wdVar);
    }

    public final boolean Q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.Q0():boolean");
    }

    public final void Q1(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z && this.M != null) {
            this.N = new AnimatorSet();
            if (z2) {
                this.O.setVisibility(0);
                this.M.setEnabled(false);
                AnimatorSet animatorSet2 = this.N;
                View contentView = this.M.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, property, 0.1f);
                View contentView2 = this.M.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, property2, 0.1f);
                View contentView3 = this.M.getContentView();
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, property3, 0.0f), ObjectAnimator.ofFloat(this.O, property, 1.0f), ObjectAnimator.ofFloat(this.O, property2, 1.0f), ObjectAnimator.ofFloat(this.O, property3, 1.0f));
            } else {
                this.M.getContentView().setVisibility(0);
                this.M.setEnabled(true);
                AnimatorSet animatorSet3 = this.N;
                yy2 yy2Var = this.O;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yy2Var, property4, 0.1f);
                yy2 yy2Var2 = this.O;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(yy2Var2, property5, 0.1f);
                yy2 yy2Var3 = this.O;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(yy2Var3, property6, 0.0f), ObjectAnimator.ofFloat(this.M.getContentView(), property4, 1.0f), ObjectAnimator.ofFloat(this.M.getContentView(), property5, 1.0f), ObjectAnimator.ofFloat(this.M.getContentView(), property6, 1.0f));
            }
            this.N.addListener(new a78(this, z2, (byte) 0));
            this.N.setDuration(150L);
            this.N.start();
        } else if (this.P != null) {
            this.N = new AnimatorSet();
            if (z2) {
                this.Q.setVisibility(0);
                this.R.setEnabled(false);
                AnimatorSet animatorSet4 = this.N;
                TextView textView = this.P;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, property7, 0.1f);
                TextView textView2 = this.P;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, property8, 0.1f);
                TextView textView3 = this.P;
                Property property9 = View.ALPHA;
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, property9, 0.0f), ObjectAnimator.ofFloat(this.Q, property7, 1.0f), ObjectAnimator.ofFloat(this.Q, property8, 1.0f), ObjectAnimator.ofFloat(this.Q, property9, 1.0f));
            } else {
                this.P.setVisibility(0);
                this.R.setEnabled(true);
                AnimatorSet animatorSet5 = this.N;
                yy2 yy2Var4 = this.Q;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(yy2Var4, property10, 0.1f);
                yy2 yy2Var5 = this.Q;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(yy2Var5, property11, 0.1f);
                yy2 yy2Var6 = this.Q;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(yy2Var6, property12, 0.0f), ObjectAnimator.ofFloat(this.P, property10, 1.0f), ObjectAnimator.ofFloat(this.P, property11, 1.0f), ObjectAnimator.ofFloat(this.P, property12, 1.0f));
            }
            this.N.addListener(new a78(this, z2, (byte) 1));
            this.N.setDuration(150L);
            this.N.start();
        }
    }

    public final void R0(boolean z) {
        String str;
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.b0 != null) {
            String str2 = (String) this.Z0.get(this.w);
            String str3 = (String) fma.n().get(this.w);
            int i = 0;
            if (this.F.native_names && !TextUtils.isEmpty(this.w) && !"EN".equals(str3)) {
                if (this.r0.getVisibility() != 0) {
                    this.r0.setVisibility(0);
                    this.k0.setVisibility(0);
                    this.U.setVisibility(0);
                    int i2 = 0;
                    while (true) {
                        editTextBoldCursorArr = this.b0;
                        if (i2 >= editTextBoldCursorArr.length) {
                            break;
                        }
                        ((View) editTextBoldCursorArr[i2].getParent()).setVisibility(0);
                        i2++;
                    }
                    if (editTextBoldCursorArr[0].length() == 0 && this.b0[1].length() == 0 && this.b0[2].length() == 0) {
                        int i3 = 0;
                        while (true) {
                            boolean[] zArr = this.u0;
                            if (i3 >= zArr.length) {
                                break;
                            } else if (zArr[i3]) {
                                this.b0[0].setText(this.Z[0].getText());
                                this.b0[1].setText(this.Z[1].getText());
                                this.b0[2].setText(this.Z[2].getText());
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                    qwb.Z(this.n0, getParentActivity(), 2131231235, svb.b7);
                }
                this.r0.setText(fg6.a0("PassportNativeInfo", null, 2131747173, str2));
                if (str3 != null) {
                    str = fg6.K0("PassportLanguage_".concat(str3));
                } else {
                    str = null;
                }
                vj5 vj5Var = this.k0;
                if (str != null) {
                    vj5Var.setText(fg6.a0("PassportNativeHeaderLang", null, 2131747174, str));
                } else {
                    vj5Var.setText(fg6.M0(2131747175, null));
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    if (i4 != 0) {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = this.b0;
                                if (str != null) {
                                    editTextBoldCursorArr2[i4].setHintText(fg6.M0(2131747133, null));
                                } else {
                                    editTextBoldCursorArr2[i4].setHintText(fg6.a0("PassportSurnameCountry", null, 2131747132, str2));
                                }
                            }
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr3 = this.b0;
                            if (str != null) {
                                editTextBoldCursorArr3[i4].setHintText(fg6.M0(2131747182, null));
                            } else {
                                editTextBoldCursorArr3[i4].setHintText(fg6.a0("PassportMidnameCountry", null, 2131747181, str2));
                            }
                        }
                    } else {
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.b0;
                        if (str != null) {
                            editTextBoldCursorArr4[i4].setHintText(fg6.M0(2131747179, null));
                        } else {
                            editTextBoldCursorArr4[i4].setHintText(fg6.a0("PassportNameCountry", null, 2131747177, str2));
                        }
                    }
                }
                if (z) {
                    ul.e3(new i68(this, (byte) 2));
                }
            } else if (this.r0.getVisibility() != 8) {
                this.r0.setVisibility(8);
                this.k0.setVisibility(8);
                this.U.setVisibility(8);
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.b0;
                    if (i >= editTextBoldCursorArr5.length) {
                        break;
                    }
                    ((View) editTextBoldCursorArr5[i].getParent()).setVisibility(8);
                    i++;
                }
                if (((this.c != 0 || this.G == null) && this.I != null && !this.w0) || this.J != null) {
                    qwb.Z(this.n0, getParentActivity(), 2131231235, svb.b7);
                } else {
                    qwb.Z(this.n0, getParentActivity(), 2131231236, svb.b7);
                }
            }
        }
    }

    public final void R1(boolean z, String str, k58 k58Var, et4 et4Var, z68 z68Var) {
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
                this.N1.clear();
                if (!z3) {
                    this.N1.add("android.permission.READ_PHONE_STATE");
                }
                if (!this.N1.isEmpty()) {
                    if (getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.a.S = fg6.M0(2131689472, null);
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        String M0 = fg6.M0(2131754260, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.U = M0;
                        this.M1 = showDialog(wdVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.N1.toArray(new String[0]), 6);
                    }
                    this.F1 = str;
                    this.H1 = et4Var;
                    this.G1 = k58Var;
                    this.I1 = z68Var;
                    return;
                }
            }
        } else {
            z3 = true;
        }
        TL_account.sendVerifyPhoneCode sendverifyphonecode = new TL_account.sendVerifyPhoneCode();
        sendverifyphonecode.phone_number = str;
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        sendverifyphonecode.settings = tL_codeSettings;
        if (z2 && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        tL_codeSettings.allow_flashcall = z4;
        tL_codeSettings.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (sendverifyphonecode.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z5 = j21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (sendverifyphonecode.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                TLRPC.TL_codeSettings tL_codeSettings2 = sendverifyphonecode.settings;
                if (!isEmpty) {
                    tL_codeSettings2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    TLRPC.TL_codeSettings tL_codeSettings3 = sendverifyphonecode.settings;
                    if (!tL_codeSettings3.current_number) {
                        tL_codeSettings3.allow_flashcall = false;
                    }
                } else {
                    tL_codeSettings2.unknown_number = true;
                    tL_codeSettings2.current_number = false;
                }
            } catch (Exception e) {
                sendverifyphonecode.settings.allow_flashcall = false;
                if4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(sendverifyphonecode, new ev0((Object) this, str, (Object) z68Var, (Object) sendverifyphonecode, (byte) 13), 2);
    }

    public final void T0(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        if (this.q0 != null) {
            HashMap hashMap = this.x1;
            HashMap hashMap2 = this.z1;
            if (hashMap != null && ((z || hashMap2.containsKey("error_all")) && (str2 = (String) this.x1.get("error_all")) != null)) {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                if (z) {
                    hashMap2.put("error_all", "");
                }
            } else {
                spannableStringBuilder = null;
            }
            if (this.y1 != null && ((z || hashMap2.containsKey("error_document_all")) && (str = (String) this.y1.get("error_all")) != null)) {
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
                spannableStringBuilder.setSpan(new lr4(svb.p7, null), 0, spannableStringBuilder.length(), 33);
                this.q0.setText(spannableStringBuilder);
                this.q0.setVisibility(0);
            } else if (this.q0.getVisibility() != 8) {
                this.q0.setVisibility(8);
            }
        }
    }

    public final void T1() {
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (tL_secureRequiredType != null) {
            aVar.setTitle(k1(tL_secureRequiredType.type));
        } else {
            aVar.setTitle(fg6.M0(2131747167, null));
        }
        W1(2);
        W1(3);
        W1(1);
        W1(4);
    }

    public final void U0(Context context) {
        long j;
        String str;
        String str2;
        String str3;
        this.Z0 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Z0.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            if4.g(e, true);
        }
        atb atbVar = new atb(context);
        this.q0 = atbVar;
        int i = svb.b7;
        qwb.Z(atbVar, context, 2131231237, i);
        this.q0.setPadding(0, ul.M(7.0f), 0, 0);
        this.d0.addView(this.q0, n0f.o(-1, -2));
        T0(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        if (tL_secureRequiredType != null) {
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                this.actionBar.setTitle(fg6.M0(2131754668, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
                this.actionBar.setTitle(fg6.M0(2131754677, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                this.actionBar.setTitle(fg6.M0(2131754666, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                this.actionBar.setTitle(fg6.M0(2131754670, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                this.actionBar.setTitle(fg6.M0(2131754667, null));
            }
            vj5 vj5Var = new vj5(context);
            this.k0 = vj5Var;
            vj5Var.setText(fg6.M0(2131747251, null));
            vj5 vj5Var2 = this.k0;
            int i2 = svb.d6;
            qwb.h(i2, null, vj5Var2);
            j = 0;
            this.d0.addView(this.k0, n0f.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.e0 = linearLayout;
            linearLayout.setOrientation(1);
            this.d0.addView(this.e0, n0f.o(-1, -2));
            iub iubVar = new iub(context);
            this.S = iubVar;
            kg0 M0 = svb.M0(true);
            mwb M = qwb.M(i2);
            int i3 = svb.i6;
            mwb M2 = qwb.M(i3);
            iubVar.setBackground(M0);
            qwb.j(iubVar, M0, M, M2, null);
            this.d0.addView(this.S, n0f.o(-1, -2));
            this.S.setOnClickListener(new j68(this, (byte) 7));
            atb atbVar2 = new atb(context);
            this.o0 = atbVar2;
            qwb.Z(atbVar2, context, 2131231235, i);
            if (this.c != 0) {
                String M02 = fg6.M0(2131747302, null);
                this.A1 = M02;
                str2 = M02;
            } else {
                TLRPC.SecureValueType secureValueType2 = this.G.type;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                    String M03 = fg6.M0(2131747300, null);
                    this.A1 = M03;
                    str2 = M03;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                    String M04 = fg6.M0(2131747296, null);
                    this.A1 = M04;
                    str2 = M04;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                    String M05 = fg6.M0(2131747286, null);
                    this.A1 = M05;
                    str2 = M05;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                    String M06 = fg6.M0(2131747284, null);
                    this.A1 = M06;
                    str2 = M06;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                    String M07 = fg6.M0(2131747298, null);
                    this.A1 = M07;
                    str2 = M07;
                } else {
                    this.A1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.y1;
            HashMap hashMap2 = this.z1;
            String str4 = str2;
            if (hashMap != null) {
                String str5 = (String) hashMap.get("files_all");
                str4 = str2;
                if (str5 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                    spannableStringBuilder.append((CharSequence) "\n\n");
                    spannableStringBuilder.append((CharSequence) this.A1);
                    spannableStringBuilder.setSpan(new lr4(svb.p7, null), 0, str5.length(), 33);
                    hashMap2.put("files_all", "");
                    str4 = spannableStringBuilder;
                }
            }
            this.o0.setText(str4);
            this.d0.addView(this.o0, n0f.o(-1, -2));
            if (this.G.translation_required) {
                vj5 vj5Var3 = new vj5(context);
                this.k0 = vj5Var3;
                vj5Var3.setText(fg6.M0(2131747130, null));
                qwb.h(i2, null, this.k0);
                this.d0.addView(this.k0, n0f.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.i0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.d0.addView(this.i0, n0f.o(-1, -2));
                iub iubVar2 = new iub(context);
                this.Y = iubVar2;
                kg0 M08 = svb.M0(true);
                mwb M3 = qwb.M(i2);
                mwb M4 = qwb.M(i3);
                iubVar2.setBackground(M08);
                qwb.j(iubVar2, M08, M3, M4, null);
                this.d0.addView(this.Y, n0f.o(-1, -2));
                this.Y.setOnClickListener(new j68(this, (byte) 8));
                atb atbVar3 = new atb(context);
                this.p0 = atbVar3;
                qwb.Z(atbVar3, context, 2131231235, i);
                if (this.c != 0) {
                    String M09 = fg6.M0(2131747278, null);
                    this.B1 = M09;
                    str3 = M09;
                } else {
                    TLRPC.SecureValueType secureValueType3 = this.G.type;
                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                        String M010 = fg6.M0(2131747283, null);
                        this.B1 = M010;
                        str3 = M010;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                        String M011 = fg6.M0(2131747281, null);
                        this.B1 = M011;
                        str3 = M011;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                        String M012 = fg6.M0(2131747280, null);
                        this.B1 = M012;
                        str3 = M012;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                        String M013 = fg6.M0(2131747279, null);
                        this.B1 = M013;
                        str3 = M013;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                        String M014 = fg6.M0(2131747282, null);
                        this.B1 = M014;
                        str3 = M014;
                    } else {
                        this.B1 = "";
                        str3 = "";
                    }
                }
                HashMap hashMap3 = this.y1;
                String str6 = str3;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str3;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append((CharSequence) "\n\n");
                        spannableStringBuilder2.append((CharSequence) this.B1);
                        spannableStringBuilder2.setSpan(new lr4(svb.p7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.p0.setText(str6);
                this.d0.addView(this.p0, n0f.o(-1, -2));
            }
        } else {
            j = 0;
            this.actionBar.setTitle(fg6.M0(2131747277, null));
        }
        vj5 vj5Var4 = new vj5(context);
        this.k0 = vj5Var4;
        vj5Var4.setText(fg6.M0(2131747276, null));
        qwb.h(svb.d6, null, this.k0);
        this.d0.addView(this.k0, n0f.o(-1, -2));
        this.Z = new EditTextBoldCursor[6];
        for (int i4 = 0; i4 < 6; i4++) {
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.Z[i4] = editTextBoldCursor;
            r68 r68Var = new r68(context, editTextBoldCursor, (byte) 0);
            r68Var.setWillNotDraw(false);
            this.d0.addView(r68Var, n0f.o(-1, -2));
            int i5 = svb.d6;
            qwb.h(i5, null, r68Var);
            int i6 = 5;
            if (i4 == 5) {
                View view = new View(context);
                this.T = view;
                qwb.h(i5, null, view);
                this.d0.addView(this.T, n0f.o(-1, 6));
            }
            if (this.w0 && this.G != null) {
                r68Var.setVisibility(8);
                View view2 = this.T;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.Z[i4].setTag(Integer.valueOf(i4));
            this.Z[i4].setSupportRtlHint(true);
            this.Z[i4].setTextSize(1, 16.0f);
            qwb.A(this.Z[i4], svb.H6, null);
            qwb.z(this.Z[i4], svb.L6, null);
            this.Z[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.Z[i4];
            int i7 = svb.G6;
            qwb.X(editTextBoldCursor2, i7, null);
            this.Z[i4].setBackgroundDrawable(null);
            qwb.v(this.Z[i4], i7, null);
            this.Z[i4].setCursorSize(ul.M(20.0f));
            this.Z[i4].setCursorWidth(1.5f);
            qwb.F(this.Z[i4], svb.k6, svb.l6, svb.p7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new k68(this, (byte) 2));
                this.Z[i4].setInputType(0);
                this.Z[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.Z[i4].setImeOptions(268435461);
            }
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                if (i4 == 5) {
                                    this.Z[i4].setHintText(fg6.M0(2131747269, null));
                                    str = "country_code";
                                }
                            } else {
                                this.Z[i4].setHintText(fg6.M0(2131747136, null));
                                str = "state";
                            }
                        } else {
                            this.Z[i4].setHintText(fg6.M0(2131747270, null));
                            str = "city";
                        }
                    } else {
                        this.Z[i4].setHintText(fg6.M0(2131747155, null));
                        str = "post_code";
                    }
                } else {
                    this.Z[i4].setHintText(fg6.M0(2131747134, null));
                    str = "street_line2";
                }
            } else {
                this.Z[i4].setHintText(fg6.M0(2131747135, null));
                str = "street_line1";
            }
            M1(this.t1, this.Z[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.Z;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new s68(this, editTextBoldCursor, str));
                this.Z[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                editTextBoldCursorArr2[i4].addTextChangedListener(new t68(this, editTextBoldCursor, str, (byte) 0));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.Z[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.Z[i4].setPadding(0, 0, 0, 0);
            EditTextBoldCursor editTextBoldCursor4 = this.Z[i4];
            if (!fg6.a0) {
                i6 = 3;
            }
            editTextBoldCursor4.setGravity(i6 | 16);
            r68Var.addView(this.Z[i4], n0f.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.Z[i4].setOnEditorActionListener(new h68(this, (byte) 4));
        }
        xja xjaVar = new xja(context, (to9) null);
        this.m0 = xjaVar;
        this.d0.addView(xjaVar, n0f.o(-1, -2));
        if (this.w0 && this.G != null) {
            this.k0.setVisibility(8);
            this.m0.setVisibility(8);
        }
        int i8 = (this.c > j ? 1 : (this.c == j ? 0 : -1));
        TLRPC.TL_secureValue tL_secureValue = this.J;
        if (((i8 != 0 || this.G == null) && this.I != null && !this.w0) || tL_secureValue != null) {
            if (tL_secureValue != null) {
                K0(tL_secureValue.files);
                M0(tL_secureValue.translation);
            }
            xja xjaVar2 = this.m0;
            int i9 = svb.b7;
            qwb.Z(xjaVar2, context, 2131231235, i9);
            iub iubVar3 = new iub(context);
            qwb.X(iubVar3.getTextView(), svb.p7, null);
            kg0 M015 = svb.M0(true);
            mwb M5 = qwb.M(svb.d6);
            mwb M6 = qwb.M(svb.i6);
            iubVar3.setBackground(M015);
            qwb.j(iubVar3, M015, M5, M6, null);
            if (this.G == null) {
                iubVar3.b(fg6.M0(2131747262, null), false);
            } else {
                iubVar3.b(fg6.M0(2131747267, null), false);
            }
            this.d0.addView(iubVar3, n0f.o(-1, -2));
            iubVar3.setOnClickListener(new j68(this, (byte) 9));
            xja xjaVar3 = new xja(context, (to9) null);
            this.m0 = xjaVar3;
            qwb.Z(xjaVar3, context, 2131231236, i9);
            this.d0.addView(this.m0, n0f.o(-1, -2));
        } else {
            xja xjaVar4 = this.m0;
            int i10 = svb.b7;
            qwb.Z(xjaVar4, context, 2131231236, i10);
            if (this.w0 && this.G != null) {
                qwb.Z(this.o0, context, 2131231236, i10);
            }
        }
        W1(0);
        W1(4);
    }

    public final void U1() {
        boolean isEmpty = this.E.values.isEmpty();
        LinearLayout linearLayout = this.B0;
        if (isEmpty) {
            linearLayout.setVisibility(0);
            this.m0.setVisibility(8);
            this.k0.setVisibility(8);
            this.y0.setVisibility(8);
            this.z0.setVisibility(8);
            this.A0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(8);
        this.m0.setVisibility(0);
        this.k0.setVisibility(0);
        this.z0.setVisibility(0);
        this.A0.setVisibility(0);
        if (!m1(TLRPC.TL_secureValueTypePhone.class) && !m1(TLRPC.TL_secureValueTypeEmail.class) && !m1(TLRPC.TL_secureValueTypePersonalDetails.class) && !m1(TLRPC.TL_secureValueTypePassport.class) && !m1(TLRPC.TL_secureValueTypeInternalPassport.class) && !m1(TLRPC.TL_secureValueTypeIdentityCard.class) && !m1(TLRPC.TL_secureValueTypeDriverLicense.class) && !m1(TLRPC.TL_secureValueTypeAddress.class) && !m1(TLRPC.TL_secureValueTypeUtilityBill.class) && !m1(TLRPC.TL_secureValueTypePassportRegistration.class) && !m1(TLRPC.TL_secureValueTypeTemporaryRegistration.class) && !m1(TLRPC.TL_secureValueTypeBankStatement.class) && !m1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            this.y0.setVisibility(8);
        } else {
            this.y0.setVisibility(0);
        }
    }

    public final void V0() {
        if (getParentActivity() != null && this.S0 == null) {
            b32 b32Var = new b32(getParentActivity(), this, false, false);
            this.S0 = b32Var;
            b32Var.d3 = new pm4(this);
        }
    }

    public final void V1() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            TL_account.Password password = this.K;
            if (password != null && this.O0 == 0) {
                boolean z = password.has_password;
                atb atbVar = this.H0;
                if (!z) {
                    atbVar.setVisibility(0);
                    this.J0.setVisibility(0);
                    this.K0.setVisibility(0);
                    this.L0.setVisibility(0);
                    this.M0.setVisibility(8);
                    this.a0[0].setVisibility(8);
                    this.M.setVisibility(8);
                    this.N0.setVisibility(8);
                    this.I0.setVisibility(8);
                    this.H0.setLayoutParams(n0f.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                    this.G0.setVisibility(8);
                    return;
                }
                atbVar.setVisibility(0);
                this.J0.setVisibility(8);
                this.K0.setVisibility(8);
                this.L0.setVisibility(8);
                this.G0.setVisibility(8);
                this.M0.setVisibility(0);
                this.a0[0].setVisibility(0);
                this.M.setVisibility(0);
                this.N0.setVisibility(0);
                this.I0.setVisibility(0);
                this.H0.setLayoutParams(n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                if (this.Z != null) {
                    TL_account.Password password2 = this.K;
                    if (password2 != null && !TextUtils.isEmpty(password2.hint)) {
                        this.Z[0].setHint(this.K.hint);
                        return;
                    } else {
                        this.Z[0].setHint(fg6.M0(2131748470, null));
                        return;
                    }
                }
                return;
            }
            imageView.setVisibility(8);
            this.K0.setVisibility(8);
            this.L0.setVisibility(8);
            this.M0.setVisibility(8);
            this.a0[0].setVisibility(8);
            this.M.setVisibility(8);
            this.N0.setVisibility(8);
            this.I0.setVisibility(8);
            this.H0.setVisibility(8);
            this.G0.setVisibility(0);
        }
    }

    public final void W0() {
        int M;
        int M2;
        boolean[] zArr = {true};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fg6.M0(2131747506, null), new ir6(this, zArr, (byte) 12));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        String M0 = fg6.M0(2131689472, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        boolean z = this.w0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.F;
        if (z && this.G == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeAddress)) {
            wdVar.U = fg6.M0(2131747268, null);
        } else if (z && this.G == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            wdVar.U = fg6.M0(2131747261, null);
        } else {
            wdVar.U = fg6.M0(2131747265, null);
        }
        if (!this.w0 && this.G != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            ni2 ni2Var = new ni2(getParentActivity(), 1);
            kg0 M02 = svb.M0(false);
            mwb M3 = qwb.M(svb.i6);
            ni2Var.setBackground(M02);
            qwb.j(ni2Var, M02, null, M3, null);
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                ni2Var.e(fg6.M0(2131747266, null), "", true, false, false);
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                ni2Var.e(fg6.M0(2131747264, null), "", true, false, false);
            }
            if (fg6.a0) {
                M = ul.M(16.0f);
            } else {
                M = ul.M(8.0f);
            }
            if (fg6.a0) {
                M2 = ul.M(8.0f);
            } else {
                M2 = ul.M(16.0f);
            }
            ni2Var.setPadding(M, 0, M2, 0);
            frameLayout.addView(ni2Var, n0f.e(-1, 48, 51));
            ni2Var.setOnClickListener(new re(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(wdVar);
    }

    public final void W1(int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.W1(int):void");
    }

    public final void X0(Context context) {
        int i;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        int i4;
        String str4;
        this.Z0 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Z0.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            if4.g(e, true);
        }
        atb atbVar = new atb(context);
        this.q0 = atbVar;
        int i5 = svb.b7;
        qwb.Z(atbVar, context, 2131231237, i5);
        this.q0.setPadding(0, ul.M(7.0f), 0, 0);
        int i6 = -1;
        this.d0.addView(this.q0, n0f.o(-1, -2));
        T0(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.F;
        nvb nvbVar = null;
        if (tL_secureRequiredType != null) {
            vj5 vj5Var = new vj5(context);
            this.k0 = vj5Var;
            if (this.w0) {
                vj5Var.setText(fg6.M0(2131747251, null));
            } else {
                vj5Var.setText(fg6.M0(2131747150, null));
            }
            vj5 vj5Var2 = this.k0;
            i = svb.d6;
            qwb.h(i, null, vj5Var2);
            this.d0.addView(this.k0, n0f.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.f0 = linearLayout;
            linearLayout.setOrientation(1);
            this.d0.addView(this.f0, n0f.o(-1, -2));
            vsb vsbVar = new vsb(context);
            this.V = vsbVar;
            kg0 M0 = svb.M0(true);
            mwb M = qwb.M(i);
            int i7 = svb.i6;
            mwb M2 = qwb.M(i7);
            vsbVar.setBackground(M0);
            qwb.j(vsbVar, M0, M, M2, null);
            this.d0.addView(this.V, n0f.o(-1, -2));
            this.V.setOnClickListener(new j68(this, (byte) 0));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.g0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.d0.addView(this.g0, n0f.o(-1, -2));
            boolean z = this.G.selfie_required;
            vsb vsbVar2 = new vsb(context);
            this.W = vsbVar2;
            kg0 M02 = svb.M0(true);
            mwb M3 = qwb.M(i);
            mwb M4 = qwb.M(i7);
            vsbVar2.setBackground(M02);
            qwb.j(vsbVar2, M02, M3, M4, null);
            this.W.a(fg6.M0(2131747147, null), fg6.M0(2131747146, null), z);
            this.d0.addView(this.W, n0f.o(-1, -2));
            this.W.setOnClickListener(new j68(this, (byte) 2));
            if (this.G.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.h0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.d0.addView(this.h0, n0f.o(-1, -2));
                vsb vsbVar3 = new vsb(context);
                this.X = vsbVar3;
                kg0 M03 = svb.M0(true);
                mwb M5 = qwb.M(i);
                mwb M6 = qwb.M(i7);
                vsbVar3.setBackground(M03);
                qwb.j(vsbVar3, M03, M5, M6, null);
                this.X.a(fg6.M0(2131747138, null), fg6.M0(2131747137, null), tL_secureRequiredType2.translation_required);
                this.d0.addView(this.X, n0f.o(-1, -2));
                this.X.setOnClickListener(new j68(this, (byte) 3));
            }
            atb atbVar2 = new atb(context);
            this.o0 = atbVar2;
            qwb.Z(atbVar2, context, 2131231235, i5);
            this.o0.setText(fg6.M0(2131747164, null));
            this.d0.addView(this.o0, n0f.o(-1, -2));
            if (this.G.translation_required) {
                vj5 vj5Var3 = new vj5(context);
                this.k0 = vj5Var3;
                vj5Var3.setText(fg6.M0(2131747130, null));
                qwb.h(i, null, this.k0);
                this.d0.addView(this.k0, n0f.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.i0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.d0.addView(this.i0, n0f.o(-1, -2));
                iub iubVar = new iub(context);
                this.Y = iubVar;
                kg0 M04 = svb.M0(true);
                mwb M7 = qwb.M(i);
                mwb M8 = qwb.M(i7);
                iubVar.setBackground(M04);
                qwb.j(iubVar, M04, M7, M8, null);
                this.d0.addView(this.Y, n0f.o(-1, -2));
                this.Y.setOnClickListener(new j68(this, (byte) 4));
                atb atbVar3 = new atb(context);
                this.p0 = atbVar3;
                qwb.Z(atbVar3, context, 2131231235, i5);
                if (this.c != 0) {
                    String M05 = fg6.M0(2131747278, null);
                    this.B1 = M05;
                    str4 = M05;
                } else {
                    TLRPC.SecureValueType secureValueType = this.G.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
                        String M06 = fg6.M0(2131747288, null);
                        this.B1 = M06;
                        str4 = M06;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                        String M07 = fg6.M0(2131747291, null);
                        this.B1 = M07;
                        str4 = M07;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                        String M08 = fg6.M0(2131747293, null);
                        this.B1 = M08;
                        str4 = M08;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                        String M09 = fg6.M0(2131747294, null);
                        this.B1 = M09;
                        str4 = M09;
                    } else {
                        this.B1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap = this.y1;
                String str5 = str4;
                if (hashMap != null) {
                    String str6 = (String) hashMap.get("translation_all");
                    str5 = str4;
                    if (str6 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) this.B1);
                        spannableStringBuilder.setSpan(new lr4(svb.p7, null), 0, str6.length(), 33);
                        this.z1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.p0.setText(str5);
                this.d0.addView(this.p0, n0f.o(-1, -2));
            }
        } else {
            iub iubVar2 = new iub(context);
            this.s0 = iubVar2;
            kg0 M010 = svb.M0(true);
            i = svb.d6;
            mwb M9 = qwb.M(i);
            mwb M10 = qwb.M(svb.i6);
            iubVar2.setBackground(M010);
            qwb.j(iubVar2, M010, M9, M10, null);
            this.s0.b(fg6.M0(2131747145, null), false);
            this.d0.addView(this.s0, n0f.o(-1, -2));
            this.s0.setOnClickListener(new j68(this, (byte) 5));
            atb atbVar4 = new atb(context);
            this.o0 = atbVar4;
            qwb.Z(atbVar4, context, 2131231235, i5);
            this.o0.setText(fg6.M0(2131747144, null));
            this.d0.addView(this.o0, n0f.o(-1, -2));
        }
        vj5 vj5Var4 = new vj5(context);
        this.k0 = vj5Var4;
        if (this.w0) {
            vj5Var4.setText(fg6.M0(2131747253, null));
        } else {
            vj5Var4.setText(fg6.M0(2131747167, null));
        }
        qwb.h(i, null, this.k0);
        this.d0.addView(this.k0, n0f.o(-1, -2));
        int i8 = 7;
        if (this.G != null) {
            i2 = 9;
        } else {
            i2 = 7;
        }
        this.Z = new EditTextBoldCursor[i2];
        int i9 = 0;
        while (true) {
            HashMap hashMap2 = this.t1;
            if (i9 < i2) {
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.Z[i9] = editTextBoldCursor;
                r68 r68Var = new r68(context, editTextBoldCursor, (byte) 1);
                r68Var.setWillNotDraw(false);
                this.d0.addView(r68Var, n0f.o(i6, 64));
                int i10 = svb.d6;
                qwb.h(i10, nvbVar, r68Var);
                if (i9 == i2 - 1) {
                    View view = new View(context);
                    this.T = view;
                    qwb.h(i10, nvbVar, view);
                    this.d0.addView(this.T, n0f.o(i6, 6));
                }
                if (this.w0 && this.G != null && i9 < i8) {
                    r68Var.setVisibility(8);
                    View view2 = this.T;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
                this.Z[i9].setTag(Integer.valueOf(i9));
                this.Z[i9].setSupportRtlHint(true);
                this.Z[i9].setTextSize(1, 16.0f);
                qwb.A(this.Z[i9], svb.H6, null);
                EditTextBoldCursor editTextBoldCursor2 = this.Z[i9];
                int i11 = svb.G6;
                qwb.X(editTextBoldCursor2, i11, null);
                qwb.z(this.Z[i9], svb.L6, null);
                this.Z[i9].setTransformHintToHeader(true);
                this.Z[i9].setBackgroundDrawable(null);
                qwb.v(this.Z[i9], i11, null);
                this.Z[i9].setCursorSize(ul.M(20.0f));
                this.Z[i9].setCursorWidth(1.5f);
                qwb.F(this.Z[i9], svb.k6, svb.l6, svb.p7, null);
                if (i9 != 5 && i9 != 6) {
                    if (i9 != 3 && i9 != 8) {
                        EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
                        if (i9 == 4) {
                            editTextBoldCursorArr[i9].setOnTouchListener(new k68(this, (byte) 1));
                            this.Z[i9].setInputType(0);
                            this.Z[i9].setFocusable(false);
                        } else {
                            editTextBoldCursorArr[i9].setInputType(16385);
                            this.Z[i9].setImeOptions(268435461);
                        }
                    } else {
                        this.Z[i9].setOnTouchListener(new h8(this, context, (byte) 6));
                        this.Z[i9].setInputType(0);
                        this.Z[i9].setFocusable(false);
                    }
                } else {
                    this.Z[i9].setOnTouchListener(new k68(this, (byte) 0));
                    this.Z[i9].setInputType(0);
                }
                HashMap hashMap3 = this.u1;
                switch (i9) {
                    case 0:
                        boolean z2 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.Z;
                        if (z2) {
                            editTextBoldCursorArr2[i9].setHintText(fg6.M0(2131747176, null));
                        } else {
                            editTextBoldCursorArr2[i9].setHintText(fg6.M0(2131747179, null));
                        }
                        str2 = "first_name";
                        break;
                    case 1:
                        boolean z3 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.Z;
                        if (z3) {
                            editTextBoldCursorArr3[i9].setHintText(fg6.M0(2131747180, null));
                        } else {
                            editTextBoldCursorArr3[i9].setHintText(fg6.M0(2131747182, null));
                        }
                        str2 = "middle_name";
                        break;
                    case 2:
                        boolean z4 = tL_secureRequiredType2.native_names;
                        EditTextBoldCursor[] editTextBoldCursorArr4 = this.Z;
                        if (z4) {
                            editTextBoldCursorArr4[i9].setHintText(fg6.M0(2131747131, null));
                        } else {
                            editTextBoldCursorArr4[i9].setHintText(fg6.M0(2131747133, null));
                        }
                        str2 = "last_name";
                        break;
                    case 3:
                        this.Z[i9].setHintText(fg6.M0(2131747272, null));
                        str2 = "birth_date";
                        break;
                    case 4:
                        this.Z[i9].setHintText(fg6.M0(2131747241, null));
                        str2 = "gender";
                        break;
                    case 5:
                        this.Z[i9].setHintText(fg6.M0(2131747271, null));
                        str2 = "country_code";
                        break;
                    case 6:
                        this.Z[i9].setHintText(fg6.M0(2131747149, null));
                        str2 = "residence_country_code";
                        break;
                    case 7:
                        this.Z[i9].setHintText(fg6.M0(2131747252, null));
                        str3 = "document_no";
                        str2 = str3;
                        hashMap2 = hashMap3;
                        break;
                    case 8:
                        this.Z[i9].setHintText(fg6.M0(2131747245, null));
                        str3 = "expiry_date";
                        str2 = str3;
                        hashMap2 = hashMap3;
                        break;
                    default:
                        i9++;
                        i8 = 7;
                        i6 = -1;
                        nvbVar = null;
                }
                M1(hashMap2, this.Z[i9], str2);
                EditTextBoldCursor editTextBoldCursor3 = this.Z[i9];
                editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                if (i9 != 0 && i9 != 2 && i9 != 1) {
                    this.Z[i9].addTextChangedListener(new u68(this, editTextBoldCursor, str2, hashMap2));
                } else {
                    this.Z[i9].addTextChangedListener(new t68(this, editTextBoldCursor, str2, (byte) 1));
                }
                this.Z[i9].setPadding(0, 0, 0, 0);
                EditTextBoldCursor editTextBoldCursor4 = this.Z[i9];
                if (fg6.a0) {
                    i4 = 5;
                } else {
                    i4 = 3;
                }
                editTextBoldCursor4.setGravity(i4 | 16);
                r68Var.addView(this.Z[i9], n0f.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                this.Z[i9].setOnEditorActionListener(new h68(this, (byte) 1));
                i9++;
                i8 = 7;
                i6 = -1;
                nvbVar = null;
            } else {
                xja xjaVar = new xja(context, (to9) null);
                this.n0 = xjaVar;
                this.d0.addView(xjaVar, n0f.o(-1, -2));
                vj5 vj5Var5 = new vj5(context);
                this.k0 = vj5Var5;
                qwb.h(svb.d6, null, vj5Var5);
                this.d0.addView(this.k0, n0f.o(-1, -2));
                this.b0 = new EditTextBoldCursor[3];
                int i12 = 0;
                for (int i13 = 3; i12 < i13; i13 = 3) {
                    EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
                    this.b0[i12] = editTextBoldCursor5;
                    r68 r68Var2 = new r68(context, editTextBoldCursor5, (byte) 2);
                    r68Var2.setWillNotDraw(false);
                    this.d0.addView(r68Var2, n0f.o(-1, 64));
                    int i14 = svb.d6;
                    qwb.h(i14, null, r68Var2);
                    if (i12 == 2) {
                        View view3 = new View(context);
                        this.U = view3;
                        qwb.h(i14, null, view3);
                        this.d0.addView(this.U, n0f.o(-1, 6));
                    }
                    this.b0[i12].setTag(Integer.valueOf(i12));
                    this.b0[i12].setSupportRtlHint(true);
                    this.b0[i12].setTextSize(1, 16.0f);
                    qwb.A(this.b0[i12], svb.H6, null);
                    EditTextBoldCursor editTextBoldCursor6 = this.b0[i12];
                    int i15 = svb.G6;
                    qwb.X(editTextBoldCursor6, i15, null);
                    qwb.z(this.b0[i12], svb.L6, null);
                    this.b0[i12].setTransformHintToHeader(true);
                    this.b0[i12].setBackgroundDrawable(null);
                    qwb.v(this.b0[i12], i15, null);
                    this.b0[i12].setCursorSize(ul.M(20.0f));
                    this.b0[i12].setCursorWidth(1.5f);
                    qwb.F(this.b0[i12], svb.k6, svb.l6, svb.p7, null);
                    this.b0[i12].setInputType(16385);
                    this.b0[i12].setImeOptions(268435461);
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
                    M1(hashMap2, this.b0[i12], str);
                    EditTextBoldCursor editTextBoldCursor7 = this.b0[i12];
                    editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
                    if (i12 == 0 || i12 == 2 || i12 == 1) {
                        this.b0[i12].addTextChangedListener(new t68(this, editTextBoldCursor5, str, (byte) 2));
                    }
                    this.b0[i12].setPadding(0, 0, 0, 0);
                    EditTextBoldCursor editTextBoldCursor8 = this.b0[i12];
                    if (fg6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    editTextBoldCursor8.setGravity(i3 | 16);
                    r68Var2.addView(this.b0[i12], n0f.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.b0[i12].setOnEditorActionListener(new h68(this, (byte) 2));
                    i12++;
                }
                atb atbVar5 = new atb(context);
                this.r0 = atbVar5;
                this.d0.addView(atbVar5, n0f.o(-1, -2));
                int i16 = (this.c > 0L ? 1 : (this.c == 0L ? 0 : -1));
                TLRPC.TL_secureValue tL_secureValue = this.J;
                if (((i16 != 0 || this.G == null) && this.I != null && !this.w0) || tL_secureValue != null) {
                    if (tL_secureValue != null) {
                        K0(tL_secureValue.files);
                        TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                        if (secureFile instanceof TLRPC.TL_secureFile) {
                            J0((TLRPC.TL_secureFile) secureFile, 2);
                        }
                        TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                        if (secureFile2 instanceof TLRPC.TL_secureFile) {
                            J0((TLRPC.TL_secureFile) secureFile2, 3);
                        }
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            J0((TLRPC.TL_secureFile) secureFile3, 1);
                        }
                        M0(tL_secureValue.translation);
                    }
                    iub iubVar3 = new iub(context);
                    qwb.X(iubVar3.getTextView(), svb.p7, null);
                    kg0 M011 = svb.M0(true);
                    mwb M11 = qwb.M(svb.d6);
                    mwb M12 = qwb.M(svb.i6);
                    iubVar3.setBackground(M011);
                    qwb.j(iubVar3, M011, M11, M12, null);
                    if (this.G == null) {
                        iubVar3.b(fg6.M0(2131747262, null), false);
                    } else {
                        iubVar3.b(fg6.M0(2131747267, null), false);
                    }
                    this.d0.addView(iubVar3, n0f.o(-1, -2));
                    iubVar3.setOnClickListener(new j68(this, (byte) 1));
                    atb atbVar6 = this.r0;
                    int i17 = svb.b7;
                    qwb.Z(atbVar6, context, 2131231235, i17);
                    xja xjaVar2 = new xja(context, (to9) null);
                    this.m0 = xjaVar2;
                    qwb.Z(xjaVar2, context, 2131231236, i17);
                    this.d0.addView(this.m0, n0f.o(-1, -2));
                } else {
                    qwb.Z(this.r0, context, 2131231236, svb.b7);
                }
                T1();
                R0(false);
                return;
            }
        }
    }

    public final void Y0(android.content.Context r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.Y0(android.content.Context):void");
    }

    public final void Z0(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(fg6.M0(2131747163, null));
        this.Z0 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.V0.add(0, split[2]);
                this.W0.put(split[2], split[0]);
                this.X0.put(split[0], split[2]);
                if (split.length > 3) {
                    this.Y0.put(split[0], split[3]);
                }
                this.Z0.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            if4.g(e, true);
        }
        Collections.sort(this.V0, new va((byte) 9));
        String str3 = uic.h(this.currentAccount).f().phone;
        iub iubVar = new iub(context);
        qwb.X(iubVar.getTextView(), svb.q6, null);
        kg0 M0 = svb.M0(true);
        int i = svb.d6;
        mwb M = qwb.M(i);
        mwb M2 = qwb.M(svb.i6);
        iubVar.setBackground(M0);
        qwb.j(iubVar, M0, M, M2, null);
        iubVar.b(fg6.a0("PassportPhoneUseSame", null, 2131747159, ud8.g().f("+" + str3)), false);
        this.d0.addView(iubVar, n0f.o(-1, -2));
        iubVar.setOnClickListener(new j68(this, (byte) 16));
        atb atbVar = new atb(context);
        this.o0 = atbVar;
        qwb.Z(atbVar, context, 2131231236, svb.b7);
        this.o0.setText(fg6.M0(2131747157, null));
        this.d0.addView(this.o0, n0f.o(-1, -2));
        vj5 vj5Var = new vj5(context);
        this.k0 = vj5Var;
        vj5Var.setText(fg6.M0(2131747160, null));
        qwb.h(i, null, this.k0);
        this.d0.addView(this.k0, n0f.o(-1, -2));
        this.Z = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new pk5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = to9.j(context, 0);
                this.d0.addView(frameLayout, n0f.o(-1, 50));
                qwb.h(svb.d6, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.Z[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.d0.addView(frameLayout, n0f.o(-1, 50));
                qwb.h(svb.d6, null, frameLayout);
            }
            this.Z[i2].setTag(Integer.valueOf(i2));
            this.Z[i2].setTextSize(1, 16.0f);
            qwb.D(this.Z[i2], svb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.Z[i2];
            int i3 = svb.G6;
            qwb.X(editTextBoldCursor, i3, null);
            this.Z[i2].setBackgroundDrawable(null);
            qwb.v(this.Z[i2], i3, null);
            this.Z[i2].setCursorSize(ul.M(20.0f));
            this.Z[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.Z;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new k68(this, (byte) 3));
                this.Z[i2].setText(fg6.M0(2131752092, null));
                this.Z[i2].setInputType(0);
                this.Z[i2].setFocusable(false);
            } else {
                editTextBoldCursorArr2[i2].setInputType(3);
                EditTextBoldCursor[] editTextBoldCursorArr3 = this.Z;
                if (i2 == 2) {
                    editTextBoldCursorArr3[i2].setImeOptions(268435462);
                } else {
                    editTextBoldCursorArr3[i2].setImeOptions(268435461);
                }
            }
            EditTextBoldCursor editTextBoldCursor2 = this.Z[i2];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            int i4 = 5;
            if (i2 == 1) {
                TextView textView = new TextView(context);
                this.x0 = textView;
                textView.setText("+");
                qwb.X(this.x0, i3, null);
                this.x0.setTextSize(1, 16.0f);
                frameLayout.addView(this.x0, n0f.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.Z[i2].setPadding(ul.M(10.0f), 0, 0, 0);
                this.Z[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.Z[i2].setGravity(19);
                frameLayout.addView(this.Z[i2], n0f.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.Z[i2].addTextChangedListener(new d78(this, (byte) 1));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.Z;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.Z[i2].setGravity(19);
                    this.Z[i2].setHintText(null);
                    this.Z[i2].setHint(fg6.M0(2131747047, null));
                    frameLayout.addView(this.Z[i2], n0f.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.Z[i2].addTextChangedListener(new ul2(this, (byte) 3));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, ul.M(6.0f));
                    EditTextBoldCursor editTextBoldCursor3 = this.Z[i2];
                    if (!fg6.a0) {
                        i4 = 3;
                    }
                    editTextBoldCursor3.setGravity(i4);
                    frameLayout.addView(this.Z[i2], n0f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.Z[i2].setOnEditorActionListener(new h68(this, (byte) 0));
            if (i2 == 2) {
                this.Z[i2].setOnKeyListener(new y6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.l0.add(view);
                qwb.h(svb.d7, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.Z0.get(str)) != null && this.V0.indexOf(str2) != -1) {
                this.Z[1].setText((CharSequence) this.W0.get(str2));
            }
            atb atbVar2 = new atb(context);
            this.o0 = atbVar2;
            qwb.Z(atbVar2, context, 2131231236, svb.b7);
            this.o0.setText(fg6.M0(2131747161, null));
            this.d0.addView(this.o0, n0f.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.Z[1].setText((CharSequence) this.W0.get(str2));
        }
        atb atbVar22 = new atb(context);
        this.o0 = atbVar22;
        qwb.Z(atbVar22, context, 2131231236, svb.b7);
        this.o0.setText(fg6.M0(2131747161, null));
        this.d0.addView(this.o0, n0f.o(-1, -2));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.E7));
        hashSet.add(Integer.valueOf(svb.D7));
        hashSet.add(Integer.valueOf(svb.Bi));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final byte[] b1(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.f1, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(this.f1, 32, bArr4, 0, 16);
        byte[] bArr5 = new byte[32];
        System.arraycopy(this.d1, 0, bArr5, 0, 32);
        Utilities.b(bArr5, bArr3, bArr4, 0, 32, 0, 0);
        if (!S0(bArr5, null)) {
            return null;
        }
        byte[] r = Utilities.r(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(r, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(r, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void c1(final TLRPC.TL_secureRequiredType tL_secureRequiredType, final TLRPC.TL_secureRequiredType tL_secureRequiredType2, final ArrayList arrayList, final boolean z, final i68 i68Var, final l68 l68Var, final boolean z2) {
        if (tL_secureRequiredType == null) {
            return;
        }
        TL_account.deleteSecureValue deletesecurevalue = new TL_account.deleteSecureValue();
        if (z2 && tL_secureRequiredType2 != null) {
            deletesecurevalue.types.add(tL_secureRequiredType2.type);
        } else {
            if (z) {
                deletesecurevalue.types.add(tL_secureRequiredType.type);
            }
            if (tL_secureRequiredType2 != null) {
                deletesecurevalue.types.add(tL_secureRequiredType2.type);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deletesecurevalue, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ul.e3(new ud7(r78.this, tL_error, l68Var, z2, tL_secureRequiredType2, tL_secureRequiredType, z, arrayList, i68Var));
            }
        });
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.createView(android.content.Context):android.view.View");
    }

    public final vn2 d1(byte[] bArr) {
        byte[] j1 = j1();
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
        byte[] o = Utilities.o(length, bArr3);
        byte[] r = Utilities.r(j1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(r, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(r, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.f1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.f1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.d1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] r2 = Utilities.r(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(r2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(r2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(j1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        vn2 vn2Var = new vn2((byte) 8, false);
        vn2Var.d = bArr3;
        vn2Var.b = bArr11;
        vn2Var.e = o;
        vn2Var.c = j1;
        vn2Var.f = new s5a(bArr4, bArr5);
        return vn2Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        p78 p78Var;
        t7 t7Var;
        if (i == yt7.W1) {
            String str = (String) objArr[0];
            HashMap hashMap = this.p1;
            r5a r5aVar = (r5a) hashMap.get(str);
            if (r5aVar != null) {
                r5aVar.d = (TLRPC.TL_inputFile) objArr[1];
                hashMap.remove(str);
                if (hashMap.isEmpty() && (t7Var = this.M) != null) {
                    t7Var.setEnabled(true);
                    this.M.setAlpha(1.0f);
                }
                HashMap hashMap2 = this.o1;
                if (hashMap2 != null && (p78Var = (p78) hashMap2.get(r5aVar)) != null) {
                    p78Var.a(true);
                }
                HashMap hashMap3 = this.z1;
                if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                    hashMap3.remove("error_document_all");
                    T0(false);
                }
                byte b = r5aVar.i;
                if (b == 0) {
                    if (this.o0 != null && !TextUtils.isEmpty(this.A1)) {
                        this.o0.setText(this.A1);
                    }
                    hashMap3.remove("files_all");
                } else if (b == 4) {
                    if (this.p0 != null && !TextUtils.isEmpty(this.B1)) {
                        this.p0.setText(this.B1);
                    }
                    hashMap3.remove("translation_all");
                }
            }
        } else if (i != yt7.X1 && i == yt7.r0) {
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.Z[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    TL_account.TL_password tL_password = new TL_account.TL_password();
                    this.K = tL_password;
                    tL_password.current_algo = (TLRPC.PasswordKdfAlgo) objArr[1];
                    tL_password.new_secure_algo = (TLRPC.SecurePasswordKdfAlgo) objArr[2];
                    tL_password.secure_random = (byte[]) objArr[3];
                    tL_password.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    TL_account.Password password = this.K;
                    password.hint = (String) objArr[5];
                    password.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    password.srp_B = bArr;
                    Utilities.b.nextBytes(bArr);
                    EditTextBoldCursor editTextBoldCursor2 = this.Z[0];
                    if (editTextBoldCursor2 != null && editTextBoldCursor2.length() > 0) {
                        this.O0 = (byte) 2;
                    }
                }
            } else {
                this.K = null;
                z1();
            }
            V1();
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        b32 b32Var = this.S0;
        if (b32Var != null && this.visibleDialog == b32Var) {
            b32Var.p1.p0(false);
            this.S0.d();
            this.S0.p1.v0(true);
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.S0 && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e1(Bundle bundle, TLRPC.TL_auth_sentCode tL_auth_sentCode, boolean z) {
        bundle.putString("phoneHash", tL_auth_sentCode.phone_code_hash);
        TLRPC.auth_CodeType auth_codetype = tL_auth_sentCode.next_type;
        if (auth_codetype instanceof TLRPC.TL_auth_codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeSms) {
            bundle.putInt("nextType", 2);
        }
        int i = tL_auth_sentCode.timeout;
        if (i == 0) {
            i = 60;
            tL_auth_sentCode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt("type", 4);
            bundle.putInt("length", tL_auth_sentCode.type.length);
            N1(bundle, 2, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt("type", 3);
            bundle.putString("pattern", tL_auth_sentCode.type.pattern);
            N1(bundle, 1, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSms) {
            bundle.putInt("type", 2);
            bundle.putInt("length", tL_auth_sentCode.type.length);
            N1(bundle, 0, z);
        }
    }

    public final String f1() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            sb.append((CharSequence) editTextBoldCursorArr[i].getText());
            sb.append(",");
            i++;
        }
        if (this.b0 != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.b0;
                if (i2 >= editTextBoldCursorArr2.length) {
                    break;
                }
                sb.append((CharSequence) editTextBoldCursorArr2[i2].getText());
                sb.append(",");
                i2++;
            }
        }
        ArrayList arrayList = this.j1;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(((r5a) arrayList.get(i3)).b.id);
        }
        r5a r5aVar = this.m1;
        if (r5aVar != null) {
            sb.append(r5aVar.b.id);
        }
        r5a r5aVar2 = this.n1;
        if (r5aVar2 != null) {
            sb.append(r5aVar2.b.id);
        }
        r5a r5aVar3 = this.k1;
        if (r5aVar3 != null) {
            sb.append(r5aVar3.b.id);
        }
        ArrayList arrayList2 = this.l1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((r5a) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.c0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        arrayList.add(new swb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.C8));
        arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.l0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new swb((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d7));
            i2++;
        }
        for (Map.Entry entry : this.o1.entrySet()) {
            arrayList.add(new swb((p78) entry.getValue(), 268435456, new Class[]{p78.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        }
        int i3 = svb.d6;
        arrayList.add(new swb(this.d0, 268435456, new Class[]{vsb.class}, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.d0, 268435456, new Class[]{iub.class}, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.d0, 268435456, new Class[]{q78.class}, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        if (this.Z != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new swb((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
                arrayList.add(new swb(this.Z[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.L6));
                arrayList.add(new swb(this.Z[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
                arrayList.add(new swb(this.Z[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
                arrayList.add(new swb(this.Z[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.p7));
                i4++;
            }
        } else {
            arrayList.add(new swb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
            arrayList.add(new swb((View) null, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.H6));
            arrayList.add(new swb((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.L6));
            arrayList.add(new swb((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
            arrayList.add(new swb((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
            arrayList.add(new swb((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.p7));
        }
        if (this.b0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.b0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new swb((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
                arrayList.add(new swb(this.b0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.L6));
                arrayList.add(new swb(this.b0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.k6));
                arrayList.add(new swb(this.b0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l6));
                arrayList.add(new swb(this.b0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.p7));
                i++;
            }
        }
        arrayList.add(new swb(this.G0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(this.R, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.gi));
        arrayList.add(new swb(this.R, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.hi));
        return arrayList;
    }

    public final TLRPC.TL_secureValue l1(TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        String[] strArr;
        if (tL_secureRequiredType != null) {
            int size = this.E.values.size();
            for (int i = 0; i < size; i++) {
                TLRPC.TL_secureValue tL_secureValue = this.E.values.get(i);
                if (tL_secureRequiredType.type.getClass() == tL_secureValue.type.getClass()) {
                    if (z) {
                        if (!tL_secureRequiredType.selfie_required || (tL_secureValue.selfie instanceof TLRPC.TL_secureFile)) {
                            if (!tL_secureRequiredType.translation_required || !tL_secureValue.translation.isEmpty()) {
                                if (!n1(tL_secureRequiredType.type) || !tL_secureValue.files.isEmpty()) {
                                    if (!o1(tL_secureRequiredType.type) || (tL_secureValue.front_side instanceof TLRPC.TL_secureFile)) {
                                        TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
                                        if ((!(secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) && !(secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard)) || (tL_secureValue.reverse_side instanceof TLRPC.TL_secureFile)) {
                                            if (!(secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                                                if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                                                    strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                                                }
                                            } else {
                                                strArr = tL_secureRequiredType.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                                            }
                                            try {
                                                TLRPC.TL_secureData tL_secureData = tL_secureValue.data;
                                                JSONObject jSONObject = new JSONObject(a1(tL_secureData.data, b1(tL_secureData.secret, tL_secureData.data_hash), tL_secureValue.data.data_hash));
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
                    return tL_secureValue;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean m1(Class cls) {
        int size = this.E.values.size();
        for (int i = 0; i < size; i++) {
            if (this.E.values.get(i).type.getClass() == cls) {
                return false;
            }
        }
        return true;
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
                        J1(arrayList);
                        return;
                    } else if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), fg6.M0(2131743430, null), 0).show();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            V0();
            b32 b32Var = this.S0;
            if (b32Var != null) {
                b32Var.p1.z0(i, intent, this.R0);
            }
            this.R0 = null;
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        int i = this.b;
        if (i == 7) {
            if (z) {
                byte b = this.J1;
                qua[] quaVarArr = this.K1;
                quaVarArr[b].c(true);
                for (qua quaVar : quaVarArr) {
                    if (quaVar != null) {
                        quaVar.f();
                    }
                }
            }
        } else if (i != 0 && i != 5) {
            if (i == 1 || i == 2) {
                return !O0(z);
            }
        } else if (z) {
            N0(false);
        }
        return true;
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        if (this.b == 3 && dialog == this.M1) {
            ArrayList arrayList = this.N1;
            if (!arrayList.isEmpty()) {
                getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.W1);
        yt7.f(this.currentAccount).b(this, yt7.X1);
        yt7.f(this.currentAccount).b(this, yt7.r0);
        yt7.f(this.currentAccount).b(this, yt7.t0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.W1);
        yt7.f(this.currentAccount).n(this, yt7.X1);
        yt7.f(this.currentAccount).n(this, yt7.r0);
        yt7.f(this.currentAccount).n(this, yt7.t0);
        int i = 0;
        N0(false);
        b32 b32Var = this.S0;
        if (b32Var != null) {
            b32Var.d();
            this.S0.C0();
        }
        if (this.b == 7) {
            while (true) {
                qua[] quaVarArr = this.K1;
                if (i >= quaVarArr.length) {
                    break;
                }
                qua quaVar = quaVarArr[i];
                if (quaVar != null) {
                    quaVar.f();
                }
                i++;
            }
            wd wdVar = this.L1;
            if (wdVar != null) {
                try {
                    wdVar.dismiss();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                this.L1 = null;
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        b32 b32Var = this.S0;
        if (b32Var != null) {
            b32Var.F0();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        b32 b32Var;
        iub iubVar;
        int i2 = this.b;
        if ((i2 == 1 || i2 == 2) && (b32Var = this.S0) != null) {
            if (i == 17) {
                b32Var.p1.j0(false);
            } else if (i == 21) {
                if (getParentActivity() != null && iArr != null && iArr.length != 0 && iArr[0] != 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fg6.M0(2131689472, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131746987, null);
                    alertDialog$Builder.g(fg6.M0(2131746975, null), new l68(this, (byte) 0));
                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    alertDialog$Builder.o();
                }
            } else if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
                I1(0);
            } else if (i == 22 && iArr != null && iArr.length > 0 && iArr[0] == 0 && (iubVar = this.s0) != null) {
                iubVar.callOnClick();
            }
        } else if (i2 == 3 && i == 6) {
            R1(false, this.F1, this.G1, this.H1, this.I1);
        }
    }

    @Override
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        ViewGroup viewGroup;
        super.onResume();
        b32 b32Var = this.S0;
        if (b32Var != null) {
            b32Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.a0) != null && (viewGroup = viewGroupArr[0]) != null && viewGroup.getVisibility() == 0) {
            this.Z[0].requestFocus();
            ul.G3(this.Z[0]);
            ul.f3(new i68(this, (byte) 0), 200L);
        }
        ul.X2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        boolean z;
        try {
            ScrollView scrollView = this.c0;
            boolean z2 = false;
            if (scrollView != null) {
                ul.w3(scrollView, svb.x0(null, svb.s8, false));
            }
            int i = this.b;
            if (i != 2 && i != 1) {
                z = false;
            } else {
                z = true;
            }
            int x0 = svb.x0(null, svb.k6, false);
            int x02 = svb.x0(null, svb.l6, false);
            int x03 = svb.x0(null, svb.p7, false);
            if (z && (x0 != this.O1 || x02 != this.P1 || x03 != this.Q1)) {
                z2 = true;
            }
            S1(this.Z, z, z2);
            S1(this.b0, z, z2);
            if (z2) {
                this.O1 = x0;
                this.P1 = x02;
                this.Q1 = x03;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.i1 != null) {
            ul.e3(new i68(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.a0[0].getVisibility() == 0) {
                    this.Z[0].requestFocus();
                    ul.G3(this.Z[0]);
                }
                if (this.O0 == 2) {
                    E1(false);
                }
            }
        } else if (i == 7) {
            if (z) {
                this.K1[this.J1].j();
            }
        } else if (i == 4) {
            if (z) {
                this.Z[0].requestFocus();
                ul.G3(this.Z[0]);
            }
        } else if (i == 6) {
            if (z) {
                this.Z[0].requestFocus();
                ul.G3(this.Z[0]);
            }
        } else if (i != 2 && i != 1) {
        } else {
            V0();
        }
    }

    public final void p1(r5a r5aVar, int i, p78 p78Var, String str) {
        String str2 = r5aVar.c;
        this.o1.remove(r5aVar);
        if (i == 1) {
            this.k1 = null;
            this.h0.removeView(p78Var);
        } else if (i == 4) {
            this.l1.remove(r5aVar);
            this.i0.removeView(p78Var);
        } else if (i == 2) {
            this.m1 = null;
            this.f0.removeView(p78Var);
        } else if (i == 3) {
            this.n1 = null;
            this.g0.removeView(p78Var);
        } else {
            this.j1.remove(r5aVar);
            this.e0.removeView(p78Var);
        }
        HashMap hashMap = this.y1;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.z1;
        if (hashMap2 != null) {
            hashMap2.remove(str);
        }
        W1(i);
        if (str2 != null) {
            HashMap hashMap3 = this.p1;
            if (hashMap3.remove(str2) != null) {
                if (hashMap3.isEmpty()) {
                    this.M.setEnabled(true);
                    this.M.setAlpha(1.0f);
                }
                df4.H(this.currentAccount).b(str2, false);
            }
        }
    }

    public final void q1() {
        TL_account.deleteSecureValue deletesecurevalue = new TL_account.deleteSecureValue();
        for (int i = 0; i < this.E.values.size(); i++) {
            deletesecurevalue.types.add(this.E.values.get(i).type);
        }
        B1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deletesecurevalue, new m68(this, (byte) 2));
    }

    public final void r1() {
        q11.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(uic.h(this.currentAccount).d()));
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        this.R0 = bundle.getString("path");
    }

    public final void s1() {
        if (this.K.has_recovery) {
            B1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new m68(this, (byte) 0), 10), this.classGuid);
        } else if (getParentActivity() == null) {
        } else {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            alertDialog$Builder.g(fg6.M0(2131745742, null), new l68(this, (byte) 4));
            String M0 = fg6.M0(2131745743, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131745745, null);
            showDialog(wdVar);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.R0;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final void t1() {
        lfc lfcVar = new lfc(this.currentAccount, 0, this.K);
        lfcVar.Z = true;
        presentFragment(lfcVar);
    }

    public final void u1(TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery) {
        TL_account.Password password = this.K;
        password.email_unconfirmed_pattern = tL_auth_passwordRecovery.email_pattern;
        presentFragment(new lfc(this.currentAccount, 4, password));
    }

    public final void v1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.E.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.SecureRequiredType secureRequiredType = this.E.required_types.get(i3);
            if (secureRequiredType instanceof TLRPC.TL_secureRequiredType) {
                tL_secureRequiredType = (TLRPC.TL_secureRequiredType) secureRequiredType;
            } else {
                if (secureRequiredType instanceof TLRPC.TL_secureRequiredTypeOneOf) {
                    TLRPC.TL_secureRequiredTypeOneOf tL_secureRequiredTypeOneOf = (TLRPC.TL_secureRequiredTypeOneOf) secureRequiredType;
                    if (tL_secureRequiredTypeOneOf.types.isEmpty()) {
                        continue;
                    } else {
                        TLRPC.SecureRequiredType secureRequiredType2 = tL_secureRequiredTypeOneOf.types.get(0);
                        if (secureRequiredType2 instanceof TLRPC.TL_secureRequiredType) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) secureRequiredType2;
                            int size2 = tL_secureRequiredTypeOneOf.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size2) {
                                    TLRPC.SecureRequiredType secureRequiredType3 = tL_secureRequiredTypeOneOf.types.get(i4);
                                    if (secureRequiredType3 instanceof TLRPC.TL_secureRequiredType) {
                                        TLRPC.TL_secureRequiredType tL_secureRequiredType5 = (TLRPC.TL_secureRequiredType) secureRequiredType3;
                                        if (l1(tL_secureRequiredType5, true) != null) {
                                            tL_secureRequiredType = tL_secureRequiredType5;
                                            break;
                                        }
                                    }
                                    i4++;
                                } else {
                                    tL_secureRequiredType = tL_secureRequiredType4;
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
            TLRPC.TL_secureValue l1 = l1(tL_secureRequiredType, true);
            HashMap hashMap = this.s1;
            HashMap hashMap2 = this.r1;
            if (l1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                q78 q78Var = (q78) hashMap2.get(tL_secureRequiredType);
                if (q78Var == null && (tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    q78Var = (q78) hashMap2.get(tL_secureRequiredType2);
                }
                ul.B3(q78Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.v1.get(i1(tL_secureRequiredType.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                q78 q78Var2 = (q78) hashMap2.get(tL_secureRequiredType);
                if (q78Var2 == null && (tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    q78Var2 = (q78) hashMap2.get(tL_secureRequiredType3);
                }
                ul.B3(q78Var2);
                return;
            }
            boolean z = tL_secureRequiredType.selfie_required;
            boolean z2 = tL_secureRequiredType.translation_required;
            ?? obj = new Object();
            obj.a = l1;
            obj.b = z;
            obj.c = z2;
            arrayList2.add(obj);
        }
        Q1(false, true);
        TL_account.acceptAuthorization acceptauthorization = new TL_account.acceptAuthorization();
        acceptauthorization.bot_id = this.c;
        acceptauthorization.scope = this.h;
        String str = this.r;
        acceptauthorization.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            w68 w68Var = (w68) arrayList2.get(i5);
            TLRPC.TL_secureValue tL_secureValue = w68Var.a;
            JSONObject jSONObject2 = new JSONObject();
            TLRPC.SecurePlainData securePlainData = tL_secureValue.plain_data;
            if (securePlainData != null) {
                if (securePlainData instanceof TLRPC.TL_securePlainEmail) {
                    TLRPC.TL_securePlainEmail tL_securePlainEmail = (TLRPC.TL_securePlainEmail) securePlainData;
                } else if (securePlainData instanceof TLRPC.TL_securePlainPhone) {
                    TLRPC.TL_securePlainPhone tL_securePlainPhone = (TLRPC.TL_securePlainPhone) securePlainData;
                }
            } else {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    TLRPC.TL_secureData tL_secureData = tL_secureValue.data;
                    if (tL_secureData != null) {
                        byte[] b1 = b1(tL_secureData.secret, tL_secureData.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(tL_secureValue.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(b1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (!tL_secureValue.files.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = tL_secureValue.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) tL_secureValue.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] b12 = b1(tL_secureFile.secret, tL_secureFile.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(tL_secureFile.file_hash, 2));
                                    jSONObject4.put("secret", Base64.encodeToString(b12, 2));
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
                    TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                    if (secureFile instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile;
                        byte[] b13 = b1(tL_secureFile2.secret, tL_secureFile2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(tL_secureFile2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(b13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile2;
                        byte[] b14 = b1(tL_secureFile3.secret, tL_secureFile3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(tL_secureFile3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(b14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (w68Var.b) {
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile3;
                            byte[] b15 = b1(tL_secureFile4.secret, tL_secureFile4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(tL_secureFile4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(b15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (w68Var.c && !tL_secureValue.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = tL_secureValue.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) tL_secureValue.translation.get(i8);
                            byte[] b16 = b1(tL_secureFile5.secret, tL_secureFile5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(tL_secureFile5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(b16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(i1(tL_secureValue.type), jSONObject3);
                } catch (Exception unused4) {
                }
                TLRPC.TL_secureValueHash tL_secureValueHash = new TLRPC.TL_secureValueHash();
                tL_secureValueHash.type = tL_secureValue.type;
                tL_secureValueHash.hash = tL_secureValue.hash;
                acceptauthorization.value_hashes.add(tL_secureValueHash);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            TLRPC.TL_secureValueHash tL_secureValueHash2 = new TLRPC.TL_secureValueHash();
            tL_secureValueHash2.type = tL_secureValue.type;
            tL_secureValueHash2.hash = tL_secureValue.hash;
            acceptauthorization.value_hashes.add(tL_secureValueHash2);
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
        vn2 d1 = d1(ul.i1(jSONObject9.toString()));
        TLRPC.TL_secureCredentialsEncrypted tL_secureCredentialsEncrypted = new TLRPC.TL_secureCredentialsEncrypted();
        acceptauthorization.credentials = tL_secureCredentialsEncrypted;
        tL_secureCredentialsEncrypted.hash = (byte[]) d1.e;
        tL_secureCredentialsEncrypted.data = (byte[]) d1.d;
        try {
            String replace = str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "");
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(replace, 0))));
            acceptauthorization.credentials.secret = cipher.doFinal((byte[]) d1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            if4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(acceptauthorization, new m68(this, b)), this.classGuid);
    }

    public final void w1(java.lang.String r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r78.w1(java.lang.String, boolean):void");
    }

    public final void x1(r5a r5aVar, int i) {
        String str = r5aVar.c;
        byte b = this.T0;
        HashMap hashMap = this.o1;
        if (b == 1) {
            r5a r5aVar2 = this.k1;
            if (r5aVar2 != null) {
                p78 p78Var = (p78) hashMap.remove(r5aVar2);
                if (p78Var != null) {
                    this.h0.removeView(p78Var);
                }
                this.k1 = null;
            }
        } else if (b == 4) {
            if (this.l1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            r5a r5aVar3 = this.m1;
            if (r5aVar3 != null) {
                p78 p78Var2 = (p78) hashMap.remove(r5aVar3);
                if (p78Var2 != null) {
                    this.f0.removeView(p78Var2);
                }
                this.m1 = null;
            }
        } else if (b == 3) {
            r5a r5aVar4 = this.n1;
            if (r5aVar4 != null) {
                p78 p78Var3 = (p78) hashMap.remove(r5aVar4);
                if (p78Var3 != null) {
                    this.g0.removeView(p78Var3);
                }
                this.n1 = null;
            }
        } else if (b == 0 && this.j1.size() >= 20) {
            return;
        }
        this.p1.put(str, r5aVar);
        this.M.setEnabled(false);
        this.M.setAlpha(0.5f);
        df4.H(this.currentAccount).j0(false, 16777216, str, true);
        I0(r5aVar, i);
        W1(i);
    }

    public final void y1(TLRPC.TL_error tL_error, String str, z68 z68Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        if (tL_error == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("phone", str);
            r78 r78Var = new r78(7, this.E, this.K, this.F, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
            r78Var.currentAccount = this.currentAccount;
            r78Var.f1 = this.f1;
            r78Var.d1 = this.d1;
            r78Var.C1 = z68Var;
            r78Var.L = (TLRPC.TL_auth_sentCode) tLObject;
            presentFragment(r78Var, true);
            return;
        }
        xj.c0(this.currentAccount, tL_error, this, sendverifyphonecode, str);
    }

    public final void z1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new m68(this, (byte) 3)), this.classGuid);
    }

    public r78(int i, TL_account.authorizationForm authorizationform, TL_account.Password password, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureValue tL_secureValue, TLRPC.TL_secureRequiredType tL_secureRequiredType2, TLRPC.TL_secureValue tL_secureValue2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        this.y = new int[3];
        this.l0 = new ArrayList();
        this.u0 = new boolean[3];
        this.v0 = true;
        this.V0 = new ArrayList();
        this.W0 = new HashMap();
        this.X0 = new HashMap();
        this.Y0 = new HashMap();
        this.j1 = new ArrayList();
        this.l1 = new ArrayList();
        this.o1 = new HashMap();
        this.p1 = new HashMap();
        this.q1 = new HashMap();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.v1 = new HashMap();
        this.w1 = new HashMap();
        this.z1 = new HashMap();
        this.E1 = new v68(this);
        this.b = i;
        this.E = authorizationform;
        this.F = tL_secureRequiredType;
        if (tL_secureRequiredType != null) {
            this.v0 = tL_secureRequiredType.native_names;
        }
        this.I = tL_secureValue;
        this.G = tL_secureRequiredType2;
        this.J = tL_secureValue2;
        this.K = password;
        this.t1 = hashMap;
        this.u1 = hashMap2;
        if (i == 3) {
            this.N1 = new ArrayList();
        } else if (i == 7) {
            this.K1 = new qua[3];
        }
        if (hashMap == null) {
            this.t1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.u1 = new HashMap();
        }
        if (i == 5) {
            if (uic.h(this.currentAccount).k0 != null && uic.h(this.currentAccount).l0 != null) {
                this.O0 = (byte) 1;
                this.P0 = uic.h(this.currentAccount).k0;
                this.Q0 = uic.h(this.currentAccount).l0;
            }
            TL_account.Password password2 = this.K;
            if (password2 == null) {
                z1();
            } else {
                TwoStepVerificationActivity.f0(password2);
                if (this.O0 == 1) {
                    E1(true);
                }
            }
            if (fma.f0 == null) {
                TLRPC.TL_help_getPassportConfig tL_help_getPassportConfig = new TLRPC.TL_help_getPassportConfig();
                tL_help_getPassportConfig.hash = fma.g0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_help_getPassportConfig, new sg2((byte) 3));
            }
        }
    }
}
