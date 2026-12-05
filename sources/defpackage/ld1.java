package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ld1 extends dtb {
    public final ArrayList D0;
    public xeb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public jd1 J0;
    public id1 K0;
    public fkc L0;
    public fkc M0;
    public final p1 N0;
    public kd1 O0;
    public float P0;

    public ld1(Context context, PointF pointF, int i, rnb rnbVar) {
        super(context, pointF, i, "", rnbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new c7(this, (byte) 4));
    }

    public static void v(qw3 qw3Var, int i) {
        if (i == 3) {
            float textSize = qw3Var.getTextSize();
            qw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        qw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<xeb> getSegments() {
        return this.D0;
    }

    @Override
    public float getSelectionWidth() {
        float f = this.P0;
        if (f >= 0.0f) {
            return f;
        }
        return super.getSelectionWidth();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p1 p1Var = this.N0;
        removeCallbacks(p1Var);
        postOnAnimation(p1Var);
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.N0);
        super.onDetachedFromWindow();
    }

    @Override
    public final void q() {
        if (!this.G0) {
            this.G0 = true;
            getEditText().setSpokenWords(null);
            fkc fkcVar = this.L0;
            if (fkcVar != null) {
                fkcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            fkc fkcVar = this.L0;
            if (fkcVar != null) {
                fkcVar.a(Boolean.FALSE);
            }
            z();
        }
    }

    @Override
    public final void s() {
        super.s();
        if (getEditText() != null) {
            v(getEditText(), getType());
        }
    }

    @Override
    public void setBaseFontSize(int i) {
        super.setBaseFontSize(i);
        v(getEditText(), getType());
    }

    public void setLoading(boolean z) {
        if (this.F0 == z) {
            return;
        }
        this.F0 = z;
        t();
    }

    @Override
    public void setMaxWidth(int i) {
        this.I0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(fkc fkcVar) {
        this.L0 = fkcVar;
    }

    public void setOnSeek(fkc fkcVar) {
        this.M0 = fkcVar;
    }

    public void setPendingProvider(id1 id1Var) {
        this.K0 = id1Var;
    }

    public void setPositionProvider(jd1 jd1Var) {
        this.J0 = jd1Var;
    }

    public void setRangeProvider(kd1 kd1Var) {
        this.O0 = kd1Var;
    }

    public void setSegments(ArrayList<xeb> arrayList) {
        ArrayList<xeb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        xeb xebVar = this.E0;
        if (xebVar != null && !arrayList2.contains(xebVar) && !this.G0) {
            this.E0 = null;
        }
        z();
    }

    public void setSelectionWidth(float f) {
        if (this.P0 == f) {
            return;
        }
        this.P0 = f;
        m();
    }

    @Override
    public final void t() {
        qw3 editText = getEditText();
        if (editText == null) {
            return;
        }
        if (this.F0 && editText.getText().length() <= 0) {
            editText.setHint("…");
            editText.setHintTextColor(-1711276033);
            return;
        }
        editText.setHint((CharSequence) null);
    }

    public final void u(long j, long j2, String str, int[] iArr) {
        ?? obj = new Object();
        obj.a = j;
        obj.b = j2;
        obj.c = str;
        obj.d = iArr;
        obj.e = true;
        this.D0.add(obj);
    }

    public final xeb w(int i) {
        int indexOf;
        int i2;
        xeb xebVar = this.E0;
        ArrayList arrayList = this.D0;
        if (xebVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(xebVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            xeb xebVar2 = (xeb) arrayList.get(i2);
            kd1 kd1Var = this.O0;
            if (kd1Var != null) {
                long H = ((gd1) ((ghd) kd1Var).a).a.H();
                long G = ((gd1) ((ghd) this.O0).a).a.G();
                if (xebVar2.b > H) {
                    if (G > H && xebVar2.a >= G) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return xebVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        xeb xebVar;
        if (this.G0) {
            xebVar = w(i);
        } else {
            xebVar = null;
        }
        if (xebVar == null) {
            return null;
        }
        CharSequence charSequence = xebVar.c;
        if (charSequence == null) {
            return "";
        }
        return charSequence;
    }

    public final void y(int i, int i2, ArrayList arrayList) {
        Typeface typeface;
        String charSequence;
        float f;
        float f2;
        float f3;
        int i3;
        int[] iArr;
        ld1 ld1Var = this;
        int i4 = i;
        ArrayList arrayList2 = ld1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            qw3 qw3Var = new qw3(ld1Var.getContext());
            qw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            qw3Var.setBackgroundColor(0);
            qw3Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
            if (ld1Var.getTypeface() != null) {
                typeface = ld1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                qw3Var.setTypeface(typeface);
            }
            qw3Var.setTextSize(0, ld1Var.getTextSize());
            qw3Var.setBreakStrategy(0);
            if (ld1Var.getType() != 3) {
                qw3Var.setFrameColor(-16777216);
            }
            qw3Var.setHorizontallyScrolling(false);
            qw3Var.setMaxLines(3);
            int i6 = ld1Var.I0;
            if (i6 > 0) {
                qw3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (ld1Var.getWidth() / 2.0f) + ld1Var.getX();
            float height = (ld1Var.getHeight() / 2.0f) + ld1Var.getY();
            float scaleX = ld1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                xeb xebVar = (xeb) arrayList2.get(i7);
                CharSequence charSequence2 = xebVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (xebVar.b > xebVar.a) {
                        qw3Var.setText(charSequence);
                        int i8 = ld1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        qw3Var.measure(i3, i5);
                        int measuredWidth = qw3Var.getMeasuredWidth() + 1;
                        int measuredHeight = qw3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            cmc cmcVar = new cmc();
                            cmcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            cmcVar.V = xebVar.a;
                            cmcVar.W = xebVar.b;
                            int[] iArr2 = xebVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            cmcVar.X = iArr;
                            cmcVar.j = charSequence;
                            cmcVar.b = (byte) ld1Var.getType();
                            cmcVar.l = ld1Var.getSwatch().a;
                            cmcVar.m = ld1Var.getTextSize();
                            cmcVar.n = ld1Var.getTypeface();
                            cmcVar.p = ld1Var.getAlign();
                            cmcVar.q = measuredWidth;
                            cmcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            cmcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            cmcVar.g = f9 / f10;
                            cmcVar.c = (f - (f6 / f2)) / f7;
                            cmcVar.d = (f3 - (f9 / f2)) / f10;
                            cmcVar.e = (float) ((-ld1Var.getRotation()) * 0.017453292519943295d);
                            cmcVar.y = f / f7;
                            cmcVar.z = f3 / f10;
                            cmcVar.w = f5 / f7;
                            cmcVar.x = f8 / f10;
                            cmcVar.v = scaleX;
                            arrayList.add(cmcVar);
                            i7++;
                            ld1Var = this;
                            i4 = i;
                            f4 = f2;
                            width = f;
                            height = f3;
                            i5 = 0;
                        }
                    }
                } else {
                    f = width;
                }
                f2 = f4;
                f3 = height;
                i7++;
                ld1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        jd1 jd1Var;
        int[] iArr;
        xeb xebVar;
        boolean z;
        if (!this.G0 && (jd1Var = this.J0) != null && !this.s) {
            long j = jd1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    xebVar = (xeb) arrayList.get(i);
                    if (j >= xebVar.a && j < xebVar.b) {
                        break;
                    }
                    i++;
                } else {
                    xebVar = null;
                    break;
                }
            }
            id1 id1Var = this.K0;
            if (id1Var != null) {
                if (xebVar == null) {
                    afb afbVar = (afb) ((bh0) id1Var).b;
                    if (afbVar.o && !afbVar.h && !afbVar.e(afb.a(j))) {
                        afbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (xebVar == null || (str = xebVar.c) == null) ? "" : "";
            if (xebVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = xebVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            qw3 editText = getEditText();
            if (xebVar != null) {
                iArr = xebVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
