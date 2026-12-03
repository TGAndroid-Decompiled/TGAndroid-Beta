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
public class qrb extends k64 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final orb s0;
    public emb t0;
    public int u0;
    public int v0;
    public int w0;
    public u08 x0;
    public int y0;
    public int z0;

    public qrb(Context context, PointF pointF, int i, CharSequence charSequence, emb embVar, int i2) {
        super(context, pointF);
        this.x0 = u08.e;
        this.v0 = i;
        orb orbVar = new orb(this, context);
        this.s0 = orbVar;
        es7.i(orbVar);
        orbVar.setGravity(19);
        orbVar.setBackgroundColor(0);
        orbVar.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        orbVar.setClickable(false);
        orbVar.setEnabled(false);
        orbVar.setCursorColor(-1);
        orbVar.setTextSize(0, this.v0);
        orbVar.setCursorSize(pl.M(this.v0 * 0.4f));
        orbVar.setText(charSequence);
        t();
        orbVar.setTextColor(embVar.a);
        orbVar.setTypeface(null, 1);
        orbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            orbVar.setImeOptions(285212672);
        } else {
            orbVar.setImeOptions(268435456);
        }
        orbVar.setFocusableInTouchMode(true);
        orbVar.setInputType(16384);
        orbVar.setSingleLine(false);
        addView(orbVar, sye.e(-2, -2, 51));
        if (i3 >= 29) {
            orbVar.setBreakStrategy(0);
        } else {
            orbVar.setBreakStrategy(0);
        }
        setSwatch(embVar);
        setType(i2);
        k();
        orbVar.addTextChangedListener(new zy1(this, (byte) 3));
    }

    @Override
    public final j64 a() {
        return new prb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public pw3 getEditText() {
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
    public jb9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (pl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = ep9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        orb orbVar = this.s0;
        return new jb9(e, (positionY - (((M2 - orbVar.getExtendedPaddingTop()) - pl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - orbVar.getExtendedPaddingBottom()) * scaleX);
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

    public emb getSwatch() {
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

    public u08 getTypeface() {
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
        orb orbVar = this.s0;
        orbVar.setEnabled(true);
        orbVar.setClickable(true);
        orbVar.requestFocus();
        orbVar.setSelection(orbVar.getText().length());
        pl.f3(new jcb(this, (byte) 20), 300L);
    }

    public void r() {
        orb orbVar = this.s0;
        orbVar.clearFocus();
        orbVar.setEnabled(false);
        orbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        orb orbVar = this.s0;
        orbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            orbVar.setFrameColor(i2);
            i2 = pl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (pl.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            orbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (pl.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            orbVar.setFrameColor(i4);
        } else {
            orbVar.setFrameColor(0);
        }
        orbVar.setTextColor(i2);
        orbVar.setCursorColor(i2);
        orbVar.setHandlesColor(i2);
        orbVar.setHighlightColor(wtb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        orb orbVar = this.s0;
        orbVar.setTextSize(0, f);
        orbVar.setCursorSize(pl.M(f * 0.4f));
        if (orbVar.getText() != null) {
            Editable text = orbVar.getText();
            qx3[] qx3VarArr = (qx3[]) text.getSpans(0, text.length(), qx3.class);
            for (int i2 = 0; i2 < qx3VarArr.length; i2++) {
                qx3 qx3Var = qx3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                qx3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(qx3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    qx3Var.c = abs;
                    if (abs == 0) {
                        qx3Var.c = pl.M(20.0f);
                    }
                }
                qx3VarArr[i2].b = 0.85f;
            }
            for (pm pmVar : (pm[]) text.getSpans(0, text.length(), pm.class)) {
                pmVar.replaceFontMetrics(getFontMetricsInt());
            }
            orbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(emb embVar) {
        this.t0 = new emb(embVar.b, embVar.c, embVar.a);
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
        Iterator it = u08.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            u08 u08Var = (u08) it.next();
            if (u08Var.a.equals(str)) {
                setTypeface(u08Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        orb orbVar = this.s0;
        if (orbVar.getText().length() <= 0) {
            orbVar.setHint(qf6.M0(2131743829, null));
            orbVar.setHintTextColor(1627389951);
            return;
        }
        orbVar.setHint((CharSequence) null);
    }

    public void setTypeface(u08 u08Var) {
        this.x0 = u08Var;
        if (u08Var != null) {
            this.s0.setTypeface(u08Var.b());
        }
        m();
    }

    public qrb(Context context, qrb qrbVar, PointF pointF) {
        this(context, pointF, qrbVar.v0, qrbVar.getText(), qrbVar.getSwatch(), qrbVar.u0);
        setRotation(qrbVar.getRotation());
        setScale(qrbVar.getScale());
        setTypeface(qrbVar.getTypeface());
        setAlign(qrbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = qf6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
