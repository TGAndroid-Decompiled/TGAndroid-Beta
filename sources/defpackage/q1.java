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
        w41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d51.a((ch1) this.c)) {
                        d51.j((ch1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((ah1) this.c).getContext();
                l21.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                hn1 hn1Var = (hn1) this.c;
                if (hn1Var.o0 != null) {
                    hn1Var.a0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((rc2) this.c).getContext();
                l21.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof he2) {
                    ((he2) characterStyle).onClick(view);
                    return;
                }
                bf2 bf2Var = ((ie2) this.c).a;
                ve2 ve2Var = bf2Var.rb;
                if (ve2Var != null) {
                    ve2Var.J(bf2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((xy2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                d51 b0 = d51.b0(((d39) this.c).d);
                String M0 = on6.M0(2131748603, null);
                f6c resourceProvider = ((d39) this.c).d.getResourceProvider();
                b0.getClass();
                if (!cm.F3()) {
                    b = new w41();
                } else {
                    d41 d41Var = new d41(b0.X(), resourceProvider);
                    d41Var.g(2131624360, 36, 36, "Wibe", "Circle");
                    d41Var.b.setText(M0);
                    b = b0.b(d41Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (d51.a((o9c) this.c)) {
                        d51.j((o9c) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 9:
                URLSpan uRLSpan = (URLSpan) this.b;
                rmc rmcVar = (rmc) this.c;
                zvc zvcVar = rmcVar.M1;
                if (zvcVar != null) {
                    if (((Boolean) zvcVar.a(uRLSpan)).booleanValue()) {
                        rmcVar.dismiss();
                        return;
                    }
                    return;
                }
                e eVar = rmcVar.L1;
                if (eVar != null) {
                    ek.n0(eVar, uRLSpan.getURL(), false, false);
                    return;
                }
                return;
            default:
                cm.g((String) this.b);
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
                textPaint.setColor(j6c.u0(j6c.pj, (f6c) obj));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                int min = Math.min(textPaint.getAlpha(), (textPaint.getColor() >> 24) & 255);
                if (!(((URLSpan) obj) instanceof drc)) {
                    textPaint.setUnderlineText(true);
                }
                textPaint.setColor(j6c.v0(null, j6c.e5, false));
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
