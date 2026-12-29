package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class g4i {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            pve.a(view, charSequence);
            return;
        }
        rve rveVar = rve.w;
        if (rveVar != null && rveVar.a == view) {
            rve.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            rve rveVar2 = rve.x;
            if (rveVar2 != null && rveVar2.a == view) {
                rveVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new rve(view, charSequence);
    }
}
