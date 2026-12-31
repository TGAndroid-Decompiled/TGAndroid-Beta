package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;
public final class g41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public g41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        z77 z77Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                wf1 wf1Var = (wf1) obj;
                Context context = wf1Var.getContext();
                j4h.u(context, "https://fragment.com/username/" + ((xf1) wf1Var.Q).e.r);
                return;
            case 2:
                ((vg1) obj).finishFragment();
                return;
            case 3:
                ((zv0) obj).run();
                return;
            case 4:
                j42 j42Var = (j42) obj;
                wzf.Y0(j42Var.M, j42Var.c, j42Var.getContext());
                return;
            case 5:
                xb4 xb4Var = (xb4) obj;
                tb4 tb4Var = xb4Var.T;
                if (tb4Var != null && (z77Var = xb4Var.U) != null) {
                    mq7 mq7Var = (mq7) tb4Var;
                    if (mq7Var.q3 == 0) {
                        xr7 xr7Var = mq7Var.F3.u0;
                        fac facVar = z77Var.k;
                        xr7Var.getClass();
                        String g = xr7.g(facVar);
                        HashSet hashSet = xr7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        xr7Var.b.a(facVar);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ce5 ce5Var = (ce5) obj;
                zd5 zd5Var = ce5Var.M;
                if (zd5Var != null && (groupCallMessage = ce5Var.L) != null) {
                    ((b93) zd5Var).C(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                z76 z76Var = (z76) ((xc) obj).d;
                uo0.y0(z76Var.q1, z76Var.K0, z76Var.U1, null);
                return;
            case 9:
                ((gk6) obj).p(false);
                return;
            case 10:
                x68 x68Var = (x68) obj;
                j4h.u(x68Var.getParentActivity(), x68Var.H.privacy_policy_url);
                return;
            case 11:
                m mVar = (m) obj;
                mVar.presentFragment(new nef(6, mVar.e0));
                return;
            case 12:
                return;
            case 13:
                ((s0b) obj).run();
                return;
            case 14:
                ((eeb) obj).V1.T();
                return;
            case 15:
                e3g e3gVar = (e3g) obj;
                wzf.Y0(e3g.l0(e3gVar), e3gVar.getResourceProvider(), e3gVar.getParentActivity());
                return;
            default:
                t3g t3gVar = (t3g) obj;
                wzf.Y0(t3g.k0(t3gVar), t3gVar.getResourceProvider(), t3gVar.getParentActivity());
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
                textPaint.setColor(ave.u0(ave.xi, ((j42) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(ave.u0(ave.D6, ((xb4) obj).b));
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
                int i = ave.Rc;
                int i2 = z76.Q2;
                textPaint.setColor(ave.u0(i, ((z76) ((xc) obj).d).K0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(true);
                textPaint.setTypeface(pm.o());
                return;
            case 11:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 12:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((sq8) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 13:
                textPaint.setUnderlineText(false);
                return;
            case 14:
                textPaint.setUnderlineText(false);
                return;
            case 15:
                textPaint.setColor(((e3g) obj).getThemedColor(ave.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((t3g) obj).getThemedColor(ave.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
