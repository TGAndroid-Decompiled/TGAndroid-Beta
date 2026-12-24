package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vd1 extends hyb {
    public final ArrayList D0;
    public tjb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public td1 J0;
    public sd1 K0;
    public cqc L0;
    public cqc M0;
    public final p1 N0;
    public ud1 O0;
    public float P0;

    public vd1(Context context, PointF pointF, int i, vsb vsbVar) {
        super(context, pointF, i, "", vsbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(ox3 ox3Var, int i) {
        if (i == 3) {
            float textSize = ox3Var.getTextSize();
            ox3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        ox3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<tjb> getSegments() {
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
            cqc cqcVar = this.L0;
            if (cqcVar != null) {
                cqcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            cqc cqcVar = this.L0;
            if (cqcVar != null) {
                cqcVar.a(Boolean.FALSE);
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

    public void setOnEditing(cqc cqcVar) {
        this.L0 = cqcVar;
    }

    public void setOnSeek(cqc cqcVar) {
        this.M0 = cqcVar;
    }

    public void setPendingProvider(sd1 sd1Var) {
        this.K0 = sd1Var;
    }

    public void setPositionProvider(td1 td1Var) {
        this.J0 = td1Var;
    }

    public void setRangeProvider(ud1 ud1Var) {
        this.O0 = ud1Var;
    }

    public void setSegments(ArrayList<tjb> arrayList) {
        ArrayList<tjb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        tjb tjbVar = this.E0;
        if (tjbVar != null && !arrayList2.contains(tjbVar) && !this.G0) {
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
        ox3 editText = getEditText();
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

    public final tjb w(int i) {
        int indexOf;
        int i2;
        tjb tjbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (tjbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(tjbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            tjb tjbVar2 = (tjb) arrayList.get(i2);
            ud1 ud1Var = this.O0;
            if (ud1Var != null) {
                long i0 = ((qd1) ((mnd) ud1Var).b).a.i0();
                long W = ((qd1) ((mnd) this.O0).b).a.W();
                if (tjbVar2.b > i0) {
                    if (W > i0 && tjbVar2.a >= W) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return tjbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        tjb tjbVar;
        if (this.G0) {
            tjbVar = w(i);
        } else {
            tjbVar = null;
        }
        if (tjbVar == null) {
            return null;
        }
        CharSequence charSequence = tjbVar.c;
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
        vd1 vd1Var = this;
        int i4 = i;
        ArrayList arrayList2 = vd1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            ox3 ox3Var = new ox3(vd1Var.getContext());
            ox3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            ox3Var.setBackgroundColor(0);
            ox3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            if (vd1Var.getTypeface() != null) {
                typeface = vd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                ox3Var.setTypeface(typeface);
            }
            ox3Var.setTextSize(0, vd1Var.getTextSize());
            ox3Var.setBreakStrategy(0);
            if (vd1Var.getType() != 3) {
                ox3Var.setFrameColor(-16777216);
            }
            ox3Var.setHorizontallyScrolling(false);
            ox3Var.setMaxLines(3);
            int i6 = vd1Var.I0;
            if (i6 > 0) {
                ox3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (vd1Var.getWidth() / 2.0f) + vd1Var.getX();
            float height = (vd1Var.getHeight() / 2.0f) + vd1Var.getY();
            float scaleX = vd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                tjb tjbVar = (tjb) arrayList2.get(i7);
                CharSequence charSequence2 = tjbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (tjbVar.b > tjbVar.a) {
                        ox3Var.setText(charSequence);
                        int i8 = vd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        ox3Var.measure(i3, i5);
                        int measuredWidth = ox3Var.getMeasuredWidth() + 1;
                        int measuredHeight = ox3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            dsc dscVar = new dsc();
                            dscVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            dscVar.V = tjbVar.a;
                            dscVar.W = tjbVar.b;
                            int[] iArr2 = tjbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            dscVar.X = iArr;
                            dscVar.j = charSequence;
                            dscVar.b = (byte) vd1Var.getType();
                            dscVar.l = vd1Var.getSwatch().a;
                            dscVar.m = vd1Var.getTextSize();
                            dscVar.n = vd1Var.getTypeface();
                            dscVar.p = vd1Var.getAlign();
                            dscVar.q = measuredWidth;
                            dscVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            dscVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            dscVar.g = f9 / f10;
                            dscVar.c = (f - (f6 / f2)) / f7;
                            dscVar.d = (f3 - (f9 / f2)) / f10;
                            dscVar.e = (float) ((-vd1Var.getRotation()) * 0.017453292519943295d);
                            dscVar.y = f / f7;
                            dscVar.z = f3 / f10;
                            dscVar.w = f5 / f7;
                            dscVar.x = f8 / f10;
                            dscVar.v = scaleX;
                            arrayList.add(dscVar);
                            i7++;
                            vd1Var = this;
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
                vd1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        td1 td1Var;
        int[] iArr;
        tjb tjbVar;
        boolean z;
        if (!this.G0 && (td1Var = this.J0) != null && !this.s) {
            long j = td1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    tjbVar = (tjb) arrayList.get(i);
                    if (j >= tjbVar.a && j < tjbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    tjbVar = null;
                    break;
                }
            }
            sd1 sd1Var = this.K0;
            if (sd1Var != null) {
                if (tjbVar == null && ((wjb) ((mh0) sd1Var).b).m(j)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (tjbVar == null || (str = tjbVar.c) == null) ? "" : "";
            if (tjbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = tjbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            ox3 editText = getEditText();
            if (tjbVar != null) {
                iArr = tjbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
