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
public final class ewf {
    public static final el6 v = new el6("MediaSessionManager", null);
    public final Context a;
    public final ze1 b;
    public final msd c;
    public final jja d;
    public final ax7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final mo2 h;
    public final mo2 i;
    public final wkf j;
    public final di9 k;
    public final x3e l;
    public final wqf m;
    public xi9 n;
    public CastDevice o;
    public y37 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public ewf(Context context, ze1 ze1Var, msd msdVar) {
        jja jjaVar;
        ax7 ax7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        ax7 ax7Var2;
        int size;
        this.a = context;
        this.b = ze1Var;
        this.c = msdVar;
        el6 el6Var = we1.l;
        n7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        wkf wkfVar = null;
        if (we1Var != null) {
            jjaVar = we1Var.b();
        } else {
            jjaVar = null;
        }
        this.d = jjaVar;
        xe1 xe1Var = ze1Var.f;
        if (xe1Var == null) {
            ax7Var = null;
        } else {
            ax7Var = xe1Var.d;
        }
        this.e = ax7Var;
        this.m = new wqf(this, (byte) 2);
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
        mo2Var.f = new q1e(this);
        mo2 mo2Var2 = new mo2(context);
        this.i = mo2Var2;
        mo2Var2.f = new vle(this);
        this.k = new di9(Looper.getMainLooper(), (byte) 3);
        el6 el6Var2 = wkf.u;
        xe1 xe1Var2 = ze1Var.f;
        if (xe1Var2 != null && (ax7Var2 = xe1Var2.d) != null) {
            z8e z8eVar = ax7Var2.W;
            if (z8eVar != null) {
                ArrayList a = rwf.a(z8eVar);
                int[] b = rwf.b(z8eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r2 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(el6Var2.a, el6Var2.d(hv7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            wkfVar = new wkf(context);
        }
        this.j = wkfVar;
        this.l = new x3e(this, (byte) 5);
    }

    public final void a(xi9 xi9Var, CastDevice castDevice) {
        xe1 xe1Var;
        ComponentName componentName;
        ze1 ze1Var = this.b;
        if (ze1Var == null) {
            xe1Var = null;
        } else {
            xe1Var = ze1Var.f;
        }
        if (!this.q && ze1Var != null && xe1Var != null && this.e != null && xi9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = xi9Var;
            xi9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (xe1Var.f) {
                y37 y37Var = new y37(context, "CastMediaSession", componentName, broadcast);
                this.p = y37Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    pt ptVar = MediaMetadataCompat.d;
                    if (ptVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ptVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        ji6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        y37Var.n0(new MediaMetadataCompat(bundle));
                    }
                }
                y37Var.l0(new cq7(this, (byte) 1), null);
                y37Var.j0(true);
                this.c.T(y37Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.b():void");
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
                xi9 xi9Var = this.n;
                if (xi9Var != null && xi9Var.h()) {
                    q67 e = xi9Var.e();
                    n7f.h(e);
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
            xi9 xi9Var2 = this.n;
            if (xi9Var2 != null && xi9Var2.h()) {
                q67 e2 = xi9Var2.e();
                n7f.h(e2);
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

    public final Uri d(uz6 uz6Var) {
        q8d q8dVar;
        xe1 xe1Var = this.b.f;
        if (xe1Var != null) {
            xe1Var.b();
        }
        ArrayList arrayList = uz6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            q8dVar = (q8d) uz6Var.a.get(0);
        } else {
            q8dVar = null;
        }
        if (q8dVar == null) {
            return null;
        }
        return q8dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        wz6 wz6Var;
        String str;
        MediaMetadata metadata;
        y37 y37Var = this.p;
        if (y37Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        y37 y37Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (y37Var2 != null && (metadata = ((a) ((yt4) y37Var2.c).b).a.getMetadata()) != null) {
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
        y37Var.n0(new MediaMetadataCompat(wz6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.gv7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ewf.f(android.support.v4.media.session.f, java.lang.String, gv7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            di9 di9Var = this.k;
            x3e x3eVar = this.l;
            if (x3eVar != null) {
                di9Var.removeCallbacks(x3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    di9Var.postDelayed(x3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        wkf wkfVar = this.j;
        if (wkfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            mo2 mo2Var = wkfVar.i;
            mo2Var.K();
            mo2Var.f = null;
            NotificationManager notificationManager = wkfVar.b;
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
        y37 y37Var;
        uz6 uz6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        wz6 wz6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        z8e z8eVar;
        long j3;
        int i2;
        y37 y37Var2 = this.p;
        if (y37Var2 != null) {
            l37 l37Var = (l37) y37Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            xi9 xi9Var = this.n;
            ax7 ax7Var = this.e;
            if (xi9Var != null && this.j != null) {
                if (xi9Var.s() != 0 && !xi9Var.j()) {
                    j2 = xi9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (ax7Var != null) {
                        z8eVar = ax7Var.W;
                    } else {
                        z8eVar = null;
                    }
                    xi9 xi9Var2 = this.n;
                    if (xi9Var2 != null && !xi9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (z8eVar != null) {
                        ArrayList a = rwf.a(z8eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                gv7 gv7Var = (gv7) obj;
                                int i4 = size;
                                String str = gv7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, gv7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ax7Var != null) {
                        ArrayList arrayList2 = ax7Var.a;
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
            y37Var2.o0(b);
            if (ax7Var != null && ax7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ax7Var != null && ax7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                l37Var.a.setExtras(bundle);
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
                        l37Var.a.setSessionActivity(activity);
                    }
                }
                xi9 xi9Var3 = this.n;
                if (xi9Var3 != null && (y37Var = this.p) != null && mediaInfo != null && (uz6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = uz6Var.b;
                    if (xi9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    uz6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    uz6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    y37 y37Var3 = this.p;
                    if (y37Var3 != null && (metadata = ((a) ((yt4) y37Var3.c).b).a.getMetadata()) != null) {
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
                    y37Var.n0(new MediaMetadataCompat(wz6Var.a));
                    Uri d = d(uz6Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(uz6Var);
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
            y37Var2.n0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
