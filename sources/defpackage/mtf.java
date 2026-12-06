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
public final class mtf {
    public static final zi6 v = new zi6("MediaSessionManager", null);
    public final Context a;
    public final re1 b;
    public final upd c;
    public final gha d;
    public final ev7 e;
    public final ComponentName f;
    public final ComponentName g;
    public final vn2 h;
    public final vn2 i;
    public final fif j;
    public final ag9 k;
    public final f1e l;
    public final eof m;
    public vg9 n;
    public CastDevice o;
    public f27 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public mtf(Context context, re1 re1Var, upd updVar) {
        gha ghaVar;
        ev7 ev7Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        ev7 ev7Var2;
        int size;
        this.a = context;
        this.b = re1Var;
        this.c = updVar;
        zi6 zi6Var = oe1.l;
        r4f.e("Must be called from the main thread.");
        oe1 oe1Var = oe1.n;
        fif fifVar = null;
        if (oe1Var != null) {
            ghaVar = oe1Var.b();
        } else {
            ghaVar = null;
        }
        this.d = ghaVar;
        pe1 pe1Var = re1Var.f;
        if (pe1Var == null) {
            ev7Var = null;
        } else {
            ev7Var = pe1Var.d;
        }
        this.e = ev7Var;
        this.m = new eof(this, (byte) 2);
        if (pe1Var == null) {
            str = null;
        } else {
            str = pe1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (pe1Var == null) {
            str2 = null;
        } else {
            str2 = pe1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        vn2 vn2Var = new vn2(context);
        this.h = vn2Var;
        vn2Var.f = new rgd(this, (byte) 9);
        vn2 vn2Var2 = new vn2(context);
        this.i = vn2Var2;
        vn2Var2.f = new crd(this);
        this.k = new ag9(Looper.getMainLooper(), (byte) 3);
        zi6 zi6Var2 = fif.u;
        pe1 pe1Var2 = re1Var.f;
        if (pe1Var2 != null && (ev7Var2 = pe1Var2.d) != null) {
            h6e h6eVar = ev7Var2.W;
            if (h6eVar != null) {
                ArrayList a = ztf.a(h6eVar);
                int[] b = ztf.b(h6eVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r2 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(zi6Var2.a, zi6Var2.d(lt7.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            fifVar = new fif(context);
        }
        this.j = fifVar;
        this.l = new f1e(this, (byte) 5);
    }

    public final void a(vg9 vg9Var, CastDevice castDevice) {
        pe1 pe1Var;
        ComponentName componentName;
        re1 re1Var = this.b;
        if (re1Var == null) {
            pe1Var = null;
        } else {
            pe1Var = re1Var.f;
        }
        if (!this.q && re1Var != null && pe1Var != null && this.e != null && vg9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = vg9Var;
            vg9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (pe1Var.f) {
                f27 f27Var = new f27(context, "CastMediaSession", componentName, broadcast);
                this.p = f27Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ht htVar = MediaMetadataCompat.d;
                    if (htVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) htVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        eg6.i("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        f27Var.r0(new MediaMetadataCompat(bundle));
                    }
                }
                f27Var.p0(new go7(this, (byte) 1), null);
                f27Var.m0(true);
                this.c.T(f27Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtf.b():void");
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
                vg9 vg9Var = this.n;
                if (vg9Var != null && vg9Var.h()) {
                    x47 e = vg9Var.e();
                    r4f.h(e);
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
            vg9 vg9Var2 = this.n;
            if (vg9Var2 != null && vg9Var2.h()) {
                x47 e2 = vg9Var2.e();
                r4f.h(e2);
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

    public final Uri d(ay6 ay6Var) {
        y5d y5dVar;
        pe1 pe1Var = this.b.f;
        if (pe1Var != null) {
            pe1Var.b();
        }
        ArrayList arrayList = ay6Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            y5dVar = (y5d) ay6Var.a.get(0);
        } else {
            y5dVar = null;
        }
        if (y5dVar == null) {
            return null;
        }
        return y5dVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        cy6 cy6Var;
        String str;
        MediaMetadata metadata;
        f27 f27Var = this.p;
        if (f27Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        f27 f27Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (f27Var2 != null && (metadata = ((a) ((et4) f27Var2.c).b).a.getMetadata()) != null) {
            ht htVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            cy6Var = new cy6();
        } else {
            cy6Var = new cy6(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        cy6Var.h(str, bitmap);
        f27Var.r0(new MediaMetadataCompat(cy6Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.kt7 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mtf.f(android.support.v4.media.session.f, java.lang.String, kt7):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            ag9 ag9Var = this.k;
            f1e f1eVar = this.l;
            if (f1eVar != null) {
                ag9Var.removeCallbacks(f1eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ag9Var.postDelayed(f1eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        fif fifVar = this.j;
        if (fifVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            vn2 vn2Var = fifVar.i;
            vn2Var.K();
            vn2Var.f = null;
            NotificationManager notificationManager = fifVar.b;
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
        f27 f27Var;
        ay6 ay6Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        cy6 cy6Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        h6e h6eVar;
        long j3;
        int i2;
        f27 f27Var2 = this.p;
        if (f27Var2 != null) {
            s17 s17Var = (s17) f27Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            vg9 vg9Var = this.n;
            ev7 ev7Var = this.e;
            if (vg9Var != null && this.j != null) {
                if (vg9Var.s() != 0 && !vg9Var.j()) {
                    j2 = vg9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(i, j2, 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (ev7Var != null) {
                        h6eVar = ev7Var.W;
                    } else {
                        h6eVar = null;
                    }
                    vg9 vg9Var2 = this.n;
                    if (vg9Var2 != null && !vg9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (h6eVar != null) {
                        ArrayList a = ztf.a(h6eVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                kt7 kt7Var = (kt7) obj;
                                int i4 = size;
                                String str = kt7Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, kt7Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (ev7Var != null) {
                        ArrayList arrayList2 = ev7Var.a;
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
            f27Var2.s0(b);
            if (ev7Var != null && ev7Var.X) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (ev7Var != null && ev7Var.Y) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                s17Var.a.setExtras(bundle);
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
                        s17Var.a.setSessionActivity(activity);
                    }
                }
                vg9 vg9Var3 = this.n;
                if (vg9Var3 != null && (f27Var = this.p) != null && mediaInfo != null && (ay6Var = mediaInfo.d) != null) {
                    Bundle bundle2 = ay6Var.b;
                    if (vg9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    ay6.c(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    ay6.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    f27 f27Var3 = this.p;
                    if (f27Var3 != null && (metadata = ((a) ((et4) f27Var3.c).b).a.getMetadata()) != null) {
                        ht htVar = MediaMetadataCompat.d;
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
                        cy6Var = new cy6();
                    } else {
                        cy6Var = new cy6(mediaMetadataCompat);
                    }
                    cy6Var.i(j);
                    if (string != null) {
                        cy6Var.j("android.media.metadata.TITLE", string);
                        cy6Var.j("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        cy6Var.j("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    f27Var.r0(new MediaMetadataCompat(cy6Var.a));
                    Uri d = d(ay6Var);
                    if (d != null) {
                        this.h.I(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(ay6Var);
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
            f27Var2.r0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
