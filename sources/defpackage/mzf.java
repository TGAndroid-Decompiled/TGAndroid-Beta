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
public final class mzf {
    public static final ql6 v = new ql6("MediaSessionManager", null);
    public final Context a;
    public final ve1 b;
    public final vvd c;
    public final fla d;
    public final dy7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final ko2 h;
    public final ko2 i;
    public final fof j;
    public final yj9 k;
    public final uvd l;
    public final euf m;
    public sk9 n;
    public CastDevice o;
    public b57 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public mzf(Context context, ve1 ve1Var, vvd vvdVar) {
        fla flaVar;
        dy7 dy7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        dy7 dy7Var2;
        int size;
        this.a = context;
        this.b = ve1Var;
        this.c = vvdVar;
        ql6 ql6Var = se1.l;
        saf.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        fof fofVar = null;
        if (se1Var != null) {
            flaVar = se1Var.b();
        } else {
            flaVar = null;
        }
        this.d = flaVar;
        te1 te1Var = ve1Var.f;
        if (te1Var == null) {
            dy7Var = null;
        } else {
            dy7Var = te1Var.d;
        }
        this.e = dy7Var;
        this.m = new euf(this, (byte) 2);
        if (te1Var == null) {
            str = null;
        } else {
            str = te1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (te1Var == null) {
            str2 = null;
        } else {
            str2 = te1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        ko2 ko2Var = new ko2(context);
        this.h = ko2Var;
        ko2Var.f = new oq9(this, (byte) 27);
        ko2 ko2Var2 = new ko2(context);
        this.i = ko2Var2;
        ko2Var2.f = new yfe(this);
        this.k = new yj9(Looper.getMainLooper(), (byte) 3);
        ql6 ql6Var2 = fof.u;
        te1 te1Var2 = ve1Var.f;
        if (te1Var2 != null && (dy7Var2 = te1Var2.d) != null) {
            hce hceVar = dy7Var2.W;
            if (hceVar != null) {
                ArrayList a = zzf.a(hceVar);
                int[] b = zzf.b(hceVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(ql6Var2.a, ql6Var2.d(kw7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(ql6Var2.a, ql6Var2.d(kw7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(ql6Var2.a, ql6Var2.d(kw7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(ql6Var2.a, ql6Var2.d(kw7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            fofVar = new fof(context);
        }
        this.j = fofVar;
        this.l = new uvd(this, (byte) 6);
    }

    public final void a(sk9 sk9Var, CastDevice castDevice) {
        te1 te1Var;
        ComponentName componentName;
        ve1 ve1Var = this.b;
        if (ve1Var == null) {
            te1Var = null;
        } else {
            te1Var = ve1Var.f;
        }
        if (!this.q && ve1Var != null && te1Var != null && this.e != null && sk9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = sk9Var;
            sk9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (te1Var.f) {
                b57 b57Var = new b57(context, "CastMediaSession", componentName, broadcast);
                this.p = b57Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    pt ptVar = MediaMetadataCompat.d;
                    if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        vi6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        b57Var.r0(new MediaMetadataCompat(bundle));
                    }
                }
                b57Var.p0(new er7(this, (byte) 1), null);
                b57Var.n0(true);
                this.c.T(b57Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzf.b():void");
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
                sk9 sk9Var = this.n;
                if (sk9Var != null && sk9Var.h()) {
                    t77 e = sk9Var.e();
                    saf.h(e);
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
            sk9 sk9Var2 = this.n;
            if (sk9Var2 != null && sk9Var2.h()) {
                t77 e2 = sk9Var2.e();
                saf.h(e2);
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

    public final Uri d(w07 w07Var) {
        wbd wbdVar;
        te1 te1Var = this.b.f;
        if (te1Var != null) {
            te1Var.b();
        }
        ArrayList arrayList = w07Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            wbdVar = (wbd) w07Var.a.get(0);
        } else {
            wbdVar = null;
        }
        if (wbdVar == null) {
            return null;
        }
        return wbdVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        y07 y07Var;
        String str;
        MediaMetadata metadata;
        b57 b57Var = this.p;
        if (b57Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        b57 b57Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (b57Var2 != null && (metadata = ((a) ((xq4) b57Var2.c).b).a.getMetadata()) != null) {
            pt ptVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            y07Var = new y07();
        } else {
            y07Var = new y07(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        y07Var.h(str, bitmap);
        b57Var.r0(new MediaMetadataCompat(y07Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.jw7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mzf.f(android.support.v4.media.session.f, java.lang.String, jw7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            yj9 yj9Var = this.k;
            uvd uvdVar = this.l;
            if (uvdVar != null) {
                yj9Var.removeCallbacks(uvdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    yj9Var.postDelayed(uvdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        fof fofVar = this.j;
        if (fofVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            ko2 ko2Var = fofVar.i;
            ko2Var.I();
            ko2Var.f = null;
            NotificationManager notificationManager = fofVar.b;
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
        b57 b57Var;
        w07 w07Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        y07 y07Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        hce hceVar;
        long j3;
        int i2;
        b57 b57Var2 = this.p;
        if (b57Var2 != null) {
            o47 o47Var = (o47) b57Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            sk9 sk9Var = this.n;
            dy7 dy7Var = this.e;
            if (sk9Var != null && this.j != null) {
                if (sk9Var.s() != 0 && !sk9Var.j()) {
                    j2 = sk9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (dy7Var != null) {
                        hceVar = dy7Var.W;
                    } else {
                        hceVar = null;
                    }
                    sk9 sk9Var2 = this.n;
                    if (sk9Var2 != null && !sk9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (hceVar != null) {
                        ArrayList a = zzf.a(hceVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                jw7 jw7Var = (jw7) obj;
                                int i4 = size;
                                String str = jw7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, jw7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (dy7Var != null) {
                        ArrayList arrayList2 = dy7Var.a;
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
            b57Var2.s0(b);
            if (dy7Var != null && dy7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (dy7Var != null && dy7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                o47Var.a.setExtras(bundle);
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
                        o47Var.a.setSessionActivity(activity);
                    }
                }
                sk9 sk9Var3 = this.n;
                if (sk9Var3 != null && (b57Var = this.p) != null && mediaInfo != null && (w07Var = mediaInfo.d) != null) {
                    Bundle bundle2 = w07Var.b;
                    if (sk9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    w07.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    w07.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    b57 b57Var3 = this.p;
                    if (b57Var3 != null && (metadata = ((a) ((xq4) b57Var3.c).b).a.getMetadata()) != null) {
                        pt ptVar = MediaMetadataCompat.d;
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
                        y07Var = new y07();
                    } else {
                        y07Var = new y07(mediaMetadataCompat);
                    }
                    y07Var.i(j);
                    if (string != null) {
                        y07Var.j("android.media.metadata.TITLE", string);
                        y07Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        y07Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    b57Var.r0(new MediaMetadataCompat(y07Var.a));
                    Uri d = d(w07Var);
                    if (d != null) {
                        this.h.H(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(w07Var);
                    if (d2 != null) {
                        this.i.H(d2);
                        return;
                    } else {
                        e(3, bitmap);
                        return;
                    }
                }
                return;
            }
            b57Var2.r0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
