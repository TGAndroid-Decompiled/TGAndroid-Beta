package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
public final class h3g implements te, gn3 {
    public final m3g a;

    public h3g(m3g m3gVar) {
        this.a = m3gVar;
    }

    @Override
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        m3g m3gVar = this.a;
        ArrayList arrayList2 = m3gVar.s;
        if (!m3gVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hn3 hn3Var = (hn3) obj;
                TLObject tLObject = hn3Var.a;
                if ((tLObject instanceof s8d) && m3g.l0((s8d) tLObject)) {
                    arrayList2.add((s8d) hn3Var.a);
                }
            }
            za zaVar = m3gVar.a;
            if (zaVar != null) {
                zaVar.j3.O(true);
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        m3g m3gVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            m3gVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
