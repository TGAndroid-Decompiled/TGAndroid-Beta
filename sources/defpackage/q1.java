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
        w51 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d61.a((ai1) this.c)) {
                        d61.j((ai1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((yh1) this.c).getContext();
                m31.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                fo1 fo1Var = (fo1) this.c;
                if (fo1Var.o0 != null) {
                    fo1Var.Y((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((sd2) this.c).getContext();
                m31.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof if2) {
                    ((if2) characterStyle).onClick(view);
                    return;
                }
                eg2 eg2Var = ((jf2) this.c).a;
                xf2 xf2Var = eg2Var.rb;
                if (xf2Var != null) {
                    xf2Var.H(eg2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((a03) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                d61 b0 = d61.b0(((r49) this.c).d);
                String M0 = xo6.M0(2131748557, null);
                h8c resourceProvider = ((r49) this.c).d.getResourceProvider();
                b0.getClass();
                if (!cn.G3()) {
                    b = new w51();
                } else {
                    d51 d51Var = new d51(b0.X(), resourceProvider);
                    d51Var.g(2131624361, 36, 36, "Wibe", "Circle");
                    d51Var.b.setText(M0);
                    b = b0.b(d51Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d61.a((qbc) this.c)) {
                        d61.j((qbc) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                voc vocVar = (voc) this.c;
                lyc lycVar = vocVar.M1;
                if (lycVar != null) {
                    if (((Boolean) lycVar.a(uRLSpan)).booleanValue()) {
                        vocVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = vocVar.L1;
                if (eVar != null) {
                    el.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                cn.g((String) this.b);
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
                textPaint.setColor(l8c.u0(l8c.pj, (h8c) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof ltc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(l8c.v0(null, l8c.e5, false));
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
