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
public final class q4b extends FrameLayout implements c6c {
    public final f6c a;
    public final ko b;
    public final ko c;
    public final ko d;
    public final a11 e;
    public int f;
    public int h;
    public yvc n;
    public p4b r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public q4b(Context context, f6c f6cVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = f6cVar;
        ko koVar = new ko(context, true, true, true);
        this.b = koVar;
        i83 i83Var = i83.h;
        koVar.b(0.3f, 220L, i83Var);
        koVar.setTextSize(cm.M(13.0f));
        int i = j6c.s6;
        m7c.U(koVar, i, f6cVar);
        koVar.setGravity(3);
        koVar.setEmojiCacheType(19);
        koVar.setEmojiColor(-1);
        koVar.setImportantForAccessibility(2);
        addView(koVar, zdf.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ko koVar2 = new ko(context, false, true, true);
        this.c = koVar2;
        koVar2.b(0.3f, 220L, i83Var);
        koVar2.setTextSize(cm.M(13.0f));
        koVar2.setGravity(17);
        m7c.U(koVar2, j6c.C6, f6cVar);
        koVar2.setEmojiColor(-1);
        koVar2.setEmojiCacheType(19);
        koVar2.setImportantForAccessibility(2);
        addView(koVar2, zdf.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        ko koVar3 = new ko(context, true, true, true);
        this.d = koVar3;
        koVar3.b(0.3f, 220L, i83Var);
        koVar3.setTextSize(cm.M(13.0f));
        koVar3.setGravity(5);
        koVar3.setTextColor(j6c.u0(i, f6cVar));
        koVar3.setEmojiColor(-1);
        koVar3.setEmojiCacheType(19);
        koVar3.setImportantForAccessibility(2);
        addView(koVar3, zdf.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        a11 a11Var = new a11(context, false, f6cVar, (byte) 2);
        this.e = a11Var;
        a11Var.setReportChanges(true);
        a11Var.setDelegate(new d99(this, (byte) 13));
        addView(a11Var, zdf.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        p4b p4bVar = this.r;
        if (p4bVar.c != null) {
            int i3 = 1;
            while (true) {
                p4b p4bVar2 = this.r;
                int[] iArr = p4bVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * p4bVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    p4bVar = p4bVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - p4bVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, p4b p4bVar, yvc yvcVar) {
        this.f = i;
        this.r = p4bVar;
        this.n = yvcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        p4b p4bVar = this.r;
        if (p4bVar != null && p4bVar.e != null) {
            ko koVar = this.b;
            koVar.a();
            ko koVar2 = this.d;
            koVar2.a();
            ko koVar3 = this.c;
            koVar3.a();
            koVar3.c((CharSequence) this.r.e.i(0, Integer.valueOf(i)), z, true);
            koVar.c((CharSequence) this.r.e.i(-1, Integer.valueOf(this.r.b())), z, true);
            koVar2.c((CharSequence) this.r.e.i(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = j6c.C6;
            } else {
                i2 = j6c.s6;
            }
            koVar2.c.v(j6c.u0(i2, this.a), z);
            koVar2.invalidate();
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
                    ofFloat.addUpdateListener(new vha(this, (byte) 13));
                    this.y.addListener(new v7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (j6c.I.o()) {
                    cm.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                koVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, cm.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - cm.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        ko koVar;
        int i;
        try {
            p4b p4bVar = this.r;
            if (p4bVar != null && (koVar = this.d) != null) {
                if (this.f >= p4bVar.a()) {
                    i = j6c.C6;
                } else {
                    i = j6c.s6;
                }
                koVar.c.v(j6c.u0(i, this.a), false);
                koVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
