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
        this.R1 = new t63((byte) 13);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.Q1) {
            case 12:
                t63 t63Var = (t63) this.R1;
                if (length() == 0) {
                    super.onDraw(canvas);
                    return;
                }
                canvas.saveLayerAlpha(getScrollX(), 0.0f, getWidth() + getScrollX(), getHeight(), 255, 31);
                super.onDraw(canvas);
                RectF rectF = an.P;
                rectF.set(getScrollX(), 0.0f, an.M(12.0f) + getScrollX(), getHeight());
                t63Var.l(canvas, rectF, 0, 1.0f);
                rectF.set((getWidth() + getScrollX()) - an.M(12.0f), 0.0f, getWidth() + getScrollX(), getHeight());
                t63Var.l(canvas, rectF, 2, 1.0f);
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
                    an.x1(((r34) obj).e);
                    return;
                }
                return;
            case 5:
                super.onFocusChanged(z, i, rect);
                va8 va8Var = (va8) obj;
                if (!z && !isFocused()) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                va8Var.b(f, f, true);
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
                qd2 qd2Var = (qd2) this.R1;
                ld2 ld2Var = qd2Var.h;
                if (ld2Var != null && ld2Var.getTextView() != null && !TextUtils.isEmpty(qd2Var.h.getTextView().getText())) {
                    sb.append("\n");
                    sb.append(qd2Var.h.getTextView().getText());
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
                        eq4 eq4Var = (eq4) w50.g(1, t7Var.k0);
                        p7 p7Var = t7Var.L;
                        if (p7Var != null) {
                            p7Var.j(eq4Var);
                        }
                        t7Var.J(eq4Var);
                        return true;
                    }
                    t7Var.s.callOnClick();
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 3:
                iz4 iz4Var = (iz4) obj;
                if (i == 67 && iz4Var.r.length() == 0 && iz4Var.e()) {
                    if (!iz4Var.e()) {
                        return true;
                    }
                    eq4 eq4Var2 = (eq4) w50.g(1, iz4Var.K);
                    hz4 hz4Var = iz4Var.M;
                    if (hz4Var != null) {
                        ((dp3) hz4Var).a(eq4Var2);
                    }
                    iz4Var.g(eq4Var2);
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            case 7:
                n4b n4bVar = (n4b) obj;
                if (i == 67 && length() == 0 && n4bVar.K()) {
                    n4bVar.W();
                    return true;
                } else if (i == 67 && length() == 0 && n4bVar.Q()) {
                    n4bVar.v();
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
                setMeasuredDimension(an.M(3.0f) + Math.max(View.MeasureSpec.getSize(i), getMeasuredWidth()), getMeasuredHeight());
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
                d02 d02Var = ((uue) this.R1).b;
                if (d02Var != null) {
                    ChatActivityEnterView chatActivityEnterView = d02Var.a;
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
                    ((ys6) this.R1).H = true;
                    postDelayed(new xt3(this, (byte) 26), 1000L);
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
                if (motionEvent.getAction() == 1 && !an.J3(this)) {
                    clearFocus();
                    requestFocus();
                }
                return onTouchEvent;
            case 2:
                n7 n7Var = ((r34) obj).e;
                if (!n7Var.isEnabled()) {
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getAction() == 0) {
                    n7Var.requestFocus();
                    an.J3(n7Var);
                }
                return super.onTouchEvent(motionEvent);
            case 6:
                gla glaVar = (gla) obj;
                cp5 cp5Var = glaVar.f;
                if (cp5Var != null) {
                    cp5Var.a();
                    glaVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
                    glaVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 8:
                mtb mtbVar = (mtb) obj;
                cp5 cp5Var2 = mtbVar.f;
                if (cp5Var2 != null) {
                    cp5Var2.a();
                    mtbVar.f = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
                    mtbVar.fullScroll(130);
                    clearFocus();
                    requestFocus();
                }
                return super.onTouchEvent(motionEvent);
            case 9:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                cp5 cp5Var3 = usersSelectActivity.U;
                if (cp5Var3 != null) {
                    cp5Var3.a();
                    usersSelectActivity.U = null;
                }
                if (motionEvent.getAction() == 0 && !an.J3(this)) {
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
                bue bueVar = ((lue) this.R1).R;
                if (i2 != 0 && layout != null && bueVar != null) {
                    float maxTextHeight = bueVar.getMaxTextHeight();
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
