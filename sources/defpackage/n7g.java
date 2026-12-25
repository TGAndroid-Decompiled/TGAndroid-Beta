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
public final class n7g {
    public static final pr6 v = new pr6("MediaSessionManager", null);
    public final Context a;
    public final og1 b;
    public final y3e c;
    public final xra d;
    public final b48 e;
    public final ComponentName f;
    public final ComponentName g;
    public final pq2 h;
    public final pq2 i;
    public final hwf j;
    public final rp9 k;
    public final w3e l;
    public final f2g m;
    public lq9 n;
    public CastDevice o;
    public ma7 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public n7g(Context context, og1 og1Var, y3e y3eVar) {
        xra xraVar;
        b48 b48Var;
        String str;
        ComponentName componentName;
        String str2;
        ComponentName componentName2;
        b48 b48Var2;
        int size;
        this.a = context;
        this.b = og1Var;
        this.c = y3eVar;
        pr6 pr6Var = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        hwf hwfVar = null;
        if (lg1Var != null) {
            xraVar = lg1Var.b();
        } else {
            xraVar = null;
        }
        this.d = xraVar;
        mg1 mg1Var = og1Var.f;
        if (mg1Var == null) {
            b48Var = null;
        } else {
            b48Var = mg1Var.d;
        }
        this.e = b48Var;
        this.m = new f2g(this, (byte) 2);
        if (mg1Var == null) {
            str = null;
        } else {
            str = mg1Var.b;
        }
        if (!TextUtils.isEmpty(str)) {
            componentName = new ComponentName(context, str);
        } else {
            componentName = null;
        }
        this.f = componentName;
        if (mg1Var == null) {
            str2 = null;
        } else {
            str2 = mg1Var.a;
        }
        if (!TextUtils.isEmpty(str2)) {
            componentName2 = new ComponentName(context, str2);
        } else {
            componentName2 = null;
        }
        this.g = componentName2;
        pq2 pq2Var = new pq2(context);
        this.h = pq2Var;
        pq2Var.f = new kkd(this, (byte) 12);
        pq2 pq2Var2 = new pq2(context);
        this.i = pq2Var2;
        pq2Var2.f = new mkd(this, (byte) 13);
        this.k = new rp9(Looper.getMainLooper(), (byte) 3);
        pr6 pr6Var2 = hwf.u;
        mg1 mg1Var2 = og1Var.f;
        if (mg1Var2 != null && (b48Var2 = mg1Var2.d) != null) {
            mke mkeVar = b48Var2.Z;
            if (mkeVar != null) {
                ArrayList a = a8g.a(mkeVar);
                int[] b = a8g.b(mkeVar);
                if (a == null) {
                    size = 0;
                } else {
                    size = a.size();
                }
                if (a != null && !a.isEmpty()) {
                    if (a.size() > 5) {
                        Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                    } else if (b != null && (r1 = b.length) != 0) {
                        for (int i : b) {
                            if (i < 0 || i >= size) {
                                Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                                break;
                            }
                        }
                    } else {
                        Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                    }
                } else {
                    Log.e(pr6Var2.a, pr6Var2.d(i28.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                }
            }
            hwfVar = new hwf(context);
        }
        this.j = hwfVar;
        this.l = new w3e(this, (byte) 6);
    }

    public final void a(lq9 lq9Var, CastDevice castDevice) {
        mg1 mg1Var;
        ComponentName componentName;
        og1 og1Var = this.b;
        if (og1Var == null) {
            mg1Var = null;
        } else {
            mg1Var = og1Var.f;
        }
        if (!this.q && og1Var != null && mg1Var != null && this.e != null && lq9Var != null && castDevice != null && (componentName = this.g) != null) {
            this.n = lq9Var;
            lq9Var.p(this.m);
            this.o = castDevice;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName);
            Context context = this.a;
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
            if (mg1Var.f) {
                ma7 ma7Var = new ma7(context, "CastMediaSession", componentName, broadcast);
                this.p = ma7Var;
                j(0, null);
                CastDevice castDevice2 = this.o;
                if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                    Bundle bundle = new Bundle();
                    String string = context.getResources().getString(2131689513, this.o.d);
                    ru ruVar = MediaMetadataCompat.d;
                    if (ruVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) ruVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                        to6.k("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                        return;
                    } else {
                        bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                        ma7Var.u0(new MediaMetadataCompat(bundle));
                    }
                }
                ma7Var.s0(new yw7(this, (byte) 1), null);
                ma7Var.q0(true);
                this.c.T(ma7Var);
            }
            this.q = true;
            b();
            return;
        }
        v.b("skip attaching media session", new Object[0]);
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n7g.b():void");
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
                lq9 lq9Var = this.n;
                if (lq9Var != null && lq9Var.h()) {
                    ed7 e = lq9Var.e();
                    rjf.h(e);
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
            lq9 lq9Var2 = this.n;
            if (lq9Var2 != null && lq9Var2.h()) {
                ed7 e2 = lq9Var2.e();
                rjf.h(e2);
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

    public final Uri d(k67 k67Var) {
        ckd ckdVar;
        mg1 mg1Var = this.b.f;
        if (mg1Var != null) {
            mg1Var.b();
        }
        ArrayList arrayList = k67Var.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            ckdVar = (ckd) k67Var.a.get(0);
        } else {
            ckdVar = null;
        }
        if (ckdVar == null) {
            return null;
        }
        return ckdVar.b;
    }

    public final void e(int i, Bitmap bitmap) {
        ci3 ci3Var;
        String str;
        MediaMetadata metadata;
        ma7 ma7Var = this.p;
        if (ma7Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        ma7 ma7Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (ma7Var2 != null && (metadata = ((a) ((yi4) ma7Var2.c).b).a.getMetadata()) != null) {
            ru ruVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        if (mediaMetadataCompat == null) {
            ci3Var = new ci3((byte) 23);
        } else {
            ci3Var = new ci3(mediaMetadataCompat);
        }
        if (i == 0) {
            str = "android.media.metadata.DISPLAY_ICON";
        } else {
            str = "android.media.metadata.ALBUM_ART";
        }
        ci3Var.Q0(str, bitmap);
        ma7Var.u0(new MediaMetadataCompat((Bundle) ci3Var.a));
    }

    public final void f(android.support.v4.media.session.f r12, java.lang.String r13, defpackage.h28 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n7g.f(android.support.v4.media.session.f, java.lang.String, h28):void");
    }

    public final void g(boolean z) {
        if (this.b.h) {
            rp9 rp9Var = this.k;
            w3e w3eVar = this.l;
            if (w3eVar != null) {
                rp9Var.removeCallbacks(w3eVar);
            }
            Context context = this.a;
            Intent intent = new Intent(context, ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    rp9Var.postDelayed(w3eVar, 1000L);
                }
            }
        }
    }

    public final void h() {
        hwf hwfVar = this.j;
        if (hwfVar != null) {
            v.b("Stopping media notification.", new Object[0]);
            pq2 pq2Var = hwfVar.i;
            pq2Var.K();
            pq2Var.f = null;
            NotificationManager notificationManager = hwfVar.b;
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
        ma7 ma7Var;
        k67 k67Var;
        long j;
        MediaMetadataCompat mediaMetadataCompat;
        ci3 ci3Var;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        long j2;
        mke mkeVar;
        long j3;
        int i2;
        ma7 ma7Var2 = this.p;
        if (ma7Var2 != null) {
            z97 z97Var = (z97) ma7Var2.b;
            Bundle bundle = new Bundle();
            f fVar = new f();
            lq9 lq9Var = this.n;
            b48 b48Var = this.e;
            if (lq9Var != null && this.j != null) {
                if (lq9Var.s() != 0 && !lq9Var.j()) {
                    j2 = lq9Var.a();
                } else {
                    j2 = 0;
                }
                fVar.c(1.0f, i, j2);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    if (b48Var != null) {
                        mkeVar = b48Var.Z;
                    } else {
                        mkeVar = null;
                    }
                    lq9 lq9Var2 = this.n;
                    if (lq9Var2 != null && !lq9Var2.j() && !this.n.n()) {
                        j3 = 256;
                    } else {
                        j3 = 0;
                    }
                    if (mkeVar != null) {
                        ArrayList a = a8g.a(mkeVar);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                h28 h28Var = (h28) obj;
                                int i4 = size;
                                String str = h28Var.a;
                                if (!TextUtils.equals(str, "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_PREV") && !TextUtils.equals(str, "com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                                    f(fVar, str, h28Var);
                                } else {
                                    j3 |= c(str, i, bundle);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (b48Var != null) {
                        ArrayList arrayList2 = b48Var.a;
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
            ma7Var2.v0(b);
            if (b48Var != null && b48Var.a0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (b48Var != null && b48Var.b0) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                z97Var.a.setExtras(bundle);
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
                        z97Var.a.setSessionActivity(activity);
                    }
                }
                lq9 lq9Var3 = this.n;
                if (lq9Var3 != null && (ma7Var = this.p) != null && mediaInfo != null && (k67Var = mediaInfo.d) != null) {
                    Bundle bundle2 = k67Var.b;
                    if (lq9Var3.j()) {
                        j = 0;
                    } else {
                        j = mediaInfo.e;
                    }
                    k67.d(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
                    k67.d(1, "com.google.android.gms.cast.metadata.SUBTITLE");
                    String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
                    ma7 ma7Var3 = this.p;
                    if (ma7Var3 != null && (metadata = ((a) ((yi4) ma7Var3.c).b).a.getMetadata()) != null) {
                        ru ruVar = MediaMetadataCompat.d;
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
                        ci3Var = new ci3((byte) 23);
                    } else {
                        ci3Var = new ci3(mediaMetadataCompat);
                    }
                    ci3Var.R0(j);
                    if (string != null) {
                        ci3Var.S0("android.media.metadata.TITLE", string);
                        ci3Var.S0("android.media.metadata.DISPLAY_TITLE", string);
                    }
                    if (string2 != null) {
                        ci3Var.S0("android.media.metadata.DISPLAY_SUBTITLE", string2);
                    }
                    ma7Var.u0(new MediaMetadataCompat((Bundle) ci3Var.a));
                    Uri d = d(k67Var);
                    if (d != null) {
                        this.h.J(d);
                        bitmap = null;
                    } else {
                        bitmap = null;
                        e(0, null);
                    }
                    Uri d2 = d(k67Var);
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
            ma7Var2.u0(new MediaMetadataCompat(new Bundle()));
        }
    }
}
