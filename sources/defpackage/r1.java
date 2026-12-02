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
        t31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b41.a((wf1) this.c)) {
                        b41.j((wf1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((uf1) this.c).getContext();
                k11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                em1 em1Var = (em1) this.c;
                if (em1Var.g1 != null) {
                    em1Var.e0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((db2) this.c).getContext();
                k11.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof rc2) {
                    ((rc2) characterStyle).onClick(view);
                    return;
                }
                ld2 ld2Var = ((sc2) this.c).a;
                fd2 fd2Var = ld2Var.ib;
                if (fd2Var != null) {
                    fd2Var.L(ld2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((yw2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                b41 b0 = b41.b0(((us8) this.c).d);
                String M0 = pf6.M0(2131748664, null);
                stb resourceProvider = ((us8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!ol.D3()) {
                    b = new t31();
                } else {
                    a31 a31Var = new a31(b0.X(), resourceProvider);
                    a31Var.g(2131624343, 36, 36, "Wibe", "Circle");
                    a31Var.b.setText(M0);
                    b = b0.b(a31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b41.a((vwb) this.c)) {
                        b41.j((vwb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                p9c p9cVar = (p9c) this.c;
                ric ricVar = p9cVar.J1;
                if (ricVar != null) {
                    if (((Boolean) ricVar.a(uRLSpan)).booleanValue()) {
                        p9cVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = p9cVar.I1;
                if (eVar != null) {
                    qj.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                ol.g((String) this.b);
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
                textPaint.setColor(xtb.v0(xtb.xj, (stb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof gec)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(xtb.w0(null, xtb.k5, false));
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
