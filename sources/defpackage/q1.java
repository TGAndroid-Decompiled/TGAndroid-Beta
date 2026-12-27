package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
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
        q51 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (x51.a((uh1) this.c)) {
                        x51.j((uh1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((sh1) this.c).getContext();
                g31.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                zn1 zn1Var = (zn1) this.c;
                if (zn1Var.o0 != null) {
                    zn1Var.Z((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((ld2) this.c).getContext();
                g31.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof af2) {
                    ((af2) characterStyle).onClick(view);
                    return;
                }
                wf2 wf2Var = ((bf2) this.c).a;
                pf2 pf2Var = wf2Var.rb;
                if (pf2Var != null) {
                    pf2Var.K(wf2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((sz2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                x51 b0 = x51.b0(((m49) this.c).d);
                String M0 = qo6.M0(2131748560, null);
                krd resourceProvider = ((m49) this.c).d.getResourceProvider();
                b0.getClass();
                if (!an.H3()) {
                    b = new q51();
                } else {
                    x41 x41Var = new x41(b0.X(), resourceProvider);
                    x41Var.g(2131624361, 36, 36, "Wibe", "Circle");
                    x41Var.b.setText(M0);
                    b = b0.b(x41Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (x51.a((tud) this.c)) {
                        x51.j((tud) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                a8e a8eVar = (a8e) this.c;
                rhe rheVar = a8eVar.M1;
                if (rheVar != null) {
                    if (((Boolean) rheVar.a(uRLSpan)).booleanValue()) {
                        a8eVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = a8eVar.L1;
                if (eVar != null) {
                    dl.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                an.g((String) this.b);
                ((Runnable) this.c).run();
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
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
                textPaint.setColor(ord.u0(ord.pj, (krd) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof pce)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(ord.v0(null, ord.e5, false));
                textPaint.setAlpha(min);
                return;
            case 10:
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
