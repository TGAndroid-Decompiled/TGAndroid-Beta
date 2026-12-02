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
public final class cp7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public cp7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        p31 Y;
        h31 Q;
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", ue6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                ((ep7) this.b).getContext().startActivity(intent);
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) this.c;
                ((ep7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(user.id));
                    return;
                }
                return;
            case 2:
                ((z55) this.b).a((TLRPC.User) this.c);
                return;
            case 3:
                hq7 hq7Var = (hq7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = hq7Var.c;
                eq7[] eq7VarArr = hq7Var.b;
                HashSet hashSet = hq7Var.e;
                HashSet hashSet2 = hq7Var.d;
                if (!hq7Var.h) {
                    hq7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        hq7Var.r = true;
                        hq7.q1(eq7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!hq7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    hq7Var.r1(false);
                    hq7.q1(eq7VarArr[0]);
                    return;
                }
                return;
            case 4:
                ((qq7) this.b).a.presentFragment(ov1.ga(((TLRPC.User) this.c).id));
                return;
            case 5:
                ((qq7) this.b).a.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) this.c)[0].id));
                return;
            case 6:
                y01.r(((qq7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 7:
                ((l75) this.b).a((TLRPC.User) this.c);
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
                    zd4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        zd4.g(e3, true);
                        return;
                    }
                }
                return;
            case 11:
                pt7 pt7Var = (pt7) this.b;
                if (pt7Var.s.remove((String) this.c)) {
                    pt7Var.Z(true);
                    return;
                }
                return;
            case 12:
                ((mu8) this.b).accept((HashSet) this.c);
                return;
            case 13:
                pt7 pt7Var2 = (pt7) this.b;
                fl6 fl6Var = (fl6) this.c;
                ArrayList arrayList2 = pt7Var2.b;
                ArrayList arrayList3 = pt7Var2.a;
                int m = fl6Var.m();
                boolean z = false;
                for (int i5 = 0; i5 < m; i5++) {
                    fl6Var.j(i5);
                    ArrayList arrayList4 = (ArrayList) fl6Var.n(i5);
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        z77 z77Var = (z77) arrayList4.get(i6);
                        boolean z2 = z77Var.J;
                        TLRPC.Message message = z77Var.k;
                        if (z2) {
                            j = z77.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            if (j2 != 0) {
                                j = -j2;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) pt7Var2.c.f(j);
                        if (sparseArray != null) {
                            z77 z77Var2 = (z77) sparseArray.get(z77Var.e1());
                            if (z77Var2 != null && (z77Var2.I || z77Var2.J)) {
                                z77Var2 = null;
                            }
                            if (z77Var2 != null) {
                                sparseArray.put(z77Var.e1(), z77Var);
                                int indexOf = arrayList3.indexOf(z77Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, z77Var);
                                }
                                int indexOf2 = arrayList2.indexOf(z77Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, z77Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    pt7Var2.Z(false);
                    return;
                }
                return;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
            case 15:
                ((yx0[]) this.b)[0] = null;
                cv7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str = (String) this.c;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Y = p31.b0(S2);
                } else {
                    Y = p31.Y();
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
                ((dy7) this.b).Z(((hdc) this.c).d);
                return;
            case 18:
                m18 m18Var = (m18) this.b;
                View view = (View) this.c;
                if (view instanceof o54) {
                    o54 o54Var = (o54) view;
                    o54Var.m();
                    m18Var.C0(o54Var, true);
                    return;
                }
                return;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ue6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                w18 w18Var = (w18) this.b;
                w18Var.v = true;
                RectF f = w18Var.f();
                Object obj = w18Var.a.b;
                w18Var.w = new px((ByteBuffer) w18Var.h(w18Var.f(), true, false, false).c, 0, f);
                w18Var.a(false);
                ((ef9) this.c).run();
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                for (rl2 rl2Var : ((PasscodeActivity) this.b).n.f) {
                    rl2Var.D(0.0f);
                }
                runnable.run();
                return;
            case 22:
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((y28) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747367;
                } else {
                    i = 2131747368;
                }
                a8Var.setText(ue6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                a8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    gl.U3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 24:
                ((ohc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 25:
                l58 l58Var = (l58) this.b;
                rl7 rl7Var = (rl7) this.c;
                int[] iArr = l58Var.y;
                byte b = rl7Var.a;
                if (b == 2) {
                    if (!(l58Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = l58Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) l58Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    l58Var.G = tL_secureRequiredType;
                                    l58Var.T1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(l58Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = l58Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) l58Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    l58Var.G = tL_secureRequiredType2;
                                    l58Var.T1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(l58Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = l58Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) l58Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    l58Var.G = tL_secureRequiredType3;
                                    l58Var.T1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(l58Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = l58Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) l58Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                l58Var.G = tL_secureRequiredType4;
                                l58Var.T1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.b)) {
                    l58Var.Z[0].setText(rl7Var.b);
                }
                if (!TextUtils.isEmpty(rl7Var.d)) {
                    l58Var.Z[1].setText(rl7Var.d);
                }
                if (!TextUtils.isEmpty(rl7Var.c)) {
                    l58Var.Z[2].setText(rl7Var.c);
                }
                if (!TextUtils.isEmpty(rl7Var.e)) {
                    l58Var.Z[7].setText(rl7Var.e);
                }
                int i11 = rl7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            l58Var.x = "female";
                            l58Var.Z[4].setText(ue6.M0(2131747283, null));
                        }
                    } else {
                        l58Var.x = "male";
                        l58Var.Z[4].setText(ue6.M0(2131747222, null));
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.m)) {
                    String str2 = rl7Var.m;
                    l58Var.s = str2;
                    String str3 = (String) l58Var.Z0.get(str2);
                    if (str3 != null) {
                        l58Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.l)) {
                    String str4 = rl7Var.l;
                    l58Var.w = str4;
                    String str5 = (String) l58Var.Z0.get(str4);
                    if (str5 != null) {
                        l58Var.Z[6].setText(str5);
                    }
                }
                int i12 = rl7Var.k;
                if (i12 > 0 && rl7Var.j > 0 && rl7Var.i > 0) {
                    l58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(rl7Var.j), Integer.valueOf(rl7Var.i)));
                }
                int i13 = rl7Var.h;
                if (i13 > 0 && (i3 = rl7Var.g) > 0 && (i4 = rl7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    l58Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(rl7Var.g), Integer.valueOf(rl7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                l58Var.Z[8].setText(ue6.M0(2131747208, null));
                return;
            case 26:
                l58 l58Var2 = (l58) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    l58Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        ij.u0(l58Var2.getParentActivity(), ue6.M0(2131743462, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(l58Var2.K);
                    l58Var2.V1();
                    if (l58Var2.a0[0].getVisibility() == 0) {
                        l58Var2.Z[0].requestFocus();
                        gl.F3(l58Var2.Z[0]);
                    }
                    if (l58Var2.O0 == 1) {
                        l58Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                l58 l58Var3 = (l58) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    l58Var3.g1 = true;
                    l58Var3.N0(true);
                    l58Var3.finishFragment();
                    return;
                }
                l58Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ij.u0(l58Var3.getParentActivity(), ue6.M0(2131743462, null), true);
                    return;
                } else {
                    l58Var3.P1(ue6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 28:
                ((g58) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            default:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
        }
    }
}
