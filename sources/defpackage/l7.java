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
        this.O1 = new no3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                no3 no3Var = (no3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = ol.P;
                rectF.set(getScrollX(), 0.0f, ol.M(12.0f) + getScrollX(), getHeight());
                no3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - ol.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                no3Var.r(canvas, rectF, 2, 1.0f);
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
                    ol.u1(((vy3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                gz7 gz7Var = (gz7) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                gz7Var.b(f, f, true);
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
                jb2 jb2Var = (jb2) this.O1;
                db2 db2Var = jb2Var.h;
                if (db2Var != null && db2Var.getTextView() != null && !TextUtils.isEmpty(jb2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(jb2Var.h.getTextView().getText());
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
                        jk4 jk4Var = (jk4) z00.g(1, r7Var.h0);
                        n7 n7Var = r7Var.I;
                        if (n7Var != null) {
                            n7Var.j(jk4Var);
                        }
                        r7Var.J(jk4Var);
                        return true;
                    }
                    r7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                it4 it4Var = (it4) obj;
                if (i == 67 && it4Var.r.length() == 0 && it4Var.e()) {
                    if (!it4Var.e()) {
                        return true;
                    }
                    jk4 jk4Var2 = (jk4) z00.g(1, it4Var.H);
                    ht4 ht4Var = it4Var.J;
                    if (ht4Var != null) {
                        ((vk3) ht4Var).a(jk4Var2);
                    }
                    it4Var.g(jk4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                ara araVar = (ara) obj;
                if (i == 67 && length() == 0 && araVar.L()) {
                    araVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && araVar.Q()) {
                    araVar.t();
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
                setMeasuredDimension(ol.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                iy1 iy1Var = ((euc) this.O1).b;
                if (iy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = iy1Var.a;
                    int i4 = ChatActivityEnterView.Y7;
                    chatActivityEnterView.L2();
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
                    ((tj6) this.O1).E = true;
                    postDelayed(new go3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !ol.F3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                l7 l7Var = ((vy3) obj).e;
                if (!l7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    l7Var.requestFocus();
                    ol.F3(l7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                l8a l8aVar = (l8a) obj;
                tg5 tg5Var = l8aVar.f;
                if (tg5Var != null) {
                    tg5Var.a();
                    l8aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !ol.F3(this)) {
                    l8aVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                ofb ofbVar = (ofb) obj;
                tg5 tg5Var2 = ofbVar.f;
                if (tg5Var2 != null) {
                    tg5Var2.a();
                    ofbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !ol.F3(this)) {
                    ofbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                tg5 tg5Var3 = usersSelectActivity.R;
                if (tg5Var3 != null) {
                    tg5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !ol.F3(this)) {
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
                ntc ntcVar = ((vtc) this.O1).L;
                if (i2 != 0 && layout != null && ntcVar != null) {
                    float maxTextHeight = ntcVar.getMaxTextHeight();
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
