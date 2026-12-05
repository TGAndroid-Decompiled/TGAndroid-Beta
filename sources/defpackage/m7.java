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
public final class m7 extends EditTextBoldCursor {
    public final byte N1;
    public final Object O1;

    public m7(Context context) {
        super(context);
        this.N1 = (byte) 12;
        this.O1 = new oo3((byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.N1) {
            case 12:
                oo3 oo3Var = (oo3) this.O1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = pl.P;
                rectF.set(getScrollX(), 0.0f, pl.M(12.0f) + getScrollX(), getHeight());
                oo3Var.r(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - pl.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                oo3Var.r(canvas, rectF, 2, 1.0f);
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
                    pl.v1(((xy3) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                p08 p08Var = (p08) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                p08Var.b(f, f, true);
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
                s7 s7Var = (s7) obj;
                if (i == 67 && s7Var.e.length() == 0 && ((s7Var.h.getVisibility() == 0 && s7Var.h.length() > 0) || s7Var.s())) {
                    if (s7Var.s()) {
                        vk4 vk4Var = (vk4) a10.g(1, s7Var.h0);
                        o7 o7Var = s7Var.I;
                        if (o7Var != null) {
                            o7Var.j(vk4Var);
                        }
                        s7Var.J(vk4Var);
                        return true;
                    }
                    s7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                st4 st4Var = (st4) obj;
                if (i == 67 && st4Var.r.length() == 0 && st4Var.e()) {
                    if (!st4Var.e()) {
                        return true;
                    }
                    vk4 vk4Var2 = (vk4) a10.g(1, st4Var.H);
                    rt4 rt4Var = st4Var.J;
                    if (rt4Var != null) {
                        ((vk3) rt4Var).a(vk4Var2);
                    }
                    st4Var.g(vk4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                nsa nsaVar = (nsa) obj;
                if (i == 67 && length() == 0 && nsaVar.K()) {
                    nsaVar.V();
                    return true;
                } else if (i == 67 && length() == 0 && nsaVar.P()) {
                    nsaVar.t();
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
                setMeasuredDimension(pl.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                iy1 iy1Var = ((uvc) this.O1).b;
                if (iy1Var != null) {
                    ChatActivityEnterView chatActivityEnterView = iy1Var.a;
                    int i4 = ChatActivityEnterView.Y7;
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
                    ((fk6) this.O1).E = true;
                    postDelayed(new ho3(this, (byte) 28), 1000L);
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
                if (motionEvent.getAction() == 1 && !pl.G3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                m7 m7Var = ((xy3) obj).e;
                if (!m7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    m7Var.requestFocus();
                    pl.G3(m7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                t9a t9aVar = (t9a) obj;
                ch5 ch5Var = t9aVar.f;
                if (ch5Var != null) {
                    ch5Var.a();
                    t9aVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
                    t9aVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                chb chbVar = (chb) obj;
                ch5 ch5Var2 = chbVar.f;
                if (ch5Var2 != null) {
                    ch5Var2.a();
                    chbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
                    chbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                ch5 ch5Var3 = usersSelectActivity.R;
                if (ch5Var3 != null) {
                    ch5Var3.a();
                    usersSelectActivity.R = null;
                }
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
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
                dvc dvcVar = ((lvc) this.O1).L;
                if (i2 != 0 && layout != null && dvcVar != null) {
                    float maxTextHeight = dvcVar.getMaxTextHeight();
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

    public m7(byte b, Context context, Object obj) {
        super(context);
        this.N1 = b;
        this.O1 = obj;
    }
}
