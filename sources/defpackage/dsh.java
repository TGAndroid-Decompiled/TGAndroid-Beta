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
public final class dsh {
    public static final lr6 v = new lr6("MediaSessionManager", null);
    public final Context a;
    public final kg1 b;
    public final oof c;
    public final psa d;
    public final k48 e;
    public final ComponentName f;
    public final ComponentName g;
    public final jq2 h;
    public final jq2 i;
    public final wgh j;
    public final lq9 k;
    public final mof l;
    public final umh m;
    public fr9 n;
    public CastDevice o;
    public ta7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public dsh(Context context, kg1 kg1Var, oof oofVar) {
        psa psaVar;
        k48 k48Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        k48 k48Var2;
        int size;
        this.a = context;
        this.b = kg1Var;
        this.c = oofVar;
        lr6 lr6Var = hg1.l;
        g4h.e("Must be called from the main thread.");
        hg1 hg1Var = hg1.n;
        wgh wghVar = null;
        if (hg1Var != null) {
            psaVar = hg1Var.b();
        } else {
            psaVar = null;
        }
        this.d = psaVar;
        ig1 ig1Var = kg1Var.f;
        if (ig1Var == null) {
            k48Var = null;
        } else {
            k48Var = ig1Var.d;
        }
        this.e = k48Var;
        this.m = new umh(this, (byte) 2);
        if (ig1Var == null) {
            str = null;
        } else {
            str = ig1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (ig1Var == null) {
            str2 = null;
        } else {
            str2 = ig1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        jq2 jq2Var = new jq2(context);
        this.h = jq2Var;
        jq2Var.f = new rff(this, (byte) 9);
        jq2 jq2Var2 = new jq2(context);
        this.i = jq2Var2;
        jq2Var2.f = new g9a(this, (byte) 29);
        this.k = new lq9(Looper.getMainLooper(), (byte) 3);
        lr6 lr6Var2 = wgh.u;
        ig1 ig1Var2 = kg1Var.f;
        if (ig1Var2 != null && (k48Var2 = ig1Var2.d) != null) {
            b5g b5gVar = k48Var2.Z;
            if (b5gVar != null) {
                ArrayList a = qsh.a(b5gVar);
                int[] b = qsh.b(b5gVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(lr6Var2.a, lr6Var2.d(q28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            wghVar = new wgh(context);
        }
        this.j = wghVar;
        this.l = new mof(this, (byte) 6);
    }

    public final void a(fr9 fr9Var, CastDevice castDevice) {
        ig1 ig1Var;
        ComponentName componentName;
        kg1 kg1Var = this.b;
        if (kg1Var == null) {
            ig1Var = null;
        } else {
            ig1Var = kg1Var.f;
        }
        if (!this.q && kg1Var != null && ig1Var != null && this.e != null && fr9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = fr9Var;
            fr9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (ig1Var.f) {
                ta7 ta7Var = new ta7(context, "CastMediaSession", componentName, broadcast);
                this.p = ta7Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    pu puVar = MediaMetadataCompat.d;
                    if (puVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) puVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        po6.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        ta7Var.t0(new MediaMetadataCompat(bundle));
                    }
                }
                ta7Var.q0(new ix7(this, (byte) 1), null);
                ta7Var.o0(true);
                this.c.T(ta7Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsh.b():void");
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
                fr9 fr9Var = this.n;
                if (fr9Var != null && fr9Var.h()) {
                    ld7 e = fr9Var.e();
                    g4h.h(e);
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
            fr9 fr9Var2 = this.n;
            if (fr9Var2 != null && fr9Var2.h()) {
                ld7 e2 = fr9Var2.e();
                g4h.h(e2);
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

    public final Uri d(s67 s67Var) {
        s4f s4fVar;
        ig1 ig1Var = this.b.f;
        if (ig1Var != null) {
            ig1Var.b();
        }
        ArrayList arrayList = s67Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            s4fVar = (s4f) s67Var.a.get(0);
        } else {
            s4fVar = null;
        }
        if (s4fVar == null) {
            return null;
        }
        return s4fVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        bl3 bl3Var;
        String str;
        MediaMetadata metadata;
        ta7 ta7Var = this.p;
        if (ta7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        ta7 ta7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (ta7Var2 != null && (metadata = ((a) ((ti4) ta7Var2.c).b).a.getMetadata()) != null) {
            pu puVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            bl3Var = new bl3((byte) 21);
        } else {
            bl3Var = new bl3(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        bl3Var.U(str, bitmap);
        ta7Var.t0(new MediaMetadataCompat((Bundle) bl3Var.b));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.p28 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsh.f(android.support.v4.media.session.f, java.lang.String, p28):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            lq9 lq9Var = this.k;
            mof mofVar = this.l;
            if (mofVar != null) {
                lq9Var.removeCallbacks(mofVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    lq9Var.postDelayed(mofVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        wgh wghVar = this.j;
        if (wghVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            jq2 jq2Var = wghVar.i;
            jq2Var.J();
            jq2Var.f = null;
            NotificationManager notificationManager = wghVar.b;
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
        ta7 ta7Var;
        s67 s67Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        bl3 bl3Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        b5g b5gVar;
        long j3;
        int i2;
        ta7 ta7Var2 = this.p;
        if (ta7Var2 != null) {
            ga7 ga7Var = (ga7) ta7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            fr9 fr9Var = this.n;
            k48 k48Var = this.e;
            if (fr9Var != null && this.j != null) {
                if (fr9Var.s() != 0 && !fr9Var.j()) {
                    j2 = fr9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (k48Var != null) {
                        b5gVar = k48Var.Z;
                    } else {
                        b5gVar = null;
                    }
                    fr9 fr9Var2 = this.n;
                    if (fr9Var2 != null && !fr9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (b5gVar != null) {
                        ArrayList a = qsh.a(b5gVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                p28 p28Var = (p28) obj;
                                int i4 = size;
                                String str = p28Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, p28Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (k48Var != null) {
                        ArrayList arrayList2 = k48Var.a;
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
            ta7Var2.u0(b);
            if (k48Var != null && k48Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (k48Var != null && k48Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                ga7Var.a.setExtras(bundle);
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
                        ga7Var.a.setSessionActivity(activity);
                    }
                }
                fr9 fr9Var3 = this.n;
                if (fr9Var3 != null && (ta7Var = this.p) != null && mediaInfo != null && (s67Var = mediaInfo.d) != null) {
                    Bundle bundle2 = s67Var.b;
                    if (fr9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    s67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    s67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    ta7 ta7Var3 = this.p;
                    if (ta7Var3 != null && (metadata = ((a) ((ti4) ta7Var3.c).b).a.getMetadata()) != null) {
                        pu puVar = MediaMetadataCompat.d;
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
                        bl3Var = new bl3((byte) 21);
                    } else {
                        bl3Var = new bl3(mediaMetadataCompat);
                    }
                    bl3Var.V(j);
                    if (string != null) {
                        bl3Var.X("android.media.metadata.TITLE", string);
                        bl3Var.X("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        bl3Var.X("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    ta7Var.t0(new MediaMetadataCompat((Bundle) bl3Var.b));
                    Uri d = d(s67Var);
                    if (d != null) {
                        this.h.I(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(s67Var);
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
            ta7Var2.t0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
