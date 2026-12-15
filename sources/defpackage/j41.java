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
        db7 db7Var;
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
                m1d.P0(u52Var.J, u52Var.c, u52Var.getContext());
                return;
            case 5:
                fd4 fd4Var = (fd4) obj;
                bd4 bd4Var = fd4Var.P;
                if (bd4Var != null && (db7Var = fd4Var.Q) != null) {
                    kt7 kt7Var = (kt7) bd4Var;
                    if (kt7Var.o3 == 0) {
                        vu7 vu7Var = kt7Var.F3.o0;
                        TLRPC.Message message = db7Var.k;
                        vu7Var.getClass();
                        String g = vu7.g(message);
                        HashSet hashSet = vu7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        vu7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                jg5 jg5Var = (jg5) obj;
                gg5 gg5Var = jg5Var.J;
                if (gg5Var != null && (groupCallMessage = jg5Var.I) != null) {
                    ((be5) gg5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).R(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                eb6 eb6Var = ((wa6) obj).c;
                mo0.y0(eb6Var.n1, eb6Var.H0, eb6Var.R1, null);
                return;
            case 9:
                ((an6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((plb) obj).S1.T();
                return;
            case 12:
                x4d x4dVar = (x4d) obj;
                m1d.P0(x4d.f0(x4dVar), x4dVar.getResourceProvider(), x4dVar.getParentActivity());
                return;
            default:
                n5d n5dVar = (n5d) obj;
                m1d.P0(n5d.e0(n5dVar), n5dVar.getResourceProvider(), n5dVar.getParentActivity());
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
                textPaint.setColor(gyb.u0(gyb.xi, ((u52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(gyb.u0(gyb.D6, ((fd4) obj).b));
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
                int i = gyb.Rc;
                eb6 eb6Var = ((wa6) obj).c;
                int i2 = eb6.N2;
                textPaint.setColor(gyb.u0(i, eb6Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((hu8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((x4d) obj).getThemedColor(gyb.xi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((n5d) obj).getThemedColor(gyb.xi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
