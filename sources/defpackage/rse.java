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
public class rse extends p54 {
    public y18 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final pse v0;
    public kjb w0;
    public int x0;
    public int y0;
    public int z0;

    public rse(Context context, PointF pointF, int i, CharSequence charSequence, kjb kjbVar, int i2) {
        super(context, pointF);
        this.A0 = y18.e;
        this.y0 = i;
        pse pseVar = new pse(this, context);
        this.v0 = pseVar;
        ws7.i(pseVar);
        pseVar.setGravity(19);
        pseVar.setBackgroundColor(0);
        pseVar.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        pseVar.setClickable(false);
        pseVar.setEnabled(false);
        pseVar.setCursorColor(-1);
        pseVar.setTextSize(0, this.y0);
        pseVar.setCursorSize(pm.M(this.y0 * 0.4f));
        pseVar.setText(charSequence);
        t();
        pseVar.setTextColor(kjbVar.a);
        pseVar.setTypeface(null, 1);
        pseVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            pseVar.setImeOptions(285212672);
        } else {
            pseVar.setImeOptions(268435456);
        }
        pseVar.setFocusableInTouchMode(true);
        pseVar.setInputType(16384);
        pseVar.setSingleLine(false);
        addView(pseVar, g2i.e(-2, -2, 51));
        if (i3 >= 29) {
            pseVar.setBreakStrategy(0);
        } else {
            pseVar.setBreakStrategy(0);
        }
        setSwatch(kjbVar);
        setType(i2);
        k();
        pseVar.addTextChangedListener(new xx1(this));
    }

    @Override
    public final o54 a() {
        return new qse(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public kw3 getEditText() {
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
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (pm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float g = loa.g(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        pse pseVar = this.v0;
        return new pa9(g, (positionY - (((M2 - pseVar.getExtendedPaddingTop()) - pm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + g) - g, (M2 - pseVar.getExtendedPaddingBottom()) * scaleX);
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

    public kjb getSwatch() {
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

    public y18 getTypeface() {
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
        pse pseVar = this.v0;
        pseVar.setEnabled(true);
        pseVar.setClickable(true);
        pseVar.requestFocus();
        pseVar.setSelection(pseVar.getText().length());
        pm.i3(new ocb(this, (byte) 13), 300L);
    }

    public void r() {
        pse pseVar = this.v0;
        pseVar.clearFocus();
        pseVar.setEnabled(false);
        pseVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        pse pseVar = this.v0;
        pseVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            pseVar.setFrameColor(i2);
            i2 = pm.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (pm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            pseVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (pm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            pseVar.setFrameColor(i4);
        } else {
            pseVar.setFrameColor(0);
        }
        pseVar.setTextColor(i2);
        pseVar.setCursorColor(i2);
        pseVar.setHandlesColor(i2);
        pseVar.setHighlightColor(ave.q1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        pse pseVar = this.v0;
        pseVar.setTextSize(0, f);
        pseVar.setCursorSize(pm.M(f * 0.4f));
        if (pseVar.getText() != null) {
            Editable text = pseVar.getText();
            tx3[] tx3VarArr = (tx3[]) text.getSpans(0, text.length(), tx3.class);
            for (int i2 = 0; i2 < tx3VarArr.length; i2++) {
                tx3 tx3Var = tx3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                tx3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(tx3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    tx3Var.c = abs;
                    if (abs == 0) {
                        tx3Var.c = pm.M(20.0f);
                    }
                }
                tx3VarArr[i2].b = 0.85f;
            }
            for (pn pnVar : (pn[]) text.getSpans(0, text.length(), pn.class)) {
                pnVar.replaceFontMetrics(getFontMetricsInt());
            }
            pseVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(kjb kjbVar) {
        this.w0 = new kjb(kjbVar.b, kjbVar.c, kjbVar.a);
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
        Iterator it = y18.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            y18 y18Var = (y18) it.next();
            if (y18Var.a.equals(str)) {
                setTypeface(y18Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        pse pseVar = this.v0;
        if (pseVar.getText().length() <= 0) {
            pseVar.setHint(rf6.M0(2131743606, null));
            pseVar.setHintTextColor(1627389951);
            return;
        }
        pseVar.setHint((CharSequence) null);
    }

    public void setTypeface(y18 y18Var) {
        this.A0 = y18Var;
        if (y18Var != null) {
            this.v0.setTypeface(y18Var.b());
        }
        m();
    }

    public rse(Context context, rse rseVar, PointF pointF) {
        this(context, pointF, rseVar.y0, rseVar.getText(), rseVar.getSwatch(), rseVar.x0);
        setRotation(rseVar.getRotation());
        setScale(rseVar.getScale());
        setTypeface(rseVar.getTypeface());
        setAlign(rseVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = rf6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
