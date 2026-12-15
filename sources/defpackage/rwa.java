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
public final class rwa extends FrameLayout implements vxb {
    public final yxb a;
    public final jo b;
    public final jo c;
    public final jo d;
    public final k01 e;
    public int f;
    public int h;
    public xmc n;
    public qwa r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public rwa(Context context, yxb yxbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = yxbVar;
        jo joVar = new jo(context, true, true, true);
        this.b = joVar;
        f73 f73Var = f73.h;
        joVar.b(0.3f, 220L, f73Var);
        joVar.setTextSize(bm.M(13.0f));
        int i = cyb.s6;
        ezb.U(joVar, i, yxbVar);
        joVar.setGravity(3);
        joVar.setEmojiCacheType(19);
        joVar.setEmojiColor(-1);
        joVar.setImportantForAccessibility(2);
        addView(joVar, h3f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        jo joVar2 = new jo(context, false, true, true);
        this.c = joVar2;
        joVar2.b(0.3f, 220L, f73Var);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setGravity(17);
        ezb.U(joVar2, cyb.C6, yxbVar);
        joVar2.setEmojiColor(-1);
        joVar2.setEmojiCacheType(19);
        joVar2.setImportantForAccessibility(2);
        addView(joVar2, h3f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        jo joVar3 = new jo(context, true, true, true);
        this.d = joVar3;
        joVar3.b(0.3f, 220L, f73Var);
        joVar3.setTextSize(bm.M(13.0f));
        joVar3.setGravity(5);
        joVar3.setTextColor(cyb.u0(i, yxbVar));
        joVar3.setEmojiColor(-1);
        joVar3.setEmojiCacheType(19);
        joVar3.setImportantForAccessibility(2);
        addView(joVar3, h3f.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        k01 k01Var = new k01(context, false, yxbVar, (byte) 2);
        this.e = k01Var;
        k01Var.setReportChanges(true);
        k01Var.setDelegate(new zz8(this, (byte) 14));
        addView(k01Var, h3f.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        qwa qwaVar = this.r;
        if (qwaVar.c != null) {
            int i3 = 1;
            while (true) {
                qwa qwaVar2 = this.r;
                int[] iArr = qwaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * qwaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    qwaVar = qwaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - qwaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, qwa qwaVar, xmc xmcVar) {
        this.f = i;
        this.r = qwaVar;
        this.n = xmcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        qwa qwaVar = this.r;
        if (qwaVar != null && qwaVar.e != null) {
            jo joVar = this.b;
            joVar.a();
            jo joVar2 = this.d;
            joVar2.a();
            jo joVar3 = this.c;
            joVar3.a();
            joVar3.c((CharSequence) this.r.e.f(0, Integer.valueOf(i)), z, true);
            joVar.c((CharSequence) this.r.e.f(-1, Integer.valueOf(this.r.b())), z, true);
            joVar2.c((CharSequence) this.r.e.f(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = cyb.C6;
            } else {
                i2 = cyb.s6;
            }
            joVar2.c.v(cyb.u0(i2, this.a), z);
            joVar2.invalidate();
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
                    ofFloat.addUpdateListener(new daa(this, (byte) 12));
                    this.y.addListener(new v7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (cyb.I.o()) {
                    bm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                joVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, bm.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - bm.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        jo joVar;
        int i;
        try {
            qwa qwaVar = this.r;
            if (qwaVar != null && (joVar = this.d) != null) {
                if (this.f >= qwaVar.a()) {
                    i = cyb.C6;
                } else {
                    i = cyb.s6;
                }
                joVar.c.v(cyb.u0(i, this.a), false);
                joVar.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
