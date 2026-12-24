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
public final class n6b extends FrameLayout implements e8c {
    public final h8c a;
    public final kp b;
    public final kp c;
    public final kp d;
    public final a21 e;
    public int f;
    public int h;
    public kyc n;
    public m6b r;
    public CharSequence s;
    public float w;
    public float x;
    public ValueAnimator y;

    public n6b(Context context, h8c h8cVar) {
        super(context);
        this.h = Integer.MIN_VALUE;
        this.x = -1.0f;
        this.a = h8cVar;
        kp kpVar = new kp(context, true, true, true);
        this.b = kpVar;
        m93 m93Var = m93.h;
        kpVar.b(0.3f, 220L, m93Var);
        kpVar.setTextSize(cn.M(13.0f));
        int i = l8c.s6;
        n9c.U(kpVar, i, h8cVar);
        kpVar.setGravity(3);
        kpVar.setEmojiCacheType(19);
        kpVar.setEmojiColor(-1);
        kpVar.setImportantForAccessibility(2);
        addView(kpVar, mgf.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        kp kpVar2 = new kp(context, false, true, true);
        this.c = kpVar2;
        kpVar2.b(0.3f, 220L, m93Var);
        kpVar2.setTextSize(cn.M(13.0f));
        kpVar2.setGravity(17);
        n9c.U(kpVar2, l8c.C6, h8cVar);
        kpVar2.setEmojiColor(-1);
        kpVar2.setEmojiCacheType(19);
        kpVar2.setImportantForAccessibility(2);
        addView(kpVar2, mgf.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        kp kpVar3 = new kp(context, true, true, true);
        this.d = kpVar3;
        kpVar3.b(0.3f, 220L, m93Var);
        kpVar3.setTextSize(cn.M(13.0f));
        kpVar3.setGravity(5);
        kpVar3.setTextColor(l8c.u0(i, h8cVar));
        kpVar3.setEmojiColor(-1);
        kpVar3.setEmojiCacheType(19);
        kpVar3.setImportantForAccessibility(2);
        addView(kpVar3, mgf.d(-1, 25.0f, 48, 22.0f, 13.0f, 22.0f, 0.0f));
        a21 a21Var = new a21(context, false, h8cVar, (byte) 2);
        this.e = a21Var;
        a21Var.setReportChanges(true);
        a21Var.setDelegate(new r39(this, (byte) 15));
        addView(a21Var, mgf.d(-1, 38.0f, 55, 6.0f, 30.0f, 6.0f, 0.0f));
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
        m6b m6bVar = this.r;
        if (m6bVar.c != null) {
            int i3 = 1;
            while (true) {
                m6b m6bVar2 = this.r;
                int[] iArr = m6bVar2.c;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3 - 1];
                    int i5 = iArr[i3];
                    if (i >= i4 && i <= i5) {
                        return (1.0f / (iArr.length - 1)) * ((Math.round(((i - i4) / (i5 - i4)) * m6bVar2.d) / this.r.d) + i2);
                    }
                    i3++;
                } else {
                    m6bVar = m6bVar2;
                    break;
                }
            }
        }
        return Utilities.l((i - m6bVar.b()) / (this.r.a() - this.r.b()));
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

    public final void d(int i, m6b m6bVar, kyc kycVar) {
        this.f = i;
        this.r = m6bVar;
        this.n = kycVar;
        this.e.e(false, b(i));
        e(i, false);
    }

    public final void e(int i, boolean z) {
        int i2;
        float f;
        m6b m6bVar = this.r;
        if (m6bVar != null && m6bVar.e != null) {
            kp kpVar = this.b;
            kpVar.a();
            kp kpVar2 = this.d;
            kpVar2.a();
            kp kpVar3 = this.c;
            kpVar3.a();
            kpVar3.c((CharSequence) this.r.e.i(0, Integer.valueOf(i)), z, true);
            kpVar.c((CharSequence) this.r.e.i(-1, Integer.valueOf(this.r.b())), z, true);
            kpVar2.c((CharSequence) this.r.e.i(1, Integer.valueOf(this.r.a())), z, true);
            if (i >= this.r.a()) {
                i2 = l8c.C6;
            } else {
                i2 = l8c.s6;
            }
            kpVar2.c.v(l8c.u0(i2, this.a), z);
            kpVar2.invalidate();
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
                    ofFloat.addUpdateListener(new mia(this, (byte) 14));
                    this.y.addListener(new v7(this, f, (byte) 7));
                    this.y.setDuration(240L);
                    this.y.start();
                    return;
                }
                ColorMatrix colorMatrix = new ColorMatrix();
                this.w = f;
                colorMatrix.setSaturation(f);
                if (l8c.I.o()) {
                    cn.h(colorMatrix, (1.0f - this.w) * (-0.3f));
                }
                kpVar2.setEmojiColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(75.0f), 1073741824));
        if (Build.VERSION.SDK_INT >= 29) {
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, cn.M(80.0f), getMeasuredHeight()), new Rect(getMeasuredWidth() - cn.M(80.0f), 0, getMeasuredWidth(), getMeasuredHeight())));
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
        kp kpVar;
        int i;
        try {
            m6b m6bVar = this.r;
            if (m6bVar != null && (kpVar = this.d) != null) {
                if (this.f >= m6bVar.a()) {
                    i = l8c.C6;
                } else {
                    i = l8c.s6;
                }
                kpVar.c.v(l8c.u0(i, this.a), false);
                kpVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
