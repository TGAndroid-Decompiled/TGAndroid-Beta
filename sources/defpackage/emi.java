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
public final class emi {
    public static final zl6 v = new zl6("MediaSessionManager", null);
    public final Context a;
    public final cf1 b;
    public final oig c;
    public final bka d;
    public final ky7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final vn2 h;
    public final vn2 i;
    public final xai j;
    public final yi9 k;
    public final o9g l;
    public final wgi m;
    public sj9 n;
    public CastDevice o;
    public d57 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public emi(Context context, cf1 cf1Var, oig oigVar) {
        bka bkaVar;
        ky7 ky7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        ky7 ky7Var2;
        int size;
        this.a = context;
        this.b = cf1Var;
        this.c = oigVar;
        zl6 zl6Var = ze1.l;
        ryh.e("Must be called from the main thread.");
        ze1 ze1Var = ze1.n;
        xai xaiVar = null;
        if (ze1Var != null) {
            bkaVar = ze1Var.b();
        } else {
            bkaVar = null;
        }
        this.d = bkaVar;
        af1 af1Var = cf1Var.f;
        if (af1Var == null) {
            ky7Var = null;
        } else {
            ky7Var = af1Var.d;
        }
        this.e = ky7Var;
        this.m = new wgi(this, (byte) 2);
        if (af1Var == null) {
            str = null;
        } else {
            str = af1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (af1Var == null) {
            str2 = null;
        } else {
            str2 = af1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        vn2 vn2Var = new vn2(context);
        this.h = vn2Var;
        vn2Var.f = new tjg(this);
        vn2 vn2Var2 = new vn2(context);
        this.i = vn2Var2;
        vn2Var2.f = new ovf(this, (byte) 14);
        this.k = new yi9(Looper.getMainLooper(), (byte) 3);
        zl6 zl6Var2 = xai.u;
        af1 af1Var2 = cf1Var.f;
        if (af1Var2 != null && (ky7Var2 = af1Var2.d) != null) {
            dzg dzgVar = ky7Var2.Z;
            if (dzgVar != null) {
                ArrayList a = rmi.a(dzgVar);
                int[] b = rmi.b(dzgVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(zl6Var2.a, zl6Var2.d(rw7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            xaiVar = new xai(context);
        }
        this.j = xaiVar;
        this.l = new o9g(this, (byte) 10);
    }

    public final void a(sj9 sj9Var, CastDevice castDevice) {
        af1 af1Var;
        ComponentName componentName;
        cf1 cf1Var = this.b;
        if (cf1Var == null) {
            af1Var = null;
        } else {
            af1Var = cf1Var.f;
        }
        if (!this.q && cf1Var != null && af1Var != null && this.e != null && sj9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = sj9Var;
            sj9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (af1Var.f) {
                d57 d57Var = new d57(context, "CastMediaSession", componentName, broadcast);
                this.p = d57Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    bu buVar = MediaMetadataCompat.d;
                    if (buVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) buVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        ej6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        d57Var.j0(new MediaMetadataCompat(bundle));
                    }
                }
                d57Var.h0(new jr7(this, (byte) 2), null);
                d57Var.f0(true);
                this.c.T(d57Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.emi.b():void");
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
                sj9 sj9Var = this.n;
                if (sj9Var != null && sj9Var.h()) {
                    v77 e = sj9Var.e();
                    ryh.h(e);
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
            sj9 sj9Var2 = this.n;
            if (sj9Var2 != null && sj9Var2.h()) {
                v77 e2 = sj9Var2.e();
                ryh.h(e2);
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

    public final Uri d(b17 b17Var) {
        xyf xyfVar;
        af1 af1Var = this.b.f;
        if (af1Var != null) {
            af1Var.b();
        }
        ArrayList arrayList = b17Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            xyfVar = (xyf) b17Var.a.get(0);
        } else {
            xyfVar = null;
        }
        if (xyfVar == null) {
            return null;
        }
        return xyfVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        d17 d17Var;
        String str;
        MediaMetadata metadata;
        d57 d57Var = this.p;
        if (d57Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        d57 d57Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (d57Var2 != null && (metadata = ((a) ((kf4) d57Var2.c).b).a.getMetadata()) != null) {
            bu buVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            d17Var = new d17();
        } else {
            d17Var = new d17(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        d17Var.h(str, bitmap);
        d57Var.j0(new MediaMetadataCompat(d17Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.qw7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.emi.f(android.support.v4.media.session.f, java.lang.String, qw7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            yi9 yi9Var = this.k;
            o9g o9gVar = this.l;
            if (o9gVar != null) {
                yi9Var.removeCallbacks(o9gVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    yi9Var.postDelayed(o9gVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        xai xaiVar = this.j;
        if (xaiVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            vn2 vn2Var = xaiVar.i;
            vn2Var.N();
            vn2Var.f = null;
            NotificationManager notificationManager = xaiVar.b;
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
        d57 d57Var;
        b17 b17Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        d17 d17Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        dzg dzgVar;
        long j3;
        int i2;
        d57 d57Var2 = this.p;
        if (d57Var2 != null) {
            q47 q47Var = (q47) d57Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            sj9 sj9Var = this.n;
            ky7 ky7Var = this.e;
            if (sj9Var != null && this.j != null) {
                if (sj9Var.s() != 0 && !sj9Var.j()) {
                    j2 = sj9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (ky7Var != null) {
                        dzgVar = ky7Var.Z;
                    } else {
                        dzgVar = null;
                    }
                    sj9 sj9Var2 = this.n;
                    if (sj9Var2 != null && !sj9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (dzgVar != null) {
                        ArrayList a = rmi.a(dzgVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                qw7 qw7Var = (qw7) obj;
                                int i4 = size;
                                String str = qw7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, qw7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ky7Var != null) {
                        ArrayList arrayList2 = ky7Var.a;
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
            d57Var2.k0(b);
            if (ky7Var != null && ky7Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ky7Var != null && ky7Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                q47Var.a.setExtras(bundle);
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
                        q47Var.a.setSessionActivity(activity);
                    }
                }
                sj9 sj9Var3 = this.n;
                if (sj9Var3 != null && (d57Var = this.p) != null && mediaInfo != null && (b17Var = mediaInfo.d) != null) {
                    Bundle bundle2 = b17Var.b;
                    if (sj9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    b17.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    b17.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    d57 d57Var3 = this.p;
                    if (d57Var3 != null && (metadata = ((a) ((kf4) d57Var3.c).b).a.getMetadata()) != null) {
                        bu buVar = MediaMetadataCompat.d;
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
                        d17Var = new d17();
                    } else {
                        d17Var = new d17(mediaMetadataCompat);
                    }
                    d17Var.i(j);
                    if (string != null) {
                        d17Var.j("android.media.metadata.TITLE", string);
                        d17Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        d17Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    d57Var.j0(new MediaMetadataCompat(d17Var.a));
                    Uri d = d(b17Var);
                    if (d != null) {
                        this.h.M(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(b17Var);
                    if (d2 != null) {
                        this.i.M(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            d57Var2.j0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
