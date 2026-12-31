package defpackage;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import java.util.ArrayList;
public final class pti {
    public static final ii6 v = new ii6("MediaSessionManager", null);
    public final Context a;
    public final ne1 b;
    public final eqg c;
    public final tda d;
    public final cu7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final hm2 h;
    public final hm2 i;
    public final kii j;
    public final od9 k;
    public final cgg l;
    public final hoi m;
    public ie9 n;
    public CastDevice o;
    public f17 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public pti(Context context, ne1 ne1Var, eqg eqgVar) {
        tda tdaVar;
        cu7 cu7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        cu7 cu7Var2;
        int size;
        this.a = context;
        this.b = ne1Var;
        this.c = eqgVar;
        ii6 ii6Var = ke1.l;
        z6i.e("Must be called from the main thread.");
        ke1 ke1Var = ke1.n;
        kii kiiVar = null;
        if (ke1Var != null) {
            tdaVar = ke1Var.b();
        } else {
            tdaVar = null;
        }
        this.d = tdaVar;
        le1 le1Var = ne1Var.f;
        if (le1Var == null) {
            cu7Var = null;
        } else {
            cu7Var = le1Var.d;
        }
        this.e = cu7Var;
        this.m = new hoi(this, (byte) 2);
        if (le1Var == null) {
            str = null;
        } else {
            str = le1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (le1Var == null) {
            str2 = null;
        } else {
            str2 = le1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        hm2 hm2Var = new hm2(context);
        this.h = hm2Var;
        hm2Var.f = new y6g(this, (byte) 12);
        hm2 hm2Var2 = new hm2(context);
        this.i = hm2Var2;
        hm2Var2.f = new w6b(this, (byte) 22);
        this.k = new od9(Looper.getMainLooper(), (byte) 3);
        ii6 ii6Var2 = kii.u;
        le1 le1Var2 = ne1Var.f;
        if (le1Var2 != null && (cu7Var2 = le1Var2.d) != null) {
            r6h r6hVar = cu7Var2.Z;
            if (r6hVar != null) {
                ArrayList a = cui.a(r6hVar);
                int[] b = cui.b(r6hVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(ii6Var2.a, ii6Var2.d(js7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            kiiVar = new kii(context);
        }
        this.j = kiiVar;
        this.l = new cgg(this, (byte) 12);
    }

    public final void a(ie9 ie9Var, CastDevice castDevice) {
        le1 le1Var;
        ComponentName componentName;
        ne1 ne1Var = this.b;
        if (ne1Var == null) {
            le1Var = null;
        } else {
            le1Var = ne1Var.f;
        }
        if (!this.q && ne1Var != null && le1Var != null && this.e != null && ie9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = ie9Var;
            ie9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (le1Var.f) {
                f17 f17Var = new f17(context, "CastMediaSession", componentName, broadcast);
                this.p = f17Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    cu cuVar = MediaMetadataCompat.d;
                    if (cuVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) cuVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        qf6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        f17Var.q0(new MediaMetadataCompat(bundle));
                    }
                }
                f17Var.m0(new en7(this, (byte) 2), null);
                f17Var.k0(true);
                this.c.T(f17Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pti.b():void");
    }

    public final long c(String str, int i, Bundle bundle) {
        long j;
        int hashCode = str.hashCode();
        if (hashCode != -945151566) {
            if (hashCode != -945080078) {
                if (hashCode == 235550565 && str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    int i2 = 3;
                    if (i == 3) {
                        j = 514;
                    } else {
                        i2 = i;
                        j = 512;
                    }
                    if (i2 != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                ie9 ie9Var = this.n;
                if (ie9Var != null && ie9Var.h()) {
                    y37 e = ie9Var.e();
                    z6i.h(e);
                    if ((e.n & 128) == 0 && e.J == 0) {
                        Integer num = (Integer) e.R.get(e.c);
                        if (num != null && num.intValue() > 0) {
                            return 16L;
                        }
                    } else {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
            ie9 ie9Var2 = this.n;
            if (ie9Var2 != null && ie9Var2.h()) {
                y37 e2 = ie9Var2.e();
                z6i.h(e2);
                if ((e2.n & 64) == 0 && e2.J == 0) {
                    Integer num2 = (Integer) e2.R.get(e2.c);
                    if (num2 != null && num2.intValue() < e2.K.size() - 1) {
                        return 32L;
                    }
                } else {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(dx6 dx6Var) {
        p6g p6gVar;
        le1 le1Var = this.b.f;
        if (le1Var != null) {
            le1Var.b();
        }
        ArrayList arrayList = dx6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            p6gVar = (p6g) dx6Var.a.get(0);
        } else {
            p6gVar = null;
        }
        if (p6gVar == null) {
            return null;
        }
        return p6gVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        gx6 gx6Var;
        String str;
        MediaMetadata metadata;
        f17 f17Var = this.p;
        if (f17Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        f17 f17Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (f17Var2 != null && (metadata = ((a) ((nw3) f17Var2.c).b).a.getMetadata()) != null) {
            cu cuVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            gx6Var = new gx6();
        } else {
            gx6Var = new gx6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        gx6Var.h(str, bitmap);
        f17Var.q0(new MediaMetadataCompat(gx6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.is7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pti.f(android.support.v4.media.session.f, java.lang.String, is7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            od9 od9Var = this.k;
            cgg cggVar = this.l;
            if (cggVar != null) {
                od9Var.removeCallbacks(cggVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    od9Var.postDelayed(cggVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        kii kiiVar = this.j;
        if (kiiVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            hm2 hm2Var = kiiVar.i;
            hm2Var.P();
            hm2Var.f = null;
            NotificationManager notificationManager = kiiVar.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (!this.b.h) {
            return;
        }
        this.k.removeCallbacks(this.l);
        Context context = this.a;
        Intent intent = new Intent(context, ReconnectionService.class);
        intent.setPackage(context.getPackageName());
        context.stopService(intent);
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat b;
        f17 f17Var;
        dx6 dx6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        gx6 gx6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        r6h r6hVar;
        long j3;
        int i2;
        f17 f17Var2 = this.p;
        if (f17Var2 != null) {
            s07 s07Var = (s07) f17Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ie9 ie9Var = this.n;
            cu7 cu7Var = this.e;
            if (ie9Var != null && this.j != null) {
                if (ie9Var.s() != 0 && !ie9Var.j()) {
                    j2 = ie9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (cu7Var != null) {
                        r6hVar = cu7Var.Z;
                    } else {
                        r6hVar = null;
                    }
                    ie9 ie9Var2 = this.n;
                    if (ie9Var2 != null && !ie9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (r6hVar != null) {
                        ArrayList a = cui.a(r6hVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                is7 is7Var = (is7) obj;
                                int i4 = size;
                                String str = is7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, is7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (cu7Var != null) {
                        ArrayList arrayList2 = cu7Var.a;
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            ArrayList arrayList3 = arrayList2;
                            String str2 = (String) obj2;
                            if (!TextUtils.equals(str2, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str2, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str2, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                i2 = size2;
                                f(fVar, str2, null);
                            } else {
                                i2 = size2;
                                j3 |= c(str2, i, bundle);
                            }
                            size2 = i2;
                            arrayList2 = arrayList3;
                        }
                    }
                    fVar.e = j3;
                    b = fVar.b();
                }
            } else {
                b = fVar.b();
            }
            f17Var2.r0(b);
            if (cu7Var != null && cu7Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (cu7Var != null && cu7Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                s07Var.a.setExtras(bundle);
            }
            if (i != 0) {
                if (this.n != null) {
                    ComponentName componentName = this.f;
                    if (componentName == null) {
                        activity = null;
                    } else {
                        Intent intent = new Intent();
                        intent.setComponent(componentName);
                        activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
                    }
                    if (activity != null) {
                        s07Var.a.setSessionActivity(activity);
                    }
                }
                ie9 ie9Var3 = this.n;
                if (ie9Var3 != null && (f17Var = this.p) != null && mediaInfo != null && (dx6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = dx6Var.b;
                    if (ie9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    dx6.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    dx6.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    f17 f17Var3 = this.p;
                    if (f17Var3 != null && (metadata = ((a) ((nw3) f17Var3.c).b).a.getMetadata()) != null) {
                        cu cuVar = MediaMetadataCompat.d;
                        Parcel obtain = Parcel.obtain();
                        metadata.writeToParcel(obtain, 0);
                        obtain.setDataPosition(0);
                        mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                        obtain.recycle();
                        mediaMetadataCompat.b = metadata;
                    } else {
                        mediaMetadataCompat = null;
                    }
                    if (mediaMetadataCompat == null) {
                        gx6Var = new gx6();
                    } else {
                        gx6Var = new gx6(mediaMetadataCompat);
                    }
                    gx6Var.i(j);
                    if (string != null) {
                        gx6Var.j("android.media.metadata.TITLE", string);
                        gx6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        gx6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    f17Var.q0(new MediaMetadataCompat(gx6Var.a));
                    Uri d = d(dx6Var);
                    if (d != null) {
                        this.h.O(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(dx6Var);
                    if (d2 != null) {
                        this.i.O(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            f17Var2.q0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
