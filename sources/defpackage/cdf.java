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
public final class cdf {
    public static final hg6 u = new hg6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final uq7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final hn2 i;
    public final Resources j;
    public a01 k;
    public ufb l;
    public qp7 m;
    public qp7 n;
    public qp7 o;
    public qp7 p;
    public qp7 q;
    public qp7 r;
    public qp7 s;
    public qp7 t;

    public cdf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        hg6 hg6Var = je1.l;
        hze.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        hze.h(je1Var);
        hze.e("Must be called from the main thread.");
        me1 me1Var = je1Var.e;
        hze.h(me1Var);
        ke1 ke1Var = me1Var.f;
        hze.h(ke1Var);
        uq7 uq7Var = ke1Var.d;
        hze.h(uq7Var);
        this.c = uq7Var;
        ke1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ke1Var.a);
        String str = uq7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = uq7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(uq7Var.I);
        this.i = new hn2(context.getApplicationContext(), new bo5(1, dimensionPixelSize, dimensionPixelSize));
        if (bze.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        idf.a(k9f.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final qp7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        uq7 uq7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    qp7 qp7Var = this.r;
                    if (qp7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        hg6 hg6Var = wof.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = uq7Var.E;
                        if (i3 == 0) {
                            i4 = uq7Var.F;
                        } else if (j == 30000) {
                            i4 = uq7Var.G;
                        }
                        int i5 = uq7Var.S;
                        if (i3 == 0) {
                            i5 = uq7Var.T;
                        } else if (j == 30000) {
                            i5 = uq7Var.U;
                        }
                        qp7 b = new pp7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return qp7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    qp7 qp7Var2 = this.o;
                    if (qp7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        qp7 b2 = new pp7(uq7Var.r, pendingIntent, resources.getString(uq7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return qp7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    qp7 qp7Var3 = this.p;
                    if (qp7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        qp7 b3 = new pp7(uq7Var.s, pendingIntent, resources.getString(uq7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return qp7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    qp7 qp7Var4 = this.t;
                    if (qp7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        qp7 b4 = new pp7(uq7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(uq7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return qp7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    qp7 qp7Var5 = this.s;
                    if (qp7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        qp7 b5 = new pp7(uq7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(uq7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return qp7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    a01 a01Var = this.k;
                    int i6 = a01Var.b;
                    if (a01Var.a) {
                        qp7 qp7Var6 = this.n;
                        if (qp7Var6 == null) {
                            if (i6 == 2) {
                                i = uq7Var.f;
                                i2 = uq7Var.K;
                            } else {
                                i = uq7Var.h;
                                i2 = uq7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            qp7 b6 = new pp7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return qp7Var6;
                    }
                    qp7 qp7Var7 = this.m;
                    if (qp7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        qp7 b7 = new pp7(uq7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(uq7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return qp7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    qp7 qp7Var8 = this.q;
                    if (qp7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        hg6 hg6Var2 = wof.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = uq7Var.w;
                        if (i7 == 0) {
                            i8 = uq7Var.x;
                        } else if (j == 30000) {
                            i8 = uq7Var.y;
                        }
                        int i9 = uq7Var.P;
                        if (i7 == 0) {
                            i9 = uq7Var.Q;
                        } else if (j == 30000) {
                            i9 = uq7Var.R;
                        }
                        qp7 b8 = new pp7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return qp7Var8;
                }
                break;
        }
        hg6 hg6Var3 = u;
        Log.e(hg6Var3.a, hg6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        qp7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            ufb ufbVar = this.l;
            if (ufbVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) ufbVar.c;
            }
            Context context = this.a;
            bq7 bq7Var = new bq7(context, "cast_media_notification");
            bq7Var.g(bitmap);
            uq7 uq7Var = this.c;
            bq7Var.F.icon = uq7Var.e;
            bq7Var.e = bq7.c((String) this.k.f);
            int i = 0;
            bq7Var.f = bq7.c(this.j.getString(uq7Var.J, (String) this.k.g));
            bq7Var.f(2, true);
            bq7Var.k = false;
            bq7Var.x = 1;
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
                        for (Intent a2 = sxe.a(context, component); a2 != null; a2 = sxe.a(context, a2.getComponent())) {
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
                    okb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                bq7Var.g = activities;
            }
            e1e e1eVar = uq7Var.W;
            hg6 hg6Var = u;
            if (e1eVar != null) {
                hg6Var.b("actionsProvider != null", new Object[0]);
                int[] b = wof.b(e1eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = wof.a(e1eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        ap7 ap7Var = (ap7) obj;
                        String str = ap7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new pp7(ap7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), ap7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                hg6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = uq7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    qp7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = uq7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                qp7 qp7Var = (qp7) obj3;
                if (qp7Var != null) {
                    bq7Var.b.add(qp7Var);
                }
            }
            ?? kq7Var = new kq7();
            kq7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                kq7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                kq7Var.f = mediaSessionCompat$Token;
            }
            bq7Var.i(kq7Var);
            notificationManager.notify("castMediaNotification", 1, bq7Var.b());
        }
    }
}
