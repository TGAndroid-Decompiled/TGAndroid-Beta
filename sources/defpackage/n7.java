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
        this.R1 = new oh2((byte) 20);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                oh2 oh2Var = (oh2) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = pm.P;
                rectF.set(getScrollX(), 0.0f, pm.M(12.0f) + getScrollX(), getHeight());
                oh2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - pm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                oh2Var.l(canvas, rectF, 2, 1.0f);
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
                    pm.x1(((yy3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                l08 l08Var = (l08) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                l08Var.b(f, f, true);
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
                ga2 ga2Var = (ga2) this.R1;
                ca2 ca2Var = ga2Var.h;
                if (ca2Var != null && ca2Var.getTextView() != null && !TextUtils.isEmpty(ga2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ga2Var.h.getTextView().getText());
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
                        yj4 yj4Var = (yj4) c50.g(1, t7Var.k0);
                        p7 p7Var = t7Var.L;
                        if (p7Var != null) {
                            p7Var.j(yj4Var);
                        }
                        t7Var.K(yj4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                vs4 vs4Var = (vs4) obj;
                if (i == 67 && vs4Var.r.length() == 0 && vs4Var.e()) {
                    if (!vs4Var.e()) {
                        return true;
                    }
                    yj4 yj4Var2 = (yj4) c50.g(1, vs4Var.K);
                    us4 us4Var = vs4Var.M;
                    if (us4Var != null) {
                        ((rk3) us4Var).a(yj4Var2);
                    }
                    vs4Var.g(yj4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                poa poaVar = (poa) obj;
                if (i == 67 && length() == 0 && poaVar.K()) {
                    poaVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && poaVar.P()) {
                    poaVar.v();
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
                setMeasuredDimension(pm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                ix1 ix1Var = ((exf) this.R1).b;
                if (ix1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = ix1Var.a;
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.U2();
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
                    ((vj6) this.R1).H = true;
                    postDelayed(new uj6(this, (byte) 0), 1000L);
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
                if (motionEvent.getAction() == 1 && !pm.J3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                n7 n7Var = ((yy3) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    pm.J3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                y6a y6aVar = (y6a) obj;
                sg5 sg5Var = y6aVar.f;
                if (sg5Var != null) {
                    sg5Var.a();
                    y6aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    y6aVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                qcb qcbVar = (qcb) obj;
                sg5 sg5Var2 = qcbVar.f;
                if (sg5Var2 != null) {
                    sg5Var2.a();
                    qcbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    qcbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                sg5 sg5Var3 = usersSelectActivity.U;
                if (sg5Var3 != null) {
                    sg5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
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
                lwf lwfVar = ((vwf) this.R1).R;
                if (i2 != 0 && layout != null && lwfVar != null) {
                    float maxTextHeight = lwfVar.getMaxTextHeight();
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
