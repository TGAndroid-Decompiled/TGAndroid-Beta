package defpackage;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
import org.telegram.ui.PremiumPreviewFragment;
public final class cn0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public cn0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float f;
        a aVar;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                ((in0) this.b).getOutline(outline);
                return;
            case 1:
                p8a p8aVar = (p8a) this.b;
                kt0 kt0Var = (kt0) p8aVar.c;
                RectF rectF = (RectF) p8aVar.b;
                i63 i63Var = kt0.I;
                kt0Var.q0(rectF);
                qq qqVar = kt0Var.s;
                if (qqVar != null) {
                    float height = ((RectF) qqVar.a).height() / 2.0f;
                    float u0 = kt0Var.u0();
                    f2 = Math.min(nm.V1(height, u0, kt0Var.x), Math.max(height, u0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((fb1) this.b).d);
                return;
            case 3:
                yv1 yv1Var = (yv1) this.b;
                ImageReceiver imageReceiver = (ImageReceiver) view.getTag(2131296593);
                if (imageReceiver != null) {
                    int[] iArr = imageReceiver.a1;
                    int i = 0;
                    for (int i2 = 0; i2 < 4; i2++) {
                        i = Math.max(i, iArr[i2]);
                    }
                    outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), i);
                    return;
                }
                outline.setOval(0, 0, nm.g3(yv1Var.p8(), apa.B0), nm.g3(yv1Var.p8(), apa.B0));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                float f3 = w22Var.S1[1];
                bd1 bd1Var = w22Var.J4;
                if (bd1Var != null) {
                    f = bd1Var.d() + nm.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((w22Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = nm.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = nm.P;
                    rectF2.set(sh4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.u0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = nm.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = nm.M(16.0f);
                h72 h72Var = (h72) this.b;
                if ((view.getTag() instanceof Integer) && h72Var.O(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                if (((s) this.b).Z1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    return;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    return;
                }
            case 7:
                outline.setRoundRect(0, ((wc7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), nm.M(8.0f));
                return;
            case 8:
                int M3 = nm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, nm.M(12.0f) + aVar.getBottom(), view.getWidth() - nm.M(12.0f), nm.M(16.0f) + view.getMeasuredHeight(), nm.M(16.0f));
                return;
            case 9:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - ((d1a) this.b).X) * nm.M(12.0f));
                return;
            case 10:
                skf skfVar = (skf) this.b;
                float f4 = skfVar.U;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), skfVar.U);
                        return;
                    }
                } else if (!skfVar.Q) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (skfVar.Q) {
                        f2 = nm.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                enf enfVar = (enf) this.b;
                int i3 = (enfVar.b > 1.0f ? 1 : (enfVar.b == 1.0f ? 0 : -1));
                float f5 = enfVar.S;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) enfVar.R, (int) (view.getMeasuredWidth() - enfVar.S), (int) (view.getMeasuredHeight() - enfVar.R));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) enfVar.R, (int) (view.getMeasuredWidth() - enfVar.S), (int) (view.getMeasuredHeight() - enfVar.R), enfVar.b);
                    return;
                }
        }
    }
}
