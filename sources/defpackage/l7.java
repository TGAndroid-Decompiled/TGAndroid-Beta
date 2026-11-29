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
public final class l7 extends EditTextBoldCursor {
    public final byte N1;
    public final Object O1;

    public l7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new wn3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                wn3 wn3Var = (wn3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = hm.P;
                rectF.set(getScrollX(), 0.0f, hm.L(12.0f) + getScrollX(), getHeight());
                wn3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - hm.L(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                wn3Var.r(canvas, rectF, 2, 1.0f);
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
        byte b = this.N1;
        Object obj = this.O1;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                if (!z) {
                    hm.t1(((yx3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                ow7 ow7Var = (ow7) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ow7Var.b(f, f, true);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.N1) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) getText());
                ya2 ya2Var = (ya2) this.O1;
                sa2 sa2Var = ya2Var.h;
                if (sa2Var != null && sa2Var.getTextView() != null && !TextUtils.isEmpty(ya2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ya2Var.h.getTextView().getText());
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
        byte b = this.N1;
        Object obj = this.O1;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (i == 67 && r7Var.e.length() == 0 && ((r7Var.h.getVisibility() == 0 && r7Var.h.length() > 0) || r7Var.s())) {
                    if (r7Var.s()) {
                        vi4 vi4Var = (vi4) b10.g(1, r7Var.h0);
                        n7 n7Var = r7Var.I;
                        if (n7Var != null) {
                            n7Var.j(vi4Var);
                        }
                        r7Var.J(vi4Var);
                        return true;
                    }
                    r7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                tr4 tr4Var = (tr4) obj;
                if (i == 67 && tr4Var.r.length() == 0 && tr4Var.e()) {
                    if (!tr4Var.e()) {
                        return true;
                    }
                    vi4 vi4Var2 = (vi4) b10.g(1, tr4Var.H);
                    sr4 sr4Var = tr4Var.J;
                    if (sr4Var != null) {
                        ((ek3) sr4Var).a(vi4Var2);
                    }
                    tr4Var.g(vi4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                eoa eoaVar = (eoa) obj;
                if (i == 67 && length() == 0 && eoaVar.D()) {
                    eoaVar.o();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 0:
                super.onMeasure(i, i2);
                setMeasuredDimension(hm.L(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
        switch (this.N1) {
            case 11:
                super.onTextChanged(charSequence, i, i2, i3);
                hy1 hy1Var = ((frc) this.O1).b;
                if (hy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = hy1Var.a;
                    int i4 = ChatActivityEnterView.f8;
                    chatActivityEnterView.Q2();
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
        switch (this.N1) {
            case 4:
                if (i == 16908322 || i == 16908337) {
                    ((th6) this.O1).E = true;
                    postDelayed(new qn3(this, (byte) 28), 1000L);
                }
                return super.onTextContextMenuItem(i);
            default:
                return super.onTextContextMenuItem(i);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.N1;
        Object obj = this.O1;
        switch (b) {
            case 0:
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 1 && !hm.E3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                l7 l7Var = ((yx3) obj).e;
                if (!l7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    l7Var.requestFocus();
                    hm.E3(l7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                t5a t5aVar = (t5a) obj;
                te5 te5Var = t5aVar.f;
                if (te5Var != null) {
                    te5Var.a();
                    t5aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    t5aVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                tcb tcbVar = (tcb) obj;
                te5 te5Var2 = tcbVar.f;
                if (te5Var2 != null) {
                    te5Var2.a();
                    tcbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    tcbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                te5 te5Var3 = usersSelectActivity.R;
                if (te5Var3 != null) {
                    te5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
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
        switch (this.N1) {
            case 10:
                Layout layout = getLayout();
                oqc oqcVar = ((wqc) this.O1).L;
                if (i2 != 0 && layout != null && oqcVar != null) {
                    float maxTextHeight = oqcVar.getMaxTextHeight();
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

    public l7(byte b, Context context, Object obj) {
        super(context);
        this.N1 = b;
        this.O1 = obj;
    }
}
