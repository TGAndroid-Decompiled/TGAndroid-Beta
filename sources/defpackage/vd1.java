package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class vd1 extends bub {
    public final ArrayList D0;
    public wfb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public td1 J0;
    public sd1 K0;
    public xkc L0;
    public xkc M0;
    public final p1 N0;
    public ud1 O0;
    public float P0;

    public vd1(Context context, PointF pointF, int i, rob robVar) {
        super(context, pointF, i, "", robVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(ww3 ww3Var, int i) {
        if (i == 3) {
            float textSize = ww3Var.getTextSize();
            ww3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        ww3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<wfb> getSegments() {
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
            xkc xkcVar = this.L0;
            if (xkcVar != null) {
                xkcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            xkc xkcVar = this.L0;
            if (xkcVar != null) {
                xkcVar.a(Boolean.FALSE);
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

    public void setOnEditing(xkc xkcVar) {
        this.L0 = xkcVar;
    }

    public void setOnSeek(xkc xkcVar) {
        this.M0 = xkcVar;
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

    public void setSegments(ArrayList<wfb> arrayList) {
        ArrayList<wfb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        wfb wfbVar = this.E0;
        if (wfbVar != null && !arrayList2.contains(wfbVar) && !this.G0) {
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
        ww3 editText = getEditText();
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

    public final wfb w(int i) {
        int indexOf;
        int i2;
        wfb wfbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (wfbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(wfbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            wfb wfbVar2 = (wfb) arrayList.get(i2);
            ud1 ud1Var = this.O0;
            if (ud1Var != null) {
                long M = ((qd1) ((xhd) ud1Var).a).a.M();
                long J = ((qd1) ((xhd) this.O0).a).a.J();
                if (wfbVar2.b > M) {
                    if (J > M && wfbVar2.a >= J) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return wfbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        wfb wfbVar;
        if (this.G0) {
            wfbVar = w(i);
        } else {
            wfbVar = null;
        }
        if (wfbVar == null) {
            return null;
        }
        CharSequence charSequence = wfbVar.c;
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
            ww3 ww3Var = new ww3(vd1Var.getContext());
            ww3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            ww3Var.setBackgroundColor(0);
            ww3Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
            if (vd1Var.getTypeface() != null) {
                typeface = vd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                ww3Var.setTypeface(typeface);
            }
            ww3Var.setTextSize(0, vd1Var.getTextSize());
            ww3Var.setBreakStrategy(0);
            if (vd1Var.getType() != 3) {
                ww3Var.setFrameColor(-16777216);
            }
            ww3Var.setHorizontallyScrolling(false);
            ww3Var.setMaxLines(3);
            int i6 = vd1Var.I0;
            if (i6 > 0) {
                ww3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (vd1Var.getWidth() / 2.0f) + vd1Var.getX();
            float height = (vd1Var.getHeight() / 2.0f) + vd1Var.getY();
            float scaleX = vd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                wfb wfbVar = (wfb) arrayList2.get(i7);
                CharSequence charSequence2 = wfbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (wfbVar.b > wfbVar.a) {
                        ww3Var.setText(charSequence);
                        int i8 = vd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        ww3Var.measure(i3, i5);
                        int measuredWidth = ww3Var.getMeasuredWidth() + 1;
                        int measuredHeight = ww3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            umc umcVar = new umc();
                            umcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            umcVar.V = wfbVar.a;
                            umcVar.W = wfbVar.b;
                            int[] iArr2 = wfbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            umcVar.X = iArr;
                            umcVar.j = charSequence;
                            umcVar.b = (byte) vd1Var.getType();
                            umcVar.l = vd1Var.getSwatch().a;
                            umcVar.m = vd1Var.getTextSize();
                            umcVar.n = vd1Var.getTypeface();
                            umcVar.p = vd1Var.getAlign();
                            umcVar.q = measuredWidth;
                            umcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            umcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            umcVar.g = f9 / f10;
                            umcVar.c = (f - (f6 / f2)) / f7;
                            umcVar.d = (f3 - (f9 / f2)) / f10;
                            umcVar.e = (float) ((-vd1Var.getRotation()) * 0.017453292519943295d);
                            umcVar.y = f / f7;
                            umcVar.z = f3 / f10;
                            umcVar.w = f5 / f7;
                            umcVar.x = f8 / f10;
                            umcVar.v = scaleX;
                            arrayList.add(umcVar);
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
        wfb wfbVar;
        boolean z;
        if (!this.G0 && (td1Var = this.J0) != null && !this.s) {
            long j = td1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    wfbVar = (wfb) arrayList.get(i);
                    if (j >= wfbVar.a && j < wfbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    wfbVar = null;
                    break;
                }
            }
            sd1 sd1Var = this.K0;
            if (sd1Var != null) {
                if (wfbVar == null) {
                    zfb zfbVar = (zfb) ((mh0) sd1Var).b;
                    if (zfbVar.o && !zfbVar.h && !zfbVar.e(zfb.a(j))) {
                        zfbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (wfbVar == null || (str = wfbVar.c) == null) ? "" : "";
            if (wfbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = wfbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            ww3 editText = getEditText();
            if (wfbVar != null) {
                iArr = wfbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
