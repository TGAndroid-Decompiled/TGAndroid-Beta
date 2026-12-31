package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class a62 extends bc9 {
    public int d;
    public int n;
    public final ChatAttachAlertPhotoLayout r;
    public final Paint a = new Paint();
    public final Paint b = new Paint();
    public float[] c = new float[64];
    public float[] e = new float[32];
    public int[] f = new int[16];
    public float[] h = new float[32];

    public a62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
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
        int i;
        boolean z;
        int gridSquareColor;
        boolean z2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.r;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (s12Var.t4) {
            f = s12Var.u4;
        } else {
            f = Float.NaN;
        }
        float f5 = f;
        float width = recyclerView.getWidth();
        float height = recyclerView.getHeight();
        boolean z3 = ChatAttachAlertPhotoLayout.T1;
        boolean B0 = chatAttachAlertPhotoLayout.B0();
        Paint paint = this.a;
        if (B0) {
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt instanceof id8) {
                    ((id8) childAt).setSquareFilledByGrid(false);
                }
            }
            if (!Float.isNaN(f5) && f5 < height) {
                paint.setColor(s12Var.i4);
                canvas.drawRect(0.0f, f5, width, height, paint);
            }
        } else if (!Float.isNaN(f5) && f5 < height) {
            paint.setColor(s12Var.i4);
            this.d = 0;
            int childCount2 = recyclerView.getChildCount();
            int i3 = 0;
            while (i3 < childCount2) {
                View childAt2 = recyclerView.getChildAt(i3);
                if (!(childAt2 instanceof id8)) {
                    i = childCount2;
                } else {
                    id8 id8Var = (id8) childAt2;
                    float x = childAt2.getX();
                    float y = childAt2.getY();
                    float width2 = x + childAt2.getWidth();
                    float width3 = childAt2.getWidth() + y;
                    ed8 ed8Var = id8Var.a;
                    ju5 ju5Var = id8Var.b;
                    i = childCount2;
                    if (id8Var.H && id8Var.getVisibility() == 0 && id8Var.getAlpha() == 1.0f && id8Var.getScaleX() == 1.0f && id8Var.getScaleY() == 1.0f && ju5Var.getVisibility() == 0 && ju5Var.getAlpha() == 1.0f && ju5Var.getScaleX() == 1.0f && ju5Var.getScaleY() == 1.0f && ju5Var.getTranslationX() == 0.0f && ju5Var.getTranslationY() == 0.0f && ed8Var.getVisibility() == 0 && ed8Var.getAlpha() == 1.0f && ed8Var.getLeft() == 0 && ed8Var.getTop() == 0 && ed8Var.getWidth() >= id8Var.getWidth() && ed8Var.getHeight() >= id8Var.getWidth()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        gridSquareColor = 0;
                    } else {
                        gridSquareColor = id8Var.getGridSquareColor();
                    }
                    if (gridSquareColor != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    id8Var.setSquareFilledByGrid(z2);
                    if (z || gridSquareColor != 0) {
                        if (childAt2.getClipToOutline()) {
                            y += pm.M(16.0f);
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
                            int i4 = (this.d + 1) << 2;
                            if (fArr2.length < i4) {
                                fArr2 = Arrays.copyOf(fArr2, Math.max(i4, fArr2.length << 1));
                            }
                            this.c = fArr2;
                            int i5 = this.d;
                            int i6 = i5 << 2;
                            fArr2[i6] = x;
                            fArr2[i6 + 1] = max;
                            fArr2[i6 + 2] = width2;
                            fArr2[i6 + 3] = min;
                            this.d = i5 + 1;
                        }
                    }
                }
                i3++;
                childCount2 = i;
            }
            int i7 = this.d;
            if (i7 == 0) {
                canvas.drawRect(0.0f, f5, width, height, paint);
                return;
            }
            float[] fArr3 = this.e;
            int i8 = i7 << 1;
            if (fArr3.length < i8) {
                fArr3 = Arrays.copyOf(fArr3, Math.max(i8, fArr3.length << 1));
            }
            this.e = fArr3;
            float f6 = Float.MAX_VALUE;
            float f7 = -3.4028235E38f;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int i11 = this.d;
                fArr = this.e;
                if (i9 >= i11) {
                    break;
                }
                int i12 = i10 + 1;
                float[] fArr4 = this.c;
                int i13 = i9 << 2;
                int i14 = i13 + 1;
                fArr[i10] = fArr4[i14];
                i10 += 2;
                int i15 = i13 + 3;
                fArr[i12] = fArr4[i15];
                f6 = Math.min(f6, fArr4[i14]);
                f7 = Math.max(f7, this.c[i15]);
                i9++;
            }
            Arrays.sort(fArr, 0, i10);
            if (f6 > f5) {
                canvas.drawRect(0.0f, f5, width, f6 + 1.0f, paint);
            }
            if (f7 < height) {
                canvas.drawRect(0.0f, f7 - 1.0f, width, height, paint);
                width = width;
                paint = paint;
            }
            this.n = 0;
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                if (i17 >= i10) {
                    break;
                }
                float[] fArr5 = this.e;
                float f8 = fArr5[i16];
                float f9 = fArr5[i17];
                if (f9 > f8 && (h = h(f8, f9)) != 0) {
                    float f10 = 0.0f;
                    for (int i18 = 0; i18 <= h; i18++) {
                        if (i18 < h) {
                            f2 = this.c[this.f[i18] << 2];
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
                            int i19 = 0;
                            while (true) {
                                int i20 = this.n;
                                float[] fArr6 = this.h;
                                if (i19 < i20) {
                                    int i21 = i19 << 2;
                                    if (fArr6[i21] == f3 && fArr6[i21 + 1] == f4 && fArr6[i21 + 2] <= f8) {
                                        fArr6[i21 + 3] = f9;
                                        break;
                                    }
                                    i19++;
                                } else {
                                    int i22 = (i20 + 1) << 2;
                                    if (fArr6.length < i22) {
                                        fArr6 = Arrays.copyOf(fArr6, Math.max(i22, fArr6.length << 1));
                                    }
                                    this.h = fArr6;
                                    int i23 = this.n;
                                    int i24 = i23 << 2;
                                    fArr6[i24] = f3;
                                    fArr6[i24 + 1] = f4;
                                    fArr6[i24 + 2] = f8;
                                    fArr6[i24 + 3] = f9;
                                    this.n = i23 + 1;
                                }
                            }
                        }
                        if (i18 < h) {
                            f10 = Math.max(f10, this.c[(this.f[i18] << 2) + 2]);
                        }
                    }
                    int i25 = 0;
                    for (int i26 = 0; i26 < this.n; i26++) {
                        float[] fArr7 = this.h;
                        int i27 = i26 << 2;
                        float f11 = fArr7[i27 + 3];
                        if (f11 < f9) {
                            Paint paint3 = paint;
                            canvas.drawRect(fArr7[i27], fArr7[i27 + 2], fArr7[i27 + 1], f11, paint3);
                            paint = paint3;
                        } else {
                            if (i25 != i26) {
                                System.arraycopy(fArr7, i27, fArr7, i25 << 2, 4);
                            }
                            i25++;
                        }
                    }
                    this.n = i25;
                }
                i16 = i17;
            }
            for (int i28 = 0; i28 < this.n; i28++) {
                float[] fArr8 = this.h;
                int i29 = i28 << 2;
                Paint paint4 = paint;
                canvas.drawRect(fArr8[i29], fArr8[i29 + 2], fArr8[i29 + 1], fArr8[i29 + 3], paint4);
                paint = paint4;
            }
            int i30 = 0;
            while (true) {
                int i31 = i30 + 1;
                if (i31 < i10) {
                    float[] fArr9 = this.e;
                    float f12 = fArr9[i30];
                    float f13 = fArr9[i31];
                    if (f13 > f12 && h(f12, f13) == 0) {
                        float f14 = width;
                        Paint paint5 = paint;
                        canvas.drawRect(0.0f, f12 - 1.0f, f14, f13 + 1.0f, paint5);
                        width = f14;
                        paint = paint5;
                    }
                    i30 = i31;
                } else {
                    return;
                }
            }
        } else {
            int childCount3 = recyclerView.getChildCount();
            for (int i32 = 0; i32 < childCount3; i32++) {
                View childAt3 = recyclerView.getChildAt(i32);
                if (childAt3 instanceof id8) {
                    ((id8) childAt3).setSquareFilledByGrid(false);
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
