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
public final class skf {
    public static final bl6 u = new bl6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final xw7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final mo2 i;
    public final Resources j;
    public j01 k;
    public eza l;
    public tv7 m;
    public tv7 n;
    public tv7 o;
    public tv7 p;
    public tv7 q;
    public tv7 r;
    public tv7 s;
    public tv7 t;

    public skf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        bl6 bl6Var = we1.l;
        j7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        j7f.h(we1Var);
        j7f.e("Must be called from the main thread.");
        ze1 ze1Var = we1Var.e;
        j7f.h(ze1Var);
        xe1 xe1Var = ze1Var.f;
        j7f.h(xe1Var);
        xw7 xw7Var = xe1Var.d;
        j7f.h(xw7Var);
        this.c = xw7Var;
        xe1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xe1Var.a);
        String str = xw7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = xw7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(xw7Var.I);
        this.i = new mo2(context.getApplicationContext(), new qs5(1, dimensionPixelSize, dimensionPixelSize));
        if (e7f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        ykf.a(ahf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final tv7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        xw7 xw7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    tv7 tv7Var = this.r;
                    if (tv7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        bl6 bl6Var = nwf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = xw7Var.E;
                        if (i3 == 0) {
                            i4 = xw7Var.F;
                        } else if (j == 30000) {
                            i4 = xw7Var.G;
                        }
                        int i5 = xw7Var.S;
                        if (i3 == 0) {
                            i5 = xw7Var.T;
                        } else if (j == 30000) {
                            i5 = xw7Var.U;
                        }
                        tv7 b = new sv7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return tv7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    tv7 tv7Var2 = this.o;
                    if (tv7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        tv7 b2 = new sv7(xw7Var.r, pendingIntent, resources.getString(xw7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return tv7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    tv7 tv7Var3 = this.p;
                    if (tv7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        tv7 b3 = new sv7(xw7Var.s, pendingIntent, resources.getString(xw7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return tv7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    tv7 tv7Var4 = this.t;
                    if (tv7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        tv7 b4 = new sv7(xw7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(xw7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return tv7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    tv7 tv7Var5 = this.s;
                    if (tv7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        tv7 b5 = new sv7(xw7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(xw7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return tv7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    j01 j01Var = this.k;
                    int i6 = j01Var.b;
                    if (j01Var.a) {
                        tv7 tv7Var6 = this.n;
                        if (tv7Var6 == null) {
                            if (i6 == 2) {
                                i = xw7Var.f;
                                i2 = xw7Var.K;
                            } else {
                                i = xw7Var.h;
                                i2 = xw7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            tv7 b6 = new sv7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return tv7Var6;
                    }
                    tv7 tv7Var7 = this.m;
                    if (tv7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        tv7 b7 = new sv7(xw7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(xw7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return tv7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    tv7 tv7Var8 = this.q;
                    if (tv7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        bl6 bl6Var2 = nwf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = xw7Var.w;
                        if (i7 == 0) {
                            i8 = xw7Var.x;
                        } else if (j == 30000) {
                            i8 = xw7Var.y;
                        }
                        int i9 = xw7Var.P;
                        if (i7 == 0) {
                            i9 = xw7Var.Q;
                        } else if (j == 30000) {
                            i9 = xw7Var.R;
                        }
                        tv7 b8 = new sv7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return tv7Var8;
                }
                break;
        }
        bl6 bl6Var3 = u;
        Log.e(bl6Var3.a, bl6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        tv7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            eza ezaVar = this.l;
            if (ezaVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) ezaVar.b;
            }
            Context context = this.a;
            ew7 ew7Var = new ew7(context, "cast_media_notification");
            ew7Var.g(bitmap);
            xw7 xw7Var = this.c;
            ew7Var.F.icon = xw7Var.e;
            ew7Var.e = ew7.c((String) this.k.f);
            int i = 0;
            ew7Var.f = ew7.c(this.j.getString(xw7Var.J, (String) this.k.g));
            ew7Var.f(2, true);
            ew7Var.k = false;
            ew7Var.x = 1;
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
                        for (Intent a2 = r5f.a(context, component); a2 != null; a2 = r5f.a(context, a2.getComponent())) {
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
                    prb.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                ew7Var.g = activities;
            }
            v8e v8eVar = xw7Var.W;
            bl6 bl6Var = u;
            if (v8eVar != null) {
                bl6Var.b("actionsProvider != null", new Object[0]);
                int[] b = nwf.b(v8eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = nwf.a(v8eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        dv7 dv7Var = (dv7) obj;
                        String str = dv7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new sv7(dv7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), dv7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                bl6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = xw7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    tv7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = xw7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                tv7 tv7Var = (tv7) obj3;
                if (tv7Var != null) {
                    ew7Var.b.add(tv7Var);
                }
            }
            ?? nw7Var = new nw7();
            nw7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                nw7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                nw7Var.f = mediaSessionCompat$Token;
            }
            ew7Var.i(nw7Var);
            notificationManager.notify("castMediaNotification", 1, ew7Var.b());
        }
    }
}
