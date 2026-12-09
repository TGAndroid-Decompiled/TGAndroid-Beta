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
public class gub extends r64 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final eub s0;
    public vob t0;
    public int u0;
    public int v0;
    public int w0;
    public o38 x0;
    public int y0;
    public int z0;

    public gub(Context context, PointF pointF, int i, CharSequence charSequence, vob vobVar, int i2) {
        super(context, pointF);
        this.x0 = o38.e;
        this.v0 = i;
        eub eubVar = new eub(this, context);
        this.s0 = eubVar;
        dv7.i(eubVar);
        eubVar.setGravity(19);
        eubVar.setBackgroundColor(0);
        eubVar.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        eubVar.setClickable(false);
        eubVar.setEnabled(false);
        eubVar.setCursorColor(-1);
        eubVar.setTextSize(0, this.v0);
        eubVar.setCursorSize(bm.M(this.v0 * 0.4f));
        eubVar.setText(charSequence);
        t();
        eubVar.setTextColor(vobVar.a);
        eubVar.setTypeface(null, 1);
        eubVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            eubVar.setImeOptions(285212672);
        } else {
            eubVar.setImeOptions(268435456);
        }
        eubVar.setFocusableInTouchMode(true);
        eubVar.setInputType(16384);
        eubVar.setSingleLine(false);
        addView(eubVar, k1f.e(-2, -2, 51));
        if (i3 >= 29) {
            eubVar.setBreakStrategy(0);
        } else {
            eubVar.setBreakStrategy(0);
        }
        setSwatch(vobVar);
        setType(i2);
        k();
        eubVar.addTextChangedListener(new hz1(this));
    }

    @Override
    public final q64 a() {
        return new fub(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public yw3 getEditText() {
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
    public ee9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (bm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (bm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = op9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        eub eubVar = this.s0;
        return new ee9(e, (positionY - (((M2 - eubVar.getExtendedPaddingTop()) - bm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - eubVar.getExtendedPaddingBottom()) * scaleX);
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

    public vob getSwatch() {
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

    public o38 getTypeface() {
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
        eub eubVar = this.s0;
        eubVar.setEnabled(true);
        eubVar.setClickable(true);
        eubVar.requestFocus();
        eubVar.setSelection(eubVar.getText().length());
        bm.g3(new psb(this, (byte) 1), 300L);
    }

    public void r() {
        eub eubVar = this.s0;
        eubVar.clearFocus();
        eubVar.setEnabled(false);
        eubVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        eub eubVar = this.s0;
        eubVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            eubVar.setFrameColor(i2);
            i2 = bm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (bm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            eubVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (bm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            eubVar.setFrameColor(i4);
        } else {
            eubVar.setFrameColor(0);
        }
        eubVar.setTextColor(i2);
        eubVar.setCursorColor(i2);
        eubVar.setHandlesColor(i2);
        eubVar.setHighlightColor(nwb.r1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        eub eubVar = this.s0;
        eubVar.setTextSize(0, f);
        eubVar.setCursorSize(bm.M(f * 0.4f));
        if (eubVar.getText() != null) {
            Editable text = eubVar.getText();
            ay3[] ay3VarArr = (ay3[]) text.getSpans(0, text.length(), ay3.class);
            for (int i2 = 0; i2 < ay3VarArr.length; i2++) {
                ay3 ay3Var = ay3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                ay3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(ay3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    ay3Var.c = abs;
                    if (abs == 0) {
                        ay3Var.c = bm.M(20.0f);
                    }
                }
                ay3VarArr[i2].b = 0.85f;
            }
            for (bn bnVar : (bn[]) text.getSpans(0, text.length(), bn.class)) {
                bnVar.replaceFontMetrics(getFontMetricsInt());
            }
            eubVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(vob vobVar) {
        this.t0 = new vob(vobVar.b, vobVar.c, vobVar.a);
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
        Iterator it = o38.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            o38 o38Var = (o38) it.next();
            if (o38Var.a.equals(str)) {
                setTypeface(o38Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        eub eubVar = this.s0;
        if (eubVar.getText().length() <= 0) {
            eubVar.setHint(kh6.M0(2131743779, null));
            eubVar.setHintTextColor(1627389951);
            return;
        }
        eubVar.setHint((CharSequence) null);
    }

    public void setTypeface(o38 o38Var) {
        this.x0 = o38Var;
        if (o38Var != null) {
            this.s0.setTypeface(o38Var.b());
        }
        m();
    }

    public gub(Context context, gub gubVar, PointF pointF) {
        this(context, pointF, gubVar.v0, gubVar.getText(), gubVar.getSwatch(), gubVar.u0);
        setRotation(gubVar.getRotation());
        setScale(gubVar.getScale());
        setTypeface(gubVar.getTypeface());
        setAlign(gubVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = kh6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
