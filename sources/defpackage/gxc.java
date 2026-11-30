package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class gxc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public gxc(Object obj, int i, byte b) {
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
                hxc hxcVar = (hxc) obj;
                ArrayList arrayList = hxcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) hxcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((mzc) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        hxcVar.c0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                syc sycVar = (syc) obj;
                if (!sycVar.r && i == sycVar.K) {
                    sycVar.M = false;
                    sycVar.a.g3.O(true);
                    return;
                }
                return;
            case 2:
                w2d w2dVar = (w2d) obj;
                jjc jjcVar = w2dVar.a;
                if (i == -1) {
                    if (jjcVar.c0()) {
                        jjcVar.f0();
                        w2dVar.n();
                    }
                    w2dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (w2dVar.L) {
                        w2dVar.L = false;
                        jjcVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && jjcVar.c0()) {
                    w2dVar.L = true;
                    jjcVar.f0();
                    w2dVar.n();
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
