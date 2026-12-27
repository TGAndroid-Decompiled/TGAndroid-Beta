package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ProfileActivity;
public final class dv1 extends i5b {
    public final byte R0;
    public final Object S0;

    public dv1(Context context, AtomicReference atomicReference) {
        super(context);
        this.R0 = (byte) 1;
        this.S0 = atomicReference;
    }

    @Override
    public final boolean k(CharSequence charSequence) {
        i5b i5bVar;
        switch (this.R0) {
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.S0;
                if (atomicReference != null && (i5bVar = (i5b) atomicReference.get()) != null) {
                    i5bVar.k(charSequence);
                }
                return l(charSequence, false);
            default:
                return super.k(charSequence);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.R0) {
            case 2:
                super.onAttachedToWindow();
                ((wk8) this.S0).s.a();
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.R0) {
            case 2:
                super.onDetachedFromWindow();
                ((wk8) this.S0).s.b();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.R0) {
            case 3:
                int rightDrawableX = getRightDrawableX();
                super.onDraw(canvas);
                if (rightDrawableX != getRightDrawableX()) {
                    ((ProfileActivity) this.S0).h4();
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.R0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.S0;
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (isFocusable()) {
                    if (profileActivity.h != null || profileActivity.n != null) {
                        StringBuilder sb = new StringBuilder(getText());
                        if (profileActivity.n != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.n);
                        }
                        if (profileActivity.h != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.h);
                        }
                        accessibilityNodeInfo.setText(sb);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final void setTextColor(int i) {
        switch (this.R0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.S0;
                profileActivity.U5 = i;
                super.setTextColor(gr2.f(profileActivity.R5, i, ord.u0(ord.A6, profileActivity.D0)));
                return;
            default:
                super.setTextColor(i);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        i5b i5bVar;
        byte b = this.R0;
        Object obj = this.S0;
        switch (b) {
            case 0:
                super.setTranslationY(f);
                rx1 rx1Var = (rx1) obj;
                if (this == rx1Var.W2[0] && rx1Var.a3[1] != null) {
                    if (rx1Var.h5 && f < 0.0f) {
                        rx1Var.S2.setTranslationY(f / 2.0f);
                        return;
                    } else {
                        rx1Var.S2.setTranslationY(0.0f);
                        return;
                    }
                }
                return;
            case 1:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference != null && (i5bVar = (i5b) atomicReference.get()) != null) {
                    i5bVar.setTranslationY(f);
                }
                super.setTranslationY(f);
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }

    public dv1(byte b, Context context, Object obj) {
        super(context);
        this.R0 = b;
        this.S0 = obj;
    }
}
