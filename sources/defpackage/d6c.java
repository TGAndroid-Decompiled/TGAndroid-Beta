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
public class d6c extends jb4 {
    public nc8 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final b6c v0;
    public s0c w0;
    public int x0;
    public int y0;
    public int z0;

    public d6c(Context context, PointF pointF, int i, CharSequence charSequence, s0c s0cVar, int i2) {
        super(context, pointF);
        this.A0 = nc8.e;
        this.y0 = i;
        b6c b6cVar = new b6c(this, context);
        this.v0 = b6cVar;
        j38.i(b6cVar);
        b6cVar.setGravity(19);
        b6cVar.setBackgroundColor(0);
        b6cVar.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        b6cVar.setClickable(false);
        b6cVar.setEnabled(false);
        b6cVar.setCursorColor(-1);
        b6cVar.setTextSize(0, this.y0);
        b6cVar.setCursorSize(cn.M(this.y0 * 0.4f));
        b6cVar.setText(charSequence);
        t();
        b6cVar.setTextColor(s0cVar.a);
        b6cVar.setTypeface(null, 1);
        b6cVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            b6cVar.setImeOptions(285212672);
        } else {
            b6cVar.setImeOptions(268435456);
        }
        b6cVar.setFocusableInTouchMode(true);
        b6cVar.setInputType(16384);
        b6cVar.setSingleLine(false);
        addView(b6cVar, mgf.e(-2, -2, 51));
        if (i3 >= 29) {
            b6cVar.setBreakStrategy(0);
        } else {
            b6cVar.setBreakStrategy(0);
        }
        setSwatch(s0cVar);
        setType(i2);
        k();
        b6cVar.addTextChangedListener(new z02(this));
    }

    @Override
    public final ib4 a() {
        return new c6c(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public h14 getEditText() {
        return this.v0;
    }

    public View getFocusedView() {
        return this.v0;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return this.v0.getPaint().getFontMetricsInt();
    }

    public float getFontSize() {
        return this.v0.getTextSize();
    }

    @Override
    public sn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (cn.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (cn.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float v = dg9.v(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        b6c b6cVar = this.v0;
        return new sn9(v, (positionY - (((M2 - b6cVar.getExtendedPaddingTop()) - cn.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + v) - v, (M2 - b6cVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override
    public float getStickyPaddingBottom() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override
    public float getStickyPaddingLeft() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override
    public float getStickyPaddingRight() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override
    public float getStickyPaddingTop() {
        RectF rectF = this.v0.a2;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public s0c getSwatch() {
        return this.w0;
    }

    public CharSequence getText() {
        return this.v0.getText();
    }

    public int getTextSize() {
        return (int) this.v0.getTextSize();
    }

    public int getType() {
        return this.x0;
    }

    public nc8 getTypeface() {
        return this.A0;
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
        b6c b6cVar = this.v0;
        b6cVar.setEnabled(true);
        b6cVar.setClickable(true);
        b6cVar.requestFocus();
        b6cVar.setSelection(b6cVar.getText().length());
        cn.h3(new vub(this, (byte) 11), 300L);
    }

    public void r() {
        b6c b6cVar = this.v0;
        b6cVar.clearFocus();
        b6cVar.setEnabled(false);
        b6cVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        b6c b6cVar = this.v0;
        b6cVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            b6cVar.setFrameColor(i2);
            i2 = cn.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (cn.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            b6cVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (cn.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            b6cVar.setFrameColor(i4);
        } else {
            b6cVar.setFrameColor(0);
        }
        b6cVar.setTextColor(i2);
        b6cVar.setCursorColor(i2);
        b6cVar.setHandlesColor(i2);
        b6cVar.setHighlightColor(l8c.q1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        b6c b6cVar = this.v0;
        b6cVar.setTextSize(0, f);
        b6cVar.setCursorSize(cn.M(f * 0.4f));
        if (b6cVar.getText() != null) {
            Editable text = b6cVar.getText();
            r24[] r24VarArr = (r24[]) text.getSpans(0, text.length(), r24.class);
            for (int i2 = 0; i2 < r24VarArr.length; i2++) {
                r24 r24Var = r24VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                r24Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(r24Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    r24Var.c = abs;
                    if (abs == 0) {
                        r24Var.c = cn.M(20.0f);
                    }
                }
                r24VarArr[i2].b = 0.85f;
            }
            for (co coVar : (co[]) text.getSpans(0, text.length(), co.class)) {
                coVar.replaceFontMetrics(getFontMetricsInt());
            }
            b6cVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(s0c s0cVar) {
        this.w0 = new s0c(s0cVar.b, s0cVar.c, s0cVar.a);
        s();
    }

    public void setText(CharSequence charSequence) {
        this.v0.setText(charSequence);
        t();
    }

    public void setType(int i) {
        this.x0 = i;
        s();
    }

    public void setTypeface(String str) {
        Iterator it = nc8.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            nc8 nc8Var = (nc8) it.next();
            if (nc8Var.a.equals(str)) {
                setTypeface(nc8Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        b6c b6cVar = this.v0;
        if (b6cVar.getText().length() <= 0) {
            b6cVar.setHint(xo6.M0(2131743639, null));
            b6cVar.setHintTextColor(1627389951);
            return;
        }
        b6cVar.setHint((CharSequence) null);
    }

    public void setTypeface(nc8 nc8Var) {
        this.A0 = nc8Var;
        if (nc8Var != null) {
            this.v0.setTypeface(nc8Var.b());
        }
        m();
    }

    public d6c(Context context, d6c d6cVar, PointF pointF) {
        this(context, pointF, d6cVar.y0, d6cVar.getText(), d6cVar.getSwatch(), d6cVar.x0);
        setRotation(d6cVar.getRotation());
        setScale(d6cVar.getScale());
        setTypeface(d6cVar.getTypeface());
        setAlign(d6cVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = xo6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
