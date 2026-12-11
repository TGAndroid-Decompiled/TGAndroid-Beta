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
                    if (m41.a((eg1) this.c)) {
                        m41.j((eg1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((cg1) this.c).getContext();
                v11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                mm1 mm1Var = (mm1) this.c;
                if (mm1Var.f1 != null) {
                    mm1Var.c0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((lb2) this.c).getContext();
                v11.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof zc2) {
                    ((zc2) characterStyle).onClick(view);
                    return;
                }
                td2 td2Var = ((ad2) this.c).a;
                nd2 nd2Var = td2Var.hb;
                if (nd2Var != null) {
                    nd2Var.L(td2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((gx2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                m41 b0 = m41.b0(((gv8) this.c).d);
                String M0 = jh6.M0(2131748648, null);
                ewb resourceProvider = ((gv8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!am.F3()) {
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
                    if (m41.a((hzb) this.c)) {
                        m41.j((hzb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                xbc xbcVar = (xbc) this.c;
                ykc ykcVar = xbcVar.J1;
                if (ykcVar != null) {
                    if (((Boolean) ykcVar.a(uRLSpan)).booleanValue()) {
                        xbcVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = xbcVar.I1;
                if (eVar != null) {
                    ck.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                am.g((String) this.b);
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
                textPaint.setColor(jwb.w0(jwb.vj, (ewb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof kgc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(jwb.x0(null, jwb.k5, false));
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
