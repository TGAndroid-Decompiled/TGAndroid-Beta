package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ae1 extends tge {
    public final ArrayList G0;
    public wfb H0;
    public boolean I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public yd1 M0;
    public xd1 N0;
    public d8f O0;
    public d8f P0;
    public final o1 Q0;
    public zd1 R0;
    public float S0;

    public ae1(Context context, PointF pointF, int i, nob nobVar) {
        super(context, pointF, i, "", nobVar, 3);
        this.G0 = new ArrayList();
        this.Q0 = new o1(this, (byte) 16);
        this.S0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new u(this, (byte) 7));
    }

    public static void v(ay3 ay3Var, int i) {
        if (i == 3) {
            float textSize = ay3Var.getTextSize();
            ay3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        ay3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.L0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<wfb> getSegments() {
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
            d8f d8fVar = this.O0;
            if (d8fVar != null) {
                d8fVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.J0) {
            this.J0 = false;
            d8f d8fVar = this.O0;
            if (d8fVar != null) {
                d8fVar.a(Boolean.FALSE);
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

    public void setOnEditing(d8f d8fVar) {
        this.O0 = d8fVar;
    }

    public void setOnSeek(d8f d8fVar) {
        this.P0 = d8fVar;
    }

    public void setPendingProvider(xd1 xd1Var) {
        this.N0 = xd1Var;
    }

    public void setPositionProvider(yd1 yd1Var) {
        this.M0 = yd1Var;
    }

    public void setRangeProvider(zd1 zd1Var) {
        this.R0 = zd1Var;
    }

    public void setSegments(ArrayList<wfb> arrayList) {
        ArrayList<wfb> arrayList2 = this.G0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        wfb wfbVar = this.H0;
        if (wfbVar != null && !arrayList2.contains(wfbVar) && !this.J0) {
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
        ay3 editText = getEditText();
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

    public final wfb w(int i) {
        int indexOf;
        int i2;
        wfb wfbVar = this.H0;
        ArrayList arrayList = this.G0;
        if (wfbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(wfbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            wfb wfbVar2 = (wfb) arrayList.get(i2);
            zd1 zd1Var = this.R0;
            if (zd1Var != null) {
                long E0 = ((vd1) ((i75) zd1Var).b).a.E0();
                long g0 = ((vd1) ((i75) this.R0).b).a.g0();
                if (wfbVar2.b > E0) {
                    if (g0 > E0 && wfbVar2.a >= g0) {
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
        if (this.J0) {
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
        ae1 ae1Var = this;
        int i4 = i;
        ArrayList arrayList2 = ae1Var.G0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            ay3 ay3Var = new ay3(ae1Var.getContext());
            ay3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            ay3Var.setBackgroundColor(0);
            ay3Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
            if (ae1Var.getTypeface() != null) {
                typeface = ae1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                ay3Var.setTypeface(typeface);
            }
            ay3Var.setTextSize(0, ae1Var.getTextSize());
            ay3Var.setBreakStrategy(0);
            if (ae1Var.getType() != 3) {
                ay3Var.setFrameColor(-16777216);
            }
            ay3Var.setHorizontallyScrolling(false);
            ay3Var.setMaxLines(3);
            int i6 = ae1Var.L0;
            if (i6 > 0) {
                ay3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (ae1Var.getWidth() / 2.0f) + ae1Var.getX();
            float height = (ae1Var.getHeight() / 2.0f) + ae1Var.getY();
            float scaleX = ae1Var.getScaleX();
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
                        ay3Var.setText(charSequence);
                        int i8 = ae1Var.L0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        ay3Var.measure(i3, i5);
                        int measuredWidth = ay3Var.getMeasuredWidth() + 1;
                        int measuredHeight = ay3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            baf bafVar = new baf();
                            bafVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            bafVar.V = wfbVar.a;
                            bafVar.W = wfbVar.b;
                            int[] iArr2 = wfbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            bafVar.X = iArr;
                            bafVar.j = charSequence;
                            bafVar.b = (byte) ae1Var.getType();
                            bafVar.l = ae1Var.getSwatch().a;
                            bafVar.m = ae1Var.getTextSize();
                            bafVar.n = ae1Var.getTypeface();
                            bafVar.p = ae1Var.getAlign();
                            bafVar.q = measuredWidth;
                            bafVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            bafVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            bafVar.g = f9 / f10;
                            bafVar.c = (f - (f6 / f2)) / f7;
                            bafVar.d = (f3 - (f9 / f2)) / f10;
                            bafVar.e = (float) ((-ae1Var.getRotation()) * 0.017453292519943295d);
                            bafVar.y = f / f7;
                            bafVar.z = f3 / f10;
                            bafVar.w = f5 / f7;
                            bafVar.x = f8 / f10;
                            bafVar.v = scaleX;
                            arrayList.add(bafVar);
                            i7++;
                            ae1Var = this;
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
                ae1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        yd1 yd1Var;
        int[] iArr;
        wfb wfbVar;
        boolean z;
        if (!this.J0 && (yd1Var = this.M0) != null && !this.s) {
            long j = yd1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.G0;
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
            xd1 xd1Var = this.N0;
            if (xd1Var != null) {
                if (wfbVar == null && ((zfb) ((ld1) xd1Var).b).m(j)) {
                    z = true;
                } else {
                    z = false;
                }
                setLoading(z);
            }
            String str = (wfbVar == null || (str = wfbVar.c) == null) ? "" : "";
            if (wfbVar != this.H0 || !TextUtils.equals(str, getText())) {
                this.H0 = wfbVar;
                this.K0 = true;
                setText(str);
                this.K0 = false;
            }
            ay3 editText = getEditText();
            if (wfbVar != null) {
                iArr = wfbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
