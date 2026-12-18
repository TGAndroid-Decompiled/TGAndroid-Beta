package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class pe1 extends b4c {
    public final ArrayList G0;
    public mpb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public ne1 M0;
    public me1 N0;
    public yvc O0;
    public yvc P0;
    public final o1 Q0;
    public oe1 R0;
    public float S0;

    public pe1(Context context, PointF pointF, int i, qyb qybVar) {
        super(context, pointF, i, "", qybVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(zz3 zz3Var, int i) {
        if (i == 3) {
            float textSize = zz3Var.getTextSize();
            zz3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        zz3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<mpb> getSegments() {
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
            yvc yvcVar = this.O0;
            if (yvcVar != null) {
                yvcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            yvc yvcVar = this.O0;
            if (yvcVar != null) {
                yvcVar.a(Boolean.FALSE);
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

    public void setOnEditing(yvc yvcVar) {
        this.O0 = yvcVar;
    }

    public void setOnSeek(yvc yvcVar) {
        this.P0 = yvcVar;
    }

    public void setPendingProvider(me1 me1Var) {
        this.N0 = me1Var;
    }

    public void setPositionProvider(ne1 ne1Var) {
        this.M0 = ne1Var;
    }

    public void setRangeProvider(oe1 oe1Var) {
        this.R0 = oe1Var;
    }

    public void setSegments(ArrayList<mpb> arrayList) {
        ArrayList<mpb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        mpb mpbVar = this.H0;
        if (mpbVar != null && !arrayList2.contains(mpbVar) && !this.J0) {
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
        zz3 editText = getEditText();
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

    public final mpb w(int i) {
        int indexOf;
        int i2;
        mpb mpbVar = this.H0;
        ArrayList arrayList = this.G0;
        if (mpbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(mpbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            mpb mpbVar2 = (mpb) arrayList.get(i2);
            oe1 oe1Var = this.R0;
            if (oe1Var != null) {
                long m0 = ((ke1) ((sud) oe1Var).b).a.m0();
                long U = ((ke1) ((sud) this.R0).b).a.U();
                if (mpbVar2.b > m0) {
                    if (U > m0 && mpbVar2.a >= U) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return mpbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        mpb mpbVar;
        if (this.J0) {
            mpbVar = w(i);
        } else {
            mpbVar = null;
        }
        if (mpbVar == null) {
            return null;
        }
        CharSequence charSequence = mpbVar.c;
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
        pe1 pe1Var = this;
        int i4 = i;
        ArrayList arrayList2 = pe1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            zz3 zz3Var = new zz3(pe1Var.getContext());
            zz3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            zz3Var.setBackgroundColor(0);
            zz3Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
            if (pe1Var.getTypeface() != null) {
                typeface = pe1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                zz3Var.setTypeface(typeface);
            }
            zz3Var.setTextSize(0, pe1Var.getTextSize());
            zz3Var.setBreakStrategy(0);
            if (pe1Var.getType() != 3) {
                zz3Var.setFrameColor(-16777216);
            }
            zz3Var.setHorizontallyScrolling(false);
            zz3Var.setMaxLines(3);
            int i6 = pe1Var.L0;
            if (i6 > 0) {
                zz3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (pe1Var.getWidth() / 2.0f) + pe1Var.getX();
            float height = (pe1Var.getHeight() / 2.0f) + pe1Var.getY();
            float scaleX = pe1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                mpb mpbVar = (mpb) arrayList2.get(i7);
                CharSequence charSequence2 = mpbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (mpbVar.b > mpbVar.a) {
                        zz3Var.setText(charSequence);
                        int i8 = pe1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        zz3Var.measure(i3, i5);
                        int measuredWidth = zz3Var.getMeasuredWidth() + 1;
                        int measuredHeight = zz3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            zxc zxcVar = new zxc();
                            zxcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            zxcVar.V = mpbVar.a;
                            zxcVar.W = mpbVar.b;
                            int[] iArr2 = mpbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            zxcVar.X = iArr;
                            zxcVar.j = charSequence;
                            zxcVar.b = (byte) pe1Var.getType();
                            zxcVar.l = pe1Var.getSwatch().a;
                            zxcVar.m = pe1Var.getTextSize();
                            zxcVar.n = pe1Var.getTypeface();
                            zxcVar.p = pe1Var.getAlign();
                            zxcVar.q = measuredWidth;
                            zxcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            zxcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            zxcVar.g = f9 / f10;
                            zxcVar.c = (f - (f6 / f2)) / f7;
                            zxcVar.d = (f3 - (f9 / f2)) / f10;
                            zxcVar.e = (float) ((-pe1Var.getRotation()) * 0.017453292519943295d);
                            zxcVar.y = f / f7;
                            zxcVar.z = f3 / f10;
                            zxcVar.w = f5 / f7;
                            zxcVar.x = f8 / f10;
                            zxcVar.v = scaleX;
                            arrayList.add(zxcVar);
                            i7++;
                            pe1Var = this;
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
                pe1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        ne1 ne1Var;
        int[] iArr;
        mpb mpbVar;
        boolean z;
        if (!this.J0 && (ne1Var = this.M0) != null && !this.s) {
            long j = ne1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
                iArr = null;
                if (i < arrayList.size()) {
                    mpbVar = (mpb) arrayList.get(i);
                    if (j >= mpbVar.a && j < mpbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    mpbVar = null;
                    break;
                }
            }
            me1 me1Var = this.N0;
            if (me1Var != null) {
                if (mpbVar == null) {
                    ppb ppbVar = (ppb) ((xh0) me1Var).b;
                    if (ppbVar.y && !ppbVar.h && !ppbVar.k(ppb.b(j))) {
                        ppbVar.m();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (mpbVar == null || (str = mpbVar.c) == null) ? "" : "";
            if (mpbVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = mpbVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            zz3 editText = getEditText();
            if (mpbVar != null) {
                iArr = mpbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
