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
public class tob extends m54 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final rob s0;
    public ijb t0;
    public int u0;
    public int v0;
    public int w0;
    public dy7 x0;
    public int y0;
    public int z0;

    public tob(Context context, PointF pointF, int i, CharSequence charSequence, ijb ijbVar, int i2) {
        super(context, pointF);
        this.x0 = dy7.e;
        this.v0 = i;
        rob robVar = new rob(this, context);
        this.s0 = robVar;
        op7.i(robVar);
        robVar.setGravity(19);
        robVar.setBackgroundColor(0);
        robVar.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        robVar.setClickable(false);
        robVar.setEnabled(false);
        robVar.setCursorColor(-1);
        robVar.setTextSize(0, this.v0);
        robVar.setCursorSize(hm.L(this.v0 * 0.4f));
        robVar.setText(charSequence);
        t();
        robVar.setTextColor(ijbVar.a);
        robVar.setTypeface(null, 1);
        robVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            robVar.setImeOptions(285212672);
        } else {
            robVar.setImeOptions(268435456);
        }
        robVar.setFocusableInTouchMode(true);
        robVar.setInputType(16384);
        robVar.setSingleLine(false);
        addView(robVar, dve.e(-2, -2, 51));
        if (i3 >= 29) {
            robVar.setBreakStrategy(0);
        } else {
            robVar.setBreakStrategy(0);
        }
        setSwatch(ijbVar);
        setType(i2);
        k();
        robVar.addTextChangedListener(new wy1(this, (byte) 3));
    }

    @Override
    public final l54 a() {
        return new sob(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public rv3 getEditText() {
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
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float L = (hm.L(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float L2 = (hm.L(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = mk9.e(L, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        rob robVar = this.s0;
        return new p89(e, (positionY - (((L2 - robVar.getExtendedPaddingTop()) - hm.N(4.0f)) / 2.0f)) * scaleX, ((L * scaleX) + e) - e, (L2 - robVar.getExtendedPaddingBottom()) * scaleX);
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

    public ijb getSwatch() {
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

    public dy7 getTypeface() {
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
        rob robVar = this.s0;
        robVar.setEnabled(true);
        robVar.setClickable(true);
        robVar.requestFocus();
        robVar.setSelection(robVar.getText().length());
        hm.d3(new bab(this, (byte) 18), 300L);
    }

    public void r() {
        rob robVar = this.s0;
        robVar.clearFocus();
        robVar.setEnabled(false);
        robVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        rob robVar = this.s0;
        robVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            robVar.setFrameColor(i2);
            i2 = hm.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (hm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            robVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (hm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            robVar.setFrameColor(i4);
        } else {
            robVar.setFrameColor(0);
        }
        robVar.setTextColor(i2);
        robVar.setCursorColor(i2);
        robVar.setHandlesColor(i2);
        robVar.setHighlightColor(brb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        rob robVar = this.s0;
        robVar.setTextSize(0, f);
        robVar.setCursorSize(hm.L(f * 0.4f));
        if (robVar.getText() != null) {
            Editable text = robVar.getText();
            rw3[] rw3VarArr = (rw3[]) text.getSpans(0, text.length(), rw3.class);
            for (int i2 = 0; i2 < rw3VarArr.length; i2++) {
                rw3 rw3Var = rw3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                rw3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(rw3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    rw3Var.c = abs;
                    if (abs == 0) {
                        rw3Var.c = hm.L(20.0f);
                    }
                }
                rw3VarArr[i2].b = 0.85f;
            }
            for (hn hnVar : (hn[]) text.getSpans(0, text.length(), hn.class)) {
                hnVar.replaceFontMetrics(getFontMetricsInt());
            }
            robVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(ijb ijbVar) {
        this.t0 = new ijb(ijbVar.b, ijbVar.c, ijbVar.a);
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
        Iterator it = dy7.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            dy7 dy7Var = (dy7) it.next();
            if (dy7Var.a.equals(str)) {
                setTypeface(dy7Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        rob robVar = this.s0;
        if (robVar.getText().length() <= 0) {
            robVar.setHint(nd6.M0(2131743814, null));
            robVar.setHintTextColor(1627389951);
            return;
        }
        robVar.setHint((CharSequence) null);
    }

    public void setTypeface(dy7 dy7Var) {
        this.x0 = dy7Var;
        if (dy7Var != null) {
            this.s0.setTypeface(dy7Var.b());
        }
        m();
    }

    public tob(Context context, tob tobVar, PointF pointF) {
        this(context, pointF, tobVar.v0, tobVar.getText(), tobVar.getSwatch(), tobVar.u0);
        setRotation(tobVar.getRotation());
        setScale(tobVar.getScale());
        setTypeface(tobVar.getTypeface());
        setAlign(tobVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = nd6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
