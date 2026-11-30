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
public final class dl0 extends ViewOutlineProvider {
    public final byte a;
    public final Object b;

    public dl0(Object obj, byte b) {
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
                ((jl0) obj).getOutline(outline);
                return;
            case 1:
                st stVar = (st) obj;
                rr0 rr0Var = (rr0) stVar.c;
                RectF rectF = (RectF) stVar.b;
                v43 v43Var = rr0.F;
                rr0Var.h0(rectF);
                ep epVar = rr0Var.s;
                if (epVar != null) {
                    float height = ((RectF) epVar.a).height() / 2.0f;
                    float l0 = rr0Var.l0();
                    f2 = Math.min(hl.S1(height, l0, rr0Var.x), Math.max(height, l0));
                }
                outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, f2);
                return;
            case 2:
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ((q91) obj).d);
                return;
            case 3:
                cv1 cv1Var = (cv1) obj;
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
                outline.setOval(0, 0, hl.c3(cv1Var.d8(), cv1Var.S7()), hl.c3(cv1Var.d8(), cv1Var.S7()));
                return;
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                float f3 = s12Var.D2[1];
                ob1 ob1Var = s12Var.B4;
                if (ob1Var != null) {
                    f = ob1Var.d() + hl.M(16.0f);
                } else {
                    f = 0.0f;
                }
                int min = (int) Math.min((s12Var.b.getTranslationY() + ((f3 - f) + chatAttachAlertPhotoLayout.b1)) - chatAttachAlertPhotoLayout.Q.getTranslationY(), view.getMeasuredHeight());
                if (chatAttachAlertPhotoLayout.c0) {
                    min = view.getMeasuredHeight();
                } else if (chatAttachAlertPhotoLayout.e0) {
                    min = hl.V1(chatAttachAlertPhotoLayout.f0, min, view.getMeasuredHeight());
                }
                boolean z = chatAttachAlertPhotoLayout.e0;
                if (z) {
                    RectF rectF2 = hl.P;
                    float f4 = chatAttachAlertPhotoLayout.u1;
                    float f5 = 1.0f - chatAttachAlertPhotoLayout.f0;
                    rectF2.set((0.0f * f5) + f4, (f5 * chatAttachAlertPhotoLayout.a0) + chatAttachAlertPhotoLayout.r1, chatAttachAlertPhotoLayout.t1, chatAttachAlertPhotoLayout.s1);
                    outline.setRect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, Math.min(min, (int) rectF2.bottom));
                    return;
                } else if (!z && !chatAttachAlertPhotoLayout.c0) {
                    int M = hl.M(16.0f);
                    outline.setRoundRect(0, (int) chatAttachAlertPhotoLayout.a0, view.getMeasuredWidth() + M, Math.min(min, view.getMeasuredHeight()) + M, M);
                    return;
                } else {
                    outline.setRect(0, 0, view.getMeasuredWidth(), Math.min(min, view.getMeasuredHeight()));
                    return;
                }
            case 5:
                ib8 ib8Var = (ib8) view;
                if (ib8Var.getTag() != null) {
                    int intValue = ((Integer) ib8Var.getTag()).intValue();
                    b62 b62Var = (b62) obj;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = b62Var.w;
                    if (b62Var.d && chatAttachAlertPhotoLayout2.U0 == chatAttachAlertPhotoLayout2.V0 && !chatAttachAlertPhotoLayout2.P0) {
                        intValue++;
                    }
                    if (chatAttachAlertPhotoLayout2.l1) {
                        intValue++;
                    }
                    if (intValue == 0) {
                        int M2 = hl.M(16.0f);
                        outline.setRoundRect(0, 0, view.getMeasuredWidth() + M2, view.getMeasuredHeight() + M2, M2);
                        return;
                    } else if (intValue == chatAttachAlertPhotoLayout2.N0 - 1) {
                        int M3 = hl.M(16.0f);
                        outline.setRoundRect(-M3, 0, view.getMeasuredWidth(), view.getMeasuredHeight() + M3, M3);
                        return;
                    } else {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    }
                }
                return;
            case 6:
                outline.setRoundRect(0, ((v77) obj).U + 1, view.getMeasuredWidth(), view.getMeasuredHeight(), hl.M(8.0f));
                return;
            case 7:
                int M4 = hl.M(12.0f);
                aVar = ((e) ((PremiumPreviewFragment) obj)).actionBar;
                outline.setRoundRect(M4, hl.M(12.0f) + aVar.getBottom(), view.getWidth() - hl.M(12.0f), hl.M(16.0f) + view.getMeasuredHeight(), hl.M(16.0f));
                return;
            case 8:
                vnc vncVar = (vnc) obj;
                float f6 = vncVar.R;
                if (f6 >= 0.0f) {
                    if (f6 < 1.0f) {
                        outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                        return;
                    } else {
                        outline.setRoundRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight(), vncVar.R);
                        return;
                    }
                } else if (!vncVar.N) {
                    outline.setRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    return;
                } else {
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (vncVar.N) {
                        f2 = hl.M(4.0f);
                    }
                    outline.setRoundRect(0, 0, measuredWidth, measuredHeight, f2);
                    return;
                }
            default:
                kqc kqcVar = (kqc) obj;
                int i3 = (kqcVar.b > 1.0f ? 1 : (kqcVar.b == 1.0f ? 0 : -1));
                float f7 = kqcVar.P;
                if (i3 < 0) {
                    outline.setRect((int) f7, (int) kqcVar.O, (int) (view.getMeasuredWidth() - kqcVar.P), (int) (view.getMeasuredHeight() - kqcVar.O));
                    return;
                } else {
                    outline.setRoundRect((int) f7, (int) kqcVar.O, (int) (view.getMeasuredWidth() - kqcVar.P), (int) (view.getMeasuredHeight() - kqcVar.O), kqcVar.b);
                    return;
                }
        }
    }
}
