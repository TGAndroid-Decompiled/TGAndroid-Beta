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
public class tge extends n74 {
    public p48 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final rge v0;
    public nob w0;
    public int x0;
    public int y0;
    public int z0;

    public tge(Context context, PointF pointF, int i, CharSequence charSequence, nob nobVar, int i2) {
        super(context, pointF);
        this.A0 = p48.e;
        this.y0 = i;
        rge rgeVar = new rge(this, context);
        this.v0 = rgeVar;
        yv7.i(rgeVar);
        rgeVar.setGravity(19);
        rgeVar.setBackgroundColor(0);
        rgeVar.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        rgeVar.setClickable(false);
        rgeVar.setEnabled(false);
        rgeVar.setCursorColor(-1);
        rgeVar.setTextSize(0, this.y0);
        rgeVar.setCursorSize(nm.M(this.y0 * 0.4f));
        rgeVar.setText(charSequence);
        t();
        rgeVar.setTextColor(nobVar.a);
        rgeVar.setTypeface(null, 1);
        rgeVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            rgeVar.setImeOptions(285212672);
        } else {
            rgeVar.setImeOptions(268435456);
        }
        rgeVar.setFocusableInTouchMode(true);
        rgeVar.setInputType(16384);
        rgeVar.setSingleLine(false);
        addView(rgeVar, nqh.e(-2, -2, 51));
        if (i3 >= 29) {
            rgeVar.setBreakStrategy(0);
        } else {
            rgeVar.setBreakStrategy(0);
        }
        setSwatch(nobVar);
        setType(i2);
        k();
        rgeVar.addTextChangedListener(new xy1(this));
    }

    @Override
    public final m74 a() {
        return new sge(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public ay3 getEditText() {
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
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (nm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = g59.u(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        rge rgeVar = this.v0;
        return new ie9(u, (positionY - (((M2 - rgeVar.getExtendedPaddingTop()) - nm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + u) - u, (M2 - rgeVar.getExtendedPaddingBottom()) * scaleX);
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

    public nob getSwatch() {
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

    public p48 getTypeface() {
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
        rge rgeVar = this.v0;
        rgeVar.setEnabled(true);
        rgeVar.setClickable(true);
        rgeVar.requestFocus();
        rgeVar.setSelection(rgeVar.getText().length());
        nm.i3(new ghb(this, (byte) 14), 300L);
    }

    public void r() {
        rge rgeVar = this.v0;
        rgeVar.clearFocus();
        rgeVar.setEnabled(false);
        rgeVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        rge rgeVar = this.v0;
        rgeVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            rgeVar.setFrameColor(i2);
            i2 = nm.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (nm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            rgeVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (nm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            rgeVar.setFrameColor(i4);
        } else {
            rgeVar.setFrameColor(0);
        }
        rgeVar.setTextColor(i2);
        rgeVar.setCursorColor(i2);
        rgeVar.setHandlesColor(i2);
        rgeVar.setHighlightColor(aje.q1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        rge rgeVar = this.v0;
        rgeVar.setTextSize(0, f);
        rgeVar.setCursorSize(nm.M(f * 0.4f));
        if (rgeVar.getText() != null) {
            Editable text = rgeVar.getText();
            kz3[] kz3VarArr = (kz3[]) text.getSpans(0, text.length(), kz3.class);
            for (int i2 = 0; i2 < kz3VarArr.length; i2++) {
                kz3 kz3Var = kz3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                kz3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(kz3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    kz3Var.c = abs;
                    if (abs == 0) {
                        kz3Var.c = nm.M(20.0f);
                    }
                }
                kz3VarArr[i2].b = 0.85f;
            }
            for (nn nnVar : (nn[]) text.getSpans(0, text.length(), nn.class)) {
                nnVar.replaceFontMetrics(getFontMetricsInt());
            }
            rgeVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(nob nobVar) {
        this.w0 = new nob(nobVar.b, nobVar.c, nobVar.a);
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
        Iterator it = p48.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            p48 p48Var = (p48) it.next();
            if (p48Var.a.equals(str)) {
                setTypeface(p48Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        rge rgeVar = this.v0;
        if (rgeVar.getText().length() <= 0) {
            rgeVar.setHint(ki6.M0(2131743642, null));
            rgeVar.setHintTextColor(1627389951);
            return;
        }
        rgeVar.setHint((CharSequence) null);
    }

    public void setTypeface(p48 p48Var) {
        this.A0 = p48Var;
        if (p48Var != null) {
            this.v0.setTypeface(p48Var.b());
        }
        m();
    }

    public tge(Context context, tge tgeVar, PointF pointF) {
        this(context, pointF, tgeVar.y0, tgeVar.getText(), tgeVar.getSwatch(), tgeVar.x0);
        setRotation(tgeVar.getRotation());
        setScale(tgeVar.getScale());
        setTypeface(tgeVar.getTypeface());
        setAlign(tgeVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ki6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
