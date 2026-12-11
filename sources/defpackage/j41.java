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
        ca7 ca7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((m41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                cg1 cg1Var = (cg1) obj;
                Context context = cg1Var.getContext();
                v11.u(context, "https://fragment.com/username/" + ((dg1) cg1Var.N).e.r);
                return;
            case 2:
                ((fh1) obj).finishFragment();
                return;
            case 3:
                ((xw0) obj).run();
                return;
            case 4:
                u52 u52Var = (u52) obj;
                hzc.P0(u52Var.J, u52Var.c, u52Var.getContext());
                return;
            case 5:
                oc4 oc4Var = (oc4) obj;
                kc4 kc4Var = oc4Var.P;
                if (kc4Var != null && (ca7Var = oc4Var.Q) != null) {
                    hs7 hs7Var = (hs7) kc4Var;
                    if (hs7Var.o3 == 0) {
                        tt7 tt7Var = hs7Var.F3.o0;
                        TLRPC.Message message = ca7Var.k;
                        tt7Var.getClass();
                        String g = tt7.g(message);
                        HashSet hashSet = tt7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        tt7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                jf5 jf5Var = (jf5) obj;
                gf5 gf5Var = jf5Var.J;
                if (gf5Var != null && (groupCallMessage = jf5Var.I) != null) {
                    ((bd5) gf5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                da6 da6Var = ((v96) obj).c;
                mo0.y0(da6Var.n1, da6Var.H0, da6Var.R1, null);
                return;
            case 9:
                ((zl6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((rjb) obj).S1.T();
                return;
            case 12:
                p2d p2dVar = (p2d) obj;
                hzc.P0(p2d.f0(p2dVar), p2dVar.getResourceProvider(), p2dVar.getParentActivity());
                return;
            default:
                g3d g3dVar = (g3d) obj;
                hzc.P0(g3d.e0(g3dVar), g3dVar.getResourceProvider(), g3dVar.getParentActivity());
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
                textPaint.setColor(jwb.w0(jwb.Di, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(jwb.w0(jwb.J6, ((oc4) obj).b));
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
                int i = jwb.Xc;
                da6 da6Var = ((v96) obj).c;
                int i2 = da6.N2;
                textPaint.setColor(jwb.w0(i, da6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((bt8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((p2d) obj).getThemedColor(jwb.Di));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((g3d) obj).getThemedColor(jwb.Di));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
