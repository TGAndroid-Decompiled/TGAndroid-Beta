package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class a41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public a41(Object obj, byte b) {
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
                ((d41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                tf1 tf1Var = (tf1) obj;
                Context context = tf1Var.getContext();
                m11.u(context, "https://fragment.com/username/" + ((uf1) tf1Var.N).e.r);
                return;
            case 2:
                ((wg1) obj).finishFragment();
                return;
            case 3:
                ((tv0) obj).run();
                return;
            case 4:
                i52 i52Var = (i52) obj;
                ytc.L0(i52Var.n, i52Var.a, i52Var.getContext());
                return;
            case 5:
                pb5 pb5Var = (pb5) obj;
                mb5 mb5Var = pb5Var.J;
                if (mb5Var != null && (groupCallMessage = pb5Var.I) != null) {
                    ((g95) mb5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                j66 j66Var = ((b66) obj).c;
                do0.E0(j66Var.r1, j66Var.J0, j66Var.V1, null);
                return;
            case 8:
                ((di6) obj).p(false);
                return;
            case 9:
                return;
            case 10:
                ((ieb) obj).S1.T();
                return;
            default:
                jxc jxcVar = (jxc) obj;
                ytc.L0(jxc.e0(jxcVar), jxcVar.getResourceProvider(), jxcVar.getParentActivity());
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
                textPaint.setColor(brb.v0(brb.Fi, ((i52) obj).a));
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
                int i = brb.Xc;
                j66 j66Var = ((b66) obj).c;
                int i2 = j66.R2;
                textPaint.setColor(brb.v0(i, j66Var.J0));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((wn8) obj).p2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((jxc) obj).getThemedColor(brb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
