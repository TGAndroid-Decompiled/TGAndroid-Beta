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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class vn7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vn7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        d41 Y;
        v31 Q;
        int i;
        int i2;
        int i3;
        int i4;
        String G;
        boolean z;
        boolean z2;
        TLRPC.Chat N0;
        int i5;
        int i6;
        String M0;
        String a0;
        v31 Q2;
        String str;
        i58 i58Var;
        i58 i58Var2;
        long j3 = 0;
        String str2 = "";
        switch (this.a) {
            case 0:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", nd6.a0(null, null, 2131748838, "https://telegram.org/dl"));
                ((xn7) this.b).getContext().startActivity(intent);
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) this.c;
                ((xn7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.S2(user.id));
                    return;
                }
                return;
            case 2:
                ((i45) this.b).a((TLRPC.User) this.c);
                return;
            case 3:
                qo7 qo7Var = (qo7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = qo7Var.c;
                oo7[] oo7VarArr = qo7Var.b;
                HashSet hashSet = qo7Var.e;
                HashSet hashSet2 = qo7Var.d;
                if (!qo7Var.h) {
                    qo7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        qo7Var.r = true;
                        qo7.J0(oo7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!qo7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    qo7Var.K0(false);
                    qo7.J0(oo7VarArr[0]);
                    return;
                }
                return;
            case 4:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 5:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 6:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                        return;
                    }
                }
                return;
            case 7:
                nr7 nr7Var = (nr7) this.b;
                if (nr7Var.s.remove((String) this.c)) {
                    nr7Var.Z(true);
                    return;
                }
                return;
            case 8:
                ((is8) this.b).accept((HashSet) this.c);
                return;
            case 9:
                nr7 nr7Var2 = (nr7) this.b;
                zj6 zj6Var = (zj6) this.c;
                ArrayList arrayList2 = nr7Var2.b;
                ArrayList arrayList3 = nr7Var2.a;
                int m = zj6Var.m();
                int i7 = 0;
                boolean z3 = false;
                while (i7 < m) {
                    zj6Var.j(i7);
                    ArrayList arrayList4 = (ArrayList) zj6Var.n(i7);
                    int size = arrayList4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size) {
                            s67 s67Var = (s67) arrayList4.get(i8);
                            j = j3;
                            boolean z4 = s67Var.J;
                            TLRPC.Message message = s67Var.k;
                            if (z4) {
                                j2 = s67.B0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                if (j4 != j) {
                                    j2 = -j4;
                                } else {
                                    j2 = j;
                                }
                            }
                            SparseArray sparseArray = (SparseArray) nr7Var2.c.f(j2);
                            if (sparseArray != null) {
                                s67 s67Var2 = (s67) sparseArray.get(s67Var.e1());
                                if (s67Var2 != null && (s67Var2.I || s67Var2.J)) {
                                    s67Var2 = null;
                                }
                                if (s67Var2 != null) {
                                    sparseArray.put(s67Var.e1(), s67Var);
                                    int indexOf = arrayList3.indexOf(s67Var2);
                                    if (indexOf >= 0) {
                                        arrayList3.set(indexOf, s67Var);
                                    }
                                    int indexOf2 = arrayList2.indexOf(s67Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList2.set(indexOf2, s67Var);
                                    }
                                    z3 = true;
                                }
                                i8++;
                                j3 = j;
                            }
                        } else {
                            j = j3;
                        }
                    }
                    i7++;
                    j3 = j;
                }
                if (z3) {
                    nr7Var2.Z(false);
                    return;
                }
                return;
            case 10:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
            case 11:
                ((my0[]) this.b)[0] = null;
                zs7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 12:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str3 = (String) this.c;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Y = d41.b0(S2);
                } else {
                    Y = d41.Y();
                }
                TLRPC.Document document = starGift.getDocument();
                if (document != null) {
                    Q = Y.q(document, str3);
                } else {
                    Q = Y.Q(2131623990, 36, str3);
                }
                Q.u = true;
                Q.j();
                return;
            case 13:
                ((aw7) this.b).Z(((ebc) this.c).d);
                return;
            case 14:
                mz7 mz7Var = (mz7) this.b;
                View view = (View) this.c;
                if (view instanceof m54) {
                    m54 m54Var = (m54) view;
                    m54Var.m();
                    mz7Var.C0(m54Var, true);
                    return;
                }
                return;
            case 15:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, nd6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 16:
                wz7 wz7Var = (wz7) this.b;
                wz7Var.v = true;
                RectF f = wz7Var.f();
                Object obj = wz7Var.a.b;
                wz7Var.w = new ry((ByteBuffer) wz7Var.h(wz7Var.f(), true, false, false).c, 0, f);
                wz7Var.a(false);
                ((cd9) this.c).run();
                return;
            case 17:
                Runnable runnable = (Runnable) this.c;
                for (vl2 vl2Var : ((PasscodeActivity) this.b).n.f) {
                    vl2Var.D(0.0f);
                }
                runnable.run();
                return;
            case 18:
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((y08) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747348;
                } else {
                    i = 2131747349;
                }
                a8Var.setText(nd6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232282;
                } else {
                    i2 = 2131232300;
                }
                a8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    hm.T3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 19:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 20:
                ((kfc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 21:
                j38 j38Var = (j38) this.b;
                jk7 jk7Var = (jk7) this.c;
                int[] iArr = j38Var.y;
                byte b = jk7Var.a;
                if (b == 2) {
                    if (!(j38Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = j38Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) j38Var.H.get(i9);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    j38Var.G = tL_secureRequiredType;
                                    j38Var.T1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(j38Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = j38Var.H.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) j38Var.H.get(i10);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    j38Var.G = tL_secureRequiredType2;
                                    j38Var.T1();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(j38Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = j38Var.H.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) j38Var.H.get(i11);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    j38Var.G = tL_secureRequiredType3;
                                    j38Var.T1();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(j38Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = j38Var.H.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) j38Var.H.get(i12);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                j38Var.G = tL_secureRequiredType4;
                                j38Var.T1();
                            } else {
                                i12++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.b)) {
                    j38Var.Z[0].setText(jk7Var.b);
                }
                if (!TextUtils.isEmpty(jk7Var.d)) {
                    j38Var.Z[1].setText(jk7Var.d);
                }
                if (!TextUtils.isEmpty(jk7Var.c)) {
                    j38Var.Z[2].setText(jk7Var.c);
                }
                if (!TextUtils.isEmpty(jk7Var.e)) {
                    j38Var.Z[7].setText(jk7Var.e);
                }
                int i13 = jk7Var.n;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            j38Var.x = "female";
                            j38Var.Z[4].setText(nd6.M0(2131747264, null));
                        }
                    } else {
                        j38Var.x = "male";
                        j38Var.Z[4].setText(nd6.M0(2131747203, null));
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.m)) {
                    String str4 = jk7Var.m;
                    j38Var.s = str4;
                    String str5 = (String) j38Var.Z0.get(str4);
                    if (str5 != null) {
                        j38Var.Z[5].setText(str5);
                    }
                }
                if (!TextUtils.isEmpty(jk7Var.l)) {
                    String str6 = jk7Var.l;
                    j38Var.w = str6;
                    String str7 = (String) j38Var.Z0.get(str6);
                    if (str7 != null) {
                        j38Var.Z[6].setText(str7);
                    }
                }
                int i14 = jk7Var.k;
                if (i14 > 0 && jk7Var.j > 0 && jk7Var.i > 0) {
                    j38Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i14), Integer.valueOf(jk7Var.j), Integer.valueOf(jk7Var.i)));
                }
                int i15 = jk7Var.h;
                if (i15 > 0 && (i3 = jk7Var.g) > 0 && (i4 = jk7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i15;
                    j38Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(jk7Var.g), Integer.valueOf(jk7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                j38Var.Z[8].setText(nd6.M0(2131747189, null));
                return;
            case 22:
                j38 j38Var2 = (j38) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    j38Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        jk.u0(j38Var2.getParentActivity(), nd6.M0(2131743443, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(j38Var2.K);
                    j38Var2.V1();
                    if (j38Var2.a0[0].getVisibility() == 0) {
                        j38Var2.Z[0].requestFocus();
                        hm.E3(j38Var2.Z[0]);
                    }
                    if (j38Var2.O0 == 1) {
                        j38Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                j38 j38Var3 = (j38) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    j38Var3.g1 = true;
                    j38Var3.N0(true);
                    j38Var3.finishFragment();
                    return;
                }
                j38Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    jk.u0(j38Var3.getParentActivity(), nd6.M0(2131743443, null), true);
                    return;
                } else {
                    j38Var3.P1(nd6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 24:
                ((e38) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            case 25:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
            case 26:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.N0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        f48 f48Var = pVar.e0;
                        if (f48Var != null) {
                            hm.r(f48Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    sv3 sv3Var = pVar.T;
                    try {
                        sv3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    hm.A3(2.5f, sv3Var, null);
                    sv3 sv3Var2 = pVar.T;
                    sv3Var2.a.setText("");
                    sv3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = nd6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = nd6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.L0(nd6.M0(2131689472, null), nd6.a0("FloodWaitTime", null, 2131750614, G));
                    return;
                } else {
                    pVar.L0(nd6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 27:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 28:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = pVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.H1;
                }
                if (parentActivity != null) {
                    pVar2.b1 = true;
                    pVar2.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar2.c1;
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
                    if (!z5 && (i58Var2 = pVar2.a1) != null) {
                        i58Var2.c(1);
                    }
                    pVar2.i0();
                    if (z5 && (i58Var = pVar2.a1) != null) {
                        i58Var.c(pVar2.g1);
                    }
                    long f0 = pVar2.f0();
                    int i16 = (f0 > 0L ? 1 : (f0 == 0L ? 0 : -1));
                    if (i16 > 0) {
                        str2 = nec.l(pVar2.getMessagesController().Y1(Long.valueOf(f0)));
                    } else if (i16 < 0 && (N0 = pVar2.getMessagesController().N0(Long.valueOf(-f0))) != null) {
                        str2 = N0.title;
                    }
                    long e0 = pVar2.e0();
                    if (z5) {
                        if (!z && !z2) {
                            i5 = 2131624221;
                        } else {
                            i5 = 2131624220;
                        }
                    } else {
                        i5 = 2131624115;
                    }
                    int i17 = i5;
                    if (!z5) {
                        M0 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744717;
                        } else if (z) {
                            i6 = 2131744725;
                        } else {
                            i6 = 2131744784;
                        }
                        M0 = nd6.M0(i6, null);
                    }
                    if (z5) {
                        if (z2) {
                            a0 = nd6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = nd6.K(str, (int) e0, ',', str2);
                        }
                    } else {
                        a0 = nd6.a0(null, null, 2131747096, pVar2.S0[0], pVar2.r0);
                    }
                    SpannableStringBuilder S22 = hm.S2(a0);
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        d41 b0 = d41.b0(S3);
                        if (i16 != 0 && M0 != null && !z2) {
                            Q2 = b0.L(i17, M0, S22, nd6.M0(2131743172, null), new q17((byte) 2, f0));
                        } else {
                            String str8 = M0;
                            if (str8 != null) {
                                Q2 = b0.I(i17, str8, S22);
                            } else {
                                Q2 = b0.Q(i17, 36, S22);
                            }
                        }
                        Q2.s = false;
                        Q2.j = 5000;
                        if (messageArr[0] != null) {
                            m83 m83Var = new m83(pVar2, Q2, z, messageArr, (byte) 3);
                            z21 z21Var = Q2.e;
                            if (z21Var != null) {
                                z21Var.setOnClickListener(m83Var);
                            }
                        }
                        Q2.k(z2);
                        return;
                    }
                    return;
                }
                return;
            default:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                rfc rfcVar = pVar3.e1;
                if (rfcVar != null) {
                    rfcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                cy2 cy2Var = pVar3.r;
                if (cy2Var != null) {
                    cy2Var.setVisibility(0);
                }
                r7 r7Var = pVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().c4 = new kv2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
                WebView webView = pVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar3.x;
                    String str9 = tL_payments_paymentVerificationNeeded.url;
                    pVar3.y = str9;
                    webView2.loadUrl(str9);
                }
                pVar3.b1 = true;
                pVar3.g1 = 3;
                i58 i58Var3 = pVar3.a1;
                if (i58Var3 != null) {
                    i58Var3.c(3);
                    return;
                }
                return;
        }
    }
}
