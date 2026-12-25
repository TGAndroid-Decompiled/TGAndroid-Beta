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
public final class hwf {
    public static final pr6 u = new pr6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final b48 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final pq2 i;
    public final Resources j;
    public x11 k;
    public f5b l;
    public x28 m;
    public x28 n;
    public x28 o;
    public x28 p;
    public x28 q;
    public x28 r;
    public x28 s;
    public x28 t;

    public hwf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        pr6 pr6Var = lg1.l;
        rjf.e("Must be called from the main thread.");
        lg1 lg1Var = lg1.n;
        rjf.h(lg1Var);
        rjf.e("Must be called from the main thread.");
        og1 og1Var = lg1Var.e;
        rjf.h(og1Var);
        mg1 mg1Var = og1Var.f;
        rjf.h(mg1Var);
        b48 b48Var = mg1Var.d;
        rjf.h(b48Var);
        this.c = b48Var;
        mg1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), mg1Var.a);
        String str = b48Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = b48Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(b48Var.L);
        this.i = new pq2(context.getApplicationContext(), new ry5(1, dimensionPixelSize, dimensionPixelSize));
        if (njf.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        nwf.a(osf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final x28 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        b48 b48Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    x28 x28Var = this.r;
                    if (x28Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        pr6 pr6Var = a8g.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = b48Var.H;
                        if (i3 == 0) {
                            i4 = b48Var.I;
                        } else if (j == 30000) {
                            i4 = b48Var.J;
                        }
                        int i5 = b48Var.V;
                        if (i3 == 0) {
                            i5 = b48Var.W;
                        } else if (j == 30000) {
                            i5 = b48Var.X;
                        }
                        x28 b = new w28(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return x28Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    x28 x28Var2 = this.o;
                    if (x28Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        x28 b2 = new w28(b48Var.r, pendingIntent, resources.getString(b48Var.Q)).b();
                        this.o = b2;
                        return b2;
                    }
                    return x28Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    x28 x28Var3 = this.p;
                    if (x28Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        x28 b3 = new w28(b48Var.s, pendingIntent, resources.getString(b48Var.R)).b();
                        this.p = b3;
                        return b3;
                    }
                    return x28Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    x28 x28Var4 = this.t;
                    if (x28Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        x28 b4 = new w28(b48Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(b48Var.Y)).b();
                        this.t = b4;
                        return b4;
                    }
                    return x28Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    x28 x28Var5 = this.s;
                    if (x28Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        x28 b5 = new w28(b48Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(b48Var.Y, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return x28Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    x11 x11Var = this.k;
                    int i6 = x11Var.b;
                    if (x11Var.a) {
                        x28 x28Var6 = this.n;
                        if (x28Var6 == null) {
                            if (i6 == 2) {
                                i = b48Var.f;
                                i2 = b48Var.N;
                            } else {
                                i = b48Var.h;
                                i2 = b48Var.O;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            x28 b6 = new w28(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return x28Var6;
                    }
                    x28 x28Var7 = this.m;
                    if (x28Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        x28 b7 = new w28(b48Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(b48Var.P)).b();
                        this.m = b7;
                        return b7;
                    }
                    return x28Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    x28 x28Var8 = this.q;
                    if (x28Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        pr6 pr6Var2 = a8g.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = b48Var.w;
                        if (i7 == 0) {
                            i8 = b48Var.x;
                        } else if (j == 30000) {
                            i8 = b48Var.y;
                        }
                        int i9 = b48Var.S;
                        if (i7 == 0) {
                            i9 = b48Var.T;
                        } else if (j == 30000) {
                            i9 = b48Var.U;
                        }
                        x28 b8 = new w28(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return x28Var8;
                }
                break;
        }
        pr6 pr6Var3 = u;
        Log.e(pr6Var3.a, pr6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        x28 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            f5b f5bVar = this.l;
            if (f5bVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) f5bVar.c;
            }
            Context context = this.a;
            i38 i38Var = new i38(context, "cast_media_notification");
            i38Var.g(bitmap);
            b48 b48Var = this.c;
            i38Var.F.icon = b48Var.e;
            i38Var.e = i38.c((String) this.k.f);
            int i = 0;
            i38Var.f = i38.c(this.j.getString(b48Var.M, (String) this.k.g));
            i38Var.f(2, true);
            i38Var.k = false;
            i38Var.x = 1;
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
                        for (Intent a2 = rhf.a(context, component); a2 != null; a2 = rhf.a(context, a2.getComponent())) {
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
                    qac.g("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                i38Var.g = activities;
            }
            mke mkeVar = b48Var.Z;
            pr6 pr6Var = u;
            if (mkeVar != null) {
                pr6Var.b("actionsProvider != null", new Object[0]);
                int[] b = a8g.b(mkeVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = a8g.a(mkeVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        h28 h28Var = (h28) obj;
                        String str = h28Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new w28(h28Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), h28Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                pr6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = b48Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    x28 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = b48Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                x28 x28Var = (x28) obj3;
                if (x28Var != null) {
                    i38Var.b.add(x28Var);
                }
            }
            ?? r38Var = new r38();
            r38Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                r38Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                r38Var.f = mediaSessionCompat$Token;
            }
            i38Var.i(r38Var);
            notificationManager.notify("castMediaNotification", 1, i38Var.b());
        }
    }
}
