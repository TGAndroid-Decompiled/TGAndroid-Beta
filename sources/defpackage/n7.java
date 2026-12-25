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
        this.R1 = new z63((byte) 13);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                z63 z63Var = (z63) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = cn.P;
                rectF.set(getScrollX(), 0.0f, cn.M(12.0f) + getScrollX(), getHeight());
                z63Var.l(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - cn.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                z63Var.l(canvas, rectF, 2, 1.0f);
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
                    cn.x1(((u34) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                ca8 ca8Var = (ca8) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                ca8Var.b(f, f, true);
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
                xd2 xd2Var = (xd2) this.R1;
                rd2 rd2Var = xd2Var.h;
                if (rd2Var != null && rd2Var.getTextView() != null && !TextUtils.isEmpty(xd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(xd2Var.h.getTextView().getText());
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
                        lq4 lq4Var = (lq4) y50.g(1, t7Var.k0);
                        p7 p7Var = t7Var.L;
                        if (p7Var != null) {
                            p7Var.j(lq4Var);
                        }
                        t7Var.J(lq4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                mz4 mz4Var = (mz4) obj;
                if (i == 67 && mz4Var.r.length() == 0 && mz4Var.e()) {
                    if (!mz4Var.e()) {
                        return true;
                    }
                    lq4 lq4Var2 = (lq4) y50.g(1, mz4Var.K);
                    lz4 lz4Var = mz4Var.M;
                    if (lz4Var != null) {
                        ((ip3) lz4Var).a(lq4Var2);
                    }
                    mz4Var.g(lq4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                v3b v3bVar = (v3b) obj;
                if (i == 67 && length() == 0 && v3bVar.L()) {
                    v3bVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && v3bVar.Q()) {
                    v3bVar.v();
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
                i02 i02Var = ((dad) this.R1).b;
                if (i02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = i02Var.a;
                    float f = ChatActivityEnterView.s9;
                    chatActivityEnterView.T2();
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
                    ((ct6) this.R1).H = true;
                    postDelayed(new vs3(this, (byte) 27), 1000L);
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
                n7 n7Var = ((u34) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    cn.I3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                nka nkaVar = (nka) obj;
                hp5 hp5Var = nkaVar.f;
                if (hp5Var != null) {
                    hp5Var.a();
                    nkaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    nkaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                vsb vsbVar = (vsb) obj;
                hp5 hp5Var2 = vsbVar.f;
                if (hp5Var2 != null) {
                    hp5Var2.a();
                    vsbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !cn.I3(this)) {
                    vsbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                hp5 hp5Var3 = usersSelectActivity.U;
                if (hp5Var3 != null) {
                    hp5Var3.a();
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
                j9d j9dVar = ((u9d) this.R1).R;
                if (i2 != 0 && layout != null && j9dVar != null) {
                    float maxTextHeight = j9dVar.getMaxTextHeight();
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
