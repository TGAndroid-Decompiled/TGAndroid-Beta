package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class q1 extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;

    public q1(byte b, String str, e eVar) {
        this.a = b;
        this.c = eVar;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        c41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (j41.a((yf1) this.c)) {
                        j41.j((yf1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((wf1) this.c).getContext();
                j4h.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                wl1 wl1Var = (wl1) this.c;
                if (wl1Var.o0 != null) {
                    wl1Var.Z((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((ca2) this.c).getContext();
                j4h.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof lb2) {
                    ((lb2) characterStyle).onClick(view);
                    return;
                }
                hc2 hc2Var = ((mb2) this.c).a;
                ac2 ac2Var = hc2Var.Eb;
                if (ac2Var != null) {
                    ac2Var.J(hc2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((kv2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                j41 b0 = j41.b0(((ts8) this.c).d);
                String M0 = rf6.M0(2131748557, null);
                wue resourceProvider = ((ts8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!pm.H3()) {
                    b = new c41();
                } else {
                    j31 j31Var = new j31(b0.X(), resourceProvider);
                    j31Var.g(2131624361, 36, 36, "Wibe", "Circle");
                    j31Var.b.setText(M0);
                    b = b0.b(j31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (j41.a((uxe) this.c)) {
                        j41.j((uxe) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                pm.g((String) this.b);
                ((Runnable) this.c).run();
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 3:
            case 5:
            case 7:
            default:
                super.updateDrawState(textPaint);
                return;
            case 4:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 6:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(ave.u0(ave.pj, (wue) this.b));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                textPaint.setUnderlineText(false);
                return;
        }
    }

    public q1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public q1(Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = obj;
        this.c = runnable;
    }
}
