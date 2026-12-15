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
        xa7 xa7Var;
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
                z0d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                return;
            case 5:
                cd4 cd4Var = (cd4) obj;
                yc4 yc4Var = cd4Var.P;
                if (yc4Var != null && (xa7Var = cd4Var.Q) != null) {
                    et7 et7Var = (et7) yc4Var;
                    if (et7Var.o3 == 0) {
                        pu7 pu7Var = et7Var.F3.o0;
                        TLRPC.Message message = xa7Var.k;
                        pu7Var.getClass();
                        String g = pu7.g(message);
                        HashSet hashSet = pu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        pu7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                eg5 eg5Var = (eg5) obj;
                bg5 bg5Var = eg5Var.J;
                if (bg5Var != null && (groupCallMessage = eg5Var.I) != null) {
                    ((wd5) bg5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                za6 za6Var = ((ra6) obj).c;
                mo0.y0(za6Var.n1, za6Var.H0, za6Var.R1, null);
                return;
            case 9:
                ((vm6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((dlb) obj).S1.T();
                return;
            case 12:
                j4d j4dVar = (j4d) obj;
                z0d.P0(j4d.f0(j4dVar), j4dVar.getResourceProvider(), j4dVar.getParentActivity());
                return;
            default:
                z4d z4dVar = (z4d) obj;
                z0d.P0(z4d.e0(z4dVar), z4dVar.getResourceProvider(), z4dVar.getParentActivity());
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
                textPaint.setColor(vxb.u0(vxb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(vxb.u0(vxb.D6, ((cd4) obj).b));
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
                int i = vxb.Rc;
                za6 za6Var = ((ra6) obj).c;
                int i2 = za6.N2;
                textPaint.setColor(vxb.u0(i, za6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((bu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((j4d) obj).getThemedColor(vxb.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((z4d) obj).getThemedColor(vxb.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
