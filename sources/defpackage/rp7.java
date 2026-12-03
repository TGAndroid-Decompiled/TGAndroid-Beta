package defpackage;

import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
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
public final class rp7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public rp7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        b41 Y;
        t31 Q;
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", of6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                ((tp7) this.b).getContext().startActivity(intent);
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) this.c;
                ((tp7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(user.id));
                    return;
                }
                return;
            case 2:
                ((t65) this.b).a((TLRPC.User) this.c);
                return;
            case 3:
                wq7 wq7Var = (wq7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = wq7Var.c;
                tq7[] tq7VarArr = wq7Var.b;
                HashSet hashSet = wq7Var.e;
                HashSet hashSet2 = wq7Var.d;
                if (!wq7Var.h) {
                    wq7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        wq7Var.r = true;
                        wq7.r1(tq7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!wq7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    wq7Var.s1(false);
                    wq7.r1(tq7VarArr[0]);
                    return;
                }
                return;
            case 4:
                ((fr7) this.b).a.presentFragment(bw1.ga(((TLRPC.User) this.c).id));
                return;
            case 5:
                ((fr7) this.b).a.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) this.c)[0].id));
                return;
            case 6:
                k11.r(((fr7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 7:
                ((f85) this.b).a((TLRPC.User) this.c);
                return;
            case 8:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 9:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        ue4.g(e3, true);
                        return;
                    }
                }
                return;
            case 11:
                eu7 eu7Var = (eu7) this.b;
                if (eu7Var.s.remove((String) this.c)) {
                    eu7Var.Z(true);
                    return;
                }
                return;
            case 12:
                ((cv8) this.b).accept((HashSet) this.c);
                return;
            case 13:
                eu7 eu7Var2 = (eu7) this.b;
                zl6 zl6Var = (zl6) this.c;
                ArrayList arrayList2 = eu7Var2.b;
                ArrayList arrayList3 = eu7Var2.a;
                int m = zl6Var.m();
                boolean z = false;
                for (int i5 = 0; i5 < m; i5++) {
                    zl6Var.j(i5);
                    ArrayList arrayList4 = (ArrayList) zl6Var.n(i5);
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        s87 s87Var = (s87) arrayList4.get(i6);
                        boolean z2 = s87Var.J;
                        TLRPC.Message message = s87Var.k;
                        if (z2) {
                            j = s87.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            if (j2 != 0) {
                                j = -j2;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) eu7Var2.c.f(j);
                        if (sparseArray != null) {
                            s87 s87Var2 = (s87) sparseArray.get(s87Var.e1());
                            if (s87Var2 != null && (s87Var2.I || s87Var2.J)) {
                                s87Var2 = null;
                            }
                            if (s87Var2 != null) {
                                sparseArray.put(s87Var.e1(), s87Var);
                                int indexOf = arrayList3.indexOf(s87Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, s87Var);
                                }
                                int indexOf2 = arrayList2.indexOf(s87Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, s87Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    eu7Var2.Z(false);
                    return;
                }
                return;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
            case 15:
                ((ky0[]) this.b)[0] = null;
                rv7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str = (String) this.c;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Y = b41.b0(S2);
                } else {
                    Y = b41.Y();
                }
                TLRPC.Document document = starGift.getDocument();
                if (document != null) {
                    Q = Y.q(document, str);
                } else {
                    Q = Y.Q(2131623990, 36, str);
                }
                Q.u = true;
                Q.j();
                return;
            case 17:
                ((sy7) this.b).Z(((bec) this.c).d);
                return;
            case 18:
                b28 b28Var = (b28) this.b;
                View view = (View) this.c;
                if (view instanceof j64) {
                    j64 j64Var = (j64) view;
                    j64Var.m();
                    b28Var.E0(j64Var, true);
                    return;
                }
                return;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, of6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                l28 l28Var = (l28) this.b;
                l28Var.v = true;
                RectF f = l28Var.f();
                Object obj = l28Var.a.b;
                l28Var.w = new dy((ByteBuffer) l28Var.h(l28Var.f(), true, false, false).c, 0, f);
                l28Var.a(false);
                ((tf9) this.c).run();
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                for (em2 em2Var : ((PasscodeActivity) this.b).n.f) {
                    em2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 22:
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((n38) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747367;
                } else {
                    i = 2131747368;
                }
                a8Var.setText(of6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                a8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    ol.U3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 24:
                ((iic) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 25:
                a68 a68Var = (a68) this.b;
                gm7 gm7Var = (gm7) this.c;
                int[] iArr = a68Var.y;
                byte b = gm7Var.a;
                if (b == 2) {
                    if (!(a68Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = a68Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) a68Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    a68Var.G = tL_secureRequiredType;
                                    a68Var.T1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(a68Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = a68Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) a68Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    a68Var.G = tL_secureRequiredType2;
                                    a68Var.T1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(a68Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = a68Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) a68Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    a68Var.G = tL_secureRequiredType3;
                                    a68Var.T1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(a68Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = a68Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) a68Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                a68Var.G = tL_secureRequiredType4;
                                a68Var.T1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.b)) {
                    a68Var.Z[0].setText(gm7Var.b);
                }
                if (!TextUtils.isEmpty(gm7Var.d)) {
                    a68Var.Z[1].setText(gm7Var.d);
                }
                if (!TextUtils.isEmpty(gm7Var.c)) {
                    a68Var.Z[2].setText(gm7Var.c);
                }
                if (!TextUtils.isEmpty(gm7Var.e)) {
                    a68Var.Z[7].setText(gm7Var.e);
                }
                int i11 = gm7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            a68Var.x = "female";
                            a68Var.Z[4].setText(of6.M0(2131747283, null));
                        }
                    } else {
                        a68Var.x = "male";
                        a68Var.Z[4].setText(of6.M0(2131747222, null));
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.m)) {
                    String str2 = gm7Var.m;
                    a68Var.s = str2;
                    String str3 = (String) a68Var.Z0.get(str2);
                    if (str3 != null) {
                        a68Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(gm7Var.l)) {
                    String str4 = gm7Var.l;
                    a68Var.w = str4;
                    String str5 = (String) a68Var.Z0.get(str4);
                    if (str5 != null) {
                        a68Var.Z[6].setText(str5);
                    }
                }
                int i12 = gm7Var.k;
                if (i12 > 0 && gm7Var.j > 0 && gm7Var.i > 0) {
                    a68Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(gm7Var.j), Integer.valueOf(gm7Var.i)));
                }
                int i13 = gm7Var.h;
                if (i13 > 0 && (i3 = gm7Var.g) > 0 && (i4 = gm7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    a68Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(gm7Var.g), Integer.valueOf(gm7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                a68Var.Z[8].setText(of6.M0(2131747208, null));
                return;
            case 26:
                a68 a68Var2 = (a68) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    a68Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        qj.u0(a68Var2.getParentActivity(), of6.M0(2131743461, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(a68Var2.K);
                    a68Var2.V1();
                    if (a68Var2.a0[0].getVisibility() == 0) {
                        a68Var2.Z[0].requestFocus();
                        ol.F3(a68Var2.Z[0]);
                    }
                    if (a68Var2.O0 == 1) {
                        a68Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                a68 a68Var3 = (a68) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    a68Var3.g1 = true;
                    a68Var3.N0(true);
                    a68Var3.finishFragment();
                    return;
                }
                a68Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    qj.u0(a68Var3.getParentActivity(), of6.M0(2131743461, null), true);
                    return;
                } else {
                    a68Var3.P1(of6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 28:
                ((v58) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            default:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
        }
    }
}
