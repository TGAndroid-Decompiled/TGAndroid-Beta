package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class a0b implements blc {
    public final byte a;
    public final h3b b;

    public a0b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.q2((View) obj2, (CharSequence) obj, booleanValue);
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                zkc zkcVar = (zkc) obj2;
                Runnable runnable = (Runnable) obj3;
                h3b h3bVar = this.b;
                hl9 hl9Var = h3bVar.O2;
                if (hl9Var != null) {
                    hl9Var.b();
                    h3bVar.O2 = null;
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
                ConnectionsManager.getInstance(h3bVar.a).sendRequestTyped(craftstargift, new tc((byte) 0), new wv0(h3bVar, zkcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
