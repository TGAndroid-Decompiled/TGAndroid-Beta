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
        this.R1 = new re3((byte) 12);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                re3 re3Var = (re3) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = cm.P;
                rectF.set(getScrollX(), 0.0f, cm.M(12.0f) + getScrollX(), getHeight());
                re3Var.n(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - cm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                re3Var.n(canvas, rectF, 2, 1.0f);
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
                    cm.w1(((o24) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                k98 k98Var = (k98) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                k98Var.b(f, f, true);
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
                xc2 xc2Var = (xc2) this.R1;
                rc2 rc2Var = xc2Var.h;
                if (rc2Var != null && rc2Var.getTextView() != null && !TextUtils.isEmpty(xc2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(xc2Var.h.getTextView().getText());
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
                        hp4 hp4Var = (hp4) y40.g(1, t7Var.k0);
                        p7 p7Var = t7Var.L;
                        if (p7Var != null) {
                            p7Var.j(hp4Var);
                        }
                        t7Var.J(hp4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                ky4 ky4Var = (ky4) obj;
                if (i == 67 && ky4Var.r.length() == 0 && ky4Var.e()) {
                    if (!ky4Var.e()) {
                        return true;
                    }
                    hp4 hp4Var2 = (hp4) y40.g(1, ky4Var.K);
                    jy4 jy4Var = ky4Var.M;
                    if (jy4Var != null) {
                        ((fo3) jy4Var).a(hp4Var2);
                    }
                    ky4Var.g(hp4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                z2b z2bVar = (z2b) obj;
                if (i == 67 && length() == 0 && z2bVar.I()) {
                    z2bVar.U();
                    return true;
                } else if (i == 67 && length() == 0 && z2bVar.O()) {
                    z2bVar.t();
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
                setMeasuredDimension(cm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                mz1 mz1Var = ((b9d) this.R1).b;
                if (mz1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = mz1Var.a;
                    float f = ChatActivityEnterView.j9;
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
        switch (this.Q1) {
            case 4:
                if (i == 16908322 || i == 16908337) {
                    ((ur6) this.R1).H = true;
                    postDelayed(new ur3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !cm.H3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                n7 n7Var = ((o24) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    cm.H3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                vja vjaVar = (vja) obj;
                eo5 eo5Var = vjaVar.f;
                if (eo5Var != null) {
                    eo5Var.a();
                    vjaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
                    vjaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                rrb rrbVar = (rrb) obj;
                eo5 eo5Var2 = rrbVar.f;
                if (eo5Var2 != null) {
                    eo5Var2.a();
                    rrbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
                    rrbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                eo5 eo5Var3 = usersSelectActivity.U;
                if (eo5Var3 != null) {
                    eo5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !cm.H3(this)) {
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
                j8d j8dVar = ((s8d) this.R1).R;
                if (i2 != 0 && layout != null && j8dVar != null) {
                    float maxTextHeight = j8dVar.getMaxTextHeight();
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
