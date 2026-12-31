package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class md1 extends rse {
    public final ArrayList G0;
    public mab H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public kd1 M0;
    public jd1 N0;
    public yjf O0;
    public yjf P0;
    public final o1 Q0;
    public ld1 R0;
    public float S0;

    public md1(Context context, PointF pointF, int i, kjb kjbVar) {
        super(context, pointF, i, "", kjbVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(kw3 kw3Var, int i) {
        if (i == 3) {
            float textSize = kw3Var.getTextSize();
            kw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        kw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<mab> getSegments() {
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
            yjf yjfVar = this.O0;
            if (yjfVar != null) {
                yjfVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            yjf yjfVar = this.O0;
            if (yjfVar != null) {
                yjfVar.a(Boolean.FALSE);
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

    public void setOnEditing(yjf yjfVar) {
        this.O0 = yjfVar;
    }

    public void setOnSeek(yjf yjfVar) {
        this.P0 = yjfVar;
    }

    public void setPendingProvider(jd1 jd1Var) {
        this.N0 = jd1Var;
    }

    public void setPositionProvider(kd1 kd1Var) {
        this.M0 = kd1Var;
    }

    public void setRangeProvider(ld1 ld1Var) {
        this.R0 = ld1Var;
    }

    public void setSegments(ArrayList<mab> arrayList) {
        ArrayList<mab> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        mab mabVar = this.H0;
        if (mabVar != null && !arrayList2.contains(mabVar) && !this.J0) {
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
        kw3 editText = getEditText();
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

    public final mab w(int i) {
        int indexOf;
        int i2;
        mab mabVar = this.H0;
        ArrayList arrayList = this.G0;
        if (mabVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(mabVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            mab mabVar2 = (mab) arrayList.get(i2);
            ld1 ld1Var = this.R0;
            if (ld1Var != null) {
                long j0 = ((hd1) ((jt2) ld1Var).b).a.j0();
                long W = ((hd1) ((jt2) this.R0).b).a.W();
                if (mabVar2.b > j0) {
                    if (W > j0 && mabVar2.a >= W) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return mabVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        mab mabVar;
        if (this.J0) {
            mabVar = w(i);
        } else {
            mabVar = null;
        }
        if (mabVar == null) {
            return null;
        }
        CharSequence charSequence = mabVar.c;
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
        md1 md1Var = this;
        int i4 = i;
        ArrayList arrayList2 = md1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            kw3 kw3Var = new kw3(md1Var.getContext());
            kw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            kw3Var.setBackgroundColor(0);
            kw3Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
            if (md1Var.getTypeface() != null) {
                typeface = md1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                kw3Var.setTypeface(typeface);
            }
            kw3Var.setTextSize(0, md1Var.getTextSize());
            kw3Var.setBreakStrategy(0);
            if (md1Var.getType() != 3) {
                kw3Var.setFrameColor(-16777216);
            }
            kw3Var.setHorizontallyScrolling(false);
            kw3Var.setMaxLines(3);
            int i6 = md1Var.L0;
            if (i6 > 0) {
                kw3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (md1Var.getWidth() / 2.0f) + md1Var.getX();
            float height = (md1Var.getHeight() / 2.0f) + md1Var.getY();
            float scaleX = md1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                mab mabVar = (mab) arrayList2.get(i7);
                CharSequence charSequence2 = mabVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (mabVar.b > mabVar.a) {
                        kw3Var.setText(charSequence);
                        int i8 = md1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        kw3Var.measure(i3, i5);
                        int measuredWidth = kw3Var.getMeasuredWidth() + 1;
                        int measuredHeight = kw3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            zlf zlfVar = new zlf();
                            zlfVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            zlfVar.V = mabVar.a;
                            zlfVar.W = mabVar.b;
                            int[] iArr2 = mabVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            zlfVar.X = iArr;
                            zlfVar.j = charSequence;
                            zlfVar.b = (byte) md1Var.getType();
                            zlfVar.l = md1Var.getSwatch().a;
                            zlfVar.m = md1Var.getTextSize();
                            zlfVar.n = md1Var.getTypeface();
                            zlfVar.p = md1Var.getAlign();
                            zlfVar.q = measuredWidth;
                            zlfVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            zlfVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            zlfVar.g = f9 / f10;
                            zlfVar.c = (f - (f6 / f2)) / f7;
                            zlfVar.d = (f3 - (f9 / f2)) / f10;
                            zlfVar.e = (float) ((-md1Var.getRotation()) * 0.017453292519943295d);
                            zlfVar.y = f / f7;
                            zlfVar.z = f3 / f10;
                            zlfVar.w = f5 / f7;
                            zlfVar.x = f8 / f10;
                            zlfVar.v = scaleX;
                            arrayList.add(zlfVar);
                            i7++;
                            md1Var = this;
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
                md1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        kd1 kd1Var;
        int[] iArr;
        mab mabVar;
        boolean z;
        if (!this.J0 && (kd1Var = this.M0) != null && !this.s) {
            long mo25get = kd1Var.mo25get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
                iArr = null;
                if (i < arrayList.size()) {
                    mabVar = (mab) arrayList.get(i);
                    if (mo25get >= mabVar.a && mo25get < mabVar.b) {
                        break;
                    }
                    i++;
                } else {
                    mabVar = null;
                    break;
                }
            }
            jd1 jd1Var = this.N0;
            if (jd1Var != null) {
                if (mabVar == null && ((qab) ((xc1) jd1Var).b).o(mo25get)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (mabVar == null || (str = mabVar.c) == null) ? "" : "";
            if (mabVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = mabVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            kw3 editText = getEditText();
            if (mabVar != null) {
                iArr = mabVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(mo25get);
        }
    }
}
