package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class lu7 {
    public final CharSequence a;
    public final long b;
    public final jd8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public lu7(CharSequence charSequence, long j, jd8 jd8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = jd8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lu7 lu7Var = (lu7) arrayList.get(i);
            jd8 jd8Var = lu7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = lu7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", lu7Var.b);
            bundle.putCharSequence("sender", jd8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", ku7.a(to.G(jd8Var)));
            } else {
                bundle.putBundle("person", jd8Var.b());
            }
            String str = lu7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = lu7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", lu7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        jd8 jd8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = ku7.b(charSequence, j, to.G(jd8Var));
        } else {
            a = ju7.a(charSequence, j, jd8Var.a);
        }
        String str = this.e;
        if (str != null) {
            ju7.b(a, str, this.f);
        }
        return a;
    }
}
