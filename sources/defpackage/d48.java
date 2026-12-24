package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class d48 {
    public final CharSequence a;
    public final long b;
    public final wn8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public d48(CharSequence charSequence, long j, wn8 wn8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = wn8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d48 d48Var = (d48) arrayList.get(i);
            wn8 wn8Var = d48Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = d48Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", d48Var.b);
            bundle.putCharSequence("sender", wn8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", c48.a(hq.G(wn8Var)));
            } else {
                bundle.putBundle("person", wn8Var.b());
            }
            String str = d48Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = d48Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", d48Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        wn8 wn8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = c48.b(charSequence, j, hq.G(wn8Var));
        } else {
            a = b48.a(charSequence, j, wn8Var.a);
        }
        String str = this.e;
        if (str != null) {
            b48.b(a, str, this.f);
        }
        return a;
    }
}
