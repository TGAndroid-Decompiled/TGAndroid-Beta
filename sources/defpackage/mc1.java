package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mc1 extends hob {
    public final ArrayList D0;
    public dab E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public kc1 J0;
    public jc1 K0;
    public gfc L0;
    public gfc M0;
    public final p1 N0;
    public lc1 O0;
    public float P0;

    public mc1(Context context, PointF pointF, int i, yib yibVar) {
        super(context, pointF, i, "", yibVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 14);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(tu3 tu3Var, int i) {
        if (i == 3) {
            float textSize = tu3Var.getTextSize();
            tu3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        tu3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<dab> getSegments() {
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
            gfc gfcVar = this.L0;
            if (gfcVar != null) {
                gfcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            gfc gfcVar = this.L0;
            if (gfcVar != null) {
                gfcVar.a(Boolean.FALSE);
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

    public void setOnEditing(gfc gfcVar) {
        this.L0 = gfcVar;
    }

    public void setOnSeek(gfc gfcVar) {
        this.M0 = gfcVar;
    }

    public void setPendingProvider(jc1 jc1Var) {
        this.K0 = jc1Var;
    }

    public void setPositionProvider(kc1 kc1Var) {
        this.J0 = kc1Var;
    }

    public void setRangeProvider(lc1 lc1Var) {
        this.O0 = lc1Var;
    }

    public void setSegments(ArrayList<dab> arrayList) {
        ArrayList<dab> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        dab dabVar = this.E0;
        if (dabVar != null && !arrayList2.contains(dabVar) && !this.G0) {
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
        tu3 editText = getEditText();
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

    public final dab w(int i) {
        int indexOf;
        int i2;
        dab dabVar = this.E0;
        ArrayList arrayList = this.D0;
        if (dabVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(dabVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            dab dabVar2 = (dab) arrayList.get(i2);
            lc1 lc1Var = this.O0;
            if (lc1Var != null) {
                long J = ((ic1) ((wbd) lc1Var).b).a.J();
                long G = ((ic1) ((wbd) this.O0).b).a.G();
                if (dabVar2.b > J) {
                    if (G > J && dabVar2.a >= G) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return dabVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        dab dabVar;
        if (this.G0) {
            dabVar = w(i);
        } else {
            dabVar = null;
        }
        if (dabVar == null) {
            return null;
        }
        CharSequence charSequence = dabVar.c;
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
        mc1 mc1Var = this;
        int i4 = i;
        ArrayList arrayList2 = mc1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            tu3 tu3Var = new tu3(mc1Var.getContext());
            tu3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            tu3Var.setBackgroundColor(0);
            tu3Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
            if (mc1Var.getTypeface() != null) {
                typeface = mc1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                tu3Var.setTypeface(typeface);
            }
            tu3Var.setTextSize(0, mc1Var.getTextSize());
            tu3Var.setBreakStrategy(0);
            if (mc1Var.getType() != 3) {
                tu3Var.setFrameColor(-16777216);
            }
            tu3Var.setHorizontallyScrolling(false);
            tu3Var.setMaxLines(3);
            int i6 = mc1Var.I0;
            if (i6 > 0) {
                tu3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (mc1Var.getWidth() / 2.0f) + mc1Var.getX();
            float height = (mc1Var.getHeight() / 2.0f) + mc1Var.getY();
            float scaleX = mc1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                dab dabVar = (dab) arrayList2.get(i7);
                CharSequence charSequence2 = dabVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (dabVar.b > dabVar.a) {
                        tu3Var.setText(charSequence);
                        int i8 = mc1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        tu3Var.measure(i3, i5);
                        int measuredWidth = tu3Var.getMeasuredWidth() + 1;
                        int measuredHeight = tu3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            dhc dhcVar = new dhc();
                            dhcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            dhcVar.V = dabVar.a;
                            dhcVar.W = dabVar.b;
                            int[] iArr2 = dabVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            dhcVar.X = iArr;
                            dhcVar.j = charSequence;
                            dhcVar.b = (byte) mc1Var.getType();
                            dhcVar.l = mc1Var.getSwatch().a;
                            dhcVar.m = mc1Var.getTextSize();
                            dhcVar.n = mc1Var.getTypeface();
                            dhcVar.p = mc1Var.getAlign();
                            dhcVar.q = measuredWidth;
                            dhcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            dhcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            dhcVar.g = f9 / f10;
                            dhcVar.c = (f - (f6 / f2)) / f7;
                            dhcVar.d = (f3 - (f9 / f2)) / f10;
                            dhcVar.e = (float) ((-mc1Var.getRotation()) * 0.017453292519943295d);
                            dhcVar.y = f / f7;
                            dhcVar.z = f3 / f10;
                            dhcVar.w = f5 / f7;
                            dhcVar.x = f8 / f10;
                            dhcVar.v = scaleX;
                            arrayList.add(dhcVar);
                            i7++;
                            mc1Var = this;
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
                mc1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        kc1 kc1Var;
        int[] iArr;
        dab dabVar;
        boolean z;
        if (!this.G0 && (kc1Var = this.J0) != null && !this.s) {
            long j = kc1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    dabVar = (dab) arrayList.get(i);
                    if (j >= dabVar.a && j < dabVar.b) {
                        break;
                    }
                    i++;
                } else {
                    dabVar = null;
                    break;
                }
            }
            jc1 jc1Var = this.K0;
            if (jc1Var != null) {
                if (dabVar == null) {
                    gab gabVar = (gab) ((tg0) jc1Var).b;
                    if (gabVar.o && !gabVar.h && !gabVar.e(gab.a(j))) {
                        gabVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (dabVar == null || (str = dabVar.c) == null) ? "" : "";
            if (dabVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = dabVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            tu3 editText = getEditText();
            if (dabVar != null) {
                iArr = dabVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().A(j);
        }
    }
}
