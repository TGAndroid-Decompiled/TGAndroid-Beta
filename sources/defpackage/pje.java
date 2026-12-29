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
public class pje extends o74 {
    public i68 A0;
    public int B0;
    public int C0;
    public Runnable D0;
    public boolean E0;
    public String F0;
    public final nje v0;
    public vqb w0;
    public int x0;
    public int y0;
    public int z0;

    public pje(Context context, PointF pointF, int i, CharSequence charSequence, vqb vqbVar, int i2) {
        super(context, pointF);
        this.A0 = i68.e;
        this.y0 = i;
        nje njeVar = new nje(this, context);
        this.v0 = njeVar;
        ex7.i(njeVar);
        njeVar.setGravity(19);
        njeVar.setBackgroundColor(0);
        njeVar.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        njeVar.setClickable(false);
        njeVar.setEnabled(false);
        njeVar.setCursorColor(-1);
        njeVar.setTextSize(0, this.y0);
        njeVar.setCursorSize(nm.M(this.y0 * 0.4f));
        njeVar.setText(charSequence);
        t();
        njeVar.setTextColor(vqbVar.a);
        njeVar.setTypeface(null, 1);
        njeVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            njeVar.setImeOptions(285212672);
        } else {
            njeVar.setImeOptions(268435456);
        }
        njeVar.setFocusableInTouchMode(true);
        njeVar.setInputType(16384);
        njeVar.setSingleLine(false);
        addView(njeVar, euh.e(-2, -2, 51));
        if (i3 >= 29) {
            njeVar.setBreakStrategy(0);
        } else {
            njeVar.setBreakStrategy(0);
        }
        setSwatch(vqbVar);
        setType(i2);
        k();
        njeVar.addTextChangedListener(new yy1(this));
    }

    @Override
    public final n74 a() {
        return new oje(this, getContext());
    }

    public int getAlign() {
        return this.z0;
    }

    public int getBaseFontSize() {
        return this.y0;
    }

    public by3 getEditText() {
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
    public ag9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (nm.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (nm.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = y69.u(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        nje njeVar = this.v0;
        return new ag9(u, (positionY - (((M2 - njeVar.getExtendedPaddingTop()) - nm.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + u) - u, (M2 - njeVar.getExtendedPaddingBottom()) * scaleX);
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

    public vqb getSwatch() {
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

    public i68 getTypeface() {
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
        nje njeVar = this.v0;
        njeVar.setEnabled(true);
        njeVar.setClickable(true);
        njeVar.requestFocus();
        njeVar.setSelection(njeVar.getText().length());
        nm.i3(new vib(this, (byte) 16), 300L);
    }

    public void r() {
        nje njeVar = this.v0;
        njeVar.clearFocus();
        njeVar.setEnabled(false);
        njeVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        nje njeVar = this.v0;
        njeVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.w0.a;
        int i3 = this.x0;
        int i4 = -1;
        if (i3 == 0) {
            njeVar.setFrameColor(i2);
            i2 = nm.B(this.w0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (nm.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            njeVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (nm.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            njeVar.setFrameColor(i4);
        } else {
            njeVar.setFrameColor(0);
        }
        njeVar.setTextColor(i2);
        njeVar.setCursorColor(i2);
        njeVar.setHandlesColor(i2);
        njeVar.setHighlightColor(yle.q1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.z0 = i;
    }

    public void setBaseFontSize(int i) {
        this.y0 = i;
        float f = i;
        nje njeVar = this.v0;
        njeVar.setTextSize(0, f);
        njeVar.setCursorSize(nm.M(f * 0.4f));
        if (njeVar.getText() != null) {
            Editable text = njeVar.getText();
            lz3[] lz3VarArr = (lz3[]) text.getSpans(0, text.length(), lz3.class);
            for (int i2 = 0; i2 < lz3VarArr.length; i2++) {
                lz3 lz3Var = lz3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                lz3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(lz3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    lz3Var.c = abs;
                    if (abs == 0) {
                        lz3Var.c = nm.M(20.0f);
                    }
                }
                lz3VarArr[i2].b = 0.85f;
            }
            for (nn nnVar : (nn[]) text.getSpans(0, text.length(), nn.class)) {
                nnVar.replaceFontMetrics(getFontMetricsInt());
            }
            njeVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setSwatch(vqb vqbVar) {
        this.w0 = new vqb(vqbVar.b, vqbVar.c, vqbVar.a);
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
        Iterator it = i68.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            i68 i68Var = (i68) it.next();
            if (i68Var.a.equals(str)) {
                setTypeface(i68Var);
                str = null;
                break;
            }
        }
        this.F0 = str;
        m();
    }

    public void t() {
        nje njeVar = this.v0;
        if (njeVar.getText().length() <= 0) {
            njeVar.setHint(fj6.M0(2131743608, null));
            njeVar.setHintTextColor(1627389951);
            return;
        }
        njeVar.setHint((CharSequence) null);
    }

    public void setTypeface(i68 i68Var) {
        this.A0 = i68Var;
        if (i68Var != null) {
            this.v0.setTypeface(i68Var.b());
        }
        m();
    }

    public pje(Context context, pje pjeVar, PointF pointF) {
        this(context, pointF, pjeVar.y0, pjeVar.getText(), pjeVar.getSwatch(), pjeVar.x0);
        setRotation(pjeVar.getRotation());
        setScale(pjeVar.getScale());
        setTypeface(pjeVar.getTypeface());
        setAlign(pjeVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.v0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = fj6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.v0.setTextAlignment(i);
    }
}
