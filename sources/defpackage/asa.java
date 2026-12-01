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
public final class asa extends FrameLayout implements vsb {
    public final ysb a;
    public final hn b;
    public final hn c;
    public final hn d;
    public final nz0 e;
    public int f;
    public int h;
    public shc n;
    public zra r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public asa(Context context, ysb ysbVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = ysbVar;
        hn hnVar = new hn(context, true, true, true);
        this.b = hnVar;
        q53 q53Var = q53.h;
        hnVar.b(0.3f, 220L, q53Var);
        hnVar.setTextSize(gl.M(13.0f));
        int i = ctb.y6;
        aub.U(hnVar, i, ysbVar);
        hnVar.setGravity(3);
        hnVar.setEmojiCacheType(19);
        hnVar.setEmojiColor(-1);
        hnVar.setImportantForAccessibility(2);
        addView(hnVar, uxe.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        hn hnVar2 = new hn(context, false, true, true);
        this.c = hnVar2;
        hnVar2.b(0.3f, 220L, q53Var);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setGravity(17);
        aub.U(hnVar2, ctb.I6, ysbVar);
        hnVar2.setEmojiColor(-1);
        hnVar2.setEmojiCacheType(19);
        hnVar2.setImportantForAccessibility(2);
        addView(hnVar2, uxe.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        hn hnVar3 = new hn(context, true, true, true);
        this.d = hnVar3;
        hnVar3.b(0.3f, 220L, q53Var);
        hnVar3.setTextSize(gl.M(13.0f));
        hnVar3.setGravity(5);
        hnVar3.setTextColor(ctb.v0(i, ysbVar));
        hnVar3.setEmojiColor(-1);
        hnVar3.setEmojiCacheType(19);
        hnVar3.setImportantForAccessibility(2);
        addView(hnVar3, uxe.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        nz0 nz0Var = new nz0(context, false, ysbVar, (byte) 2);
        this.e = nz0Var;
        nz0Var.setReportChanges(true);
        nz0Var.setDelegate(new ac9(this, (byte) 13));
        addView(nz0Var, uxe.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        zra zraVar = this.r;
        if (zraVar.c != null) {
            int i3 = 1;
            while (true) {
                zra zraVar2 = this.r;
                int[] iArr = zraVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * zraVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    zraVar = zraVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - zraVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, zra zraVar, shc shcVar) {
        this.f = i;
        this.r = zraVar;
        this.n = shcVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        zra zraVar = this.r;
        if (zraVar != null && zraVar.e != null) {
            hn hnVar = this.b;
            hnVar.a();
            hn hnVar2 = this.d;
            hnVar2.a();
            hn hnVar3 = this.c;
            hnVar3.a();
            hnVar3.c((CharSequence) this.r.e.g(0, Integer.valueOf(i)), z, true);
            hnVar.c((CharSequence) this.r.e.g(-1, Integer.valueOf(this.r.b())), z, true);
            hnVar2.c((CharSequence) this.r.e.g(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = ctb.I6;
            } else {
                i2 = ctb.y6;
            }
            hnVar2.c.v(ctb.v0(i2, this.a), z);
            hnVar2.invalidate();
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
                    ofFloat.addUpdateListener(new mia(this, (byte) 5));
                    this.y.addListener(new t7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (ctb.I.o()) {
                    gl.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                hnVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, gl.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - gl.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        hn hnVar;
        int i;
        try {
            zra zraVar = this.r;
            if (zraVar != null && (hnVar = this.d) != null) {
                if (this.f >= zraVar.a()) {
                    i = ctb.I6;
                } else {
                    i = ctb.y6;
                }
                hnVar.c.v(ctb.v0(i, this.a), false);
                hnVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
