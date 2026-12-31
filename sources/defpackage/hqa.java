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
public final class hqa extends FrameLayout implements tue {
    public final wue a;
    public final xo b;
    public final xo c;
    public final xo d;
    public final i01 e;
    public int f;
    public int h;
    public yjf n;
    public gqa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public hqa(Context context, wue wueVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = wueVar;
        xo xoVar = new xo(context, true, true, true);
        this.b = xoVar;
        t43 t43Var = t43.h;
        xoVar.b(0.3f, 220L, t43Var);
        xoVar.setTextSize(pm.M(13.0f));
        int i = ave.s6;
        bwe.U(xoVar, i, wueVar);
        xoVar.setGravity(3);
        xoVar.setEmojiCacheType(19);
        xoVar.setEmojiColor(-1);
        xoVar.setImportantForAccessibility(2);
        addView(xoVar, g2i.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        xo xoVar2 = new xo(context, false, true, true);
        this.c = xoVar2;
        xoVar2.b(0.3f, 220L, t43Var);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setGravity(17);
        bwe.U(xoVar2, ave.C6, wueVar);
        xoVar2.setEmojiColor(-1);
        xoVar2.setEmojiCacheType(19);
        xoVar2.setImportantForAccessibility(2);
        addView(xoVar2, g2i.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        xo xoVar3 = new xo(context, true, true, true);
        this.d = xoVar3;
        xoVar3.b(0.3f, 220L, t43Var);
        xoVar3.setTextSize(pm.M(13.0f));
        xoVar3.setGravity(5);
        xoVar3.setTextColor(ave.u0(i, wueVar));
        xoVar3.setEmojiColor(-1);
        xoVar3.setEmojiCacheType(19);
        xoVar3.setImportantForAccessibility(2);
        addView(xoVar3, g2i.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        i01 i01Var = new i01(context, false, wueVar, (byte) 2);
        this.e = i01Var;
        i01Var.setReportChanges(true);
        i01Var.setDelegate(new m59(this, (byte) 15));
        addView(i01Var, g2i.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        gqa gqaVar = this.r;
        if (gqaVar.c != null) {
            int i3 = 1;
            while (true) {
                gqa gqaVar2 = this.r;
                int[] iArr = gqaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * gqaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    gqaVar = gqaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - gqaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, gqa gqaVar, yjf yjfVar) {
        this.f = i;
        this.r = gqaVar;
        this.n = yjfVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        gqa gqaVar = this.r;
        if (gqaVar != null && gqaVar.e != null) {
            xo xoVar = this.b;
            xoVar.a();
            xo xoVar2 = this.d;
            xoVar2.a();
            xo xoVar3 = this.c;
            xoVar3.a();
            xoVar3.c((CharSequence) this.r.e.h(0, Integer.valueOf(i)), z, true);
            xoVar.c((CharSequence) this.r.e.h(-1, Integer.valueOf(this.r.b())), z, true);
            xoVar2.c((CharSequence) this.r.e.h(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = ave.C6;
            } else {
                i2 = ave.s6;
            }
            xoVar2.c.v(ave.u0(i2, this.a), z);
            xoVar2.invalidate();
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
                    ofFloat.addUpdateListener(new f2a(this, (byte) 15));
                    this.y.addListener(new v7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (ave.I.o()) {
                    pm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                xoVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, pm.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - pm.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        xo xoVar;
        int i;
        try {
            gqa gqaVar = this.r;
            if (gqaVar != null && (xoVar = this.d) != null) {
                if (this.f >= gqaVar.a()) {
                    i = ave.C6;
                } else {
                    i = ave.s6;
                }
                xoVar.c.v(ave.u0(i, this.a), false);
                xoVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
