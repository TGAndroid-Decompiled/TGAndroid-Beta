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
public class vqb extends p54 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final tqb s0;
    public klb t0;
    public int u0;
    public int v0;
    public int w0;
    public d08 x0;
    public int y0;
    public int z0;

    public vqb(Context context, PointF pointF, int i, CharSequence charSequence, klb klbVar, int i2) {
        super(context, pointF);
        this.x0 = d08.e;
        this.v0 = i;
        tqb tqbVar = new tqb(this, context);
        this.s0 = tqbVar;
        nr7.i(tqbVar);
        tqbVar.setGravity(19);
        tqbVar.setBackgroundColor(0);
        tqbVar.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        tqbVar.setClickable(false);
        tqbVar.setEnabled(false);
        tqbVar.setCursorColor(-1);
        tqbVar.setTextSize(0, this.v0);
        tqbVar.setCursorSize(gl.M(this.v0 * 0.4f));
        tqbVar.setText(charSequence);
        t();
        tqbVar.setTextColor(klbVar.a);
        tqbVar.setTypeface(null, 1);
        tqbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            tqbVar.setImeOptions(285212672);
        } else {
            tqbVar.setImeOptions(268435456);
        }
        tqbVar.setFocusableInTouchMode(true);
        tqbVar.setInputType(16384);
        tqbVar.setSingleLine(false);
        addView(tqbVar, uxe.e(-2, -2, 51));
        if (i3 >= 29) {
            tqbVar.setBreakStrategy(0);
        } else {
            tqbVar.setBreakStrategy(0);
        }
        setSwatch(klbVar);
        setType(i2);
        k();
        tqbVar.addTextChangedListener(new ly1(this, (byte) 3));
    }

    @Override
    public final o54 a() {
        return new uqb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public vv3 getEditText() {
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
    public qa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (gl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (gl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = mm9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        tqb tqbVar = this.s0;
        return new qa9(e, (positionY - (((M2 - tqbVar.getExtendedPaddingTop()) - gl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - tqbVar.getExtendedPaddingBottom()) * scaleX);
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

    public klb getSwatch() {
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

    public d08 getTypeface() {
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
        tqb tqbVar = this.s0;
        tqbVar.setEnabled(true);
        tqbVar.setClickable(true);
        tqbVar.requestFocus();
        tqbVar.setSelection(tqbVar.getText().length());
        gl.e3(new ubb(this, (byte) 19), 300L);
    }

    public void r() {
        tqb tqbVar = this.s0;
        tqbVar.clearFocus();
        tqbVar.setEnabled(false);
        tqbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        tqb tqbVar = this.s0;
        tqbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            tqbVar.setFrameColor(i2);
            i2 = gl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (gl.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            tqbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (gl.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            tqbVar.setFrameColor(i4);
        } else {
            tqbVar.setFrameColor(0);
        }
        tqbVar.setTextColor(i2);
        tqbVar.setCursorColor(i2);
        tqbVar.setHandlesColor(i2);
        tqbVar.setHighlightColor(ctb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        tqb tqbVar = this.s0;
        tqbVar.setTextSize(0, f);
        tqbVar.setCursorSize(gl.M(f * 0.4f));
        if (tqbVar.getText() != null) {
            Editable text = tqbVar.getText();
            ww3[] ww3VarArr = (ww3[]) text.getSpans(0, text.length(), ww3.class);
            for (int i2 = 0; i2 < ww3VarArr.length; i2++) {
                ww3 ww3Var = ww3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                ww3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(ww3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    ww3Var.c = abs;
                    if (abs == 0) {
                        ww3Var.c = gl.M(20.0f);
                    }
                }
                ww3VarArr[i2].b = 0.85f;
            }
            for (gm gmVar : (gm[]) text.getSpans(0, text.length(), gm.class)) {
                gmVar.replaceFontMetrics(getFontMetricsInt());
            }
            tqbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(klb klbVar) {
        this.t0 = new klb(klbVar.b, klbVar.c, klbVar.a);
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
        Iterator it = d08.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            d08 d08Var = (d08) it.next();
            if (d08Var.a.equals(str)) {
                setTypeface(d08Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        tqb tqbVar = this.s0;
        if (tqbVar.getText().length() <= 0) {
            tqbVar.setHint(ve6.M0(2131743838, null));
            tqbVar.setHintTextColor(1627389951);
            return;
        }
        tqbVar.setHint((CharSequence) null);
    }

    public void setTypeface(d08 d08Var) {
        this.x0 = d08Var;
        if (d08Var != null) {
            this.s0.setTypeface(d08Var.b());
        }
        m();
    }

    public vqb(Context context, vqb vqbVar, PointF pointF) {
        this(context, pointF, vqbVar.v0, vqbVar.getText(), vqbVar.getSwatch(), vqbVar.u0);
        setRotation(vqbVar.getRotation());
        setScale(vqbVar.getScale());
        setTypeface(vqbVar.getTypeface());
        setAlign(vqbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ve6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
