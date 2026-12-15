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
                m7a m7aVar = (m7a) obj;
                zs0 zs0Var = (zs0) m7aVar.c;
                RectF rectF = (RectF) m7aVar.b;
                f73 f73Var = zs0.F;
                zs0Var.j0(rectF);
                eq eqVar = zs0Var.s;
                if (eqVar != null) {
                    float height = ((RectF) eqVar.a).height() / 2.0f;
                    float n0 = zs0Var.n0();
                    f2 = Math.min(bm.U1(height, n0, zs0Var.x), Math.max(height, n0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((cb1) obj).d);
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
                outline.setOval(0, 0, bm.e3(gw1Var.b8(), gw1Var.Q7()), bm.e3(gw1Var.b8(), gw1Var.Q7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                float f3 = b32Var.P1[1];
                zc1 zc1Var = b32Var.G4;
                if (zc1Var != null) {
                    f = zc1Var.d() + bm.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((b32Var.d.getTranslationY() + (f3 - f)) - view.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.n0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.p0) {
                    min = bm.X1(chatAttachAlertPhotoLayout.q0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.p0;
                if (z) {
                    RectF rectF2 = bm.P;
                    rectF2.set(io4.z(1.0f, chatAttachAlertPhotoLayout.q0, 0.0f, chatAttachAlertPhotoLayout.S1), Math.max(chatAttachAlertPhotoLayout.P1, chatAttachAlertPhotoLayout.w0(view)), chatAttachAlertPhotoLayout.R1, Math.min(chatAttachAlertPhotoLayout.Q1, chatAttachAlertPhotoLayout.v0(view)));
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
                n72 n72Var = (n72) obj;
                if ((view.getTag() instanceof Integer) && n72Var.O(((Integer) view.getTag()).intValue()) == 0) {
                    outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                    return;
                } else {
                    outline.setRoundRect(-M2, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M2, M2);
                    return;
                }
            case 6:
                outline.setRoundRect(0, ((wb7) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), bm.M(8.0f));
                return;
            case 7:
                int M3 = bm.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M3, bm.M(12.0f) + aVar.getBottom(), view.getWidth() - bm.M(12.0f), bm.M(16.0f) + view.getMeasuredHeight(), bm.M(16.0f));
                return;
            case 8:
                euc eucVar = (euc) obj;
                float f4 = eucVar.R;
                if (f4 >= 0.0f) {
                    if (f4 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), eucVar.R);
                        return;
                    }
                } else if (!eucVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (eucVar.N) {
                        f2 = bm.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                qwc qwcVar = (qwc) obj;
                int i3 = (qwcVar.b > 1.0f ? 1 : (qwcVar.b == 1.0f ? 0 : -1));
                float f5 = qwcVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f5, (int) qwcVar.O, (int) (view.getMeasuredWidth() - qwcVar.P), (int) (view.getMeasuredHeight() - qwcVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f5, (int) qwcVar.O, (int) (view.getMeasuredWidth() - qwcVar.P), (int) (view.getMeasuredHeight() - qwcVar.O), qwcVar.b);
                    return;
                }
        }
    }
}
