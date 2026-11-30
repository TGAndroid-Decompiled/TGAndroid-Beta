package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class iva implements igc {
    public final byte a;
    public final sya b;

    public iva(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                this.b.v2((View) obj2, (CharSequence) obj, booleanValue);
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                ggc ggcVar = (ggc) obj2;
                Runnable runnable = (Runnable) obj3;
                sya syaVar = this.b;
                ch9 ch9Var = syaVar.R2;
                if (ch9Var != null) {
                    ch9Var.b();
                    syaVar.R2 = null;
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
                ConnectionsManager.getInstance(syaVar.a).sendRequestTyped(craftstargift, new ic((byte) 0), new nu0(syaVar, ggcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
