package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Address;
import android.location.Geocoder;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class mj7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mj7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        c41 Y;
        u31 Q;
        int i = 0;
        switch (this.a) {
            case 0:
                ak7 ak7Var = (ak7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (zj7 zj7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(zj7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase = ak7Var.b;
                        Locale locale = Locale.US;
                        long j2 = zj7Var.a;
                        long j3 = zj7Var.b;
                        sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j2 + " AND topic_id = " + j3 + "), " + num + ") WHERE did = " + j2 + " AND topic_id = " + j3).stepThis().dispose();
                    } catch (SQLiteException e) {
                        ak7Var.p(e, true);
                    }
                }
                return;
            case 1:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.c).registerReceiver(new ik((vx2) this.b, (byte) 10), intentFilter);
                return;
            case 2:
                Context context = (Context) this.c;
                vx2 vx2Var = (vx2) ((ik) this.b).b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i = type != 9 ? 8 : 7;
                                        }
                                        i = 5;
                                    }
                                }
                                i = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i = 4;
                                    break;
                                case 13:
                                    i = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i = 6;
                                    break;
                                case 18:
                                    i = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 31 && i == 5) {
                    vy.i(context, vx2Var);
                    return;
                } else {
                    vx2Var.i(i);
                    return;
                }
            case 3:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", ag6.a0(null, null, 2131748862, "https://telegram.org/dl"));
                ((eq7) this.b).getContext().startActivity(intent);
                return;
            case 4:
                TLRPC.User user = (TLRPC.User) this.c;
                ((eq7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(user.id));
                    return;
                }
                return;
            case 5:
                ((d75) this.b).a((TLRPC.User) this.c);
                return;
            case 6:
                lr7 lr7Var = (lr7) this.b;
                ok5 ok5Var = (ok5) this.c;
                lr7Var.getClass();
                pl.D2(ok5Var);
                if (lr7Var.z0 == ok5Var) {
                    lr7Var.z0 = null;
                    return;
                }
                return;
            case 7:
                lr7 lr7Var2 = (lr7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = lr7Var2.c;
                hr7[] hr7VarArr = lr7Var2.b;
                HashSet hashSet = lr7Var2.e;
                HashSet hashSet2 = lr7Var2.d;
                if (!lr7Var2.h) {
                    lr7Var2.n = false;
                    if (!(tLObject instanceof TL_feed.TL_interestCategories)) {
                        lr7Var2.r = true;
                        lr7Var2.T1(hr7VarArr[0]);
                        return;
                    }
                    TL_feed.TL_interestCategories tL_interestCategories = (TL_feed.TL_interestCategories) tLObject;
                    arrayList.clear();
                    arrayList.addAll(tL_interestCategories.categories);
                    if (!lr7Var2.f && hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(tL_interestCategories.selected);
                        hashSet.clear();
                        hashSet.addAll(tL_interestCategories.selected);
                    }
                    lr7Var2.U1(false);
                    lr7Var2.T1(hr7VarArr[0]);
                    return;
                }
                return;
            case 8:
                ((lr7) this.b).Y0((gr7) this.c);
                return;
            case 9:
                c41.b0((e) this.b).Q(2131624109, 36, (SpannableStringBuilder) this.c).j();
                return;
            case 10:
                ((bs7) this.b).a.presentFragment(bw1.ga(((TLRPC.User) this.c).id));
                return;
            case 11:
                ((bs7) this.b).a.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) this.c)[0].id));
                return;
            case 12:
                l11.r(((bs7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 13:
                ((p85) this.b).a((TLRPC.User) this.c);
                return;
            case 14:
                ((js7) this.b).a(Boolean.valueOf(((TLObject) this.c) instanceof TLRPC.TL_boolTrue));
                return;
            case 15:
                ((jv0) this.b).a((String) this.c);
                return;
            case 16:
                rs7 rs7Var = (rs7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList2.size());
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((ss7) entry.getValue()).a);
                        ((ss7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(rs7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(rs7Var.a())) {
                        ef4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 17:
                rs7 rs7Var2 = (rs7) this.b;
                ArrayList arrayList3 = rs7Var2.e;
                su4 su4Var = rs7Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.c).entrySet()) {
                    if (!su4Var.containsKey(entry2.getKey())) {
                        su4Var.put((String) entry2.getKey(), (ss7) entry2.getValue());
                    }
                }
                rs7Var2.c = true;
                rs7Var2.d = false;
                ArrayList arrayList4 = new ArrayList(arrayList3);
                arrayList3.clear();
                int size2 = arrayList4.size();
                while (i < size2) {
                    Object obj2 = arrayList4.get(i);
                    i++;
                    ((Runnable) obj2).run();
                }
                return;
            case 18:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 19:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            case 20:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e4) {
                    ef4.g(e4, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e5) {
                        ef4.g(e5, true);
                        return;
                    }
                }
                return;
            case 21:
                qv7 qv7Var = (qv7) this.b;
                if (qv7Var.s.remove((String) this.c)) {
                    qv7Var.Z(true);
                    return;
                }
                return;
            case 22:
                ((kw8) this.b).accept((HashSet) this.c);
                return;
            case 23:
                qv7 qv7Var2 = (qv7) this.b;
                lm6 lm6Var = (lm6) this.c;
                ArrayList arrayList5 = qv7Var2.b;
                ArrayList arrayList6 = qv7Var2.a;
                int m = lm6Var.m();
                boolean z = false;
                for (int i2 = 0; i2 < m; i2++) {
                    lm6Var.j(i2);
                    ArrayList arrayList7 = (ArrayList) lm6Var.n(i2);
                    int size3 = arrayList7.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        e97 e97Var = (e97) arrayList7.get(i3);
                        boolean z2 = e97Var.J;
                        TLRPC.Message message = e97Var.k;
                        if (z2) {
                            j = e97.B0(message);
                        } else {
                            long j4 = message.peer_id.channel_id;
                            if (j4 != 0) {
                                j = -j4;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) qv7Var2.c.f(j);
                        if (sparseArray != null) {
                            e97 e97Var2 = (e97) sparseArray.get(e97Var.f1());
                            if (e97Var2 != null && (e97Var2.I || e97Var2.J)) {
                                e97Var2 = null;
                            }
                            if (e97Var2 != null) {
                                sparseArray.put(e97Var.f1(), e97Var);
                                int indexOf = arrayList6.indexOf(e97Var2);
                                if (indexOf >= 0) {
                                    arrayList6.set(indexOf, e97Var);
                                }
                                int indexOf2 = arrayList5.indexOf(e97Var2);
                                if (indexOf2 >= 0) {
                                    arrayList5.set(indexOf2, e97Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    qv7Var2.Z(false);
                    return;
                }
                return;
            case 24:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
            case 25:
                ((ly0[]) this.b)[0] = null;
                bx7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 26:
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
            case 27:
                ((b08) this.b).Z(((rfc) this.c).d);
                return;
            case 28:
                j38 j38Var = (j38) this.b;
                View view = (View) this.c;
                if (view instanceof j64) {
                    j64 j64Var = (j64) view;
                    j64Var.m();
                    j38Var.E0(j64Var, true);
                    return;
                }
                return;
            default:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ag6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
