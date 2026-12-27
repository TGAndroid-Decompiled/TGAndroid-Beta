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
public class hpd extends db4 {
    public jc8 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final fpd v0;
    public l0c w0;
    public int x0;
    public int y0;
    public int z0;

    public hpd(Context context, PointF pointF, int i, CharSequence charSequence, l0c l0cVar, int i2) {
        super(context, pointF);
        this.A0 = jc8.e;
        this.y0 = i;
        fpd fpdVar = new fpd(this, context);
        this.v0 = fpdVar;
        e38.i(fpdVar);
        fpdVar.setGravity(19);
        fpdVar.setBackgroundColor(0);
        fpdVar.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        fpdVar.setClickable(false);
        fpdVar.setEnabled(false);
        fpdVar.setCursorColor(-1);
        fpdVar.setTextSize(0, this.y0);
        fpdVar.setCursorSize(an.M(this.y0 * 0.4f));
        fpdVar.setText(charSequence);
        t();
        fpdVar.setTextColor(l0cVar.a);
        fpdVar.setTypeface(null, 1);
        fpdVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            fpdVar.setImeOptions(285212672);
        } else {
            fpdVar.setImeOptions(268435456);
        }
        fpdVar.setFocusableInTouchMode(true);
        fpdVar.setInputType(16384);
        fpdVar.setSingleLine(false);
        addView(fpdVar, tzg.e(-2, -2, 51));
        if (i3 >= 29) {
            fpdVar.setBreakStrategy(0);
        } else {
            fpdVar.setBreakStrategy(0);
        }
        setSwatch(l0cVar);
        setType(i2);
        k();
        fpdVar.addTextChangedListener(new s02(this));
    }

    @Override
    public final cb4 a() {
        return new gpd(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public c14 getEditText() {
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
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (an.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (an.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = de9.u(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        fpd fpdVar = this.v0;
        return new mn9(u, (positionY - (((M2 - fpdVar.getExtendedPaddingTop()) - an.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + u) - u, (M2 - fpdVar.getExtendedPaddingBottom()) * scaleX);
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

    public l0c getSwatch() {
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

    public jc8 getTypeface() {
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
        fpd fpdVar = this.v0;
        fpdVar.setEnabled(true);
        fpdVar.setClickable(true);
        fpdVar.requestFocus();
        fpdVar.setSelection(fpdVar.getText().length());
        an.i3(new oub(this, (byte) 11), 300L);
    }

    public void r() {
        fpd fpdVar = this.v0;
        fpdVar.clearFocus();
        fpdVar.setEnabled(false);
        fpdVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        fpd fpdVar = this.v0;
        fpdVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            fpdVar.setFrameColor(i2);
            i2 = an.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (an.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            fpdVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (an.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            fpdVar.setFrameColor(i4);
        } else {
            fpdVar.setFrameColor(0);
        }
        fpdVar.setTextColor(i2);
        fpdVar.setCursorColor(i2);
        fpdVar.setHandlesColor(i2);
        fpdVar.setHighlightColor(ord.q1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        fpd fpdVar = this.v0;
        fpdVar.setTextSize(0, f);
        fpdVar.setCursorSize(an.M(f * 0.4f));
        if (fpdVar.getText() != null) {
            Editable text = fpdVar.getText();
            m24[] m24VarArr = (m24[]) text.getSpans(0, text.length(), m24.class);
            for (int i2 = 0; i2 < m24VarArr.length; i2++) {
                m24 m24Var = m24VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                m24Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(m24Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    m24Var.c = abs;
                    if (abs == 0) {
                        m24Var.c = an.M(20.0f);
                    }
                }
                m24VarArr[i2].b = 0.85f;
            }
            for (ao aoVar : (ao[]) text.getSpans(0, text.length(), ao.class)) {
                aoVar.replaceFontMetrics(getFontMetricsInt());
            }
            fpdVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(l0c l0cVar) {
        this.w0 = new l0c(l0cVar.b, l0cVar.c, l0cVar.a);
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
        Iterator it = jc8.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            jc8 jc8Var = (jc8) it.next();
            if (jc8Var.a.equals(str)) {
                setTypeface(jc8Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        fpd fpdVar = this.v0;
        if (fpdVar.getText().length() <= 0) {
            fpdVar.setHint(qo6.M0(2131743642, null));
            fpdVar.setHintTextColor(1627389951);
            return;
        }
        fpdVar.setHint((CharSequence) null);
    }

    public void setTypeface(jc8 jc8Var) {
        this.A0 = jc8Var;
        if (jc8Var != null) {
            this.v0.setTypeface(jc8Var.b());
        }
        m();
    }

    public hpd(Context context, hpd hpdVar, PointF pointF) {
        this(context, pointF, hpdVar.y0, hpdVar.getText(), hpdVar.getSwatch(), hpdVar.x0);
        setRotation(hpdVar.getRotation());
        setScale(hpdVar.getScale());
        setTypeface(hpdVar.getTypeface());
        setAlign(hpdVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = qo6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
