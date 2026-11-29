package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class iq7 {
    public final CharSequence a;
    public final long b;
    public final k98 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public iq7(CharSequence charSequence, long j, k98 k98Var) {
        this.a = charSequence;
        this.b = j;
        this.c = k98Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iq7 iq7Var = (iq7) arrayList.get(i);
            k98 k98Var = iq7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = iq7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", iq7Var.b);
            bundle.putCharSequence("sender", k98Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", hq7.a(gp.G(k98Var)));
            } else {
                bundle.putBundle("person", k98Var.b());
            }
            String str = iq7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = iq7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", iq7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        k98 k98Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = hq7.b(charSequence, j, gp.G(k98Var));
        } else {
            a = gq7.a(charSequence, j, k98Var.a);
        }
        String str = this.e;
        if (str != null) {
            gq7.b(a, str, this.f);
        }
        return a;
    }
}
