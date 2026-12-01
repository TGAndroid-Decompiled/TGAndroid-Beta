package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class hs7 {
    public final CharSequence a;
    public final long b;
    public final kb8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public hs7(CharSequence charSequence, long j, kb8 kb8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = kb8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hs7 hs7Var = (hs7) arrayList.get(i);
            kb8 kb8Var = hs7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = hs7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", hs7Var.b);
            bundle.putCharSequence("sender", kb8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", gs7.a(fo.G(kb8Var)));
            } else {
                bundle.putBundle("person", kb8Var.b());
            }
            String str = hs7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = hs7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", hs7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        kb8 kb8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = gs7.b(charSequence, j, fo.G(kb8Var));
        } else {
            a = fs7.a(charSequence, j, kb8Var.a);
        }
        String str = this.e;
        if (str != null) {
            fs7.b(a, str, this.f);
        }
        return a;
    }
}
