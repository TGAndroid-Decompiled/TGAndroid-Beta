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
public final class eva extends FrameLayout implements tie {
    public final wie a;
    public final vo b;
    public final vo c;
    public final vo d;
    public final s01 e;
    public int f;
    public int h;
    public d8f n;
    public dva r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public eva(Context context, wie wieVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = wieVar;
        vo voVar = new vo(context, true, true, true);
        this.b = voVar;
        h63 h63Var = h63.h;
        voVar.b(0.3f, 220L, h63Var);
        voVar.setTextSize(nm.M(13.0f));
        int i = aje.s6;
        cke.U(voVar, i, wieVar);
        voVar.setGravity(3);
        voVar.setEmojiCacheType(19);
        voVar.setEmojiColor(-1);
        voVar.setImportantForAccessibility(2);
        addView(voVar, nqh.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vo voVar2 = new vo(context, false, true, true);
        this.c = voVar2;
        voVar2.b(0.3f, 220L, h63Var);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setGravity(17);
        cke.U(voVar2, aje.C6, wieVar);
        voVar2.setEmojiColor(-1);
        voVar2.setEmojiCacheType(19);
        voVar2.setImportantForAccessibility(2);
        addView(voVar2, nqh.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        vo voVar3 = new vo(context, true, true, true);
        this.d = voVar3;
        voVar3.b(0.3f, 220L, h63Var);
        voVar3.setTextSize(nm.M(13.0f));
        voVar3.setGravity(5);
        voVar3.setTextColor(aje.u0(i, wieVar));
        voVar3.setEmojiColor(-1);
        voVar3.setEmojiCacheType(19);
        voVar3.setImportantForAccessibility(2);
        addView(voVar3, nqh.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        s01 s01Var = new s01(context, false, wieVar, (byte) 2);
        this.e = s01Var;
        s01Var.setReportChanges(true);
        s01Var.setDelegate(new f98(this, (byte) 26));
        addView(s01Var, nqh.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        dva dvaVar = this.r;
        if (dvaVar.c != null) {
            int i3 = 1;
            while (true) {
                dva dvaVar2 = this.r;
                int[] iArr = dvaVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * dvaVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    dvaVar = dvaVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - dvaVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, dva dvaVar, d8f d8fVar) {
        this.f = i;
        this.r = dvaVar;
        this.n = d8fVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        dva dvaVar = this.r;
        if (dvaVar != null && dvaVar.e != null) {
            vo voVar = this.b;
            voVar.a();
            vo voVar2 = this.d;
            voVar2.a();
            vo voVar3 = this.c;
            voVar3.a();
            voVar3.c((CharSequence) this.r.e.h(0, Integer.valueOf(i)), z, true);
            voVar.c((CharSequence) this.r.e.h(-1, Integer.valueOf(this.r.b())), z, true);
            voVar2.c((CharSequence) this.r.e.h(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = aje.C6;
            } else {
                i2 = aje.s6;
            }
            voVar2.c.v(aje.u0(i2, this.a), z);
            voVar2.invalidate();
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
                    ofFloat.addUpdateListener(new k6a(this, (byte) 15));
                    this.y.addListener(new t7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (aje.I.o()) {
                    nm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                voVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, nm.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - nm.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        vo voVar;
        int i;
        try {
            dva dvaVar = this.r;
            if (dvaVar != null && (voVar = this.d) != null) {
                if (this.f >= dvaVar.a()) {
                    i = aje.C6;
                } else {
                    i = aje.s6;
                }
                voVar.c.v(aje.u0(i, this.a), false);
                voVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
