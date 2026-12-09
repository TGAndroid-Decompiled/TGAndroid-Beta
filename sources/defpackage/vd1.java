package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vd1 extends gub {
    public final ArrayList D0;
    public bgb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public td1 J0;
    public sd1 K0;
    public glc L0;
    public glc M0;
    public final p1 N0;
    public ud1 O0;
    public float P0;

    public vd1(Context context, PointF pointF, int i, vob vobVar) {
        super(context, pointF, i, "", vobVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(yw3 yw3Var, int i) {
        if (i == 3) {
            float textSize = yw3Var.getTextSize();
            yw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        yw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<bgb> getSegments() {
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
            glc glcVar = this.L0;
            if (glcVar != null) {
                glcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            glc glcVar = this.L0;
            if (glcVar != null) {
                glcVar.a(Boolean.FALSE);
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

    public void setOnEditing(glc glcVar) {
        this.L0 = glcVar;
    }

    public void setOnSeek(glc glcVar) {
        this.M0 = glcVar;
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

    public void setSegments(ArrayList<bgb> arrayList) {
        ArrayList<bgb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        bgb bgbVar = this.E0;
        if (bgbVar != null && !arrayList2.contains(bgbVar) && !this.G0) {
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
        yw3 editText = getEditText();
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

    public final bgb w(int i) {
        int indexOf;
        int i2;
        bgb bgbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (bgbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(bgbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            bgb bgbVar2 = (bgb) arrayList.get(i2);
            ud1 ud1Var = this.O0;
            if (ud1Var != null) {
                long O = ((qd1) ((oo6) ud1Var).a).a.O();
                long M = ((qd1) ((oo6) this.O0).a).a.M();
                if (bgbVar2.b > O) {
                    if (M > O && bgbVar2.a >= M) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return bgbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        bgb bgbVar;
        if (this.G0) {
            bgbVar = w(i);
        } else {
            bgbVar = null;
        }
        if (bgbVar == null) {
            return null;
        }
        CharSequence charSequence = bgbVar.c;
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
            yw3 yw3Var = new yw3(vd1Var.getContext());
            yw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            yw3Var.setBackgroundColor(0);
            yw3Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
            if (vd1Var.getTypeface() != null) {
                typeface = vd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                yw3Var.setTypeface(typeface);
            }
            yw3Var.setTextSize(0, vd1Var.getTextSize());
            yw3Var.setBreakStrategy(0);
            if (vd1Var.getType() != 3) {
                yw3Var.setFrameColor(-16777216);
            }
            yw3Var.setHorizontallyScrolling(false);
            yw3Var.setMaxLines(3);
            int i6 = vd1Var.I0;
            if (i6 > 0) {
                yw3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (vd1Var.getWidth() / 2.0f) + vd1Var.getX();
            float height = (vd1Var.getHeight() / 2.0f) + vd1Var.getY();
            float scaleX = vd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                bgb bgbVar = (bgb) arrayList2.get(i7);
                CharSequence charSequence2 = bgbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (bgbVar.b > bgbVar.a) {
                        yw3Var.setText(charSequence);
                        int i8 = vd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        yw3Var.measure(i3, i5);
                        int measuredWidth = yw3Var.getMeasuredWidth() + 1;
                        int measuredHeight = yw3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            enc encVar = new enc();
                            encVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            encVar.V = bgbVar.a;
                            encVar.W = bgbVar.b;
                            int[] iArr2 = bgbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            encVar.X = iArr;
                            encVar.j = charSequence;
                            encVar.b = (byte) vd1Var.getType();
                            encVar.l = vd1Var.getSwatch().a;
                            encVar.m = vd1Var.getTextSize();
                            encVar.n = vd1Var.getTypeface();
                            encVar.p = vd1Var.getAlign();
                            encVar.q = measuredWidth;
                            encVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            encVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            encVar.g = f9 / f10;
                            encVar.c = (f - (f6 / f2)) / f7;
                            encVar.d = (f3 - (f9 / f2)) / f10;
                            encVar.e = (float) ((-vd1Var.getRotation()) * 0.017453292519943295d);
                            encVar.y = f / f7;
                            encVar.z = f3 / f10;
                            encVar.w = f5 / f7;
                            encVar.x = f8 / f10;
                            encVar.v = scaleX;
                            arrayList.add(encVar);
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
        bgb bgbVar;
        boolean z;
        if (!this.G0 && (td1Var = this.J0) != null && !this.s) {
            long j = td1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    bgbVar = (bgb) arrayList.get(i);
                    if (j >= bgbVar.a && j < bgbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    bgbVar = null;
                    break;
                }
            }
            sd1 sd1Var = this.K0;
            if (sd1Var != null) {
                if (bgbVar == null) {
                    egb egbVar = (egb) ((lh0) sd1Var).b;
                    if (egbVar.o && !egbVar.h && !egbVar.e(egb.a(j))) {
                        egbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (bgbVar == null || (str = bgbVar.c) == null) ? "" : "";
            if (bgbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = bgbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            yw3 editText = getEditText();
            if (bgbVar != null) {
                iArr = bgbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
