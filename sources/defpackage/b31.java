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
                zuc.N0(m42Var.n, m42Var.a, m42Var.getContext());
                return;
            case 5:
                yb5 yb5Var = (yb5) obj;
                vb5 vb5Var = yb5Var.J;
                if (vb5Var != null && (groupCallMessage = yb5Var.I) != null) {
                    ((p95) vb5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                s66 s66Var = ((k66) obj).c;
                dn0.E0(s66Var.r1, s66Var.J0, s66Var.V1, null);
                return;
            case 8:
                ((mi6) obj).p(false);
                return;
            case 9:
                return;
            case 10:
                ((gfb) obj).S1.T();
                return;
            case 11:
                kyc kycVar = (kyc) obj;
                zuc.N0(kyc.d0(kycVar), kycVar.getResourceProvider(), kycVar.getParentActivity());
                return;
            default:
                azc azcVar = (azc) obj;
                zuc.N0(azc.c0(azcVar), azcVar.getResourceProvider(), azcVar.getParentActivity());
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
                textPaint.setColor(xrb.v0(xrb.Fi, ((m42) obj).a));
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
                int i = xrb.Xc;
                s66 s66Var = ((k66) obj).c;
                int i2 = s66.R2;
                textPaint.setColor(xrb.v0(i, s66Var.J0));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((wo8) obj).p2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
            case 11:
                textPaint.setColor(((kyc) obj).getThemedColor(xrb.Fi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((azc) obj).getThemedColor(xrb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
