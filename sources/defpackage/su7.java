package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class su7 {
    public final CharSequence a;
    public final long b;
    public final qd8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public su7(CharSequence charSequence, long j, qd8 qd8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = qd8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            su7 su7Var = (su7) arrayList.get(i);
            qd8 qd8Var = su7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = su7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", su7Var.b);
            bundle.putCharSequence("sender", qd8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", ru7.a(yo.G(qd8Var)));
            } else {
                bundle.putBundle("person", qd8Var.b());
            }
            String str = su7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = su7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", su7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        qd8 qd8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = ru7.b(charSequence, j, yo.G(qd8Var));
        } else {
            a = qu7.a(charSequence, j, qd8Var.a);
        }
        String str = this.e;
        if (str != null) {
            qu7.b(a, str, this.f);
        }
        return a;
    }
}
