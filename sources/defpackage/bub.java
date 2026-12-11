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
public class bub extends p64 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final ztb s0;
    public rob t0;
    public int u0;
    public int v0;
    public int w0;
    public c38 x0;
    public int y0;
    public int z0;

    public bub(Context context, PointF pointF, int i, CharSequence charSequence, rob robVar, int i2) {
        super(context, pointF);
        this.x0 = c38.e;
        this.v0 = i;
        ztb ztbVar = new ztb(this, context);
        this.s0 = ztbVar;
        ru7.i(ztbVar);
        ztbVar.setGravity(19);
        ztbVar.setBackgroundColor(0);
        ztbVar.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        ztbVar.setClickable(false);
        ztbVar.setEnabled(false);
        ztbVar.setCursorColor(-1);
        ztbVar.setTextSize(0, this.v0);
        ztbVar.setCursorSize(am.M(this.v0 * 0.4f));
        ztbVar.setText(charSequence);
        t();
        ztbVar.setTextColor(robVar.a);
        ztbVar.setTypeface(null, 1);
        ztbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            ztbVar.setImeOptions(285212672);
        } else {
            ztbVar.setImeOptions(268435456);
        }
        ztbVar.setFocusableInTouchMode(true);
        ztbVar.setInputType(16384);
        ztbVar.setSingleLine(false);
        addView(ztbVar, b1f.e(-2, -2, 51));
        if (i3 >= 29) {
            ztbVar.setBreakStrategy(0);
        } else {
            ztbVar.setBreakStrategy(0);
        }
        setSwatch(robVar);
        setType(i2);
        k();
        ztbVar.addTextChangedListener(new dz1(this));
    }

    @Override
    public final o64 a() {
        return new aub(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public ww3 getEditText() {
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
    public vd9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (am.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (am.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = gp9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        ztb ztbVar = this.s0;
        return new vd9(e, (positionY - (((M2 - ztbVar.getExtendedPaddingTop()) - am.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - ztbVar.getExtendedPaddingBottom()) * scaleX);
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

    public rob getSwatch() {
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

    public c38 getTypeface() {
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
        ztb ztbVar = this.s0;
        ztbVar.setEnabled(true);
        ztbVar.setClickable(true);
        ztbVar.requestFocus();
        ztbVar.setSelection(ztbVar.getText().length());
        am.g3(new lab(this, (byte) 29), 300L);
    }

    public void r() {
        ztb ztbVar = this.s0;
        ztbVar.clearFocus();
        ztbVar.setEnabled(false);
        ztbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        ztb ztbVar = this.s0;
        ztbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            ztbVar.setFrameColor(i2);
            i2 = am.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (am.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            ztbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (am.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            ztbVar.setFrameColor(i4);
        } else {
            ztbVar.setFrameColor(0);
        }
        ztbVar.setTextColor(i2);
        ztbVar.setCursorColor(i2);
        ztbVar.setHandlesColor(i2);
        ztbVar.setHighlightColor(jwb.r1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        ztb ztbVar = this.s0;
        ztbVar.setTextSize(0, f);
        ztbVar.setCursorSize(am.M(f * 0.4f));
        if (ztbVar.getText() != null) {
            Editable text = ztbVar.getText();
            xx3[] xx3VarArr = (xx3[]) text.getSpans(0, text.length(), xx3.class);
            for (int i2 = 0; i2 < xx3VarArr.length; i2++) {
                xx3 xx3Var = xx3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                xx3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(xx3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    xx3Var.c = abs;
                    if (abs == 0) {
                        xx3Var.c = am.M(20.0f);
                    }
                }
                xx3VarArr[i2].b = 0.85f;
            }
            for (an anVar : (an[]) text.getSpans(0, text.length(), an.class)) {
                anVar.replaceFontMetrics(getFontMetricsInt());
            }
            ztbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(rob robVar) {
        this.t0 = new rob(robVar.b, robVar.c, robVar.a);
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
        Iterator it = c38.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c38 c38Var = (c38) it.next();
            if (c38Var.a.equals(str)) {
                setTypeface(c38Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        ztb ztbVar = this.s0;
        if (ztbVar.getText().length() <= 0) {
            ztbVar.setHint(jh6.M0(2131743765, null));
            ztbVar.setHintTextColor(1627389951);
            return;
        }
        ztbVar.setHint((CharSequence) null);
    }

    public void setTypeface(c38 c38Var) {
        this.x0 = c38Var;
        if (c38Var != null) {
            this.s0.setTypeface(c38Var.b());
        }
        m();
    }

    public bub(Context context, bub bubVar, PointF pointF) {
        this(context, pointF, bubVar.v0, bubVar.getText(), bubVar.getSwatch(), bubVar.u0);
        setRotation(bubVar.getRotation());
        setScale(bubVar.getScale());
        setTypeface(bubVar.getTypeface());
        setAlign(bubVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = jh6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
