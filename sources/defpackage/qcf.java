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
public final class qcf {
    public static final mf6 u = new mf6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final kq7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final jm2 i;
    public final Resources j;
    public bz0 k;
    public z9b l;
    public gp7 m;
    public gp7 n;
    public gp7 o;
    public gp7 p;
    public gp7 q;
    public gp7 r;
    public gp7 s;
    public gp7 t;

    public qcf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        mf6 mf6Var = kd1.l;
        vye.e("Must be called from the main thread.");
        kd1 kd1Var = kd1.n;
        vye.h(kd1Var);
        vye.e("Must be called from the main thread.");
        nd1 nd1Var = kd1Var.e;
        vye.h(nd1Var);
        ld1 ld1Var = nd1Var.f;
        vye.h(ld1Var);
        kq7 kq7Var = ld1Var.d;
        vye.h(kq7Var);
        this.c = kq7Var;
        ld1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ld1Var.a);
        String str = kq7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = kq7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(kq7Var.I);
        this.i = new jm2(context.getApplicationContext(), new gn5(1, dimensionPixelSize, dimensionPixelSize));
        if (pye.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        wcf.a(y8f.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final gp7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        kq7 kq7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    gp7 gp7Var = this.r;
                    if (gp7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        mf6 mf6Var = kof.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = kq7Var.E;
                        if (i3 == 0) {
                            i4 = kq7Var.F;
                        } else if (j == 30000) {
                            i4 = kq7Var.G;
                        }
                        int i5 = kq7Var.S;
                        if (i3 == 0) {
                            i5 = kq7Var.T;
                        } else if (j == 30000) {
                            i5 = kq7Var.U;
                        }
                        gp7 b = new fp7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return gp7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    gp7 gp7Var2 = this.o;
                    if (gp7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        gp7 b2 = new fp7(kq7Var.r, pendingIntent, resources.getString(kq7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return gp7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    gp7 gp7Var3 = this.p;
                    if (gp7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        gp7 b3 = new fp7(kq7Var.s, pendingIntent, resources.getString(kq7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return gp7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    gp7 gp7Var4 = this.t;
                    if (gp7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        gp7 b4 = new fp7(kq7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(kq7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return gp7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    gp7 gp7Var5 = this.s;
                    if (gp7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        gp7 b5 = new fp7(kq7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(kq7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return gp7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    bz0 bz0Var = this.k;
                    int i6 = bz0Var.b;
                    if (bz0Var.a) {
                        gp7 gp7Var6 = this.n;
                        if (gp7Var6 == null) {
                            if (i6 == 2) {
                                i = kq7Var.f;
                                i2 = kq7Var.K;
                            } else {
                                i = kq7Var.h;
                                i2 = kq7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            gp7 b6 = new fp7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return gp7Var6;
                    }
                    gp7 gp7Var7 = this.m;
                    if (gp7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        gp7 b7 = new fp7(kq7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(kq7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return gp7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    gp7 gp7Var8 = this.q;
                    if (gp7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        mf6 mf6Var2 = kof.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = kq7Var.w;
                        if (i7 == 0) {
                            i8 = kq7Var.x;
                        } else if (j == 30000) {
                            i8 = kq7Var.y;
                        }
                        int i9 = kq7Var.P;
                        if (i7 == 0) {
                            i9 = kq7Var.Q;
                        } else if (j == 30000) {
                            i9 = kq7Var.R;
                        }
                        gp7 b8 = new fp7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return gp7Var8;
                }
                break;
        }
        mf6 mf6Var3 = u;
        Log.e(mf6Var3.a, mf6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        gp7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            z9b z9bVar = this.l;
            if (z9bVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) z9bVar.c;
            }
            Context context = this.a;
            rp7 rp7Var = new rp7(context, "cast_media_notification");
            rp7Var.g(bitmap);
            kq7 kq7Var = this.c;
            rp7Var.F.icon = kq7Var.e;
            rp7Var.e = rp7.c((String) this.k.f);
            int i = 0;
            rp7Var.f = rp7.c(this.j.getString(kq7Var.J, (String) this.k.g));
            rp7Var.f(2, true);
            rp7Var.k = false;
            rp7Var.x = 1;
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
                        for (Intent a2 = fxe.a(context, component); a2 != null; a2 = fxe.a(context, a2.getComponent())) {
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
                    wtb.i("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                rp7Var.g = activities;
            }
            r0e r0eVar = kq7Var.W;
            mf6 mf6Var = u;
            if (r0eVar != null) {
                mf6Var.b("actionsProvider != null", new Object[0]);
                int[] b = kof.b(r0eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = kof.a(r0eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        qo7 qo7Var = (qo7) obj;
                        String str = qo7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new fp7(qo7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), qo7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                mf6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = kq7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    gp7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = kq7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                gp7 gp7Var = (gp7) obj3;
                if (gp7Var != null) {
                    rp7Var.b.add(gp7Var);
                }
            }
            ?? aq7Var = new aq7();
            aq7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                aq7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                aq7Var.f = mediaSessionCompat$Token;
            }
            rp7Var.i(aq7Var);
            notificationManager.notify("castMediaNotification", 1, rp7Var.b());
        }
    }
}
