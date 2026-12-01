package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class m31 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public m31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p31) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                hf1 hf1Var = (hf1) obj;
                Context context = hf1Var.getContext();
                y01.u(context, "https://fragment.com/username/" + ((if1) hf1Var.N).e.r);
                return;
            case 2:
                ((kg1) obj).finishFragment();
                return;
            case 3:
                ((fv0) obj).run();
                return;
            case 4:
                c52 c52Var = (c52) obj;
                dwc.O0(c52Var.J, c52Var.c, c52Var.getContext());
                return;
            case 5:
                vc5 vc5Var = (vc5) obj;
                sc5 sc5Var = vc5Var.J;
                if (sc5Var != null && (groupCallMessage = vc5Var.I) != null) {
                    ((ma5) sc5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                o76 o76Var = ((g76) obj).c;
                on0.y0(o76Var.n1, o76Var.H0, o76Var.R1, null);
                return;
            case 8:
                ((jj6) obj).p(false);
                return;
            case 9:
                return;
            case 10:
                ((lgb) obj).S1.T();
                return;
            case 11:
                pzc pzcVar = (pzc) obj;
                dwc.O0(pzc.e0(pzcVar), pzcVar.getResourceProvider(), pzcVar.getParentActivity());
                return;
            default:
                e0d e0dVar = (e0d) obj;
                dwc.O0(e0d.d0(e0dVar), e0dVar.getResourceProvider(), e0dVar.getParentActivity());
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 3:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 4:
                textPaint.setColor(etb.v0(etb.Fi, ((c52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                return;
            case 6:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = etb.Xc;
                o76 o76Var = ((g76) obj).c;
                int i2 = o76.N2;
                textPaint.setColor(etb.v0(i, o76Var.H0));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((bq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
            case 11:
                textPaint.setColor(((pzc) obj).getThemedColor(etb.Fi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((e0d) obj).getThemedColor(etb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
