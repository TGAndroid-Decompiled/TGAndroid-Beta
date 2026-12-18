package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
public abstract class rnf {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            fgc.a(view, charSequence);
            return;
        }
        hgc hgcVar = hgc.w;
        if (hgcVar != null && hgcVar.a == view) {
            hgc.b(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            hgc hgcVar2 = hgc.x;
            if (hgcVar2 != null && hgcVar2.a == view) {
                hgcVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new hgc(view, charSequence);
    }
}
