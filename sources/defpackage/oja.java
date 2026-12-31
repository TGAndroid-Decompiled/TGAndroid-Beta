package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class oja implements te, ui7 {
    public final tla a;
    public final e0d b;

    public oja(tla tlaVar, e0d e0dVar) {
        this.a = tlaVar;
        this.b = e0dVar;
    }

    @Override
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override
    public final void q(bf bfVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        tla tlaVar = this.a;
        e eVar = tlaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, tlaVar.c1);
        j41.b0(eVar).Q(2131624068, 36, rf6.G(1, "StoriesDeleted", new Object[0])).j();
        tlaVar.E(false);
    }
}
