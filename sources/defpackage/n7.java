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
    public final byte N1;
    public final Object O1;

    public n7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new lp3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                lp3 lp3Var = (lp3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = bm.P;
                rectF.set(getScrollX(), 0.0f, bm.M(12.0f) + getScrollX(), getHeight());
                lp3Var.q(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - bm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                lp3Var.q(canvas, rectF, 2, 1.0f);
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
                    bm.w1(((uz3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                x28 x28Var = (x28) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                x28Var.b(f, f, true);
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
                ub2 ub2Var = (ub2) this.O1;
                ob2 ob2Var = ub2Var.h;
                if (ob2Var != null && ob2Var.getTextView() != null && !TextUtils.isEmpty(ub2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ub2Var.h.getTextView().getText());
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
                t7 t7Var = (t7) obj;
                if (i == 67 && t7Var.e.length() == 0 && ((t7Var.h.getVisibility() == 0 && t7Var.h.length() > 0) || t7Var.s())) {
                    if (t7Var.s()) {
                        ql4 ql4Var = (ql4) o40.h(1, t7Var.h0);
                        p7 p7Var = t7Var.I;
                        if (p7Var != null) {
                            p7Var.j(ql4Var);
                        }
                        t7Var.J(ql4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                pu4 pu4Var = (pu4) obj;
                if (i == 67 && pu4Var.r.length() == 0 && pu4Var.e()) {
                    if (!pu4Var.e()) {
                        return true;
                    }
                    ql4 ql4Var2 = (ql4) o40.h(1, pu4Var.H);
                    ou4 ou4Var = pu4Var.J;
                    if (ou4Var != null) {
                        ((sl3) ou4Var).a(ql4Var2);
                    }
                    pu4Var.g(ql4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                cva cvaVar = (cva) obj;
                if (i == 67 && length() == 0 && cvaVar.K()) {
                    cvaVar.V();
                    return true;
                } else if (i == 67 && length() == 0 && cvaVar.P()) {
                    cvaVar.t();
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
                setMeasuredDimension(bm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                oy1 oy1Var = ((qyc) this.O1).b;
                if (oy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = oy1Var.a;
                    int i4 = ChatActivityEnterView.U7;
                    chatActivityEnterView.J2();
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
                    ((nm6) this.O1).E = true;
                    postDelayed(new fp3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !bm.H3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                n7 n7Var = ((uz3) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    bm.H3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                aca acaVar = (aca) obj;
                jj5 jj5Var = acaVar.f;
                if (jj5Var != null) {
                    jj5Var.a();
                    acaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    acaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                yjb yjbVar = (yjb) obj;
                jj5 jj5Var2 = yjbVar.f;
                if (jj5Var2 != null) {
                    jj5Var2.a();
                    yjbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    yjbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                jj5 jj5Var3 = usersSelectActivity.R;
                if (jj5Var3 != null) {
                    jj5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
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
                yxc yxcVar = ((hyc) this.O1).O;
                if (i2 != 0 && layout != null && yxcVar != null) {
                    float maxTextHeight = yxcVar.getMaxTextHeight();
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
        this.N1 = b;
        this.O1 = obj;
    }
}
