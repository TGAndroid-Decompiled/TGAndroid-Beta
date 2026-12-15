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
        bb7 bb7Var;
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
                k1d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                return;
            case 5:
                fd4 fd4Var = (fd4) obj;
                bd4 bd4Var = fd4Var.P;
                if (bd4Var != null && (bb7Var = fd4Var.Q) != null) {
                    it7 it7Var = (it7) bd4Var;
                    if (it7Var.o3 == 0) {
                        tu7 tu7Var = it7Var.F3.o0;
                        TLRPC.Message message = bb7Var.k;
                        tu7Var.getClass();
                        String g = tu7.g(message);
                        HashSet hashSet = tu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        tu7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                hg5 hg5Var = (hg5) obj;
                eg5 eg5Var = hg5Var.J;
                if (eg5Var != null && (groupCallMessage = hg5Var.I) != null) {
                    ((zd5) eg5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                cb6 cb6Var = ((ua6) obj).c;
                mo0.y0(cb6Var.n1, cb6Var.H0, cb6Var.R1, null);
                return;
            case 9:
                ((ym6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((nlb) obj).S1.T();
                return;
            case 12:
                v4d v4dVar = (v4d) obj;
                k1d.P0(v4d.f0(v4dVar), v4dVar.getResourceProvider(), v4dVar.getParentActivity());
                return;
            default:
                l5d l5dVar = (l5d) obj;
                k1d.P0(l5d.e0(l5dVar), l5dVar.getResourceProvider(), l5dVar.getParentActivity());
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
                textPaint.setColor(eyb.u0(eyb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(eyb.u0(eyb.D6, ((fd4) obj).b));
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
                int i = eyb.Rc;
                cb6 cb6Var = ((ua6) obj).c;
                int i2 = cb6.N2;
                textPaint.setColor(eyb.u0(i, cb6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((fu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((v4d) obj).getThemedColor(eyb.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((l5d) obj).getThemedColor(eyb.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
