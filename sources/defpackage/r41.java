package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;
public final class r41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public r41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xa7 xa7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((u41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                kg1 kg1Var = (kg1) obj;
                Context context = kg1Var.getContext();
                e21.u(context, "https://fragment.com/username/" + ((lg1) kg1Var.Q).e.r);
                return;
            case 2:
                ((jh1) obj).finishFragment();
                return;
            case 3:
                ((fx0) obj).run();
                return;
            case 4:
                m52 m52Var = (m52) obj;
                cof.Y0(m52Var.M, m52Var.c, m52Var.getContext());
                return;
            case 5:
                xd4 xd4Var = (xd4) obj;
                td4 td4Var = xd4Var.T;
                if (td4Var != null && (xa7Var = xd4Var.U) != null) {
                    nt7 nt7Var = (nt7) td4Var;
                    if (nt7Var.q3 == 0) {
                        zu7 zu7Var = nt7Var.F3.u0;
                        TLRPC.Message message = xa7Var.k;
                        zu7Var.getClass();
                        String g = zu7.g(message);
                        HashSet hashSet = zu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        zu7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                xg5 xg5Var = (xg5) obj;
                ug5 ug5Var = xg5Var.M;
                if (ug5Var != null && (groupCallMessage = xg5Var.L) != null) {
                    ((yd3) ug5Var).y0(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                gb6 gb6Var = (gb6) ((vc) obj).d;
                bp0.z0(gb6Var.q1, gb6Var.K0, gb6Var.U1, null);
                return;
            case 9:
                ((bn6) obj).q(false);
                return;
            case 10:
                u98 u98Var = (u98) obj;
                e21.u(u98Var.getParentActivity(), u98Var.H.privacy_policy_url);
                return;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new q2f(6, mVar.e0));
                return;
            case 12:
                return;
            case 13:
                ((njb) obj).V1.T();
                return;
            case 14:
                nrf nrfVar = (nrf) obj;
                cof.Y0(nrf.m0(nrfVar), nrfVar.getResourceProvider(), nrfVar.getParentActivity());
                return;
            default:
                dsf dsfVar = (dsf) obj;
                cof.Y0(dsf.l0(dsfVar), dsfVar.getResourceProvider(), dsfVar.getParentActivity());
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
                textPaint.setColor(aje.u0(aje.xi, ((m52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(aje.u0(aje.D6, ((xd4) obj).b));
                textPaint.setUnderlineText(false);
                return;
            case 6:
                return;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = aje.Rc;
                int i2 = gb6.Q2;
                textPaint.setColor(aje.u0(i, ((gb6) ((vc) obj).d).K0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(true);
                textPaint.setTypeface(nm.o());
                return;
            case 11:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 12:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((xt8) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 13:
                textPaint.setUnderlineText(false);
                return;
            case 14:
                textPaint.setColor(((nrf) obj).getThemedColor(aje.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((dsf) obj).getThemedColor(aje.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
