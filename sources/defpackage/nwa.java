package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class nwa implements qhc {
    public final byte a;
    public final xza b;

    public nwa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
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
                ohc ohcVar = (ohc) obj2;
                Runnable runnable = (Runnable) obj3;
                xza xzaVar = this.b;
                gi9 gi9Var = xzaVar.N2;
                if (gi9Var != null) {
                    gi9Var.b();
                    xzaVar.N2 = null;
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
                ConnectionsManager.getInstance(xzaVar.a).sendRequestTyped(craftstargift, new hc((byte) 0), new zu0(xzaVar, ohcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
