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
public final class gua extends FrameLayout implements evb {
    public final hvb a;
    public final vn b;
    public final vn c;
    public final vn d;
    public final a01 e;
    public int f;
    public int h;
    public fkc n;
    public fua r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public gua(Context context, hvb hvbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = hvbVar;
        vn vnVar = new vn(context, true, true, true);
        this.b = vnVar;
        j63 j63Var = j63.h;
        vnVar.b(0.3f, 220L, j63Var);
        vnVar.setTextSize(pl.M(13.0f));
        int i = lvb.y6;
        jwb.U(vnVar, i, hvbVar);
        vnVar.setGravity(3);
        vnVar.setEmojiCacheType(19);
        vnVar.setEmojiColor(-1);
        vnVar.setImportantForAccessibility(2);
        addView(vnVar, j0f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vn vnVar2 = new vn(context, false, true, true);
        this.c = vnVar2;
        vnVar2.b(0.3f, 220L, j63Var);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setGravity(17);
        jwb.U(vnVar2, lvb.I6, hvbVar);
        vnVar2.setEmojiColor(-1);
        vnVar2.setEmojiCacheType(19);
        vnVar2.setImportantForAccessibility(2);
        addView(vnVar2, j0f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vn vnVar3 = new vn(context, true, true, true);
        this.d = vnVar3;
        vnVar3.b(0.3f, 220L, j63Var);
        vnVar3.setTextSize(pl.M(13.0f));
        vnVar3.setGravity(5);
        vnVar3.setTextColor(lvb.v0(i, hvbVar));
        vnVar3.setEmojiColor(-1);
        vnVar3.setEmojiCacheType(19);
        vnVar3.setImportantForAccessibility(2);
        addView(vnVar3, j0f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        a01 a01Var = new a01(context, false, hvbVar, (byte) 2);
        this.e = a01Var;
        a01Var.setReportChanges(true);
        a01Var.setDelegate(new e59(this, (byte) 15));
        addView(a01Var, j0f.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        fua fuaVar = this.r;
        if (fuaVar.c != null) {
            int i3 = 1;
            while (true) {
                fua fuaVar2 = this.r;
                int[] iArr = fuaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * fuaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    fuaVar = fuaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - fuaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, fua fuaVar, fkc fkcVar) {
        this.f = i;
        this.r = fuaVar;
        this.n = fkcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        fua fuaVar = this.r;
        if (fuaVar != null && fuaVar.e != null) {
            vn vnVar = this.b;
            vnVar.a();
            vn vnVar2 = this.d;
            vnVar2.a();
            vn vnVar3 = this.c;
            vnVar3.a();
            vnVar3.c((CharSequence) this.r.e.g(0, Integer.valueOf(i)), z, true);
            vnVar.c((CharSequence) this.r.e.g(-1, Integer.valueOf(this.r.b())), z, true);
            vnVar2.c((CharSequence) this.r.e.g(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = lvb.I6;
            } else {
                i2 = lvb.y6;
            }
            vnVar2.c.v(lvb.v0(i2, this.a), z);
            vnVar2.invalidate();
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
                    ofFloat.addUpdateListener(new saa(this, (byte) 9));
                    this.y.addListener(new u7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (lvb.I.o()) {
                    pl.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                vnVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, pl.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - pl.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        vn vnVar;
        int i;
        try {
            fua fuaVar = this.r;
            if (fuaVar != null && (vnVar = this.d) != null) {
                if (this.f >= fuaVar.a()) {
                    i = lvb.I6;
                } else {
                    i = lvb.y6;
                }
                vnVar.c.v(lvb.v0(i, this.a), false);
                vnVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
