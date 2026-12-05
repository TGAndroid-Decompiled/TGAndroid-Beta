package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class uya implements akc {
    public final byte a;
    public final d2b b;

    public uya(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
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
                yjc yjcVar = (yjc) obj2;
                Runnable runnable = (Runnable) obj3;
                d2b d2bVar = this.b;
                ck9 ck9Var = d2bVar.N2;
                if (ck9Var != null) {
                    ck9Var.b();
                    d2bVar.N2 = null;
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
                ConnectionsManager.getInstance(d2bVar.a).sendRequestTyped(craftstargift, new qc((byte) 0), new mv0(d2bVar, yjcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
