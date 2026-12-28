package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class t9b {
    public qzc a;
    public String b;

    public static qzc a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qzc qzcVar = (qzc) obj;
            if (qzcVar.id == j) {
                return qzcVar;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        gj7.w1(b6f.w0).p4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void c(final defpackage.vub r17, final defpackage.z9b r18, final defpackage.ze[] r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9b.c(vub, z9b, ze[], boolean):void");
    }
}
