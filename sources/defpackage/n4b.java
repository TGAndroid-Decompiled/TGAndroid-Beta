package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class n4b {
    public s8d a;
    public String b;

    public static s8d a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s8d s8dVar = (s8d) obj;
            if (s8dVar.id == j) {
                return s8dVar;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        gg7.w1(zhf.w0).n4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void c(final defpackage.lqb r17, final defpackage.t4b r18, final defpackage.bf[] r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4b.c(lqb, t4b, bf[], boolean):void");
    }
}
