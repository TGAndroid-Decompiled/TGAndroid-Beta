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
public final class kii {
    public static final el6 v = new el6("MediaSessionManager", null);
    public final Context a;
    public final bf1 b;
    public final ueg c;
    public final hia d;
    public final ex7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final un2 h;
    public final un2 i;
    public final e7i j;
    public final gh9 k;
    public final u5g l;
    public final cdi m;
    public ai9 n;
    public CastDevice o;
    public w37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public kii(Context context, bf1 bf1Var, ueg uegVar) {
        hia hiaVar;
        ex7 ex7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        ex7 ex7Var2;
        int size;
        this.a = context;
        this.b = bf1Var;
        this.c = uegVar;
        el6 el6Var = ye1.l;
        dvh.e("Must be called from the main thread.");
        ye1 ye1Var = ye1.n;
        e7i e7iVar = null;
        if (ye1Var != null) {
            hiaVar = ye1Var.b();
        } else {
            hiaVar = null;
        }
        this.d = hiaVar;
        ze1 ze1Var = bf1Var.f;
        if (ze1Var == null) {
            ex7Var = null;
        } else {
            ex7Var = ze1Var.d;
        }
        this.e = ex7Var;
        this.m = new cdi(this, (byte) 2);
        if (ze1Var == null) {
            str = null;
        } else {
            str = ze1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (ze1Var == null) {
            str2 = null;
        } else {
            str2 = ze1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        un2 un2Var = new un2(context);
        this.h = un2Var;
        un2Var.f = new zfg(this);
        un2 un2Var2 = new un2(context);
        this.i = un2Var2;
        un2Var2.f = new vrf(this, (byte) 14);
        this.k = new gh9(Looper.getMainLooper(), (byte) 3);
        el6 el6Var2 = e7i.u;
        ze1 ze1Var2 = bf1Var.f;
        if (ze1Var2 != null && (ex7Var2 = ze1Var2.d) != null) {
            ivg ivgVar = ex7Var2.Z;
            if (ivgVar != null) {
                ArrayList a = xii.a(ivgVar);
                int[] b = xii.b(ivgVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(el6Var2.a, el6Var2.d(lv7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(el6Var2.a, el6Var2.d(lv7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(el6Var2.a, el6Var2.d(lv7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(el6Var2.a, el6Var2.d(lv7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            e7iVar = new e7i(context);
        }
        this.j = e7iVar;
        this.l = new u5g(this, (byte) 10);
    }

    public final void a(ai9 ai9Var, CastDevice castDevice) {
        ze1 ze1Var;
        ComponentName componentName;
        bf1 bf1Var = this.b;
        if (bf1Var == null) {
            ze1Var = null;
        } else {
            ze1Var = bf1Var.f;
        }
        if (!this.q && bf1Var != null && ze1Var != null && this.e != null && ai9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = ai9Var;
            ai9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ze1Var.f) {
                w37 w37Var = new w37(context, "CastMediaSession", componentName, broadcast);
                this.p = w37Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    bu buVar = MediaMetadataCompat.d;
                    if (buVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) buVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        ji6.l("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        w37Var.j0(new MediaMetadataCompat(bundle));
                    }
                }
                w37Var.h0(new eq7(this, (byte) 2), null);
                w37Var.f0(true);
                this.c.T(w37Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kii.b():void");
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
                ai9 ai9Var = this.n;
                if (ai9Var != null && ai9Var.h()) {
                    o67 e = ai9Var.e();
                    dvh.h(e);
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
            ai9 ai9Var2 = this.n;
            if (ai9Var2 != null && ai9Var2.h()) {
                o67 e2 = ai9Var2.e();
                dvh.h(e2);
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

    public final Uri d(uz6 uz6Var) {
        avf avfVar;
        ze1 ze1Var = this.b.f;
        if (ze1Var != null) {
            ze1Var.b();
        }
        ArrayList arrayList = uz6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            avfVar = (avf) uz6Var.a.get(0);
        } else {
            avfVar = null;
        }
        if (avfVar == null) {
            return null;
        }
        return avfVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        wz6 wz6Var;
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
        if (w37Var2 != null && (metadata = ((a) ((jf4) w37Var2.c).b).a.getMetadata()) != null) {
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
            wz6Var = new wz6();
        } else {
            wz6Var = new wz6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        wz6Var.h(str, bitmap);
        w37Var.j0(new MediaMetadataCompat(wz6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.kv7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kii.f(android.support.v4.media.session.f, java.lang.String, kv7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            gh9 gh9Var = this.k;
            u5g u5gVar = this.l;
            if (u5gVar != null) {
                gh9Var.removeCallbacks(u5gVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    gh9Var.postDelayed(u5gVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        e7i e7iVar = this.j;
        if (e7iVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            un2 un2Var = e7iVar.i;
            un2Var.N();
            un2Var.f = null;
            NotificationManager notificationManager = e7iVar.b;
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
        uz6 uz6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        wz6 wz6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        ivg ivgVar;
        long j3;
        int i2;
        w37 w37Var2 = this.p;
        if (w37Var2 != null) {
            j37 j37Var = (j37) w37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ai9 ai9Var = this.n;
            ex7 ex7Var = this.e;
            if (ai9Var != null && this.j != null) {
                if (ai9Var.s() != 0 && !ai9Var.j()) {
                    j2 = ai9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (ex7Var != null) {
                        ivgVar = ex7Var.Z;
                    } else {
                        ivgVar = null;
                    }
                    ai9 ai9Var2 = this.n;
                    if (ai9Var2 != null && !ai9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (ivgVar != null) {
                        ArrayList a = xii.a(ivgVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                kv7 kv7Var = (kv7) obj;
                                int i4 = size;
                                String str = kv7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, kv7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ex7Var != null) {
                        ArrayList arrayList2 = ex7Var.a;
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
            w37Var2.k0(b);
            if (ex7Var != null && ex7Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ex7Var != null && ex7Var.b0) {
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
                ai9 ai9Var3 = this.n;
                if (ai9Var3 != null && (w37Var = this.p) != null && mediaInfo != null && (uz6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = uz6Var.b;
                    if (ai9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    uz6.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    uz6.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    w37 w37Var3 = this.p;
                    if (w37Var3 != null && (metadata = ((a) ((jf4) w37Var3.c).b).a.getMetadata()) != null) {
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
                        wz6Var = new wz6();
                    } else {
                        wz6Var = new wz6(mediaMetadataCompat);
                    }
                    wz6Var.i(j);
                    if (string != null) {
                        wz6Var.j("android.media.metadata.TITLE", string);
                        wz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        wz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    w37Var.j0(new MediaMetadataCompat(wz6Var.a));
                    Uri d = d(uz6Var);
                    if (d != null) {
                        this.h.M(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(uz6Var);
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
            w37Var2.j0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
