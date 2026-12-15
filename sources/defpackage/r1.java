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
public final class r1 extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;

    public r1(byte b, String str, e eVar) {
        this.a = b;
        this.c = eVar;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        e41 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (m41.a((ig1) this.c)) {
                        m41.j((ig1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((gg1) this.c).getContext();
                v11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                lm1 lm1Var = (lm1) this.c;
                if (lm1Var.l0 != null) {
                    lm1Var.b0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((ob2) this.c).getContext();
                v11.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof ed2) {
                    ((ed2) characterStyle).onClick(view);
                    return;
                }
                yd2 yd2Var = ((fd2) this.c).a;
                sd2 sd2Var = yd2Var.kb;
                if (sd2Var != null) {
                    sd2Var.Q(yd2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((ty2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                m41 b0 = m41.b0(((iw8) this.c).d);
                String M0 = hi6.M0(2131748639, null);
                yxb resourceProvider = ((iw8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!bm.F3()) {
                    b = new e41();
                } else {
                    l31 l31Var = new l31(b0.X(), resourceProvider);
                    l31Var.g(2131624344, 36, 36, "Wibe", "Circle");
                    l31Var.b.setText(M0);
                    b = b0.b(l31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (m41.a((f1c) this.c)) {
                        m41.j((f1c) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                xdc xdcVar = (xdc) this.c;
                ymc ymcVar = xdcVar.J1;
                if (ymcVar != null) {
                    if (((Boolean) ymcVar.a(uRLSpan)).booleanValue()) {
                        xdcVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = xdcVar.I1;
                if (eVar != null) {
                    dk.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                bm.g((String) this.b);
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
                textPaint.setColor(cyb.u0(cyb.pj, (yxb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof kic)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(cyb.v0(null, cyb.e5, false));
                textPaint.setAlpha(min);
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
        }
    }

    public r1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public r1(Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = obj;
        this.c = runnable;
    }
}
