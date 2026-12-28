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
public final class e7i {
    public static final el6 u = new el6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final ex7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final un2 i;
    public final Resources j;
    public r01 k;
    public ck9 l;
    public aw7 m;
    public aw7 n;
    public aw7 o;
    public aw7 p;
    public aw7 q;
    public aw7 r;
    public aw7 s;
    public aw7 t;

    public e7i(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        el6 el6Var = ye1.l;
        dvh.e("Must be called from the main thread.");
        ye1 ye1Var = ye1.n;
        dvh.h(ye1Var);
        dvh.e("Must be called from the main thread.");
        bf1 bf1Var = ye1Var.e;
        dvh.h(bf1Var);
        ze1 ze1Var = bf1Var.f;
        dvh.h(ze1Var);
        ex7 ex7Var = ze1Var.d;
        dvh.h(ex7Var);
        this.c = ex7Var;
        ze1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ze1Var.a);
        String str = ex7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = ex7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(ex7Var.L);
        this.i = new un2(context.getApplicationContext(), new xs5(1, dimensionPixelSize, dimensionPixelSize));
        if (suh.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        k7i.a(m3i.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final aw7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        ex7 ex7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    aw7 aw7Var = this.r;
                    if (aw7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        el6 el6Var = xii.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = ex7Var.H;
                        if (i3 == 0) {
                            i4 = ex7Var.I;
                        } else if (j == 30000) {
                            i4 = ex7Var.J;
                        }
                        int i5 = ex7Var.V;
                        if (i3 == 0) {
                            i5 = ex7Var.W;
                        } else if (j == 30000) {
                            i5 = ex7Var.X;
                        }
                        aw7 b = new zv7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return aw7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    aw7 aw7Var2 = this.o;
                    if (aw7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        aw7 b2 = new zv7(ex7Var.r, pendingIntent, resources.getString(ex7Var.Q)).b();
                        this.o = b2;
                        return b2;
                    }
                    return aw7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    aw7 aw7Var3 = this.p;
                    if (aw7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        aw7 b3 = new zv7(ex7Var.s, pendingIntent, resources.getString(ex7Var.R)).b();
                        this.p = b3;
                        return b3;
                    }
                    return aw7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    aw7 aw7Var4 = this.t;
                    if (aw7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        aw7 b4 = new zv7(ex7Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(ex7Var.Y)).b();
                        this.t = b4;
                        return b4;
                    }
                    return aw7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    aw7 aw7Var5 = this.s;
                    if (aw7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        aw7 b5 = new zv7(ex7Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(ex7Var.Y, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return aw7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    r01 r01Var = this.k;
                    int i6 = r01Var.b;
                    if (r01Var.a) {
                        aw7 aw7Var6 = this.n;
                        if (aw7Var6 == null) {
                            if (i6 == 2) {
                                i = ex7Var.f;
                                i2 = ex7Var.N;
                            } else {
                                i = ex7Var.h;
                                i2 = ex7Var.O;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            aw7 b6 = new zv7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return aw7Var6;
                    }
                    aw7 aw7Var7 = this.m;
                    if (aw7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        aw7 b7 = new zv7(ex7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(ex7Var.P)).b();
                        this.m = b7;
                        return b7;
                    }
                    return aw7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    aw7 aw7Var8 = this.q;
                    if (aw7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        el6 el6Var2 = xii.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = ex7Var.w;
                        if (i7 == 0) {
                            i8 = ex7Var.x;
                        } else if (j == 30000) {
                            i8 = ex7Var.y;
                        }
                        int i9 = ex7Var.S;
                        if (i7 == 0) {
                            i9 = ex7Var.T;
                        } else if (j == 30000) {
                            i9 = ex7Var.U;
                        }
                        aw7 b8 = new zv7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return aw7Var8;
                }
                break;
        }
        el6 el6Var3 = u;
        Log.e(el6Var3.a, el6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        aw7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            ck9 ck9Var = this.l;
            if (ck9Var == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) ck9Var.c;
            }
            Context context = this.a;
            lw7 lw7Var = new lw7(context, "cast_media_notification");
            lw7Var.g(bitmap);
            ex7 ex7Var = this.c;
            lw7Var.F.icon = ex7Var.e;
            lw7Var.e = lw7.c((String) this.k.f);
            int i = 0;
            lw7Var.f = lw7.c(this.j.getString(ex7Var.M, (String) this.k.g));
            lw7Var.f(2, true);
            lw7Var.k = false;
            lw7Var.x = 1;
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
                        for (Intent a2 = bth.a(context, component); a2 != null; a2 = bth.a(context, a2.getComponent())) {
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
                    vce.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                lw7Var.g = activities;
            }
            ivg ivgVar = ex7Var.Z;
            el6 el6Var = u;
            if (ivgVar != null) {
                el6Var.b("actionsProvider != null", new Object[0]);
                int[] b = xii.b(ivgVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = xii.a(ivgVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        kv7 kv7Var = (kv7) obj;
                        String str = kv7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new zv7(kv7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), kv7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                el6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = ex7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    aw7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = ex7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                aw7 aw7Var = (aw7) obj3;
                if (aw7Var != null) {
                    lw7Var.b.add(aw7Var);
                }
            }
            ?? uw7Var = new uw7();
            uw7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                uw7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                uw7Var.f = mediaSessionCompat$Token;
            }
            lw7Var.i(uw7Var);
            notificationManager.notify("castMediaNotification", 1, lw7Var.b());
        }
    }
}
