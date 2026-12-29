package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
public final class tjg implements cka, s9, OnSuccessListener, dbg, OnCompleteListener {
    public Object a;

    public tjg(Object obj) {
        this.a = obj;
    }

    @Override
    public final void B(aja ajaVar) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void C(aja ajaVar, boolean z) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void D(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void T(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void a(Bitmap bitmap) {
        zl6 zl6Var = emi.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) zt6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((emi) this.a).e(0, bitmap2);
    }

    @Override
    public final void g(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
        zl6 zl6Var = xjg.i;
        zl6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        xjg xjgVar = (xjg) this.a;
        byte b = xjgVar.e;
        if (b == 0) {
            zl6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (xjgVar.h == null) {
            zl6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            zl6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), xjgVar.h);
            Iterator it = new HashSet(xjgVar.b).iterator();
            while (it.hasNext()) {
                tsh tshVar = (tsh) it.next();
                byte b2 = xjgVar.e;
                switch (tshVar.a) {
                    case 0:
                        zxh.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        zxh zxhVar = (zxh) tshVar.b;
                        zxhVar.c();
                        s9i b3 = zxhVar.c.b(zxhVar.g);
                        g9i m = h9i.m(b3.d());
                        m.c();
                        h9i.v((h9i) m.b, b2);
                        b3.e((h9i) m.a());
                        zxhVar.a.a((u9i) b3.a(), 231);
                        zxhVar.i = false;
                        zxhVar.g = null;
                        break;
                }
            }
        }
        if (xjgVar.e == 2) {
            return;
        }
        xjgVar.c();
    }

    @Override
    public final void k(aja ajaVar) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void n0(aja ajaVar, String str) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void o0(aja ajaVar, String str) {
        z07 z07Var;
        df1 df1Var = (df1) ajaVar;
        zl6 zl6Var = xjg.i;
        xjg xjgVar = (xjg) this.a;
        zl6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(xjgVar.e));
        if (xjgVar.a.H && xjgVar.e == 2) {
            if (xjgVar.h == null) {
                zl6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                sj9 a = xjgVar.a();
                if (a == null) {
                    zl6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    zl6Var.b("resume SessionState to current session", new Object[0]);
                    hka hkaVar = xjgVar.h;
                    if (hkaVar != null && (z07Var = hkaVar.a) != null) {
                        sj9.k.b("resume SessionState", new Object[0]);
                        ryh.e("Must be called from the main thread.");
                        if (!a.w()) {
                            sj9.t();
                        } else {
                            sj9.x(new rfg(a, z07Var, (byte) 1));
                        }
                    }
                }
            }
        }
        xjgVar.c();
    }

    @Override
    public final void onComplete(Task task) {
        df1.h((df1) ((xbg) this.a).c, "launchApplication", task);
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        dbi dbiVar;
        f7i b2;
        ze1 ze1Var = (ze1) this.a;
        Bundle bundle = (Bundle) obj;
        if (dch.j) {
            Context context = ze1Var.a;
            if4 if4Var = ze1Var.f;
            dch dchVar = new dch(context, if4Var, ze1Var.c, ze1Var.j, ze1Var.g);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE")) {
                i = bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0);
            } else if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (z) {
                    i = 0;
                    z = true;
                } else {
                    return;
                }
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String q = sh4.q(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            dchVar.h = b;
            h4f.b(context);
            dchVar.g = h4f.a().c(k71.e).a("CAST_SENDER_SDK", new w64("proto"), wki.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                dchVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                the b3 = uhe.b();
                b3.a = new kpf(if4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new tc4[]{pkg.c};
                b3.b = false;
                b3.d = (char) 8426;
                Task e = if4Var.e(0, b3.a());
                ?? obj2 = new Object();
                obj2.b = dchVar;
                obj2.c = packageName;
                obj2.a = i;
                obj2.d = sharedPreferences;
                e.addOnSuccessListener(obj2);
            }
            if (z) {
                ryh.h(sharedPreferences);
                zl6 zl6Var = dbi.i;
                synchronized (dbi.class) {
                    dbiVar = dbi.k;
                    if (dbiVar == null) {
                        dbiVar = new dbi(sharedPreferences, dchVar, packageName);
                        dbi.k = dbiVar;
                    }
                }
                String str = dbiVar.c;
                SharedPreferences sharedPreferences2 = dbiVar.b;
                HashSet hashSet = dbiVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = dbiVar.g;
                hashSet2.clear();
                dbiVar.h = 0L;
                String str2 = dbi.j;
                if (str2.equals(string) && str.equals(string2)) {
                    dbiVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                f7i b4 = dbi.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = dbi.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    dbiVar.c(hashSet3);
                    dbiVar.e.post(dbiVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    dbiVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                dbi.a(f7i.CAST_CONTEXT);
            }
        }
    }

    @Override
    public final void s(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void v(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        r9 r9Var = (r9) obj;
        Intent intent = r9Var.b;
        int i = xmg.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = r9Var.a;
        if (i2 != -1 || i != 0) {
            xmg.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }
}
