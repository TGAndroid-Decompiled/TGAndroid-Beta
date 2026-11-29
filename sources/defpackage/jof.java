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
public final class jof {
    public static final hg6 v = new hg6("MediaSessionManager", null);
    public final Context a;
    public final me1 b;
    public final qkd c;
    public final uca d;
    public final uq7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final hn2 h;
    public final hn2 i;
    public final cdf j;
    public final tb9 k;
    public final cwd l;
    public final bjf m;
    public nc9 n;
    public CastDevice o;
    public oz6 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public jof(Context context, me1 me1Var, qkd qkdVar) {
        uca ucaVar;
        uq7 uq7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        uq7 uq7Var2;
        int size;
        this.a = context;
        this.b = me1Var;
        this.c = qkdVar;
        hg6 hg6Var = je1.l;
        hze.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        cdf cdfVar = null;
        if (je1Var != null) {
            ucaVar = je1Var.b();
        } else {
            ucaVar = null;
        }
        this.d = ucaVar;
        ke1 ke1Var = me1Var.f;
        if (ke1Var == null) {
            uq7Var = null;
        } else {
            uq7Var = ke1Var.d;
        }
        this.e = uq7Var;
        this.m = new bjf(this, (byte) 2);
        if (ke1Var == null) {
            str = null;
        } else {
            str = ke1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (ke1Var == null) {
            str2 = null;
        } else {
            str2 = ke1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        hn2 hn2Var = new hn2(context);
        this.h = hn2Var;
        hn2Var.f = new obd(this, (byte) 9);
        hn2 hn2Var2 = new hn2(context);
        this.i = hn2Var2;
        hn2Var2.f = new zee(this);
        this.k = new tb9(Looper.getMainLooper(), (byte) 3);
        hg6 hg6Var2 = cdf.u;
        ke1 ke1Var2 = me1Var.f;
        if (ke1Var2 != null && (uq7Var2 = ke1Var2.d) != null) {
            e1e e1eVar = uq7Var2.W;
            if (e1eVar != null) {
                ArrayList a = wof.a(e1eVar);
                int[] b = wof.b(e1eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(hg6Var2.a, hg6Var2.d(bp7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            cdfVar = new cdf(context);
        }
        this.j = cdfVar;
        this.l = new cwd(this, (byte) 4);
    }

    public final void a(nc9 nc9Var, CastDevice castDevice) {
        ke1 ke1Var;
        ComponentName componentName;
        me1 me1Var = this.b;
        if (me1Var == null) {
            ke1Var = null;
        } else {
            ke1Var = me1Var.f;
        }
        if (!this.q && me1Var != null && ke1Var != null && this.e != null && nc9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = nc9Var;
            nc9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ke1Var.f) {
                oz6 oz6Var = new oz6(context, "CastMediaSession", componentName, broadcast);
                this.p = oz6Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    qt qtVar = MediaMetadataCompat.d;
                    if (qtVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) qtVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        no5.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        oz6Var.o0(new MediaMetadataCompat(bundle));
                    }
                }
                oz6Var.l0(new sl7(this, (byte) 1), null);
                oz6Var.j0(true);
                this.c.T(oz6Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jof.b():void");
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
                nc9 nc9Var = this.n;
                if (nc9Var != null && nc9Var.h()) {
                    g27 e = nc9Var.e();
                    hze.h(e);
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
            nc9 nc9Var2 = this.n;
            if (nc9Var2 != null && nc9Var2.h()) {
                g27 e2 = nc9Var2.e();
                hze.h(e2);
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

    public final Uri d(kv6 kv6Var) {
        s0d s0dVar;
        ke1 ke1Var = this.b.f;
        if (ke1Var != null) {
            ke1Var.b();
        }
        ArrayList arrayList = kv6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            s0dVar = (s0d) kv6Var.a.get(0);
        } else {
            s0dVar = null;
        }
        if (s0dVar == null) {
            return null;
        }
        return s0dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        ci4 ci4Var;
        String str;
        MediaMetadata metadata;
        oz6 oz6Var = this.p;
        if (oz6Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        oz6 oz6Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (oz6Var2 != null && (metadata = ((a) ((do4) oz6Var2.c).b).a.getMetadata()) != null) {
            qt qtVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            ci4Var = new ci4((byte) 16);
        } else {
            ci4Var = new ci4(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        ci4Var.S(str, bitmap);
        oz6Var.o0(new MediaMetadataCompat((Bundle) ci4Var.b));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.ap7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jof.f(android.support.v4.media.session.f, java.lang.String, ap7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            tb9 tb9Var = this.k;
            cwd cwdVar = this.l;
            if (cwdVar != null) {
                tb9Var.removeCallbacks(cwdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    tb9Var.postDelayed(cwdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        cdf cdfVar = this.j;
        if (cdfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            hn2 hn2Var = cdfVar.i;
            hn2Var.J();
            hn2Var.f = null;
            NotificationManager notificationManager = cdfVar.b;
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
        oz6 oz6Var;
        kv6 kv6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        ci4 ci4Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        e1e e1eVar;
        long j3;
        int i2;
        oz6 oz6Var2 = this.p;
        if (oz6Var2 != null) {
            bz6 bz6Var = (bz6) oz6Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            nc9 nc9Var = this.n;
            uq7 uq7Var = this.e;
            if (nc9Var != null && this.j != null) {
                if (nc9Var.s() != 0 && !nc9Var.j()) {
                    j2 = nc9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (uq7Var != null) {
                        e1eVar = uq7Var.W;
                    } else {
                        e1eVar = null;
                    }
                    nc9 nc9Var2 = this.n;
                    if (nc9Var2 != null && !nc9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (e1eVar != null) {
                        ArrayList a = wof.a(e1eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                ap7 ap7Var = (ap7) obj;
                                int i4 = size;
                                String str = ap7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, ap7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (uq7Var != null) {
                        ArrayList arrayList2 = uq7Var.a;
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
            oz6Var2.p0(b);
            if (uq7Var != null && uq7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (uq7Var != null && uq7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                bz6Var.a.setExtras(bundle);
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
                        bz6Var.a.setSessionActivity(activity);
                    }
                }
                nc9 nc9Var3 = this.n;
                if (nc9Var3 != null && (oz6Var = this.p) != null && mediaInfo != null && (kv6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = kv6Var.b;
                    if (nc9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    kv6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    kv6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    oz6 oz6Var3 = this.p;
                    if (oz6Var3 != null && (metadata = ((a) ((do4) oz6Var3.c).b).a.getMetadata()) != null) {
                        qt qtVar = MediaMetadataCompat.d;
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
                        ci4Var = new ci4((byte) 16);
                    } else {
                        ci4Var = new ci4(mediaMetadataCompat);
                    }
                    ci4Var.T(j);
                    if (string != null) {
                        ci4Var.U("android.media.metadata.TITLE", string);
                        ci4Var.U("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        ci4Var.U("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    oz6Var.o0(new MediaMetadataCompat((Bundle) ci4Var.b));
                    Uri d = d(kv6Var);
                    if (d != null) {
                        this.h.I(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(kv6Var);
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
            oz6Var2.o0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
