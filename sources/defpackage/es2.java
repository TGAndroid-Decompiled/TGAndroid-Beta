package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
public final class es2 {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public final transient HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final Bundle g = new Bundle();
    public final ks2 h;

    public es2(ks2 ks2Var) {
        this.h = ks2Var;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        y9 y9Var = (y9) this.e.get(str);
        if (y9Var != null) {
            t9 t9Var = y9Var.a;
            if (this.d.contains(str)) {
                t9Var.j(y9Var.b.a(intent, i2));
                this.d.remove(str);
                return true;
            }
        }
        this.f.remove(str);
        this.g.putParcelable(str, new s9(intent, i2));
        return true;
    }

    public final void b(int i, v9 v9Var, Object obj) {
        u9 u9Var;
        Intent putExtra;
        int i2;
        Bundle bundleExtra;
        byte b = v9Var.a;
        Bundle bundle = null;
        ks2 ks2Var = this.h;
        switch (b) {
            case 0:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                if (strArr.length == 0) {
                    u9Var = new u9(g54.a);
                    break;
                } else {
                    for (String str : strArr) {
                        if (js.b(ks2Var, str) == 0) {
                        }
                    }
                    int b2 = lp6.b(strArr.length);
                    if (b2 < 16) {
                        b2 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(b2);
                    for (String str2 : strArr) {
                        linkedHashMap.put(str2, Boolean.TRUE);
                    }
                    u9Var = new u9(linkedHashMap);
                    break;
                }
            default:
                u9Var = null;
                break;
        }
        if (u9Var != null) {
            new Handler(Looper.getMainLooper()).post(new br(this, i, u9Var, (byte) 1));
            return;
        }
        switch (v9Var.a) {
            case 0:
                String[] strArr2 = (String[]) obj;
                strArr2.getClass();
                putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr2);
                putExtra.getClass();
                break;
            case 1:
                putExtra = (Intent) obj;
                putExtra.getClass();
                break;
            case 2:
                vv5 vv5Var = (vv5) obj;
                vv5Var.getClass();
                putExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", vv5Var);
                putExtra.getClass();
                break;
            default:
                vv5 vv5Var2 = (vv5) obj;
                putExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent = vv5Var2.b;
                if (intent != null && (bundleExtra = intent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    putExtra.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        vv5Var2 = new vv5(vv5Var2.a, null, vv5Var2.c, vv5Var2.d);
                    }
                }
                putExtra.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", vv5Var2);
                if (pt4.K(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + putExtra);
                    break;
                }
                break;
        }
        if (putExtra.getExtras() != null && putExtra.getExtras().getClassLoader() == null) {
            putExtra.setExtrasClassLoader(ks2Var.getClassLoader());
        }
        if (putExtra.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = putExtra.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            putExtra.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(putExtra.getAction())) {
            String[] stringArrayExtra = putExtra.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            p9.v(ks2Var, stringArrayExtra, i);
        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(putExtra.getAction())) {
            vv5 vv5Var3 = (vv5) putExtra.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
                try {
                    ks2Var.startIntentSenderForResult(vv5Var3.a, i2, vv5Var3.b, vv5Var3.c, vv5Var3.d, 0, bundle2);
                } catch (IntentSender.SendIntentException e) {
                    e = e;
                    new Handler(Looper.getMainLooper()).post(new br(this, i2, e, (byte) 2));
                }
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                i2 = i;
            }
        } else {
            ks2Var.startActivityForResult(putExtra, i, bundle2);
        }
    }

    public final x9 c(String str, v9 v9Var, t9 t9Var) {
        d(str);
        this.e.put(str, new y9(t9Var, v9Var));
        HashMap hashMap = this.f;
        if (hashMap.containsKey(str)) {
            Object obj = hashMap.get(str);
            hashMap.remove(str);
            t9Var.j(obj);
        }
        Bundle bundle = this.g;
        s9 s9Var = (s9) bundle.getParcelable(str);
        if (s9Var != null) {
            bundle.remove(str);
            t9Var.j(v9Var.a(s9Var.b, s9Var.a));
        }
        return new x9(this, str, v9Var, (byte) 1);
    }

    public final void d(String str) {
        HashMap hashMap = this.b;
        if (((Integer) hashMap.get(str)) != null) {
            return;
        }
        s3 s3Var = n99.a;
        int nextInt = n99.a.a().nextInt(2147418112);
        while (true) {
            int i = nextInt + 65536;
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap2 = this.a;
            if (hashMap2.containsKey(valueOf)) {
                s3 s3Var2 = n99.a;
                nextInt = n99.a.a().nextInt(2147418112);
            } else {
                hashMap2.put(Integer.valueOf(i), str);
                hashMap.put(str, Integer.valueOf(i));
                return;
            }
        }
    }

    public final void e(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.b.remove(str)) != null) {
            this.a.remove(num);
        }
        this.e.remove(str);
        HashMap hashMap = this.f;
        if (hashMap.containsKey(str)) {
            StringBuilder p = er8.p("Dropping pending result for request ", str, ": ");
            p.append(hashMap.get(str));
            Log.w("ActivityResultRegistry", p.toString());
            hashMap.remove(str);
        }
        Bundle bundle = this.g;
        if (bundle.containsKey(str)) {
            StringBuilder p2 = er8.p("Dropping pending result for request ", str, ": ");
            p2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", p2.toString());
            bundle.remove(str);
        }
        HashMap hashMap2 = this.c;
        z9 z9Var = (z9) hashMap2.get(str);
        if (z9Var != null) {
            ArrayList arrayList = z9Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z9Var.a.b((r76) obj);
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }
}
