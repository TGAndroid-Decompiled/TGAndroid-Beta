package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class h1b implements umc {
    public final byte a;
    public final t4b b;

    public h1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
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
                smc smcVar = (smc) obj2;
                Runnable runnable = (Runnable) obj3;
                t4b t4bVar = this.b;
                gm9 gm9Var = t4bVar.R2;
                if (gm9Var != null) {
                    gm9Var.b();
                    t4bVar.R2 = null;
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
                ConnectionsManager.getInstance(t4bVar.a).sendRequestTyped(craftstargift, new tc((byte) 0), new wv0(t4bVar, smcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
