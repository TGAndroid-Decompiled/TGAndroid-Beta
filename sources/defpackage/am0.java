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
public final class am0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public am0(Object obj, byte b) {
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
                ((gm0) obj).getOutline(outline);
                return;
            case 1:
                eu euVar = (eu) obj;
                os0 os0Var = (os0) euVar.c;
                RectF rectF = (RectF) euVar.b;
                j63 j63Var = os0.F;
                os0Var.i0(rectF);
                qp qpVar = os0Var.s;
                if (qpVar != null) {
                    float height = ((RectF) qpVar.a).height() / 2.0f;
                    float m0 = os0Var.m0();
                    f2 = Math.min(ol.S1(height, m0, os0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((oa1) obj).d);
                return;
            case 3:
                bw1 bw1Var = (bw1) obj;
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
                outline.setOval(0, 0, ol.c3(bw1Var.e8(), bw1Var.T7()), ol.c3(bw1Var.e8(), bw1Var.T7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                float f3 = w22Var.P1[1];
                lc1 lc1Var = w22Var.G4;
                if (lc1Var != null) {
                    f = lc1Var.d() + ol.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((w22Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = ol.V1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = ol.P;
                    rectF2.set(jg4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = ol.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = ol.M(16.0f);
                h72 h72Var = (h72) obj;
                if ((view.getTag() instanceof Integer) && h72Var.N(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((p97) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), ol.M(8.0f));
                return;
            case 7:
                int M3 = ol.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, ol.M(12.0f) + aVar.getBottom(), view.getWidth() - ol.M(12.0f), ol.M(16.0f) + view.getMeasuredHeight(), ol.M(16.0f));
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
                        f2 = ol.M(4.0f);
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
