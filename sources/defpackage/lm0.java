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
public final class lm0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public lm0(Object obj, byte b) {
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
                ((rm0) obj).getOutline(outline);
                return;
            case 1:
                f6a f6aVar = (f6a) obj;
                zs0 zs0Var = (zs0) f6aVar.c;
                RectF rectF = (RectF) f6aVar.b;
                r63 r63Var = zs0.F;
                zs0Var.j0(rectF);
                dq dqVar = zs0Var.s;
                if (dqVar != null) {
                    float height = ((RectF) dqVar.a).height() / 2.0f;
                    float n0 = zs0Var.n0();
                    f2 = Math.min(am.U1(height, n0, zs0Var.x), Math.max(height, n0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((za1) obj).d);
                return;
            case 3:
                hw1 hw1Var = (hw1) obj;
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
                outline.setOval(0, 0, am.e3(hw1Var.f8(), hw1Var.U7()), am.e3(hw1Var.f8(), hw1Var.U7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                float f3 = b32Var.P1[1];
                wc1 wc1Var = b32Var.G4;
                if (wc1Var != null) {
                    f = wc1Var.d() + am.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((b32Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = am.X1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = am.P;
                    rectF2.set(ah4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = am.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = am.M(16.0f);
                n72 n72Var = (n72) obj;
                if ((view.getTag() instanceof Integer) && n72Var.N(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((ya7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), am.M(8.0f));
                return;
            case 7:
                int M3 = am.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, am.M(12.0f) + aVar.getBottom(), view.getWidth() - am.M(12.0f), am.M(16.0f) + view.getMeasuredHeight(), am.M(16.0f));
                return;
            case 8:
                dsc dscVar = (dsc) obj;
                float f4 = dscVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), dscVar.R);
                        return;
                    }
                } else if (!dscVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (dscVar.N) {
                        f2 = am.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                puc pucVar = (puc) obj;
                int i3 = (pucVar.b > 1.0f ? 1 : (pucVar.b == 1.0f ? 0 : -1));
                float f5 = pucVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) pucVar.O, (int) (view.getMeasuredWidth() - pucVar.P), (int) (view.getMeasuredHeight() - pucVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) pucVar.O, (int) (view.getMeasuredWidth() - pucVar.P), (int) (view.getMeasuredHeight() - pucVar.O), pucVar.b);
                    return;
                }
        }
    }
}
