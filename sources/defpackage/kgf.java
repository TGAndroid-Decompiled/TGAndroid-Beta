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
public final class kgf {
    public static final ki6 u = new ki6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final kt7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final sn2 i;
    public final Resources j;
    public zz0 k;
    public jpb l;
    public gs7 m;
    public gs7 n;
    public gs7 o;
    public gs7 p;
    public gs7 q;
    public gs7 r;
    public gs7 s;
    public gs7 t;

    public kgf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        ki6 ki6Var = je1.l;
        u2f.e("Must be called from the main thread.");
        je1 je1Var = je1.n;
        u2f.h(je1Var);
        u2f.e("Must be called from the main thread.");
        me1 me1Var = je1Var.e;
        u2f.h(me1Var);
        ke1 ke1Var = me1Var.f;
        u2f.h(ke1Var);
        kt7 kt7Var = ke1Var.d;
        u2f.h(kt7Var);
        this.c = kt7Var;
        ke1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), ke1Var.a);
        String str = kt7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = kt7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(kt7Var.I);
        this.i = new sn2(context.getApplicationContext(), new cq5(1, dimensionPixelSize, dimensionPixelSize));
        if (n2f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        qgf.a(scf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final gs7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        kt7 kt7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    gs7 gs7Var = this.r;
                    if (gs7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        ki6 ki6Var = esf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = kt7Var.E;
                        if (i3 == 0) {
                            i4 = kt7Var.F;
                        } else if (j == 30000) {
                            i4 = kt7Var.G;
                        }
                        int i5 = kt7Var.S;
                        if (i3 == 0) {
                            i5 = kt7Var.T;
                        } else if (j == 30000) {
                            i5 = kt7Var.U;
                        }
                        gs7 b = new fs7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return gs7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    gs7 gs7Var2 = this.o;
                    if (gs7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        gs7 b2 = new fs7(kt7Var.r, pendingIntent, resources.getString(kt7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return gs7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    gs7 gs7Var3 = this.p;
                    if (gs7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        gs7 b3 = new fs7(kt7Var.s, pendingIntent, resources.getString(kt7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return gs7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    gs7 gs7Var4 = this.t;
                    if (gs7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        gs7 b4 = new fs7(kt7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(kt7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return gs7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    gs7 gs7Var5 = this.s;
                    if (gs7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        gs7 b5 = new fs7(kt7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(kt7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return gs7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    zz0 zz0Var = this.k;
                    int i6 = zz0Var.b;
                    if (zz0Var.a) {
                        gs7 gs7Var6 = this.n;
                        if (gs7Var6 == null) {
                            if (i6 == 2) {
                                i = kt7Var.f;
                                i2 = kt7Var.K;
                            } else {
                                i = kt7Var.h;
                                i2 = kt7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            gs7 b6 = new fs7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return gs7Var6;
                    }
                    gs7 gs7Var7 = this.m;
                    if (gs7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        gs7 b7 = new fs7(kt7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(kt7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return gs7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    gs7 gs7Var8 = this.q;
                    if (gs7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        ki6 ki6Var2 = esf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = kt7Var.w;
                        if (i7 == 0) {
                            i8 = kt7Var.x;
                        } else if (j == 30000) {
                            i8 = kt7Var.y;
                        }
                        int i9 = kt7Var.P;
                        if (i7 == 0) {
                            i9 = kt7Var.Q;
                        } else if (j == 30000) {
                            i9 = kt7Var.R;
                        }
                        gs7 b8 = new fs7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return gs7Var8;
                }
                break;
        }
        ki6 ki6Var3 = u;
        Log.e(ki6Var3.a, ki6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        gs7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            jpb jpbVar = this.l;
            if (jpbVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) jpbVar.c;
            }
            Context context = this.a;
            rs7 rs7Var = new rs7(context, "cast_media_notification");
            rs7Var.g(bitmap);
            kt7 kt7Var = this.c;
            rs7Var.F.icon = kt7Var.e;
            rs7Var.e = rs7.c((String) this.k.f);
            int i = 0;
            rs7Var.f = rs7.c(this.j.getString(kt7Var.J, (String) this.k.g));
            rs7Var.f(2, true);
            rs7Var.k = false;
            rs7Var.x = 1;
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
                        for (Intent a2 = e1f.a(context, component); a2 != null; a2 = e1f.a(context, a2.getComponent())) {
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
                    knb.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                rs7Var.g = activities;
            }
            m4e m4eVar = kt7Var.W;
            ki6 ki6Var = u;
            if (m4eVar != null) {
                ki6Var.b("actionsProvider != null", new Object[0]);
                int[] b = esf.b(m4eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = esf.a(m4eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        qr7 qr7Var = (qr7) obj;
                        String str = qr7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new fs7(qr7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), qr7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                ki6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = kt7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    gs7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = kt7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                gs7 gs7Var = (gs7) obj3;
                if (gs7Var != null) {
                    rs7Var.b.add(gs7Var);
                }
            }
            ?? at7Var = new at7();
            at7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                at7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                at7Var.f = mediaSessionCompat$Token;
            }
            rs7Var.i(at7Var);
            notificationManager.notify("castMediaNotification", 1, rs7Var.b());
        }
    }
}
