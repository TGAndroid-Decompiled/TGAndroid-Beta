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
    public final byte Q1;
    public final Object R1;

    public l7(Context context) {
        super(context);
        this.Q1 = (byte) 12;
        this.R1 = new cl2((byte) 17);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                cl2 cl2Var = (cl2) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = nm.P;
                rectF.set(getScrollX(), 0.0f, nm.M(12.0f) + getScrollX(), getHeight());
                cl2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - nm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                cl2Var.l(canvas, rectF, 2, 1.0f);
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
                    nm.x1(((p04) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                v48 v48Var = (v48) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                v48Var.b(f, f, true);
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
                ob2 ob2Var = (ob2) this.R1;
                jb2 jb2Var = ob2Var.h;
                if (jb2Var != null && jb2Var.getTextView() != null && !TextUtils.isEmpty(ob2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(ob2Var.h.getTextView().getText());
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
                r7 r7Var = (r7) obj;
                if (i == 67 && r7Var.e.length() == 0 && ((r7Var.h.getVisibility() == 0 && r7Var.h.length() > 0) || r7Var.s())) {
                    if (r7Var.s()) {
                        lm4 lm4Var = (lm4) h50.g(1, r7Var.k0);
                        n7 n7Var = r7Var.L;
                        if (n7Var != null) {
                            n7Var.j(lm4Var);
                        }
                        r7Var.K(lm4Var);
                        return true;
                    }
                    r7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                jv4 jv4Var = (jv4) obj;
                if (i == 67 && jv4Var.r.length() == 0 && jv4Var.e()) {
                    if (!jv4Var.e()) {
                        return true;
                    }
                    lm4 lm4Var2 = (lm4) h50.g(1, jv4Var.K);
                    iv4 iv4Var = jv4Var.M;
                    if (iv4Var != null) {
                        ((hm3) iv4Var).a(lm4Var2);
                    }
                    jv4Var.g(lm4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                gva gvaVar = (gva) obj;
                if (i == 67 && length() == 0 && gvaVar.L()) {
                    gvaVar.X();
                    return true;
                } else if (i == 67 && length() == 0 && gvaVar.Q()) {
                    gvaVar.v();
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
                setMeasuredDimension(nm.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                jy1 jy1Var = ((bpf) this.R1).b;
                if (jy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = jy1Var.a;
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
                    ((mn6) this.R1).H = true;
                    postDelayed(new ln6(this, (byte) 0), 1000L);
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
                if (motionEvent.getAction() == 1 && !nm.J3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                l7 l7Var = ((p04) obj).e;
                if (!l7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    l7Var.requestFocus();
                    nm.J3(l7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                yca ycaVar = (yca) obj;
                rj5 rj5Var = ycaVar.f;
                if (rj5Var != null) {
                    rj5Var.a();
                    ycaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
                    ycaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                ujb ujbVar = (ujb) obj;
                rj5 rj5Var2 = ujbVar.f;
                if (rj5Var2 != null) {
                    rj5Var2.a();
                    ujbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
                    ujbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                rj5 rj5Var3 = usersSelectActivity.U;
                if (rj5Var3 != null) {
                    rj5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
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
                iof iofVar = ((sof) this.R1).R;
                if (i2 != 0 && layout != null && iofVar != null) {
                    float maxTextHeight = iofVar.getMaxTextHeight();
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
        this.Q1 = b;
        this.R1 = obj;
    }
}
