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
public class awb extends h74 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final yvb s0;
    public pqb t0;
    public int u0;
    public int v0;
    public int w0;
    public m48 x0;
    public int y0;
    public int z0;

    public awb(Context context, PointF pointF, int i, CharSequence charSequence, pqb pqbVar, int i2) {
        super(context, pointF);
        this.x0 = m48.e;
        this.v0 = i;
        yvb yvbVar = new yvb(this, context);
        this.s0 = yvbVar;
        uv7.i(yvbVar);
        yvbVar.setGravity(19);
        yvbVar.setBackgroundColor(0);
        yvbVar.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        yvbVar.setClickable(false);
        yvbVar.setEnabled(false);
        yvbVar.setCursorColor(-1);
        yvbVar.setTextSize(0, this.v0);
        yvbVar.setCursorSize(bm.M(this.v0 * 0.4f));
        yvbVar.setText(charSequence);
        t();
        yvbVar.setTextColor(pqbVar.a);
        yvbVar.setTypeface(null, 1);
        yvbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            yvbVar.setImeOptions(285212672);
        } else {
            yvbVar.setImeOptions(268435456);
        }
        yvbVar.setFocusableInTouchMode(true);
        yvbVar.setInputType(16384);
        yvbVar.setSingleLine(false);
        addView(yvbVar, l3f.e(-2, -2, 51));
        if (i3 >= 29) {
            yvbVar.setBreakStrategy(0);
        } else {
            yvbVar.setBreakStrategy(0);
        }
        setSwatch(pqbVar);
        setType(i2);
        k();
        yvbVar.addTextChangedListener(new dz1(this));
    }

    @Override
    public final g74 a() {
        return new zvb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public nx3 getEditText() {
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
    public df9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (bm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ss9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        yvb yvbVar = this.s0;
        return new df9(e, (positionY - (((M2 - yvbVar.getExtendedPaddingTop()) - bm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - yvbVar.getExtendedPaddingBottom()) * scaleX);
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

    public pqb getSwatch() {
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

    public m48 getTypeface() {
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
        yvb yvbVar = this.s0;
        yvbVar.setEnabled(true);
        yvbVar.setClickable(true);
        yvbVar.requestFocus();
        yvbVar.setSelection(yvbVar.getText().length());
        bm.g3(new wrb(this, (byte) 3), 300L);
    }

    public void r() {
        yvb yvbVar = this.s0;
        yvbVar.clearFocus();
        yvbVar.setEnabled(false);
        yvbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        yvb yvbVar = this.s0;
        yvbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            yvbVar.setFrameColor(i2);
            i2 = bm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (bm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            yvbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (bm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            yvbVar.setFrameColor(i4);
        } else {
            yvbVar.setFrameColor(0);
        }
        yvbVar.setTextColor(i2);
        yvbVar.setCursorColor(i2);
        yvbVar.setHandlesColor(i2);
        yvbVar.setHighlightColor(gyb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        yvb yvbVar = this.s0;
        yvbVar.setTextSize(0, f);
        yvbVar.setCursorSize(bm.M(f * 0.4f));
        if (yvbVar.getText() != null) {
            Editable text = yvbVar.getText();
            oy3[] oy3VarArr = (oy3[]) text.getSpans(0, text.length(), oy3.class);
            for (int i2 = 0; i2 < oy3VarArr.length; i2++) {
                oy3 oy3Var = oy3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                oy3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(oy3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    oy3Var.c = abs;
                    if (abs == 0) {
                        oy3Var.c = bm.M(20.0f);
                    }
                }
                oy3VarArr[i2].b = 0.85f;
            }
            for (bn bnVar : (bn[]) text.getSpans(0, text.length(), bn.class)) {
                bnVar.replaceFontMetrics(getFontMetricsInt());
            }
            yvbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(pqb pqbVar) {
        this.t0 = new pqb(pqbVar.b, pqbVar.c, pqbVar.a);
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
        Iterator it = m48.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            m48 m48Var = (m48) it.next();
            if (m48Var.a.equals(str)) {
                setTypeface(m48Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        yvb yvbVar = this.s0;
        if (yvbVar.getText().length() <= 0) {
            yvbVar.setHint(ki6.M0(2131743749, null));
            yvbVar.setHintTextColor(1627389951);
            return;
        }
        yvbVar.setHint((CharSequence) null);
    }

    public void setTypeface(m48 m48Var) {
        this.x0 = m48Var;
        if (m48Var != null) {
            this.s0.setTypeface(m48Var.b());
        }
        m();
    }

    public awb(Context context, awb awbVar, PointF pointF) {
        this(context, pointF, awbVar.v0, awbVar.getText(), awbVar.getSwatch(), awbVar.u0);
        setRotation(awbVar.getRotation());
        setScale(awbVar.getScale());
        setTypeface(awbVar.getTypeface());
        setAlign(awbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ki6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
