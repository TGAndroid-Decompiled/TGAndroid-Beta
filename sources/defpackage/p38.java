package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class p38 {
    public final CharSequence a;
    public final long b;
    public final wm8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public p38(CharSequence charSequence, long j, wm8 wm8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = wm8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p38 p38Var = (p38) arrayList.get(i);
            wm8 wm8Var = p38Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = p38Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", p38Var.b);
            bundle.putCharSequence("sender", wm8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", o38.a(hq.G(wm8Var)));
            } else {
                bundle.putBundle("person", wm8Var.b());
            }
            String str = p38Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = p38Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", p38Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        wm8 wm8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = o38.b(charSequence, j, hq.G(wm8Var));
        } else {
            a = n38.a(charSequence, j, wm8Var.a);
        }
        String str = this.e;
        if (str != null) {
            n38.b(a, str, this.f);
        }
        return a;
    }
}
