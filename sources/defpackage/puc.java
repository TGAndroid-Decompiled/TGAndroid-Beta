package defpackage;

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;
public final class puc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public puc(Object obj, int i, byte b) {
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
                uuc uucVar = (uuc) obj;
                if (uucVar.r && !uucVar.y && i == uucVar.l0) {
                    uucVar.postDelayed(uucVar.m0, 500L);
                    return;
                }
                return;
            case 1:
                wvc wvcVar = (wvc) obj;
                ArrayList arrayList = wvcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) wvcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((uxc) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        wvcVar.b0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                hxc hxcVar = (hxc) obj;
                if (!hxcVar.r && i == hxcVar.K) {
                    hxcVar.M = false;
                    hxcVar.a.g3.O(true);
                    return;
                }
                return;
            case 3:
                e1d e1dVar = (e1d) obj;
                bic bicVar = e1dVar.a;
                if (i == -1) {
                    if (bicVar.c0()) {
                        bicVar.f0();
                        e1dVar.n();
                    }
                    e1dVar.K = false;
                    return;
                } else if (i == 1) {
                    if (e1dVar.L) {
                        e1dVar.L = false;
                        bicVar.g0();
                        return;
                    }
                    return;
                } else if (i != -3 && i == -2 && bicVar.c0()) {
                    e1dVar.L = true;
                    bicVar.f0();
                    e1dVar.n();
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
