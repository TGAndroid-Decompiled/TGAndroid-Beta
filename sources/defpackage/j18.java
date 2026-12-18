package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.webkit.WebView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class j18 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public j18(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        String G;
        boolean z;
        boolean z2;
        TLRPC.Chat M0;
        int i5;
        int i6;
        String M02;
        String a0;
        w41 Q;
        String str;
        ki8 ki8Var;
        ki8 ki8Var2;
        String str2 = "";
        long j3 = 0;
        int i7 = 0;
        switch (this.a) {
            case 0:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 1:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                        return;
                    }
                }
                return;
            case 3:
                t38 t38Var = (t38) this.b;
                if (t38Var.s.remove((String) this.c)) {
                    t38Var.Z(true);
                    return;
                }
                return;
            case 4:
                ((l59) this.b).accept((HashSet) this.c);
                return;
            case 5:
                t38 t38Var2 = (t38) this.b;
                cu6 cu6Var = (cu6) this.c;
                ArrayList arrayList = t38Var2.b;
                ArrayList arrayList2 = t38Var2.a;
                int m = cu6Var.m();
                int i8 = 0;
                boolean z3 = false;
                while (i8 < m) {
                    cu6Var.j(i8);
                    ArrayList arrayList3 = (ArrayList) cu6Var.n(i8);
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size) {
                            ug7 ug7Var = (ug7) arrayList3.get(i9);
                            j = j3;
                            boolean z4 = ug7Var.J;
                            TLRPC.Message message = ug7Var.k;
                            if (z4) {
                                j2 = ug7.B0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                if (j4 != j) {
                                    j2 = -j4;
                                } else {
                                    j2 = j;
                                }
                            }
                            SparseArray sparseArray = (SparseArray) t38Var2.c.f(j2);
                            if (sparseArray != null) {
                                ug7 ug7Var2 = (ug7) sparseArray.get(ug7Var.f1());
                                if (ug7Var2 != null && (ug7Var2.I || ug7Var2.J)) {
                                    ug7Var2 = null;
                                }
                                if (ug7Var2 != null) {
                                    sparseArray.put(ug7Var.f1(), ug7Var);
                                    int indexOf = arrayList2.indexOf(ug7Var2);
                                    if (indexOf >= 0) {
                                        arrayList2.set(indexOf, ug7Var);
                                    }
                                    int indexOf2 = arrayList.indexOf(ug7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList.set(indexOf2, ug7Var);
                                    }
                                    z3 = true;
                                }
                                i9++;
                                j3 = j;
                            }
                        } else {
                            j = j3;
                        }
                    }
                    i8++;
                    j3 = j;
                }
                if (z3) {
                    t38Var2.Z(false);
                    return;
                }
                return;
            case 6:
                ((NotificationsCustomSettingsActivity) this.b).u0((ArrayList) this.c);
                return;
            case 7:
                ((jz0[]) this.b)[0] = null;
                e58.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 8:
                ug7 ug7Var3 = (ug7) this.c;
                hb2 hb2Var = ((r58) this.b).a;
                if (hb2Var.getMessageObject() == ug7Var3) {
                    hb2Var.d0(ug7Var3, true);
                    hb2Var.requestLayout();
                    return;
                }
                return;
            case 9:
                d51.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 10:
                v58 v58Var = (v58) this.b;
                sw6 sw6Var = (sw6) this.c;
                v58Var.c = sw6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(sw6Var.b);
                sb.append(", ");
                v58Var.e = cyb.h(sb, ((long[]) sw6Var.d).length, " packs");
                v58Var.g0();
                return;
            case 11:
                v58 v58Var2 = (v58) this.b;
                File[] listFiles = ((xw6) this.c).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    while (i7 < length) {
                        File file2 = listFiles[i7];
                        if (file2.getName().endsWith(".bin") || file2.getName().contains(".mask")) {
                            file2.delete();
                            j3 = file2.length() + j3;
                        }
                        i7++;
                    }
                }
                cm.f3(new ju(v58Var2, j3, (byte) 23));
                return;
            case 12:
                ((w88) this.b).g0(((zqc) this.c).d);
                return;
            case 13:
                ic8 ic8Var = (ic8) this.b;
                View view = (View) this.c;
                if (view instanceof ca4) {
                    ca4 ca4Var = (ca4) view;
                    ca4Var.m();
                    ic8Var.x0(ca4Var, true);
                    return;
                }
                return;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, on6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                sc8 sc8Var = (sc8) this.b;
                sc8Var.v = true;
                RectF f = sc8Var.f();
                Object obj = sc8Var.a.b;
                sc8Var.w = new ty((ByteBuffer) sc8Var.h(sc8Var.f(), true, false, false).c, 0, f);
                sc8Var.a(false);
                ((iq9) this.c).run();
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                co2[] co2VarArr = ((PasscodeActivity) this.b).n.f;
                int length2 = co2VarArr.length;
                while (i7 < length2) {
                    co2VarArr[i7].E(0.0f);
                    i7++;
                }
                runnable.run();
                return;
            case 17:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((vd8) this.b).c;
                if (!passcodeActivity.H) {
                    i = 2131747259;
                } else {
                    i = 2131747260;
                }
                c8Var.setText(on6.M0(i, null));
                if (!passcodeActivity.H) {
                    i2 = 2131232290;
                } else {
                    i2 = 2131232308;
                }
                c8Var.setIcon(i2);
                passcodeActivity.F0();
                if (passcodeActivity.x0()) {
                    passcodeActivity.h.setInputType(524417);
                    cm.W3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 18:
                ((PasskeysActivity) this.b).g0((TL_account.Passkey) this.c);
                return;
            case 19:
                ((rvc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 20:
                lg8 lg8Var = (lg8) this.b;
                pu7 pu7Var = (pu7) this.c;
                int[] iArr = lg8Var.y;
                byte b = pu7Var.a;
                if (b == 2) {
                    if (!(lg8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = lg8Var.K.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    lg8Var.J = tL_secureRequiredType;
                                    lg8Var.b2();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(lg8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = lg8Var.K.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    lg8Var.J = tL_secureRequiredType2;
                                    lg8Var.b2();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(lg8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = lg8Var.K.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    lg8Var.J = tL_secureRequiredType3;
                                    lg8Var.b2();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(lg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = lg8Var.K.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) lg8Var.K.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                lg8Var.J = tL_secureRequiredType4;
                                lg8Var.b2();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(pu7Var.b)) {
                    lg8Var.c0[0].setText(pu7Var.b);
                }
                if (!TextUtils.isEmpty(pu7Var.d)) {
                    lg8Var.c0[1].setText(pu7Var.d);
                }
                if (!TextUtils.isEmpty(pu7Var.c)) {
                    lg8Var.c0[2].setText(pu7Var.c);
                }
                if (!TextUtils.isEmpty(pu7Var.e)) {
                    lg8Var.c0[7].setText(pu7Var.e);
                }
                int i14 = pu7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            lg8Var.x = "female";
                            lg8Var.c0[4].setText(on6.M0(2131747175, null));
                        }
                    } else {
                        lg8Var.x = "male";
                        lg8Var.c0[4].setText(on6.M0(2131747114, null));
                    }
                }
                if (!TextUtils.isEmpty(pu7Var.m)) {
                    String str3 = pu7Var.m;
                    lg8Var.s = str3;
                    String str4 = (String) lg8Var.c1.get(str3);
                    if (str4 != null) {
                        lg8Var.c0[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(pu7Var.l)) {
                    String str5 = pu7Var.l;
                    lg8Var.w = str5;
                    String str6 = (String) lg8Var.c1.get(str5);
                    if (str6 != null) {
                        lg8Var.c0[6].setText(str6);
                    }
                }
                int i15 = pu7Var.k;
                if (i15 > 0 && pu7Var.j > 0 && pu7Var.i > 0) {
                    lg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(pu7Var.j), Integer.valueOf(pu7Var.i)));
                }
                int i16 = pu7Var.h;
                if (i16 > 0 && (i3 = pu7Var.g) > 0 && (i4 = pu7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    lg8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(pu7Var.g), Integer.valueOf(pu7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                lg8Var.c0[8].setText(on6.M0(2131747100, null));
                return;
            case 21:
                lg8 lg8Var2 = (lg8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    lg8Var2.N = password;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        ek.u0(lg8Var2.getParentActivity(), on6.M0(2131743342, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.m0(lg8Var2.N);
                    lg8Var2.d2();
                    if (lg8Var2.d0[0].getVisibility() == 0) {
                        lg8Var2.c0[0].requestFocus();
                        cm.H3(lg8Var2.c0[0]);
                    }
                    if (lg8Var2.R0 == 1) {
                        lg8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                lg8 lg8Var3 = (lg8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    lg8Var3.j1 = true;
                    lg8Var3.V0(true);
                    lg8Var3.finishFragment();
                    return;
                }
                lg8Var3.Y1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ek.u0(lg8Var3.getParentActivity(), on6.M0(2131743342, null), true);
                    return;
                } else {
                    lg8Var3.X1(on6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 23:
                ((gg8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                return;
            case 24:
                ((p) this.b).R0(false);
                ((View) this.c).callOnClick();
                return;
            case 25:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.V0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        hh8 hh8Var = pVar.h0;
                        if (hh8Var != null) {
                            cm.r(hh8Var);
                            pVar.h0 = null;
                        }
                        pVar.p0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    a04 a04Var = pVar.W;
                    try {
                        a04Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    cm.D3(2.5f, a04Var, null);
                    a04 a04Var2 = pVar.W;
                    a04Var2.a.setText("");
                    a04Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = on6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = on6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.T0(on6.M0(2131689472, null), on6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    pVar.T0(on6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 26:
                ((p) this.b).D0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 27:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.L1;
                }
                if (parentActivity != null) {
                    pVar2.e1 = true;
                    pVar2.j1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar2.f1;
                    boolean z5 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    if (z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z5 && (ki8Var2 = pVar2.d1) != null) {
                        ki8Var2.c(1);
                    }
                    pVar2.p0();
                    if (z5 && (ki8Var = pVar2.d1) != null) {
                        ki8Var.c(pVar2.j1);
                    }
                    long m0 = pVar2.m0();
                    int i17 = (m0 > 0L ? 1 : (m0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = muc.l(pVar2.getMessagesController().X1(Long.valueOf(m0)));
                    } else if (i17 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-m0))) != null) {
                        str2 = M0.title;
                    }
                    long l0 = pVar2.l0();
                    if (z5) {
                        if (!z && !z2) {
                            i5 = 2131624237;
                        } else {
                            i5 = 2131624236;
                        }
                    } else {
                        i5 = 2131624134;
                    }
                    int i18 = i5;
                    if (!z5) {
                        M02 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744616;
                        } else if (z) {
                            i6 = 2131744624;
                        } else {
                            i6 = 2131744683;
                        }
                        M02 = on6.M0(i6, null);
                    }
                    if (z5) {
                        if (z2) {
                            a0 = on6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = on6.K(str, (int) l0, ',', str2);
                        }
                    } else {
                        a0 = on6.a0(null, null, 2131747007, pVar2.V0[0], pVar2.u0);
                    }
                    SpannableStringBuilder V2 = cm.V2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        d51 b0 = d51.b0(S);
                        if (i17 != 0 && M02 != null && !z2) {
                            Q = b0.L(i18, M02, V2, on6.M0(2131743071, null), new qb7((byte) 2, m0));
                        } else {
                            String str7 = M02;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, V2);
                            } else {
                                Q = b0.Q(i18, 36, V2);
                            }
                        }
                        w41 w41Var = Q;
                        w41Var.s = false;
                        w41Var.j = 5000;
                        if (messageArr[0] != null) {
                            fb3 fb3Var = new fb3(pVar2, w41Var, z, messageArr, (byte) 4);
                            a41 a41Var = w41Var.e;
                            if (a41Var != null) {
                                a41Var.setOnClickListener(fb3Var);
                            }
                        }
                        w41Var.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                yvc yvcVar = pVar3.h1;
                if (yvcVar != null) {
                    yvcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.R0(false);
                pVar3.D0 = true;
                pVar3.V0(true, true);
                s03 s03Var = pVar3.r;
                if (s03Var != null) {
                    s03Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().h4 = new by2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
                WebView webView = pVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar3.x;
                    String str8 = tL_payments_paymentVerificationNeeded.url;
                    pVar3.y = str8;
                    webView2.loadUrl(str8);
                }
                pVar3.e1 = true;
                pVar3.j1 = 3;
                ki8 ki8Var3 = pVar3.d1;
                if (ki8Var3 != null) {
                    ki8Var3.c(3);
                    return;
                }
                return;
            default:
                qj8 qj8Var = (qj8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                int size6 = arrayList4.size();
                while (i7 < size6) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    ep7 messagesController = qj8Var.getMessagesController();
                    messagesController.C4++;
                    messagesController.D4++;
                    qj8Var.getConnectionsManager().sendRequest((TL_account.updateColor) obj2, new pj7(messagesController, (byte) 26));
                }
                return;
        }
    }
}
