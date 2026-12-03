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
public class prb extends j64 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final nrb s0;
    public dmb t0;
    public int u0;
    public int v0;
    public int w0;
    public t08 x0;
    public int y0;
    public int z0;

    public prb(Context context, PointF pointF, int i, CharSequence charSequence, dmb dmbVar, int i2) {
        super(context, pointF);
        this.x0 = t08.e;
        this.v0 = i;
        nrb nrbVar = new nrb(this, context);
        this.s0 = nrbVar;
        ds7.i(nrbVar);
        nrbVar.setGravity(19);
        nrbVar.setBackgroundColor(0);
        nrbVar.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
        nrbVar.setClickable(false);
        nrbVar.setEnabled(false);
        nrbVar.setCursorColor(-1);
        nrbVar.setTextSize(0, this.v0);
        nrbVar.setCursorSize(ol.M(this.v0 * 0.4f));
        nrbVar.setText(charSequence);
        t();
        nrbVar.setTextColor(dmbVar.a);
        nrbVar.setTypeface(null, 1);
        nrbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            nrbVar.setImeOptions(285212672);
        } else {
            nrbVar.setImeOptions(268435456);
        }
        nrbVar.setFocusableInTouchMode(true);
        nrbVar.setInputType(16384);
        nrbVar.setSingleLine(false);
        addView(nrbVar, sye.e(-2, -2, 51));
        if (i3 >= 29) {
            nrbVar.setBreakStrategy(0);
        } else {
            nrbVar.setBreakStrategy(0);
        }
        setSwatch(dmbVar);
        setType(i2);
        k();
        nrbVar.addTextChangedListener(new yy1(this, (byte) 3));
    }

    @Override
    public final i64 a() {
        return new orb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public ow3 getEditText() {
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
    public ib9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (ol.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (ol.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = cn9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        nrb nrbVar = this.s0;
        return new ib9(e, (positionY - (((M2 - nrbVar.getExtendedPaddingTop()) - ol.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - nrbVar.getExtendedPaddingBottom()) * scaleX);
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

    public dmb getSwatch() {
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

    public t08 getTypeface() {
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
        nrb nrbVar = this.s0;
        nrbVar.setEnabled(true);
        nrbVar.setClickable(true);
        nrbVar.requestFocus();
        nrbVar.setSelection(nrbVar.getText().length());
        ol.e3(new ncb(this, (byte) 19), 300L);
    }

    public void r() {
        nrb nrbVar = this.s0;
        nrbVar.clearFocus();
        nrbVar.setEnabled(false);
        nrbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        nrb nrbVar = this.s0;
        nrbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            nrbVar.setFrameColor(i2);
            i2 = ol.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (ol.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            nrbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (ol.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            nrbVar.setFrameColor(i4);
        } else {
            nrbVar.setFrameColor(0);
        }
        nrbVar.setTextColor(i2);
        nrbVar.setCursorColor(i2);
        nrbVar.setHandlesColor(i2);
        nrbVar.setHighlightColor(wtb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        nrb nrbVar = this.s0;
        nrbVar.setTextSize(0, f);
        nrbVar.setCursorSize(ol.M(f * 0.4f));
        if (nrbVar.getText() != null) {
            Editable text = nrbVar.getText();
            px3[] px3VarArr = (px3[]) text.getSpans(0, text.length(), px3.class);
            for (int i2 = 0; i2 < px3VarArr.length; i2++) {
                px3 px3Var = px3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                px3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(px3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    px3Var.c = abs;
                    if (abs == 0) {
                        px3Var.c = ol.M(20.0f);
                    }
                }
                px3VarArr[i2].b = 0.85f;
            }
            for (om omVar : (om[]) text.getSpans(0, text.length(), om.class)) {
                omVar.replaceFontMetrics(getFontMetricsInt());
            }
            nrbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(dmb dmbVar) {
        this.t0 = new dmb(dmbVar.b, dmbVar.c, dmbVar.a);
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
        Iterator it = t08.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            t08 t08Var = (t08) it.next();
            if (t08Var.a.equals(str)) {
                setTypeface(t08Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        nrb nrbVar = this.s0;
        if (nrbVar.getText().length() <= 0) {
            nrbVar.setHint(of6.M0(2131743832, null));
            nrbVar.setHintTextColor(1627389951);
            return;
        }
        nrbVar.setHint((CharSequence) null);
    }

    public void setTypeface(t08 t08Var) {
        this.x0 = t08Var;
        if (t08Var != null) {
            this.s0.setTypeface(t08Var.b());
        }
        m();
    }

    public prb(Context context, prb prbVar, PointF pointF) {
        this(context, pointF, prbVar.v0, prbVar.getText(), prbVar.getSwatch(), prbVar.u0);
        setRotation(prbVar.getRotation());
        setScale(prbVar.getScale());
        setTypeface(prbVar.getTypeface());
        setAlign(prbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = of6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
