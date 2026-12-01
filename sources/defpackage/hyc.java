package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class hyc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public hyc(Object obj, int i, byte b) {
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
                iyc iycVar = (iyc) obj;
                ArrayList arrayList = iycVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) iycVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((m0d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        iycVar.c0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                szc szcVar = (szc) obj;
                if (!szcVar.r && i == szcVar.K) {
                    szcVar.M = false;
                    szcVar.a.g3.O(true);
                    return;
                }
                return;
            case 2:
                w3d w3dVar = (w3d) obj;
                lkc lkcVar = w3dVar.a;
                if (i == -1) {
                    if (lkcVar.c0()) {
                        lkcVar.f0();
                        w3dVar.n();
                    }
                    w3dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (w3dVar.L) {
                        w3dVar.L = false;
                        lkcVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && lkcVar.c0()) {
                    w3dVar.L = true;
                    lkcVar.f0();
                    w3dVar.n();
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
