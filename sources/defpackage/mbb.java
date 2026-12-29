package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class mbb {
    public k2d a;
    public String b;

    public static k2d a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k2d k2dVar = (k2d) obj;
            if (k2dVar.id == j) {
                return k2dVar;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        mk7.w1(t9f.w0).n4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void c(final defpackage.dxb r17, final defpackage.sbb r18, final defpackage.ze[] r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mbb.c(dxb, sbb, ze[], boolean):void");
    }
}
