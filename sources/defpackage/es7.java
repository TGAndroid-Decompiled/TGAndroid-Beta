package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class es7 {
    public final CharSequence a;
    public final long b;
    public final hb8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public es7(CharSequence charSequence, long j, hb8 hb8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = hb8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            es7 es7Var = (es7) arrayList.get(i);
            hb8 hb8Var = es7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = es7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", es7Var.b);
            bundle.putCharSequence("sender", hb8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", ds7.a(fo.G(hb8Var)));
            } else {
                bundle.putBundle("person", hb8Var.b());
            }
            String str = es7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = es7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", es7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        hb8 hb8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = ds7.b(charSequence, j, fo.G(hb8Var));
        } else {
            a = cs7.a(charSequence, j, hb8Var.a);
        }
        String str = this.e;
        if (str != null) {
            cs7.b(a, str, this.f);
        }
        return a;
    }
}
