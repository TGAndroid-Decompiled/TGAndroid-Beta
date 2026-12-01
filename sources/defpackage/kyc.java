package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class kyc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public kyc(Object obj, int i, byte b) {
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
                lyc lycVar = (lyc) obj;
                ArrayList arrayList = lycVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) lycVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((p0d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        lycVar.c0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                vzc vzcVar = (vzc) obj;
                if (!vzcVar.r && i == vzcVar.K) {
                    vzcVar.M = false;
                    vzcVar.a.g3.O(true);
                    return;
                }
                return;
            case 2:
                z3d z3dVar = (z3d) obj;
                okc okcVar = z3dVar.a;
                if (i == -1) {
                    if (okcVar.c0()) {
                        okcVar.f0();
                        z3dVar.n();
                    }
                    z3dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (z3dVar.L) {
                        z3dVar.L = false;
                        okcVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && okcVar.c0()) {
                    z3dVar.L = true;
                    okcVar.f0();
                    z3dVar.n();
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
