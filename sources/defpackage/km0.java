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
public final class km0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public km0(Object obj, byte b) {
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
                ((qm0) obj).getOutline(outline);
                return;
            case 1:
                pu puVar = (pu) obj;
                zs0 zs0Var = (zs0) puVar.c;
                RectF rectF = (RectF) puVar.b;
                t63 t63Var = zs0.F;
                zs0Var.i0(rectF);
                dq dqVar = zs0Var.s;
                if (dqVar != null) {
                    float height = ((RectF) dqVar.a).height() / 2.0f;
                    float m0 = zs0Var.m0();
                    f2 = Math.min(bm.U1(height, m0, zs0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((za1) obj).d);
                return;
            case 3:
                kw1 kw1Var = (kw1) obj;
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
                outline.setOval(0, 0, bm.e3(kw1Var.e8(), kw1Var.T7()), bm.e3(kw1Var.e8(), kw1Var.T7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                float f3 = f32Var.P1[1];
                wc1 wc1Var = f32Var.G4;
                if (wc1Var != null) {
                    f = wc1Var.d() + bm.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((f32Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = bm.X1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = bm.P;
                    rectF2.set(bh4.A(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.G1), Math.max(chatAttachAlertPhotoLayout.D1, chatAttachAlertPhotoLayout.r0(view)), chatAttachAlertPhotoLayout.F1, Math.min(chatAttachAlertPhotoLayout.E1, chatAttachAlertPhotoLayout.q0(view)));
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.n0) {
                    int M = bm.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.l0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                int M2 = bm.M(16.0f);
                q72 q72Var = (q72) obj;
                if ((view.getTag() instanceof Integer) && q72Var.N(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((lb7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), bm.M(8.0f));
                return;
            case 7:
                int M3 = bm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, bm.M(12.0f) + aVar.getBottom(), view.getWidth() - bm.M(12.0f), bm.M(16.0f) + view.getMeasuredHeight(), bm.M(16.0f));
                return;
            case 8:
                msc mscVar = (msc) obj;
                float f4 = mscVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), mscVar.R);
                        return;
                    }
                } else if (!mscVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (mscVar.N) {
                        f2 = bm.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                yuc yucVar = (yuc) obj;
                int i3 = (yucVar.b > 1.0f ? 1 : (yucVar.b == 1.0f ? 0 : -1));
                float f5 = yucVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) yucVar.O, (int) (view.getMeasuredWidth() - yucVar.P), (int) (view.getMeasuredHeight() - yucVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) yucVar.O, (int) (view.getMeasuredWidth() - yucVar.P), (int) (view.getMeasuredHeight() - yucVar.O), yucVar.b);
                    return;
                }
        }
    }
}
