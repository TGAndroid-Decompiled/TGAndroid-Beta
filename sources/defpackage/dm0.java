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
public final class dm0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public dm0(Object obj, byte b) {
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
                ((jm0) obj).getOutline(outline);
                return;
            case 1:
                su suVar = (su) obj;
                rs0 rs0Var = (rs0) suVar.c;
                RectF rectF = (RectF) suVar.b;
                r53 r53Var = rs0.F;
                rs0Var.i0(rectF);
                eq eqVar = rs0Var.s;
                if (eqVar != null) {
                    float height = ((RectF) eqVar.a).height() / 2.0f;
                    float m0 = rs0Var.m0();
                    f2 = Math.min(hm.R1(height, m0, rs0Var.x), Math.max(height, m0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((qa1) obj).d);
                return;
            case 3:
                zv1 zv1Var = (zv1) obj;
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
                outline.setOval(0, 0, hm.b3(zv1Var.f8(), zv1Var.U7()), hm.b3(zv1Var.f8(), zv1Var.U7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                float f3 = o22Var.D2[1];
                nc1 nc1Var = o22Var.B4;
                if (nc1Var != null) {
                    f = nc1Var.d() + hm.L(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((o22Var.b.getTranslationY() + ((f3 - f) + chatAttachAlertPhotoLayout.b1)) - chatAttachAlertPhotoLayout.Q.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.c0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.e0) {
                    min = hm.U1(chatAttachAlertPhotoLayout.f0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.e0;
                if (z) {
                    RectF rectF2 = hm.P;
                    float f4 = chatAttachAlertPhotoLayout.u1;
                    float f5 = 1.0f - chatAttachAlertPhotoLayout.f0;
                    rectF2.set((0.0f * f5) + f4, (f5 * chatAttachAlertPhotoLayout.a0) + chatAttachAlertPhotoLayout.r1, chatAttachAlertPhotoLayout.t1, chatAttachAlertPhotoLayout.s1);
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.c0) {
                    int L = hm.L(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.a0, view.getMeasuredWidth() + L, Math.min(min, view.getMeasuredHeight()) + L, L);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                ma8 ma8Var = (ma8) view;
                if (ma8Var.getTag() != null) {
                    int intValue = ((Integer) ma8Var.getTag()).intValue();
                    x62 x62Var = (x62) obj;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = x62Var.w;
                    if (x62Var.d && chatAttachAlertPhotoLayout2.U0 == chatAttachAlertPhotoLayout2.V0 && !chatAttachAlertPhotoLayout2.P0) {
                        intValue++;
                    }
                    if (chatAttachAlertPhotoLayout2.l1) {
                        intValue++;
                    }
                    if (intValue == 0) {
                        int L2 = hm.L(16.0f);
                        outline.setRoundRect(0, 0, view.getMeasuredWidth() + L2, view.getMeasuredHeight() + L2, L2);
                        return;
                    } else if (intValue == chatAttachAlertPhotoLayout2.N0 - 1) {
                        int L3 = hm.L(16.0f);
                        outline.setRoundRect(-L3, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + L3, L3);
                        return;
                    } else {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    }
                }
                return;
            case 6:
                outline.setRoundRect(0, ((n77) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), hm.L(8.0f));
                return;
            case 7:
                int L4 = hm.L(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(L4, hm.L(12.0f) + aVar.getBottom(), view.getWidth() - hm.L(12.0f), hm.L(16.0f) + view.getMeasuredHeight(), hm.L(16.0f));
                return;
            case 8:
                wmc wmcVar = (wmc) obj;
                float f6 = wmcVar.R;
                if (f6 >= 0.0f) {
                    if (f6 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), wmcVar.R);
                        return;
                    }
                } else if (!wmcVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (wmcVar.N) {
                        f2 = hm.L(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                kpc kpcVar = (kpc) obj;
                int i3 = (kpcVar.b > 1.0f ? 1 : (kpcVar.b == 1.0f ? 0 : -1));
                float f7 = kpcVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f7, (int) kpcVar.O, (int) (view.getMeasuredWidth() - kpcVar.P), (int) (view.getMeasuredHeight() - kpcVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f7, (int) kpcVar.O, (int) (view.getMeasuredWidth() - kpcVar.P), (int) (view.getMeasuredHeight() - kpcVar.O), kpcVar.b);
                    return;
                }
        }
    }
}
