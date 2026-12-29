package defpackage;

import android.text.TextUtils;
public final class e61 {
    public eub a;

    public final boolean equals(Object obj) {
        eub eubVar = this.a;
        if (this == obj) {
            return true;
        }
        if (obj != null && e61.class == obj.getClass()) {
            eub eubVar2 = ((e61) obj).a;
            if (eubVar.views == eubVar2.views && TextUtils.equals(eubVar.link, eubVar2.link) && TextUtils.equals(eubVar.title, eubVar2.title) && TextUtils.equals(eubVar.message, eubVar2.message) && zz6.N(eubVar.entities, eubVar2.entities)) {
                return true;
            }
        }
        return false;
    }
}
