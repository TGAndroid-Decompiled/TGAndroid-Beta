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
public final class ukf {
    public static final cl6 u = new cl6("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final yw7 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final mo2 i;
    public final Resources j;
    public j01 k;
    public fza l;
    public uv7 m;
    public uv7 n;
    public uv7 o;
    public uv7 p;
    public uv7 q;
    public uv7 r;
    public uv7 s;
    public uv7 t;

    public ukf(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        cl6 cl6Var = we1.l;
        l7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        l7f.h(we1Var);
        l7f.e("Must be called from the main thread.");
        ze1 ze1Var = we1Var.e;
        l7f.h(ze1Var);
        xe1 xe1Var = ze1Var.f;
        l7f.h(xe1Var);
        yw7 yw7Var = xe1Var.d;
        l7f.h(yw7Var);
        this.c = yw7Var;
        xe1Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), xe1Var.a);
        String str = yw7Var.d;
        if (!TextUtils.isEmpty(str)) {
            this.e = new ComponentName(context.getApplicationContext(), str);
        } else {
            this.e = null;
        }
        this.h = yw7Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(yw7Var.I);
        this.i = new mo2(context.getApplicationContext(), new rs5(1, dimensionPixelSize, dimensionPixelSize));
        if (g7f.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689633), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        alf.a(chf.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final uv7 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        yw7 yw7Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                    uv7 uv7Var = this.r;
                    if (uv7Var == null) {
                        Intent intent = new Intent("com.google.android.gms.cast.framework.action.REWIND");
                        intent.setComponent(componentName);
                        intent.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                        cl6 cl6Var = pwf.a;
                        int i3 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i4 = yw7Var.E;
                        if (i3 == 0) {
                            i4 = yw7Var.F;
                        } else if (j == 30000) {
                            i4 = yw7Var.G;
                        }
                        int i5 = yw7Var.S;
                        if (i3 == 0) {
                            i5 = yw7Var.T;
                        } else if (j == 30000) {
                            i5 = yw7Var.U;
                        }
                        uv7 b = new tv7(i4, broadcast, resources.getString(i5)).b();
                        this.r = b;
                        return b;
                    }
                    return uv7Var;
                }
                break;
            case -945151566:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT")) {
                    boolean z = this.k.c;
                    uv7 uv7Var2 = this.o;
                    if (uv7Var2 == null) {
                        if (z) {
                            Intent intent2 = new Intent("com.google.android.gms.cast.framework.action.SKIP_NEXT");
                            intent2.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 67108864);
                        }
                        uv7 b2 = new tv7(yw7Var.r, pendingIntent, resources.getString(yw7Var.N)).b();
                        this.o = b2;
                        return b2;
                    }
                    return uv7Var2;
                }
                break;
            case -945080078:
                if (str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV")) {
                    boolean z2 = this.k.d;
                    uv7 uv7Var3 = this.p;
                    if (uv7Var3 == null) {
                        if (z2) {
                            Intent intent3 = new Intent("com.google.android.gms.cast.framework.action.SKIP_PREV");
                            intent3.setComponent(componentName);
                            pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                        }
                        uv7 b3 = new tv7(yw7Var.s, pendingIntent, resources.getString(yw7Var.O)).b();
                        this.p = b3;
                        return b3;
                    }
                    return uv7Var3;
                }
                break;
            case -668151673:
                if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                    uv7 uv7Var4 = this.t;
                    if (uv7Var4 == null) {
                        Intent intent4 = new Intent("com.google.android.gms.cast.framework.action.STOP_CASTING");
                        intent4.setComponent(componentName);
                        uv7 b4 = new tv7(yw7Var.H, PendingIntent.getBroadcast(context, 0, intent4, 67108864), resources.getString(yw7Var.V)).b();
                        this.t = b4;
                        return b4;
                    }
                    return uv7Var4;
                }
                break;
            case -124479363:
                if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                    uv7 uv7Var5 = this.s;
                    if (uv7Var5 == null) {
                        Intent intent5 = new Intent("com.google.android.gms.cast.framework.action.DISCONNECT");
                        intent5.setComponent(componentName);
                        uv7 b5 = new tv7(yw7Var.H, PendingIntent.getBroadcast(context, 0, intent5, 67108864), resources.getString(yw7Var.V, "")).b();
                        this.s = b5;
                        return b5;
                    }
                    return uv7Var5;
                }
                break;
            case 235550565:
                if (str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK")) {
                    j01 j01Var = this.k;
                    int i6 = j01Var.b;
                    if (j01Var.a) {
                        uv7 uv7Var6 = this.n;
                        if (uv7Var6 == null) {
                            if (i6 == 2) {
                                i = yw7Var.f;
                                i2 = yw7Var.K;
                            } else {
                                i = yw7Var.h;
                                i2 = yw7Var.L;
                            }
                            Intent intent6 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                            intent6.setComponent(componentName);
                            uv7 b6 = new tv7(i, PendingIntent.getBroadcast(context, 0, intent6, 67108864), resources.getString(i2)).b();
                            this.n = b6;
                            return b6;
                        }
                        return uv7Var6;
                    }
                    uv7 uv7Var7 = this.m;
                    if (uv7Var7 == null) {
                        Intent intent7 = new Intent("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK");
                        intent7.setComponent(componentName);
                        uv7 b7 = new tv7(yw7Var.n, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(yw7Var.M)).b();
                        this.m = b7;
                        return b7;
                    }
                    return uv7Var7;
                }
                break;
            case 1362116196:
                if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                    uv7 uv7Var8 = this.q;
                    if (uv7Var8 == null) {
                        Intent intent8 = new Intent("com.google.android.gms.cast.framework.action.FORWARD");
                        intent8.setComponent(componentName);
                        intent8.putExtra("googlecast-extra_skip_step_ms", j);
                        PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                        cl6 cl6Var2 = pwf.a;
                        int i7 = (j > 10000L ? 1 : (j == 10000L ? 0 : -1));
                        int i8 = yw7Var.w;
                        if (i7 == 0) {
                            i8 = yw7Var.x;
                        } else if (j == 30000) {
                            i8 = yw7Var.y;
                        }
                        int i9 = yw7Var.P;
                        if (i7 == 0) {
                            i9 = yw7Var.Q;
                        } else if (j == 30000) {
                            i9 = yw7Var.R;
                        }
                        uv7 b8 = new tv7(i8, broadcast2, resources.getString(i9)).b();
                        this.q = b8;
                        return b8;
                    }
                    return uv7Var8;
                }
                break;
        }
        cl6 cl6Var3 = u;
        Log.e(cl6Var3.a, cl6Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArr;
        uv7 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager != null && this.k != null) {
            fza fzaVar = this.l;
            if (fzaVar == null) {
                bitmap = null;
            } else {
                bitmap = (Bitmap) fzaVar.b;
            }
            Context context = this.a;
            fw7 fw7Var = new fw7(context, "cast_media_notification");
            fw7Var.g(bitmap);
            yw7 yw7Var = this.c;
            fw7Var.F.icon = yw7Var.e;
            fw7Var.e = fw7.c((String) this.k.f);
            int i = 0;
            fw7Var.f = fw7.c(this.j.getString(yw7Var.J, (String) this.k.g));
            fw7Var.f(2, true);
            fw7Var.k = false;
            fw7Var.x = 1;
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
                        for (Intent a2 = t5f.a(context, component); a2 != null; a2 = t5f.a(context, a2.getComponent())) {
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
                    trb.b("No intents added to TaskStackBuilder; cannot getPendingIntent");
                    return;
                }
            }
            if (activities != null) {
                fw7Var.g = activities;
            }
            x8e x8eVar = yw7Var.W;
            cl6 cl6Var = u;
            if (x8eVar != null) {
                cl6Var.b("actionsProvider != null", new Object[0]);
                int[] b = pwf.b(x8eVar);
                if (b == null) {
                    iArr = null;
                } else {
                    iArr = (int[]) b.clone();
                }
                this.g = iArr;
                ArrayList a3 = pwf.a(x8eVar);
                this.f = new ArrayList();
                if (a3 != null) {
                    int size2 = a3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = a3.get(i2);
                        i2++;
                        ev7 ev7Var = (ev7) obj;
                        String str = ev7Var.a;
                        if (!str.equals("com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_NEXT") && !str.equals("com.google.android.gms.cast.framework.action.SKIP_PREV") && !str.equals("com.google.android.gms.cast.framework.action.FORWARD") && !str.equals("com.google.android.gms.cast.framework.action.REWIND") && !str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING") && !str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            Intent intent2 = new Intent(str);
                            intent2.setComponent(this.d);
                            a = new tv7(ev7Var.b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), ev7Var.c).b();
                        } else {
                            a = a(str);
                        }
                        if (a != null) {
                            this.f.add(a);
                        }
                    }
                }
            } else {
                cl6Var.b("actionsProvider == null", new Object[0]);
                this.f = new ArrayList();
                ArrayList arrayList2 = yw7Var.a;
                int size3 = arrayList2.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    uv7 a4 = a((String) obj2);
                    if (a4 != null) {
                        this.f.add(a4);
                    }
                }
                int[] iArr2 = yw7Var.b;
                this.g = (int[]) Arrays.copyOf(iArr2, iArr2.length).clone();
            }
            ArrayList arrayList3 = this.f;
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj3 = arrayList3.get(i);
                i++;
                uv7 uv7Var = (uv7) obj3;
                if (uv7Var != null) {
                    fw7Var.b.add(uv7Var);
                }
            }
            ?? ow7Var = new ow7();
            ow7Var.e = null;
            int[] iArr3 = this.g;
            if (iArr3 != null) {
                ow7Var.e = iArr3;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) this.k.e;
            if (mediaSessionCompat$Token != null) {
                ow7Var.f = mediaSessionCompat$Token;
            }
            fw7Var.i(ow7Var);
            notificationManager.notify("castMediaNotification", 1, fw7Var.b());
        }
    }
}
