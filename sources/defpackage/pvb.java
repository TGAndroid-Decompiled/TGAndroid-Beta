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
public class pvb extends e74 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final nvb s0;
    public cqb t0;
    public int u0;
    public int v0;
    public int w0;
    public f48 x0;
    public int y0;
    public int z0;

    public pvb(Context context, PointF pointF, int i, CharSequence charSequence, cqb cqbVar, int i2) {
        super(context, pointF);
        this.x0 = f48.e;
        this.v0 = i;
        nvb nvbVar = new nvb(this, context);
        this.s0 = nvbVar;
        ov7.i(nvbVar);
        nvbVar.setGravity(19);
        nvbVar.setBackgroundColor(0);
        nvbVar.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        nvbVar.setClickable(false);
        nvbVar.setEnabled(false);
        nvbVar.setCursorColor(-1);
        nvbVar.setTextSize(0, this.v0);
        nvbVar.setCursorSize(bm.M(this.v0 * 0.4f));
        nvbVar.setText(charSequence);
        t();
        nvbVar.setTextColor(cqbVar.a);
        nvbVar.setTypeface(null, 1);
        nvbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            nvbVar.setImeOptions(285212672);
        } else {
            nvbVar.setImeOptions(268435456);
        }
        nvbVar.setFocusableInTouchMode(true);
        nvbVar.setInputType(16384);
        nvbVar.setSingleLine(false);
        addView(nvbVar, x2f.e(-2, -2, 51));
        if (i3 >= 29) {
            nvbVar.setBreakStrategy(0);
        } else {
            nvbVar.setBreakStrategy(0);
        }
        setSwatch(cqbVar);
        setType(i2);
        k();
        nvbVar.addTextChangedListener(new dz1(this));
    }

    @Override
    public final d74 a() {
        return new ovb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public kx3 getEditText() {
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
    public xe9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (bm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ms9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        nvb nvbVar = this.s0;
        return new xe9(e, (positionY - (((M2 - nvbVar.getExtendedPaddingTop()) - bm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - nvbVar.getExtendedPaddingBottom()) * scaleX);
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

    public cqb getSwatch() {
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

    public f48 getTypeface() {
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
        nvb nvbVar = this.s0;
        nvbVar.setEnabled(true);
        nvbVar.setClickable(true);
        nvbVar.requestFocus();
        nvbVar.setSelection(nvbVar.getText().length());
        bm.g3(new vtb(this, (byte) 2), 300L);
    }

    public void r() {
        nvb nvbVar = this.s0;
        nvbVar.clearFocus();
        nvbVar.setEnabled(false);
        nvbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        nvb nvbVar = this.s0;
        nvbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            nvbVar.setFrameColor(i2);
            i2 = bm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (bm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            nvbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (bm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            nvbVar.setFrameColor(i4);
        } else {
            nvbVar.setFrameColor(0);
        }
        nvbVar.setTextColor(i2);
        nvbVar.setCursorColor(i2);
        nvbVar.setHandlesColor(i2);
        nvbVar.setHighlightColor(vxb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        nvb nvbVar = this.s0;
        nvbVar.setTextSize(0, f);
        nvbVar.setCursorSize(bm.M(f * 0.4f));
        if (nvbVar.getText() != null) {
            Editable text = nvbVar.getText();
            ly3[] ly3VarArr = (ly3[]) text.getSpans(0, text.length(), ly3.class);
            for (int i2 = 0; i2 < ly3VarArr.length; i2++) {
                ly3 ly3Var = ly3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                ly3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(ly3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    ly3Var.c = abs;
                    if (abs == 0) {
                        ly3Var.c = bm.M(20.0f);
                    }
                }
                ly3VarArr[i2].b = 0.85f;
            }
            for (bn bnVar : (bn[]) text.getSpans(0, text.length(), bn.class)) {
                bnVar.replaceFontMetrics(getFontMetricsInt());
            }
            nvbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(cqb cqbVar) {
        this.t0 = new cqb(cqbVar.b, cqbVar.c, cqbVar.a);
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
        Iterator it = f48.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f48 f48Var = (f48) it.next();
            if (f48Var.a.equals(str)) {
                setTypeface(f48Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        nvb nvbVar = this.s0;
        if (nvbVar.getText().length() <= 0) {
            nvbVar.setHint(fi6.M0(2131743749, null));
            nvbVar.setHintTextColor(1627389951);
            return;
        }
        nvbVar.setHint((CharSequence) null);
    }

    public void setTypeface(f48 f48Var) {
        this.x0 = f48Var;
        if (f48Var != null) {
            this.s0.setTypeface(f48Var.b());
        }
        m();
    }

    public pvb(Context context, pvb pvbVar, PointF pointF) {
        this(context, pointF, pvbVar.v0, pvbVar.getText(), pvbVar.getSwatch(), pvbVar.u0);
        setRotation(pvbVar.getRotation());
        setScale(pvbVar.getScale());
        setTypeface(pvbVar.getTypeface());
        setAlign(pvbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = fi6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
