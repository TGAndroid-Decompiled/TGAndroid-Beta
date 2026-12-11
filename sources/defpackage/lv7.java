package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class lv7 {
    public final CharSequence a;
    public final long b;
    public final me8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public lv7(CharSequence charSequence, long j, me8 me8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = me8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lv7 lv7Var = (lv7) arrayList.get(i);
            me8 me8Var = lv7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = lv7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", lv7Var.b);
            bundle.putCharSequence("sender", me8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", kv7.a(fp.G(me8Var)));
            } else {
                bundle.putBundle("person", me8Var.b());
            }
            String str = lv7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = lv7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", lv7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        me8 me8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = kv7.b(charSequence, j, fp.G(me8Var));
        } else {
            a = jv7.a(charSequence, j, me8Var.a);
        }
        String str = this.e;
        if (str != null) {
            jv7.b(a, str, this.f);
        }
        return a;
    }
}
