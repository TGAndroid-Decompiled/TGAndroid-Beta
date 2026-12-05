package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class s9f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            z4c.a(view, charSequence);
            return;
        }
        b5c b5cVar = b5c.w;
        if (b5cVar != null && b5cVar.a == view) {
            b5c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            b5c b5cVar2 = b5c.x;
            if (b5cVar2 != null && b5cVar2.a == view) {
                b5cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new b5c(view, charSequence);
    }
}
