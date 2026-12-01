package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
public final class hff {
    public static final oh6 u = new oh6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final qs7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final dn2 i;
    public final Resources j;
    public mz0 k;
    public thb l;
    public mr7 m;
    public mr7 n;
    public mr7 o;
    public mr7 p;
    public mr7 q;
    public mr7 r;
    public mr7 s;
    public mr7 t;

    public hff(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        oh6 oh6Var = wd1.l;
        t1f.e("Must be called from the main thread.");
        wd1 wd1Var = wd1.n;
        t1f.h(wd1Var);
        t1f.e("Must be called from the main thread.");
        zd1 zd1Var = wd1Var.e;
        t1f.h(zd1Var);
        xd1 xd1Var = zd1Var.f;
        t1f.h(xd1Var);
        qs7 qs7Var = xd1Var.d;
        t1f.h(qs7Var);
        this.c = qs7Var;
        xd1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xd1Var.a);
        String str = qs7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = qs7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(qs7Var.I);
        this.i = new dn2(context.getApplicationContext(), new gp5(1, dimensionPixelSize, dimensionPixelSize));
        if (m1f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        nff.a(pbf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final mr7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        qs7 qs7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    mr7 mr7Var = this.r;
                    if (mr7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        oh6 oh6Var = brf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = qs7Var.E;
                        if (i3 == 0) {
                            i4 = qs7Var.F;
                        } else if (j == 30000) {
                            i4 = qs7Var.G;
                        }
                        int i5 = qs7Var.S;
                        if (i3 == 0) {
                            i5 = qs7Var.T;
                        } else if (j == 30000) {
                            i5 = qs7Var.U;
                        }
                        mr7 b = new lr7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return mr7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    mr7 mr7Var2 = this.o;
                    if (mr7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        mr7 b2 = new lr7(qs7Var.r, pendingIntent, resources.getString(qs7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return mr7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    mr7 mr7Var3 = this.p;
                    if (mr7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        mr7 b3 = new lr7(qs7Var.s, pendingIntent, resources.getString(qs7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return mr7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    mr7 mr7Var4 = this.t;
                    if (mr7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        mr7 b4 = new lr7(qs7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(qs7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return mr7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    mr7 mr7Var5 = this.s;
                    if (mr7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        mr7 b5 = new lr7(qs7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(qs7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return mr7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    mz0 mz0Var = this.k;
                    int i6 = mz0Var.b;
                    if (mz0Var.a) {
                        mr7 mr7Var6 = this.n;
                        if (mr7Var6 == null) {
                            if (i6 == 2) {
                                i = qs7Var.f;
                                i2 = qs7Var.K;
                            } else {
                                i = qs7Var.h;
                                i2 = qs7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            mr7 b6 = new lr7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return mr7Var6;
                    }
                    mr7 mr7Var7 = this.m;
                    if (mr7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        mr7 b7 = new lr7(qs7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(qs7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return mr7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    mr7 mr7Var8 = this.q;
                    if (mr7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        oh6 oh6Var2 = brf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = qs7Var.w;
                        if (i7 == 0) {
                            i8 = qs7Var.x;
                        } else if (j == 30000) {
                            i8 = qs7Var.y;
                        }
                        int i9 = qs7Var.P;
                        if (i7 == 0) {
                            i9 = qs7Var.Q;
                        } else if (j == 30000) {
                            i9 = qs7Var.R;
                        }
                        mr7 b8 = new lr7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return mr7Var8;
                }
                break;
        }
        oh6 oh6Var3 = u;
        Log.e(oh6Var3.a, oh6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        mr7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            thb thbVar = this.l;
            if (thbVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) thbVar.c;
            }
            Context context = this.a;
            xr7 xr7Var = new xr7(context, "cast_media_notification");
            xr7Var.g(bitmap);
            qs7 qs7Var = this.c;
            xr7Var.F.icon = qs7Var.e;
            xr7Var.e = xr7.c((String) this.k.f);
            int i = 0;
            xr7Var.f = xr7.c(this.j.getString(qs7Var.J, (String) this.k.g));
            xr7Var.f(2, true);
            xr7Var.k = false;
            xr7Var.x = 1;
            ComponentName componentName = this.e;
            if (componentName == null) {
                activities = null;
            } else {
                Intent intent = new Intent();
                intent.putExtra("targetActivity", componentName);
                intent.setAction(componentName.flattenToString());
                intent.setComponent(componentName);
                ArrayList arrayList = new ArrayList();
                ComponentName component = intent.getComponent();
                if (component == null) {
                    component = intent.resolveActivity(context.getPackageManager());
                }
                if (component != null) {
                    int size = arrayList.size();
                    try {
                        for (Intent a2 = d0f.a(context, component); a2 != null; a2 = d0f.a(context, a2.getComponent())) {
                            arrayList.add(size, a2);
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                        throw new IllegalArgumentException(e);
                    }
                }
                arrayList.add(intent);
                if (!arrayList.isEmpty()) {
                    Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                    intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                    activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
                } else {
                    nmb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                xr7Var.g = activities;
            }
            j3e j3eVar = qs7Var.W;
            oh6 oh6Var = u;
            if (j3eVar != null) {
                oh6Var.b("actionsProvider != null", new Object[0]);
                int[] b = brf.b(j3eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = brf.a(j3eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        wq7 wq7Var = (wq7) obj;
                        String str = wq7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new lr7(wq7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), wq7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                oh6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = qs7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    mr7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = qs7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                mr7 mr7Var = (mr7) obj3;
                if (mr7Var != null) {
                    xr7Var.b.add(mr7Var);
                }
            }
            ?? gs7Var = new gs7();
            gs7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                gs7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                gs7Var.f = mediaSessionCompat$Token;
            }
            xr7Var.i(gs7Var);
            notificationManager.notify("castMediaNotification", 1, xr7Var.b());
        }
    }
}
