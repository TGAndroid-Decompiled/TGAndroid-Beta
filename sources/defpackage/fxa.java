package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class fxa implements kic {
    public final byte a;
    public final p0b b;

    public fxa(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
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
                iic iicVar = (iic) obj2;
                Runnable runnable = (Runnable) obj3;
                p0b p0bVar = this.b;
                vi9 vi9Var = p0bVar.N2;
                if (vi9Var != null) {
                    vi9Var.b();
                    p0bVar.N2 = null;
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
                ConnectionsManager.getInstance(p0bVar.a).sendRequestTyped(craftstargift, new pc((byte) 0), new lv0(p0bVar, iicVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
