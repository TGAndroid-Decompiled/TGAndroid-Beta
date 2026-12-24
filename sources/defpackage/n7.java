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
        this.O1 = new ue3((byte) 9);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                ue3 ue3Var = (ue3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = bm.P;
                rectF.set(getScrollX(), 0.0f, bm.M(12.0f) + getScrollX(), getHeight());
                ue3Var.q(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - bm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                ue3Var.q(canvas, rectF, 2, 1.0f);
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
                    bm.x1(((uz3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                m48 m48Var = (m48) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                m48Var.b(f, f, true);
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
                        ml4 ml4Var = (ml4) o40.h(1, t7Var.h0);
                        p7 p7Var = t7Var.I;
                        if (p7Var != null) {
                            p7Var.j(ml4Var);
                        }
                        t7Var.J(ml4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                ou4 ou4Var = (ou4) obj;
                if (i == 67 && ou4Var.r.length() == 0 && ou4Var.e()) {
                    if (!ou4Var.e()) {
                        return true;
                    }
                    ml4 ml4Var2 = (ml4) o40.h(1, ou4Var.H);
                    nu4 nu4Var = ou4Var.J;
                    if (nu4Var != null) {
                        ((rl3) nu4Var).a(ml4Var2);
                    }
                    ou4Var.g(ml4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                dxa dxaVar = (dxa) obj;
                if (i == 67 && length() == 0 && dxaVar.J()) {
                    dxaVar.U();
                    return true;
                } else if (i == 67 && length() == 0 && dxaVar.O()) {
                    dxaVar.t();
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
                hy1 hy1Var = ((z1d) this.O1).b;
                if (hy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = hy1Var.a;
                    int i4 = ChatActivityEnterView.V7;
                    chatActivityEnterView.K2();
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
                    ((cn6) this.O1).E = true;
                    postDelayed(new fp3(this, (byte) 27), 1000L);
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
                if (motionEvent.getAction() == 1 && !bm.I3(this)) {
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
                    bm.I3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                xda xdaVar = (xda) obj;
                wj5 wj5Var = xdaVar.f;
                if (wj5Var != null) {
                    wj5Var.a();
                    xdaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.I3(this)) {
                    xdaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                ylb ylbVar = (ylb) obj;
                wj5 wj5Var2 = ylbVar.f;
                if (wj5Var2 != null) {
                    wj5Var2.a();
                    ylbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !bm.I3(this)) {
                    ylbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                wj5 wj5Var3 = usersSelectActivity.R;
                if (wj5Var3 != null) {
                    wj5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !bm.I3(this)) {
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
                h1d h1dVar = ((q1d) this.O1).O;
                if (i2 != 0 && layout != null && h1dVar != null) {
                    float maxTextHeight = h1dVar.getMaxTextHeight();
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
