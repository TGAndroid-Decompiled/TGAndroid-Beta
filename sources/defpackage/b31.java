package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class b31 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public b31(Object obj, byte b) {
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
                ((e31) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                ve1 ve1Var = (ve1) obj;
                Context context = ve1Var.getContext();
                n01.u(context, "https://fragment.com/username/" + ((we1) ve1Var.N).e.r);
                return;
            case 2:
                ((yf1) obj).finishFragment();
                return;
            case 3:
                ((tu0) obj).run();
                return;
            case 4:
                m42 m42Var = (m42) obj;
                otc.K0(m42Var.n, m42Var.a, m42Var.getContext());
                return;
            case 5:
                ta5 ta5Var = (ta5) obj;
                qa5 qa5Var = ta5Var.J;
                if (qa5Var != null && (groupCallMessage = ta5Var.I) != null) {
                    ((l85) qa5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                o56 o56Var = ((g56) obj).c;
                dn0.E0(o56Var.r1, o56Var.J0, o56Var.V1, null);
                return;
            case 8:
                ((hh6) obj).p(false);
                return;
            case 9:
                return;
            case 10:
                ((zdb) obj).S1.T();
                return;
            default:
                zwc zwcVar = (zwc) obj;
                otc.K0(zwc.c0(zwcVar), zwcVar.getResourceProvider(), zwcVar.getParentActivity());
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
                textPaint.setColor(pqb.v0(pqb.Fi, ((m42) obj).a));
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
                int i = pqb.Xc;
                o56 o56Var = ((g56) obj).c;
                int i2 = o56.R2;
                textPaint.setColor(pqb.v0(i, o56Var.J0));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((on8) obj).p2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((zwc) obj).getThemedColor(pqb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
