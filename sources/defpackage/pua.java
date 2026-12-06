package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class pua extends FrameLayout implements kvb {
    public final nvb a;
    public final ao b;
    public final ao c;
    public final ao d;
    public final f01 e;
    public int f;
    public int h;
    public mkc n;
    public oua r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public pua(Context context, nvb nvbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = nvbVar;
        ao aoVar = new ao(context, true, true, true);
        this.b = aoVar;
        n63 n63Var = n63.h;
        aoVar.b(0.3f, 220L, n63Var);
        aoVar.setTextSize(ul.M(13.0f));
        int i = svb.y6;
        qwb.U(aoVar, i, nvbVar);
        aoVar.setGravity(3);
        aoVar.setEmojiCacheType(19);
        aoVar.setEmojiColor(-1);
        aoVar.setImportantForAccessibility(2);
        addView(aoVar, n0f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ao aoVar2 = new ao(context, false, true, true);
        this.c = aoVar2;
        aoVar2.b(0.3f, 220L, n63Var);
        aoVar2.setTextSize(ul.M(13.0f));
        aoVar2.setGravity(17);
        qwb.U(aoVar2, svb.I6, nvbVar);
        aoVar2.setEmojiColor(-1);
        aoVar2.setEmojiCacheType(19);
        aoVar2.setImportantForAccessibility(2);
        addView(aoVar2, n0f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ao aoVar3 = new ao(context, true, true, true);
        this.d = aoVar3;
        aoVar3.b(0.3f, 220L, n63Var);
        aoVar3.setTextSize(ul.M(13.0f));
        aoVar3.setGravity(5);
        aoVar3.setTextColor(svb.w0(i, nvbVar));
        aoVar3.setEmojiColor(-1);
        aoVar3.setEmojiCacheType(19);
        aoVar3.setImportantForAccessibility(2);
        addView(aoVar3, n0f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        f01 f01Var = new f01(context, false, nvbVar, (byte) 2);
        this.e = f01Var;
        f01Var.setReportChanges(true);
        f01Var.setDelegate(new n59(this, (byte) 15));
        addView(f01Var, n0f.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
    }

    public static int[] a(int[] iArr, int i) {
        boolean z = false;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 <= i) {
                i2++;
                if (i3 == i) {
                    z = true;
                }
            }
        }
        if (!z) {
            i2++;
        }
        if (i2 == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i2];
        int i4 = 0;
        for (int i5 : iArr) {
            if (i5 <= i) {
                iArr2[i4] = i5;
                i4++;
            }
        }
        if (!z) {
            iArr2[i4] = i;
        }
        return iArr2;
    }

    public final float b(int i) {
        int i2;
        oua ouaVar = this.r;
        if (ouaVar.c != null) {
            int i3 = 1;
            while (true) {
                oua ouaVar2 = this.r;
                int[] iArr = ouaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * ouaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    ouaVar = ouaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - ouaVar.b()) / (this.r.a() - this.r.b()));
    }

    public final int c(int i) {
        if (this.r.c != null) {
            int i2 = 1;
            while (true) {
                int[] iArr = this.r.c;
                if (i2 >= iArr.length) {
                    break;
                }
                int i3 = i2 - 1;
                int i4 = iArr[i3];
                int i5 = iArr[i2];
                if (i >= i4 && i <= i5) {
                    return i3;
                }
                i2++;
            }
        }
        return i;
    }

    public final void d(int i, oua ouaVar, mkc mkcVar) {
        this.f = i;
        this.r = ouaVar;
        this.n = mkcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        oua ouaVar = this.r;
        if (ouaVar != null && ouaVar.e != null) {
            ao aoVar = this.b;
            aoVar.a();
            ao aoVar2 = this.d;
            aoVar2.a();
            ao aoVar3 = this.c;
            aoVar3.a();
            aoVar3.c((CharSequence) this.r.e.f(0, Integer.valueOf(i)), z, true);
            aoVar.c((CharSequence) this.r.e.f(-1, Integer.valueOf(this.r.b())), z, true);
            aoVar2.c((CharSequence) this.r.e.f(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = svb.I6;
            } else {
                i2 = svb.y6;
            }
            aoVar2.c.v(svb.w0(i2, this.a), z);
            aoVar2.invalidate();
            if (i >= this.r.a()) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (Math.abs(this.x - f) >= 0.01f) {
                ValueAnimator valueAnimator = this.y;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.y = null;
                }
                this.x = f;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, f);
                    this.y = ofFloat;
                    ofFloat.addUpdateListener(new dba(this, (byte) 9));
                    this.y.addListener(new v7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (svb.I.o()) {
                    ul.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                aoVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, ul.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - ul.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
        }
    }

    public void setLabel(CharSequence charSequence) {
        this.s = charSequence;
    }

    public void setMinValueAllowed(int i) {
        this.h = i;
        if (this.f < i) {
            this.f = i;
        }
        if (this.r == null) {
            return;
        }
        this.e.setMinProgress(b(i));
        e(this.f, false);
        invalidate();
    }

    @Override
    public final void updateColors() {
        ao aoVar;
        int i;
        try {
            oua ouaVar = this.r;
            if (ouaVar != null && (aoVar = this.d) != null) {
                if (this.f >= ouaVar.a()) {
                    i = svb.I6;
                } else {
                    i = svb.y6;
                }
                aoVar.c.v(svb.w0(i, this.a), false);
                aoVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
