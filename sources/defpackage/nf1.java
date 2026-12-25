package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nf1 extends w4c {
    public final ArrayList G0;
    public oqb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public lf1 M0;
    public kf1 N0;
    public cxc O0;
    public cxc P0;
    public final o1 Q0;
    public mf1 R0;
    public float S0;

    public nf1(Context context, PointF pointF, int i, lzb lzbVar) {
        super(context, pointF, i, "", lzbVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 5));
    }

    public static void v(f14 f14Var, int i) {
        if (i == 3) {
            float textSize = f14Var.getTextSize();
            f14Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        f14Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<oqb> getSegments() {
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
            cxc cxcVar = this.O0;
            if (cxcVar != null) {
                cxcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            cxc cxcVar = this.O0;
            if (cxcVar != null) {
                cxcVar.a(Boolean.FALSE);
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

    public void setOnEditing(cxc cxcVar) {
        this.O0 = cxcVar;
    }

    public void setOnSeek(cxc cxcVar) {
        this.P0 = cxcVar;
    }

    public void setPendingProvider(kf1 kf1Var) {
        this.N0 = kf1Var;
    }

    public void setPositionProvider(lf1 lf1Var) {
        this.M0 = lf1Var;
    }

    public void setRangeProvider(mf1 mf1Var) {
        this.R0 = mf1Var;
    }

    public void setSegments(ArrayList<oqb> arrayList) {
        ArrayList<oqb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        oqb oqbVar = this.H0;
        if (oqbVar != null && !arrayList2.contains(oqbVar) && !this.J0) {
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
        f14 editText = getEditText();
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

    public final oqb w(int i) {
        int indexOf;
        int i2;
        oqb oqbVar = this.H0;
        ArrayList arrayList = this.G0;
        if (oqbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(oqbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            oqb oqbVar2 = (oqb) arrayList.get(i2);
            mf1 mf1Var = this.R0;
            if (mf1Var != null) {
                long m0 = ((if1) ((wvd) mf1Var).b).a.m0();
                long X = ((if1) ((wvd) this.R0).b).a.X();
                if (oqbVar2.b > m0) {
                    if (X > m0 && oqbVar2.a >= X) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return oqbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        oqb oqbVar;
        if (this.J0) {
            oqbVar = w(i);
        } else {
            oqbVar = null;
        }
        if (oqbVar == null) {
            return null;
        }
        CharSequence charSequence = oqbVar.c;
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
        nf1 nf1Var = this;
        int i4 = i;
        ArrayList arrayList2 = nf1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            f14 f14Var = new f14(nf1Var.getContext());
            f14Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            f14Var.setBackgroundColor(0);
            f14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            if (nf1Var.getTypeface() != null) {
                typeface = nf1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                f14Var.setTypeface(typeface);
            }
            f14Var.setTextSize(0, nf1Var.getTextSize());
            f14Var.setBreakStrategy(0);
            if (nf1Var.getType() != 3) {
                f14Var.setFrameColor(-16777216);
            }
            f14Var.setHorizontallyScrolling(false);
            f14Var.setMaxLines(3);
            int i6 = nf1Var.L0;
            if (i6 > 0) {
                f14Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (nf1Var.getWidth() / 2.0f) + nf1Var.getX();
            float height = (nf1Var.getHeight() / 2.0f) + nf1Var.getY();
            float scaleX = nf1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                oqb oqbVar = (oqb) arrayList2.get(i7);
                CharSequence charSequence2 = oqbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (oqbVar.b > oqbVar.a) {
                        f14Var.setText(charSequence);
                        int i8 = nf1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        f14Var.measure(i3, i5);
                        int measuredWidth = f14Var.getMeasuredWidth() + 1;
                        int measuredHeight = f14Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            zyc zycVar = new zyc();
                            zycVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            zycVar.V = oqbVar.a;
                            zycVar.W = oqbVar.b;
                            int[] iArr2 = oqbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            zycVar.X = iArr;
                            zycVar.j = charSequence;
                            zycVar.b = (byte) nf1Var.getType();
                            zycVar.l = nf1Var.getSwatch().a;
                            zycVar.m = nf1Var.getTextSize();
                            zycVar.n = nf1Var.getTypeface();
                            zycVar.p = nf1Var.getAlign();
                            zycVar.q = measuredWidth;
                            zycVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            zycVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            zycVar.g = f9 / f10;
                            zycVar.c = (f - (f6 / f2)) / f7;
                            zycVar.d = (f3 - (f9 / f2)) / f10;
                            zycVar.e = (float) ((-nf1Var.getRotation()) * 0.017453292519943295d);
                            zycVar.y = f / f7;
                            zycVar.z = f3 / f10;
                            zycVar.w = f5 / f7;
                            zycVar.x = f8 / f10;
                            zycVar.v = scaleX;
                            arrayList.add(zycVar);
                            i7++;
                            nf1Var = this;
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
                nf1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        lf1 lf1Var;
        int[] iArr;
        oqb oqbVar;
        boolean z;
        if (!this.J0 && (lf1Var = this.M0) != null && !this.s) {
            long mo26get = lf1Var.mo26get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
                iArr = null;
                if (i < arrayList.size()) {
                    oqbVar = (oqb) arrayList.get(i);
                    if (mo26get >= oqbVar.a && mo26get < oqbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    oqbVar = null;
                    break;
                }
            }
            kf1 kf1Var = this.N0;
            if (kf1Var != null) {
                if (oqbVar == null && ((rqb) ((ye1) kf1Var).b).m(mo26get)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (oqbVar == null || (str = oqbVar.c) == null) ? "" : "";
            if (oqbVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = oqbVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            f14 editText = getEditText();
            if (oqbVar != null) {
                iArr = oqbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(mo26get);
        }
    }
}
