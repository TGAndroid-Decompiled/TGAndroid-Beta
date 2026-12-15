package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class gcf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            n7c.a(view, charSequence);
            return;
        }
        p7c p7cVar = p7c.w;
        if (p7cVar != null && p7cVar.a == view) {
            p7c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            p7c p7cVar2 = p7c.x;
            if (p7cVar2 != null && p7cVar2.a == view) {
                p7cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new p7c(view, charSequence);
    }
}
