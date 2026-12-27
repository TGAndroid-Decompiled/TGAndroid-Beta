package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class r9h {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            o1e.a(view, charSequence);
            return;
        }
        q1e q1eVar = q1e.w;
        if (q1eVar != null && q1eVar.a == view) {
            q1e.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            q1e q1eVar2 = q1e.x;
            if (q1eVar2 != null && q1eVar2.a == view) {
                q1eVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new q1e(view, charSequence);
    }
}
