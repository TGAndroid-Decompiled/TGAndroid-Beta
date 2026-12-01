package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class f6f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            n2c.a(view, charSequence);
            return;
        }
        p2c p2cVar = p2c.w;
        if (p2cVar != null && p2cVar.a == view) {
            p2c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            p2c p2cVar2 = p2c.x;
            if (p2cVar2 != null && p2cVar2.a == view) {
                p2cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new p2c(view, charSequence);
    }
}
