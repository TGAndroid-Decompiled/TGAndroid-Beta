package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ld1 extends qrb {
    public final ArrayList D0;
    public idb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public jd1 J0;
    public id1 K0;
    public qic L0;
    public qic M0;
    public final p1 N0;
    public kd1 O0;
    public float P0;

    public ld1(Context context, PointF pointF, int i, emb embVar) {
        super(context, pointF, i, "", embVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(pw3 pw3Var, int i) {
        if (i == 3) {
            float textSize = pw3Var.getTextSize();
            pw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        pw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<idb> getSegments() {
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
            qic qicVar = this.L0;
            if (qicVar != null) {
                qicVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            qic qicVar = this.L0;
            if (qicVar != null) {
                qicVar.a(Boolean.FALSE);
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

    public void setOnEditing(qic qicVar) {
        this.L0 = qicVar;
    }

    public void setOnSeek(qic qicVar) {
        this.M0 = qicVar;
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

    public void setSegments(ArrayList<idb> arrayList) {
        ArrayList<idb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        idb idbVar = this.E0;
        if (idbVar != null && !arrayList2.contains(idbVar) && !this.G0) {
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
        pw3 editText = getEditText();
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

    public final idb w(int i) {
        int indexOf;
        int i2;
        idb idbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (idbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(idbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            idb idbVar2 = (idb) arrayList.get(i2);
            kd1 kd1Var = this.O0;
            if (kd1Var != null) {
                long G = ((gd1) ((rfd) kd1Var).a).a.G();
                long z = ((gd1) ((rfd) this.O0).a).a.z();
                if (idbVar2.b > G) {
                    if (z > G && idbVar2.a >= z) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return idbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        idb idbVar;
        if (this.G0) {
            idbVar = w(i);
        } else {
            idbVar = null;
        }
        if (idbVar == null) {
            return null;
        }
        CharSequence charSequence = idbVar.c;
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
            pw3 pw3Var = new pw3(ld1Var.getContext());
            pw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            pw3Var.setBackgroundColor(0);
            pw3Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
            if (ld1Var.getTypeface() != null) {
                typeface = ld1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                pw3Var.setTypeface(typeface);
            }
            pw3Var.setTextSize(0, ld1Var.getTextSize());
            pw3Var.setBreakStrategy(0);
            if (ld1Var.getType() != 3) {
                pw3Var.setFrameColor(-16777216);
            }
            pw3Var.setHorizontallyScrolling(false);
            pw3Var.setMaxLines(3);
            int i6 = ld1Var.I0;
            if (i6 > 0) {
                pw3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (ld1Var.getWidth() / 2.0f) + ld1Var.getX();
            float height = (ld1Var.getHeight() / 2.0f) + ld1Var.getY();
            float scaleX = ld1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                idb idbVar = (idb) arrayList2.get(i7);
                CharSequence charSequence2 = idbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (idbVar.b > idbVar.a) {
                        pw3Var.setText(charSequence);
                        int i8 = ld1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        pw3Var.measure(i3, i5);
                        int measuredWidth = pw3Var.getMeasuredWidth() + 1;
                        int measuredHeight = pw3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            nkc nkcVar = new nkc();
                            nkcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            nkcVar.V = idbVar.a;
                            nkcVar.W = idbVar.b;
                            int[] iArr2 = idbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            nkcVar.X = iArr;
                            nkcVar.j = charSequence;
                            nkcVar.b = (byte) ld1Var.getType();
                            nkcVar.l = ld1Var.getSwatch().a;
                            nkcVar.m = ld1Var.getTextSize();
                            nkcVar.n = ld1Var.getTypeface();
                            nkcVar.p = ld1Var.getAlign();
                            nkcVar.q = measuredWidth;
                            nkcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            nkcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            nkcVar.g = f9 / f10;
                            nkcVar.c = (f - (f6 / f2)) / f7;
                            nkcVar.d = (f3 - (f9 / f2)) / f10;
                            nkcVar.e = (float) ((-ld1Var.getRotation()) * 0.017453292519943295d);
                            nkcVar.y = f / f7;
                            nkcVar.z = f3 / f10;
                            nkcVar.w = f5 / f7;
                            nkcVar.x = f8 / f10;
                            nkcVar.v = scaleX;
                            arrayList.add(nkcVar);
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
        idb idbVar;
        boolean z;
        if (!this.G0 && (jd1Var = this.J0) != null && !this.s) {
            long j = jd1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    idbVar = (idb) arrayList.get(i);
                    if (j >= idbVar.a && j < idbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    idbVar = null;
                    break;
                }
            }
            id1 id1Var = this.K0;
            if (id1Var != null) {
                if (idbVar == null) {
                    ldb ldbVar = (ldb) ((bh0) id1Var).b;
                    if (ldbVar.o && !ldbVar.h && !ldbVar.e(ldb.a(j))) {
                        ldbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (idbVar == null || (str = idbVar.c) == null) ? "" : "";
            if (idbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = idbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            pw3 editText = getEditText();
            if (idbVar != null) {
                iArr = idbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
