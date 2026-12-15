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
public final class cwf {
    public static final cl6 v = new cl6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final ksd c;
    public final hja d;
    public final yw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final ukf j;
    public final bi9 k;
    public final v3e l;
    public final uqf m;
    public vi9 n;
    public CastDevice o;
    public w37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public cwf(Context context, ze1 ze1Var, ksd ksdVar) {
        hja hjaVar;
        yw7 yw7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        yw7 yw7Var2;
        int size;
        this.a = context;
        this.b = ze1Var;
        this.c = ksdVar;
        cl6 cl6Var = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        ukf ukfVar = null;
        if (we1Var != null) {
            hjaVar = we1Var.b();
        } else {
            hjaVar = null;
        }
        this.d = hjaVar;
        xe1 xe1Var = ze1Var.f;
        if (xe1Var == null) {
            yw7Var = null;
        } else {
            yw7Var = xe1Var.d;
        }
        this.e = yw7Var;
        this.m = new uqf(this, (byte) 2);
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
        mo2Var.f = new o1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new tle(this);
        this.k = new bi9(Looper.getMainLooper(), (byte) 3);
        cl6 cl6Var2 = ukf.u;
        xe1 xe1Var2 = ze1Var.f;
        if (xe1Var2 != null && (yw7Var2 = xe1Var2.d) != null) {
            x8e x8eVar = yw7Var2.W;
            if (x8eVar != null) {
                ArrayList a = pwf.a(x8eVar);
                int[] b = pwf.b(x8eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r2 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(cl6Var2.a, cl6Var2.d(fv7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            ukfVar = new ukf(context);
        }
        this.j = ukfVar;
        this.l = new v3e(this, (byte) 5);
    }

    public final void a(vi9 vi9Var, CastDevice castDevice) {
        xe1 xe1Var;
        ComponentName componentName;
        ze1 ze1Var = this.b;
        if (ze1Var == null) {
            xe1Var = null;
        } else {
            xe1Var = ze1Var.f;
        }
        if (!this.q && ze1Var != null && xe1Var != null && this.e != null && vi9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = vi9Var;
            vi9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (xe1Var.f) {
                w37 w37Var = new w37(context, "CastMediaSession", componentName, broadcast);
                this.p = w37Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    pt ptVar = MediaMetadataCompat.d;
                    if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        hi6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        w37Var.n0(new MediaMetadataCompat(bundle));
                    }
                }
                w37Var.l0(new aq7(this, (byte) 1), null);
                w37Var.j0(true);
                this.c.T(w37Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwf.b():void");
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
                vi9 vi9Var = this.n;
                if (vi9Var != null && vi9Var.h()) {
                    o67 e = vi9Var.e();
                    l7f.h(e);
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
            vi9 vi9Var2 = this.n;
            if (vi9Var2 != null && vi9Var2.h()) {
                o67 e2 = vi9Var2.e();
                l7f.h(e2);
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

    public final Uri d(sz6 sz6Var) {
        o8d o8dVar;
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = sz6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            o8dVar = (o8d) sz6Var.a.get(0);
        } else {
            o8dVar = null;
        }
        if (o8dVar == null) {
            return null;
        }
        return o8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        uz6 uz6Var;
        String str;
        MediaMetadata metadata;
        w37 w37Var = this.p;
        if (w37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        w37 w37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (w37Var2 != null && (metadata = ((a) ((yt4) w37Var2.c).b).a.getMetadata()) != null) {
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
            uz6Var = new uz6();
        } else {
            uz6Var = new uz6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        uz6Var.h(str, bitmap);
        w37Var.n0(new MediaMetadataCompat(uz6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.ev7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwf.f(android.support.v4.media.session.f, java.lang.String, ev7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            bi9 bi9Var = this.k;
            v3e v3eVar = this.l;
            if (v3eVar != null) {
                bi9Var.removeCallbacks(v3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    bi9Var.postDelayed(v3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        ukf ukfVar = this.j;
        if (ukfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = ukfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = ukfVar.b;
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
        w37 w37Var;
        sz6 sz6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        uz6 uz6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        x8e x8eVar;
        long j3;
        int i2;
        w37 w37Var2 = this.p;
        if (w37Var2 != null) {
            j37 j37Var = (j37) w37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            vi9 vi9Var = this.n;
            yw7 yw7Var = this.e;
            if (vi9Var != null && this.j != null) {
                if (vi9Var.s() != 0 && !vi9Var.j()) {
                    j2 = vi9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (yw7Var != null) {
                        x8eVar = yw7Var.W;
                    } else {
                        x8eVar = null;
                    }
                    vi9 vi9Var2 = this.n;
                    if (vi9Var2 != null && !vi9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (x8eVar != null) {
                        ArrayList a = pwf.a(x8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                ev7 ev7Var = (ev7) obj;
                                int i4 = size;
                                String str = ev7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, ev7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (yw7Var != null) {
                        ArrayList arrayList2 = yw7Var.a;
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
            w37Var2.o0(b);
            if (yw7Var != null && yw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (yw7Var != null && yw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                j37Var.a.setExtras(bundle);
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
                        j37Var.a.setSessionActivity(activity);
                    }
                }
                vi9 vi9Var3 = this.n;
                if (vi9Var3 != null && (w37Var = this.p) != null && mediaInfo != null && (sz6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = sz6Var.b;
                    if (vi9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    sz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    sz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    w37 w37Var3 = this.p;
                    if (w37Var3 != null && (metadata = ((a) ((yt4) w37Var3.c).b).a.getMetadata()) != null) {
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
                        uz6Var = new uz6();
                    } else {
                        uz6Var = new uz6(mediaMetadataCompat);
                    }
                    uz6Var.i(j);
                    if (string != null) {
                        uz6Var.j("android.media.metadata.TITLE", string);
                        uz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        uz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    w37Var.n0(new MediaMetadataCompat(uz6Var.a));
                    Uri d = d(sz6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(sz6Var);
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
            w37Var2.n0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
