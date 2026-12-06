package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.RectF;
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
import java.nio.ByteBuffer;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class sj7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sj7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        h41 Y;
        z31 Q;
        int i = 0;
        switch (this.a) {
            case 0:
                gk7 gk7Var = (gk7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (fk7 fk7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(fk7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7Var.b;
                        Locale locale = Locale.US;
                        long j2 = fk7Var.a;
                        long j3 = fk7Var.b;
                        sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j2 + " AND topic_id = " + j3 + "), " + num + ") WHERE did = " + j2 + " AND topic_id = " + j3).stepThis().dispose();
                    } catch (SQLiteException e) {
                        gk7Var.p(e, true);
                    }
                }
                return;
            case 1:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.c).registerReceiver(new ok((ay2) this.b, (byte) 10), intentFilter);
                return;
            case 2:
                Context context = (Context) this.c;
                ay2 ay2Var = (ay2) ((ok) this.b).b;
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
                    az.i(context, ay2Var);
                    return;
                } else {
                    ay2Var.i(i);
                    return;
                }
            case 3:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + ((String) this.c)));
                intent.putExtra("sms_body", fg6.a0(null, null, 2131748863, "https://telegram.org/dl"));
                ((kq7) this.b).getContext().startActivity(intent);
                return;
            case 4:
                TLRPC.User user = (TLRPC.User) this.c;
                ((kq7) this.b).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.a3(user.id));
                    return;
                }
                return;
            case 5:
                ((j75) this.b).a((TLRPC.User) this.c);
                return;
            case 6:
                rr7 rr7Var = (rr7) this.b;
                uk5 uk5Var = (uk5) this.c;
                rr7Var.getClass();
                ul.D2(uk5Var);
                if (rr7Var.z0 == uk5Var) {
                    rr7Var.z0 = null;
                    return;
                }
                return;
            case 7:
                ((rr7) this.b).e1((TLObject) this.c);
                return;
            case 8:
                ((rr7) this.b).Z0((mr7) this.c);
                return;
            case 9:
                h41.b0((e) this.b).Q(2131624110, 36, (SpannableStringBuilder) this.c).j();
                return;
            case 10:
                ((hs7) this.b).a.presentFragment(gw1.ga(((TLRPC.User) this.c).id));
                return;
            case 11:
                ((hs7) this.b).a.presentFragment(ProfileActivity.a3(((TLRPC.User[]) this.c)[0].id));
                return;
            case 12:
                q11.r(((hs7) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
                return;
            case 13:
                ((v85) this.b).a((TLRPC.User) this.c);
                return;
            case 14:
                ((ov0) this.b).a((String) this.c);
                return;
            case 15:
                ys7 ys7Var = (ys7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((zs7) entry.getValue()).a);
                        ((zs7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(ys7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(ys7Var.a())) {
                        if4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 16:
                ys7 ys7Var2 = (ys7) this.b;
                ArrayList arrayList2 = ys7Var2.e;
                wu4 wu4Var = ys7Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.c).entrySet()) {
                    if (!wu4Var.containsKey(entry2.getKey())) {
                        wu4Var.put((String) entry2.getKey(), (zs7) entry2.getValue());
                    }
                }
                ys7Var2.c = true;
                ys7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i < size2) {
                    Object obj2 = arrayList3.get(i);
                    i++;
                    ((Runnable) obj2).run();
                }
                return;
            case 17:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 18:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 19:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e4) {
                    if4.g(e4, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e5) {
                        if4.g(e5, true);
                        return;
                    }
                }
                return;
            case 20:
                xv7 xv7Var = (xv7) this.b;
                if (xv7Var.s.remove((String) this.c)) {
                    xv7Var.Z(true);
                    return;
                }
                return;
            case 21:
                ((ow8) this.b).accept((HashSet) this.c);
                return;
            case 22:
                xv7 xv7Var2 = (xv7) this.b;
                qm6 qm6Var = (qm6) this.c;
                ArrayList arrayList4 = xv7Var2.b;
                ArrayList arrayList5 = xv7Var2.a;
                int m = qm6Var.m();
                boolean z = false;
                for (int i2 = 0; i2 < m; i2++) {
                    qm6Var.j(i2);
                    ArrayList arrayList6 = (ArrayList) qm6Var.n(i2);
                    int size3 = arrayList6.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        k97 k97Var = (k97) arrayList6.get(i3);
                        boolean z2 = k97Var.J;
                        TLRPC.Message message = k97Var.k;
                        if (z2) {
                            j = k97.B0(message);
                        } else {
                            long j4 = message.peer_id.channel_id;
                            if (j4 != 0) {
                                j = -j4;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) xv7Var2.c.f(j);
                        if (sparseArray != null) {
                            k97 k97Var2 = (k97) sparseArray.get(k97Var.f1());
                            if (k97Var2 != null && (k97Var2.I || k97Var2.J)) {
                                k97Var2 = null;
                            }
                            if (k97Var2 != null) {
                                sparseArray.put(k97Var.f1(), k97Var);
                                int indexOf = arrayList5.indexOf(k97Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, k97Var);
                                }
                                int indexOf2 = arrayList4.indexOf(k97Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, k97Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    xv7Var2.Z(false);
                    return;
                }
                return;
            case 23:
                ((NotificationsCustomSettingsActivity) this.b).n0((ArrayList) this.c);
                return;
            case 24:
                ((qy0[]) this.b)[0] = null;
                ix7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 25:
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.b;
                String str = (String) this.c;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    Y = h41.b0(S2);
                } else {
                    Y = h41.Y();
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
            case 26:
                ((i08) this.b).Z(((yfc) this.c).d);
                return;
            case 27:
                q38 q38Var = (q38) this.b;
                View view = (View) this.c;
                if (view instanceof n64) {
                    n64 n64Var = (n64) view;
                    n64Var.m();
                    q38Var.x0(n64Var, true);
                    return;
                }
                return;
            case 28:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, fg6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
            default:
                a48 a48Var = (a48) this.b;
                a48Var.v = true;
                RectF f = a48Var.f();
                Object obj3 = a48Var.a.b;
                a48Var.w = new jy((ByteBuffer) a48Var.h(a48Var.f(), true, false, false).c, 0, f);
                a48Var.a(false);
                ((kh9) this.c).run();
                return;
        }
    }
}
