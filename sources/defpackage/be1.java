package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class be1 extends pje {
    public final ArrayList G0;
    public qhb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public zd1 M0;
    public yd1 N0;
    public ubf O0;
    public ubf P0;
    public final o1 Q0;
    public ae1 R0;
    public float S0;

    public be1(Context context, PointF pointF, int i, vqb vqbVar) {
        super(context, pointF, i, "", vqbVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(by3 by3Var, int i) {
        if (i == 3) {
            float textSize = by3Var.getTextSize();
            by3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        by3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<qhb> getSegments() {
        return this.G0;
    }

    @Override
    public float getSelectionWidth() {
        float f = this.S0;
        if (f >= 0.0f) {
            return f;
        }
        return super.getSelectionWidth();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o1 o1Var = this.Q0;
        removeCallbacks(o1Var);
        postOnAnimation(o1Var);
    }

    @Override
    public final void onDetachedFromWindow() {
        removeCallbacks(this.Q0);
        super.onDetachedFromWindow();
    }

    @Override
    public final void q() {
        if (!this.J0) {
            this.J0 = true;
            getEditText().setSpokenWords(null);
            ubf ubfVar = this.O0;
            if (ubfVar != null) {
                ubfVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            ubf ubfVar = this.O0;
            if (ubfVar != null) {
                ubfVar.a(Boolean.FALSE);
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
        if (this.I0 == z) {
            return;
        }
        this.I0 = z;
        t();
    }

    @Override
    public void setMaxWidth(int i) {
        this.L0 = i;
        super.setMaxWidth(i);
    }

    public void setOnEditing(ubf ubfVar) {
        this.O0 = ubfVar;
    }

    public void setOnSeek(ubf ubfVar) {
        this.P0 = ubfVar;
    }

    public void setPendingProvider(yd1 yd1Var) {
        this.N0 = yd1Var;
    }

    public void setPositionProvider(zd1 zd1Var) {
        this.M0 = zd1Var;
    }

    public void setRangeProvider(ae1 ae1Var) {
        this.R0 = ae1Var;
    }

    public void setSegments(ArrayList<qhb> arrayList) {
        ArrayList<qhb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        qhb qhbVar = this.H0;
        if (qhbVar != null && !arrayList2.contains(qhbVar) && !this.J0) {
            this.H0 = null;
        }
        z();
    }

    public void setSelectionWidth(float f) {
        if (this.S0 == f) {
            return;
        }
        this.S0 = f;
        m();
    }

    @Override
    public final void t() {
        by3 editText = getEditText();
        if (editText == null) {
            return;
        }
        if (this.I0 && editText.getText().length() <= 0) {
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
        this.G0.add(obj);
    }

    public final qhb w(int i) {
        int indexOf;
        int i2;
        qhb qhbVar = this.H0;
        ArrayList arrayList = this.G0;
        if (qhbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(qhbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            qhb qhbVar2 = (qhb) arrayList.get(i2);
            ae1 ae1Var = this.R0;
            if (ae1Var != null) {
                long F0 = ((wd1) ((j75) ae1Var).b).a.F0();
                long o0 = ((wd1) ((j75) this.R0).b).a.o0();
                if (qhbVar2.b > F0) {
                    if (o0 > F0 && qhbVar2.a >= o0) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return qhbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        qhb qhbVar;
        if (this.J0) {
            qhbVar = w(i);
        } else {
            qhbVar = null;
        }
        if (qhbVar == null) {
            return null;
        }
        CharSequence charSequence = qhbVar.c;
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
        be1 be1Var = this;
        int i4 = i;
        ArrayList arrayList2 = be1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            by3 by3Var = new by3(be1Var.getContext());
            by3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            by3Var.setBackgroundColor(0);
            by3Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
            if (be1Var.getTypeface() != null) {
                typeface = be1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                by3Var.setTypeface(typeface);
            }
            by3Var.setTextSize(0, be1Var.getTextSize());
            by3Var.setBreakStrategy(0);
            if (be1Var.getType() != 3) {
                by3Var.setFrameColor(-16777216);
            }
            by3Var.setHorizontallyScrolling(false);
            by3Var.setMaxLines(3);
            int i6 = be1Var.L0;
            if (i6 > 0) {
                by3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (be1Var.getWidth() / 2.0f) + be1Var.getX();
            float height = (be1Var.getHeight() / 2.0f) + be1Var.getY();
            float scaleX = be1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                qhb qhbVar = (qhb) arrayList2.get(i7);
                CharSequence charSequence2 = qhbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (qhbVar.b > qhbVar.a) {
                        by3Var.setText(charSequence);
                        int i8 = be1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        by3Var.measure(i3, i5);
                        int measuredWidth = by3Var.getMeasuredWidth() + 1;
                        int measuredHeight = by3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            wdf wdfVar = new wdf();
                            wdfVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            wdfVar.V = qhbVar.a;
                            wdfVar.W = qhbVar.b;
                            int[] iArr2 = qhbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            wdfVar.X = iArr;
                            wdfVar.j = charSequence;
                            wdfVar.b = (byte) be1Var.getType();
                            wdfVar.l = be1Var.getSwatch().a;
                            wdfVar.m = be1Var.getTextSize();
                            wdfVar.n = be1Var.getTypeface();
                            wdfVar.p = be1Var.getAlign();
                            wdfVar.q = measuredWidth;
                            wdfVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            wdfVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            wdfVar.g = f9 / f10;
                            wdfVar.c = (f - (f6 / f2)) / f7;
                            wdfVar.d = (f3 - (f9 / f2)) / f10;
                            wdfVar.e = (float) ((-be1Var.getRotation()) * 0.017453292519943295d);
                            wdfVar.y = f / f7;
                            wdfVar.z = f3 / f10;
                            wdfVar.w = f5 / f7;
                            wdfVar.x = f8 / f10;
                            wdfVar.v = scaleX;
                            arrayList.add(wdfVar);
                            i7++;
                            be1Var = this;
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
                be1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        zd1 zd1Var;
        int[] iArr;
        qhb qhbVar;
        boolean z;
        if (!this.J0 && (zd1Var = this.M0) != null && !this.s) {
            long j = zd1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
                iArr = null;
                if (i < arrayList.size()) {
                    qhbVar = (qhb) arrayList.get(i);
                    if (j >= qhbVar.a && j < qhbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    qhbVar = null;
                    break;
                }
            }
            yd1 yd1Var = this.N0;
            if (yd1Var != null) {
                if (qhbVar == null && ((uhb) ((md1) yd1Var).b).o(j)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (qhbVar == null || (str = qhbVar.c) == null) ? "" : "";
            if (qhbVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = qhbVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            by3 editText = getEditText();
            if (qhbVar != null) {
                iArr = qhbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
