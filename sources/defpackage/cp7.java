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
public final class cp7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public cp7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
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
        String G;
        switch (this.a) {
            case 0:
                TLRPC.User user = (TLRPC.User) this.b;
                ((ep7) this.c).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(user.id));
                    return;
                }
                return;
            case 1:
                ((a65) this.c).a((TLRPC.User) this.b);
                return;
            case 2:
                gq7 gq7Var = (gq7) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = gq7Var.c;
                dq7[] dq7VarArr = gq7Var.b;
                HashSet hashSet = gq7Var.e;
                HashSet hashSet2 = gq7Var.d;
                if (!gq7Var.h) {
                    gq7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        gq7Var.r = true;
                        gq7.c1(dq7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!gq7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    gq7Var.d1(false);
                    gq7.c1(dq7VarArr[0]);
                    return;
                }
                return;
            case 3:
                ((pq7) this.c).a.presentFragment(ov1.fa(((TLRPC.User) this.b).id));
                return;
            case 4:
                ((pq7) this.c).a.presentFragment(ProfileActivity.P2(((TLRPC.User[]) this.b)[0].id));
                return;
            case 5:
                y01.r(((pq7) this.c).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.b).url), true, false);
                return;
            case 6:
                ((m75) this.c).a((TLRPC.User) this.b);
                return;
            case 7:
                a.b.sendBroadcast((Intent) this.c);
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 8:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.c).a, "setAppBadgeCount", (String) null, (Bundle) this.b);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 9:
                Uri uri = (Uri) this.c;
                File file = (File) this.b;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        ae4.g(e3, true);
                        return;
                    }
                }
                return;
            case 10:
                ot7 ot7Var = (ot7) this.c;
                if (ot7Var.s.remove((String) this.b)) {
                    ot7Var.Z(true);
                    return;
                }
                return;
            case 11:
                ((lu8) this.c).accept((HashSet) this.b);
                return;
            case 12:
                ot7 ot7Var2 = (ot7) this.c;
                gl6 gl6Var = (gl6) this.b;
                ArrayList arrayList2 = ot7Var2.b;
                ArrayList arrayList3 = ot7Var2.a;
                int m = gl6Var.m();
                boolean z = false;
                for (int i5 = 0; i5 < m; i5++) {
                    gl6Var.j(i5);
                    ArrayList arrayList4 = (ArrayList) gl6Var.n(i5);
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        a87 a87Var = (a87) arrayList4.get(i6);
                        boolean z2 = a87Var.J;
                        TLRPC.Message message = a87Var.k;
                        if (z2) {
                            j = a87.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            if (j2 != 0) {
                                j = -j2;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) ot7Var2.c.f(j);
                        if (sparseArray != null) {
                            a87 a87Var2 = (a87) sparseArray.get(a87Var.e1());
                            if (a87Var2 != null && (a87Var2.I || a87Var2.J)) {
                                a87Var2 = null;
                            }
                            if (a87Var2 != null) {
                                sparseArray.put(a87Var.e1(), a87Var);
                                int indexOf = arrayList3.indexOf(a87Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, a87Var);
                                }
                                int indexOf2 = arrayList2.indexOf(a87Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, a87Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    ot7Var2.Z(false);
                    return;
                }
                return;
            case 13:
                ((NotificationsCustomSettingsActivity) this.c).m0((ArrayList) this.b);
                return;
            case 14:
                ((yx0[]) this.c)[0] = null;
                bv7.a = null;
                ((boolean[]) this.b)[0] = true;
                return;
            case 15:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str = (String) this.b;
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
            case 16:
                ((cy7) this.c).Y(((fdc) this.b).d);
                return;
            case 17:
                l18 l18Var = (l18) this.c;
                View view = (View) this.b;
                if (view instanceof p54) {
                    p54 p54Var = (p54) view;
                    p54Var.m();
                    l18Var.C0(p54Var, true);
                    return;
                }
                return;
            case 18:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.c;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.b;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ve6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 19:
                v18 v18Var = (v18) this.c;
                v18Var.v = true;
                RectF f = v18Var.f();
                Object obj = v18Var.a.b;
                v18Var.w = new px((ByteBuffer) v18Var.h(v18Var.f(), true, false, false).c, 0, f);
                v18Var.a(false);
                ((df9) this.b).run();
                return;
            case 20:
                Runnable runnable = (Runnable) this.b;
                for (rl2 rl2Var : ((PasscodeActivity) this.c).n.f) {
                    rl2Var.D(0.0f);
                }
                runnable.run();
                return;
            case 21:
                a8 a8Var = (a8) this.b;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((x28) this.c).c;
                if (!passcodeActivity.E) {
                    i = 2131747372;
                } else {
                    i = 2131747373;
                }
                a8Var.setText(ve6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                a8Var.setIcon(i2);
                passcodeActivity.w0();
                if (passcodeActivity.p0()) {
                    passcodeActivity.h.setInputType(524417);
                    gl.U3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 22:
                ((PasskeysActivity) this.c).Y((TL_account.Passkey) this.b);
                return;
            case 23:
                ((lhc) this.c).a(null, ((Throwable) this.b).getMessage());
                return;
            case 24:
                j58 j58Var = (j58) this.c;
                rl7 rl7Var = (rl7) this.b;
                int[] iArr = j58Var.y;
                byte b = rl7Var.a;
                if (b == 2) {
                    if (!(j58Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = j58Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) j58Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    j58Var.G = tL_secureRequiredType;
                                    j58Var.S1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(j58Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = j58Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) j58Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    j58Var.G = tL_secureRequiredType2;
                                    j58Var.S1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(j58Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = j58Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) j58Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    j58Var.G = tL_secureRequiredType3;
                                    j58Var.S1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(j58Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = j58Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) j58Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                j58Var.G = tL_secureRequiredType4;
                                j58Var.S1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.b)) {
                    j58Var.Z[0].setText(rl7Var.b);
                }
                if (!TextUtils.isEmpty(rl7Var.d)) {
                    j58Var.Z[1].setText(rl7Var.d);
                }
                if (!TextUtils.isEmpty(rl7Var.c)) {
                    j58Var.Z[2].setText(rl7Var.c);
                }
                if (!TextUtils.isEmpty(rl7Var.e)) {
                    j58Var.Z[7].setText(rl7Var.e);
                }
                int i11 = rl7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            j58Var.x = "female";
                            j58Var.Z[4].setText(ve6.M0(2131747288, null));
                        }
                    } else {
                        j58Var.x = "male";
                        j58Var.Z[4].setText(ve6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.m)) {
                    String str2 = rl7Var.m;
                    j58Var.s = str2;
                    String str3 = (String) j58Var.Z0.get(str2);
                    if (str3 != null) {
                        j58Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(rl7Var.l)) {
                    String str4 = rl7Var.l;
                    j58Var.w = str4;
                    String str5 = (String) j58Var.Z0.get(str4);
                    if (str5 != null) {
                        j58Var.Z[6].setText(str5);
                    }
                }
                int i12 = rl7Var.k;
                if (i12 > 0 && rl7Var.j > 0 && rl7Var.i > 0) {
                    j58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(rl7Var.j), Integer.valueOf(rl7Var.i)));
                }
                int i13 = rl7Var.h;
                if (i13 > 0 && (i3 = rl7Var.g) > 0 && (i4 = rl7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    j58Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(rl7Var.g), Integer.valueOf(rl7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                j58Var.Z[8].setText(ve6.M0(2131747213, null));
                return;
            case 25:
                j58 j58Var2 = (j58) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    j58Var2.K = password;
                    if (!TwoStepVerificationActivity.a0(password, false)) {
                        ij.u0(j58Var2.getParentActivity(), ve6.M0(2131743467, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.e0(j58Var2.K);
                    j58Var2.U1();
                    if (j58Var2.a0[0].getVisibility() == 0) {
                        j58Var2.Z[0].requestFocus();
                        gl.F3(j58Var2.Z[0]);
                    }
                    if (j58Var2.O0 == 1) {
                        j58Var2.D1(true);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                j58 j58Var3 = (j58) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                if (tL_error == null) {
                    j58Var3.g1 = true;
                    j58Var3.M0(true);
                    j58Var3.finishFragment();
                    return;
                }
                j58Var3.P1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ij.u0(j58Var3.getParentActivity(), ve6.M0(2131743467, null), true);
                    return;
                } else {
                    j58Var3.O1(ve6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 27:
                ((e58) this.c).a.L = ((TLRPC.TL_error) this.b).text;
                return;
            case 28:
                ((p) this.c).I0(false);
                ((View) this.b).callOnClick();
                return;
            default:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                pVar.M0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        f68 f68Var = pVar.e0;
                        if (f68Var != null) {
                            gl.r(f68Var);
                            pVar.e0 = null;
                        }
                        pVar.h0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    wv3 wv3Var = pVar.T;
                    try {
                        wv3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    gl.B3(2.5f, wv3Var, null);
                    wv3 wv3Var2 = pVar.T;
                    wv3Var2.a.setText("");
                    wv3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = ve6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ve6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.K0(ve6.M0(2131689472, null), ve6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    pVar.K0(ve6.M0(2131689472, null), tL_error2.text);
                    return;
                }
        }
    }
}
