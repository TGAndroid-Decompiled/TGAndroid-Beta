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
        u31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (c41.a((wf1) this.c)) {
                        c41.j((wf1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((uf1) this.c).getContext();
                l11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                em1 em1Var = (em1) this.c;
                if (em1Var.g1 != null) {
                    em1Var.d0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((db2) this.c).getContext();
                l11.u(context2, "https://fragment.com/username/" + ((String) this.b));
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
                    fd2Var.M(ld2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((yw2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                c41 b0 = c41.b0(((eu8) this.c).d);
                String M0 = ag6.M0(2131748664, null);
                hvb resourceProvider = ((eu8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!pl.E3()) {
                    b = new u31();
                } else {
                    b31 b31Var = new b31(b0.X(), resourceProvider);
                    b31Var.g(2131624343, 36, 36, "Wibe", "Circle");
                    b31Var.b.setText(M0);
                    b = b0.b(b31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (c41.a((lyb) this.c)) {
                        c41.j((lyb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                dbc dbcVar = (dbc) this.c;
                gkc gkcVar = dbcVar.J1;
                if (gkcVar != null) {
                    if (((Boolean) gkcVar.a(uRLSpan)).booleanValue()) {
                        dbcVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = dbcVar.I1;
                if (eVar != null) {
                    rj.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                pl.g((String) this.b);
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
                textPaint.setColor(lvb.v0(lvb.xj, (hvb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof vfc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(lvb.w0(null, lvb.k5, false));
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
