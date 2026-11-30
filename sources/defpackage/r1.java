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
        w21 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (e31.a((xe1) this.c)) {
                        e31.j((xe1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((ve1) this.c).getContext();
                n01.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                fl1 fl1Var = (fl1) this.c;
                if (fl1Var.g1 != null) {
                    fl1Var.d0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((v92) this.c).getContext();
                n01.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof lb2) {
                    ((lb2) characterStyle).onClick(view);
                    return;
                }
                ec2 ec2Var = ((mb2) this.c).a;
                yb2 yb2Var = ec2Var.fb;
                if (yb2Var != null) {
                    yb2Var.L(ec2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((kv2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                e31 b0 = e31.b0(((rp8) this.c).d);
                String M0 = sc6.M0(2131748667, null);
                kqb resourceProvider = ((rp8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!gl.D3()) {
                    b = new w21();
                } else {
                    d21 d21Var = new d21(b0.X(), resourceProvider);
                    d21Var.g(2131624343, 36, 36, "Wibe", "Circle");
                    d21Var.b.setText(M0);
                    b = b0.b(d21Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (e31.a((ntb) this.c)) {
                        e31.j((ntb) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                i6c i6cVar = (i6c) this.c;
                hfc hfcVar = i6cVar.N1;
                if (hfcVar != null) {
                    if (((Boolean) hfcVar.a(uRLSpan)).booleanValue()) {
                        i6cVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = i6cVar.M1;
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
                textPaint.setColor(pqb.v0(pqb.xj, (kqb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof xac)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(pqb.w0(null, pqb.k5, false));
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
