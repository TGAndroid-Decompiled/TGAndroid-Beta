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
public final class ief {
    public static final rg6 u = new rg6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final rr7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final km2 i;
    public final Resources j;
    public bz0 k;
    public gbb l;
    public nq7 m;
    public nq7 n;
    public nq7 o;
    public nq7 p;
    public nq7 q;
    public nq7 r;
    public nq7 s;
    public nq7 t;

    public ief(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        rg6 rg6Var = kd1.l;
        r0f.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        r0f.h(kd1Var);
        r0f.e("Must be called from the main thread.");
        nd1 nd1Var = kd1Var.e;
        r0f.h(nd1Var);
        ld1 ld1Var = nd1Var.f;
        r0f.h(ld1Var);
        rr7 rr7Var = ld1Var.d;
        r0f.h(rr7Var);
        this.c = rr7Var;
        ld1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ld1Var.a);
        String str = rr7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = rr7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(rr7Var.I);
        this.i = new km2(context.getApplicationContext(), new ko5(1, dimensionPixelSize, dimensionPixelSize));
        if (m0f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        oef.a(qaf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final nq7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        rr7 rr7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    nq7 nq7Var = this.r;
                    if (nq7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        rg6 rg6Var = cqf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = rr7Var.E;
                        if (i3 == 0) {
                            i4 = rr7Var.F;
                        } else if (j == 30000) {
                            i4 = rr7Var.G;
                        }
                        int i5 = rr7Var.S;
                        if (i3 == 0) {
                            i5 = rr7Var.T;
                        } else if (j == 30000) {
                            i5 = rr7Var.U;
                        }
                        nq7 b = new mq7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return nq7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    nq7 nq7Var2 = this.o;
                    if (nq7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        nq7 b2 = new mq7(rr7Var.r, pendingIntent, resources.getString(rr7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return nq7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    nq7 nq7Var3 = this.p;
                    if (nq7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        nq7 b3 = new mq7(rr7Var.s, pendingIntent, resources.getString(rr7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return nq7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    nq7 nq7Var4 = this.t;
                    if (nq7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        nq7 b4 = new mq7(rr7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(rr7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return nq7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    nq7 nq7Var5 = this.s;
                    if (nq7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        nq7 b5 = new mq7(rr7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(rr7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return nq7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    bz0 bz0Var = this.k;
                    int i6 = bz0Var.b;
                    if (bz0Var.a) {
                        nq7 nq7Var6 = this.n;
                        if (nq7Var6 == null) {
                            if (i6 == 2) {
                                i = rr7Var.f;
                                i2 = rr7Var.K;
                            } else {
                                i = rr7Var.h;
                                i2 = rr7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            nq7 b6 = new mq7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return nq7Var6;
                    }
                    nq7 nq7Var7 = this.m;
                    if (nq7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        nq7 b7 = new mq7(rr7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(rr7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return nq7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    nq7 nq7Var8 = this.q;
                    if (nq7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        rg6 rg6Var2 = cqf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = rr7Var.w;
                        if (i7 == 0) {
                            i8 = rr7Var.x;
                        } else if (j == 30000) {
                            i8 = rr7Var.y;
                        }
                        int i9 = rr7Var.P;
                        if (i7 == 0) {
                            i9 = rr7Var.Q;
                        } else if (j == 30000) {
                            i9 = rr7Var.R;
                        }
                        nq7 b8 = new mq7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return nq7Var8;
                }
                break;
        }
        rg6 rg6Var3 = u;
        Log.e(rg6Var3.a, rg6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        nq7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            gbb gbbVar = this.l;
            if (gbbVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) gbbVar.c;
            }
            Context context = this.a;
            yq7 yq7Var = new yq7(context, "cast_media_notification");
            yq7Var.g(bitmap);
            rr7 rr7Var = this.c;
            yq7Var.F.icon = rr7Var.e;
            yq7Var.e = yq7.c((String) this.k.f);
            int i = 0;
            yq7Var.f = yq7.c(this.j.getString(rr7Var.J, (String) this.k.g));
            yq7Var.f(2, true);
            yq7Var.k = false;
            yq7Var.x = 1;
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
                        for (Intent a2 = dze.a(context, component); a2 != null; a2 = dze.a(context, a2.getComponent())) {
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
                    llb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                yq7Var.g = activities;
            }
            k2e k2eVar = rr7Var.W;
            rg6 rg6Var = u;
            if (k2eVar != null) {
                rg6Var.b("actionsProvider != null", new Object[0]);
                int[] b = cqf.b(k2eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = cqf.a(k2eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        xp7 xp7Var = (xp7) obj;
                        String str = xp7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new mq7(xp7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), xp7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                rg6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = rr7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    nq7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = rr7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                nq7 nq7Var = (nq7) obj3;
                if (nq7Var != null) {
                    yq7Var.b.add(nq7Var);
                }
            }
            ?? hr7Var = new hr7();
            hr7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                hr7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                hr7Var.f = mediaSessionCompat$Token;
            }
            yq7Var.i(hr7Var);
            notificationManager.notify("castMediaNotification", 1, yq7Var.b());
        }
    }
}
