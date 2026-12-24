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
public final class qxf {
    public static final sr6 u = new sr6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final p48 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final rq2 i;
    public final Resources j;
    public z11 k;
    public e6b l;
    public l38 m;
    public l38 n;
    public l38 o;
    public l38 p;
    public l38 q;
    public l38 r;
    public l38 s;
    public l38 t;

    public qxf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        sr6 sr6Var = ng1.l;
        zkf.e("Must be called from the main thread.");
        ng1 ng1Var = ng1.n;
        zkf.h(ng1Var);
        zkf.e("Must be called from the main thread.");
        qg1 qg1Var = ng1Var.e;
        zkf.h(qg1Var);
        og1 og1Var = qg1Var.f;
        zkf.h(og1Var);
        p48 p48Var = og1Var.d;
        zkf.h(p48Var);
        this.c = p48Var;
        og1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), og1Var.a);
        String str = p48Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = p48Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(p48Var.L);
        this.i = new rq2(context.getApplicationContext(), new vy5(1, dimensionPixelSize, dimensionPixelSize));
        if (vkf.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        wxf.a(xtf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final l38 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        p48 p48Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    l38 l38Var = this.r;
                    if (l38Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        sr6 sr6Var = j9g.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = p48Var.H;
                        if (i3 == 0) {
                            i4 = p48Var.I;
                        } else if (j == 30000) {
                            i4 = p48Var.J;
                        }
                        int i5 = p48Var.V;
                        if (i3 == 0) {
                            i5 = p48Var.W;
                        } else if (j == 30000) {
                            i5 = p48Var.X;
                        }
                        l38 b = new k38(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return l38Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    l38 l38Var2 = this.o;
                    if (l38Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        l38 b2 = new k38(p48Var.r, pendingIntent, resources.getString(p48Var.Q)).b();
                        this.o = b2;
                        return b2;
                    }
                    return l38Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    l38 l38Var3 = this.p;
                    if (l38Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        l38 b3 = new k38(p48Var.s, pendingIntent, resources.getString(p48Var.R)).b();
                        this.p = b3;
                        return b3;
                    }
                    return l38Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    l38 l38Var4 = this.t;
                    if (l38Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        l38 b4 = new k38(p48Var.K, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(p48Var.Y)).b();
                        this.t = b4;
                        return b4;
                    }
                    return l38Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    l38 l38Var5 = this.s;
                    if (l38Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        l38 b5 = new k38(p48Var.K, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(p48Var.Y, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return l38Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    z11 z11Var = this.k;
                    int i6 = z11Var.b;
                    if (z11Var.a) {
                        l38 l38Var6 = this.n;
                        if (l38Var6 == null) {
                            if (i6 == 2) {
                                i = p48Var.f;
                                i2 = p48Var.N;
                            } else {
                                i = p48Var.h;
                                i2 = p48Var.O;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            l38 b6 = new k38(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return l38Var6;
                    }
                    l38 l38Var7 = this.m;
                    if (l38Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        l38 b7 = new k38(p48Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(p48Var.P)).b();
                        this.m = b7;
                        return b7;
                    }
                    return l38Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    l38 l38Var8 = this.q;
                    if (l38Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        sr6 sr6Var2 = j9g.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = p48Var.w;
                        if (i7 == 0) {
                            i8 = p48Var.x;
                        } else if (j == 30000) {
                            i8 = p48Var.y;
                        }
                        int i9 = p48Var.S;
                        if (i7 == 0) {
                            i9 = p48Var.T;
                        } else if (j == 30000) {
                            i9 = p48Var.U;
                        }
                        l38 b8 = new k38(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return l38Var8;
                }
                break;
        }
        sr6 sr6Var3 = u;
        Log.e(sr6Var3.a, sr6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        l38 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            e6b e6bVar = this.l;
            if (e6bVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) e6bVar.c;
            }
            Context context = this.a;
            w38 w38Var = new w38(context, "cast_media_notification");
            w38Var.g(bitmap);
            p48 p48Var = this.c;
            w38Var.F.icon = p48Var.e;
            w38Var.e = w38.c((String) this.k.f);
            int i = 0;
            w38Var.f = w38.c(this.j.getString(p48Var.M, (String) this.k.g));
            w38Var.f(2, true);
            w38Var.k = false;
            w38Var.x = 1;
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
                        for (Intent a2 = zif.a(context, component); a2 != null; a2 = zif.a(context, a2.getComponent())) {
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
                    w5c.h("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                w38Var.g = activities;
            }
            vle vleVar = p48Var.Z;
            sr6 sr6Var = u;
            if (vleVar != null) {
                sr6Var.b("actionsProvider != null", new Object[0]);
                int[] b = j9g.b(vleVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = j9g.a(vleVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        u28 u28Var = (u28) obj;
                        String str = u28Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new k38(u28Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), u28Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                sr6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = p48Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    l38 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = p48Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                l38 l38Var = (l38) obj3;
                if (l38Var != null) {
                    w38Var.b.add(l38Var);
                }
            }
            ?? f48Var = new f48();
            f48Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                f48Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                f48Var.f = mediaSessionCompat$Token;
            }
            w38Var.i(f48Var);
            notificationManager.notify("castMediaNotification", 1, w38Var.b());
        }
    }
}
