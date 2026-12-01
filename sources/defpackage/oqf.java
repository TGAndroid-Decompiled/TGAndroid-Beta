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
public final class oqf {
    public static final oh6 v = new oh6("MediaSessionManager", null);
    public final Context a;
    public final zd1 b;
    public final xmd c;
    public final vea d;
    public final qs7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final dn2 h;
    public final dn2 i;
    public final hff j;
    public final rd9 k;
    public final wmd l;
    public final glf m;
    public le9 n;
    public CastDevice o;
    public u07 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public oqf(Context context, zd1 zd1Var, xmd xmdVar) {
        vea veaVar;
        qs7 qs7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        qs7 qs7Var2;
        int size;
        this.a = context;
        this.b = zd1Var;
        this.c = xmdVar;
        oh6 oh6Var = wd1.l;
        t1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        hff hffVar = null;
        if (wd1Var != null) {
            veaVar = wd1Var.b();
        } else {
            veaVar = null;
        }
        this.d = veaVar;
        xd1 xd1Var = zd1Var.f;
        if (xd1Var == null) {
            qs7Var = null;
        } else {
            qs7Var = xd1Var.d;
        }
        this.e = qs7Var;
        this.m = new glf(this, (byte) 2);
        if (xd1Var == null) {
            str = null;
        } else {
            str = xd1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (xd1Var == null) {
            str2 = null;
        } else {
            str2 = xd1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        dn2 dn2Var = new dn2(context);
        this.h = dn2Var;
        dn2Var.f = new r3e(this);
        dn2 dn2Var2 = new dn2(context);
        this.i = dn2Var2;
        dn2Var2.f = new gge(this);
        this.k = new rd9(Looper.getMainLooper(), (byte) 3);
        oh6 oh6Var2 = hff.u;
        xd1 xd1Var2 = zd1Var.f;
        if (xd1Var2 != null && (qs7Var2 = xd1Var2.d) != null) {
            j3e j3eVar = qs7Var2.W;
            if (j3eVar != null) {
                ArrayList a = brf.a(j3eVar);
                int[] b = brf.b(j3eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(oh6Var2.a, oh6Var2.d(xq7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(oh6Var2.a, oh6Var2.d(xq7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(oh6Var2.a, oh6Var2.d(xq7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(oh6Var2.a, oh6Var2.d(xq7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            hffVar = new hff(context);
        }
        this.j = hffVar;
        this.l = new wmd(this, (byte) 6);
    }

    public final void a(le9 le9Var, CastDevice castDevice) {
        xd1 xd1Var;
        ComponentName componentName;
        zd1 zd1Var = this.b;
        if (zd1Var == null) {
            xd1Var = null;
        } else {
            xd1Var = zd1Var.f;
        }
        if (!this.q && zd1Var != null && xd1Var != null && this.e != null && le9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = le9Var;
            le9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (xd1Var.f) {
                u07 u07Var = new u07(context, "CastMediaSession", componentName, broadcast);
                this.p = u07Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    os osVar = MediaMetadataCompat.d;
                    if (osVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) osVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        te6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        u07Var.s0(new MediaMetadataCompat(bundle));
                    }
                }
                u07Var.p0(new ym7(this, (byte) 1), null);
                u07Var.m0(true);
                this.c.T(u07Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqf.b():void");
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
                le9 le9Var = this.n;
                if (le9Var != null && le9Var.h()) {
                    m37 e = le9Var.e();
                    t1f.h(e);
                    if ((e.n & 128) == 0 && e.G == 0) {
                        Integer num = (Integer) e.O.get(e.c);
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
            le9 le9Var2 = this.n;
            if (le9Var2 != null && le9Var2.h()) {
                m37 e2 = le9Var2.e();
                t1f.h(e2);
                if ((e2.n & 64) == 0 && e2.G == 0) {
                    Integer num2 = (Integer) e2.O.get(e2.c);
                    if (num2 != null && num2.intValue() < e2.H.size() - 1) {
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

    public final Uri d(pw6 pw6Var) {
        z2d z2dVar;
        xd1 xd1Var = this.b.f;
        if (xd1Var != null) {
            xd1Var.b();
        }
        ArrayList arrayList = pw6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            z2dVar = (z2d) pw6Var.a.get(0);
        } else {
            z2dVar = null;
        }
        if (z2dVar == null) {
            return null;
        }
        return z2dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        sq3 sq3Var;
        String str;
        MediaMetadata metadata;
        u07 u07Var = this.p;
        if (u07Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        u07 u07Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (u07Var2 != null && (metadata = ((a) ((zo4) u07Var2.c).b).a.getMetadata()) != null) {
            os osVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            sq3Var = new sq3();
        } else {
            sq3Var = new sq3(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        sq3Var.O(str, bitmap);
        u07Var.s0(new MediaMetadataCompat((Bundle) sq3Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.wq7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqf.f(android.support.v4.media.session.f, java.lang.String, wq7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            rd9 rd9Var = this.k;
            wmd wmdVar = this.l;
            if (wmdVar != null) {
                rd9Var.removeCallbacks(wmdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    rd9Var.postDelayed(wmdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        hff hffVar = this.j;
        if (hffVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            dn2 dn2Var = hffVar.i;
            dn2Var.K();
            dn2Var.f = null;
            NotificationManager notificationManager = hffVar.b;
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
        u07 u07Var;
        pw6 pw6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        sq3 sq3Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        j3e j3eVar;
        long j3;
        int i2;
        u07 u07Var2 = this.p;
        if (u07Var2 != null) {
            h07 h07Var = (h07) u07Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            le9 le9Var = this.n;
            qs7 qs7Var = this.e;
            if (le9Var != null && this.j != null) {
                if (le9Var.s() != 0 && !le9Var.j()) {
                    j2 = le9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (qs7Var != null) {
                        j3eVar = qs7Var.W;
                    } else {
                        j3eVar = null;
                    }
                    le9 le9Var2 = this.n;
                    if (le9Var2 != null && !le9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (j3eVar != null) {
                        ArrayList a = brf.a(j3eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                wq7 wq7Var = (wq7) obj;
                                int i4 = size;
                                String str = wq7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, wq7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (qs7Var != null) {
                        ArrayList arrayList2 = qs7Var.a;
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
            u07Var2.t0(b);
            if (qs7Var != null && qs7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (qs7Var != null && qs7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                h07Var.a.setExtras(bundle);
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
                        h07Var.a.setSessionActivity(activity);
                    }
                }
                le9 le9Var3 = this.n;
                if (le9Var3 != null && (u07Var = this.p) != null && mediaInfo != null && (pw6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = pw6Var.b;
                    if (le9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    pw6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    pw6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    u07 u07Var3 = this.p;
                    if (u07Var3 != null && (metadata = ((a) ((zo4) u07Var3.c).b).a.getMetadata()) != null) {
                        os osVar = MediaMetadataCompat.d;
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
                        sq3Var = new sq3();
                    } else {
                        sq3Var = new sq3(mediaMetadataCompat);
                    }
                    sq3Var.Q(j);
                    if (string != null) {
                        sq3Var.R("android.media.metadata.TITLE", string);
                        sq3Var.R("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        sq3Var.R("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    u07Var.s0(new MediaMetadataCompat((Bundle) sq3Var.a));
                    Uri d = d(pw6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(pw6Var);
                    if (d2 != null) {
                        this.i.J(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            u07Var2.s0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
