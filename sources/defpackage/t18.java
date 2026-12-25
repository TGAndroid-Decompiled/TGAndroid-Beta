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
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateColor;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class t18 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public t18(Object obj, Object obj2, byte b) {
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
        TLRPC.Chat O0;
        int i5;
        int i6;
        String M0;
        String a0;
        u51 Q;
        String str;
        vi8 vi8Var;
        vi8 vi8Var2;
        long j3 = 0;
        String str2 = "";
        int i7 = 0;
        switch (this.a) {
            case 0:
                u18 u18Var = (u18) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((v18) entry.getValue()).a);
                        ((v18) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(u18Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(u18Var.a())) {
                        rk4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                u18 u18Var2 = (u18) this.b;
                ArrayList arrayList2 = u18Var2.e;
                x05 x05Var = u18Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.c).entrySet()) {
                    if (!x05Var.containsKey(entry2.getKey())) {
                        x05Var.put((String) entry2.getKey(), (v18) entry2.getValue());
                    }
                }
                u18Var2.c = true;
                u18Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i7 < size2) {
                    Object obj2 = arrayList3.get(i7);
                    i7++;
                    ((Runnable) obj2).run();
                }
                return;
            case 2:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 3:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 4:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 5:
                t48 t48Var = (t48) this.b;
                if (t48Var.s.remove((String) this.c)) {
                    t48Var.Z(true);
                    return;
                }
                return;
            case 6:
                ((z59) this.b).accept((HashSet) this.c);
                return;
            case 7:
                t48 t48Var2 = (t48) this.b;
                jv6 jv6Var = (jv6) this.c;
                ArrayList arrayList4 = t48Var2.b;
                ArrayList arrayList5 = t48Var2.a;
                int m = jv6Var.m();
                int i8 = 0;
                boolean z3 = false;
                while (i8 < m) {
                    jv6Var.j(i8);
                    ArrayList arrayList6 = (ArrayList) jv6Var.n(i8);
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            qh7 qh7Var = (qh7) arrayList6.get(i9);
                            j = j3;
                            boolean z4 = qh7Var.J;
                            TLRPC.Message message = qh7Var.k;
                            if (z4) {
                                j2 = qh7.E0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                if (j4 != j) {
                                    j2 = -j4;
                                } else {
                                    j2 = j;
                                }
                            }
                            SparseArray sparseArray = (SparseArray) t48Var2.c.f(j2);
                            if (sparseArray != null) {
                                qh7 qh7Var2 = (qh7) sparseArray.get(qh7Var.i1());
                                if (qh7Var2 != null && (qh7Var2.I || qh7Var2.J)) {
                                    qh7Var2 = null;
                                }
                                if (qh7Var2 != null) {
                                    sparseArray.put(qh7Var.i1(), qh7Var);
                                    int indexOf = arrayList5.indexOf(qh7Var2);
                                    if (indexOf >= 0) {
                                        arrayList5.set(indexOf, qh7Var);
                                    }
                                    int indexOf2 = arrayList4.indexOf(qh7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList4.set(indexOf2, qh7Var);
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
                    t48Var2.Z(false);
                    return;
                }
                return;
            case 8:
                ((NotificationsCustomSettingsActivity) this.b).v0((ArrayList) this.c);
                return;
            case 9:
                ((h01[]) this.b)[0] = null;
                f68.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 10:
                qh7 qh7Var3 = (qh7) this.c;
                gc2 gc2Var = ((s68) this.b).a;
                if (gc2Var.getMessageObject() == qh7Var3) {
                    gc2Var.c0(qh7Var3, true);
                    gc2Var.requestLayout();
                    return;
                }
                return;
            case 11:
                b61.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 12:
                ((o98) this.b).g0(((yrc) this.c).d);
                return;
            case 13:
                xc8 xc8Var = (xc8) this.b;
                View view = (View) this.c;
                if (view instanceof hb4) {
                    hb4 hb4Var = (hb4) view;
                    hb4Var.m();
                    xc8Var.x0(hb4Var, true);
                    return;
                }
                return;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, uo6.D0().y).getFromLocationName(messageMedia.title, 1);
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
                hd8 hd8Var = (hd8) this.b;
                hd8Var.v = true;
                RectF f = hd8Var.f();
                Object obj3 = hd8Var.a.b;
                hd8Var.w = new tz((ByteBuffer) hd8Var.h(hd8Var.f(), true, false, false).c, 0, f);
                hd8Var.a(false);
                ((ar9) this.c).run();
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                cp2[] cp2VarArr = ((PasscodeActivity) this.b).n.f;
                int length = cp2VarArr.length;
                while (i7 < length) {
                    cp2VarArr[i7].E(0.0f);
                    i7++;
                }
                runnable.run();
                return;
            case 17:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((je8) this.b).c;
                if (!passcodeActivity.H) {
                    i = 2131747218;
                } else {
                    i = 2131747219;
                }
                c8Var.setText(uo6.M0(i, null));
                if (!passcodeActivity.H) {
                    i2 = 2131232291;
                } else {
                    i2 = 2131232309;
                }
                c8Var.setIcon(i2);
                passcodeActivity.F0();
                if (passcodeActivity.y0()) {
                    passcodeActivity.h.setInputType(524417);
                    cn.X3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 18:
                ((PasskeysActivity) this.b).g0((TL_account.Passkey) this.c);
                return;
            case 19:
                ((vwc) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 20:
                wg8 wg8Var = (wg8) this.b;
                nv7 nv7Var = (nv7) this.c;
                int[] iArr = wg8Var.y;
                byte b = nv7Var.a;
                if (b == 2) {
                    if (!(wg8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size4 = wg8Var.K.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size4) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i10);
                                if (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    wg8Var.J = tL_secureRequiredType;
                                    wg8Var.b2();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(wg8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size5 = wg8Var.K.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size5) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i11);
                                if (tL_secureRequiredType2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    wg8Var.J = tL_secureRequiredType2;
                                    wg8Var.b2();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(wg8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size6 = wg8Var.K.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size6) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i12);
                                if (tL_secureRequiredType3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    wg8Var.J = tL_secureRequiredType3;
                                    wg8Var.b2();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(wg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size7 = wg8Var.K.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size7) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) wg8Var.K.get(i13);
                            if (tL_secureRequiredType4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                wg8Var.J = tL_secureRequiredType4;
                                wg8Var.b2();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(nv7Var.b)) {
                    wg8Var.c0[0].setText(nv7Var.b);
                }
                if (!TextUtils.isEmpty(nv7Var.d)) {
                    wg8Var.c0[1].setText(nv7Var.d);
                }
                if (!TextUtils.isEmpty(nv7Var.c)) {
                    wg8Var.c0[2].setText(nv7Var.c);
                }
                if (!TextUtils.isEmpty(nv7Var.e)) {
                    wg8Var.c0[7].setText(nv7Var.e);
                }
                int i14 = nv7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            wg8Var.x = "female";
                            wg8Var.c0[4].setText(uo6.M0(2131747134, null));
                        }
                    } else {
                        wg8Var.x = "male";
                        wg8Var.c0[4].setText(uo6.M0(2131747073, null));
                    }
                }
                if (!TextUtils.isEmpty(nv7Var.m)) {
                    String str3 = nv7Var.m;
                    wg8Var.s = str3;
                    String str4 = (String) wg8Var.c1.get(str3);
                    if (str4 != null) {
                        wg8Var.c0[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(nv7Var.l)) {
                    String str5 = nv7Var.l;
                    wg8Var.w = str5;
                    String str6 = (String) wg8Var.c1.get(str5);
                    if (str6 != null) {
                        wg8Var.c0[6].setText(str6);
                    }
                }
                int i15 = nv7Var.k;
                if (i15 > 0 && nv7Var.j > 0 && nv7Var.i > 0) {
                    wg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(nv7Var.j), Integer.valueOf(nv7Var.i)));
                }
                int i16 = nv7Var.h;
                if (i16 > 0 && (i3 = nv7Var.g) > 0 && (i4 = nv7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    wg8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(nv7Var.g), Integer.valueOf(nv7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                wg8Var.c0[8].setText(uo6.M0(2131747059, null));
                return;
            case 21:
                wg8 wg8Var2 = (wg8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    wg8Var2.N = password;
                    if (!TwoStepVerificationActivity.i0(password, false)) {
                        el.u0(wg8Var2.getParentActivity(), uo6.M0(2131743269, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.m0(wg8Var2.N);
                    wg8Var2.d2();
                    if (wg8Var2.d0[0].getVisibility() == 0) {
                        wg8Var2.c0[0].requestFocus();
                        cn.I3(wg8Var2.c0[0]);
                    }
                    if (wg8Var2.R0 == 1) {
                        wg8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                wg8 wg8Var3 = (wg8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    wg8Var3.j1 = true;
                    wg8Var3.V0(true);
                    wg8Var3.finishFragment();
                    return;
                }
                wg8Var3.Y1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    el.u0(wg8Var3.getParentActivity(), uo6.M0(2131743269, null), true);
                    return;
                } else {
                    wg8Var3.X1(uo6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 23:
                ((rg8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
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
                        th8 th8Var = pVar.h0;
                        if (th8Var != null) {
                            cn.r(th8Var);
                            pVar.h0 = null;
                        }
                        pVar.p0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    g14 g14Var = pVar.W;
                    try {
                        g14Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    cn.E3(2.5f, g14Var, null);
                    g14 g14Var2 = pVar.W;
                    g14Var2.a.setText("");
                    g14Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = uo6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = uo6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.T0(uo6.M0(2131689472, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    pVar.T0(uo6.M0(2131689472, null), tL_error2.text);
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
                    parentActivity = LaunchActivity.N1;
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
                    if (!z5 && (vi8Var2 = pVar2.d1) != null) {
                        vi8Var2.c(1);
                    }
                    pVar2.p0();
                    if (z5 && (vi8Var = pVar2.d1) != null) {
                        vi8Var.c(pVar2.j1);
                    }
                    long m0 = pVar2.m0();
                    int i17 = (m0 > 0L ? 1 : (m0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = lvc.l(pVar2.getMessagesController().b2(Long.valueOf(m0)));
                    } else if (i17 < 0 && (O0 = pVar2.getMessagesController().O0(Long.valueOf(-m0))) != null) {
                        str2 = O0.title;
                    }
                    long l0 = pVar2.l0();
                    if (z5) {
                        if (!z && !z2) {
                            i5 = 2131624238;
                        } else {
                            i5 = 2131624237;
                        }
                    } else {
                        i5 = 2131624135;
                    }
                    int i18 = i5;
                    if (!z5) {
                        M0 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744545;
                        } else if (z) {
                            i6 = 2131744553;
                        } else {
                            i6 = 2131744612;
                        }
                        M0 = uo6.M0(i6, null);
                    }
                    if (z5) {
                        if (z2) {
                            a0 = uo6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = uo6.K(str, (int) l0, ',', str2);
                        }
                    } else {
                        a0 = uo6.a0(null, null, 2131746966, pVar2.V0[0], pVar2.u0);
                    }
                    SpannableStringBuilder W2 = cn.W2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        b61 b0 = b61.b0(T);
                        if (i17 != 0 && M0 != null && !z2) {
                            Q = b0.L(i18, M0, W2, uo6.M0(2131742998, null), new oc7((byte) 2, m0));
                        } else {
                            String str7 = M0;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, W2);
                            } else {
                                Q = b0.Q(i18, 36, W2);
                            }
                        }
                        u51 u51Var = Q;
                        u51Var.s = false;
                        u51Var.j = 5000;
                        if (messageArr[0] != null) {
                            hc3 hc3Var = new hc3(pVar2, u51Var, z, messageArr, (byte) 4);
                            y41 y41Var = u51Var.e;
                            if (y41Var != null) {
                                y41Var.setOnClickListener(hc3Var);
                            }
                        }
                        u51Var.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                cxc cxcVar = pVar3.h1;
                if (cxcVar != null) {
                    cxcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.R0(false);
                pVar3.D0 = true;
                pVar3.V0(true, true);
                s13 s13Var = pVar3.r;
                if (s13Var != null) {
                    s13Var.setVisibility(0);
                }
                t7 t7Var = pVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().h4 = new cz2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), (byte) 21);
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
                vi8 vi8Var3 = pVar3.d1;
                if (vi8Var3 != null) {
                    vi8Var3.c(3);
                    return;
                }
                return;
            default:
                ck8 ck8Var = (ck8) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                int size8 = arrayList7.size();
                while (i7 < size8) {
                    Object obj4 = arrayList7.get(i7);
                    i7++;
                    cq7 messagesController = ck8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    ck8Var.getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj4, new kk7(messagesController, (byte) 27));
                }
                return;
        }
    }
}
