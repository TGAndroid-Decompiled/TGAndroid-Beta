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
public final class an7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public an7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        long j;
        e31 Y;
        w21 Q;
        int i;
        int i2;
        int i3;
        int i4;
        String G;
        switch (this.a) {
            case 0:
                TLRPC.User user = (TLRPC.User) this.b;
                ((cn7) this.c).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(user.id));
                    return;
                }
                return;
            case 1:
                ((s45) this.c).a((TLRPC.User) this.b);
                return;
            case 2:
                zn7 zn7Var = (zn7) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = zn7Var.c;
                wn7[] wn7VarArr = zn7Var.b;
                HashSet hashSet = zn7Var.e;
                HashSet hashSet2 = zn7Var.d;
                if (!zn7Var.h) {
                    zn7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        zn7Var.r = true;
                        zn7.P0(wn7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!zn7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    zn7Var.Q0(false);
                    zn7.P0(wn7VarArr[0]);
                    return;
                }
                return;
            case 3:
                ((go7) this.c).a.presentFragment(cv1.ga(((TLRPC.User) this.b).id));
                return;
            case 4:
                ((go7) this.c).a.presentFragment(ProfileActivity.P2(((TLRPC.User[]) this.b)[0].id));
                return;
            case 5:
                n01.r(((go7) this.c).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.b).url), true, false);
                return;
            case 6:
                ((l55) this.c).a((TLRPC.User) this.b);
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
                    yc4.g(e, true);
                    return;
                }
            case 9:
                Uri uri = (Uri) this.c;
                File file = (File) this.b;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        yc4.g(e3, true);
                        return;
                    }
                }
                return;
            case 10:
                dr7 dr7Var = (dr7) this.c;
                if (dr7Var.s.remove((String) this.b)) {
                    dr7Var.Z(true);
                    return;
                }
                return;
            case 11:
                ((zr8) this.c).accept((HashSet) this.b);
                return;
            case 12:
                dr7 dr7Var2 = (dr7) this.c;
                ej6 ej6Var = (ej6) this.b;
                ArrayList arrayList2 = dr7Var2.b;
                ArrayList arrayList3 = dr7Var2.a;
                int m = ej6Var.m();
                boolean z = false;
                for (int i5 = 0; i5 < m; i5++) {
                    ej6Var.j(i5);
                    ArrayList arrayList4 = (ArrayList) ej6Var.n(i5);
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        y57 y57Var = (y57) arrayList4.get(i6);
                        boolean z2 = y57Var.J;
                        TLRPC.Message message = y57Var.k;
                        if (z2) {
                            j = y57.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            if (j2 != 0) {
                                j = -j2;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) dr7Var2.c.f(j);
                        if (sparseArray != null) {
                            y57 y57Var2 = (y57) sparseArray.get(y57Var.e1());
                            if (y57Var2 != null && (y57Var2.I || y57Var2.J)) {
                                y57Var2 = null;
                            }
                            if (y57Var2 != null) {
                                sparseArray.put(y57Var.e1(), y57Var);
                                int indexOf = arrayList3.indexOf(y57Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, y57Var);
                                }
                                int indexOf2 = arrayList2.indexOf(y57Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, y57Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    dr7Var2.Z(false);
                    return;
                }
                return;
            case 13:
                ((NotificationsCustomSettingsActivity) this.c).l0((ArrayList) this.b);
                return;
            case 14:
                ((nx0[]) this.c)[0] = null;
                ps7.a = null;
                ((boolean[]) this.b)[0] = true;
                return;
            case 15:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str = (String) this.b;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Y = e31.b0(S2);
                } else {
                    Y = e31.Y();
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
                ((rv7) this.c).X(((tac) this.b).d);
                return;
            case 17:
                az7 az7Var = (az7) this.c;
                View view = (View) this.b;
                if (view instanceof q44) {
                    q44 q44Var = (q44) view;
                    q44Var.m();
                    az7Var.C0(q44Var, true);
                    return;
                }
                return;
            case 18:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.c;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.b;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, sc6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                kz7 kz7Var = (kz7) this.c;
                kz7Var.v = true;
                RectF f = kz7Var.f();
                Object obj = kz7Var.a.b;
                kz7Var.w = new qx((ByteBuffer) kz7Var.h(kz7Var.f(), true, false, false).c, 0, f);
                kz7Var.a(false);
                ((sc9) this.b).run();
                return;
            case 20:
                Runnable runnable = (Runnable) this.b;
                for (xk2 xk2Var : ((PasscodeActivity) this.c).n.f) {
                    xk2Var.D(0.0f);
                }
                runnable.run();
                return;
            case 21:
                a8 a8Var = (a8) this.b;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((n08) this.c).c;
                if (!passcodeActivity.E) {
                    i = 2131747372;
                } else {
                    i = 2131747373;
                }
                a8Var.setText(sc6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                a8Var.setIcon(i2);
                passcodeActivity.w0();
                if (passcodeActivity.o0()) {
                    passcodeActivity.h.setInputType(524417);
                    gl.U3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 22:
                ((PasskeysActivity) this.c).X((TL_account.Passkey) this.b);
                return;
            case 23:
                ((zec) this.c).a(null, ((Throwable) this.b).getMessage());
                return;
            case 24:
                z28 z28Var = (z28) this.c;
                oj7 oj7Var = (oj7) this.b;
                int[] iArr = z28Var.y;
                byte b = oj7Var.a;
                if (b == 2) {
                    if (!(z28Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = z28Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) z28Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    z28Var.G = tL_secureRequiredType;
                                    z28Var.S1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(z28Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = z28Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) z28Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    z28Var.G = tL_secureRequiredType2;
                                    z28Var.S1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(z28Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = z28Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) z28Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    z28Var.G = tL_secureRequiredType3;
                                    z28Var.S1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(z28Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = z28Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) z28Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                z28Var.G = tL_secureRequiredType4;
                                z28Var.S1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.b)) {
                    z28Var.Z[0].setText(oj7Var.b);
                }
                if (!TextUtils.isEmpty(oj7Var.d)) {
                    z28Var.Z[1].setText(oj7Var.d);
                }
                if (!TextUtils.isEmpty(oj7Var.c)) {
                    z28Var.Z[2].setText(oj7Var.c);
                }
                if (!TextUtils.isEmpty(oj7Var.e)) {
                    z28Var.Z[7].setText(oj7Var.e);
                }
                int i11 = oj7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            z28Var.x = "female";
                            z28Var.Z[4].setText(sc6.M0(2131747288, null));
                        }
                    } else {
                        z28Var.x = "male";
                        z28Var.Z[4].setText(sc6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.m)) {
                    String str2 = oj7Var.m;
                    z28Var.s = str2;
                    String str3 = (String) z28Var.Z0.get(str2);
                    if (str3 != null) {
                        z28Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(oj7Var.l)) {
                    String str4 = oj7Var.l;
                    z28Var.w = str4;
                    String str5 = (String) z28Var.Z0.get(str4);
                    if (str5 != null) {
                        z28Var.Z[6].setText(str5);
                    }
                }
                int i12 = oj7Var.k;
                if (i12 > 0 && oj7Var.j > 0 && oj7Var.i > 0) {
                    z28Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(oj7Var.j), Integer.valueOf(oj7Var.i)));
                }
                int i13 = oj7Var.h;
                if (i13 > 0 && (i3 = oj7Var.g) > 0 && (i4 = oj7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    z28Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(oj7Var.g), Integer.valueOf(oj7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                z28Var.Z[8].setText(sc6.M0(2131747213, null));
                return;
            case 25:
                z28 z28Var2 = (z28) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    z28Var2.K = password;
                    if (!TwoStepVerificationActivity.Z(password, false)) {
                        ij.u0(z28Var2.getParentActivity(), sc6.M0(2131743467, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.d0(z28Var2.K);
                    z28Var2.U1();
                    if (z28Var2.a0[0].getVisibility() == 0) {
                        z28Var2.Z[0].requestFocus();
                        gl.F3(z28Var2.Z[0]);
                    }
                    if (z28Var2.O0 == 1) {
                        z28Var2.D1(true);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                z28 z28Var3 = (z28) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                if (tL_error == null) {
                    z28Var3.g1 = true;
                    z28Var3.M0(true);
                    z28Var3.finishFragment();
                    return;
                }
                z28Var3.P1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    ij.u0(z28Var3.getParentActivity(), sc6.M0(2131743467, null), true);
                    return;
                } else {
                    z28Var3.O1(sc6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 27:
                ((u28) this.c).a.L = ((TLRPC.TL_error) this.b).text;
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
                        v38 v38Var = pVar.e0;
                        if (v38Var != null) {
                            gl.r(v38Var);
                            pVar.e0 = null;
                        }
                        pVar.g0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    uu3 uu3Var = pVar.T;
                    try {
                        uu3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    gl.B3(2.5f, uu3Var, null);
                    uu3 uu3Var2 = pVar.T;
                    uu3Var2.a.setText("");
                    uu3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = sc6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = sc6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.K0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    pVar.K0(sc6.M0(2131689472, null), tL_error2.text);
                    return;
                }
        }
    }
}
