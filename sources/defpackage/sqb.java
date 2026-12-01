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
public class sqb extends o54 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final qqb s0;
    public hlb t0;
    public int u0;
    public int v0;
    public int w0;
    public a08 x0;
    public int y0;
    public int z0;

    public sqb(Context context, PointF pointF, int i, CharSequence charSequence, hlb hlbVar, int i2) {
        super(context, pointF);
        this.x0 = a08.e;
        this.v0 = i;
        qqb qqbVar = new qqb(this, context);
        this.s0 = qqbVar;
        kr7.i(qqbVar);
        qqbVar.setGravity(19);
        qqbVar.setBackgroundColor(0);
        qqbVar.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        qqbVar.setClickable(false);
        qqbVar.setEnabled(false);
        qqbVar.setCursorColor(-1);
        qqbVar.setTextSize(0, this.v0);
        qqbVar.setCursorSize(gl.M(this.v0 * 0.4f));
        qqbVar.setText(charSequence);
        t();
        qqbVar.setTextColor(hlbVar.a);
        qqbVar.setTypeface(null, 1);
        qqbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            qqbVar.setImeOptions(285212672);
        } else {
            qqbVar.setImeOptions(268435456);
        }
        qqbVar.setFocusableInTouchMode(true);
        qqbVar.setInputType(16384);
        qqbVar.setSingleLine(false);
        addView(qqbVar, rxe.e(-2, -2, 51));
        if (i3 >= 29) {
            qqbVar.setBreakStrategy(0);
        } else {
            qqbVar.setBreakStrategy(0);
        }
        setSwatch(hlbVar);
        setType(i2);
        k();
        qqbVar.addTextChangedListener(new ly1(this, (byte) 3));
    }

    @Override
    public final n54 a() {
        return new rqb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public uv3 getEditText() {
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
    public na9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (gl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (gl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = jm9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        qqb qqbVar = this.s0;
        return new na9(e, (positionY - (((M2 - qqbVar.getExtendedPaddingTop()) - gl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - qqbVar.getExtendedPaddingBottom()) * scaleX);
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

    public hlb getSwatch() {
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

    public a08 getTypeface() {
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
        qqb qqbVar = this.s0;
        qqbVar.setEnabled(true);
        qqbVar.setClickable(true);
        qqbVar.requestFocus();
        qqbVar.setSelection(qqbVar.getText().length());
        gl.e3(new lbb(this, (byte) 21), 300L);
    }

    public void r() {
        qqb qqbVar = this.s0;
        qqbVar.clearFocus();
        qqbVar.setEnabled(false);
        qqbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        qqb qqbVar = this.s0;
        qqbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            qqbVar.setFrameColor(i2);
            i2 = gl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (gl.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            qqbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (gl.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            qqbVar.setFrameColor(i4);
        } else {
            qqbVar.setFrameColor(0);
        }
        qqbVar.setTextColor(i2);
        qqbVar.setCursorColor(i2);
        qqbVar.setHandlesColor(i2);
        qqbVar.setHighlightColor(zsb.p1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        qqb qqbVar = this.s0;
        qqbVar.setTextSize(0, f);
        qqbVar.setCursorSize(gl.M(f * 0.4f));
        if (qqbVar.getText() != null) {
            Editable text = qqbVar.getText();
            vw3[] vw3VarArr = (vw3[]) text.getSpans(0, text.length(), vw3.class);
            for (int i2 = 0; i2 < vw3VarArr.length; i2++) {
                vw3 vw3Var = vw3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                vw3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(vw3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    vw3Var.c = abs;
                    if (abs == 0) {
                        vw3Var.c = gl.M(20.0f);
                    }
                }
                vw3VarArr[i2].b = 0.85f;
            }
            for (gm gmVar : (gm[]) text.getSpans(0, text.length(), gm.class)) {
                gmVar.replaceFontMetrics(getFontMetricsInt());
            }
            qqbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(hlb hlbVar) {
        this.t0 = new hlb(hlbVar.b, hlbVar.c, hlbVar.a);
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
        Iterator it = a08.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a08 a08Var = (a08) it.next();
            if (a08Var.a.equals(str)) {
                setTypeface(a08Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        qqb qqbVar = this.s0;
        if (qqbVar.getText().length() <= 0) {
            qqbVar.setHint(ue6.M0(2131743838, null));
            qqbVar.setHintTextColor(1627389951);
            return;
        }
        qqbVar.setHint((CharSequence) null);
    }

    public void setTypeface(a08 a08Var) {
        this.x0 = a08Var;
        if (a08Var != null) {
            this.s0.setTypeface(a08Var.b());
        }
        m();
    }

    public sqb(Context context, sqb sqbVar, PointF pointF) {
        this(context, pointF, sqbVar.v0, sqbVar.getText(), sqbVar.getSwatch(), sqbVar.u0);
        setRotation(sqbVar.getRotation());
        setScale(sqbVar.getScale());
        setTypeface(sqbVar.getTypeface());
        setAlign(sqbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = ue6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
