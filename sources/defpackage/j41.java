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
public final class j41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public j41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        ab7 ab7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((m41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                gg1 gg1Var = (gg1) obj;
                Context context = gg1Var.getContext();
                v11.u(context, "https://fragment.com/username/" + ((hg1) gg1Var.N).e.r);
                return;
            case 2:
                ((ih1) obj).finishFragment();
                return;
            case 3:
                ((xw0) obj).run();
                return;
            case 4:
                u52 u52Var = (u52) obj;
                i1d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                return;
            case 5:
                ed4 ed4Var = (ed4) obj;
                ad4 ad4Var = ed4Var.P;
                if (ad4Var != null && (ab7Var = ed4Var.Q) != null) {
                    ht7 ht7Var = (ht7) ad4Var;
                    if (ht7Var.o3 == 0) {
                        su7 su7Var = ht7Var.F3.o0;
                        TLRPC.Message message = ab7Var.k;
                        su7Var.getClass();
                        String g = su7.g(message);
                        HashSet hashSet = su7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        su7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gg5 gg5Var = (gg5) obj;
                dg5 dg5Var = gg5Var.J;
                if (dg5Var != null && (groupCallMessage = gg5Var.I) != null) {
                    ((yd5) dg5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                bb6 bb6Var = ((ta6) obj).c;
                mo0.y0(bb6Var.n1, bb6Var.H0, bb6Var.R1, null);
                return;
            case 9:
                ((xm6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((klb) obj).S1.T();
                return;
            case 12:
                t4d t4dVar = (t4d) obj;
                i1d.P0(t4d.f0(t4dVar), t4dVar.getResourceProvider(), t4dVar.getParentActivity());
                return;
            default:
                j5d j5dVar = (j5d) obj;
                i1d.P0(j5d.e0(j5dVar), j5dVar.getResourceProvider(), j5dVar.getParentActivity());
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
                textPaint.setColor(cyb.u0(cyb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(cyb.u0(cyb.D6, ((ed4) obj).b));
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
                int i = cyb.Rc;
                bb6 bb6Var = ((ta6) obj).c;
                int i2 = bb6.N2;
                textPaint.setColor(cyb.u0(i, bb6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((eu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((t4d) obj).getThemedColor(cyb.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((j5d) obj).getThemedColor(cyb.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
