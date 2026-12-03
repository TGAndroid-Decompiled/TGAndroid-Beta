package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class h7f {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            k3c.a(view, charSequence);
            return;
        }
        m3c m3cVar = m3c.w;
        if (m3cVar != null && m3cVar.a == view) {
            m3c.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            m3c m3cVar2 = m3c.x;
            if (m3cVar2 != null && m3cVar2.a == view) {
                m3cVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new m3c(view, charSequence);
    }
}
