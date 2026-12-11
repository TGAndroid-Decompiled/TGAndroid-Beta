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
public final class qif {
    public static final dk6 u = new dk6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final xv7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final ao2 i;
    public final Resources j;
    public j01 k;
    public sxa l;
    public tu7 m;
    public tu7 n;
    public tu7 o;
    public tu7 p;
    public tu7 q;
    public tu7 r;
    public tu7 s;
    public tu7 t;

    public qif(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        dk6 dk6Var = se1.l;
        f5f.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        f5f.h(se1Var);
        f5f.e("Must be called from the main thread.");
        ve1 ve1Var = se1Var.e;
        f5f.h(ve1Var);
        te1 te1Var = ve1Var.f;
        f5f.h(te1Var);
        xv7 xv7Var = te1Var.d;
        f5f.h(xv7Var);
        this.c = xv7Var;
        te1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), te1Var.a);
        String str = xv7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = xv7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(xv7Var.I);
        this.i = new ao2(context.getApplicationContext(), new tr5(1, dimensionPixelSize, dimensionPixelSize));
        if (a5f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        wif.a(yef.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final tu7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        xv7 xv7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    tu7 tu7Var = this.r;
                    if (tu7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        dk6 dk6Var = kuf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = xv7Var.E;
                        if (i3 == 0) {
                            i4 = xv7Var.F;
                        } else if (j == 30000) {
                            i4 = xv7Var.G;
                        }
                        int i5 = xv7Var.S;
                        if (i3 == 0) {
                            i5 = xv7Var.T;
                        } else if (j == 30000) {
                            i5 = xv7Var.U;
                        }
                        tu7 b = new su7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return tu7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    tu7 tu7Var2 = this.o;
                    if (tu7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        tu7 b2 = new su7(xv7Var.r, pendingIntent, resources.getString(xv7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return tu7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    tu7 tu7Var3 = this.p;
                    if (tu7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        tu7 b3 = new su7(xv7Var.s, pendingIntent, resources.getString(xv7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return tu7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    tu7 tu7Var4 = this.t;
                    if (tu7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        tu7 b4 = new su7(xv7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(xv7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return tu7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    tu7 tu7Var5 = this.s;
                    if (tu7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        tu7 b5 = new su7(xv7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(xv7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return tu7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    j01 j01Var = this.k;
                    int i6 = j01Var.b;
                    if (j01Var.a) {
                        tu7 tu7Var6 = this.n;
                        if (tu7Var6 == null) {
                            if (i6 == 2) {
                                i = xv7Var.f;
                                i2 = xv7Var.K;
                            } else {
                                i = xv7Var.h;
                                i2 = xv7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            tu7 b6 = new su7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return tu7Var6;
                    }
                    tu7 tu7Var7 = this.m;
                    if (tu7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        tu7 b7 = new su7(xv7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(xv7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return tu7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    tu7 tu7Var8 = this.q;
                    if (tu7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        dk6 dk6Var2 = kuf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = xv7Var.w;
                        if (i7 == 0) {
                            i8 = xv7Var.x;
                        } else if (j == 30000) {
                            i8 = xv7Var.y;
                        }
                        int i9 = xv7Var.P;
                        if (i7 == 0) {
                            i9 = xv7Var.Q;
                        } else if (j == 30000) {
                            i9 = xv7Var.R;
                        }
                        tu7 b8 = new su7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return tu7Var8;
                }
                break;
        }
        dk6 dk6Var3 = u;
        Log.e(dk6Var3.a, dk6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        tu7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            sxa sxaVar = this.l;
            if (sxaVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) sxaVar.b;
            }
            Context context = this.a;
            ev7 ev7Var = new ev7(context, "cast_media_notification");
            ev7Var.g(bitmap);
            xv7 xv7Var = this.c;
            ev7Var.F.icon = xv7Var.e;
            ev7Var.e = ev7.c((String) this.k.f);
            int i = 0;
            ev7Var.f = ev7.c(this.j.getString(xv7Var.J, (String) this.k.g));
            ev7Var.f(2, true);
            ev7Var.k = false;
            ev7Var.x = 1;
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
                        for (Intent a2 = n3f.a(context, component); a2 != null; a2 = n3f.a(context, a2.getComponent())) {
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
                    xpb.d("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                ev7Var.g = activities;
            }
            t6e t6eVar = xv7Var.W;
            dk6 dk6Var = u;
            if (t6eVar != null) {
                dk6Var.b("actionsProvider != null", new Object[0]);
                int[] b = kuf.b(t6eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = kuf.a(t6eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        du7 du7Var = (du7) obj;
                        String str = du7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new su7(du7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), du7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                dk6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = xv7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    tu7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = xv7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                tu7 tu7Var = (tu7) obj3;
                if (tu7Var != null) {
                    ev7Var.b.add(tu7Var);
                }
            }
            ?? nv7Var = new nv7();
            nv7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                nv7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                nv7Var.f = mediaSessionCompat$Token;
            }
            ev7Var.i(nv7Var);
            notificationManager.notify("castMediaNotification", 1, ev7Var.b());
        }
    }
}
