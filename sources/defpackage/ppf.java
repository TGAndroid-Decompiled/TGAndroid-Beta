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
public final class ppf {
    public static final rg6 v = new rg6("MediaSessionManager", null);
    public final Context a;
    public final nd1 b;
    public final wld c;
    public final uda d;
    public final rr7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final km2 h;
    public final km2 i;
    public final ief j;
    public final qc9 k;
    public final ixd l;
    public final hkf m;
    public kd9 n;
    public CastDevice o;
    public wz6 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public ppf(Context context, nd1 nd1Var, wld wldVar) {
        uda udaVar;
        rr7 rr7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        rr7 rr7Var2;
        int size;
        this.a = context;
        this.b = nd1Var;
        this.c = wldVar;
        rg6 rg6Var = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        ief iefVar = null;
        if (kd1Var != null) {
            udaVar = kd1Var.b();
        } else {
            udaVar = null;
        }
        this.d = udaVar;
        ld1 ld1Var = nd1Var.f;
        if (ld1Var == null) {
            rr7Var = null;
        } else {
            rr7Var = ld1Var.d;
        }
        this.e = rr7Var;
        this.m = new hkf(this, (byte) 2);
        if (ld1Var == null) {
            str = null;
        } else {
            str = ld1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (ld1Var == null) {
            str2 = null;
        } else {
            str2 = ld1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        km2 km2Var = new km2(context);
        this.h = km2Var;
        km2Var.f = new ucd(this, (byte) 9);
        km2 km2Var2 = new km2(context);
        this.i = km2Var2;
        km2Var2.f = new fge(this);
        this.k = new qc9(Looper.getMainLooper(), (byte) 3);
        rg6 rg6Var2 = ief.u;
        ld1 ld1Var2 = nd1Var.f;
        if (ld1Var2 != null && (rr7Var2 = ld1Var2.d) != null) {
            k2e k2eVar = rr7Var2.W;
            if (k2eVar != null) {
                ArrayList a = cqf.a(k2eVar);
                int[] b = cqf.b(k2eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(rg6Var2.a, rg6Var2.d(yp7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            iefVar = new ief(context);
        }
        this.j = iefVar;
        this.l = new ixd(this, (byte) 4);
    }

    public final void a(kd9 kd9Var, CastDevice castDevice) {
        ld1 ld1Var;
        ComponentName componentName;
        nd1 nd1Var = this.b;
        if (nd1Var == null) {
            ld1Var = null;
        } else {
            ld1Var = nd1Var.f;
        }
        if (!this.q && nd1Var != null && ld1Var != null && this.e != null && kd9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = kd9Var;
            kd9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ld1Var.f) {
                wz6 wz6Var = new wz6(context, "CastMediaSession", componentName, broadcast);
                this.p = wz6Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ps psVar = MediaMetadataCompat.d;
                    if (psVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) psVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        wd6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        wz6Var.o0(new MediaMetadataCompat(bundle));
                    }
                }
                wz6Var.l0(new zl7(this, (byte) 1), null);
                wz6Var.j0(true);
                this.c.T(wz6Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppf.b():void");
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
                kd9 kd9Var = this.n;
                if (kd9Var != null && kd9Var.h()) {
                    o27 e = kd9Var.e();
                    r0f.h(e);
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
            kd9 kd9Var2 = this.n;
            if (kd9Var2 != null && kd9Var2.h()) {
                o27 e2 = kd9Var2.e();
                r0f.h(e2);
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

    public final Uri d(sv6 sv6Var) {
        z1d z1dVar;
        ld1 ld1Var = this.b.f;
        if (ld1Var != null) {
            ld1Var.b();
        }
        ArrayList arrayList = sv6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            z1dVar = (z1d) sv6Var.a.get(0);
        } else {
            z1dVar = null;
        }
        if (z1dVar == null) {
            return null;
        }
        return z1dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        zh4 zh4Var;
        String str;
        MediaMetadata metadata;
        wz6 wz6Var = this.p;
        if (wz6Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        wz6 wz6Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (wz6Var2 != null && (metadata = ((a) ((wn4) wz6Var2.c).b).a.getMetadata()) != null) {
            ps psVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            zh4Var = new zh4((byte) 16);
        } else {
            zh4Var = new zh4(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        zh4Var.S(str, bitmap);
        wz6Var.o0(new MediaMetadataCompat((Bundle) zh4Var.b));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.xp7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppf.f(android.support.v4.media.session.f, java.lang.String, xp7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            qc9 qc9Var = this.k;
            ixd ixdVar = this.l;
            if (ixdVar != null) {
                qc9Var.removeCallbacks(ixdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    qc9Var.postDelayed(ixdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        ief iefVar = this.j;
        if (iefVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            km2 km2Var = iefVar.i;
            km2Var.J();
            km2Var.f = null;
            NotificationManager notificationManager = iefVar.b;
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
        wz6 wz6Var;
        sv6 sv6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        zh4 zh4Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        k2e k2eVar;
        long j3;
        int i2;
        wz6 wz6Var2 = this.p;
        if (wz6Var2 != null) {
            jz6 jz6Var = (jz6) wz6Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            kd9 kd9Var = this.n;
            rr7 rr7Var = this.e;
            if (kd9Var != null && this.j != null) {
                if (kd9Var.s() != 0 && !kd9Var.j()) {
                    j2 = kd9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (rr7Var != null) {
                        k2eVar = rr7Var.W;
                    } else {
                        k2eVar = null;
                    }
                    kd9 kd9Var2 = this.n;
                    if (kd9Var2 != null && !kd9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (k2eVar != null) {
                        ArrayList a = cqf.a(k2eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                xp7 xp7Var = (xp7) obj;
                                int i4 = size;
                                String str = xp7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, xp7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (rr7Var != null) {
                        ArrayList arrayList2 = rr7Var.a;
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
            wz6Var2.p0(b);
            if (rr7Var != null && rr7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (rr7Var != null && rr7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                jz6Var.a.setExtras(bundle);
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
                        jz6Var.a.setSessionActivity(activity);
                    }
                }
                kd9 kd9Var3 = this.n;
                if (kd9Var3 != null && (wz6Var = this.p) != null && mediaInfo != null && (sv6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = sv6Var.b;
                    if (kd9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    sv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    sv6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    wz6 wz6Var3 = this.p;
                    if (wz6Var3 != null && (metadata = ((a) ((wn4) wz6Var3.c).b).a.getMetadata()) != null) {
                        ps psVar = MediaMetadataCompat.d;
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
                        zh4Var = new zh4((byte) 16);
                    } else {
                        zh4Var = new zh4(mediaMetadataCompat);
                    }
                    zh4Var.T(j);
                    if (string != null) {
                        zh4Var.U("android.media.metadata.TITLE", string);
                        zh4Var.U("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        zh4Var.U("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    wz6Var.o0(new MediaMetadataCompat((Bundle) zh4Var.b));
                    Uri d = d(sv6Var);
                    if (d != null) {
                        this.h.I(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(sv6Var);
                    if (d2 != null) {
                        this.i.I(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            wz6Var2.o0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
