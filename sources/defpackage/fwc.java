package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class fwc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public fwc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void run() {
        CharSequence text;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gwc gwcVar = (gwc) obj;
                ArrayList arrayList = gwcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) gwcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((eyc) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        gwcVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                rxc rxcVar = (rxc) obj;
                if (!rxcVar.r && i == rxcVar.K) {
                    rxcVar.M = false;
                    rxcVar.a.g3.O(true);
                    return;
                }
                return;
            case 2:
                p1d p1dVar = (p1d) obj;
                mic micVar = p1dVar.a;
                if (i == -1) {
                    if (micVar.c0()) {
                        micVar.f0();
                        p1dVar.n();
                    }
                    p1dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (p1dVar.L) {
                        p1dVar.L = false;
                        micVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && micVar.c0()) {
                    p1dVar.L = true;
                    micVar.f0();
                    p1dVar.n();
                    return;
                } else {
                    return;
                }
            default:
                try {
                    ((z) obj).h(i);
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
