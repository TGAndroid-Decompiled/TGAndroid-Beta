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
public final class a51 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public a51(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        ug7 ug7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d51) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                ah1 ah1Var = (ah1) obj;
                Context context = ah1Var.getContext();
                l21.u(context, "https://fragment.com/username/" + ((bh1) ah1Var.Q).e.r);
                return;
            case 2:
                ((ci1) obj).finishFragment();
                return;
            case 3:
                ((lx0) obj).run();
                return;
            case 4:
                w62 w62Var = (w62) obj;
                vbd.W0(w62Var.M, w62Var.c, w62Var.getContext());
                return;
            case 5:
                tg4 tg4Var = (tg4) obj;
                pg4 pg4Var = tg4Var.S;
                if (pg4Var != null && (ug7Var = tg4Var.T) != null) {
                    kz7 kz7Var = (kz7) pg4Var;
                    if (kz7Var.r3 == 0) {
                        v08 v08Var = kz7Var.I3.r0;
                        TLRPC.Message message = ug7Var.k;
                        v08Var.getClass();
                        String g = v08.g(message);
                        HashSet hashSet = v08Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        v08Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                dl5 dl5Var = (dl5) obj;
                al5 al5Var = dl5Var.M;
                if (al5Var != null && (groupCallMessage = dl5Var.L) != null) {
                    ((ui5) al5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                ig6 ig6Var = ((ag6) obj).c;
                cp0.x0(ig6Var.q1, ig6Var.K0, ig6Var.U1, null);
                return;
            case 9:
                ((fs6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((htb) obj).V1.T();
                return;
            case 12:
                ffd ffdVar = (ffd) obj;
                vbd.W0(ffd.l0(ffdVar), ffdVar.getResourceProvider(), ffdVar.getParentActivity());
                return;
            default:
                vfd vfdVar = (vfd) obj;
                vbd.W0(vfd.k0(vfdVar), vfdVar.getResourceProvider(), vfdVar.getParentActivity());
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
                textPaint.setColor(j6c.u0(j6c.xi, ((w62) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(j6c.u0(j6c.D6, ((tg4) obj).b));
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
                int i = j6c.Rc;
                ig6 ig6Var = ((ag6) obj).c;
                int i2 = ig6.Q2;
                textPaint.setColor(j6c.u0(i, ig6Var.K0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((z09) obj).o2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((ffd) obj).getThemedColor(j6c.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((vfd) obj).getThemedColor(j6c.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
