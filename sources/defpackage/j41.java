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
        pa7 pa7Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((m41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                eg1 eg1Var = (eg1) obj;
                Context context = eg1Var.getContext();
                v11.u(context, "https://fragment.com/username/" + ((fg1) eg1Var.N).e.r);
                return;
            case 2:
                ((hh1) obj).finishFragment();
                return;
            case 3:
                ((cw0) obj).run();
                return;
            case 4:
                y52 y52Var = (y52) obj;
                ozc.O0(y52Var.J, y52Var.c, y52Var.getContext());
                return;
            case 5:
                qc4 qc4Var = (qc4) obj;
                mc4 mc4Var = qc4Var.P;
                if (mc4Var != null && (pa7Var = qc4Var.Q) != null) {
                    us7 us7Var = (us7) mc4Var;
                    if (us7Var.o3 == 0) {
                        fu7 fu7Var = us7Var.F3.o0;
                        TLRPC.Message message = pa7Var.k;
                        fu7Var.getClass();
                        String g = fu7.g(message);
                        HashSet hashSet = fu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        fu7Var.b.a(message);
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
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                fa6 fa6Var = ((x96) obj).c;
                lo0.y0(fa6Var.n1, fa6Var.H0, fa6Var.R1, null);
                return;
            case 9:
                ((am6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((wjb) obj).S1.T();
                return;
            case 12:
                a3d a3dVar = (a3d) obj;
                ozc.O0(a3d.e0(a3dVar), a3dVar.getResourceProvider(), a3dVar.getParentActivity());
                return;
            default:
                q3d q3dVar = (q3d) obj;
                ozc.O0(q3d.d0(q3dVar), q3dVar.getResourceProvider(), q3dVar.getParentActivity());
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
                textPaint.setColor(nwb.w0(nwb.Di, ((y52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(nwb.w0(nwb.J6, ((qc4) obj).b));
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
                int i = nwb.Xc;
                fa6 fa6Var = ((x96) obj).c;
                int i2 = fa6.N2;
                textPaint.setColor(nwb.w0(i, fa6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((lt8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((a3d) obj).getThemedColor(nwb.Di));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((q3d) obj).getThemedColor(nwb.Di));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
