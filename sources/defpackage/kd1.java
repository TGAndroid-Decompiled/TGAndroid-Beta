package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class kd1 extends prb {
    public final ArrayList D0;
    public hdb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public id1 J0;
    public hd1 K0;
    public pic L0;
    public pic M0;
    public final p1 N0;
    public jd1 O0;
    public float P0;

    public kd1(Context context, PointF pointF, int i, dmb dmbVar) {
        super(context, pointF, i, "", dmbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(ow3 ow3Var, int i) {
        if (i == 3) {
            float textSize = ow3Var.getTextSize();
            ow3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        ow3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<hdb> getSegments() {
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
            pic picVar = this.L0;
            if (picVar != null) {
                picVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            pic picVar = this.L0;
            if (picVar != null) {
                picVar.a(Boolean.FALSE);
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

    public void setOnEditing(pic picVar) {
        this.L0 = picVar;
    }

    public void setOnSeek(pic picVar) {
        this.M0 = picVar;
    }

    public void setPendingProvider(hd1 hd1Var) {
        this.K0 = hd1Var;
    }

    public void setPositionProvider(id1 id1Var) {
        this.J0 = id1Var;
    }

    public void setRangeProvider(jd1 jd1Var) {
        this.O0 = jd1Var;
    }

    public void setSegments(ArrayList<hdb> arrayList) {
        ArrayList<hdb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        hdb hdbVar = this.E0;
        if (hdbVar != null && !arrayList2.contains(hdbVar) && !this.G0) {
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
        ow3 editText = getEditText();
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

    public final hdb w(int i) {
        int indexOf;
        int i2;
        hdb hdbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (hdbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(hdbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            hdb hdbVar2 = (hdb) arrayList.get(i2);
            jd1 jd1Var = this.O0;
            if (jd1Var != null) {
                long G = ((fd1) ((rfd) jd1Var).a).a.G();
                long z = ((fd1) ((rfd) this.O0).a).a.z();
                if (hdbVar2.b > G) {
                    if (z > G && hdbVar2.a >= z) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return hdbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        hdb hdbVar;
        if (this.G0) {
            hdbVar = w(i);
        } else {
            hdbVar = null;
        }
        if (hdbVar == null) {
            return null;
        }
        CharSequence charSequence = hdbVar.c;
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
        kd1 kd1Var = this;
        int i4 = i;
        ArrayList arrayList2 = kd1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            ow3 ow3Var = new ow3(kd1Var.getContext());
            ow3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            ow3Var.setBackgroundColor(0);
            ow3Var.setPadding(ol.M(7.0f), ol.M(7.0f), ol.M(7.0f), ol.M(7.0f));
            if (kd1Var.getTypeface() != null) {
                typeface = kd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                ow3Var.setTypeface(typeface);
            }
            ow3Var.setTextSize(0, kd1Var.getTextSize());
            ow3Var.setBreakStrategy(0);
            if (kd1Var.getType() != 3) {
                ow3Var.setFrameColor(-16777216);
            }
            ow3Var.setHorizontallyScrolling(false);
            ow3Var.setMaxLines(3);
            int i6 = kd1Var.I0;
            if (i6 > 0) {
                ow3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (kd1Var.getWidth() / 2.0f) + kd1Var.getX();
            float height = (kd1Var.getHeight() / 2.0f) + kd1Var.getY();
            float scaleX = kd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                hdb hdbVar = (hdb) arrayList2.get(i7);
                CharSequence charSequence2 = hdbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (hdbVar.b > hdbVar.a) {
                        ow3Var.setText(charSequence);
                        int i8 = kd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        ow3Var.measure(i3, i5);
                        int measuredWidth = ow3Var.getMeasuredWidth() + 1;
                        int measuredHeight = ow3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            mkc mkcVar = new mkc();
                            mkcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            mkcVar.V = hdbVar.a;
                            mkcVar.W = hdbVar.b;
                            int[] iArr2 = hdbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            mkcVar.X = iArr;
                            mkcVar.j = charSequence;
                            mkcVar.b = (byte) kd1Var.getType();
                            mkcVar.l = kd1Var.getSwatch().a;
                            mkcVar.m = kd1Var.getTextSize();
                            mkcVar.n = kd1Var.getTypeface();
                            mkcVar.p = kd1Var.getAlign();
                            mkcVar.q = measuredWidth;
                            mkcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            mkcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            mkcVar.g = f9 / f10;
                            mkcVar.c = (f - (f6 / f2)) / f7;
                            mkcVar.d = (f3 - (f9 / f2)) / f10;
                            mkcVar.e = (float) ((-kd1Var.getRotation()) * 0.017453292519943295d);
                            mkcVar.y = f / f7;
                            mkcVar.z = f3 / f10;
                            mkcVar.w = f5 / f7;
                            mkcVar.x = f8 / f10;
                            mkcVar.v = scaleX;
                            arrayList.add(mkcVar);
                            i7++;
                            kd1Var = this;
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
                kd1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        id1 id1Var;
        int[] iArr;
        hdb hdbVar;
        boolean z;
        if (!this.G0 && (id1Var = this.J0) != null && !this.s) {
            long j = id1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    hdbVar = (hdb) arrayList.get(i);
                    if (j >= hdbVar.a && j < hdbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    hdbVar = null;
                    break;
                }
            }
            hd1 hd1Var = this.K0;
            if (hd1Var != null) {
                if (hdbVar == null) {
                    kdb kdbVar = (kdb) ((ah0) hd1Var).b;
                    if (kdbVar.o && !kdbVar.h && !kdbVar.e(kdb.a(j))) {
                        kdbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (hdbVar == null || (str = hdbVar.c) == null) ? "" : "";
            if (hdbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = hdbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            ow3 editText = getEditText();
            if (hdbVar != null) {
                iArr = hdbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
