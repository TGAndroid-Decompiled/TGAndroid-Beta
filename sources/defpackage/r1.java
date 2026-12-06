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
        z31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (h41.a((cg1) this.c)) {
                        h41.j((cg1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((ag1) this.c).getContext();
                q11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                km1 km1Var = (km1) this.c;
                if (km1Var.f1 != null) {
                    km1Var.d0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((ib2) this.c).getContext();
                q11.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof wc2) {
                    ((wc2) characterStyle).onClick(view);
                    return;
                }
                qd2 qd2Var = ((xc2) this.c).a;
                kd2 kd2Var = qd2Var.hb;
                if (kd2Var != null) {
                    kd2Var.K(qd2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((dx2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                h41 b0 = h41.b0(((ku8) this.c).d);
                String M0 = fg6.M0(2131748665, null);
                nvb resourceProvider = ((ku8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!ul.E3()) {
                    b = new z31();
                } else {
                    g31 g31Var = new g31(b0.X(), resourceProvider);
                    g31Var.g(2131624344, 36, 36, "Wibe", "Circle");
                    g31Var.b.setText(M0);
                    b = b0.b(g31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (h41.a((syb) this.c)) {
                        h41.j((syb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                jbc jbcVar = (jbc) this.c;
                nkc nkcVar = jbcVar.J1;
                if (nkcVar != null) {
                    if (((Boolean) nkcVar.a(uRLSpan)).booleanValue()) {
                        jbcVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = jbcVar.I1;
                if (eVar != null) {
                    xj.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                ul.g((String) this.b);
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
                textPaint.setColor(svb.w0(svb.vj, (nvb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof cgc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(svb.x0(null, svb.k5, false));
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
