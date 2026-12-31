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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class dr7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dr7(Object obj, Object obj2, byte b) {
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
                ((sca) this.c).C(wu1.ra(((s8d) this.b).id));
                return;
            case 1:
                ((o95) this.c).a((s8d) this.b);
                return;
            case 2:
                ((qv0) this.c).a((String) this.b);
                return;
            case 3:
                vr7 vr7Var = (vr7) this.c;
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
                        serializedData.writeString(((wr7) entry.getValue()).a);
                        ((wr7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(vr7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(vr7Var.a())) {
                        qe4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 4:
                vr7 vr7Var2 = (vr7) this.c;
                ArrayList arrayList2 = vr7Var2.e;
                eu4 eu4Var = vr7Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.b).entrySet()) {
                    if (!eu4Var.containsKey(entry2.getKey())) {
                        eu4Var.put((String) entry2.getKey(), (wr7) entry2.getValue());
                    }
                }
                vr7Var2.c = true;
                vr7Var2.d = false;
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
                    qe4.g(e2, true);
                    return;
                }
            case 7:
                Uri uri = (Uri) this.c;
                File file2 = (File) this.b;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                        return;
                    }
                }
                return;
            case 8:
                vu7 vu7Var = (vu7) this.c;
                if (vu7Var.s.remove((String) this.b)) {
                    vu7Var.c0(true);
                    return;
                }
                return;
            case 9:
                ((xu8) this.c).accept((HashSet) this.b);
                return;
            case 10:
                vu7 vu7Var2 = (vu7) this.c;
                bm6 bm6Var = (bm6) this.b;
                ArrayList arrayList4 = vu7Var2.b;
                ArrayList arrayList5 = vu7Var2.a;
                int m = bm6Var.m();
                boolean z = false;
                for (int i6 = 0; i6 < m; i6++) {
                    bm6Var.j(i6);
                    ArrayList arrayList6 = (ArrayList) bm6Var.n(i6);
                    int size3 = arrayList6.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        z77 z77Var = (z77) arrayList6.get(i7);
                        boolean z2 = z77Var.J;
                        fac facVar = z77Var.k;
                        if (z2) {
                            j = z77.E0(facVar);
                        } else {
                            long j3 = facVar.peer_id.channel_id;
                            if (j3 != 0) {
                                j = -j3;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) vu7Var2.c.f(j);
                        if (sparseArray != null) {
                            z77 z77Var2 = (z77) sparseArray.get(z77Var.j1());
                            if (z77Var2 != null && (z77Var2.I || z77Var2.J)) {
                                z77Var2 = null;
                            }
                            if (z77Var2 != null) {
                                sparseArray.put(z77Var.j1(), z77Var);
                                int indexOf = arrayList5.indexOf(z77Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, z77Var);
                                }
                                int indexOf2 = arrayList4.indexOf(z77Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, z77Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    vu7Var2.c0(false);
                    return;
                }
                return;
            case 11:
                ((NotificationsCustomSettingsActivity) this.c).u0((ArrayList) this.b);
                return;
            case 12:
                ((sy0[]) this.c)[0] = null;
                gw7.a = null;
                ((boolean[]) this.b)[0] = true;
                return;
            case 13:
                z77 z77Var3 = (z77) this.b;
                s82 s82Var = ((tw7) this.c).a;
                if (s82Var.getMessageObject() == z77Var3) {
                    s82Var.c0(z77Var3, true);
                    s82Var.requestLayout();
                    return;
                }
                return;
            case 14:
                j41.b0((e) this.c).f0((jxb) this.b, false);
                return;
            case 15:
                yw7 yw7Var = (yw7) this.c;
                mo6 mo6Var = (mo6) this.b;
                yw7Var.c = mo6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(mo6Var.b);
                sb.append(", ");
                yw7Var.e = loa.l(sb, ((long[]) mo6Var.d).length, " packs");
                yw7Var.e0();
                return;
            case 16:
                yw7 yw7Var2 = (yw7) this.c;
                File[] listFiles = ((qo6) this.b).b.listFiles();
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
                pm.h3(new uu(yw7Var2, j2, (byte) 22));
                return;
            case 17:
                ((xz7) this.c).e0(((aff) this.b).d);
                return;
            case 18:
                g38 g38Var = (g38) this.c;
                View view = (View) this.b;
                if (view instanceof p54) {
                    p54 p54Var = (p54) view;
                    p54Var.m();
                    g38Var.x0(p54Var, true);
                    return;
                }
                return;
            case 19:
                mfc mfcVar = (mfc) this.c;
                y9c y9cVar = (y9c) this.b;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, rf6.D0().y).getFromLocationName(mfcVar.title, 1);
                    if (fromLocationName.size() > 0) {
                        y9cVar.geo.lat = fromLocationName.get(0).getLatitude();
                        y9cVar.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                q38 q38Var = (q38) this.c;
                q38Var.v = true;
                RectF f = q38Var.f();
                Object obj3 = q38Var.a.b;
                q38Var.w = new yy((ByteBuffer) q38Var.h(q38Var.f(), true, false, false).c, 0, f);
                q38Var.a(false);
                ((xe9) this.b).run();
                return;
            case 21:
                Runnable runnable = (Runnable) this.b;
                vk2[] vk2VarArr = ((PasscodeActivity) this.c).n.f;
                int length2 = vk2VarArr.length;
                while (i5 < length2) {
                    vk2VarArr[i5].E(0.0f);
                    i5++;
                }
                runnable.run();
                return;
            case 22:
                c8 c8Var = (c8) this.b;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((aa2) this.c).c;
                if (!passcodeActivity.H) {
                    i = 2131747185;
                } else {
                    i = 2131747186;
                }
                c8Var.setText(rf6.M0(i, null));
                if (!passcodeActivity.H) {
                    i2 = 2131232291;
                } else {
                    i2 = 2131232309;
                }
                c8Var.setIcon(i2);
                passcodeActivity.E0();
                if (passcodeActivity.x0()) {
                    passcodeActivity.h.setInputType(524417);
                    pm.Y3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 23:
                ((PasskeysActivity) this.c).e0((tmc) this.b);
                return;
            case 24:
                ((rjf) this.c).a(null, ((Throwable) this.b).getMessage());
                return;
            case 25:
                x68 x68Var = (x68) this.c;
                sl7 sl7Var = (sl7) this.b;
                int[] iArr = x68Var.y;
                suc sucVar = suc.secureValueTypeDriverLicense;
                suc sucVar2 = suc.secureValueTypeInternalPassport;
                suc sucVar3 = suc.secureValueTypePassport;
                suc sucVar4 = suc.secureValueTypeIdentityCard;
                byte b = sl7Var.a;
                if (b == 2) {
                    if (x68Var.J.type != sucVar4) {
                        int size4 = x68Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size4) {
                                duc ducVar = (duc) x68Var.K.get(i8);
                                if (ducVar.type == sucVar4) {
                                    x68Var.J = ducVar;
                                    x68Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (x68Var.J.type != sucVar3) {
                        int size5 = x68Var.K.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size5) {
                                duc ducVar2 = (duc) x68Var.K.get(i9);
                                if (ducVar2.type == sucVar3) {
                                    x68Var.J = ducVar2;
                                    x68Var.b2();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (x68Var.J.type != sucVar2) {
                        int size6 = x68Var.K.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size6) {
                                duc ducVar3 = (duc) x68Var.K.get(i10);
                                if (ducVar3.type == sucVar2) {
                                    x68Var.J = ducVar3;
                                    x68Var.b2();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && x68Var.J.type != sucVar) {
                    int size7 = x68Var.K.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 < size7) {
                            duc ducVar4 = (duc) x68Var.K.get(i11);
                            if (ducVar4.type == sucVar) {
                                x68Var.J = ducVar4;
                                x68Var.b2();
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(sl7Var.b)) {
                    x68Var.c0[0].setText(sl7Var.b);
                }
                if (!TextUtils.isEmpty(sl7Var.d)) {
                    x68Var.c0[1].setText(sl7Var.d);
                }
                if (!TextUtils.isEmpty(sl7Var.c)) {
                    x68Var.c0[2].setText(sl7Var.c);
                }
                if (!TextUtils.isEmpty(sl7Var.e)) {
                    x68Var.c0[7].setText(sl7Var.e);
                }
                int i12 = sl7Var.n;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            x68Var.x = "female";
                            x68Var.c0[4].setText(rf6.M0(2131747101, null));
                        }
                    } else {
                        x68Var.x = "male";
                        x68Var.c0[4].setText(rf6.M0(2131747040, null));
                    }
                }
                if (!TextUtils.isEmpty(sl7Var.m)) {
                    String str = sl7Var.m;
                    x68Var.s = str;
                    String str2 = (String) x68Var.c1.get(str);
                    if (str2 != null) {
                        x68Var.c0[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(sl7Var.l)) {
                    String str3 = sl7Var.l;
                    x68Var.w = str3;
                    String str4 = (String) x68Var.c1.get(str3);
                    if (str4 != null) {
                        x68Var.c0[6].setText(str4);
                    }
                }
                int i13 = sl7Var.k;
                if (i13 > 0 && sl7Var.j > 0 && sl7Var.i > 0) {
                    x68Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(sl7Var.j), Integer.valueOf(sl7Var.i)));
                }
                int i14 = sl7Var.h;
                if (i14 > 0 && (i3 = sl7Var.g) > 0 && (i4 = sl7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i14;
                    x68Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i14), Integer.valueOf(sl7Var.g), Integer.valueOf(sl7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                x68Var.c0[8].setText(rf6.M0(2131747026, null));
                return;
            case 26:
                x68 x68Var2 = (x68) this.c;
                TLObject tLObject = (TLObject) this.b;
                if (tLObject != null) {
                    led ledVar = (led) tLObject;
                    x68Var2.N = ledVar;
                    if (!TwoStepVerificationActivity.i0(ledVar, false)) {
                        sk.u0(x68Var2.getParentActivity(), rf6.M0(2131743233, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.m0(x68Var2.N);
                    x68Var2.d2();
                    if (x68Var2.d0[0].getVisibility() == 0) {
                        x68Var2.c0[0].requestFocus();
                        pm.J3(x68Var2.c0[0]);
                    }
                    if (x68Var2.R0 == 1) {
                        x68Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                x68 x68Var3 = (x68) this.c;
                jxb jxbVar = (jxb) this.b;
                if (jxbVar == null) {
                    x68Var3.j1 = true;
                    x68Var3.V0(true);
                    x68Var3.finishFragment();
                    return;
                }
                x68Var3.Y1(false, false);
                if ("APP_VERSION_OUTDATED".equals(jxbVar.text)) {
                    sk.u0(x68Var3.getParentActivity(), rf6.M0(2131743233, null), true);
                    return;
                } else {
                    x68Var3.X1(rf6.M0(2131689472, null), jxbVar.text);
                    return;
                }
            case 28:
                ((s68) this.c).b.O = ((jxb) this.b).text;
                return;
            default:
                ((m) this.c).R0(false);
                ((View) this.b).callOnClick();
                return;
        }
    }
}
