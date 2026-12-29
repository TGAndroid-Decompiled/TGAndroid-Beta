package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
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
        o41 b;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.c;
                s1Var.d((ClickableSpan) this.b, s1Var.a, 0.0f);
                return;
            case 1:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (v41.a((ng1) this.c)) {
                        v41.j((ng1) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 2:
                Context context = ((lg1) this.c).getContext();
                f21.u(context, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 3:
                pm1 pm1Var = (pm1) this.c;
                if (pm1Var.o0 != null) {
                    pm1Var.b0((CharacterStyle) this.b);
                    return;
                }
                return;
            case 4:
                Context context2 = ((jb2) this.c).getContext();
                f21.u(context2, "https://fragment.com/username/" + ((String) this.b));
                return;
            case 5:
                CharacterStyle characterStyle = (CharacterStyle) this.b;
                if (characterStyle instanceof tc2) {
                    ((tc2) characterStyle).onClick(view);
                    return;
                }
                pd2 pd2Var = ((uc2) this.c).a;
                id2 id2Var = pd2Var.Eb;
                if (id2Var != null) {
                    id2Var.K(pd2Var, characterStyle, false);
                    return;
                }
                return;
            case 6:
                ((zw2) this.c).run();
                return;
            case 7:
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                v41 b0 = v41.b0(((sx8) this.c).d);
                String M0 = fj6.M0(2131748557, null);
                ule resourceProvider = ((sx8) this.c).d.getResourceProvider();
                b0.getClass();
                if (!nm.H3()) {
                    b = new o41();
                } else {
                    v31 v31Var = new v31(b0.X(), resourceProvider);
                    v31Var.g(2131624361, 36, 36, "Wibe", "Circle");
                    v31Var.b.setText(M0);
                    b = b0.b(v31Var, 1500);
                }
                b.j();
                return;
            case 8:
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.b));
                    if (v41.a((yoe) this.c)) {
                        v41.j((yoe) this.c).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                nm.g((String) this.b);
                ((Runnable) this.c).run();
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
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
                textPaint.setColor(yle.u0(yle.pj, (ule) this.b));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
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
