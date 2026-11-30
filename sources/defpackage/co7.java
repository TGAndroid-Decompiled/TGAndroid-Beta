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
public final class co7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public co7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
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
        switch (this.a) {
            case 0:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", xd6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                ((eo7) this.b).getContext().startActivity(intent);
                return;
            case 1:
                TLRPC.User user = (TLRPC.User) this.c;
                ((eo7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.P2(user.id));
                    return;
                }
                return;
            case 2:
                ((c55) this.b).a((TLRPC.User) this.c);
                return;
            case 3:
                ep7 ep7Var = (ep7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = ep7Var.c;
                bp7[] bp7VarArr = ep7Var.b;
                HashSet hashSet = ep7Var.e;
                HashSet hashSet2 = ep7Var.d;
                if (!ep7Var.h) {
                    ep7Var.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        ep7Var.r = true;
                        ep7.a1(bp7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!ep7Var.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    ep7Var.b1(false);
                    ep7.a1(bp7VarArr[0]);
                    return;
                }
                return;
            case 4:
                ((np7) this.b).a.presentFragment(cv1.fa(((TLRPC.User) this.c).id));
                return;
            case 5:
                ((np7) this.b).a.presentFragment(ProfileActivity.P2(((TLRPC.User[]) this.c)[0].id));
                return;
            case 6:
                n01.r(((np7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 7:
                ((o65) this.b).a((TLRPC.User) this.c);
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
                    ed4.g(e, true);
                    return;
                }
            case 10:
                Uri uri = (Uri) this.b;
                File file = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                if (file != null) {
                    try {
                        file.delete();
                        return;
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                        return;
                    }
                }
                return;
            case 11:
                ls7 ls7Var = (ls7) this.b;
                if (ls7Var.s.remove((String) this.c)) {
                    ls7Var.Z(true);
                    return;
                }
                return;
            case 12:
                ((it8) this.b).accept((HashSet) this.c);
                return;
            case 13:
                ls7 ls7Var2 = (ls7) this.b;
                ik6 ik6Var = (ik6) this.c;
                ArrayList arrayList2 = ls7Var2.b;
                ArrayList arrayList3 = ls7Var2.a;
                int m = ik6Var.m();
                boolean z = false;
                for (int i5 = 0; i5 < m; i5++) {
                    ik6Var.j(i5);
                    ArrayList arrayList4 = (ArrayList) ik6Var.n(i5);
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        a77 a77Var = (a77) arrayList4.get(i6);
                        boolean z2 = a77Var.J;
                        TLRPC.Message message = a77Var.k;
                        if (z2) {
                            j = a77.B0(message);
                        } else {
                            long j2 = message.peer_id.channel_id;
                            if (j2 != 0) {
                                j = -j2;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) ls7Var2.c.f(j);
                        if (sparseArray != null) {
                            a77 a77Var2 = (a77) sparseArray.get(a77Var.e1());
                            if (a77Var2 != null && (a77Var2.I || a77Var2.J)) {
                                a77Var2 = null;
                            }
                            if (a77Var2 != null) {
                                sparseArray.put(a77Var.e1(), a77Var);
                                int indexOf = arrayList3.indexOf(a77Var2);
                                if (indexOf >= 0) {
                                    arrayList3.set(indexOf, a77Var);
                                }
                                int indexOf2 = arrayList2.indexOf(a77Var2);
                                if (indexOf2 >= 0) {
                                    arrayList2.set(indexOf2, a77Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    ls7Var2.Z(false);
                    return;
                }
                return;
            case 14:
                ((NotificationsCustomSettingsActivity) this.b).m0((ArrayList) this.c);
                return;
            case 15:
                ((nx0[]) this.b)[0] = null;
                xt7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 16:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str = (String) this.c;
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
            case 17:
                ((yw7) this.b).Y(((acc) this.c).d);
                return;
            case 18:
                h08 h08Var = (h08) this.b;
                View view = (View) this.c;
                if (view instanceof t44) {
                    t44 t44Var = (t44) view;
                    t44Var.m();
                    h08Var.C0(t44Var, true);
                    return;
                }
                return;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, xd6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                r08 r08Var = (r08) this.b;
                r08Var.v = true;
                RectF f = r08Var.f();
                Object obj = r08Var.a.b;
                r08Var.w = new qx((ByteBuffer) r08Var.h(r08Var.f(), true, false, false).c, 0, f);
                r08Var.a(false);
                ((zd9) this.c).run();
                return;
            case 21:
                Runnable runnable = (Runnable) this.c;
                for (yk2 yk2Var : ((PasscodeActivity) this.b).n.f) {
                    yk2Var.D(0.0f);
                }
                runnable.run();
                return;
            case 22:
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((u18) this.b).c;
                if (!passcodeActivity.E) {
                    i = 2131747372;
                } else {
                    i = 2131747373;
                }
                a8Var.setText(xd6.M0(i, null));
                if (!passcodeActivity.E) {
                    i2 = 2131232284;
                } else {
                    i2 = 2131232302;
                }
                a8Var.setIcon(i2);
                passcodeActivity.w0();
                if (passcodeActivity.p0()) {
                    passcodeActivity.h.setInputType(524417);
                    hl.U3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.b).Y((TL_account.Passkey) this.c);
                return;
            case 24:
                ((ggc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 25:
                g48 g48Var = (g48) this.b;
                qk7 qk7Var = (qk7) this.c;
                int[] iArr = g48Var.y;
                byte b = qk7Var.a;
                if (b == 2) {
                    if (!(g48Var.G.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size2 = g48Var.H.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 < size2) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) g48Var.H.get(i7);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    g48Var.G = tL_secureRequiredType;
                                    g48Var.S1();
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(g48Var.G.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size3 = g48Var.H.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) g48Var.H.get(i8);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    g48Var.G = tL_secureRequiredType2;
                                    g48Var.S1();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(g48Var.G.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size4 = g48Var.H.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) g48Var.H.get(i9);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    g48Var.G = tL_secureRequiredType3;
                                    g48Var.S1();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(g48Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size5 = g48Var.H.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size5) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) g48Var.H.get(i10);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                g48Var.G = tL_secureRequiredType4;
                                g48Var.S1();
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.b)) {
                    g48Var.Z[0].setText(qk7Var.b);
                }
                if (!TextUtils.isEmpty(qk7Var.d)) {
                    g48Var.Z[1].setText(qk7Var.d);
                }
                if (!TextUtils.isEmpty(qk7Var.c)) {
                    g48Var.Z[2].setText(qk7Var.c);
                }
                if (!TextUtils.isEmpty(qk7Var.e)) {
                    g48Var.Z[7].setText(qk7Var.e);
                }
                int i11 = qk7Var.n;
                if (i11 != 0) {
                    if (i11 != 1) {
                        if (i11 == 2) {
                            g48Var.x = "female";
                            g48Var.Z[4].setText(xd6.M0(2131747288, null));
                        }
                    } else {
                        g48Var.x = "male";
                        g48Var.Z[4].setText(xd6.M0(2131747227, null));
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.m)) {
                    String str2 = qk7Var.m;
                    g48Var.s = str2;
                    String str3 = (String) g48Var.Z0.get(str2);
                    if (str3 != null) {
                        g48Var.Z[5].setText(str3);
                    }
                }
                if (!TextUtils.isEmpty(qk7Var.l)) {
                    String str4 = qk7Var.l;
                    g48Var.w = str4;
                    String str5 = (String) g48Var.Z0.get(str4);
                    if (str5 != null) {
                        g48Var.Z[6].setText(str5);
                    }
                }
                int i12 = qk7Var.k;
                if (i12 > 0 && qk7Var.j > 0 && qk7Var.i > 0) {
                    g48Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i12), Integer.valueOf(qk7Var.j), Integer.valueOf(qk7Var.i)));
                }
                int i13 = qk7Var.h;
                if (i13 > 0 && (i3 = qk7Var.g) > 0 && (i4 = qk7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i13;
                    g48Var.Z[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(qk7Var.g), Integer.valueOf(qk7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                g48Var.Z[8].setText(xd6.M0(2131747213, null));
                return;
            case 26:
                g48 g48Var2 = (g48) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                if (tLObject2 != null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    g48Var2.K = password;
                    if (!TwoStepVerificationActivity.a0(password, false)) {
                        jj.u0(g48Var2.getParentActivity(), xd6.M0(2131743467, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.e0(g48Var2.K);
                    g48Var2.U1();
                    if (g48Var2.a0[0].getVisibility() == 0) {
                        g48Var2.Z[0].requestFocus();
                        hl.F3(g48Var2.Z[0]);
                    }
                    if (g48Var2.O0 == 1) {
                        g48Var2.D1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                g48 g48Var3 = (g48) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    g48Var3.g1 = true;
                    g48Var3.M0(true);
                    g48Var3.finishFragment();
                    return;
                }
                g48Var3.P1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    jj.u0(g48Var3.getParentActivity(), xd6.M0(2131743467, null), true);
                    return;
                } else {
                    g48Var3.O1(xd6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 28:
                ((b48) this.b).a.L = ((TLRPC.TL_error) this.c).text;
                return;
            default:
                ((p) this.b).I0(false);
                ((View) this.c).callOnClick();
                return;
        }
    }
}
