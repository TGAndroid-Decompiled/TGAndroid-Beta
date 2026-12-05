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
public class dtb extends j64 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final btb s0;
    public rnb t0;
    public int u0;
    public int v0;
    public int w0;
    public b28 x0;
    public int y0;
    public int z0;

    public dtb(Context context, PointF pointF, int i, CharSequence charSequence, rnb rnbVar, int i2) {
        super(context, pointF);
        this.x0 = b28.e;
        this.v0 = i;
        btb btbVar = new btb(this, context);
        this.s0 = btbVar;
        rt7.i(btbVar);
        btbVar.setGravity(19);
        btbVar.setBackgroundColor(0);
        btbVar.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        btbVar.setClickable(false);
        btbVar.setEnabled(false);
        btbVar.setCursorColor(-1);
        btbVar.setTextSize(0, this.v0);
        btbVar.setCursorSize(pl.M(this.v0 * 0.4f));
        btbVar.setText(charSequence);
        t();
        btbVar.setTextColor(rnbVar.a);
        btbVar.setTypeface(null, 1);
        btbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            btbVar.setImeOptions(285212672);
        } else {
            btbVar.setImeOptions(268435456);
        }
        btbVar.setFocusableInTouchMode(true);
        btbVar.setInputType(16384);
        btbVar.setSingleLine(false);
        addView(btbVar, j0f.e(-2, -2, 51));
        if (i3 >= 29) {
            btbVar.setBreakStrategy(0);
        } else {
            btbVar.setBreakStrategy(0);
        }
        setSwatch(rnbVar);
        setType(i2);
        k();
        btbVar.addTextChangedListener(new yy1(this, (byte) 3));
    }

    @Override
    public final i64 a() {
        return new ctb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public qw3 getEditText() {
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
    public rc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (pl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = io9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        btb btbVar = this.s0;
        return new rc9(e, (positionY - (((M2 - btbVar.getExtendedPaddingTop()) - pl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - btbVar.getExtendedPaddingBottom()) * scaleX);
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

    public rnb getSwatch() {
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

    public b28 getTypeface() {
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
        btb btbVar = this.s0;
        btbVar.setEnabled(true);
        btbVar.setClickable(true);
        btbVar.requestFocus();
        btbVar.setSelection(btbVar.getText().length());
        pl.f3(new icb(this, (byte) 25), 300L);
    }

    public void r() {
        btb btbVar = this.s0;
        btbVar.clearFocus();
        btbVar.setEnabled(false);
        btbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        btb btbVar = this.s0;
        btbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            btbVar.setFrameColor(i2);
            i2 = pl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (pl.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            btbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (pl.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            btbVar.setFrameColor(i4);
        } else {
            btbVar.setFrameColor(0);
        }
        btbVar.setTextColor(i2);
        btbVar.setCursorColor(i2);
        btbVar.setHandlesColor(i2);
        btbVar.setHighlightColor(lvb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        btb btbVar = this.s0;
        btbVar.setTextSize(0, f);
        btbVar.setCursorSize(pl.M(f * 0.4f));
        if (btbVar.getText() != null) {
            Editable text = btbVar.getText();
            rx3[] rx3VarArr = (rx3[]) text.getSpans(0, text.length(), rx3.class);
            for (int i2 = 0; i2 < rx3VarArr.length; i2++) {
                rx3 rx3Var = rx3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                rx3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(rx3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    rx3Var.c = abs;
                    if (abs == 0) {
                        rx3Var.c = pl.M(20.0f);
                    }
                }
                rx3VarArr[i2].b = 0.85f;
            }
            for (pm pmVar : (pm[]) text.getSpans(0, text.length(), pm.class)) {
                pmVar.replaceFontMetrics(getFontMetricsInt());
            }
            btbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(rnb rnbVar) {
        this.t0 = new rnb(rnbVar.b, rnbVar.c, rnbVar.a);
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
        Iterator it = b28.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b28 b28Var = (b28) it.next();
            if (b28Var.a.equals(str)) {
                setTypeface(b28Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        btb btbVar = this.s0;
        if (btbVar.getText().length() <= 0) {
            btbVar.setHint(ag6.M0(2131743787, null));
            btbVar.setHintTextColor(1627389951);
            return;
        }
        btbVar.setHint((CharSequence) null);
    }

    public void setTypeface(b28 b28Var) {
        this.x0 = b28Var;
        if (b28Var != null) {
            this.s0.setTypeface(b28Var.b());
        }
        m();
    }

    public dtb(Context context, dtb dtbVar, PointF pointF) {
        this(context, pointF, dtbVar.v0, dtbVar.getText(), dtbVar.getSwatch(), dtbVar.u0);
        setRotation(dtbVar.getRotation());
        setScale(dtbVar.getScale());
        setTypeface(dtbVar.getTypeface());
        setAlign(dtbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ag6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
