package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class p28 {
    public final CharSequence a;
    public final long b;
    public final km8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public p28(CharSequence charSequence, long j, km8 km8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = km8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p28 p28Var = (p28) arrayList.get(i);
            km8 km8Var = p28Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = p28Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", p28Var.b);
            bundle.putCharSequence("sender", km8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", o28.a(hp.G(km8Var)));
            } else {
                bundle.putBundle("person", km8Var.b());
            }
            String str = p28Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = p28Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", p28Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        km8 km8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = o28.b(charSequence, j, hp.G(km8Var));
        } else {
            a = n28.a(charSequence, j, km8Var.a);
        }
        String str = this.e;
        if (str != null) {
            n28.b(a, str, this.f);
        }
        return a;
    }
}
