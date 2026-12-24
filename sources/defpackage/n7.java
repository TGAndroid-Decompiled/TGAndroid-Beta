package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.UsersSelectActivity;
public final class n7 extends EditTextBoldCursor {
    public final byte Q1;
    public final Object R1;

    public n7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new b73((byte) 13);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                b73 b73Var = (b73) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = cn.P;
                rectF.set(getScrollX(), 0.0f, cn.M(12.0f) + getScrollX(), getHeight());
                b73Var.l(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - cn.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                b73Var.l(canvas, rectF, 2, 1.0f);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        float f;
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                if (!z) {
                    cn.x1(((w34) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                za8 za8Var = (za8) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                za8Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.Q1) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) getText());
                yd2 yd2Var = (yd2) this.R1;
                sd2 sd2Var = yd2Var.h;
                if (sd2Var != null && sd2Var.getTextView() != null && !TextUtils.isEmpty(yd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(yd2Var.h.getTextView().getText());
                }
                accessibilityNodeInfo.setText(sb);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (i == 67 && t7Var.e.length() == 0 && ((t7Var.h.getVisibility() == 0 && t7Var.h.length() > 0) || t7Var.s())) {
                    if (t7Var.s()) {
                        nq4 nq4Var = (nq4) y50.g(1, t7Var.k0);
                        p7 p7Var = t7Var.L;
                        if (p7Var != null) {
                            p7Var.j(nq4Var);
                        }
                        t7Var.J(nq4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                oz4 oz4Var = (oz4) obj;
                if (i == 67 && oz4Var.r.length() == 0 && oz4Var.e()) {
                    if (!oz4Var.e()) {
                        return true;
                    }
                    nq4 nq4Var2 = (nq4) y50.g(1, oz4Var.K);
                    nz4 nz4Var = oz4Var.M;
                    if (nz4Var != null) {
                        ((kp3) nz4Var).a(nq4Var2);
                    }
                    oz4Var.g(nq4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                v4b v4bVar = (v4b) obj;
                if (i == 67 && length() == 0 && v4bVar.K()) {
                    v4bVar.V();
                    return true;
                } else if (i == 67 && length() == 0 && v4bVar.P()) {
                    v4bVar.u();
                    return true;
                } else {
                    return super.onKeyDown(i, keyEvent);
                }
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 0:
                super.onMeasure(i, i2);
                setMeasuredDimension(cn.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
                return;
            case 3:
                super.onMeasure(i, i2);
                setPivotX(getPaddingLeft());
                setPivotY(getMeasuredHeight() / 2.0f);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.Q1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                k02 k02Var = ((nbd) this.R1).b;
                if (k02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = k02Var.a;
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.S2();
                    return;
                }
                return;
            default:
                super.onTextChanged(charSequence, i, i2, i3);
                return;
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        switch (this.Q1) {
            case 4:
                if (i == 16908322 || i == 16908337) {
                    ((ft6) this.R1).H = true;
                    postDelayed(new xs3(this, (byte) 27), 1000L);
                }
                return super.onTextContextMenuItem(i);
            default:
                return super.onTextContextMenuItem(i);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.Q1;
        Object obj = this.R1;
        switch (b) {
            case 0:
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 1 && !cn.I3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                n7 n7Var = ((w34) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    cn.I3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                ola olaVar = (ola) obj;
                lp5 lp5Var = olaVar.f;
                if (lp5Var != null) {
                    lp5Var.a();
                    olaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    olaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                ttb ttbVar = (ttb) obj;
                lp5 lp5Var2 = ttbVar.f;
                if (lp5Var2 != null) {
                    lp5Var2.a();
                    ttbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    ttbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                lp5 lp5Var3 = usersSelectActivity.U;
                if (lp5Var3 != null) {
                    lp5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void scrollTo(int i, int i2) {
        switch (this.Q1) {
            case 10:
                Layout layout = getLayout();
                vad vadVar = ((ebd) this.R1).R;
                if (i2 != 0 && layout != null && vadVar != null) {
                    float maxTextHeight = vadVar.getMaxTextHeight();
                    if (maxTextHeight > 0.0f && layout.getHeight() <= maxTextHeight + 1.0f) {
                        i2 = 0;
                    }
                }
                super.scrollTo(i, i2);
                return;
            default:
                super.scrollTo(i, i2);
                return;
        }
    }

    public n7(byte b, Context context, Object obj) {
        super(context);
        this.Q1 = b;
        this.R1 = obj;
    }
}
