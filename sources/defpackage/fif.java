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
public final class fif {
    public static final zi6 u = new zi6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final ev7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final vn2 i;
    public final Resources j;
    public e01 k;
    public cxa l;
    public au7 m;
    public au7 n;
    public au7 o;
    public au7 p;
    public au7 q;
    public au7 r;
    public au7 s;
    public au7 t;

    public fif(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        zi6 zi6Var = oe1.l;
        r4f.e("Must be called from the main thread.");
        oe1 oe1Var = oe1.n;
        r4f.h(oe1Var);
        r4f.e("Must be called from the main thread.");
        re1 re1Var = oe1Var.e;
        r4f.h(re1Var);
        pe1 pe1Var = re1Var.f;
        r4f.h(pe1Var);
        ev7 ev7Var = pe1Var.d;
        r4f.h(ev7Var);
        this.c = ev7Var;
        pe1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), pe1Var.a);
        String str = ev7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = ev7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(ev7Var.I);
        this.i = new vn2(context.getApplicationContext(), new qq5(1, dimensionPixelSize, dimensionPixelSize));
        if (m4f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        lif.a(nef.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final au7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        ev7 ev7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    au7 au7Var = this.r;
                    if (au7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        zi6 zi6Var = ztf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = ev7Var.E;
                        if (i3 == 0) {
                            i4 = ev7Var.F;
                        } else if (j == 30000) {
                            i4 = ev7Var.G;
                        }
                        int i5 = ev7Var.S;
                        if (i3 == 0) {
                            i5 = ev7Var.T;
                        } else if (j == 30000) {
                            i5 = ev7Var.U;
                        }
                        au7 b = new zt7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return au7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    au7 au7Var2 = this.o;
                    if (au7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        au7 b2 = new zt7(ev7Var.r, pendingIntent, resources.getString(ev7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return au7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    au7 au7Var3 = this.p;
                    if (au7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        au7 b3 = new zt7(ev7Var.s, pendingIntent, resources.getString(ev7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return au7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    au7 au7Var4 = this.t;
                    if (au7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        au7 b4 = new zt7(ev7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(ev7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return au7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    au7 au7Var5 = this.s;
                    if (au7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        au7 b5 = new zt7(ev7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(ev7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return au7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    e01 e01Var = this.k;
                    int i6 = e01Var.b;
                    if (e01Var.a) {
                        au7 au7Var6 = this.n;
                        if (au7Var6 == null) {
                            if (i6 == 2) {
                                i = ev7Var.f;
                                i2 = ev7Var.K;
                            } else {
                                i = ev7Var.h;
                                i2 = ev7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            au7 b6 = new zt7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return au7Var6;
                    }
                    au7 au7Var7 = this.m;
                    if (au7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        au7 b7 = new zt7(ev7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(ev7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return au7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    au7 au7Var8 = this.q;
                    if (au7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        zi6 zi6Var2 = ztf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = ev7Var.w;
                        if (i7 == 0) {
                            i8 = ev7Var.x;
                        } else if (j == 30000) {
                            i8 = ev7Var.y;
                        }
                        int i9 = ev7Var.P;
                        if (i7 == 0) {
                            i9 = ev7Var.Q;
                        } else if (j == 30000) {
                            i9 = ev7Var.R;
                        }
                        au7 b8 = new zt7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return au7Var8;
                }
                break;
        }
        zi6 zi6Var3 = u;
        Log.e(zi6Var3.a, zi6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        au7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            cxa cxaVar = this.l;
            if (cxaVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) cxaVar.b;
            }
            Context context = this.a;
            lu7 lu7Var = new lu7(context, "cast_media_notification");
            lu7Var.g(bitmap);
            ev7 ev7Var = this.c;
            lu7Var.F.icon = ev7Var.e;
            lu7Var.e = lu7.c((String) this.k.f);
            int i = 0;
            lu7Var.f = lu7.c(this.j.getString(ev7Var.J, (String) this.k.g));
            lu7Var.f(2, true);
            lu7Var.k = false;
            lu7Var.x = 1;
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
                        for (Intent a2 = z2f.a(context, component); a2 != null; a2 = z2f.a(context, a2.getComponent())) {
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
                    fpb.c("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                lu7Var.g = activities;
            }
            h6e h6eVar = ev7Var.W;
            zi6 zi6Var = u;
            if (h6eVar != null) {
                zi6Var.b("actionsProvider != null", new Object[0]);
                int[] b = ztf.b(h6eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = ztf.a(h6eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        kt7 kt7Var = (kt7) obj;
                        String str = kt7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new zt7(kt7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), kt7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                zi6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = ev7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    au7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = ev7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                au7 au7Var = (au7) obj3;
                if (au7Var != null) {
                    lu7Var.b.add(au7Var);
                }
            }
            ?? uu7Var = new uu7();
            uu7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                uu7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                uu7Var.f = mediaSessionCompat$Token;
            }
            lu7Var.i(uu7Var);
            notificationManager.notify("castMediaNotification", 1, lu7Var.b());
        }
    }
}
