package defpackage;

import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class lv8 implements nd6 {
    public final byte a;
    public final KeyEvent.Callback b;

    public lv8(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override
    public final void a(ClickableSpan clickableSpan) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                pv8 pv8Var = (pv8) callback;
                ArrayList arrayList = new ArrayList();
                arrayList.add(pv8Var.w2);
                hw0 hw0Var = new hw0(pv8Var, (byte) 10);
                e eVar = pv8Var.n2;
                if (eVar != null) {
                    hw0Var.setParentFragment(eVar);
                }
                new yq1(pv8Var, hw0Var, pv8Var.getContext(), pv8Var.K0, arrayList, (byte) 2).show();
                return;
            case 1:
                jie jieVar = (jie) callback;
                if (clickableSpan instanceof URLSpan) {
                    f21.o(jieVar.getContext(), ((URLSpan) clickableSpan).getURL(), false, null);
                    return;
                } else {
                    clickableSpan.onClick(jieVar.a);
                    return;
                }
            case 2:
                h2f h2fVar = (h2f) callback;
                if ((clickableSpan instanceof f2f) && !h2fVar.L) {
                    try {
                        h2fVar.y1.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    f2f f2fVar = (f2f) clickableSpan;
                    int i = f2f.c;
                    h2f h2fVar2 = f2fVar.b;
                    CharacterStyle characterStyle = f2fVar.a;
                    if (characterStyle instanceof y6f) {
                        h2fVar2.C0((y6f) characterStyle);
                        return;
                    }
                    URLSpan uRLSpan = (URLSpan) characterStyle;
                    String url = uRLSpan.getURL();
                    if (!(characterStyle instanceof w6f) && (!(characterStyle instanceof z6f) || url == null || !url.startsWith("/"))) {
                        e eVar2 = h2fVar2.L1;
                        if (eVar2 != null) {
                            v1f v1fVar = h2fVar2.V1;
                            if (v1fVar == null) {
                                v1fVar = new v1f(h2fVar2, eVar2, eVar2.getResourceProvider(), new tlb(h2fVar2, (byte) 15));
                                h2fVar2.V1 = v1fVar;
                            }
                            v1fVar.i(h2fVar2.y1, h2fVar2.X1, h2fVar2.Y1, characterStyle);
                            return;
                        }
                        return;
                    } else if (h2fVar2.Z1 != null) {
                        h2fVar2.dismiss();
                        h2fVar2.Z1.a(uRLSpan);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                r2f r2fVar = (r2f) callback;
                if (clickableSpan != null) {
                    clickableSpan.onClick(r2fVar.b);
                    return;
                }
                return;
        }
    }
}
