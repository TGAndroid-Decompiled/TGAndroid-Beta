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
        this.O1 = new un3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                un3 un3Var = (un3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = gl.P;
                rectF.set(getScrollX(), 0.0f, gl.M(12.0f) + getScrollX(), getHeight());
                un3Var.s(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - gl.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                un3Var.s(canvas, rectF, 2, 1.0f);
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
                    gl.u1(((by3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                ry7 ry7Var = (ry7) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ry7Var.b(f, f, true);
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
                wa2 wa2Var = (wa2) this.O1;
                qa2 qa2Var = wa2Var.h;
                if (qa2Var != null && qa2Var.getTextView() != null && !TextUtils.isEmpty(wa2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(wa2Var.h.getTextView().getText());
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
                        qj4 qj4Var = (qj4) m00.g(1, r7Var.h0);
                        n7 n7Var = r7Var.I;
                        if (n7Var != null) {
                            n7Var.j(qj4Var);
                        }
                        r7Var.J(qj4Var);
                        return true;
                    }
                    r7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                ps4 ps4Var = (ps4) obj;
                if (i == 67 && ps4Var.r.length() == 0 && ps4Var.e()) {
                    if (!ps4Var.e()) {
                        return true;
                    }
                    qj4 qj4Var2 = (qj4) m00.g(1, ps4Var.H);
                    os4 os4Var = ps4Var.J;
                    if (os4Var != null) {
                        ((ck3) os4Var).a(qj4Var2);
                    }
                    ps4Var.g(qj4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                lqa lqaVar = (lqa) obj;
                if (i == 67 && length() == 0 && lqaVar.L()) {
                    lqaVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && lqaVar.Q()) {
                    lqaVar.t();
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
        switch (this.N1) {
            case 0:
                super.onMeasure(i, i2);
                setMeasuredDimension(gl.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                vx1 vx1Var = ((ktc) this.O1).b;
                if (vx1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = vx1Var.a;
                    int i4 = ChatActivityEnterView.X7;
                    chatActivityEnterView.M2();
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
                    ((zi6) this.O1).E = true;
                    postDelayed(new nn3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !gl.F3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                l7 l7Var = ((by3) obj).e;
                if (!l7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    l7Var.requestFocus();
                    gl.F3(l7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                x7a x7aVar = (x7a) obj;
                zf5 zf5Var = x7aVar.f;
                if (zf5Var != null) {
                    zf5Var.a();
                    x7aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
                    x7aVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                web webVar = (web) obj;
                zf5 zf5Var2 = webVar.f;
                if (zf5Var2 != null) {
                    zf5Var2.a();
                    webVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
                    webVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                zf5 zf5Var3 = usersSelectActivity.R;
                if (zf5Var3 != null) {
                    zf5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !gl.F3(this)) {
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
                tsc tscVar = ((btc) this.O1).L;
                if (i2 != 0 && layout != null && tscVar != null) {
                    float maxTextHeight = tscVar.getMaxTextHeight();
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
