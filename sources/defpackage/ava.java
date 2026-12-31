package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Wallet.c;
public final class ava implements tjf {
    public final byte a;
    public final zxa b;

    public ava(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                this.b.y2((View) obj2, (CharSequence) obj, ((Boolean) obj3).booleanValue());
                return;
            default:
                ArrayList arrayList = (ArrayList) obj;
                zxa zxaVar = this.b;
                qv0 qv0Var = new qv0(zxaVar, (Runnable) obj3, arrayList, (rjf) obj2, (byte) 23);
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    fwc fwcVar = (fwc) obj4;
                    if ((fwcVar instanceof nxc) && !zxaVar.V2.contains(fwcVar.slug) && (zxaVar.W2.contains(fwcVar.slug) || zxaVar.C2((nxc) fwcVar) || (!TextUtils.isEmpty(fwcVar.gift_address) && c.F(zxaVar.a).D().c(fwcVar.gift_address)))) {
                        arrayList2.add((nxc) fwcVar);
                    }
                }
                if (arrayList2.isEmpty()) {
                    qv0Var.a(Boolean.TRUE);
                    return;
                } else {
                    zxaVar.h2(arrayList2, 0, new av6(new boolean[]{false}, qv0Var, new int[]{arrayList2.size()}, (byte) 13));
                    return;
                }
        }
    }
}
