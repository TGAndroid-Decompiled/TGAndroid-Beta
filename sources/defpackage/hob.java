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
public class hob extends q44 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final fob s0;
    public yib t0;
    public int u0;
    public int v0;
    public int w0;
    public sx7 x0;
    public int y0;
    public int z0;

    public hob(Context context, PointF pointF, int i, CharSequence charSequence, yib yibVar, int i2) {
        super(context, pointF);
        this.x0 = sx7.e;
        this.v0 = i;
        fob fobVar = new fob(this, context);
        this.s0 = fobVar;
        ep7.i(fobVar);
        fobVar.setGravity(19);
        fobVar.setBackgroundColor(0);
        fobVar.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        fobVar.setClickable(false);
        fobVar.setEnabled(false);
        fobVar.setCursorColor(-1);
        fobVar.setTextSize(0, this.v0);
        fobVar.setCursorSize(gl.M(this.v0 * 0.4f));
        fobVar.setText(charSequence);
        t();
        fobVar.setTextColor(yibVar.a);
        fobVar.setTypeface(null, 1);
        fobVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            fobVar.setImeOptions(285212672);
        } else {
            fobVar.setImeOptions(268435456);
        }
        fobVar.setFocusableInTouchMode(true);
        fobVar.setInputType(16384);
        fobVar.setSingleLine(false);
        addView(fobVar, que.e(-2, -2, 51));
        if (i3 >= 29) {
            fobVar.setBreakStrategy(0);
        } else {
            fobVar.setBreakStrategy(0);
        }
        setSwatch(yibVar);
        setType(i2);
        k();
        fobVar.addTextChangedListener(new zx1(this, (byte) 3));
    }

    @Override
    public final p44 a() {
        return new gob(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public tu3 getEditText() {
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
    public i89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (gl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (gl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ck9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        fob fobVar = this.s0;
        return new i89(e, (positionY - (((M2 - fobVar.getExtendedPaddingTop()) - gl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - fobVar.getExtendedPaddingBottom()) * scaleX);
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

    public yib getSwatch() {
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

    public sx7 getTypeface() {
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
        fob fobVar = this.s0;
        fobVar.setEnabled(true);
        fobVar.setClickable(true);
        fobVar.requestFocus();
        fobVar.setSelection(fobVar.getText().length());
        gl.e3(new ibb(this, (byte) 16), 300L);
    }

    public void r() {
        fob fobVar = this.s0;
        fobVar.clearFocus();
        fobVar.setEnabled(false);
        fobVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        fob fobVar = this.s0;
        fobVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            fobVar.setFrameColor(i2);
            i2 = gl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (gl.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            fobVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (gl.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            fobVar.setFrameColor(i4);
        } else {
            fobVar.setFrameColor(0);
        }
        fobVar.setTextColor(i2);
        fobVar.setCursorColor(i2);
        fobVar.setHandlesColor(i2);
        fobVar.setHighlightColor(pqb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        fob fobVar = this.s0;
        fobVar.setTextSize(0, f);
        fobVar.setCursorSize(gl.M(f * 0.4f));
        if (fobVar.getText() != null) {
            Editable text = fobVar.getText();
            vv3[] vv3VarArr = (vv3[]) text.getSpans(0, text.length(), vv3.class);
            for (int i2 = 0; i2 < vv3VarArr.length; i2++) {
                vv3 vv3Var = vv3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                vv3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(vv3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    vv3Var.c = abs;
                    if (abs == 0) {
                        vv3Var.c = gl.M(20.0f);
                    }
                }
                vv3VarArr[i2].b = 0.85f;
            }
            for (gm gmVar : (gm[]) text.getSpans(0, text.length(), gm.class)) {
                gmVar.replaceFontMetrics(getFontMetricsInt());
            }
            fobVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(yib yibVar) {
        this.t0 = new yib(yibVar.b, yibVar.c, yibVar.a);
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
        Iterator it = sx7.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            sx7 sx7Var = (sx7) it.next();
            if (sx7Var.a.equals(str)) {
                setTypeface(sx7Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        fob fobVar = this.s0;
        if (fobVar.getText().length() <= 0) {
            fobVar.setHint(sc6.M0(2131743838, null));
            fobVar.setHintTextColor(1627389951);
            return;
        }
        fobVar.setHint((CharSequence) null);
    }

    public void setTypeface(sx7 sx7Var) {
        this.x0 = sx7Var;
        if (sx7Var != null) {
            this.s0.setTypeface(sx7Var.b());
        }
        m();
    }

    public hob(Context context, hob hobVar, PointF pointF) {
        this(context, pointF, hobVar.v0, hobVar.getText(), hobVar.getSwatch(), hobVar.u0);
        setRotation(hobVar.getRotation());
        setScale(hobVar.getScale());
        setTypeface(hobVar.getTypeface());
        setAlign(hobVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = sc6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
