package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jf1 extends hpd {
    public final ArrayList G0;
    public grb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public hf1 M0;
    public gf1 N0;
    public qhe O0;
    public qhe P0;
    public final o1 Q0;
    public if1 R0;
    public float S0;

    public jf1(Context context, PointF pointF, int i, l0c l0cVar) {
        super(context, pointF, i, "", l0cVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 5));
    }

    public static void v(c14 c14Var, int i) {
        if (i == 3) {
            float textSize = c14Var.getTextSize();
            c14Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        c14Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<grb> getSegments() {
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
            qhe qheVar = this.O0;
            if (qheVar != null) {
                qheVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            qhe qheVar = this.O0;
            if (qheVar != null) {
                qheVar.a(Boolean.FALSE);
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

    public void setOnEditing(qhe qheVar) {
        this.O0 = qheVar;
    }

    public void setOnSeek(qhe qheVar) {
        this.P0 = qheVar;
    }

    public void setPendingProvider(gf1 gf1Var) {
        this.N0 = gf1Var;
    }

    public void setPositionProvider(hf1 hf1Var) {
        this.M0 = hf1Var;
    }

    public void setRangeProvider(if1 if1Var) {
        this.R0 = if1Var;
    }

    public void setSegments(ArrayList<grb> arrayList) {
        ArrayList<grb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        grb grbVar = this.H0;
        if (grbVar != null && !arrayList2.contains(grbVar) && !this.J0) {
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
        c14 editText = getEditText();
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

    public final grb w(int i) {
        int indexOf;
        int i2;
        grb grbVar = this.H0;
        ArrayList arrayList = this.G0;
        if (grbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(grbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            grb grbVar2 = (grb) arrayList.get(i2);
            if1 if1Var = this.R0;
            if (if1Var != null) {
                long v0 = ((ef1) ((mgf) if1Var).b).a.v0();
                long a0 = ((ef1) ((mgf) this.R0).b).a.a0();
                if (grbVar2.b > v0) {
                    if (a0 > v0 && grbVar2.a >= a0) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return grbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        grb grbVar;
        if (this.J0) {
            grbVar = w(i);
        } else {
            grbVar = null;
        }
        if (grbVar == null) {
            return null;
        }
        CharSequence charSequence = grbVar.c;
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
        jf1 jf1Var = this;
        int i4 = i;
        ArrayList arrayList2 = jf1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            c14 c14Var = new c14(jf1Var.getContext());
            c14Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            c14Var.setBackgroundColor(0);
            c14Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
            if (jf1Var.getTypeface() != null) {
                typeface = jf1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                c14Var.setTypeface(typeface);
            }
            c14Var.setTextSize(0, jf1Var.getTextSize());
            c14Var.setBreakStrategy(0);
            if (jf1Var.getType() != 3) {
                c14Var.setFrameColor(-16777216);
            }
            c14Var.setHorizontallyScrolling(false);
            c14Var.setMaxLines(3);
            int i6 = jf1Var.L0;
            if (i6 > 0) {
                c14Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (jf1Var.getWidth() / 2.0f) + jf1Var.getX();
            float height = (jf1Var.getHeight() / 2.0f) + jf1Var.getY();
            float scaleX = jf1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                grb grbVar = (grb) arrayList2.get(i7);
                CharSequence charSequence2 = grbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (grbVar.b > grbVar.a) {
                        c14Var.setText(charSequence);
                        int i8 = jf1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        c14Var.measure(i3, i5);
                        int measuredWidth = c14Var.getMeasuredWidth() + 1;
                        int measuredHeight = c14Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            qje qjeVar = new qje();
                            qjeVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            qjeVar.V = grbVar.a;
                            qjeVar.W = grbVar.b;
                            int[] iArr2 = grbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            qjeVar.X = iArr;
                            qjeVar.j = charSequence;
                            qjeVar.b = (byte) jf1Var.getType();
                            qjeVar.l = jf1Var.getSwatch().a;
                            qjeVar.m = jf1Var.getTextSize();
                            qjeVar.n = jf1Var.getTypeface();
                            qjeVar.p = jf1Var.getAlign();
                            qjeVar.q = measuredWidth;
                            qjeVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            qjeVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            qjeVar.g = f9 / f10;
                            qjeVar.c = (f - (f6 / f2)) / f7;
                            qjeVar.d = (f3 - (f9 / f2)) / f10;
                            qjeVar.e = (float) ((-jf1Var.getRotation()) * 0.017453292519943295d);
                            qjeVar.y = f / f7;
                            qjeVar.z = f3 / f10;
                            qjeVar.w = f5 / f7;
                            qjeVar.x = f8 / f10;
                            qjeVar.v = scaleX;
                            arrayList.add(qjeVar);
                            i7++;
                            jf1Var = this;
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
                jf1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        hf1 hf1Var;
        int[] iArr;
        grb grbVar;
        boolean z;
        if (!this.J0 && (hf1Var = this.M0) != null && !this.s) {
            long j = hf1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
                iArr = null;
                if (i < arrayList.size()) {
                    grbVar = (grb) arrayList.get(i);
                    if (j >= grbVar.a && j < grbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    grbVar = null;
                    break;
                }
            }
            gf1 gf1Var = this.N0;
            if (gf1Var != null) {
                if (grbVar == null && ((jrb) ((ue1) gf1Var).b).m(j)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (grbVar == null || (str = grbVar.c) == null) ? "" : "";
            if (grbVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = grbVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            c14 editText = getEditText();
            if (grbVar != null) {
                iArr = grbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
