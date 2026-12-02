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
        h31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (p31.a((jf1) this.c)) {
                        p31.j((jf1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((hf1) this.c).getContext();
                y01.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                rl1 rl1Var = (rl1) this.c;
                if (rl1Var.g1 != null) {
                    rl1Var.d0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((qa2) this.c).getContext();
                y01.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof fc2) {
                    ((fc2) characterStyle).onClick(view);
                    return;
                }
                yc2 yc2Var = ((gc2) this.c).a;
                sc2 sc2Var = yc2Var.fb;
                if (sc2Var != null) {
                    sc2Var.M(yc2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((fw2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                p31 b0 = p31.b0(((fs8) this.c).d);
                String M0 = ue6.M0(2131748664, null);
                atb resourceProvider = ((fs8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!gl.D3()) {
                    b = new h31();
                } else {
                    o21 o21Var = new o21(b0.X(), resourceProvider);
                    o21Var.g(2131624343, 36, 36, "Wibe", "Circle");
                    o21Var.b.setText(M0);
                    b = b0.b(o21Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (p31.a((cwb) this.c)) {
                        p31.j((cwb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                w8c w8cVar = (w8c) this.c;
                whc whcVar = w8cVar.J1;
                if (whcVar != null) {
                    if (((Boolean) whcVar.a(uRLSpan)).booleanValue()) {
                        w8cVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = w8cVar.I1;
                if (eVar != null) {
                    ij.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                gl.g((String) this.b);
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
                textPaint.setColor(etb.v0(etb.xj, (atb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof ldc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(etb.w0(null, etb.k5, false));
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
