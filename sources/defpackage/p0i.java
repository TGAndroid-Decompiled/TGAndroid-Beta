package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class p0i {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            ose.a(view, charSequence);
            return;
        }
        qse qseVar = qse.w;
        if (qseVar != null && qseVar.a == view) {
            qse.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            qse qseVar2 = qse.x;
            if (qseVar2 != null && qseVar2.a == view) {
                qseVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new qse(view, charSequence);
    }
}
