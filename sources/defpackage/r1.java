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
        v31 b;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.c;
                t1Var.d((ClickableSpan) this.b, t1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d41.a((vf1) this.c)) {
                        d41.j((vf1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((tf1) this.c).getContext();
                m11.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                dm1 dm1Var = (dm1) this.c;
                if (dm1Var.g1 != null) {
                    dm1Var.e0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((sa2) this.c).getContext();
                m11.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof ic2) {
                    ((ic2) characterStyle).onClick(view);
                    return;
                }
                bd2 bd2Var = ((jc2) this.c).a;
                vc2 vc2Var = bd2Var.fb;
                if (vc2Var != null) {
                    vc2Var.L(bd2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((hw2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                d41 b0 = d41.b0(((zp8) this.c).d);
                String M0 = nd6.M0(2131748643, null);
                wqb resourceProvider = ((zp8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!hm.C3()) {
                    b = new v31();
                } else {
                    c31 c31Var = new c31(b0.X(), resourceProvider);
                    c31Var.g(2131624341, 36, 36, "Wibe", "Circle");
                    c31Var.b.setText(M0);
                    b = b0.b(c31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d41.a((aub) this.c)) {
                        d41.j((aub) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                s6c s6cVar = (s6c) this.c;
                sfc sfcVar = s6cVar.N1;
                if (sfcVar != null) {
                    if (((Boolean) sfcVar.a(uRLSpan)).booleanValue()) {
                        s6cVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = s6cVar.M1;
                if (eVar != null) {
                    jk.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                hm.g((String) this.b);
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
                textPaint.setColor(brb.v0(brb.xj, (wqb) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof ibc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(brb.w0(null, brb.k5, false));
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
