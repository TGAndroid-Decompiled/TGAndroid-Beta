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
public class b4c extends ca4 {
    public za8 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final z3c v0;
    public qyb w0;
    public int x0;
    public int y0;
    public int z0;

    public b4c(Context context, PointF pointF, int i, CharSequence charSequence, qyb qybVar, int i2) {
        super(context, pointF);
        this.A0 = za8.e;
        this.y0 = i;
        z3c z3cVar = new z3c(this, context);
        this.v0 = z3cVar;
        v18.i(z3cVar);
        z3cVar.setGravity(19);
        z3cVar.setBackgroundColor(0);
        z3cVar.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        z3cVar.setClickable(false);
        z3cVar.setEnabled(false);
        z3cVar.setCursorColor(-1);
        z3cVar.setTextSize(0, this.y0);
        z3cVar.setCursorSize(cm.M(this.y0 * 0.4f));
        z3cVar.setText(charSequence);
        t();
        z3cVar.setTextColor(qybVar.a);
        z3cVar.setTypeface(null, 1);
        z3cVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            z3cVar.setImeOptions(285212672);
        } else {
            z3cVar.setImeOptions(268435456);
        }
        z3cVar.setFocusableInTouchMode(true);
        z3cVar.setInputType(16384);
        z3cVar.setSingleLine(false);
        addView(z3cVar, zdf.e(-2, -2, 51));
        if (i3 >= 29) {
            z3cVar.setBreakStrategy(0);
        } else {
            z3cVar.setBreakStrategy(0);
        }
        setSwatch(qybVar);
        setType(i2);
        k();
        z3cVar.addTextChangedListener(new b02(this));
    }

    @Override
    public final ba4 a() {
        return new a4c(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public zz3 getEditText() {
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
    public yl9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (cm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (cm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float v = le9.v(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        z3c z3cVar = this.v0;
        return new yl9(v, (positionY - (((M2 - z3cVar.getExtendedPaddingTop()) - cm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + v) - v, (M2 - z3cVar.getExtendedPaddingBottom()) * scaleX);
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

    public qyb getSwatch() {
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

    public za8 getTypeface() {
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
        z3c z3cVar = this.v0;
        z3cVar.setEnabled(true);
        z3cVar.setClickable(true);
        z3cVar.requestFocus();
        z3cVar.setSelection(z3cVar.getText().length());
        cm.g3(new stb(this, (byte) 8), 300L);
    }

    public void r() {
        z3c z3cVar = this.v0;
        z3cVar.clearFocus();
        z3cVar.setEnabled(false);
        z3cVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        z3c z3cVar = this.v0;
        z3cVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            z3cVar.setFrameColor(i2);
            i2 = cm.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (cm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            z3cVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (cm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            z3cVar.setFrameColor(i4);
        } else {
            z3cVar.setFrameColor(0);
        }
        z3cVar.setTextColor(i2);
        z3cVar.setCursorColor(i2);
        z3cVar.setHandlesColor(i2);
        z3cVar.setHighlightColor(j6c.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        z3c z3cVar = this.v0;
        z3cVar.setTextSize(0, f);
        z3cVar.setCursorSize(cm.M(f * 0.4f));
        if (z3cVar.getText() != null) {
            Editable text = z3cVar.getText();
            j14[] j14VarArr = (j14[]) text.getSpans(0, text.length(), j14.class);
            for (int i2 = 0; i2 < j14VarArr.length; i2++) {
                j14 j14Var = j14VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                j14Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(j14Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    j14Var.c = abs;
                    if (abs == 0) {
                        j14Var.c = cm.M(20.0f);
                    }
                }
                j14VarArr[i2].b = 0.85f;
            }
            for (cn cnVar : (cn[]) text.getSpans(0, text.length(), cn.class)) {
                cnVar.replaceFontMetrics(getFontMetricsInt());
            }
            z3cVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(qyb qybVar) {
        this.w0 = new qyb(qybVar.b, qybVar.c, qybVar.a);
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
        Iterator it = za8.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            za8 za8Var = (za8) it.next();
            if (za8Var.a.equals(str)) {
                setTypeface(za8Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        z3c z3cVar = this.v0;
        if (z3cVar.getText().length() <= 0) {
            z3cVar.setHint(on6.M0(2131743713, null));
            z3cVar.setHintTextColor(1627389951);
            return;
        }
        z3cVar.setHint((CharSequence) null);
    }

    public void setTypeface(za8 za8Var) {
        this.A0 = za8Var;
        if (za8Var != null) {
            this.v0.setTypeface(za8Var.b());
        }
        m();
    }

    public b4c(Context context, b4c b4cVar, PointF pointF) {
        this(context, pointF, b4cVar.y0, b4cVar.getText(), b4cVar.getSwatch(), b4cVar.x0);
        setRotation(b4cVar.getRotation());
        setScale(b4cVar.getScale());
        setTypeface(b4cVar.getTypeface());
        setAlign(b4cVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = on6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
