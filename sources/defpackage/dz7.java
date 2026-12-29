package defpackage;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import j$.util.Comparator$CC;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class dz7 extends ph0 implements ax7 {
    public static String n0;
    public static jy7 p0;
    public static NotificationManager q0;
    public static AudioManager s0;
    public static volatile dz7[] t0;
    public static final Object[] u0;
    public static final sp6 v0;
    public final ArrayList H;
    public final sp6 I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public int P;
    public boolean Q;
    public int R;
    public long S;
    public Boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final ry7 Y;
    public final PowerManager.WakeLock Z;
    public final ArrayList a;
    public long a0;
    public final ArrayList b;
    public SoundPool b0;
    public final sp6 c;
    public int c0;
    public final sp6 d;
    public int d0;
    public final sp6 e;
    public boolean e0;
    public final sp6 f;
    public boolean f0;
    public final AlarmManager g0;
    public final sp6 h;
    public final int h0;
    public final String i0;
    public final kza j0;
    public final rz7 k0;
    public final char[] l0;
    public final ry7 m0;
    public final sp6 n;
    public final sp6 r;
    public final HashSet s;
    public final ArrayList w;
    public ArrayList x;
    public final HashSet y;
    public static final js3 o0 = new js3("notificationsQueue");
    public static final long r0 = gj3.E(1);

    static {
        p0 = null;
        q0 = null;
        if (Build.VERSION.SDK_INT >= 26 && a.b != null) {
            p0 = new jy7(a.b);
            q0 = (NotificationManager) a.b.getSystemService("notification");
            c();
        }
        s0 = (AudioManager) a.b.getSystemService("audio");
        t0 = new dz7[4];
        u0 = new Object[4];
        for (int i = 0; i < 4; i++) {
            u0[i] = new Object();
        }
        v0 = new sp6();
    }

    public dz7(int i) {
        super(i);
        Object valueOf;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new sp6();
        this.d = new sp6();
        this.e = new sp6();
        this.f = new sp6();
        this.h = new sp6();
        this.n = new sp6();
        this.r = new sp6();
        this.s = new HashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new ArrayList();
        this.I = new sp6();
        this.J = 0L;
        this.K = 0L;
        this.L = 5000;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = 0;
        this.R = -1;
        this.j0 = new kza();
        this.l0 = new char[]{10252, 10338, 10385, 10280, 10277, 10286, 10321};
        this.m0 = new ry7(this, (byte) 11);
        this.h0 = this.currentAccount + 1;
        StringBuilder sb = new StringBuilder("messages");
        int i2 = this.currentAccount;
        if (i2 == 0) {
            valueOf = "";
        } else {
            valueOf = Integer.valueOf(i2);
        }
        sb.append(valueOf);
        this.i0 = sb.toString();
        SharedPreferences d = getAccountInstance().d();
        this.Q = d.getBoolean("EnableInChatSound", true);
        this.V = d.getBoolean("badgeNumber", true);
        this.W = d.getBoolean("badgeNumberMuted", false);
        this.X = d.getBoolean("badgeNumberMessages", true);
        p0 = new jy7(a.b);
        q0 = (NotificationManager) a.b.getSystemService("notification");
        try {
            s0 = (AudioManager) a.b.getSystemService("audio");
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            this.g0 = (AlarmManager) a.b.getSystemService("alarm");
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) a.b.getSystemService("power")).newWakeLock(1, "telegram:notification_delay_lock");
            this.Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        } catch (Exception e3) {
            ug4.g(e3, true);
        }
        this.Y = new ry7(this, (byte) 12);
        this.k0 = new rz7(this.currentAccount);
        nm.h3(new ry7(this, (byte) 13));
    }

    public static Bitmap F(ArrayList arrayList) {
        float f;
        int i;
        Bitmap bitmap;
        Paint paint;
        boolean z;
        float f2;
        float size;
        float size2;
        float f3;
        float f4;
        float f5;
        float f6;
        Object obj;
        ArrayList arrayList2 = arrayList;
        if (Build.VERSION.SDK_INT >= 28 && arrayList2.size() != 0) {
            int M = nm.M(64.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            Paint paint2 = new Paint(3);
            boolean z2 = true;
            Paint paint3 = new Paint(1);
            Rect rect = new Rect();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            if (arrayList2.size() == 1) {
                f = 1.0f;
            } else if (arrayList2.size() == 2) {
                f = 0.65f;
            } else {
                f = 0.5f;
            }
            int i2 = 0;
            TextPaint textPaint = null;
            while (i2 < arrayList2.size()) {
                float f7 = M;
                float f8 = (1.0f - f) * f7;
                try {
                    size = (f8 / arrayList2.size()) * ((arrayList2.size() - 1) - i2);
                    size2 = i2 * (f8 / arrayList2.size());
                    f3 = f7 * f;
                    f4 = f3 / 2.0f;
                    i = M;
                    f5 = size + f4;
                    bitmap = createBitmap;
                    f6 = size2 + f4;
                    f2 = f;
                    try {
                        canvas.drawCircle(f5, f6, nm.M(2.0f) + f4, paint3);
                        obj = arrayList2.get(i2);
                        paint = paint3;
                    } catch (Throwable unused) {
                        paint = paint3;
                    }
                } catch (Throwable unused2) {
                    i = M;
                    bitmap = createBitmap;
                    paint = paint3;
                    z = z2;
                    f2 = f;
                }
                if (obj instanceof File) {
                    String absolutePath = ((File) arrayList2.get(i2)).getAbsolutePath();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    z = true;
                    try {
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(absolutePath, options);
                        int i3 = (int) f3;
                        options.inSampleSize = fib.d(options, i3, i3);
                        options.inJustDecodeBounds = false;
                        options.inDither = true;
                        Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                        matrix.reset();
                        matrix.postScale(f3 / decodeFile.getWidth(), f3 / decodeFile.getHeight());
                        matrix.postTranslate(size, size2);
                        bitmapShader.setLocalMatrix(matrix);
                        paint2.setShader(bitmapShader);
                        canvas.drawCircle(f5, f6, f4, paint2);
                        decodeFile.recycle();
                        z = true;
                    } catch (Throwable unused3) {
                    }
                    i2++;
                    z2 = z;
                    M = i;
                    createBitmap = bitmap;
                    f = f2;
                    paint3 = paint;
                    arrayList2 = arrayList;
                } else {
                    if (obj instanceof k2d) {
                        k2d k2dVar = (k2d) obj;
                        paint2.setShader(new LinearGradient(size, size2, size, size2 + f3, new int[]{yle.v0(null, yle.j8[sd0.d(k2dVar.id)], false), yle.v0(null, yle.k8[sd0.d(k2dVar.id)], false)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        canvas.drawCircle(f5, f6, f4, paint2);
                        if (textPaint == null) {
                            z = true;
                            TextPaint textPaint2 = new TextPaint(1);
                            try {
                                textPaint2.setTypeface(nm.o());
                                textPaint2.setTextSize(f7 * 0.25f);
                                textPaint2.setColor(-1);
                                textPaint = textPaint2;
                            } catch (Throwable unused4) {
                                textPaint = textPaint2;
                            }
                        } else {
                            z = true;
                        }
                        StringBuilder sb = new StringBuilder();
                        sd0.a(k2dVar.first_name, k2dVar.last_name, null, sb);
                        String sb2 = sb.toString();
                        textPaint.getTextBounds(sb2, 0, sb2.length(), rect);
                        canvas.drawText(sb2, (f5 - (rect.width() / 2.0f)) - rect.left, (f6 - (rect.height() / 2.0f)) - rect.top, textPaint);
                        i2++;
                        z2 = z;
                        M = i;
                        createBitmap = bitmap;
                        f = f2;
                        paint3 = paint;
                        arrayList2 = arrayList;
                    }
                    z = true;
                    i2++;
                    z2 = z;
                    M = i;
                    createBitmap = bitmap;
                    f = f2;
                    paint3 = paint;
                    arrayList2 = arrayList;
                }
            }
            return createBitmap;
        }
        return null;
    }

    public static void W(Notification notification, rx7 rx7Var, boolean z) {
        if (z) {
            rx7Var.y = n0;
        } else {
            rx7Var.y = notification.getChannelId();
        }
    }

    public static int a(java.util.ArrayList r3, defpackage.dc7 r4, long r5, boolean r7, android.content.SharedPreferences r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.a(java.util.ArrayList, dc7, long, boolean, android.content.SharedPreferences):int");
    }

    public static void c() {
        String str;
        SharedPreferences sharedPreferences;
        if (Build.VERSION.SDK_INT >= 26) {
            String str2 = n0;
            if (str2 == null) {
                sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                str = sharedPreferences.getString("OtherKey", "Other3");
                n0 = str;
            } else {
                str = str2;
                sharedPreferences = null;
            }
            NotificationChannel notificationChannel = q0.getNotificationChannel(str);
            if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                try {
                    q0.deleteNotificationChannel(n0);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                n0 = null;
                notificationChannel = null;
            }
            if (n0 == null) {
                if (sharedPreferences == null) {
                    sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                }
                n0 = "Other" + Utilities.b.nextLong();
                sharedPreferences.edit().putString("OtherKey", n0).commit();
            }
            String M0 = fj6.M0(2131748831, null);
            if (notificationChannel != null && !TextUtils.equals(notificationChannel.getName(), M0)) {
                notificationChannel.setName(M0);
                try {
                    q0.createNotificationChannel(notificationChannel);
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
            if (notificationChannel == null) {
                ml.g();
                NotificationChannel notificationChannel2 = new NotificationChannel(n0, M0, 3);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setSound(null, null);
                try {
                    q0.createNotificationChannel(notificationChannel2);
                } catch (Exception e3) {
                    ug4.g(e3, true);
                }
            }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf >= 0) {
            String substring = str.substring(0, indexOf);
            String str2 = "…";
            if (!str.endsWith("…")) {
                str2 = "";
            }
            return substring.concat(str2);
        }
        return str;
    }

    public static String k(int i) {
        if (i == 0) {
            return "EnableGroup2";
        }
        if (i == 1) {
            return "EnableAll2";
        }
        return "EnableChannel2";
    }

    public static String l(dc7 dc7Var, String str) {
        boolean z;
        int i;
        TLRPC.Message message = dc7Var.k;
        mfc mfcVar = (mfc) message.action;
        boolean C = faf.C(dc7.E0(message));
        if (C && !TextUtils.isEmpty(mfcVar.onramp_provider_name)) {
            return fj6.a0(null, null, 2131747569, c.y(mfcVar.amount, false), q63.d(mfcVar.onramp_provider_name, Locale.getDefault()));
        }
        if (!mfcVar.comment_encrypted && !TextUtils.isEmpty(mfcVar.comment)) {
            z = true;
        } else {
            z = false;
        }
        if (C) {
            if (z) {
                i = 2131747567;
            } else {
                i = 2131747568;
            }
        } else if (z) {
            i = 2131747570;
        } else {
            i = 2131747571;
        }
        return fj6.a0(null, null, i, str, c.y(mfcVar.amount, false), mfcVar.comment);
    }

    public static hjc m(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        long j = sharedPreferences.getLong(str2, 0L);
        String string = sharedPreferences.getString(str3, "NoSound");
        if (j != 0) {
            ?? tLObject = new TLObject();
            tLObject.id = j;
            return tLObject;
        } else if (string != null) {
            if (string.equalsIgnoreCase("NoSound")) {
                return new TLObject();
            }
            ?? tLObject2 = new TLObject();
            tLObject2.title = sharedPreferences.getString(str, null);
            tLObject2.data = string;
            return tLObject2;
        } else {
            return new TLObject();
        }
    }

    public static dz7 n(int i) {
        dz7 dz7Var;
        dz7 dz7Var2 = t0[i];
        if (dz7Var2 == null) {
            synchronized (u0[i]) {
                dz7Var = t0[i];
                if (dz7Var == null) {
                    dz7[] dz7VarArr = t0;
                    dz7 dz7Var3 = new dz7(i);
                    dz7VarArr[i] = dz7Var3;
                    dz7Var = dz7Var3;
                }
            }
            return dz7Var;
        }
        return dz7Var2;
    }

    public static String p(long j, long j2, boolean z) {
        String valueOf;
        if (z) {
            if (j2 != 0) {
                Locale locale = Locale.US;
                return j + "_" + j2;
            }
            return String.valueOf(j);
        }
        long j3 = (j2 << 12) + j;
        sp6 sp6Var = v0;
        int h = sp6Var.h(j3);
        if (h >= 0) {
            return (String) sp6Var.n(h);
        }
        if (j2 != 0) {
            Locale locale2 = Locale.US;
            valueOf = j + "_" + j2;
        } else {
            valueOf = String.valueOf(j);
        }
        sp6Var.k(j3, valueOf);
        return valueOf;
    }

    public static boolean y(dc7 dc7Var) {
        aec aecVar;
        TLRPC.Message message = dc7Var.k;
        ukc ukcVar = message.peer_id;
        if ((ukcVar != null && ukcVar.chat_id == 0 && ukcVar.channel_id == 0 && ((aecVar = message.action) == null || (aecVar instanceof bfc))) || dc7Var.J) {
            return true;
        }
        return false;
    }

    public final void A() {
        try {
            SharedPreferences d = getAccountInstance().d();
            Map<String, ?> all = d.getAll();
            SharedPreferences.Editor edit = d.edit();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith("org.telegram.key")) {
                    if (!key.endsWith("_s")) {
                        String str = (String) entry.getValue();
                        q0.deleteNotificationChannel(str);
                        if (z21.a) {
                            ug4.b("delete all channel " + str);
                        }
                    }
                    edit.remove(key);
                }
            }
            edit.commit();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void C(ArrayList arrayList, sp6 sp6Var, ArrayList arrayList2, Collection collection) {
        long j;
        long j2;
        boolean z;
        int i;
        int i2;
        int i3;
        int intValue;
        long j3;
        boolean z2;
        int i4;
        zhc zhcVar;
        long j4;
        long j5;
        TLRPC.Message message;
        long j6;
        TLRPC.Message message2;
        SparseArray sparseArray;
        dc7 dc7Var;
        long j7;
        boolean z3;
        boolean z4;
        SparseArray sparseArray2;
        int intValue2;
        this.f.b();
        this.a.clear();
        this.c.b();
        this.H.clear();
        this.I.b();
        boolean z5 = false;
        this.M = 0;
        this.N = 0;
        getAccountInstance().d();
        sp6 sp6Var2 = new sp6();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            TLRPC.Message message3 = (TLRPC.Message) arrayList.get(i5);
            if (message3 != null && ((zhcVar = message3.fwd_from) == null || !zhcVar.imported)) {
                aec aecVar = message3.action;
                if (!(aecVar instanceof sgc) && (!message3.silent || (!(aecVar instanceof zec) && !(aecVar instanceof TLRPC.TL_messageActionUserJoined)))) {
                    long j8 = message3.peer_id.channel_id;
                    if (j8 != 0) {
                        j4 = -j8;
                    } else {
                        j4 = 0;
                    }
                    SparseArray sparseArray3 = (SparseArray) this.c.f(j4);
                    if (sparseArray3 == null || sparseArray3.indexOfKey(message3.id) < 0) {
                        dc7 dc7Var2 = new dc7(this.currentAccount, message3, false, false);
                        if (y(dc7Var2)) {
                            this.N++;
                        }
                        long E0 = dc7.E0(dc7Var2.k);
                        long j22 = dc7.j2(this.currentAccount, dc7Var2.k, getMessagesController().A2(dc7Var2), false);
                        if (dc7Var2.k.mentioned) {
                            message = message3;
                            j6 = dc7Var2.d1();
                            j5 = j4;
                        } else {
                            j5 = j4;
                            message = message3;
                            j6 = E0;
                        }
                        int h = sp6Var2.h(j6);
                        if (h >= 0 && j22 == 0) {
                            z4 = ((Boolean) sp6Var2.n(h)).booleanValue();
                            message2 = message;
                            sparseArray = sparseArray3;
                            dc7Var = dc7Var2;
                            j7 = j5;
                        } else {
                            int o = o(j6, j22);
                            if (o == -1) {
                                message2 = message;
                                sparseArray = sparseArray3;
                                j7 = j5;
                                z4 = x(j6, null, dc7Var2.I, dc7Var2.J);
                                dc7Var = dc7Var2;
                            } else {
                                message2 = message;
                                sparseArray = sparseArray3;
                                dc7Var = dc7Var2;
                                j7 = j5;
                                if (o != 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                z4 = z3;
                            }
                            sp6Var2.k(j6, Boolean.valueOf(z4));
                        }
                        if (z4 && (j6 != this.J || !a.w)) {
                            if (sparseArray == null) {
                                sparseArray2 = new SparseArray();
                                this.c.k(j7, sparseArray2);
                            } else {
                                sparseArray2 = sparseArray;
                            }
                            sparseArray2.put(message2.id, dc7Var);
                            b(dc7Var);
                            if (E0 != j6) {
                                Integer num = (Integer) this.r.f(E0);
                                sp6 sp6Var3 = this.r;
                                if (num == null) {
                                    intValue2 = 1;
                                } else {
                                    intValue2 = num.intValue() + 1;
                                }
                                sp6Var3.k(E0, Integer.valueOf(intValue2));
                            }
                        }
                    }
                }
            }
        }
        long j9 = 0;
        int i6 = 0;
        while (i6 < sp6Var.m()) {
            long j10 = sp6Var.j(i6);
            int h2 = sp6Var2.h(j10);
            if (h2 >= 0) {
                z2 = ((Boolean) sp6Var2.n(h2)).booleanValue();
            } else {
                int o2 = o(j10, j9);
                if (o2 == -1) {
                    z2 = x(j10, null, false, false);
                } else if (o2 != 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sp6Var2.k(j10, Boolean.valueOf(z2));
            }
            if (z2) {
                Integer num2 = (Integer) sp6Var.n(i6);
                int intValue3 = num2.intValue();
                this.f.k(j10, num2);
                if (!getMessagesController().r2(j10)) {
                    boolean z22 = getMessagesController().z2(j10);
                    int i7 = this.M;
                    if (z22) {
                        if (intValue3 > 0) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        this.M = i7 + i4;
                    } else {
                        this.M = i7 + intValue3;
                    }
                }
            }
            i6++;
            j9 = 0;
        }
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            dc7 dc7Var3 = (dc7) arrayList2.get(i8);
            int j1 = dc7Var3.j1();
            if (this.c.h(j1) < 0) {
                if (y(dc7Var3)) {
                    this.N++;
                }
                long E02 = dc7.E0(dc7Var3.k);
                long j23 = dc7.j2(this.currentAccount, dc7Var3.k, getMessagesController().A2(dc7Var3), false);
                TLRPC.Message message4 = dc7Var3.k;
                long j11 = message4.random_id;
                if (message4.mentioned) {
                    j = dc7Var3.d1();
                } else {
                    j = E02;
                }
                int h3 = sp6Var2.h(j);
                if (h3 >= 0 && j23 == 0) {
                    long j12 = j;
                    z = ((Boolean) sp6Var2.n(h3)).booleanValue();
                    j2 = j12;
                } else {
                    int o3 = o(j, j23);
                    if (o3 == -1) {
                        j2 = j;
                        z = x(j2, null, dc7Var3.I, dc7Var3.J);
                    } else {
                        j2 = j;
                        if (o3 != 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    sp6Var2.k(j2, Boolean.valueOf(z));
                }
                if (z && (j2 != this.J || !a.w)) {
                    if (j1 != 0) {
                        boolean z6 = dc7Var3.J;
                        TLRPC.Message message5 = dc7Var3.k;
                        if (z6) {
                            j3 = dc7.E0(message5);
                        } else {
                            long j13 = message5.peer_id.channel_id;
                            if (j13 != 0) {
                                j3 = -j13;
                            } else {
                                j3 = 0;
                            }
                        }
                        SparseArray sparseArray4 = (SparseArray) this.c.f(j3);
                        if (sparseArray4 == null) {
                            sparseArray4 = new SparseArray();
                            this.c.k(j3, sparseArray4);
                        }
                        sparseArray4.put(j1, dc7Var3);
                    } else if (j11 != 0) {
                        this.d.k(j11, dc7Var3);
                    }
                    b(dc7Var3);
                    if (E02 != j2) {
                        Integer num3 = (Integer) this.r.f(E02);
                        sp6 sp6Var4 = this.r;
                        if (num3 == null) {
                            intValue = 1;
                        } else {
                            intValue = num3.intValue() + 1;
                        }
                        sp6Var4.k(E02, Integer.valueOf(intValue));
                    }
                    Integer num4 = (Integer) this.f.f(j2);
                    if (num4 != null) {
                        i = num4.intValue() + 1;
                    } else {
                        i = 1;
                    }
                    if (!getMessagesController().r2(j2)) {
                        if (getMessagesController().z2(j2)) {
                            if (num4 != null) {
                                int i9 = this.M;
                                if (num4.intValue() > 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                this.M = i9 - i3;
                            }
                            int i10 = this.M;
                            if (i > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            this.M = i10 + i2;
                        } else {
                            if (num4 != null) {
                                this.M -= num4.intValue();
                            }
                            this.M += i;
                        }
                    }
                    this.f.k(j2, Integer.valueOf(i));
                }
            }
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                cz7 cz7Var = (cz7) it.next();
                long j14 = cz7Var.a;
                cz7 cz7Var2 = (cz7) this.I.f(j14);
                if (cz7Var2 != null) {
                    cz7Var2.c.putAll(cz7Var.c);
                } else {
                    this.H.add(cz7Var);
                    this.I.k(j14, cz7Var);
                }
            }
            Collections.sort(this.H, Comparator$CC.comparingLong(new pf((byte) 3)));
        }
        nm.h3(new xy7(this, this.f.m(), (byte) 4));
        if (SystemClock.elapsedRealtime() / 1000 < 60) {
            z5 = true;
        }
        Z(z5);
        if (this.V) {
            S(t());
        }
    }

    public final void D(java.util.ArrayList r43, java.util.ArrayList r44, boolean r45, boolean r46, java.util.concurrent.CountDownLatch r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.D(java.util.ArrayList, java.util.ArrayList, boolean, boolean, java.util.concurrent.CountDownLatch):void");
    }

    public final void E(long j, String str) {
        boolean z;
        String M0;
        if (getUserConfig().o()) {
            if (apa.M0 || this.currentAccount == t9f.w0) {
                try {
                    String str2 = "wallet_tonconnect_" + this.currentAccount;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManager notificationManager = q0;
                        ml.g();
                        notificationManager.createNotificationChannel(new NotificationChannel(str2, "TON Connect", 3));
                    }
                    if (!nm.r2(false) && !apa.A && getAccountInstance().d().getBoolean("EnablePreviewAll", true)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!TextUtils.isEmpty(str) && !z) {
                        M0 = fj6.a0(null, null, 2131747457, str);
                    } else {
                        M0 = fj6.M0(2131747458, null);
                    }
                    Intent intent = new Intent(a.b, LaunchActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("tg://resolve?domain=sendgrams"));
                    intent.putExtra("currentAccount", this.currentAccount);
                    intent.addFlags(67108864);
                    PendingIntent activity = PendingIntent.getActivity(a.b, this.currentAccount, intent, 201326592);
                    rx7 rx7Var = new rx7(a.b, str2);
                    rx7Var.F.icon = 2131232483;
                    rx7Var.e = rx7.c(fj6.M0(2131689472, null));
                    rx7Var.f = rx7.c(M0);
                    mx7 mx7Var = new mx7((byte) 0);
                    mx7Var.f = rx7.c(M0);
                    rx7Var.i(mx7Var);
                    rx7Var.u = "event";
                    rx7Var.x = 0;
                    rx7Var.F.when = j;
                    rx7Var.f(16, true);
                    rx7Var.g = activity;
                    p0.e("wallet_tonconnect", this.currentAccount, rx7Var.b());
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    public final void G(long j, long j2, boolean z) {
        boolean z2;
        int i = this.currentAccount;
        if (z) {
            n(i).H(j, Integer.MAX_VALUE, j2);
            return;
        }
        boolean x = n(i).x(j, null, false, false);
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
        if (x && !z2) {
            edit.remove("notify2_" + p(j, j2, false));
        } else {
            edit.putInt("notify2_" + p(j, j2, false), 0);
        }
        if (i2 == 0) {
            getMessagesStorage().L1(j, 0L);
            g0c g0cVar = (g0c) getMessagesController().W.f(j);
            if (g0cVar != null) {
                g0cVar.notify_settings = new TLObject();
            }
        }
        edit.apply();
        c0(j, j2, true);
    }

    public final void H(long j, int i, long j2) {
        boolean z;
        long j3 = 0;
        if (j != 0) {
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
            int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            boolean x = n(this.currentAccount).x(j, null, false, false);
            String p = p(j, j2, false);
            if (i == Integer.MAX_VALUE) {
                if (!x && !z) {
                    edit.remove("notify2_" + p);
                } else {
                    edit.putInt("notify2_" + p, 2);
                    j3 = 1L;
                }
            } else {
                edit.putInt("notify2_" + p, 3);
                edit.putInt("notifyuntil_" + p, getConnectionsManager().getCurrentTime() + i);
                j3 = (((long) i) << 32) | 1;
            }
            edit.apply();
            if (i2 == 0) {
                n(this.currentAccount).N(j);
                cn7.c0(this.currentAccount).L1(j, j3);
                g0c g0cVar = (g0c) mk7.w1(this.currentAccount).W.f(j);
                if (g0cVar != null) {
                    ?? tLObject = new TLObject();
                    g0cVar.notify_settings = tLObject;
                    if (i != Integer.MAX_VALUE || x) {
                        tLObject.mute_until = i;
                    }
                }
            }
            n(this.currentAccount).c0(j, j2, true);
        }
    }

    public final Pair I(ArrayList arrayList, ArrayList arrayList2) {
        String str;
        TLRPC.FileLocation fileLocation;
        ArrayList arrayList3 = this.H;
        int min = Math.min(3, arrayList3.size());
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < min; i2++) {
            cz7 cz7Var = (cz7) arrayList3.get(i2);
            HashMap hashMap = cz7Var.c;
            long j = cz7Var.a;
            i += hashMap.size();
            z |= cz7Var.d;
            k2d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 == null && (b2 = getMessagesStorage().l0(j)) != null) {
                getMessagesController().n4(b2, true, false);
            }
            File file = null;
            if (b2 != null) {
                str = faf.r(b2);
                TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                if (userProfilePhoto != null && (fileLocation = userProfilePhoto.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                    pg4 fileLoader = getFileLoader();
                    TLRPC.FileLocation fileLocation2 = b2.photo.photo_small;
                    fileLoader.getClass();
                    File M = pg4.M(fileLocation2, null, true, true);
                    if (!M.exists()) {
                        if (b2.photo.photo_big != null) {
                            pg4 fileLoader2 = getFileLoader();
                            TLRPC.FileLocation fileLocation3 = b2.photo.photo_big;
                            fileLoader2.getClass();
                            M = pg4.M(fileLocation3, null, true, true);
                        } else {
                            M = null;
                        }
                        if (M != null && !M.exists()) {
                            M = null;
                        }
                    }
                    if (M != null) {
                        file = M;
                    }
                }
            } else {
                str = cz7Var.b;
                if (str == null) {
                }
            }
            if (str.length() > 50) {
                str = str.substring(0, 25).concat("…");
            }
            arrayList.add(str);
            if (file == null) {
                if (b2 != null) {
                    arrayList2.add(b2);
                }
            } else {
                arrayList2.add(file);
            }
        }
        if (z) {
            arrayList2.clear();
        }
        return new Pair(Integer.valueOf(i), Boolean.valueOf(z));
    }

    public final void J(LongSparseIntArray longSparseIntArray) {
        o0.b(new wy7(this, longSparseIntArray, new ArrayList(), (byte) 0));
    }

    public final void K(ArrayList arrayList, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        boolean z4;
        if (z21.a) {
            StringBuilder sb = new StringBuilder("NotificationsController: processNewMessages msgs.size()=");
            sb.append(Integer.valueOf(arrayList.size()));
            sb.append(" isLast=");
            z3 = z;
            sb.append(z3);
            sb.append(" isFcm=");
            z4 = z2;
            sb.append(z4);
            sb.append(")");
            ug4.b(sb.toString());
        } else {
            z3 = z;
            z4 = z2;
        }
        int i = 0;
        while (i < arrayList.size()) {
            dc7 dc7Var = (dc7) arrayList.get(i);
            if (dc7Var != null && dc7Var.k != null && !dc7Var.c4()) {
                aec aecVar = dc7Var.k.action;
                if (aecVar instanceof yec) {
                    yec yecVar = (yec) aecVar;
                    if (!yecVar.active && !yecVar.missed && getConnectionsManager().getCurrentTime() - dc7Var.k.date < getMessagesController().f3 / 1000) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(dc7.E0(dc7Var.k)));
                        ArrayList<ukc> arrayList2 = yecVar.other_participants;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            ukc ukcVar = arrayList2.get(i2);
                            i2++;
                            hashSet.add(Long.valueOf(gj3.n(ukcVar)));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            long longValue = ((Long) it.next()).longValue();
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(gj3.r(this.currentAccount, longValue));
                        }
                        VoIPGroupNotification.request(a.b, this.currentAccount, dc7.E0(dc7Var.k), sb2.toString(), yecVar.call_id, dc7Var.j1(), yecVar.video);
                        arrayList.remove(i);
                        i--;
                    } else {
                        VoIPGroupNotification.hide(a.b, this.currentAccount, dc7Var.j1());
                    }
                }
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            if (countDownLatch != null) {
                countDownLatch.countDown();
                return;
            }
            return;
        }
        o0.b(new ai7(this, arrayList, new ArrayList(0), z4, z3, countDownLatch, (byte) 2));
    }

    public final void L(LongSparseIntArray longSparseIntArray, long j, int i, int i2, boolean z) {
        o0.b(new hx6(this, longSparseIntArray, new ArrayList(0), j, i2, i, z));
    }

    public final void M(sp6 sp6Var, boolean z) {
        o0.b(new pj7(this, sp6Var, z, new ArrayList(0), (byte) 5));
    }

    public final void N(long j) {
        L(null, j, 0, Integer.MAX_VALUE, false);
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        longSparseIntArray.put(j, 0);
        J(longSparseIntArray);
    }

    public final String O(dc7 dc7Var) {
        String str;
        TLRPC.Message message = dc7Var.k;
        if (message != null && (str = message.message) != null && message.entities != null) {
            StringBuilder sb = new StringBuilder(str);
            if (dc7Var.L2) {
                return sb.toString();
            }
            for (int i = 0; i < dc7Var.k.entities.size(); i++) {
                if (dc7Var.k.entities.get(i) instanceof TLRPC.TL_messageEntitySpoiler) {
                    TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = (TLRPC.TL_messageEntitySpoiler) dc7Var.k.entities.get(i);
                    for (int i2 = 0; i2 < tL_messageEntitySpoiler.length; i2++) {
                        char[] cArr = this.l0;
                        sb.setCharAt(tL_messageEntitySpoiler.offset + i2, cArr[i2 % cArr.length]);
                    }
                }
            }
            return sb.toString();
        }
        return null;
    }

    public final void P(rx7 rx7Var, long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        ug4.b("resetNotificationSound");
        Uri uri2 = Settings.System.DEFAULT_RINGTONE_URI;
        if (uri2 != null && uri != null && !TextUtils.equals(uri2.toString(), uri.toString())) {
            SharedPreferences.Editor edit = getAccountInstance().d().edit();
            String uri3 = uri2.toString();
            String M0 = fj6.M0(2131751522, null);
            if (z) {
                if (i3 == 2) {
                    edit.putString("ChannelSound", M0);
                } else if (i3 == 0) {
                    edit.putString("GroupSound", M0);
                } else if (i3 == 1) {
                    edit.putString("GlobalSound", M0);
                } else if (i3 == 3) {
                    edit.putString("StoriesSound", M0);
                } else if (i3 == 4 || i3 == 5) {
                    edit.putString("ReactionSound", M0);
                }
                if (i3 == 2) {
                    edit.putString("ChannelSoundPath", uri3);
                } else if (i3 == 0) {
                    edit.putString("GroupSoundPath", uri3);
                } else if (i3 == 1) {
                    edit.putString("GlobalSoundPath", uri3);
                } else if (i3 == 3) {
                    edit.putString("StoriesSoundPath", uri3);
                } else if (i3 == 4 || i3 == 5) {
                    edit.putString("ReactionSound", uri3);
                }
                getNotificationsController().h(i3);
            } else {
                edit.putString("sound_" + p(j, j2, false), M0);
                edit.putString("sound_path_" + p(j, j2, false), uri3);
                i(j, j2);
            }
            edit.commit();
            rx7Var.y = e0(j, j2, str, jArr, i, uri2, i2, z, z2, z3, i3);
            p0.e(null, this.h0, rx7Var.b());
        }
    }

    public final void Q(boolean z) {
        int i;
        ry7 ry7Var = this.Y;
        try {
            if (z21.a) {
                ug4.b("delay notification start, onlineReason = " + z);
            }
            this.Z.acquire(10000L);
            js3 js3Var = o0;
            js3Var.a(ry7Var);
            if (z) {
                i = 3000;
            } else {
                i = 1000;
            }
            js3Var.c(ry7Var, i);
        } catch (Exception e) {
            ug4.g(e, true);
            Z(this.O);
        }
    }

    public final void R() {
        try {
            Intent intent = new Intent(a.b, NotificationRepeat.class);
            intent.putExtra("currentAccount", this.currentAccount);
            PendingIntent service = PendingIntent.getService(a.b, 0, intent, 33554432);
            int i = getAccountInstance().d().getInt("repeat_messages", 60);
            if (i > 0 && this.N > 0) {
                this.g0.set(2, SystemClock.elapsedRealtime() + (i * 60000), service);
            } else {
                this.g0.cancel(service);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void S(int i) {
        if (this.R != i) {
            ug4.b("setBadge " + i);
            this.R = i;
            try {
                if (uw7.c == null && !uw7.b) {
                    uw7.b();
                    uw7.b = true;
                }
                sw7 sw7Var = uw7.c;
                if (sw7Var != null) {
                    sw7Var.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void T(long j, int i, long j2) {
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        g0c g0cVar = (g0c) mk7.w1(t9f.w0).W.f(j);
        if (i == 4) {
            if (x(j, null, false, false)) {
                edit.remove("notify2_" + p(j, j2, false));
            } else {
                edit.putInt("notify2_" + p(j, j2, false), 0);
            }
            getMessagesStorage().L1(j, 0L);
            if (g0cVar != null) {
                g0cVar.notify_settings = new TLObject();
            }
        } else {
            int currentTime = ConnectionsManager.getInstance(t9f.w0).getCurrentTime();
            if (i == 0) {
                currentTime += 3600;
            } else if (i == 1) {
                currentTime += 28800;
            } else if (i == 2) {
                currentTime += 172800;
            } else if (i == 3) {
                currentTime = Integer.MAX_VALUE;
            }
            long j3 = 1;
            if (i == 3) {
                edit.putInt("notify2_" + p(j, j2, false), 2);
            } else {
                edit.putInt("notify2_" + p(j, j2, false), 3);
                edit.putInt("notifyuntil_" + p(j, j2, false), currentTime);
                j3 = 1 | (((long) currentTime) << 32);
            }
            n(t9f.w0).N(j);
            cn7.c0(t9f.w0).L1(j, j3);
            if (g0cVar != null) {
                ?? tLObject = new TLObject();
                g0cVar.notify_settings = tLObject;
                tLObject.mute_until = currentTime;
            }
        }
        edit.commit();
        c0(j, j2, true);
    }

    public final void U(int i, int i2) {
        getAccountInstance().d().edit().putInt(k(i), i2).commit();
        b0(i);
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new rk7(messagesStorage, (byte) 14));
        g(i);
    }

    public final void V(int i) {
        o0.b(new xy7(this, i, (byte) 7));
    }

    public final void X(defpackage.rx7 r90, java.lang.String r91, long r92, long r94, java.lang.String r96, long[] r97, int r98, android.net.Uri r99, int r100, boolean r101, boolean r102, boolean r103, int r104) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.X(rx7, java.lang.String, long, long, java.lang.String, long[], int, android.net.Uri, int, boolean, boolean, boolean, int):void");
    }

    public final void Y() {
        o0.b(new ry7(this, (byte) 4));
    }

    public final void Z(boolean r54) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.Z(boolean):void");
    }

    public final void a0(long j, String str) {
        o0.b(new oj6(this, str, j, (byte) 24));
    }

    public final void b(dc7 dc7Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                if (((dc7) arrayList.get(i)).j1() == dc7Var.j1() && dc7.E0(((dc7) arrayList.get(i)).k) == dc7.E0(dc7Var.k) && ((dc7) arrayList.get(i)).K == dc7Var.K) {
                    return;
                }
                i++;
            } else {
                arrayList.add(0, dc7Var);
                return;
            }
        }
    }

    public final void b0(int i) {
        SharedPreferences d = getAccountInstance().d();
        if (i != 4 && i != 5) {
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.settings = tLObject;
            tLObject.flags = 5;
            if (i == 0) {
                tLMethod.peer = new u7c((byte) 1);
                tLMethod.settings.mute_until = d.getInt("EnableGroup2", 0);
                tLMethod.settings.show_previews = d.getBoolean("EnablePreviewGroup", true);
                h8c h8cVar = tLMethod.settings;
                h8cVar.flags |= 8;
                h8cVar.sound = m(d, "GroupSound", "GroupSoundDocId", "GroupSoundPath");
            } else if (i != 1 && i != 3) {
                tLMethod.peer = new u7c((byte) 0);
                tLMethod.settings.mute_until = d.getInt("EnableChannel2", 0);
                tLMethod.settings.show_previews = d.getBoolean("EnablePreviewChannel", true);
                h8c h8cVar2 = tLMethod.settings;
                h8cVar2.flags |= 8;
                h8cVar2.sound = m(d, "ChannelSound", "ChannelSoundDocId", "ChannelSoundPath");
            } else {
                tLMethod.peer = new u7c((byte) 2);
                tLMethod.settings.mute_until = d.getInt("EnableAll2", 0);
                tLMethod.settings.show_previews = d.getBoolean("EnablePreviewAll", true);
                h8c h8cVar3 = tLMethod.settings;
                h8cVar3.flags |= 128;
                h8cVar3.stories_hide_sender = d.getBoolean("EnableHideStoriesSenders", false);
                if (d.contains("EnableAllStories")) {
                    h8c h8cVar4 = tLMethod.settings;
                    h8cVar4.flags |= 64;
                    h8cVar4.stories_muted = !d.getBoolean("EnableAllStories", true);
                }
                h8c h8cVar5 = tLMethod.settings;
                h8cVar5.flags |= 8;
                h8cVar5.sound = m(d, "GlobalSound", "GlobalSoundDocId", "GlobalSoundPath");
                h8c h8cVar6 = tLMethod.settings;
                h8cVar6.flags |= 256;
                h8cVar6.stories_sound = m(d, "StoriesSound", "StoriesSoundDocId", "StoriesSoundPath");
            }
            getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.settings = new TLObject();
        boolean z = d.getBoolean("EnableReactionsMessages", true);
        unc uncVar = unc.reactionNotificationsFromAll;
        unc uncVar2 = unc.reactionNotificationsFromContacts;
        if (z) {
            tLMethod2.settings.flags |= 1;
            boolean z2 = d.getBoolean("EnableReactionsMessagesContacts", false);
            vnc vncVar = tLMethod2.settings;
            if (z2) {
                vncVar.messages_notify_from = uncVar2;
            } else {
                vncVar.messages_notify_from = uncVar;
            }
        }
        if (d.getBoolean("EnableReactionsStories", true)) {
            tLMethod2.settings.flags |= 2;
            boolean z3 = d.getBoolean("EnableReactionsStoriesContacts", false);
            vnc vncVar2 = tLMethod2.settings;
            if (z3) {
                vncVar2.stories_notify_from = uncVar2;
            } else {
                vncVar2.stories_notify_from = uncVar;
            }
        }
        tLMethod2.settings.show_previews = d.getBoolean("EnableReactionsPreview", true);
        tLMethod2.settings.sound = m(d, "ReactionSound", "ReactionSoundDocId", "ReactionSoundPath");
        getConnectionsManager().sendRequest(tLMethod2, new bg1((byte) 2));
    }

    public final void c0(long j, long j2, boolean z) {
        dz7 dz7Var;
        int i;
        if (z) {
            getNotificationCenter().k(ex7.h0, new Object[0]);
        }
        if (gj3.B(j)) {
            return;
        }
        SharedPreferences d = getAccountInstance().d();
        ?? tLMethod = new TLMethod();
        tLMethod.settings = new TLObject();
        String p = p(j, j2, false);
        h8c h8cVar = tLMethod.settings;
        h8cVar.flags |= 1;
        h8cVar.show_previews = d.getBoolean("content_preview_" + p, true);
        h8c h8cVar2 = tLMethod.settings;
        h8cVar2.flags = h8cVar2.flags | 2;
        h8cVar2.silent = d.getBoolean("silent_" + p, false);
        if (d.contains("stories_" + p)) {
            h8c h8cVar3 = tLMethod.settings;
            h8cVar3.flags |= 64;
            h8cVar3.stories_muted = !d.getBoolean("stories_" + p, true);
        }
        int i2 = d.getInt("notify2_" + p(j, j2, false), -1);
        if (i2 != -1) {
            h8c h8cVar4 = tLMethod.settings;
            h8cVar4.flags |= 4;
            if (i2 == 3) {
                h8cVar4.mute_until = d.getInt("notifyuntil_" + p(j, j2, false), 0);
            } else {
                if (i2 != 2) {
                    i = 0;
                } else {
                    i = Integer.MAX_VALUE;
                }
                h8cVar4.mute_until = i;
            }
        }
        long j3 = d.getLong("sound_document_id_" + p(j, j2, false), 0L);
        String string = d.getString("sound_path_" + p(j, j2, false), null);
        h8c h8cVar5 = tLMethod.settings;
        h8cVar5.flags = h8cVar5.flags | 8;
        if (j3 != 0) {
            ?? tLObject = new TLObject();
            tLObject.id = j3;
            tLMethod.settings.sound = tLObject;
        } else if (string != null) {
            if (string.equalsIgnoreCase("NoSound")) {
                tLMethod.settings.sound = new TLObject();
            } else {
                ?? tLObject2 = new TLObject();
                tLObject2.title = d.getString("sound_" + p(j, j2, false), null);
                tLObject2.data = string;
                tLMethod.settings.sound = tLObject2;
            }
        } else {
            h8cVar5.sound = new TLObject();
        }
        if (j2 != 0 && j != getUserConfig().e()) {
            ?? tLObject3 = new TLObject();
            tLObject3.peer = getMessagesController().n1(j);
            tLObject3.top_msg_id = (int) j2;
            tLMethod.peer = tLObject3;
            dz7Var = this;
        } else {
            dz7Var = this;
            int i3 = dz7Var.currentAccount;
            if (j < 0 && qe2.Y(mk7.w1(i3).O0(Long.valueOf(-j)))) {
                ?? tLObject4 = new TLObject();
                tLObject4.community = dz7Var.getMessagesController().j1(-j);
                tLMethod.peer = tLObject4;
            } else {
                ?? tLObject5 = new TLObject();
                tLObject5.peer = dz7Var.getMessagesController().n1(j);
                tLMethod.peer = tLObject5;
            }
        }
        dz7Var.getConnectionsManager().sendRequest(tLMethod, new bg1((byte) 2));
    }

    public final java.lang.String d(defpackage.rx7 r18, long r19, java.lang.String r21, defpackage.k2d r22, defpackage.bxb r23, defpackage.gh8 r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.d(rx7, long, java.lang.String, k2d, bxb, gh8, boolean):java.lang.String");
    }

    public final void d0() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            for (Pair pair : ((cz7) arrayList.get(i)).c.values()) {
                j = Math.min(j, ((Long) pair.second).longValue());
            }
            i++;
        }
        js3 js3Var = o0;
        ry7 ry7Var = this.m0;
        js3Var.a(ry7Var);
        long currentTimeMillis = j - System.currentTimeMillis();
        if (j != Long.MAX_VALUE) {
            js3Var.c(ry7Var, Math.max(0L, currentTimeMillis));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.a2) {
            o0.b(new lv7(this, (String) objArr[0], (byte) 8));
        }
    }

    public final java.lang.String e0(long r45, long r47, java.lang.String r49, long[] r50, int r51, android.net.Uri r52, int r53, boolean r54, boolean r55, boolean r56, int r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.e0(long, long, java.lang.String, long[], int, android.net.Uri, int, boolean, boolean, boolean, int):java.lang.String");
    }

    public final void f(long j, long j2) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new sy7(this, j, j2, (byte) 1));
    }

    public final void g(int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new xy7(this, i, (byte) 8));
    }

    public final void h(int i) {
        String str;
        String str2;
        String str3;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                if (i == 2) {
                    str = "channels";
                } else if (i == 0) {
                    str = "groups";
                } else if (i == 3) {
                    str = "stories";
                } else if (i != 4 && i != 5) {
                    str = "private";
                } else {
                    str = "reactions";
                }
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel global internal ".concat(string));
                    }
                }
                if (i == 2) {
                    str2 = "channels_ia";
                } else if (i == 0) {
                    str2 = "groups_ia";
                } else if (i == 3) {
                    str2 = "stories_ia";
                } else if (i != 4 && i != 5) {
                    str2 = "private_ia";
                } else {
                    str2 = "reactions_ia";
                }
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel global internal ".concat(string2));
                    }
                }
                if (i == 2) {
                    str3 = "overwrite_channel";
                } else if (i == 0) {
                    str3 = "overwrite_group";
                } else if (i == 3) {
                    str3 = "overwrite_stories";
                } else if (i != 4 && i != 5) {
                    str3 = "overwrite_private";
                } else {
                    str3 = "overwrite_reactions";
                }
                edit.remove(str3);
                edit.commit();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
    }

    public final void i(long j, long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                String str = "org.telegram.key" + j;
                if (j2 != 0) {
                    str = str + ".topic" + j2;
                }
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel internal ".concat(string));
                    }
                }
                String str2 = "org.telegram.keyia" + j;
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel internal ".concat(string2));
                    }
                }
                edit.commit();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
    }

    public final void j() {
        sp6 sp6Var = this.h;
        ug4.b("NotificationsController dismissNotification");
        try {
            p0.b(this.h0, null);
            this.a.clear();
            this.c.b();
            this.n.b();
            for (int i = 0; i < sp6Var.m(); i++) {
                if (!this.y.contains(Long.valueOf(sp6Var.j(i)))) {
                    p0.b(((Integer) sp6Var.n(i)).intValue(), null);
                }
            }
            sp6Var.b();
            nm.h3(new ln6((byte) 10));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final int o(long j, long j2) {
        int c = this.k0.c(-1, j, j2, "notify2_");
        if (c == 3 && this.k0.c(0, j, j2, "notifyuntil_") >= getConnectionsManager().getCurrentTime()) {
            return 2;
        }
        return c;
    }

    public final java.lang.String q(defpackage.dc7 r31, java.lang.String[] r32, boolean[] r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.q(dc7, java.lang.String[], boolean[]):java.lang.String");
    }

    public final java.lang.String r(defpackage.dc7 r30, boolean[] r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.r(dc7, boolean[]):java.lang.String");
    }

    public final String s(bxb bxbVar) {
        if (bxbVar == null) {
            return null;
        }
        if (bxbVar.monoforum) {
            return lt4.i(this.currentAccount, bxbVar, false);
        }
        return bxbVar.title;
    }

    public final int t() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (t9f.h(i2).o() && (apa.M0 || t9f.w0 == i2)) {
                dz7 n = n(i2);
                if (n.V) {
                    boolean z = n.X;
                    boolean z2 = n.W;
                    if (z) {
                        if (z2) {
                            try {
                                ArrayList arrayList = new ArrayList(mk7.w1(i2).y);
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    g0c g0cVar = (g0c) arrayList.get(i3);
                                    if (g0cVar != null && gj3.y(g0cVar.id)) {
                                        bxb O0 = getMessagesController().O0(Long.valueOf(-g0cVar.id));
                                        if (!qe2.r0(O0)) {
                                            if (qe2.Y(O0)) {
                                            }
                                        }
                                    }
                                    if (g0cVar != null) {
                                        i += mk7.w1(i2).X0(g0cVar);
                                    }
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        } else {
                            i += n.M;
                        }
                    } else if (z2) {
                        try {
                            int size2 = mk7.w1(i2).y.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                g0c g0cVar2 = (g0c) mk7.w1(i2).y.get(i4);
                                if (gj3.y(g0cVar2.id)) {
                                    bxb O02 = getMessagesController().O0(Long.valueOf(-g0cVar2.id));
                                    if (!qe2.r0(O02)) {
                                        if (qe2.Y(O02)) {
                                        }
                                    }
                                }
                                if (mk7.w1(i2).X0(g0cVar2) != 0) {
                                    i++;
                                }
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, false);
                        }
                    } else {
                        i += n.f.m();
                    }
                }
            }
        }
        return i;
    }

    public final boolean u() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return false;
            }
            dc7 dc7Var = (dc7) arrayList.get(i);
            long E0 = dc7.E0(dc7Var.k);
            if (!dc7Var.I) {
                TLRPC.Message message = dc7Var.k;
                if ((!message.mentioned || !(message.action instanceof hgc)) && !gj3.B(E0) && ((dc7Var.k.peer_id.channel_id == 0 || dc7Var.N4()) && E0 != 489000 && E0 != 489001)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean v(int i) {
        if (i == 4) {
            return getAccountInstance().d().getBoolean("EnableReactionsMessages", true);
        }
        if (i == 5) {
            return getAccountInstance().d().getBoolean("EnableReactionsStories", true);
        }
        if (i == 3) {
            return getAccountInstance().d().getBoolean("EnableAllStories", true);
        }
        if (getAccountInstance().d().getInt(k(i), 0) < getConnectionsManager().getCurrentTime()) {
            return true;
        }
        return false;
    }

    public final boolean w(long j) {
        return x(j, null, false, false);
    }

    public final boolean x(long r1, java.lang.Boolean r3, boolean r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dz7.x(long, java.lang.Boolean, boolean, boolean):boolean");
    }

    public final void z() {
        PowerManager.WakeLock wakeLock = this.Z;
        p0.b(this.currentAccount, "wallet_tonconnect");
        this.J = 0L;
        this.K = 0L;
        this.M = 0;
        this.N = 0;
        this.a.clear();
        this.c.b();
        this.d.b();
        this.f.b();
        this.h.b();
        this.n.b();
        this.y.clear();
        this.b.clear();
        this.O = false;
        this.R = 0;
        try {
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        j();
        S(t());
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        edit.clear();
        edit.commit();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                q0.deleteNotificationChannelGroup("channels" + this.currentAccount);
                q0.deleteNotificationChannelGroup("groups" + this.currentAccount);
                q0.deleteNotificationChannelGroup("private" + this.currentAccount);
                q0.deleteNotificationChannelGroup("stories" + this.currentAccount);
                q0.deleteNotificationChannelGroup("other" + this.currentAccount);
                String str = this.currentAccount + "channel";
                List<NotificationChannel> notificationChannels = q0.getNotificationChannels();
                int size = notificationChannels.size();
                for (int i = 0; i < size; i++) {
                    String id = dn7.f(notificationChannels.get(i)).getId();
                    if (id.startsWith(str)) {
                        try {
                            q0.deleteNotificationChannel(id);
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        if (z21.a) {
                            ug4.b("delete channel cleanup " + id);
                        }
                    }
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
    }
}
