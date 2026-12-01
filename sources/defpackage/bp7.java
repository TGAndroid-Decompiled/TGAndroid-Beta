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
public final class bp7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public bp7(Object obj, Object obj2, byte b) {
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
                ((dp7) this.c).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(user.id));
                    return;
                }
                return;
            case 1:
                ((z55) this.c).a((TLRPC.User) this.b);
                return;
            case 2:
                dq7 dq7Var = (dq7) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = dq7Var.c;
                aq7[] aq7VarArr = dq7Var.b;
                HashSet hashSet = dq7Var.e;
                HashSet hashSet2 = dq7Var.d;
                if (!dq7Var.h) {
                    dq7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        dq7Var.r = true;
                        dq7.a1(aq7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!dq7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    dq7Var.b1(false);
                    dq7.a1(aq7VarArr[0]);
                    return;
                }
                return;
            case 3:
                ((mq7) this.c).a.presentFragment(ov1.fa(((TLRPC.User) this.b).id));
                return;
            case 4:
                ((mq7) this.c).a.presentFragment(ProfileActivity.P2(((TLRPC.User[]) this.b)[0].id));
                return;
            case 5:
                y01.r(((mq7) this.c).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.b).url), true, false);
                return;
            case 6:
                ((l75) this.c).a((TLRPC.User) this.b);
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
                    zd4.g(e, true);
                    return;
                }
            case 9:
                Uri uri = (Uri) this.c;
                File file = (File) this.b;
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
            case 10:
                lt7 lt7Var = (lt7) this.c;
                if (lt7Var.s.remove((String) this.b)) {
                    lt7Var.Z(true);
                    return;
                }
                return;
            case 11:
                ((iu8) this.c).accept((HashSet) this.b);
                return;
            case 12:
                lt7 lt7Var2 = (lt7) this.c;
                fl6 fl6Var = (fl6) this.b;
                ArrayList arrayList2 = lt7Var2.b;
                ArrayList arrayList3 = lt7Var2.a;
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
                        SparseArray sparseArray = (SparseArray) lt7Var2.c.f(j);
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
                    lt7Var2.Z(false);
                    return;
                }
                return;
            case 13:
                ((NotificationsCustomSettingsActivity) this.c).m0((ArrayList) this.b);
                return;
            case 14:
                ((yx0[]) this.c)[0] = null;
                yu7.a = null;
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
                ((zx7) this.c).Y(((cdc) this.b).d);
                return;
            case 17:
                i18 i18Var = (i18) this.c;
                View view = (View) this.b;
                if (view instanceof o54) {
                    o54 o54Var = (o54) view;
                    o54Var.m();
                    i18Var.C0(o54Var, true);
                    return;
                }
                return;
            case 18:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.c;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.b;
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
            case 19:
                s18 s18Var = (s18) this.c;
                s18Var.v = true;
                RectF f = s18Var.f();
                Object obj = s18Var.a.b;
                s18Var.w = new px((ByteBuffer) s18Var.h(s18Var.f(), true, false, false).c, 0, f);
                s18Var.a(false);
                ((af9) this.b).run();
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
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((u28) this.c).c;
                if (!passcodeActivity.E) {
                    i = 2131747372;
                } else {
                    i = 2131747373;
                }
                a8Var.setText(ue6.M0(i, null));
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
                ((ihc) this.c).a(null, ((Throwable) this.b).getMessage());
                return;
            case 24:
                h58 h58Var = (h58) this.c;
                ql7 ql7Var = (ql7) this.b;
                int[] iArr = h58Var.y;
                byte b = ql7Var.a;
                if (b == 2) {
                    if (!(h58Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = h58Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) h58Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    h58Var.G = tL_secureRequiredType;
                                    h58Var.S1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(h58Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = h58Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) h58Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    h58Var.G = tL_secureRequiredType2;
                                    h58Var.S1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(h58Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = h58Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) h58Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    h58Var.G = tL_secureRequiredType3;
                                    h58Var.S1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(h58Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = h58Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) h58Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                h58Var.G = tL_secureRequiredType4;
                                h58Var.S1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(ql7Var.b)) {
                    h58Var.Z[0].setText(ql7Var.b);
                }
                if (!TextUtils.isEmpty(ql7Var.d)) {
                    h58Var.Z[1].setText(ql7Var.d);
                }
                if (!TextUtils.isEmpty(ql7Var.c)) {
                    h58Var.Z[2].setText(ql7Var.c);
                }
                if (!TextUtils.isEmpty(ql7Var.e)) {
                    h58Var.Z[7].setText(ql7Var.e);
                }
                int i11 = ql7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            h58Var.x = "female";
                            h58Var.Z[4].setText(ue6.M0(2131747288, null));
                        }
                    } else {
                        h58Var.x = "male";
                        h58Var.Z[4].setText(ue6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(ql7Var.m)) {
                    String str2 = ql7Var.m;
                    h58Var.s = str2;
                    String str3 = (String) h58Var.Z0.get(str2);
                    if (str3 != null) {
                        h58Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(ql7Var.l)) {
                    String str4 = ql7Var.l;
                    h58Var.w = str4;
                    String str5 = (String) h58Var.Z0.get(str4);
                    if (str5 != null) {
                        h58Var.Z[6].setText(str5);
                    }
                }
                int i12 = ql7Var.k;
                if (i12 > 0 && ql7Var.j > 0 && ql7Var.i > 0) {
                    h58Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(ql7Var.j), Integer.valueOf(ql7Var.i)));
                }
                int i13 = ql7Var.h;
                if (i13 > 0 && (i3 = ql7Var.g) > 0 && (i4 = ql7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    h58Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(ql7Var.g), Integer.valueOf(ql7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                h58Var.Z[8].setText(ue6.M0(2131747213, null));
                return;
            case 25:
                h58 h58Var2 = (h58) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    h58Var2.K = password;
                    if (!TwoStepVerificationActivity.a0(password, false)) {
                        ij.u0(h58Var2.getParentActivity(), ue6.M0(2131743467, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.e0(h58Var2.K);
                    h58Var2.U1();
                    if (h58Var2.a0[0].getVisibility() == 0) {
                        h58Var2.Z[0].requestFocus();
                        gl.F3(h58Var2.Z[0]);
                    }
                    if (h58Var2.O0 == 1) {
                        h58Var2.D1(true);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                h58 h58Var3 = (h58) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                if (tL_error == null) {
                    h58Var3.g1 = true;
                    h58Var3.M0(true);
                    h58Var3.finishFragment();
                    return;
                }
                h58Var3.P1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ij.u0(h58Var3.getParentActivity(), ue6.M0(2131743467, null), true);
                    return;
                } else {
                    h58Var3.O1(ue6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 27:
                ((c58) this.c).a.L = ((TLRPC.TL_error) this.b).text;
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
                        d68 d68Var = pVar.e0;
                        if (d68Var != null) {
                            gl.r(d68Var);
                            pVar.e0 = null;
                        }
                        pVar.h0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    vv3 vv3Var = pVar.T;
                    try {
                        vv3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    gl.B3(2.5f, vv3Var, null);
                    vv3 vv3Var2 = pVar.T;
                    vv3Var2.a.setText("");
                    vv3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = ue6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ue6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.K0(ue6.M0(2131689472, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    pVar.K0(ue6.M0(2131689472, null), tL_error2.text);
                    return;
                }
        }
    }
}
