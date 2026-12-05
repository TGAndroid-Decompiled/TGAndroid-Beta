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
public final class gtf {
    public static final ui6 v = new ui6("MediaSessionManager", null);
    public final Context a;
    public final me1 b;
    public final qpd c;
    public final vga d;
    public final xu7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final rn2 h;
    public final rn2 i;
    public final zhf j;
    public final qf9 k;
    public final ppd l;
    public final ynf m;
    public kg9 n;
    public CastDevice o;
    public z17 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public gtf(Context context, me1 me1Var, qpd qpdVar) {
        vga vgaVar;
        xu7 xu7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        xu7 xu7Var2;
        int size;
        this.a = context;
        this.b = me1Var;
        this.c = qpdVar;
        ui6 ui6Var = je1.l;
        n4f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        zhf zhfVar = null;
        if (je1Var != null) {
            vgaVar = je1Var.b();
        } else {
            vgaVar = null;
        }
        this.d = vgaVar;
        ke1 ke1Var = me1Var.f;
        if (ke1Var == null) {
            xu7Var = null;
        } else {
            xu7Var = ke1Var.d;
        }
        this.e = xu7Var;
        this.m = new ynf(this, (byte) 2);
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
        rn2 rn2Var = new rn2(context);
        this.h = rn2Var;
        rn2Var.f = new egd(this, (byte) 10);
        rn2 rn2Var2 = new rn2(context);
        this.i = rn2Var2;
        rn2Var2.f = new wyd(this);
        this.k = new qf9(Looper.getMainLooper(), (byte) 3);
        ui6 ui6Var2 = zhf.u;
        ke1 ke1Var2 = me1Var.f;
        if (ke1Var2 != null && (xu7Var2 = ke1Var2.d) != null) {
            c6e c6eVar = xu7Var2.W;
            if (c6eVar != null) {
                ArrayList a = ttf.a(c6eVar);
                int[] b = ttf.b(c6eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(ui6Var2.a, ui6Var2.d(et7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            zhfVar = new zhf(context);
        }
        this.j = zhfVar;
        this.l = new ppd(this, (byte) 6);
    }

    public final void a(kg9 kg9Var, CastDevice castDevice) {
        ke1 ke1Var;
        ComponentName componentName;
        me1 me1Var = this.b;
        if (me1Var == null) {
            ke1Var = null;
        } else {
            ke1Var = me1Var.f;
        }
        if (!this.q && me1Var != null && ke1Var != null && this.e != null && kg9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = kg9Var;
            kg9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ke1Var.f) {
                z17 z17Var = new z17(context, "CastMediaSession", componentName, broadcast);
                this.p = z17Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ct ctVar = MediaMetadataCompat.d;
                    if (ctVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ctVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        zf6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        z17Var.s0(new MediaMetadataCompat(bundle));
                    }
                }
                z17Var.q0(new ao7(this, (byte) 1), null);
                z17Var.n0(true);
                this.c.T(z17Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gtf.b():void");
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
                kg9 kg9Var = this.n;
                if (kg9Var != null && kg9Var.h()) {
                    r47 e = kg9Var.e();
                    n4f.h(e);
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
            kg9 kg9Var2 = this.n;
            if (kg9Var2 != null && kg9Var2.h()) {
                r47 e2 = kg9Var2.e();
                n4f.h(e2);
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

    public final Uri d(ux6 ux6Var) {
        r5d r5dVar;
        ke1 ke1Var = this.b.f;
        if (ke1Var != null) {
            ke1Var.b();
        }
        ArrayList arrayList = ux6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            r5dVar = (r5d) ux6Var.a.get(0);
        } else {
            r5dVar = null;
        }
        if (r5dVar == null) {
            return null;
        }
        return r5dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        xx6 xx6Var;
        String str;
        MediaMetadata metadata;
        z17 z17Var = this.p;
        if (z17Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        z17 z17Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (z17Var2 != null && (metadata = ((a) ((cq4) z17Var2.c).b).a.getMetadata()) != null) {
            ct ctVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            xx6Var = new xx6();
        } else {
            xx6Var = new xx6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        xx6Var.h(str, bitmap);
        z17Var.s0(new MediaMetadataCompat(xx6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.dt7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gtf.f(android.support.v4.media.session.f, java.lang.String, dt7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            qf9 qf9Var = this.k;
            ppd ppdVar = this.l;
            if (ppdVar != null) {
                qf9Var.removeCallbacks(ppdVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    qf9Var.postDelayed(ppdVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        zhf zhfVar = this.j;
        if (zhfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            rn2 rn2Var = zhfVar.i;
            rn2Var.K();
            rn2Var.f = null;
            NotificationManager notificationManager = zhfVar.b;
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
        z17 z17Var;
        ux6 ux6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        xx6 xx6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        c6e c6eVar;
        long j3;
        int i2;
        z17 z17Var2 = this.p;
        if (z17Var2 != null) {
            m17 m17Var = (m17) z17Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            kg9 kg9Var = this.n;
            xu7 xu7Var = this.e;
            if (kg9Var != null && this.j != null) {
                if (kg9Var.s() != 0 && !kg9Var.j()) {
                    j2 = kg9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (xu7Var != null) {
                        c6eVar = xu7Var.W;
                    } else {
                        c6eVar = null;
                    }
                    kg9 kg9Var2 = this.n;
                    if (kg9Var2 != null && !kg9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (c6eVar != null) {
                        ArrayList a = ttf.a(c6eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                dt7 dt7Var = (dt7) obj;
                                int i4 = size;
                                String str = dt7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, dt7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (xu7Var != null) {
                        ArrayList arrayList2 = xu7Var.a;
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
            z17Var2.t0(b);
            if (xu7Var != null && xu7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (xu7Var != null && xu7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                m17Var.a.setExtras(bundle);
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
                        m17Var.a.setSessionActivity(activity);
                    }
                }
                kg9 kg9Var3 = this.n;
                if (kg9Var3 != null && (z17Var = this.p) != null && mediaInfo != null && (ux6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = ux6Var.b;
                    if (kg9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    ux6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    ux6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    z17 z17Var3 = this.p;
                    if (z17Var3 != null && (metadata = ((a) ((cq4) z17Var3.c).b).a.getMetadata()) != null) {
                        ct ctVar = MediaMetadataCompat.d;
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
                        xx6Var = new xx6();
                    } else {
                        xx6Var = new xx6(mediaMetadataCompat);
                    }
                    xx6Var.i(j);
                    if (string != null) {
                        xx6Var.j("android.media.metadata.TITLE", string);
                        xx6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        xx6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    z17Var.s0(new MediaMetadataCompat(xx6Var.a));
                    Uri d = d(ux6Var);
                    if (d != null) {
                        this.h.I(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(ux6Var);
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
            z17Var2.s0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
