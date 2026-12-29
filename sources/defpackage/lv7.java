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
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class lv7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lv7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        switch (this.a) {
            case 0:
                ((ov7) this.c).k(yv1.ra(((k2d) this.b).id));
                return;
            case 1:
                ((ic5) this.c).a((k2d) this.b);
                return;
            case 2:
                ((bw0) this.c).a((String) this.b);
                return;
            case 3:
                dw7 dw7Var = (dw7) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((ew7) entry.getValue()).a);
                        ((ew7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(dw7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(dw7Var.a())) {
                        ug4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 4:
                dw7 dw7Var2 = (dw7) this.c;
                ArrayList arrayList2 = dw7Var2.e;
                uw4 uw4Var = dw7Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.b).entrySet()) {
                    if (!uw4Var.containsKey(entry2.getKey())) {
                        uw4Var.put((String) entry2.getKey(), (ew7) entry2.getValue());
                    }
                }
                dw7Var2.c = true;
                dw7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i5 < size2) {
                    Object obj2 = arrayList3.get(i5);
                    i5++;
                    ((Runnable) obj2).run();
                }
                return;
            case 5:
                a.b.sendBroadcast((Intent) this.c);
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 6:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.c).a, "setAppBadgeCount", (String) null, (Bundle) this.b);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 7:
                Uri uri = (Uri) this.c;
                File file2 = (File) this.b;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        ug4.g(e4, true);
                        return;
                    }
                }
                return;
            case 8:
                dz7 dz7Var = (dz7) this.c;
                if (dz7Var.s.remove((String) this.b)) {
                    dz7Var.Z(true);
                    return;
                }
                return;
            case 9:
                ((xz8) this.c).accept((HashSet) this.b);
                return;
            case 10:
                dz7 dz7Var2 = (dz7) this.c;
                sp6 sp6Var = (sp6) this.b;
                ArrayList arrayList4 = dz7Var2.b;
                ArrayList arrayList5 = dz7Var2.a;
                int m = sp6Var.m();
                boolean z = false;
                for (int i6 = 0; i6 < m; i6++) {
                    sp6Var.j(i6);
                    ArrayList arrayList6 = (ArrayList) sp6Var.n(i6);
                    int size3 = arrayList6.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        dc7 dc7Var = (dc7) arrayList6.get(i7);
                        boolean z2 = dc7Var.J;
                        TLRPC.Message message = dc7Var.k;
                        if (z2) {
                            j = dc7.E0(message);
                        } else {
                            long j3 = message.peer_id.channel_id;
                            if (j3 != 0) {
                                j = -j3;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) dz7Var2.c.f(j);
                        if (sparseArray != null) {
                            dc7 dc7Var2 = (dc7) sparseArray.get(dc7Var.j1());
                            if (dc7Var2 != null && (dc7Var2.I || dc7Var2.J)) {
                                dc7Var2 = null;
                            }
                            if (dc7Var2 != null) {
                                sparseArray.put(dc7Var.j1(), dc7Var);
                                int indexOf = arrayList5.indexOf(dc7Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, dc7Var);
                                }
                                int indexOf2 = arrayList4.indexOf(dc7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, dc7Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    dz7Var2.Z(false);
                    return;
                }
                return;
            case 11:
                ((NotificationsCustomSettingsActivity) this.c).v0((ArrayList) this.b);
                return;
            case 12:
                ((dz0[]) this.c)[0] = null;
                n08.a = null;
                ((boolean[]) this.b)[0] = true;
                return;
            case 13:
                dc7 dc7Var3 = (dc7) this.b;
                z92 z92Var = ((a18) this.c).a;
                if (z92Var.getMessageObject() == dc7Var3) {
                    z92Var.e0(dc7Var3, true);
                    z92Var.requestLayout();
                    return;
                }
                return;
            case 14:
                v41.b0((e) this.c).g0((TLRPC.TL_error) this.b, false);
                return;
            case 15:
                g18 g18Var = (g18) this.c;
                fs6 fs6Var = (fs6) this.b;
                g18Var.c = fs6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(fs6Var.b);
                sb.append(", ");
                g18Var.e = mob.k(sb, ((long[]) fs6Var.d).length, " packs");
                g18Var.h0();
                return;
            case 16:
                g18 g18Var2 = (g18) this.c;
                File[] listFiles = ((js6) this.b).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    j2 = 0;
                    while (i5 < length) {
                        File file3 = listFiles[i5];
                        if (file3.getName().endsWith(".bin") || file3.getName().contains(".mask")) {
                            file3.delete();
                            j2 = file3.length() + j2;
                        }
                        i5++;
                    }
                } else {
                    j2 = 0;
                }
                nm.h3(new tu(g18Var2, j2, (byte) 22));
                return;
            case 17:
                ((h48) this.c).h0(((v6f) this.b).d);
                return;
            case 18:
                q78 q78Var = (q78) this.c;
                View view = (View) this.b;
                if (view instanceof o74) {
                    o74 o74Var = (o74) view;
                    o74Var.m();
                    q78Var.x0(o74Var, true);
                    return;
                }
                return;
            case 19:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.c;
                tdc tdcVar = (tdc) this.b;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, fj6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tdcVar.geo.lat = fromLocationName.get(0).getLatitude();
                        tdcVar.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                a88 a88Var = (a88) this.c;
                a88Var.v = true;
                RectF f = a88Var.f();
                Object obj3 = a88Var.a.b;
                a88Var.w = new cz((ByteBuffer) a88Var.h(a88Var.f(), true, false, false).c, 0, f);
                a88Var.a(false);
                ((hk9) this.b).run();
                return;
            case 21:
                Runnable runnable = (Runnable) this.b;
                im2[] im2VarArr = ((PasscodeActivity) this.c).n.f;
                int length2 = im2VarArr.length;
                while (i5 < length2) {
                    im2VarArr[i5].E(0.0f);
                    i5++;
                }
                runnable.run();
                return;
            case 22:
                a8 a8Var = (a8) this.b;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((hb2) this.c).c;
                if (!passcodeActivity.H) {
                    i = 2131747185;
                } else {
                    i = 2131747186;
                }
                a8Var.setText(fj6.M0(i, null));
                if (!passcodeActivity.H) {
                    i2 = 2131232291;
                } else {
                    i2 = 2131232309;
                }
                a8Var.setIcon(i2);
                passcodeActivity.F0();
                if (passcodeActivity.y0()) {
                    passcodeActivity.h.setInputType(524417);
                    nm.Y3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.c).h0((mkc) this.b);
                return;
            case 24:
                ((nbf) this.c).a(null, ((Throwable) this.b).getMessage());
                return;
            case 25:
                mb8 mb8Var = (mb8) this.c;
                yp7 yp7Var = (yp7) this.b;
                int[] iArr = mb8Var.y;
                jqc jqcVar = jqc.secureValueTypeDriverLicense;
                jqc jqcVar2 = jqc.secureValueTypeInternalPassport;
                jqc jqcVar3 = jqc.secureValueTypePassport;
                jqc jqcVar4 = jqc.secureValueTypeIdentityCard;
                byte b = yp7Var.a;
                if (b == 2) {
                    if (mb8Var.J.type != jqcVar4) {
                        int size4 = mb8Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size4) {
                                upc upcVar = (upc) mb8Var.K.get(i8);
                                if (upcVar.type == jqcVar4) {
                                    mb8Var.J = upcVar;
                                    mb8Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (mb8Var.J.type != jqcVar3) {
                        int size5 = mb8Var.K.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size5) {
                                upc upcVar2 = (upc) mb8Var.K.get(i9);
                                if (upcVar2.type == jqcVar3) {
                                    mb8Var.J = upcVar2;
                                    mb8Var.b2();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (mb8Var.J.type != jqcVar2) {
                        int size6 = mb8Var.K.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size6) {
                                upc upcVar3 = (upc) mb8Var.K.get(i10);
                                if (upcVar3.type == jqcVar2) {
                                    mb8Var.J = upcVar3;
                                    mb8Var.b2();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && mb8Var.J.type != jqcVar) {
                    int size7 = mb8Var.K.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 < size7) {
                            upc upcVar4 = (upc) mb8Var.K.get(i11);
                            if (upcVar4.type == jqcVar) {
                                mb8Var.J = upcVar4;
                                mb8Var.b2();
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(yp7Var.b)) {
                    mb8Var.c0[0].setText(yp7Var.b);
                }
                if (!TextUtils.isEmpty(yp7Var.d)) {
                    mb8Var.c0[1].setText(yp7Var.d);
                }
                if (!TextUtils.isEmpty(yp7Var.c)) {
                    mb8Var.c0[2].setText(yp7Var.c);
                }
                if (!TextUtils.isEmpty(yp7Var.e)) {
                    mb8Var.c0[7].setText(yp7Var.e);
                }
                int i12 = yp7Var.n;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            mb8Var.x = "female";
                            mb8Var.c0[4].setText(fj6.M0(2131747101, null));
                        }
                    } else {
                        mb8Var.x = "male";
                        mb8Var.c0[4].setText(fj6.M0(2131747040, null));
                    }
                }
                if (!TextUtils.isEmpty(yp7Var.m)) {
                    String str = yp7Var.m;
                    mb8Var.s = str;
                    String str2 = (String) mb8Var.c1.get(str);
                    if (str2 != null) {
                        mb8Var.c0[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(yp7Var.l)) {
                    String str3 = yp7Var.l;
                    mb8Var.w = str3;
                    String str4 = (String) mb8Var.c1.get(str3);
                    if (str4 != null) {
                        mb8Var.c0[6].setText(str4);
                    }
                }
                int i13 = yp7Var.k;
                if (i13 > 0 && yp7Var.j > 0 && yp7Var.i > 0) {
                    mb8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(yp7Var.j), Integer.valueOf(yp7Var.i)));
                }
                int i14 = yp7Var.h;
                if (i14 > 0 && (i3 = yp7Var.g) > 0 && (i4 = yp7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i14;
                    mb8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i14), Integer.valueOf(yp7Var.g), Integer.valueOf(yp7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                mb8Var.c0[8].setText(fj6.M0(2131747026, null));
                return;
            case 26:
                mb8 mb8Var2 = (mb8) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    j6d j6dVar = (j6d) tLObject;
                    mb8Var2.N = j6dVar;
                    if (!TwoStepVerificationActivity.j0(j6dVar, false)) {
                        qk.u0(mb8Var2.getParentActivity(), fj6.M0(2131743235, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.n0(mb8Var2.N);
                    mb8Var2.d2();
                    if (mb8Var2.d0[0].getVisibility() == 0) {
                        mb8Var2.c0[0].requestFocus();
                        nm.J3(mb8Var2.c0[0]);
                    }
                    if (mb8Var2.R0 == 1) {
                        mb8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                mb8 mb8Var3 = (mb8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                if (tL_error == null) {
                    mb8Var3.j1 = true;
                    mb8Var3.V0(true);
                    mb8Var3.finishFragment();
                    return;
                }
                mb8Var3.Y1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    qk.u0(mb8Var3.getParentActivity(), fj6.M0(2131743235, null), true);
                    return;
                } else {
                    mb8Var3.X1(fj6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 28:
                ((hb8) this.c).a.O = ((TLRPC.TL_error) this.b).text;
                return;
            default:
                ((m) this.c).R0(false);
                ((View) this.b).callOnClick();
                return;
        }
    }
}
