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
public final class fuf {
    public static final ek6 v = new ek6("MediaSessionManager", null);
    public final Context a;
    public final we1 b;
    public final nqd c;
    public final bia d;
    public final jw7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final ao2 h;
    public final ao2 i;
    public final yif j;
    public final eh9 k;
    public final y1e l;
    public final xof m;
    public yh9 n;
    public CastDevice o;
    public j37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public fuf(Context context, we1 we1Var, nqd nqdVar) {
        bia biaVar;
        jw7 jw7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        jw7 jw7Var2;
        int size;
        this.a = context;
        this.b = we1Var;
        this.c = nqdVar;
        ek6 ek6Var = te1.l;
        o5f.e("Must be called from the main thread.");
        te1 te1Var = te1.n;
        yif yifVar = null;
        if (te1Var != null) {
            biaVar = te1Var.b();
        } else {
            biaVar = null;
        }
        this.d = biaVar;
        ue1 ue1Var = we1Var.f;
        if (ue1Var == null) {
            jw7Var = null;
        } else {
            jw7Var = ue1Var.d;
        }
        this.e = jw7Var;
        this.m = new xof(this, (byte) 2);
        if (ue1Var == null) {
            str = null;
        } else {
            str = ue1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (ue1Var == null) {
            str2 = null;
        } else {
            str2 = ue1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        ao2 ao2Var = new ao2(context);
        this.h = ao2Var;
        ao2Var.f = new cke(this);
        ao2 ao2Var2 = new ao2(context);
        this.i = ao2Var2;
        ao2Var2.f = new ehd(this, (byte) 10);
        this.k = new eh9(Looper.getMainLooper(), (byte) 3);
        ek6 ek6Var2 = yif.u;
        ue1 ue1Var2 = we1Var.f;
        if (ue1Var2 != null && (jw7Var2 = ue1Var2.d) != null) {
            a7e a7eVar = jw7Var2.W;
            if (a7eVar != null) {
                ArrayList a = suf.a(a7eVar);
                int[] b = suf.b(a7eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r2 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(ek6Var2.a, ek6Var2.d(qu7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            yifVar = new yif(context);
        }
        this.j = yifVar;
        this.l = new y1e(this, (byte) 5);
    }

    public final void a(yh9 yh9Var, CastDevice castDevice) {
        ue1 ue1Var;
        ComponentName componentName;
        we1 we1Var = this.b;
        if (we1Var == null) {
            ue1Var = null;
        } else {
            ue1Var = we1Var.f;
        }
        if (!this.q && we1Var != null && ue1Var != null && this.e != null && yh9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = yh9Var;
            yh9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ue1Var.f) {
                j37 j37Var = new j37(context, "CastMediaSession", componentName, broadcast);
                this.p = j37Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ot otVar = MediaMetadataCompat.d;
                    if (otVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) otVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        jh6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        j37Var.s0(new MediaMetadataCompat(bundle));
                    }
                }
                j37Var.q0(new np7(this, (byte) 1), null);
                j37Var.o0(true);
                this.c.T(j37Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fuf.b():void");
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
                yh9 yh9Var = this.n;
                if (yh9Var != null && yh9Var.h()) {
                    b67 e = yh9Var.e();
                    o5f.h(e);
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
            yh9 yh9Var2 = this.n;
            if (yh9Var2 != null && yh9Var2.h()) {
                b67 e2 = yh9Var2.e();
                o5f.h(e2);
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

    public final Uri d(fz6 fz6Var) {
        r6d r6dVar;
        ue1 ue1Var = this.b.f;
        if (ue1Var != null) {
            ue1Var.b();
        }
        ArrayList arrayList = fz6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            r6dVar = (r6d) fz6Var.a.get(0);
        } else {
            r6dVar = null;
        }
        if (r6dVar == null) {
            return null;
        }
        return r6dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        hz6 hz6Var;
        String str;
        MediaMetadata metadata;
        j37 j37Var = this.p;
        if (j37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        j37 j37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (j37Var2 != null && (metadata = ((a) ((kt4) j37Var2.c).b).a.getMetadata()) != null) {
            ot otVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            hz6Var = new hz6();
        } else {
            hz6Var = new hz6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        hz6Var.h(str, bitmap);
        j37Var.s0(new MediaMetadataCompat(hz6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.pu7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fuf.f(android.support.v4.media.session.f, java.lang.String, pu7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            eh9 eh9Var = this.k;
            y1e y1eVar = this.l;
            if (y1eVar != null) {
                eh9Var.removeCallbacks(y1eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    eh9Var.postDelayed(y1eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        yif yifVar = this.j;
        if (yifVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            ao2 ao2Var = yifVar.i;
            ao2Var.K();
            ao2Var.f = null;
            NotificationManager notificationManager = yifVar.b;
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
        j37 j37Var;
        fz6 fz6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        hz6 hz6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        a7e a7eVar;
        long j3;
        int i2;
        j37 j37Var2 = this.p;
        if (j37Var2 != null) {
            w27 w27Var = (w27) j37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            yh9 yh9Var = this.n;
            jw7 jw7Var = this.e;
            if (yh9Var != null && this.j != null) {
                if (yh9Var.s() != 0 && !yh9Var.j()) {
                    j2 = yh9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (jw7Var != null) {
                        a7eVar = jw7Var.W;
                    } else {
                        a7eVar = null;
                    }
                    yh9 yh9Var2 = this.n;
                    if (yh9Var2 != null && !yh9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (a7eVar != null) {
                        ArrayList a = suf.a(a7eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                pu7 pu7Var = (pu7) obj;
                                int i4 = size;
                                String str = pu7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, pu7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (jw7Var != null) {
                        ArrayList arrayList2 = jw7Var.a;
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
            j37Var2.t0(b);
            if (jw7Var != null && jw7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (jw7Var != null && jw7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                w27Var.a.setExtras(bundle);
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
                        w27Var.a.setSessionActivity(activity);
                    }
                }
                yh9 yh9Var3 = this.n;
                if (yh9Var3 != null && (j37Var = this.p) != null && mediaInfo != null && (fz6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = fz6Var.b;
                    if (yh9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    fz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    fz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    j37 j37Var3 = this.p;
                    if (j37Var3 != null && (metadata = ((a) ((kt4) j37Var3.c).b).a.getMetadata()) != null) {
                        ot otVar = MediaMetadataCompat.d;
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
                        hz6Var = new hz6();
                    } else {
                        hz6Var = new hz6(mediaMetadataCompat);
                    }
                    hz6Var.i(j);
                    if (string != null) {
                        hz6Var.j("android.media.metadata.TITLE", string);
                        hz6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        hz6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    j37Var.s0(new MediaMetadataCompat(hz6Var.a));
                    Uri d = d(fz6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(fz6Var);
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
            j37Var2.s0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
