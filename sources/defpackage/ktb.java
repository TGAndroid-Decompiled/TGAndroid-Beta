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
public class ktb extends n64 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final itb s0;
    public znb t0;
    public int u0;
    public int v0;
    public int w0;
    public i28 x0;
    public int y0;
    public int z0;

    public ktb(Context context, PointF pointF, int i, CharSequence charSequence, znb znbVar, int i2) {
        super(context, pointF);
        this.x0 = i28.e;
        this.v0 = i;
        itb itbVar = new itb(this, context);
        this.s0 = itbVar;
        yt7.i(itbVar);
        itbVar.setGravity(19);
        itbVar.setBackgroundColor(0);
        itbVar.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        itbVar.setClickable(false);
        itbVar.setEnabled(false);
        itbVar.setCursorColor(-1);
        itbVar.setTextSize(0, this.v0);
        itbVar.setCursorSize(ul.M(this.v0 * 0.4f));
        itbVar.setText(charSequence);
        t();
        itbVar.setTextColor(znbVar.a);
        itbVar.setTypeface(null, 1);
        itbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            itbVar.setImeOptions(285212672);
        } else {
            itbVar.setImeOptions(268435456);
        }
        itbVar.setFocusableInTouchMode(true);
        itbVar.setInputType(16384);
        itbVar.setSingleLine(false);
        addView(itbVar, n0f.e(-2, -2, 51));
        if (i3 >= 29) {
            itbVar.setBreakStrategy(0);
        } else {
            itbVar.setBreakStrategy(0);
        }
        setSwatch(znbVar);
        setType(i2);
        k();
        itbVar.addTextChangedListener(new dz1(this));
    }

    @Override
    public final m64 a() {
        return new jtb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public uw3 getEditText() {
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
    public zc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (ul.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (ul.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = to9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        itb itbVar = this.s0;
        return new zc9(e, (positionY - (((M2 - itbVar.getExtendedPaddingTop()) - ul.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - itbVar.getExtendedPaddingBottom()) * scaleX);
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

    public znb getSwatch() {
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

    public i28 getTypeface() {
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
        itb itbVar = this.s0;
        itbVar.setEnabled(true);
        itbVar.setClickable(true);
        itbVar.requestFocus();
        itbVar.setSelection(itbVar.getText().length());
        ul.f3(new rcb(this, (byte) 25), 300L);
    }

    public void r() {
        itb itbVar = this.s0;
        itbVar.clearFocus();
        itbVar.setEnabled(false);
        itbVar.setClickable(false);
        m();
    }

    public void s() {
        int i;
        itb itbVar = this.s0;
        itbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i2 = this.t0.a;
        int i3 = this.u0;
        int i4 = -1;
        if (i3 == 0) {
            itbVar.setFrameColor(i2);
            i2 = ul.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i3 == 1) {
            if (ul.B(i2) >= 0.25f) {
                i = -1728053248;
            } else {
                i = -1711276033;
            }
            itbVar.setFrameColor(i);
        } else if (i3 == 2) {
            if (ul.B(i2) >= 0.25f) {
                i4 = -16777216;
            }
            itbVar.setFrameColor(i4);
        } else {
            itbVar.setFrameColor(0);
        }
        itbVar.setTextColor(i2);
        itbVar.setCursorColor(i2);
        itbVar.setHandlesColor(i2);
        itbVar.setHighlightColor(svb.r1(0.4f, i2));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        itb itbVar = this.s0;
        itbVar.setTextSize(0, f);
        itbVar.setCursorSize(ul.M(f * 0.4f));
        if (itbVar.getText() != null) {
            Editable text = itbVar.getText();
            vx3[] vx3VarArr = (vx3[]) text.getSpans(0, text.length(), vx3.class);
            for (int i2 = 0; i2 < vx3VarArr.length; i2++) {
                vx3 vx3Var = vx3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                vx3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(vx3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    vx3Var.c = abs;
                    if (abs == 0) {
                        vx3Var.c = ul.M(20.0f);
                    }
                }
                vx3VarArr[i2].b = 0.85f;
            }
            for (um umVar : (um[]) text.getSpans(0, text.length(), um.class)) {
                umVar.replaceFontMetrics(getFontMetricsInt());
            }
            itbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(znb znbVar) {
        this.t0 = new znb(znbVar.b, znbVar.c, znbVar.a);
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
        Iterator it = i28.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            i28 i28Var = (i28) it.next();
            if (i28Var.a.equals(str)) {
                setTypeface(i28Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        itb itbVar = this.s0;
        if (itbVar.getText().length() <= 0) {
            itbVar.setHint(fg6.M0(2131743788, null));
            itbVar.setHintTextColor(1627389951);
            return;
        }
        itbVar.setHint((CharSequence) null);
    }

    public void setTypeface(i28 i28Var) {
        this.x0 = i28Var;
        if (i28Var != null) {
            this.s0.setTypeface(i28Var.b());
        }
        m();
    }

    public ktb(Context context, ktb ktbVar, PointF pointF) {
        this(context, pointF, ktbVar.v0, ktbVar.getText(), ktbVar.getSwatch(), ktbVar.u0);
        setRotation(ktbVar.getRotation());
        setScale(ktbVar.getScale());
        setTypeface(ktbVar.getTypeface());
        setAlign(ktbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = fg6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
