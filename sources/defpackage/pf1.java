package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class pf1 extends d6c {
    public final ArrayList G0;
    public nrb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public nf1 M0;
    public mf1 N0;
    public kyc O0;
    public kyc P0;
    public final o1 Q0;
    public of1 R0;
    public float S0;

    public pf1(Context context, PointF pointF, int i, s0c s0cVar) {
        super(context, pointF, i, "", s0cVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 15);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 5));
    }

    public static void v(h14 h14Var, int i) {
        if (i == 3) {
            float textSize = h14Var.getTextSize();
            h14Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        h14Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<nrb> getSegments() {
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
            kyc kycVar = this.O0;
            if (kycVar != null) {
                kycVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            kyc kycVar = this.O0;
            if (kycVar != null) {
                kycVar.a(Boolean.FALSE);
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

    public void setOnEditing(kyc kycVar) {
        this.O0 = kycVar;
    }

    public void setOnSeek(kyc kycVar) {
        this.P0 = kycVar;
    }

    public void setPendingProvider(mf1 mf1Var) {
        this.N0 = mf1Var;
    }

    public void setPositionProvider(nf1 nf1Var) {
        this.M0 = nf1Var;
    }

    public void setRangeProvider(of1 of1Var) {
        this.R0 = of1Var;
    }

    public void setSegments(ArrayList<nrb> arrayList) {
        ArrayList<nrb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        nrb nrbVar = this.H0;
        if (nrbVar != null && !arrayList2.contains(nrbVar) && !this.J0) {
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
        h14 editText = getEditText();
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

    public final nrb w(int i) {
        int indexOf;
        int i2;
        nrb nrbVar = this.H0;
        ArrayList arrayList = this.G0;
        if (nrbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(nrbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            nrb nrbVar2 = (nrb) arrayList.get(i2);
            of1 of1Var = this.R0;
            if (of1Var != null) {
                long k0 = ((kf1) ((fxd) of1Var).b).a.k0();
                long X = ((kf1) ((fxd) this.R0).b).a.X();
                if (nrbVar2.b > k0) {
                    if (X > k0 && nrbVar2.a >= X) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return nrbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        nrb nrbVar;
        if (this.J0) {
            nrbVar = w(i);
        } else {
            nrbVar = null;
        }
        if (nrbVar == null) {
            return null;
        }
        CharSequence charSequence = nrbVar.c;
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
        pf1 pf1Var = this;
        int i4 = i;
        ArrayList arrayList2 = pf1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            h14 h14Var = new h14(pf1Var.getContext());
            h14Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            h14Var.setBackgroundColor(0);
            h14Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
            if (pf1Var.getTypeface() != null) {
                typeface = pf1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                h14Var.setTypeface(typeface);
            }
            h14Var.setTextSize(0, pf1Var.getTextSize());
            h14Var.setBreakStrategy(0);
            if (pf1Var.getType() != 3) {
                h14Var.setFrameColor(-16777216);
            }
            h14Var.setHorizontallyScrolling(false);
            h14Var.setMaxLines(3);
            int i6 = pf1Var.L0;
            if (i6 > 0) {
                h14Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (pf1Var.getWidth() / 2.0f) + pf1Var.getX();
            float height = (pf1Var.getHeight() / 2.0f) + pf1Var.getY();
            float scaleX = pf1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                nrb nrbVar = (nrb) arrayList2.get(i7);
                CharSequence charSequence2 = nrbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (nrbVar.b > nrbVar.a) {
                        h14Var.setText(charSequence);
                        int i8 = pf1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        h14Var.measure(i3, i5);
                        int measuredWidth = h14Var.getMeasuredWidth() + 1;
                        int measuredHeight = h14Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            l0d l0dVar = new l0d();
                            l0dVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            l0dVar.V = nrbVar.a;
                            l0dVar.W = nrbVar.b;
                            int[] iArr2 = nrbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            l0dVar.X = iArr;
                            l0dVar.j = charSequence;
                            l0dVar.b = (byte) pf1Var.getType();
                            l0dVar.l = pf1Var.getSwatch().a;
                            l0dVar.m = pf1Var.getTextSize();
                            l0dVar.n = pf1Var.getTypeface();
                            l0dVar.p = pf1Var.getAlign();
                            l0dVar.q = measuredWidth;
                            l0dVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            l0dVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            l0dVar.g = f9 / f10;
                            l0dVar.c = (f - (f6 / f2)) / f7;
                            l0dVar.d = (f3 - (f9 / f2)) / f10;
                            l0dVar.e = (float) ((-pf1Var.getRotation()) * 0.017453292519943295d);
                            l0dVar.y = f / f7;
                            l0dVar.z = f3 / f10;
                            l0dVar.w = f5 / f7;
                            l0dVar.x = f8 / f10;
                            l0dVar.v = scaleX;
                            arrayList.add(l0dVar);
                            i7++;
                            pf1Var = this;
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
                pf1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        nf1 nf1Var;
        int[] iArr;
        nrb nrbVar;
        boolean z;
        if (!this.J0 && (nf1Var = this.M0) != null && !this.s) {
            long j = nf1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
                iArr = null;
                if (i < arrayList.size()) {
                    nrbVar = (nrb) arrayList.get(i);
                    if (j >= nrbVar.a && j < nrbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    nrbVar = null;
                    break;
                }
            }
            mf1 mf1Var = this.N0;
            if (mf1Var != null) {
                if (nrbVar == null && ((qrb) ((af1) mf1Var).b).m(j)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (nrbVar == null || (str = nrbVar.c) == null) ? "" : "";
            if (nrbVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = nrbVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            h14 editText = getEditText();
            if (nrbVar != null) {
                iArr = nrbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
