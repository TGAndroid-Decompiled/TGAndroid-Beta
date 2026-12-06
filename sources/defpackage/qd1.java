package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class qd1 extends ktb {
    public final ArrayList D0;
    public gfb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public od1 J0;
    public nd1 K0;
    public mkc L0;
    public mkc M0;
    public final p1 N0;
    public pd1 O0;
    public float P0;

    public qd1(Context context, PointF pointF, int i, znb znbVar) {
        super(context, pointF, i, "", znbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 15);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new d7(this, (byte) 4));
    }

    public static void v(uw3 uw3Var, int i) {
        if (i == 3) {
            float textSize = uw3Var.getTextSize();
            uw3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        uw3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<gfb> getSegments() {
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
            mkc mkcVar = this.L0;
            if (mkcVar != null) {
                mkcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            mkc mkcVar = this.L0;
            if (mkcVar != null) {
                mkcVar.a(Boolean.FALSE);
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

    public void setOnEditing(mkc mkcVar) {
        this.L0 = mkcVar;
    }

    public void setOnSeek(mkc mkcVar) {
        this.M0 = mkcVar;
    }

    public void setPendingProvider(nd1 nd1Var) {
        this.K0 = nd1Var;
    }

    public void setPositionProvider(od1 od1Var) {
        this.J0 = od1Var;
    }

    public void setRangeProvider(pd1 pd1Var) {
        this.O0 = pd1Var;
    }

    public void setSegments(ArrayList<gfb> arrayList) {
        ArrayList<gfb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        gfb gfbVar = this.E0;
        if (gfbVar != null && !arrayList2.contains(gfbVar) && !this.G0) {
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
        uw3 editText = getEditText();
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

    public final gfb w(int i) {
        int indexOf;
        int i2;
        gfb gfbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (gfbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(gfbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            gfb gfbVar2 = (gfb) arrayList.get(i2);
            pd1 pd1Var = this.O0;
            if (pd1Var != null) {
                long M = ((ld1) ((in6) pd1Var).a).a.M();
                long G = ((ld1) ((in6) this.O0).a).a.G();
                if (gfbVar2.b > M) {
                    if (G > M && gfbVar2.a >= G) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return gfbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        gfb gfbVar;
        if (this.G0) {
            gfbVar = w(i);
        } else {
            gfbVar = null;
        }
        if (gfbVar == null) {
            return null;
        }
        CharSequence charSequence = gfbVar.c;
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
        qd1 qd1Var = this;
        int i4 = i;
        ArrayList arrayList2 = qd1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            uw3 uw3Var = new uw3(qd1Var.getContext());
            uw3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            uw3Var.setBackgroundColor(0);
            uw3Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
            if (qd1Var.getTypeface() != null) {
                typeface = qd1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                uw3Var.setTypeface(typeface);
            }
            uw3Var.setTextSize(0, qd1Var.getTextSize());
            uw3Var.setBreakStrategy(0);
            if (qd1Var.getType() != 3) {
                uw3Var.setFrameColor(-16777216);
            }
            uw3Var.setHorizontallyScrolling(false);
            uw3Var.setMaxLines(3);
            int i6 = qd1Var.I0;
            if (i6 > 0) {
                uw3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (qd1Var.getWidth() / 2.0f) + qd1Var.getX();
            float height = (qd1Var.getHeight() / 2.0f) + qd1Var.getY();
            float scaleX = qd1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                gfb gfbVar = (gfb) arrayList2.get(i7);
                CharSequence charSequence2 = gfbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (gfbVar.b > gfbVar.a) {
                        uw3Var.setText(charSequence);
                        int i8 = qd1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        uw3Var.measure(i3, i5);
                        int measuredWidth = uw3Var.getMeasuredWidth() + 1;
                        int measuredHeight = uw3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            jmc jmcVar = new jmc();
                            jmcVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            jmcVar.V = gfbVar.a;
                            jmcVar.W = gfbVar.b;
                            int[] iArr2 = gfbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            jmcVar.X = iArr;
                            jmcVar.j = charSequence;
                            jmcVar.b = (byte) qd1Var.getType();
                            jmcVar.l = qd1Var.getSwatch().a;
                            jmcVar.m = qd1Var.getTextSize();
                            jmcVar.n = qd1Var.getTypeface();
                            jmcVar.p = qd1Var.getAlign();
                            jmcVar.q = measuredWidth;
                            jmcVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            jmcVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            jmcVar.g = f9 / f10;
                            jmcVar.c = (f - (f6 / f2)) / f7;
                            jmcVar.d = (f3 - (f9 / f2)) / f10;
                            jmcVar.e = (float) ((-qd1Var.getRotation()) * 0.017453292519943295d);
                            jmcVar.y = f / f7;
                            jmcVar.z = f3 / f10;
                            jmcVar.w = f5 / f7;
                            jmcVar.x = f8 / f10;
                            jmcVar.v = scaleX;
                            arrayList.add(jmcVar);
                            i7++;
                            qd1Var = this;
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
                qd1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        od1 od1Var;
        int[] iArr;
        gfb gfbVar;
        boolean z;
        if (!this.G0 && (od1Var = this.J0) != null && !this.s) {
            long j = od1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    gfbVar = (gfb) arrayList.get(i);
                    if (j >= gfbVar.a && j < gfbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    gfbVar = null;
                    break;
                }
            }
            nd1 nd1Var = this.K0;
            if (nd1Var != null) {
                if (gfbVar == null) {
                    jfb jfbVar = (jfb) ((wh0) nd1Var).b;
                    if (jfbVar.o && !jfbVar.h && !jfbVar.e(jfb.a(j))) {
                        jfbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (gfbVar == null || (str = gfbVar.c) == null) ? "" : "";
            if (gfbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = gfbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            uw3 editText = getEditText();
            if (gfbVar != null) {
                iArr = gfbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().B(j);
        }
    }
}
