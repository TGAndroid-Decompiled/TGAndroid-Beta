package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class is7 {
    public final CharSequence a;
    public final long b;
    public final lb8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public is7(CharSequence charSequence, long j, lb8 lb8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = lb8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            is7 is7Var = (is7) arrayList.get(i);
            lb8 lb8Var = is7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = is7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", is7Var.b);
            bundle.putCharSequence("sender", lb8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", hs7.a(fo.G(lb8Var)));
            } else {
                bundle.putBundle("person", lb8Var.b());
            }
            String str = is7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = is7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", is7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        lb8 lb8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = hs7.b(charSequence, j, fo.G(lb8Var));
        } else {
            a = gs7.a(charSequence, j, lb8Var.a);
        }
        String str = this.e;
        if (str != null) {
            gs7.b(a, str, this.f);
        }
        return a;
    }
}
