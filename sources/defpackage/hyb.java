package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
public class hyb extends e74 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final fyb s0;
    public vsb t0;
    public int u0;
    public int v0;
    public int w0;
    public b68 x0;
    public int y0;
    public int z0;

    public hyb(Context context, PointF pointF, int i, CharSequence charSequence, vsb vsbVar, int i2) {
        super(context, pointF);
        this.x0 = b68.e;
        this.v0 = i;
        fyb fybVar = new fyb(this, context);
        this.s0 = fybVar;
        xw7.i(fybVar);
        fybVar.setGravity(19);
        fybVar.setBackgroundColor(0);
        fybVar.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        fybVar.setClickable(false);
        fybVar.setEnabled(false);
        fybVar.setCursorColor(-1);
        fybVar.setTextSize(0, this.v0);
        fybVar.setCursorSize(bm.M(this.v0 * 0.4f));
        fybVar.setText(charSequence);
        t();
        fybVar.setTextColor(vsbVar.a);
        fybVar.setTypeface(null, 1);
        fybVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            fybVar.setImeOptions(285212672);
        } else {
            fybVar.setImeOptions(268435456);
        }
        fybVar.setFocusableInTouchMode(true);
        fybVar.setInputType(16384);
        fybVar.setSingleLine(false);
        addView(fybVar, n6f.e(-2, -2, 51));
        if (i3 >= 29) {
            fybVar.setBreakStrategy(0);
        } else {
            fybVar.setBreakStrategy(0);
        }
        setSwatch(vsbVar);
        setType(i2);
        k();
        fybVar.addTextChangedListener(new wy1(this));
    }

    @Override
    public final d74 a() {
        return new gyb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public ox3 getEditText() {
        return this.s0;
    }

    public View getFocusedView() {
        return this.s0;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return this.s0.getPaint().getFontMetricsInt();
    }

    public float getFontSize() {
        return this.s0.getTextSize();
    }

    @Override
    public yg9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (bm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = nu9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        fyb fybVar = this.s0;
        return new yg9(e, (positionY - (((M2 - fybVar.getExtendedPaddingTop()) - bm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - fybVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override
    public float getStickyPaddingBottom() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override
    public float getStickyPaddingLeft() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override
    public float getStickyPaddingRight() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override
    public float getStickyPaddingTop() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public vsb getSwatch() {
        return this.t0;
    }

    public CharSequence getText() {
        return this.s0.getText();
    }

    public int getTextSize() {
        return (int) this.s0.getTextSize();
    }

    public int getType() {
        return this.u0;
    }

    public b68 getTypeface() {
        return this.x0;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void q() {
        fyb fybVar = this.s0;
        fybVar.setEnabled(true);
        fybVar.setClickable(true);
        fybVar.requestFocus();
        fybVar.setSelection(fybVar.getText().length());
        bm.h3(new eyb(this, (byte) 0), 300L);
    }

    public void r() {
        fyb fybVar = this.s0;
        fybVar.clearFocus();
        fybVar.setEnabled(false);
        fybVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        fyb fybVar = this.s0;
        fybVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            fybVar.setFrameColor(i2);
            i2 = bm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (bm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            fybVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (bm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            fybVar.setFrameColor(i4);
        } else {
            fybVar.setFrameColor(0);
        }
        fybVar.setTextColor(i2);
        fybVar.setCursorColor(i2);
        fybVar.setHandlesColor(i2);
        fybVar.setHighlightColor(p0c.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        fyb fybVar = this.s0;
        fybVar.setTextSize(0, f);
        fybVar.setCursorSize(bm.M(f * 0.4f));
        if (fybVar.getText() != null) {
            Editable text = fybVar.getText();
            py3[] py3VarArr = (py3[]) text.getSpans(0, text.length(), py3.class);
            for (int i2 = 0; i2 < py3VarArr.length; i2++) {
                py3 py3Var = py3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                py3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(py3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    py3Var.c = abs;
                    if (abs == 0) {
                        py3Var.c = bm.M(20.0f);
                    }
                }
                py3VarArr[i2].b = 0.85f;
            }
            for (bn bnVar : (bn[]) text.getSpans(0, text.length(), bn.class)) {
                bnVar.replaceFontMetrics(getFontMetricsInt());
            }
            fybVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(vsb vsbVar) {
        this.t0 = new vsb(vsbVar.b, vsbVar.c, vsbVar.a);
        s();
    }

    public void setText(CharSequence charSequence) {
        this.s0.setText(charSequence);
        t();
    }

    public void setType(int i) {
        this.u0 = i;
        s();
    }

    public void setTypeface(String str) {
        Iterator it = b68.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b68 b68Var = (b68) it.next();
            if (b68Var.a.equals(str)) {
                setTypeface(b68Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        fyb fybVar = this.s0;
        if (fybVar.getText().length() <= 0) {
            fybVar.setHint(wi6.M0(2131743670, null));
            fybVar.setHintTextColor(1627389951);
            return;
        }
        fybVar.setHint((CharSequence) null);
    }

    public void setTypeface(b68 b68Var) {
        this.x0 = b68Var;
        if (b68Var != null) {
            this.s0.setTypeface(b68Var.b());
        }
        m();
    }

    public hyb(Context context, hyb hybVar, PointF pointF) {
        this(context, pointF, hybVar.v0, hybVar.getText(), hybVar.getSwatch(), hybVar.u0);
        setRotation(hybVar.getRotation());
        setScale(hybVar.getScale());
        setTypeface(hybVar.getTypeface());
        setAlign(hybVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = wi6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
