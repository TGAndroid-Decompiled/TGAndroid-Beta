package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class i6f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            q2c.a(view, charSequence);
            return;
        }
        s2c s2cVar = s2c.w;
        if (s2cVar != null && s2cVar.a == view) {
            s2c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            s2c s2cVar2 = s2c.x;
            if (s2cVar2 != null && s2cVar2.a == view) {
                s2cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new s2c(view, charSequence);
    }
}
