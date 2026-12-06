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
public final class e41 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public e41(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        k97 k97Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                ag1 ag1Var = (ag1) obj;
                Context context = ag1Var.getContext();
                q11.u(context, "https://fragment.com/username/" + ((bg1) ag1Var.N).e.r);
                return;
            case 2:
                ((dh1) obj).finishFragment();
                return;
            case 3:
                ((xv0) obj).run();
                return;
            case 4:
                u52 u52Var = (u52) obj;
                wyc.O0(u52Var.J, u52Var.c, u52Var.getContext());
                return;
            case 5:
                mc4 mc4Var = (mc4) obj;
                ic4 ic4Var = mc4Var.P;
                if (ic4Var != null && (k97Var = mc4Var.Q) != null) {
                    mr7 mr7Var = (mr7) ic4Var;
                    if (mr7Var.o3 == 0) {
                        at7 at7Var = mr7Var.F3.o0;
                        TLRPC.Message message = k97Var.k;
                        at7Var.getClass();
                        String g = at7.g(message);
                        HashSet hashSet = at7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        at7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                fe5 fe5Var = (fe5) obj;
                ce5 ce5Var = fe5Var.J;
                if (ce5Var != null && (groupCallMessage = fe5Var.I) != null) {
                    ((wb5) ce5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                z86 z86Var = ((r86) obj).c;
                go0.y0(z86Var.n1, z86Var.H0, z86Var.R1, null);
                return;
            case 9:
                ((uk6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((ajb) obj).S1.T();
                return;
            case 12:
                e2d e2dVar = (e2d) obj;
                wyc.O0(e2d.e0(e2dVar), e2dVar.getResourceProvider(), e2dVar.getParentActivity());
                return;
            default:
                u2d u2dVar = (u2d) obj;
                wyc.O0(u2d.d0(u2dVar), u2dVar.getResourceProvider(), u2dVar.getParentActivity());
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
                textPaint.setColor(svb.w0(svb.Di, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(svb.w0(svb.J6, ((mc4) obj).b));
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
                int i = svb.Xc;
                z86 z86Var = ((r86) obj).c;
                int i2 = z86.N2;
                textPaint.setColor(svb.w0(i, z86Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((gs8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((e2d) obj).getThemedColor(svb.Di));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((u2d) obj).getThemedColor(svb.Di));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
