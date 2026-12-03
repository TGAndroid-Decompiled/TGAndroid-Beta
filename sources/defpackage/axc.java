package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class axc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public axc(Object obj, int i, byte b) {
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
                bxc bxcVar = (bxc) obj;
                pl.e3(new jhc(bxcVar, i, bxc.k(bxcVar.R, i), (byte) 3));
                return;
            case 1:
                fyc fycVar = (fyc) obj;
                if (fycVar.r && !fycVar.y && i == fycVar.l0) {
                    fycVar.postDelayed(fycVar.m0, 500L);
                    return;
                }
                return;
            case 2:
                hzc hzcVar = (hzc) obj;
                ArrayList arrayList = hzcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) hzcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((l1d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        hzcVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 3:
                s0d s0dVar = (s0d) obj;
                if (!s0dVar.r && i == s0dVar.K) {
                    s0dVar.M = false;
                    s0dVar.a.g3.O(true);
                    return;
                }
                return;
            case 4:
                z4d z4dVar = (z4d) obj;
                mlc mlcVar = z4dVar.a;
                if (i == -1) {
                    if (mlcVar.c0()) {
                        mlcVar.f0();
                        z4dVar.n();
                    }
                    z4dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (z4dVar.L) {
                        z4dVar.L = false;
                        mlcVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && mlcVar.c0()) {
                    z4dVar.L = true;
                    mlcVar.f0();
                    z4dVar.n();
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
