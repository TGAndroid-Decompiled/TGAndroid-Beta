package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class jua implements mfc {
    public final byte a;
    public final sxa b;

    public jua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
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
                kfc kfcVar = (kfc) obj2;
                Runnable runnable = (Runnable) obj3;
                sxa sxaVar = this.b;
                fg9 fg9Var = sxaVar.R2;
                if (fg9Var != null) {
                    fg9Var.b();
                    sxaVar.R2 = null;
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
                ConnectionsManager.getInstance(sxaVar.a).sendRequestTyped(craftstargift, new lc((byte) 0), new nv0(sxaVar, kfcVar, arrayList, runnable, (byte) 14));
                return;
        }
    }
}
