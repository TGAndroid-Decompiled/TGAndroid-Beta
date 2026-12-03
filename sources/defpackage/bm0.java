package defpackage;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PremiumPreviewFragment;
public final class bm0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public bm0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float f;
        a aVar;
        byte b = this.a;
        float f2 = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hm0) obj).getOutline(outline);
                return;
            case 1:
                fu fuVar = (fu) obj;
                ps0 ps0Var = (ps0) fuVar.c;
                RectF rectF = (RectF) fuVar.b;
                k63 k63Var = ps0.F;
                ps0Var.i0(rectF);
                rp rpVar = ps0Var.s;
                if (rpVar != null) {
                    float height = ((RectF) rpVar.a).height() / 2.0f;
                    float m0 = ps0Var.m0();
                    f2 = Math.min(pl.T1(height, m0, ps0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((pa1) obj).d);
                return;
            case 3:
                cw1 cw1Var = (cw1) obj;
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(2131296593);
                if (imageReceiver != null) {
                    int[] iArr = imageReceiver.X0;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        i = Math.max(i, iArr[i2]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i);
                    return;
                }
                outline.setOval(0, 0, pl.d3(cw1Var.e8(), cw1Var.T7()), pl.d3(cw1Var.e8(), cw1Var.T7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                float f3 = x22Var.P1[1];
                mc1 mc1Var = x22Var.G4;
                if (mc1Var != null) {
                    f = mc1Var.d() + pl.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((x22Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = pl.W1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = pl.P;
                    rectF2.set(en4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = pl.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = pl.M(16.0f);
                i72 i72Var = (i72) obj;
                if ((view.getTag() instanceof Integer) && i72Var.N(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((q97) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), pl.M(8.0f));
                return;
            case 7:
                int M3 = pl.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, pl.M(12.0f) + aVar.getBottom(), view.getWidth() - pl.M(12.0f), pl.M(16.0f) + view.getMeasuredHeight(), pl.M(16.0f));
                return;
            case 8:
                xpc xpcVar = (xpc) obj;
                float f4 = xpcVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), xpcVar.R);
                        return;
                    }
                } else if (!xpcVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (xpcVar.N) {
                        f2 = pl.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                ksc kscVar = (ksc) obj;
                int i3 = (kscVar.b > 1.0f ? 1 : (kscVar.b == 1.0f ? 0 : -1));
                float f5 = kscVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) kscVar.O, (int) (view.getMeasuredWidth() - kscVar.P), (int) (view.getMeasuredHeight() - kscVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) kscVar.O, (int) (view.getMeasuredWidth() - kscVar.P), (int) (view.getMeasuredHeight() - kscVar.O), kscVar.b);
                    return;
                }
        }
    }
}
