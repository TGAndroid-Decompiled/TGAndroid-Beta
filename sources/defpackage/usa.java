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
public final class usa extends FrameLayout implements ptb {
    public final stb a;
    public final un b;
    public final un c;
    public final un d;
    public final zz0 e;
    public int f;
    public int h;
    public qic n;
    public tsa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public usa(Context context, stb stbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = stbVar;
        un unVar = new un(context, true, true, true);
        this.b = unVar;
        j63 j63Var = j63.h;
        unVar.b(0.3f, 220L, j63Var);
        unVar.setTextSize(ol.M(13.0f));
        int i = xtb.y6;
        vub.U(unVar, i, stbVar);
        unVar.setGravity(3);
        unVar.setEmojiCacheType(19);
        unVar.setEmojiColor(-1);
        unVar.setImportantForAccessibility(2);
        addView(unVar, tye.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        un unVar2 = new un(context, false, true, true);
        this.c = unVar2;
        unVar2.b(0.3f, 220L, j63Var);
        unVar2.setTextSize(ol.M(13.0f));
        unVar2.setGravity(17);
        vub.U(unVar2, xtb.I6, stbVar);
        unVar2.setEmojiColor(-1);
        unVar2.setEmojiCacheType(19);
        unVar2.setImportantForAccessibility(2);
        addView(unVar2, tye.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        un unVar3 = new un(context, true, true, true);
        this.d = unVar3;
        unVar3.b(0.3f, 220L, j63Var);
        unVar3.setTextSize(ol.M(13.0f));
        unVar3.setGravity(5);
        unVar3.setTextColor(xtb.v0(i, stbVar));
        unVar3.setEmojiColor(-1);
        unVar3.setEmojiCacheType(19);
        unVar3.setImportantForAccessibility(2);
        addView(unVar3, tye.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        zz0 zz0Var = new zz0(context, false, stbVar, (byte) 2);
        this.e = zz0Var;
        zz0Var.setReportChanges(true);
        zz0Var.setDelegate(new gw8(this, (byte) 15));
        addView(zz0Var, tye.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        tsa tsaVar = this.r;
        if (tsaVar.c != null) {
            int i3 = 1;
            while (true) {
                tsa tsaVar2 = this.r;
                int[] iArr = tsaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * tsaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    tsaVar = tsaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - tsaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, tsa tsaVar, qic qicVar) {
        this.f = i;
        this.r = tsaVar;
        this.n = qicVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        tsa tsaVar = this.r;
        if (tsaVar != null && tsaVar.e != null) {
            un unVar = this.b;
            unVar.a();
            un unVar2 = this.d;
            unVar2.a();
            un unVar3 = this.c;
            unVar3.a();
            unVar3.c((CharSequence) this.r.e.g(0, Integer.valueOf(i)), z, true);
            unVar.c((CharSequence) this.r.e.g(-1, Integer.valueOf(this.r.b())), z, true);
            unVar2.c((CharSequence) this.r.e.g(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = xtb.I6;
            } else {
                i2 = xtb.y6;
            }
            unVar2.c.v(xtb.v0(i2, this.a), z);
            unVar2.invalidate();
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
                    ofFloat.addUpdateListener(new dja(this, (byte) 5));
                    this.y.addListener(new t7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (xtb.I.o()) {
                    ol.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                unVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, ol.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - ol.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        un unVar;
        int i;
        try {
            tsa tsaVar = this.r;
            if (tsaVar != null && (unVar = this.d) != null) {
                if (this.f >= tsaVar.a()) {
                    i = xtb.I6;
                } else {
                    i = xtb.y6;
                }
                unVar.c.v(xtb.v0(i, this.a), false);
                unVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
