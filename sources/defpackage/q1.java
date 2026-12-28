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
        n41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (u41.a((mg1) this.c)) {
                        u41.j((mg1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((kg1) this.c).getContext();
                e21.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                om1 om1Var = (om1) this.c;
                if (om1Var.o0 != null) {
                    om1Var.b0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((ib2) this.c).getContext();
                e21.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof sc2) {
                    ((sc2) characterStyle).onClick(view);
                    return;
                }
                od2 od2Var = ((tc2) this.c).a;
                hd2 hd2Var = od2Var.rb;
                if (hd2Var != null) {
                    hd2Var.K(od2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((yw2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                u41 b0 = u41.b0(((aw8) this.c).d);
                String M0 = ki6.M0(2131748560, null);
                wie resourceProvider = ((aw8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!nm.H3()) {
                    b = new n41();
                } else {
                    u31 u31Var = new u31(b0.X(), resourceProvider);
                    u31Var.g(2131624361, 36, 36, "Wibe", "Circle");
                    u31Var.b.setText(M0);
                    b = b0.b(u31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (u41.a((zle) this.c)) {
                        u41.j((zle) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                yye yyeVar = (yye) this.c;
                e8f e8fVar = yyeVar.M1;
                if (e8fVar != null) {
                    if (((Boolean) e8fVar.a(uRLSpan)).booleanValue()) {
                        yyeVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = yyeVar.L1;
                if (eVar != null) {
                    qk.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                nm.g((String) this.b);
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
                textPaint.setColor(aje.u0(aje.pj, (wie) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof h3f)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(aje.v0(null, aje.e5, false));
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
