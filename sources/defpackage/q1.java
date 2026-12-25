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
        u51 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b61.a((yh1) this.c)) {
                        b61.j((yh1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((wh1) this.c).getContext();
                k31.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                do1 do1Var = (do1) this.c;
                if (do1Var.o0 != null) {
                    do1Var.Z((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((rd2) this.c).getContext();
                k31.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof hf2) {
                    ((hf2) characterStyle).onClick(view);
                    return;
                }
                dg2 dg2Var = ((if2) this.c).a;
                wf2 wf2Var = dg2Var.rb;
                if (wf2Var != null) {
                    wf2Var.H(dg2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((yz2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                b61 b0 = b61.b0(((r39) this.c).d);
                String M0 = uo6.M0(2131748560, null);
                z6c resourceProvider = ((r39) this.c).d.getResourceProvider();
                b0.getClass();
                if (!cn.G3()) {
                    b = new u51();
                } else {
                    b51 b51Var = new b51(b0.X(), resourceProvider);
                    b51Var.g(2131624361, 36, 36, "Wibe", "Circle");
                    b51Var.b.setText(M0);
                    b = b0.b(b51Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (b61.a((hac) this.c)) {
                        b61.j((hac) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                onc oncVar = (onc) this.c;
                dxc dxcVar = oncVar.M1;
                if (dxcVar != null) {
                    if (((Boolean) dxcVar.a(uRLSpan)).booleanValue()) {
                        oncVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = oncVar.L1;
                if (eVar != null) {
                    el.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                cn.g((String) this.b);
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
                textPaint.setColor(d7c.u0(d7c.pj, (z6c) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof csc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(d7c.v0(null, d7c.e5, false));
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
