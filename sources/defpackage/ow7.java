package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class ow7 {
    public final CharSequence a;
    public final long b;
    public final uf8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public ow7(CharSequence charSequence, long j, uf8 uf8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = uf8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ow7 ow7Var = (ow7) arrayList.get(i);
            uf8 uf8Var = ow7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = ow7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", ow7Var.b);
            bundle.putCharSequence("sender", uf8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", nw7.a(gp.G(uf8Var)));
            } else {
                bundle.putBundle("person", uf8Var.b());
            }
            String str = ow7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = ow7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", ow7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        uf8 uf8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = nw7.b(charSequence, j, gp.G(uf8Var));
        } else {
            a = mw7.a(charSequence, j, uf8Var.a);
        }
        String str = this.e;
        if (str != null) {
            mw7.b(a, str, this.f);
        }
        return a;
    }
}
