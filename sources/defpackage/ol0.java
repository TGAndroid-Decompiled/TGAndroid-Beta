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
public final class ol0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public ol0(Object obj, byte b) {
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
                ((ul0) obj).getOutline(outline);
                return;
            case 1:
                rt rtVar = (rt) obj;
                cs0 cs0Var = (cs0) rtVar.c;
                RectF rectF = (RectF) rtVar.b;
                q53 q53Var = cs0.F;
                cs0Var.h0(rectF);
                dp dpVar = cs0Var.s;
                if (dpVar != null) {
                    float height = ((RectF) dpVar.a).height() / 2.0f;
                    float l0 = cs0Var.l0();
                    f2 = Math.min(gl.S1(height, l0, cs0Var.x), Math.max(height, l0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((ca1) obj).d);
                return;
            case 3:
                ov1 ov1Var = (ov1) obj;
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
                outline.setOval(0, 0, gl.c3(ov1Var.d8(), ov1Var.S7()), gl.c3(ov1Var.d8(), ov1Var.S7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                float f3 = j22Var.P1[1];
                zb1 zb1Var = j22Var.G4;
                if (zb1Var != null) {
                    f = zb1Var.d() + gl.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((j22Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = gl.V1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = gl.P;
                    rectF2.set(nf4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = gl.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = gl.M(16.0f);
                u62 u62Var = (u62) obj;
                if ((view.getTag() instanceof Integer) && u62Var.N(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((v87) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), gl.M(8.0f));
                return;
            case 7:
                int M3 = gl.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, gl.M(12.0f) + aVar.getBottom(), view.getWidth() - gl.M(12.0f), gl.M(16.0f) + view.getMeasuredHeight(), gl.M(16.0f));
                return;
            case 8:
                woc wocVar = (woc) obj;
                float f4 = wocVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), wocVar.R);
                        return;
                    }
                } else if (!wocVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (wocVar.N) {
                        f2 = gl.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                krc krcVar = (krc) obj;
                int i3 = (krcVar.b > 1.0f ? 1 : (krcVar.b == 1.0f ? 0 : -1));
                float f5 = krcVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) krcVar.O, (int) (view.getMeasuredWidth() - krcVar.P), (int) (view.getMeasuredHeight() - krcVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) krcVar.O, (int) (view.getMeasuredWidth() - krcVar.P), (int) (view.getMeasuredHeight() - krcVar.O), krcVar.b);
                    return;
                }
        }
    }
}
