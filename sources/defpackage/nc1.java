package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class nc1 extends ppb {
    public final ArrayList D0;
    public kbb E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public lc1 J0;
    public kc1 K0;
    public ngc L0;
    public ngc M0;
    public final p1 N0;
    public mc1 O0;
    public float P0;

    public nc1(Context context, PointF pointF, int i, fkb fkbVar) {
        super(context, pointF, i, "", fkbVar, 3);
        this.D0 = new ArrayList();
        this.N0 = new p1(this, (byte) 14);
        this.P0 = -1.0f;
        getEditText().setMaxLines(3);
        getEditText().setTallFrame(true);
        getEditText().addTextChangedListener(new b7(this, (byte) 4));
    }

    public static void v(wu3 wu3Var, int i) {
        if (i == 3) {
            float textSize = wu3Var.getTextSize();
            wu3Var.setShadowLayer(Math.max(1.0f, 0.09f * textSize), 0.0f, textSize * 0.025f, Integer.MIN_VALUE);
            return;
        }
        wu3Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public float getLineWidth() {
        return (this.I0 - getEditText().getPaddingLeft()) - getEditText().getPaddingRight();
    }

    public ArrayList<kbb> getSegments() {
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
            ngc ngcVar = this.L0;
            if (ngcVar != null) {
                ngcVar.a(Boolean.TRUE);
            }
        }
        super.q();
    }

    @Override
    public final void r() {
        super.r();
        if (this.G0) {
            this.G0 = false;
            ngc ngcVar = this.L0;
            if (ngcVar != null) {
                ngcVar.a(Boolean.FALSE);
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

    public void setOnEditing(ngc ngcVar) {
        this.L0 = ngcVar;
    }

    public void setOnSeek(ngc ngcVar) {
        this.M0 = ngcVar;
    }

    public void setPendingProvider(kc1 kc1Var) {
        this.K0 = kc1Var;
    }

    public void setPositionProvider(lc1 lc1Var) {
        this.J0 = lc1Var;
    }

    public void setRangeProvider(mc1 mc1Var) {
        this.O0 = mc1Var;
    }

    public void setSegments(ArrayList<kbb> arrayList) {
        ArrayList<kbb> arrayList2 = this.D0;
        if (arrayList != arrayList2) {
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        kbb kbbVar = this.E0;
        if (kbbVar != null && !arrayList2.contains(kbbVar) && !this.G0) {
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
        wu3 editText = getEditText();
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

    public final kbb w(int i) {
        int indexOf;
        int i2;
        kbb kbbVar = this.E0;
        ArrayList arrayList = this.D0;
        if (kbbVar == null) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(kbbVar);
        }
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            kbb kbbVar2 = (kbb) arrayList.get(i2);
            mc1 mc1Var = this.O0;
            if (mc1Var != null) {
                long E = ((ic1) ((pdd) mc1Var).b).a.E();
                long D = ((ic1) ((pdd) this.O0).b).a.D();
                if (kbbVar2.b > E) {
                    if (D > E && kbbVar2.a >= D) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return kbbVar2;
        }
        return null;
    }

    public final CharSequence x(int i) {
        kbb kbbVar;
        if (this.G0) {
            kbbVar = w(i);
        } else {
            kbbVar = null;
        }
        if (kbbVar == null) {
            return null;
        }
        CharSequence charSequence = kbbVar.c;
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
        nc1 nc1Var = this;
        int i4 = i;
        ArrayList arrayList2 = nc1Var.D0;
        if (!arrayList2.isEmpty() && i4 > 0 && i2 > 0) {
            wu3 wu3Var = new wu3(nc1Var.getContext());
            wu3Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            int i5 = 0;
            wu3Var.setBackgroundColor(0);
            wu3Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
            if (nc1Var.getTypeface() != null) {
                typeface = nc1Var.getTypeface().b();
            } else {
                typeface = null;
            }
            if (typeface != null) {
                wu3Var.setTypeface(typeface);
            }
            wu3Var.setTextSize(0, nc1Var.getTextSize());
            wu3Var.setBreakStrategy(0);
            if (nc1Var.getType() != 3) {
                wu3Var.setFrameColor(-16777216);
            }
            wu3Var.setHorizontallyScrolling(false);
            wu3Var.setMaxLines(3);
            int i6 = nc1Var.I0;
            if (i6 > 0) {
                wu3Var.setMaxWidth(i6);
            }
            float f4 = 2.0f;
            float width = (nc1Var.getWidth() / 2.0f) + nc1Var.getX();
            float height = (nc1Var.getHeight() / 2.0f) + nc1Var.getY();
            float scaleX = nc1Var.getScaleX();
            int i7 = 0;
            while (i7 < arrayList2.size()) {
                kbb kbbVar = (kbb) arrayList2.get(i7);
                CharSequence charSequence2 = kbbVar.c;
                if (charSequence2 == null) {
                    charSequence = "";
                } else {
                    charSequence = charSequence2.toString();
                }
                if (!charSequence.trim().isEmpty()) {
                    f = width;
                    if (kbbVar.b > kbbVar.a) {
                        wu3Var.setText(charSequence);
                        int i8 = nc1Var.I0;
                        if (i8 > 0) {
                            i3 = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
                        } else {
                            i3 = i5;
                        }
                        wu3Var.measure(i3, i5);
                        int measuredWidth = wu3Var.getMeasuredWidth() + 1;
                        int measuredHeight = wu3Var.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            lic licVar = new lic();
                            licVar.a = (byte) 11;
                            f2 = f4;
                            f3 = height;
                            licVar.V = kbbVar.a;
                            licVar.W = kbbVar.b;
                            int[] iArr2 = kbbVar.d;
                            if (iArr2 == null) {
                                iArr = null;
                            } else {
                                iArr = (int[]) iArr2.clone();
                            }
                            licVar.X = iArr;
                            licVar.j = charSequence;
                            licVar.b = (byte) nc1Var.getType();
                            licVar.l = nc1Var.getSwatch().a;
                            licVar.m = nc1Var.getTextSize();
                            licVar.n = nc1Var.getTypeface();
                            licVar.p = nc1Var.getAlign();
                            licVar.q = measuredWidth;
                            licVar.r = measuredHeight;
                            float f5 = measuredWidth;
                            float f6 = f5 * scaleX;
                            float f7 = i4;
                            licVar.f = f6 / f7;
                            float f8 = measuredHeight;
                            float f9 = f8 * scaleX;
                            float f10 = i2;
                            licVar.g = f9 / f10;
                            licVar.c = (f - (f6 / f2)) / f7;
                            licVar.d = (f3 - (f9 / f2)) / f10;
                            licVar.e = (float) ((-nc1Var.getRotation()) * 0.017453292519943295d);
                            licVar.y = f / f7;
                            licVar.z = f3 / f10;
                            licVar.w = f5 / f7;
                            licVar.x = f8 / f10;
                            licVar.v = scaleX;
                            arrayList.add(licVar);
                            i7++;
                            nc1Var = this;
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
                nc1Var = this;
                i4 = i;
                f4 = f2;
                width = f;
                height = f3;
                i5 = 0;
            }
        }
    }

    public final void z() {
        lc1 lc1Var;
        int[] iArr;
        kbb kbbVar;
        boolean z;
        if (!this.G0 && (lc1Var = this.J0) != null && !this.s) {
            long j = lc1Var.get();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.D0;
                iArr = null;
                if (i < arrayList.size()) {
                    kbbVar = (kbb) arrayList.get(i);
                    if (j >= kbbVar.a && j < kbbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    kbbVar = null;
                    break;
                }
            }
            kc1 kc1Var = this.K0;
            if (kc1Var != null) {
                if (kbbVar == null) {
                    nbb nbbVar = (nbb) ((tg0) kc1Var).b;
                    if (nbbVar.o && !nbbVar.h && !nbbVar.e(nbb.a(j))) {
                        nbbVar.f();
                        z = true;
                        setLoading(z);
                    }
                }
                z = false;
                setLoading(z);
            }
            String str = (kbbVar == null || (str = kbbVar.c) == null) ? "" : "";
            if (kbbVar != this.E0 || !TextUtils.equals(str, getText())) {
                this.E0 = kbbVar;
                this.H0 = true;
                setText(str);
                this.H0 = false;
            }
            wu3 editText = getEditText();
            if (kbbVar != null) {
                iArr = kbbVar.d;
            }
            editText.setSpokenWords(iArr);
            getEditText().A(j);
        }
    }
}
