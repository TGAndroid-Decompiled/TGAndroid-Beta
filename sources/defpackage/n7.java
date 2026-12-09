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
        this.O1 = new xo3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                xo3 xo3Var = (xo3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = bm.P;
                rectF.set(getScrollX(), 0.0f, bm.M(12.0f) + getScrollX(), getHeight());
                xo3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - bm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                xo3Var.r(canvas, rectF, 2, 1.0f);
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
                    bm.w1(((fz3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                b28 b28Var = (b28) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                b28Var.b(f, f, true);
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
                tb2 tb2Var = (tb2) this.O1;
                nb2 nb2Var = tb2Var.h;
                if (nb2Var != null && nb2Var.getTextView() != null && !TextUtils.isEmpty(tb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(tb2Var.h.getTextView().getText());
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
                        bl4 bl4Var = (bl4) k10.g(1, t7Var.h0);
                        p7 p7Var = t7Var.I;
                        if (p7Var != null) {
                            p7Var.j(bl4Var);
                        }
                        t7Var.J(bl4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                bu4 bu4Var = (bu4) obj;
                if (i == 67 && bu4Var.r.length() == 0 && bu4Var.e()) {
                    if (!bu4Var.e()) {
                        return true;
                    }
                    bl4 bl4Var2 = (bl4) k10.g(1, bu4Var.H);
                    au4 au4Var = bu4Var.J;
                    if (au4Var != null) {
                        ((fl3) au4Var).a(bl4Var2);
                    }
                    bu4Var.g(bl4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                xta xtaVar = (xta) obj;
                if (i == 67 && length() == 0 && xtaVar.K()) {
                    xtaVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && xtaVar.P()) {
                    xtaVar.u();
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
                sy1 sy1Var = ((vwc) this.O1).b;
                if (sy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = sy1Var.a;
                    int i4 = ChatActivityEnterView.W7;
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
                    ((pl6) this.O1).E = true;
                    postDelayed(new qo3(this, (byte) 29), 1000L);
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
                n7 n7Var = ((fz3) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    bm.H3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                zaa zaaVar = (zaa) obj;
                mi5 mi5Var = zaaVar.f;
                if (mi5Var != null) {
                    mi5Var.a();
                    zaaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    zaaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                hib hibVar = (hib) obj;
                mi5 mi5Var2 = hibVar.f;
                if (mi5Var2 != null) {
                    mi5Var2.a();
                    hibVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.H3(this)) {
                    hibVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                mi5 mi5Var3 = usersSelectActivity.R;
                if (mi5Var3 != null) {
                    mi5Var3.a();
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
                dwc dwcVar = ((mwc) this.O1).L;
                if (i2 != 0 && layout != null && dwcVar != null) {
                    float maxTextHeight = dwcVar.getMaxTextHeight();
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
