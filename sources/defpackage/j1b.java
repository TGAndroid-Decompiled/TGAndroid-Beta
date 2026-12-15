package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class j1b implements xmc {
    public final byte a;
    public final v4b b;

    public j1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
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
                vmc vmcVar = (vmc) obj2;
                Runnable runnable = (Runnable) obj3;
                v4b v4bVar = this.b;
                im9 im9Var = v4bVar.R2;
                if (im9Var != null) {
                    im9Var.b();
                    v4bVar.R2 = null;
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
                ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(craftstargift, new tc((byte) 0), new wv0(v4bVar, vmcVar, arrayList, runnable, (byte) 15));
                return;
        }
    }
}
