package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class dza implements hkc {
    public final byte a;
    public final m2b b;

    public dza(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.p2((View) obj2, (CharSequence) obj, booleanValue);
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                fkc fkcVar = (fkc) obj2;
                Runnable runnable = (Runnable) obj3;
                m2b m2bVar = this.b;
                nk9 nk9Var = m2bVar.N2;
                if (nk9Var != null) {
                    nk9Var.b();
                    m2bVar.N2 = null;
                }
                TL_stars.craftStarGift craftstargift = new TL_stars.craftStarGift();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = ((TL_stars.StarGift) obj4).slug;
                    craftstargift.stargift.add(tL_inputSavedStarGiftSlug);
                }
                ConnectionsManager.getInstance(m2bVar.a).sendRequestTyped(craftstargift, new sc((byte) 0), new rv0(m2bVar, fkcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
