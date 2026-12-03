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
public final class sp7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sp7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        c41 Y;
        u31 Q;
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.a) {
            case 0:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", qf6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                ((up7) this.b).getContext().startActivity(intent);
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) this.c;
                ((up7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(user.id));
                    return;
                }
                return;
            case 2:
                ((v65) this.b).a((TLRPC.User) this.c);
                return;
            case 3:
                xq7 xq7Var = (xq7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = xq7Var.c;
                uq7[] uq7VarArr = xq7Var.b;
                HashSet hashSet = xq7Var.e;
                HashSet hashSet2 = xq7Var.d;
                if (!xq7Var.h) {
                    xq7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        xq7Var.r = true;
                        xq7.r1(uq7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!xq7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    xq7Var.s1(false);
                    xq7.r1(uq7VarArr[0]);
                    return;
                }
                return;
            case 4:
                ((gr7) this.b).a.presentFragment(cw1.ga(((TLRPC.User) this.c).id));
                return;
            case 5:
                ((gr7) this.b).a.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) this.c)[0].id));
                return;
            case 6:
                l11.r(((gr7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 7:
                ((h85) this.b).a((TLRPC.User) this.c);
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
                    ve4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        ve4.g(e3, true);
                        return;
                    }
                }
                return;
            case 11:
                fu7 fu7Var = (fu7) this.b;
                if (fu7Var.s.remove((String) this.c)) {
                    fu7Var.Z(true);
                    return;
                }
                return;
            case 12:
                ((dv8) this.b).accept((HashSet) this.c);
                return;
            case 13:
                fu7 fu7Var2 = (fu7) this.b;
                bm6 bm6Var = (bm6) this.c;
                ArrayList arrayList2 = fu7Var2.b;
                ArrayList arrayList3 = fu7Var2.a;
                int m = bm6Var.m();
                boolean z = false;
                for (int i5 = 0; i5 < m; i5++) {
                    bm6Var.j(i5);
                    ArrayList arrayList4 = (ArrayList) bm6Var.n(i5);
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        u87 u87Var = (u87) arrayList4.get(i6);
                        boolean z2 = u87Var.J;
                        TLRPC.Message message = u87Var.k;
                        if (z2) {
                            j = u87.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            if (j2 != 0) {
                                j = -j2;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) fu7Var2.c.f(j);
                        if (sparseArray != null) {
                            u87 u87Var2 = (u87) sparseArray.get(u87Var.f1());
                            if (u87Var2 != null && (u87Var2.I || u87Var2.J)) {
                                u87Var2 = null;
                            }
                            if (u87Var2 != null) {
                                sparseArray.put(u87Var.f1(), u87Var);
                                int indexOf = arrayList3.indexOf(u87Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, u87Var);
                                }
                                int indexOf2 = arrayList2.indexOf(u87Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, u87Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    fu7Var2.Z(false);
                    return;
                }
                return;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
            case 15:
                ((ly0[]) this.b)[0] = null;
                sv7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str = (String) this.c;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Y = c41.b0(S2);
                } else {
                    Y = c41.Y();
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
                ((ty7) this.b).Z(((cec) this.c).d);
                return;
            case 18:
                c28 c28Var = (c28) this.b;
                View view = (View) this.c;
                if (view instanceof k64) {
                    k64 k64Var = (k64) view;
                    k64Var.m();
                    c28Var.E0(k64Var, true);
                    return;
                }
                return;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, qf6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                m28 m28Var = (m28) this.b;
                m28Var.v = true;
                RectF f = m28Var.f();
                Object obj = m28Var.a.b;
                m28Var.w = new ey((ByteBuffer) m28Var.h(m28Var.f(), true, false, false).c, 0, f);
                m28Var.a(false);
                ((uf9) this.c).run();
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                for (fm2 fm2Var : ((PasscodeActivity) this.b).n.f) {
                    fm2Var.E(0.0f);
                }
                runnable.run();
                return;
            case 22:
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((o38) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747367;
                } else {
                    i = 2131747368;
                }
                a8Var.setText(qf6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                a8Var.setIcon(i2);
                passcodeActivity.x0();
                if (passcodeActivity.q0()) {
                    passcodeActivity.h.setInputType(524417);
                    pl.V3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.b).Z((TL_account.Passkey) this.c);
                return;
            case 24:
                ((jic) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 25:
                b68 b68Var = (b68) this.b;
                hm7 hm7Var = (hm7) this.c;
                int[] iArr = b68Var.y;
                byte b = hm7Var.a;
                if (b == 2) {
                    if (!(b68Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = b68Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) b68Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    b68Var.G = tL_secureRequiredType;
                                    b68Var.T1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(b68Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = b68Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) b68Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    b68Var.G = tL_secureRequiredType2;
                                    b68Var.T1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(b68Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = b68Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) b68Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    b68Var.G = tL_secureRequiredType3;
                                    b68Var.T1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(b68Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = b68Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) b68Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                b68Var.G = tL_secureRequiredType4;
                                b68Var.T1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(hm7Var.b)) {
                    b68Var.Z[0].setText(hm7Var.b);
                }
                if (!TextUtils.isEmpty(hm7Var.d)) {
                    b68Var.Z[1].setText(hm7Var.d);
                }
                if (!TextUtils.isEmpty(hm7Var.c)) {
                    b68Var.Z[2].setText(hm7Var.c);
                }
                if (!TextUtils.isEmpty(hm7Var.e)) {
                    b68Var.Z[7].setText(hm7Var.e);
                }
                int i11 = hm7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            b68Var.x = "female";
                            b68Var.Z[4].setText(qf6.M0(2131747283, null));
                        }
                    } else {
                        b68Var.x = "male";
                        b68Var.Z[4].setText(qf6.M0(2131747222, null));
                    }
                }
                if (!TextUtils.isEmpty(hm7Var.m)) {
                    String str2 = hm7Var.m;
                    b68Var.s = str2;
                    String str3 = (String) b68Var.Z0.get(str2);
                    if (str3 != null) {
                        b68Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(hm7Var.l)) {
                    String str4 = hm7Var.l;
                    b68Var.w = str4;
                    String str5 = (String) b68Var.Z0.get(str4);
                    if (str5 != null) {
                        b68Var.Z[6].setText(str5);
                    }
                }
                int i12 = hm7Var.k;
                if (i12 > 0 && hm7Var.j > 0 && hm7Var.i > 0) {
                    b68Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(hm7Var.j), Integer.valueOf(hm7Var.i)));
                }
                int i13 = hm7Var.h;
                if (i13 > 0 && (i3 = hm7Var.g) > 0 && (i4 = hm7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    b68Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(hm7Var.g), Integer.valueOf(hm7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                b68Var.Z[8].setText(qf6.M0(2131747208, null));
                return;
            case 26:
                b68 b68Var2 = (b68) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    b68Var2.K = password;
                    if (!TwoStepVerificationActivity.b0(password, false)) {
                        rj.u0(b68Var2.getParentActivity(), qf6.M0(2131743459, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.f0(b68Var2.K);
                    b68Var2.V1();
                    if (b68Var2.a0[0].getVisibility() == 0) {
                        b68Var2.Z[0].requestFocus();
                        pl.G3(b68Var2.Z[0]);
                    }
                    if (b68Var2.O0 == 1) {
                        b68Var2.E1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                b68 b68Var3 = (b68) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    b68Var3.g1 = true;
                    b68Var3.N0(true);
                    b68Var3.finishFragment();
                    return;
                }
                b68Var3.Q1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    rj.u0(b68Var3.getParentActivity(), qf6.M0(2131743459, null), true);
                    return;
                } else {
                    b68Var3.P1(qf6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 28:
                ((w58) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            default:
                ((p) this.b).J0(false);
                ((View) this.c).callOnClick();
                return;
        }
    }
}
