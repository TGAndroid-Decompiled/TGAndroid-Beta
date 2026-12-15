package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class iw7 {
    public final CharSequence a;
    public final long b;
    public final of8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public iw7(CharSequence charSequence, long j, of8 of8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = of8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iw7 iw7Var = (iw7) arrayList.get(i);
            of8 of8Var = iw7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = iw7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", iw7Var.b);
            bundle.putCharSequence("sender", of8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", hw7.a(gp.G(of8Var)));
            } else {
                bundle.putBundle("person", of8Var.b());
            }
            String str = iw7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = iw7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", iw7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        of8 of8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = hw7.b(charSequence, j, gp.G(of8Var));
        } else {
            a = gw7.a(charSequence, j, of8Var.a);
        }
        String str = this.e;
        if (str != null) {
            gw7.b(a, str, this.f);
        }
        return a;
    }
}
