package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.HashSet;
import java.util.Locale;
public final class ude implements OnSuccessListener, ncd, OnCompleteListener {
    public Object a;

    public ude(Object obj) {
        this.a = obj;
    }

    @Override
    public final void b(Bitmap bitmap) {
        mf6 mf6Var = xnf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) uv6.d(f, 9.0f, 16.0f, 0.5f);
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
        ((xnf) this.a).e(0, bitmap2);
    }

    @Override
    public final void onComplete(Task task) {
        od1.h((od1) ((hdd) this.a).c, "launchApplication", task);
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        wcf wcfVar;
        y8f b2;
        kd1 kd1Var = (kd1) this.a;
        Bundle bundle = (Bundle) obj;
        if (tde.j) {
            Context context = kd1Var.a;
            mb4 mb4Var = kd1Var.f;
            tde tdeVar = new tde(context, mb4Var, kd1Var.c, kd1Var.j, kd1Var.g);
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
            String o = me4.o(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            tdeVar.h = b;
            y7c.b(context);
            tdeVar.g = y7c.a().c(r51.e).a("CAST_SENDER_SDK", new w34("proto"), cdf.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                tdeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                lmb b3 = mmb.b();
                b3.a = new gh9(mb4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new j94[]{wld.c};
                b3.b = false;
                b3.d = (char) 8426;
                mb4Var.e(0, b3.a()).addOnSuccessListener(new vnf(tdeVar, packageName, i, sharedPreferences));
            }
            if (z) {
                vye.h(sharedPreferences);
                mf6 mf6Var = wcf.i;
                synchronized (wcf.class) {
                    wcfVar = wcf.k;
                    if (wcfVar == null) {
                        wcfVar = new wcf(sharedPreferences, tdeVar, packageName);
                        wcf.k = wcfVar;
                    }
                }
                String str = wcfVar.c;
                SharedPreferences sharedPreferences2 = wcfVar.b;
                HashSet hashSet = wcfVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = wcfVar.g;
                hashSet2.clear();
                wcfVar.h = 0L;
                String str2 = wcf.j;
                if (str2.equals(string) && str.equals(string2)) {
                    wcfVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                y8f b4 = wcf.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = wcf.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    wcfVar.c(hashSet3);
                    wcfVar.e.post(wcfVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    wcfVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                wcf.a(y8f.CAST_CONTEXT);
            }
        }
    }
}
