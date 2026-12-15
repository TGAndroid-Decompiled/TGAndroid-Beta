package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class mw7 {
    public final CharSequence a;
    public final long b;
    public final sf8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public mw7(CharSequence charSequence, long j, sf8 sf8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = sf8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mw7 mw7Var = (mw7) arrayList.get(i);
            sf8 sf8Var = mw7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = mw7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", mw7Var.b);
            bundle.putCharSequence("sender", sf8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", lw7.a(gp.G(sf8Var)));
            } else {
                bundle.putBundle("person", sf8Var.b());
            }
            String str = mw7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = mw7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", mw7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        sf8 sf8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = lw7.b(charSequence, j, gp.G(sf8Var));
        } else {
            a = kw7.a(charSequence, j, sf8Var.a);
        }
        String str = this.e;
        if (str != null) {
            kw7.b(a, str, this.f);
        }
        return a;
    }
}
