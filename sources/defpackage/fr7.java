package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class fr7 {
    public final CharSequence a;
    public final long b;
    public final ga8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public fr7(CharSequence charSequence, long j, ga8 ga8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = ga8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            fr7 fr7Var = (fr7) arrayList.get(i);
            ga8 ga8Var = fr7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = fr7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", fr7Var.b);
            bundle.putCharSequence("sender", ga8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", er7.a(go.G(ga8Var)));
            } else {
                bundle.putBundle("person", ga8Var.b());
            }
            String str = fr7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = fr7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", fr7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        ga8 ga8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = er7.b(charSequence, j, go.G(ga8Var));
        } else {
            a = dr7.a(charSequence, j, ga8Var.a);
        }
        String str = this.e;
        if (str != null) {
            dr7.b(a, str, this.f);
        }
        return a;
    }
}
