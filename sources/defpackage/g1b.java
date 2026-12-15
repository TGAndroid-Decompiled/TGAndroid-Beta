package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class g1b implements smc {
    public final byte a;
    public final s4b b;

    public g1b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.r2((View) obj2, (CharSequence) obj, booleanValue);
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                qmc qmcVar = (qmc) obj2;
                Runnable runnable = (Runnable) obj3;
                s4b s4bVar = this.b;
                fm9 fm9Var = s4bVar.R2;
                if (fm9Var != null) {
                    fm9Var.b();
                    s4bVar.R2 = null;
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
                ConnectionsManager.getInstance(s4bVar.a).sendRequestTyped(craftstargift, new tc((byte) 0), new wv0(s4bVar, qmcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
