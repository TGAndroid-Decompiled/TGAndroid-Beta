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
public final class s41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public s41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        dc7 dc7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((v41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                lg1 lg1Var = (lg1) obj;
                Context context = lg1Var.getContext();
                f21.u(context, "https://fragment.com/username/" + ((mg1) lg1Var.Q).e.r);
                return;
            case 2:
                ((kh1) obj).finishFragment();
                return;
            case 3:
                ((kw0) obj).run();
                return;
            case 4:
                n52 n52Var = (n52) obj;
                wrf.Y0(n52Var.M, n52Var.c, n52Var.getContext());
                return;
            case 5:
                yd4 yd4Var = (yd4) obj;
                ud4 ud4Var = yd4Var.T;
                if (ud4Var != null && (dc7Var = yd4Var.U) != null) {
                    su7 su7Var = (su7) ud4Var;
                    if (su7Var.q3 == 0) {
                        fw7 fw7Var = su7Var.F3.u0;
                        TLRPC.Message message = dc7Var.k;
                        fw7Var.getClass();
                        String g = fw7.g(message);
                        HashSet hashSet = fw7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        fw7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                zg5 zg5Var = (zg5) obj;
                wg5 wg5Var = zg5Var.M;
                if (wg5Var != null && (groupCallMessage = zg5Var.L) != null) {
                    ((zd3) wg5Var).x0(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                kb6 kb6Var = (kb6) ((vc) obj).d;
                bp0.z0(kb6Var.q1, kb6Var.K0, kb6Var.U1, null);
                return;
            case 9:
                ((xn6) obj).q(false);
                return;
            case 10:
                mb8 mb8Var = (mb8) obj;
                f21.u(mb8Var.getParentActivity(), mb8Var.H.privacy_policy_url);
                return;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new i6f(6, mVar.e0));
                return;
            case 12:
                return;
            case 13:
                ((ilb) obj).V1.T();
                return;
            case 14:
                gvf gvfVar = (gvf) obj;
                wrf.Y0(gvf.m0(gvfVar), gvfVar.getResourceProvider(), gvfVar.getParentActivity());
                return;
            default:
                xvf xvfVar = (xvf) obj;
                wrf.Y0(xvf.l0(xvfVar), xvfVar.getResourceProvider(), xvfVar.getParentActivity());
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
                textPaint.setColor(yle.u0(yle.xi, ((n52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(yle.u0(yle.D6, ((yd4) obj).b));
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
                int i = yle.Rc;
                int i2 = kb6.Q2;
                textPaint.setColor(yle.u0(i, ((kb6) ((vc) obj).d).K0));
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
                Integer num = ((pv8) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 13:
                textPaint.setUnderlineText(false);
                return;
            case 14:
                textPaint.setColor(((gvf) obj).getThemedColor(yle.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((xvf) obj).getThemedColor(yle.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
