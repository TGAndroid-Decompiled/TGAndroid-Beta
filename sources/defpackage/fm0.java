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
public final class fm0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public fm0(Object obj, byte b) {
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
                ((lm0) obj).getOutline(outline);
                return;
            case 1:
                ku kuVar = (ku) obj;
                us0 us0Var = (us0) kuVar.c;
                RectF rectF = (RectF) kuVar.b;
                n63 n63Var = us0.F;
                us0Var.i0(rectF);
                wp wpVar = us0Var.s;
                if (wpVar != null) {
                    float height = ((RectF) wpVar.a).height() / 2.0f;
                    float m0 = us0Var.m0();
                    f2 = Math.min(ul.T1(height, m0, us0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ua1) obj).d);
                return;
            case 3:
                gw1 gw1Var = (gw1) obj;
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
                outline.setOval(0, 0, ul.d3(gw1Var.e8(), gw1Var.T7()), ul.d3(gw1Var.e8(), gw1Var.T7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                float f3 = b32Var.P1[1];
                rc1 rc1Var = b32Var.G4;
                if (rc1Var != null) {
                    f = rc1Var.d() + ul.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((b32Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = ul.W1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = ul.P;
                    rectF2.set(xg4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = ul.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = ul.M(16.0f);
                m72 m72Var = (m72) obj;
                if ((view.getTag() instanceof Integer) && m72Var.N(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((ga7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), ul.M(8.0f));
                return;
            case 7:
                int M3 = ul.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, ul.M(12.0f) + aVar.getBottom(), view.getWidth() - ul.M(12.0f), ul.M(16.0f) + view.getMeasuredHeight(), ul.M(16.0f));
                return;
            case 8:
                urc urcVar = (urc) obj;
                float f4 = urcVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), urcVar.R);
                        return;
                    }
                } else if (!urcVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (urcVar.N) {
                        f2 = ul.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                guc gucVar = (guc) obj;
                int i3 = (gucVar.b > 1.0f ? 1 : (gucVar.b == 1.0f ? 0 : -1));
                float f5 = gucVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) gucVar.O, (int) (view.getMeasuredWidth() - gucVar.P), (int) (view.getMeasuredHeight() - gucVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) gucVar.O, (int) (view.getMeasuredWidth() - gucVar.P), (int) (view.getMeasuredHeight() - gucVar.O), gucVar.b);
                    return;
                }
        }
    }
}
