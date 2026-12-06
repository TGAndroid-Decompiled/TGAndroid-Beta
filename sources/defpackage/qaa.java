package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class qaa {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && qaa.class == obj.getClass()) {
                qaa qaaVar = (qaa) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(qaaVar.c)) || Objects.equals(this.c, qaaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != qaaVar.a || this.b != qaaVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
