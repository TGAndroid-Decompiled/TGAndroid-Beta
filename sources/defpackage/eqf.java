package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class eqf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            lic.a(view, charSequence);
            return;
        }
        nic nicVar = nic.w;
        if (nicVar != null && nicVar.a == view) {
            nic.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            nic nicVar2 = nic.x;
            if (nicVar2 != null && nicVar2.a == view) {
                nicVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new nic(view, charSequence);
    }
}
