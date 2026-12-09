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
                    if (m41.a((gg1) this.c)) {
                        m41.j((gg1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((eg1) this.c).getContext();
                v11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                pm1 pm1Var = (pm1) this.c;
                if (pm1Var.f1 != null) {
                    pm1Var.c0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((nb2) this.c).getContext();
                v11.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof bd2) {
                    ((bd2) characterStyle).onClick(view);
                    return;
                }
                vd2 vd2Var = ((cd2) this.c).a;
                pd2 pd2Var = vd2Var.hb;
                if (pd2Var != null) {
                    pd2Var.L(vd2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((ix2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                m41 b0 = m41.b0(((pv8) this.c).d);
                String M0 = kh6.M0(2131748656, null);
                iwb resourceProvider = ((pv8) this.c).d.getResourceProvider();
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
                    if (m41.a((mzb) this.c)) {
                        m41.j((mzb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                dcc dccVar = (dcc) this.c;
                hlc hlcVar = dccVar.J1;
                if (hlcVar != null) {
                    if (((Boolean) hlcVar.a(uRLSpan)).booleanValue()) {
                        dccVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = dccVar.I1;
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
                textPaint.setColor(nwb.w0(nwb.vj, (iwb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof wgc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(nwb.x0(null, nwb.k5, false));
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
