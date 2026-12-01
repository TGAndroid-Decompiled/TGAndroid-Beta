package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tzc implements wm3, ed {
    public final vzc a;

    public tzc(vzc vzcVar) {
        this.a = vzcVar;
    }

    @Override
    public final void a(gl6 gl6Var, ArrayList arrayList) {
        vzc vzcVar = this.a;
        ArrayList arrayList2 = vzcVar.s;
        if (!vzcVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xm3 xm3Var = (xm3) obj;
                TLObject tLObject = xm3Var.a;
                if ((tLObject instanceof TLRPC.User) && vzc.d0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) xm3Var.a);
                }
            }
            va vaVar = vzcVar.a;
            if (vaVar != null) {
                vaVar.g3.O(true);
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        vzc vzcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            vzcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
