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
public final class u51 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public u51(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        vh7 vh7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((x51) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                sh1 sh1Var = (sh1) obj;
                Context context = sh1Var.getContext();
                g31.u(context, "https://fragment.com/username/" + ((th1) sh1Var.Q).e.r);
                return;
            case 2:
                ((ui1) obj).finishFragment();
                return;
            case 3:
                ((fy0) obj).run();
                return;
            case 4:
                m72 m72Var = (m72) obj;
                pxe.Y0(m72Var.M, m72Var.c, m72Var.getContext());
                return;
            case 5:
                qh4 qh4Var = (qh4) obj;
                mh4 mh4Var = qh4Var.T;
                if (mh4Var != null && (vh7Var = qh4Var.U) != null) {
                    t08 t08Var = (t08) mh4Var;
                    if (t08Var.q3 == 0) {
                        e28 e28Var = t08Var.F3.u0;
                        TLRPC.Message message = vh7Var.k;
                        e28Var.getClass();
                        String g = e28.g(message);
                        HashSet hashSet = e28Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        e28Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                bm5 bm5Var = (bm5) obj;
                yl5 yl5Var = bm5Var.M;
                if (yl5Var != null && (groupCallMessage = bm5Var.L) != null) {
                    ((sj5) yl5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                kh6 kh6Var = ((ch6) obj).c;
                yp0.z0(kh6Var.q1, kh6Var.K0, kh6Var.U1, null);
                return;
            case 9:
                ((jt6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((cvb) obj).V1.T();
                return;
            case 12:
                c1f c1fVar = (c1f) obj;
                pxe.Y0(c1f.m0(c1fVar), c1fVar.getResourceProvider(), c1fVar.getParentActivity());
                return;
            default:
                r1f r1fVar = (r1f) obj;
                pxe.Y0(r1f.l0(r1fVar), r1fVar.getResourceProvider(), r1fVar.getParentActivity());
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
                textPaint.setColor(ord.u0(ord.xi, ((m72) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(ord.u0(ord.D6, ((qh4) obj).b));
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
                int i = ord.Rc;
                kh6 kh6Var = ((ch6) obj).c;
                int i2 = kh6.Q2;
                textPaint.setColor(ord.u0(i, kh6Var.K0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((j29) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((c1f) obj).getThemedColor(ord.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((r1f) obj).getThemedColor(ord.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
