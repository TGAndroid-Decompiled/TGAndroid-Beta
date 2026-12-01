package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s62 extends hc9 {
    public int d;
    public int n;
    public final ChatAttachAlertPhotoLayout r;
    public final Paint a = new Paint();
    public final Paint b = new Paint();
    public float[] c = new float[64];
    public float[] e = new float[32];
    public int[] f = new int[16];
    public float[] h = new float[32];

    public s62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.r = chatAttachAlertPhotoLayout;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        float[] fArr;
        int h;
        float f2;
        float f3;
        float f4;
        boolean z;
        int gridSquareColor;
        boolean z2;
        j22 j22Var = this.r.d;
        if (j22Var.q4) {
            f = j22Var.r4;
        } else {
            f = Float.NaN;
        }
        float f5 = f;
        float width = recyclerView.getWidth();
        float height = recyclerView.getHeight();
        if (!Float.isNaN(f5) && f5 < height) {
            int i = j22Var.f4;
            Paint paint = this.a;
            paint.setColor(i);
            this.d = 0;
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt instanceof mc8) {
                    mc8 mc8Var = (mc8) childAt;
                    float x = childAt.getX();
                    float y = childAt.getY();
                    float width2 = x + childAt.getWidth();
                    float width3 = childAt.getWidth() + y;
                    ic8 ic8Var = mc8Var.a;
                    g56 g56Var = mc8Var.b;
                    if (mc8Var.E && mc8Var.getVisibility() == 0 && mc8Var.getAlpha() == 1.0f && mc8Var.getScaleX() == 1.0f && mc8Var.getScaleY() == 1.0f && g56Var.getVisibility() == 0 && g56Var.getAlpha() == 1.0f && g56Var.getScaleX() == 1.0f && g56Var.getScaleY() == 1.0f && g56Var.getTranslationX() == 0.0f && g56Var.getTranslationY() == 0.0f && ic8Var.getVisibility() == 0 && ic8Var.getAlpha() == 1.0f && ic8Var.getLeft() == 0 && ic8Var.getTop() == 0 && ic8Var.getWidth() >= mc8Var.getWidth() && ic8Var.getHeight() >= mc8Var.getWidth()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        gridSquareColor = 0;
                    } else {
                        gridSquareColor = mc8Var.getGridSquareColor();
                    }
                    if (gridSquareColor != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mc8Var.setSquareFilledByGrid(z2);
                    if (z || gridSquareColor != 0) {
                        if (childAt.getClipToOutline()) {
                            y += gl.M(16.0f);
                        }
                        float max = Math.max(y, f5);
                        float min = Math.min(width3, height);
                        if (min > max && width2 > x) {
                            if (gridSquareColor != 0) {
                                Paint paint2 = this.b;
                                paint2.setColor(gridSquareColor);
                                canvas.drawRect(x, y, width2, Math.min(width3, height), paint2);
                            }
                            float[] fArr2 = this.c;
                            int i3 = (this.d + 1) << 2;
                            if (fArr2.length < i3) {
                                fArr2 = Arrays.copyOf(fArr2, Math.max(i3, fArr2.length << 1));
                            }
                            this.c = fArr2;
                            int i4 = this.d;
                            int i5 = i4 << 2;
                            fArr2[i5] = x;
                            fArr2[i5 + 1] = max;
                            fArr2[i5 + 2] = width2;
                            fArr2[i5 + 3] = min;
                            this.d = i4 + 1;
                        }
                    }
                }
            }
            int i6 = this.d;
            if (i6 == 0) {
                canvas.drawRect(0.0f, f5, width, height, paint);
                return;
            }
            float[] fArr3 = this.e;
            int i7 = i6 << 1;
            if (fArr3.length < i7) {
                fArr3 = Arrays.copyOf(fArr3, Math.max(i7, fArr3.length << 1));
            }
            this.e = fArr3;
            float f6 = Float.MAX_VALUE;
            float f7 = -3.4028235E38f;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.d;
                fArr = this.e;
                if (i8 >= i10) {
                    break;
                }
                int i11 = i9 + 1;
                float[] fArr4 = this.c;
                int i12 = i8 << 2;
                int i13 = i12 + 1;
                fArr[i9] = fArr4[i13];
                i9 += 2;
                int i14 = i12 + 3;
                fArr[i11] = fArr4[i14];
                f6 = Math.min(f6, fArr4[i13]);
                f7 = Math.max(f7, this.c[i14]);
                i8++;
            }
            Arrays.sort(fArr, 0, i9);
            if (f6 > f5) {
                canvas.drawRect(0.0f, f5, width, f6 + 1.0f, paint);
            }
            if (f7 < height) {
                canvas.drawRect(0.0f, f7 - 1.0f, width, height, paint);
                width = width;
            }
            this.n = 0;
            int i15 = 0;
            while (true) {
                int i16 = i15 + 1;
                if (i16 >= i9) {
                    break;
                }
                float[] fArr5 = this.e;
                float f8 = fArr5[i15];
                float f9 = fArr5[i16];
                if (f9 > f8 && (h = h(f8, f9)) != 0) {
                    float f10 = 0.0f;
                    for (int i17 = 0; i17 <= h; i17++) {
                        if (i17 < h) {
                            f2 = this.c[this.f[i17] << 2];
                        } else {
                            f2 = width;
                        }
                        if (f2 > f10) {
                            if (f10 == 0.0f) {
                                f3 = 0.0f;
                            } else {
                                f3 = f10 - 1.0f;
                            }
                            if (f2 < width) {
                                f4 = f2 + 1.0f;
                            } else {
                                f4 = width;
                            }
                            int i18 = 0;
                            while (true) {
                                int i19 = this.n;
                                float[] fArr6 = this.h;
                                if (i18 < i19) {
                                    int i20 = i18 << 2;
                                    if (fArr6[i20] == f3 && fArr6[i20 + 1] == f4 && fArr6[i20 + 2] <= f8) {
                                        fArr6[i20 + 3] = f9;
                                        break;
                                    }
                                    i18++;
                                } else {
                                    int i21 = (i19 + 1) << 2;
                                    if (fArr6.length < i21) {
                                        fArr6 = Arrays.copyOf(fArr6, Math.max(i21, fArr6.length << 1));
                                    }
                                    this.h = fArr6;
                                    int i22 = this.n;
                                    int i23 = i22 << 2;
                                    fArr6[i23] = f3;
                                    fArr6[i23 + 1] = f4;
                                    fArr6[i23 + 2] = f8;
                                    fArr6[i23 + 3] = f9;
                                    this.n = i22 + 1;
                                }
                            }
                        }
                        if (i17 < h) {
                            f10 = Math.max(f10, this.c[(this.f[i17] << 2) + 2]);
                        }
                    }
                    int i24 = 0;
                    for (int i25 = 0; i25 < this.n; i25++) {
                        float[] fArr7 = this.h;
                        int i26 = i25 << 2;
                        float f11 = fArr7[i26 + 3];
                        if (f11 < f9) {
                            canvas.drawRect(fArr7[i26], fArr7[i26 + 2], fArr7[i26 + 1], f11, paint);
                        } else {
                            if (i24 != i25) {
                                System.arraycopy(fArr7, i26, fArr7, i24 << 2, 4);
                            }
                            i24++;
                        }
                    }
                    this.n = i24;
                }
                i15 = i16;
            }
            for (int i27 = 0; i27 < this.n; i27++) {
                float[] fArr8 = this.h;
                int i28 = i27 << 2;
                canvas.drawRect(fArr8[i28], fArr8[i28 + 2], fArr8[i28 + 1], fArr8[i28 + 3], paint);
            }
            int i29 = 0;
            while (true) {
                int i30 = i29 + 1;
                if (i30 < i9) {
                    float[] fArr9 = this.e;
                    float f12 = fArr9[i29];
                    float f13 = fArr9[i30];
                    if (f13 > f12 && h(f12, f13) == 0) {
                        float f14 = width;
                        canvas.drawRect(0.0f, f12 - 1.0f, f14, f13 + 1.0f, paint);
                        width = f14;
                    }
                    i29 = i30;
                } else {
                    return;
                }
            }
        } else {
            int childCount2 = recyclerView.getChildCount();
            for (int i31 = 0; i31 < childCount2; i31++) {
                View childAt2 = recyclerView.getChildAt(i31);
                if (childAt2 instanceof mc8) {
                    ((mc8) childAt2).setSquareFilledByGrid(false);
                }
            }
        }
    }

    public final int h(float f, float f2) {
        int i = 0;
        for (int i2 = 0; i2 < this.d; i2++) {
            float[] fArr = this.c;
            int i3 = i2 << 2;
            if (fArr[i3 + 1] <= f && fArr[i3 + 3] >= f2) {
                int[] iArr = this.f;
                int i4 = i + 1;
                if (iArr.length < i4) {
                    iArr = Arrays.copyOf(iArr, Math.max(i4, iArr.length << 1));
                }
                this.f = iArr;
                while (i > 0) {
                    float[] fArr2 = this.c;
                    int[] iArr2 = this.f;
                    int i5 = iArr2[i - 1];
                    if (fArr2[i5 << 2] <= fArr2[i3]) {
                        break;
                    }
                    iArr2[i] = i5;
                    i--;
                }
                this.f[i] = i2;
                i = i4;
            }
        }
        return i;
    }
}
