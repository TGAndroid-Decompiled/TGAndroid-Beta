package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class aua implements bfc {
    public final byte a;
    public final kxa b;

    public aua(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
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
                zec zecVar = (zec) obj2;
                Runnable runnable = (Runnable) obj3;
                kxa kxaVar = this.b;
                vf9 vf9Var = kxaVar.R2;
                if (vf9Var != null) {
                    vf9Var.b();
                    kxaVar.R2 = null;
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
                ConnectionsManager.getInstance(kxaVar.a).sendRequestTyped(craftstargift, new hc((byte) 0), new nu0(kxaVar, zecVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
