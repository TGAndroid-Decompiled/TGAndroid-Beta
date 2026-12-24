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
public final class a61 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public a61(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        fi7 fi7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d61) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                yh1 yh1Var = (yh1) obj;
                Context context = yh1Var.getContext();
                m31.u(context, "https://fragment.com/username/" + ((zh1) yh1Var.Q).e.r);
                return;
            case 2:
                ((aj1) obj).finishFragment();
                return;
            case 3:
                ((ky0) obj).run();
                return;
            case 4:
                t72 t72Var = (t72) obj;
                ied.W0(t72Var.M, t72Var.c, t72Var.getContext());
                return;
            case 5:
                xh4 xh4Var = (xh4) obj;
                th4 th4Var = xh4Var.T;
                if (th4Var != null && (fi7Var = xh4Var.U) != null) {
                    x08 x08Var = (x08) th4Var;
                    if (x08Var.q3 == 0) {
                        j28 j28Var = x08Var.F3.t0;
                        TLRPC.Message message = fi7Var.k;
                        j28Var.getClass();
                        String g = j28.g(message);
                        HashSet hashSet = j28Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        j28Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                km5 km5Var = (km5) obj;
                hm5 hm5Var = km5Var.M;
                if (hm5Var != null && (groupCallMessage = km5Var.L) != null) {
                    ((bk5) hm5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                rh6 rh6Var = ((jh6) obj).c;
                cq0.z0(rh6Var.q1, rh6Var.K0, rh6Var.U1, null);
                return;
            case 9:
                ((qt6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((jvb) obj).V1.T();
                return;
            case 12:
                thd thdVar = (thd) obj;
                ied.W0(thd.l0(thdVar), thdVar.getResourceProvider(), thdVar.getParentActivity());
                return;
            default:
                jid jidVar = (jid) obj;
                ied.W0(jid.k0(jidVar), jidVar.getResourceProvider(), jidVar.getParentActivity());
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
                textPaint.setColor(l8c.u0(l8c.xi, ((t72) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(l8c.u0(l8c.D6, ((xh4) obj).b));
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
                int i = l8c.Rc;
                rh6 rh6Var = ((jh6) obj).c;
                int i2 = rh6.Q2;
                textPaint.setColor(l8c.u0(i, rh6Var.K0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((n29) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((thd) obj).getThemedColor(l8c.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((jid) obj).getThemedColor(l8c.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
