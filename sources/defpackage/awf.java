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
public final class awf {
    public static final bl6 v = new bl6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final isd c;
    public final gja d;
    public final xw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final skf j;
    public final ai9 k;
    public final t3e l;
    public final sqf m;
    public ui9 n;
    public CastDevice o;
    public v37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public awf(Context context, ze1 ze1Var, isd isdVar) {
        gja gjaVar;
        xw7 xw7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        xw7 xw7Var2;
        int size;
        this.a = context;
        this.b = ze1Var;
        this.c = isdVar;
        bl6 bl6Var = we1.l;
        j7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        skf skfVar = null;
        if (we1Var != null) {
            gjaVar = we1Var.b();
        } else {
            gjaVar = null;
        }
        this.d = gjaVar;
        xe1 xe1Var = ze1Var.f;
        if (xe1Var == null) {
            xw7Var = null;
        } else {
            xw7Var = xe1Var.d;
        }
        this.e = xw7Var;
        this.m = new sqf(this, (byte) 2);
        if (xe1Var == null) {
            str = null;
        } else {
            str = xe1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (xe1Var == null) {
            str2 = null;
        } else {
            str2 = xe1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        mo2 mo2Var = new mo2(context);
        this.h = mo2Var;
        mo2Var.f = new m1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new rle(this);
        this.k = new ai9(Looper.getMainLooper(), (byte) 3);
        bl6 bl6Var2 = skf.u;
        xe1 xe1Var2 = ze1Var.f;
        if (xe1Var2 != null && (xw7Var2 = xe1Var2.d) != null) {
            v8e v8eVar = xw7Var2.W;
            if (v8eVar != null) {
                ArrayList a = nwf.a(v8eVar);
                int[] b = nwf.b(v8eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r2 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(bl6Var2.a, bl6Var2.d(ev7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            skfVar = new skf(context);
        }
        this.j = skfVar;
        this.l = new t3e(this, (byte) 5);
    }

    public final void a(ui9 ui9Var, CastDevice castDevice) {
        xe1 xe1Var;
        ComponentName componentName;
        ze1 ze1Var = this.b;
        if (ze1Var == null) {
            xe1Var = null;
        } else {
            xe1Var = ze1Var.f;
        }
        if (!this.q && ze1Var != null && xe1Var != null && this.e != null && ui9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = ui9Var;
            ui9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (xe1Var.f) {
                v37 v37Var = new v37(context, "CastMediaSession", componentName, broadcast);
                this.p = v37Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    pt ptVar = MediaMetadataCompat.d;
                    if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        gi6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        v37Var.n0(new MediaMetadataCompat(bundle));
                    }
                }
                v37Var.l0(new zp7(this, (byte) 1), null);
                v37Var.j0(true);
                this.c.T(v37Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awf.b():void");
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
                ui9 ui9Var = this.n;
                if (ui9Var != null && ui9Var.h()) {
                    n67 e = ui9Var.e();
                    j7f.h(e);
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
            ui9 ui9Var2 = this.n;
            if (ui9Var2 != null && ui9Var2.h()) {
                n67 e2 = ui9Var2.e();
                j7f.h(e2);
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

    public final Uri d(rz6 rz6Var) {
        l8d l8dVar;
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = rz6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            l8dVar = (l8d) rz6Var.a.get(0);
        } else {
            l8dVar = null;
        }
        if (l8dVar == null) {
            return null;
        }
        return l8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        tz6 tz6Var;
        String str;
        MediaMetadata metadata;
        v37 v37Var = this.p;
        if (v37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        v37 v37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (v37Var2 != null && (metadata = ((a) ((xt4) v37Var2.c).b).a.getMetadata()) != null) {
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
            tz6Var = new tz6();
        } else {
            tz6Var = new tz6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        tz6Var.h(str, bitmap);
        v37Var.n0(new MediaMetadataCompat(tz6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.dv7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.awf.f(android.support.v4.media.session.f, java.lang.String, dv7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            ai9 ai9Var = this.k;
            t3e t3eVar = this.l;
            if (t3eVar != null) {
                ai9Var.removeCallbacks(t3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ai9Var.postDelayed(t3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        skf skfVar = this.j;
        if (skfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = skfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = skfVar.b;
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
        v37 v37Var;
        rz6 rz6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        tz6 tz6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        v8e v8eVar;
        long j3;
        int i2;
        v37 v37Var2 = this.p;
        if (v37Var2 != null) {
            i37 i37Var = (i37) v37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ui9 ui9Var = this.n;
            xw7 xw7Var = this.e;
            if (ui9Var != null && this.j != null) {
                if (ui9Var.s() != 0 && !ui9Var.j()) {
                    j2 = ui9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (xw7Var != null) {
                        v8eVar = xw7Var.W;
                    } else {
                        v8eVar = null;
                    }
                    ui9 ui9Var2 = this.n;
                    if (ui9Var2 != null && !ui9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (v8eVar != null) {
                        ArrayList a = nwf.a(v8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                dv7 dv7Var = (dv7) obj;
                                int i4 = size;
                                String str = dv7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, dv7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (xw7Var != null) {
                        ArrayList arrayList2 = xw7Var.a;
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
            v37Var2.o0(b);
            if (xw7Var != null && xw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (xw7Var != null && xw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                i37Var.a.setExtras(bundle);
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
                        i37Var.a.setSessionActivity(activity);
                    }
                }
                ui9 ui9Var3 = this.n;
                if (ui9Var3 != null && (v37Var = this.p) != null && mediaInfo != null && (rz6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = rz6Var.b;
                    if (ui9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    rz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    rz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    v37 v37Var3 = this.p;
                    if (v37Var3 != null && (metadata = ((a) ((xt4) v37Var3.c).b).a.getMetadata()) != null) {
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
                        tz6Var = new tz6();
                    } else {
                        tz6Var = new tz6(mediaMetadataCompat);
                    }
                    tz6Var.i(j);
                    if (string != null) {
                        tz6Var.j("android.media.metadata.TITLE", string);
                        tz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        tz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    v37Var.n0(new MediaMetadataCompat(tz6Var.a));
                    Uri d = d(rz6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(rz6Var);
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
            v37Var2.n0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
