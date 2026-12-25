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
public final class bo0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public bo0(Object obj, byte b) {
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
                ((ho0) this.b).getOutline(outline);
                return;
            case 1:
                xfa xfaVar = (xfa) this.b;
                mu0 mu0Var = (mu0) xfaVar.c;
                RectF rectF = (RectF) xfaVar.b;
                k93 k93Var = mu0.I;
                mu0Var.p0(rectF);
                fr frVar = mu0Var.s;
                if (frVar != null) {
                    float height = ((RectF) frVar.a).height() / 2.0f;
                    float t0 = mu0Var.t0();
                    f2 = Math.min(cn.V1(height, t0, mu0Var.x), Math.max(height, t0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((qc1) this.b).d);
                return;
            case 3:
                wx1 wx1Var = (wx1) this.b;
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
                outline.setOval(0, 0, cn.f3(wx1Var.m8(), xwa.B0), cn.f3(wx1Var.m8(), xwa.B0));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                float f3 = y42Var.S1[1];
                ne1 ne1Var = y42Var.J4;
                if (ne1Var != null) {
                    f = ne1Var.d() + cn.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((y42Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.q0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.s0) {
                    min = cn.Y1(chatAttachAlertPhotoLayout.t0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.s0;
                if (z) {
                    RectF rectF2 = cn.P;
                    rectF2.set(pl4.z(1.0f, chatAttachAlertPhotoLayout.t0, 0.0f, chatAttachAlertPhotoLayout.P1), Math.max(chatAttachAlertPhotoLayout.M1, chatAttachAlertPhotoLayout.v0(view)), chatAttachAlertPhotoLayout.O1, Math.min(chatAttachAlertPhotoLayout.N1, chatAttachAlertPhotoLayout.t0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.q0) {
                    int M = cn.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.o0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = cn.M(16.0f);
                l92 l92Var = (l92) this.b;
                if ((view.getTag() instanceof Integer) && l92Var.O(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                if (((s) this.b).Y1 != null) {
                    outline.setRect(0, 0, view.getWidth(), view.getHeight());
                    return;
                } else {
                    outline.setOval(0, 0, view.getWidth(), view.getHeight());
                    return;
                }
            case 7:
                outline.setRoundRect(0, ((mi7) this.b).a0 + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), cn.M(8.0f));
                return;
            case 8:
                int M3 = cn.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) this.b)).actionBar;
                outline.setRoundRect(M3, cn.M(12.0f) + aVar.getBottom(), view.getWidth() - cn.M(12.0f), cn.M(16.0f) + view.getMeasuredHeight(), cn.M(16.0f));
                return;
            case 9:
                o5d o5dVar = (o5d) this.b;
                float f4 = o5dVar.U;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), o5dVar.U);
                        return;
                    }
                } else if (!o5dVar.Q) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (o5dVar.Q) {
                        f2 = cn.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                f8d f8dVar = (f8d) this.b;
                int i3 = (f8dVar.b > 1.0f ? 1 : (f8dVar.b == 1.0f ? 0 : -1));
                float f5 = f8dVar.S;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) f8dVar.R, (int) (view.getMeasuredWidth() - f8dVar.S), (int) (view.getMeasuredHeight() - f8dVar.R));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) f8dVar.R, (int) (view.getMeasuredWidth() - f8dVar.S), (int) (view.getMeasuredHeight() - f8dVar.R), f8dVar.b);
                    return;
                }
        }
    }
}
