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
public final class k6g {
    public static final jq6 v = new jq6("MediaSessionManager", null);
    public final Context a;
    public final qf1 b;
    public final s2e c;
    public final gra d;
    public final b38 e;
    public final ComponentName f;
    public final ComponentName g;
    public final pp2 h;
    public final pp2 i;
    public final dvf j;
    public final yo9 k;
    public final cee l;
    public final c1g m;
    public tp9 n;
    public CastDevice o;
    public p97 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public k6g(Context context, qf1 qf1Var, s2e s2eVar) {
        gra graVar;
        b38 b38Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        b38 b38Var2;
        int size;
        this.a = context;
        this.b = qf1Var;
        this.c = s2eVar;
        jq6 jq6Var = nf1.l;
        mif.e("Must be called from the main thread.");
        nf1 nf1Var = nf1.n;
        dvf dvfVar = null;
        if (nf1Var != null) {
            graVar = nf1Var.b();
        } else {
            graVar = null;
        }
        this.d = graVar;
        of1 of1Var = qf1Var.f;
        if (of1Var == null) {
            b38Var = null;
        } else {
            b38Var = of1Var.d;
        }
        this.e = b38Var;
        this.m = new c1g(this, (byte) 2);
        if (of1Var == null) {
            str = null;
        } else {
            str = of1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (of1Var == null) {
            str2 = null;
        } else {
            str2 = of1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        pp2 pp2Var = new pp2(context);
        this.h = pp2Var;
        pp2Var.f = new hue(this);
        pp2 pp2Var2 = new pp2(context);
        this.i = pp2Var2;
        pp2Var2.f = new grd(this, (byte) 12);
        this.k = new yo9(Looper.getMainLooper(), (byte) 3);
        jq6 jq6Var2 = dvf.u;
        of1 of1Var2 = qf1Var.f;
        if (of1Var2 != null && (b38Var2 = of1Var2.d) != null) {
            fje fjeVar = b38Var2.Z;
            if (fjeVar != null) {
                ArrayList a = x6g.a(fjeVar);
                int[] b = x6g.b(fjeVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r2 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(jq6Var2.a, jq6Var2.d(h18.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            dvfVar = new dvf(context);
        }
        this.j = dvfVar;
        this.l = new cee(this, (byte) 5);
    }

    public final void a(tp9 tp9Var, CastDevice castDevice) {
        of1 of1Var;
        ComponentName componentName;
        qf1 qf1Var = this.b;
        if (qf1Var == null) {
            of1Var = null;
        } else {
            of1Var = qf1Var.f;
        }
        if (!this.q && qf1Var != null && of1Var != null && this.e != null && tp9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = tp9Var;
            tp9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (of1Var.f) {
                p97 p97Var = new p97(context, "CastMediaSession", componentName, broadcast);
                this.p = p97Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    rt rtVar = MediaMetadataCompat.d;
                    if (rtVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) rtVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        nn6.k("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        p97Var.t0(new MediaMetadataCompat(bundle));
                    }
                }
                p97Var.q0(new bw7(this, (byte) 1), null);
                p97Var.o0(true);
                this.c.T(p97Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6g.b():void");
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
                tp9 tp9Var = this.n;
                if (tp9Var != null && tp9Var.h()) {
                    gc7 e = tp9Var.e();
                    mif.h(e);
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
            tp9 tp9Var2 = this.n;
            if (tp9Var2 != null && tp9Var2.h()) {
                gc7 e2 = tp9Var2.e();
                mif.h(e2);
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

    public final Uri d(n57 n57Var) {
        wid widVar;
        of1 of1Var = this.b.f;
        if (of1Var != null) {
            of1Var.b();
        }
        ArrayList arrayList = n57Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            widVar = (wid) n57Var.a.get(0);
        } else {
            widVar = null;
        }
        if (widVar == null) {
            return null;
        }
        return widVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        ah3 ah3Var;
        String str;
        MediaMetadata metadata;
        p97 p97Var = this.p;
        if (p97Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        p97 p97Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (p97Var2 != null && (metadata = ((a) ((bb4) p97Var2.c).b).a.getMetadata()) != null) {
            rt rtVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            ah3Var = new ah3((byte) 25);
        } else {
            ah3Var = new ah3(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        ah3Var.L0(str, bitmap);
        p97Var.t0(new MediaMetadataCompat((Bundle) ah3Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.g18 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6g.f(android.support.v4.media.session.f, java.lang.String, g18):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            yo9 yo9Var = this.k;
            cee ceeVar = this.l;
            if (ceeVar != null) {
                yo9Var.removeCallbacks(ceeVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    yo9Var.postDelayed(ceeVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        dvf dvfVar = this.j;
        if (dvfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            pp2 pp2Var = dvfVar.i;
            pp2Var.K();
            pp2Var.f = null;
            NotificationManager notificationManager = dvfVar.b;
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
        p97 p97Var;
        n57 n57Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        ah3 ah3Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        fje fjeVar;
        long j3;
        int i2;
        p97 p97Var2 = this.p;
        if (p97Var2 != null) {
            c97 c97Var = (c97) p97Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            tp9 tp9Var = this.n;
            b38 b38Var = this.e;
            if (tp9Var != null && this.j != null) {
                if (tp9Var.s() != 0 && !tp9Var.j()) {
                    j2 = tp9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (b38Var != null) {
                        fjeVar = b38Var.Z;
                    } else {
                        fjeVar = null;
                    }
                    tp9 tp9Var2 = this.n;
                    if (tp9Var2 != null && !tp9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (fjeVar != null) {
                        ArrayList a = x6g.a(fjeVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                g18 g18Var = (g18) obj;
                                int i4 = size;
                                String str = g18Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, g18Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (b38Var != null) {
                        ArrayList arrayList2 = b38Var.a;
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
            p97Var2.u0(b);
            if (b38Var != null && b38Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (b38Var != null && b38Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                c97Var.a.setExtras(bundle);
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
                        c97Var.a.setSessionActivity(activity);
                    }
                }
                tp9 tp9Var3 = this.n;
                if (tp9Var3 != null && (p97Var = this.p) != null && mediaInfo != null && (n57Var = mediaInfo.d) != null) {
                    Bundle bundle2 = n57Var.b;
                    if (tp9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    n57.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    n57.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    p97 p97Var3 = this.p;
                    if (p97Var3 != null && (metadata = ((a) ((bb4) p97Var3.c).b).a.getMetadata()) != null) {
                        rt rtVar = MediaMetadataCompat.d;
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
                        ah3Var = new ah3((byte) 25);
                    } else {
                        ah3Var = new ah3(mediaMetadataCompat);
                    }
                    ah3Var.M0(j);
                    if (string != null) {
                        ah3Var.N0("android.media.metadata.TITLE", string);
                        ah3Var.N0("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        ah3Var.N0("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    p97Var.t0(new MediaMetadataCompat((Bundle) ah3Var.a));
                    Uri d = d(n57Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(n57Var);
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
            p97Var2.t0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
