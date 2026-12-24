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
public final class g41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public g41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        fc7 fc7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                dg1 dg1Var = (dg1) obj;
                Context context = dg1Var.getContext();
                s11.u(context, "https://fragment.com/username/" + ((eg1) dg1Var.N).e.r);
                return;
            case 2:
                ((fh1) obj).finishFragment();
                return;
            case 3:
                ((tw0) obj).run();
                return;
            case 4:
                o52 o52Var = (o52) obj;
                s4d.P0(o52Var.J, o52Var.c, o52Var.getContext());
                return;
            case 5:
                cd4 cd4Var = (cd4) obj;
                yc4 yc4Var = cd4Var.Q;
                if (yc4Var != null && (fc7Var = cd4Var.R) != null) {
                    nu7 nu7Var = (nu7) yc4Var;
                    if (nu7Var.n3 == 0) {
                        yv7 yv7Var = nu7Var.C3.q0;
                        TLRPC.Message message = fc7Var.k;
                        yv7Var.getClass();
                        String g = yv7.g(message);
                        HashSet hashSet = yv7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        yv7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                vg5 vg5Var = (vg5) obj;
                sg5 sg5Var = vg5Var.J;
                if (sg5Var != null && (groupCallMessage = vg5Var.I) != null) {
                    ((le5) sg5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).O()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                qb6 qb6Var = ((ib6) obj).c;
                ko0.z0(qb6Var.n1, qb6Var.H0, qb6Var.R1, null);
                return;
            case 9:
                ((nn6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((onb) obj).S1.T();
                return;
            case 12:
                e8d e8dVar = (e8d) obj;
                s4d.P0(e8d.e0(e8dVar), e8dVar.getResourceProvider(), e8dVar.getParentActivity());
                return;
            default:
                u8d u8dVar = (u8d) obj;
                s4d.P0(u8d.d0(u8dVar), u8dVar.getResourceProvider(), u8dVar.getParentActivity());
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
                textPaint.setColor(p0c.u0(p0c.xi, ((o52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(p0c.u0(p0c.D6, ((cd4) obj).b));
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
                int i = p0c.Rc;
                qb6 qb6Var = ((ib6) obj).c;
                int i2 = qb6.N2;
                textPaint.setColor(p0c.u0(i, qb6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((yv8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((e8d) obj).getThemedColor(p0c.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((u8d) obj).getThemedColor(p0c.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
