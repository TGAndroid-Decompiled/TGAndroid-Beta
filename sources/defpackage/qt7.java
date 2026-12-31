package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class qt7 {
    public final CharSequence a;
    public final long b;
    public final kc8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public qt7(CharSequence charSequence, long j, kc8 kc8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = kc8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qt7 qt7Var = (qt7) arrayList.get(i);
            kc8 kc8Var = qt7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = qt7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", qt7Var.b);
            bundle.putCharSequence("sender", kc8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", pt7.a(up.I(kc8Var)));
            } else {
                bundle.putBundle("person", kc8Var.b());
            }
            String str = qt7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = qt7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", qt7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        kc8 kc8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = pt7.b(charSequence, j, up.I(kc8Var));
        } else {
            a = ot7.a(charSequence, j, kc8Var.a);
        }
        String str = this.e;
        if (str != null) {
            ot7.b(a, str, this.f);
        }
        return a;
    }
}
