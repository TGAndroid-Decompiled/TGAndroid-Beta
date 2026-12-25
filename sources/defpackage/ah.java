package defpackage;

import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ah implements DialogInterface.OnCancelListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ah(int i, int[] iArr, mc6 mc6Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = iArr;
        this.d = mc6Var;
    }

    @Override
    public final void onCancel(DialogInterface dialogInterface) {
        int[] iArr;
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                vo1 vo1Var = (vo1) obj;
                for (int i2 : (int[]) obj2) {
                    if (i2 != 0) {
                        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
                    }
                }
                if (vo1Var != null) {
                    vo1Var.run();
                    return;
                }
                return;
            case 1:
                mc6 mc6Var = (mc6) obj;
                String str = LaunchActivity.I1;
                ConnectionsManager.getInstance(i).cancelRequest(((int[]) obj2)[0], true);
                if (mc6Var != null) {
                    mc6Var.run();
                    return;
                }
                return;
            case 2:
                ((cq7) obj2).getConnectionsManager().cancelRequest(i, true);
                ((e) obj).setVisibleDialog(null);
                return;
            default:
                dwc dwcVar = (dwc) obj;
                ((boolean[]) obj2)[0] = true;
                int i3 = dwcVar.b;
                ConnectionsManager.getInstance(i3).cancelRequest(i, true);
                a05 a05Var = dwcVar.c;
                String str2 = dwcVar.d;
                c0 c0Var = new c0(a05Var, i3, (byte) 1);
                TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = str2;
                tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(c0Var, (byte) 2));
                return;
        }
    }

    public ah(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ah(boolean[] zArr, dwc dwcVar, int i) {
        this.a = (byte) 3;
        this.c = zArr;
        this.d = dwcVar;
        this.b = i;
    }
}
