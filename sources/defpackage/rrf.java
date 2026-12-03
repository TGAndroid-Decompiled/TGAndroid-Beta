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
public final class rrf {
    public static final ki6 v = new ki6("MediaSessionManager", null);
    public final Context a;
    public final me1 b;
    public final aod c;
    public final ofa d;
    public final kt7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final sn2 h;
    public final sn2 i;
    public final kgf j;
    public final le9 k;
    public final znd l;
    public final jmf m;
    public ff9 n;
    public CastDevice o;
    public p17 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public rrf(Context context, me1 me1Var, aod aodVar) {
        ofa ofaVar;
        kt7 kt7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        kt7 kt7Var2;
        int size;
        this.a = context;
        this.b = me1Var;
        this.c = aodVar;
        ki6 ki6Var = je1.l;
        u2f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        kgf kgfVar = null;
        if (je1Var != null) {
            ofaVar = je1Var.b();
        } else {
            ofaVar = null;
        }
        this.d = ofaVar;
        ke1 ke1Var = me1Var.f;
        if (ke1Var == null) {
            kt7Var = null;
        } else {
            kt7Var = ke1Var.d;
        }
        this.e = kt7Var;
        this.m = new jmf(this, (byte) 2);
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
        sn2 sn2Var = new sn2(context);
        this.h = sn2Var;
        sn2Var.f = new wed(this, (byte) 9);
        sn2 sn2Var2 = new sn2(context);
        this.i = sn2Var2;
        sn2Var2.f = new gxd(this);
        this.k = new le9(Looper.getMainLooper(), (byte) 3);
        ki6 ki6Var2 = kgf.u;
        ke1 ke1Var2 = me1Var.f;
        if (ke1Var2 != null && (kt7Var2 = ke1Var2.d) != null) {
            m4e m4eVar = kt7Var2.W;
            if (m4eVar != null) {
                ArrayList a = esf.a(m4eVar);
                int[] b = esf.b(m4eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(ki6Var2.a, ki6Var2.d(rr7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            kgfVar = new kgf(context);
        }
        this.j = kgfVar;
        this.l = new znd(this, (byte) 6);
    }

    public final void a(ff9 ff9Var, CastDevice castDevice) {
        ke1 ke1Var;
        ComponentName componentName;
        me1 me1Var = this.b;
        if (me1Var == null) {
            ke1Var = null;
        } else {
            ke1Var = me1Var.f;
        }
        if (!this.q && me1Var != null && ke1Var != null && this.e != null && ff9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = ff9Var;
            ff9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ke1Var.f) {
                p17 p17Var = new p17(context, "CastMediaSession", componentName, broadcast);
                this.p = p17Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ct ctVar = MediaMetadataCompat.d;
                    if (ctVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ctVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        pf6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        p17Var.s0(new MediaMetadataCompat(bundle));
                    }
                }
                p17Var.q0(new pn7(this, (byte) 1), null);
                p17Var.n0(true);
                this.c.T(p17Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rrf.b():void");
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
                ff9 ff9Var = this.n;
                if (ff9Var != null && ff9Var.h()) {
                    h47 e = ff9Var.e();
                    u2f.h(e);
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
            ff9 ff9Var2 = this.n;
            if (ff9Var2 != null && ff9Var2.h()) {
                h47 e2 = ff9Var2.e();
                u2f.h(e2);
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

    public final Uri d(kx6 kx6Var) {
        c4d c4dVar;
        ke1 ke1Var = this.b.f;
        if (ke1Var != null) {
            ke1Var.b();
        }
        ArrayList arrayList = kx6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            c4dVar = (c4d) kx6Var.a.get(0);
        } else {
            c4dVar = null;
        }
        if (c4dVar == null) {
            return null;
        }
        return c4dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        oz3 oz3Var;
        String str;
        MediaMetadata metadata;
        p17 p17Var = this.p;
        if (p17Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        p17 p17Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (p17Var2 != null && (metadata = ((a) ((up4) p17Var2.c).b).a.getMetadata()) != null) {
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
            oz3Var = new oz3((byte) 20);
        } else {
            oz3Var = new oz3(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        oz3Var.G(str, bitmap);
        p17Var.s0(new MediaMetadataCompat((Bundle) oz3Var.b));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.qr7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rrf.f(android.support.v4.media.session.f, java.lang.String, qr7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            le9 le9Var = this.k;
            znd zndVar = this.l;
            if (zndVar != null) {
                le9Var.removeCallbacks(zndVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    le9Var.postDelayed(zndVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        kgf kgfVar = this.j;
        if (kgfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            sn2 sn2Var = kgfVar.i;
            sn2Var.K();
            sn2Var.f = null;
            NotificationManager notificationManager = kgfVar.b;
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
        p17 p17Var;
        kx6 kx6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        oz3 oz3Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        m4e m4eVar;
        long j3;
        int i2;
        p17 p17Var2 = this.p;
        if (p17Var2 != null) {
            c17 c17Var = (c17) p17Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            ff9 ff9Var = this.n;
            kt7 kt7Var = this.e;
            if (ff9Var != null && this.j != null) {
                if (ff9Var.s() != 0 && !ff9Var.j()) {
                    j2 = ff9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (kt7Var != null) {
                        m4eVar = kt7Var.W;
                    } else {
                        m4eVar = null;
                    }
                    ff9 ff9Var2 = this.n;
                    if (ff9Var2 != null && !ff9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (m4eVar != null) {
                        ArrayList a = esf.a(m4eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                qr7 qr7Var = (qr7) obj;
                                int i4 = size;
                                String str = qr7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, qr7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (kt7Var != null) {
                        ArrayList arrayList2 = kt7Var.a;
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
            p17Var2.u0(b);
            if (kt7Var != null && kt7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (kt7Var != null && kt7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                c17Var.a.setExtras(bundle);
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
                        c17Var.a.setSessionActivity(activity);
                    }
                }
                ff9 ff9Var3 = this.n;
                if (ff9Var3 != null && (p17Var = this.p) != null && mediaInfo != null && (kx6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = kx6Var.b;
                    if (ff9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    kx6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    kx6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    p17 p17Var3 = this.p;
                    if (p17Var3 != null && (metadata = ((a) ((up4) p17Var3.c).b).a.getMetadata()) != null) {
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
                        oz3Var = new oz3((byte) 20);
                    } else {
                        oz3Var = new oz3(mediaMetadataCompat);
                    }
                    oz3Var.H(j);
                    if (string != null) {
                        oz3Var.K("android.media.metadata.TITLE", string);
                        oz3Var.K("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        oz3Var.K("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    p17Var.s0(new MediaMetadataCompat((Bundle) oz3Var.b));
                    Uri d = d(kx6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(kx6Var);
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
            p17Var2.s0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
