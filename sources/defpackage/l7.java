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
        this.R1 = new bl2((byte) 17);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                bl2 bl2Var = (bl2) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = nm.P;
                rectF.set(getScrollX(), 0.0f, nm.M(12.0f) + getScrollX(), getHeight());
                bl2Var.l(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - nm.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                bl2Var.l(canvas, rectF, 2, 1.0f);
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
                    nm.x1(((o04) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                e38 e38Var = (e38) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                e38Var.b(f, f, true);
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
                nb2 nb2Var = (nb2) this.R1;
                ib2 ib2Var = nb2Var.h;
                if (ib2Var != null && ib2Var.getTextView() != null && !TextUtils.isEmpty(nb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(nb2Var.h.getTextView().getText());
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
                        km4 km4Var = (km4) h50.g(1, r7Var.k0);
                        n7 n7Var = r7Var.L;
                        if (n7Var != null) {
                            n7Var.j(km4Var);
                        }
                        r7Var.J(km4Var);
                        return true;
                    }
                    r7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                iv4 iv4Var = (iv4) obj;
                if (i == 67 && iv4Var.r.length() == 0 && iv4Var.e()) {
                    if (!iv4Var.e()) {
                        return true;
                    }
                    km4 km4Var2 = (km4) h50.g(1, iv4Var.K);
                    hv4 hv4Var = iv4Var.M;
                    if (hv4Var != null) {
                        ((gm3) hv4Var).a(km4Var2);
                    }
                    iv4Var.g(km4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                mta mtaVar = (mta) obj;
                if (i == 67 && length() == 0 && mtaVar.L()) {
                    mtaVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && mtaVar.Q()) {
                    mtaVar.v();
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
                iy1 iy1Var = ((hlf) this.R1).b;
                if (iy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = iy1Var.a;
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
                    ((qm6) this.R1).H = true;
                    postDelayed(new wq3(this, (byte) 26), 1000L);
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
                l7 l7Var = ((o04) obj).e;
                if (!l7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    l7Var.requestFocus();
                    nm.J3(l7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                eba ebaVar = (eba) obj;
                pj5 pj5Var = ebaVar.f;
                if (pj5Var != null) {
                    pj5Var.a();
                    ebaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
                    ebaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                zhb zhbVar = (zhb) obj;
                pj5 pj5Var2 = zhbVar.f;
                if (pj5Var2 != null) {
                    pj5Var2.a();
                    zhbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !nm.J3(this)) {
                    zhbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                pj5 pj5Var3 = usersSelectActivity.U;
                if (pj5Var3 != null) {
                    pj5Var3.a();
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
                nkf nkfVar = ((ykf) this.R1).R;
                if (i2 != 0 && layout != null && nkfVar != null) {
                    float maxTextHeight = nkfVar.getMaxTextHeight();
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
