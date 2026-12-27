package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.TextureView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class c92 extends zo9 implements av5 {
    public Drawable a;
    public final Drawable c;
    public final q82 d;
    public final ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public c92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, q82 q82Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = q82Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230931).mutate();
    }

    @Override
    public final void a(tyb tybVar, RectF rectF) {
        i(null, this.d, tybVar, rectF);
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        i(canvas, this.d, null, rectF);
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        i(canvas, recyclerView, null, null);
    }

    public final TextureView h(Canvas canvas) {
        TextureView textureView = this.f.h0.getTextureView();
        if (canvas.isHardwareAccelerated() && l() && textureView != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            return textureView;
        }
        return null;
    }

    public final void i(Canvas canvas, RecyclerView recyclerView, tyb tybVar, RectF rectF) {
        boolean z;
        int top;
        b92 b92Var;
        boolean z2;
        boolean z3;
        b92 b92Var2;
        Canvas canvas2 = canvas;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        p42 p42Var = chatAttachAlertPhotoLayout.b1;
        boolean z4 = chatAttachAlertPhotoLayout.s0;
        boolean z5 = false;
        if (z4 && canvas2 != null && rectF != null) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (!z4 && !chatAttachAlertPhotoLayout.q0)) && chatAttachAlertPhotoLayout.V.e && !chatAttachAlertPhotoLayout.j1 && !chatAttachAlertPhotoLayout.k1) {
            if (chatAttachAlertPhotoLayout.C0()) {
                if (tybVar != null) {
                    tybVar.b = true;
                    return;
                }
                return;
            }
            pp9 N = recyclerView.N(0);
            if (N != null) {
                top = N.a.getTop();
            } else {
                N = recyclerView.N(chatAttachAlertPhotoLayout.a1);
                if (N != null) {
                    top = (N.a.getTop() - p42Var.b) - chatAttachAlertPhotoLayout.Z0;
                } else if (tybVar != null) {
                    tybVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int i = top;
            int left = N.a.getLeft();
            int i2 = chatAttachAlertPhotoLayout.Z0;
            int i3 = left + i2;
            int i4 = (i2 << 1) + i + p42Var.b;
            if (tybVar != null) {
                tybVar.a(left);
                tybVar.a(i);
                tybVar.a(i3);
                tybVar.a(i4);
            }
            if (rectF == null || rectF.intersects(left, i, i3, i4)) {
                Drawable drawable = this.c;
                if (tybVar != null) {
                    if (this.a != null && ((b92Var2 = chatAttachAlertPhotoLayout.h0) == null || !b92Var2.isInited() || chatAttachAlertPhotoLayout.f0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tybVar.b(z2);
                    if (chatAttachAlertPhotoLayout.h0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tybVar.b(z3);
                    if (drawable != null) {
                        z5 = true;
                    }
                    tybVar.b(z5);
                }
                if (canvas2 != null) {
                    float M = an.M(16.0f);
                    this.b.rewind();
                    float f = left;
                    float f2 = i;
                    this.b.addRoundRect(f, f2, i3 + M, i4 + M, M, M, Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.b);
                    Drawable drawable2 = this.a;
                    if (z) {
                        if (drawable2 != null) {
                            drawable2.setBounds(left, i, i3, i4);
                            this.a.draw(canvas2);
                        }
                        canvas2.restore();
                        return;
                    }
                    if (drawable2 != null && ((b92Var = chatAttachAlertPhotoLayout.h0) == null || !b92Var.isInited() || chatAttachAlertPhotoLayout.f0)) {
                        this.a.setBounds(left, i, i3, i4);
                        this.a.draw(canvas2);
                    }
                    b92 b92Var3 = chatAttachAlertPhotoLayout.h0;
                    if (b92Var3 != null) {
                        if (rectF != null) {
                            this.e = chatAttachAlertPhotoLayout.d.P4;
                            if (b92Var3.isInited() && !chatAttachAlertPhotoLayout.f0) {
                                TextureView h = h(canvas);
                                if (h == null) {
                                    Drawable drawable3 = this.a;
                                    if (drawable3 != null) {
                                        drawable3.setBounds(left, i, i3, i4);
                                        this.a.draw(canvas2);
                                    }
                                } else {
                                    j(canvas2, f, f2, i3 - left, i4 - i, h);
                                }
                            }
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                            j(canvas2, f, f2, i3 - left, i4 - i, null);
                        }
                    }
                    if (drawable != null) {
                        int M2 = an.M(24.0f);
                        int z6 = qz6.z(7.0f, i3, M2);
                        int M3 = an.M(7.0f) + i;
                        drawable.setBounds(z6, M3, z6 + M2, M2 + M3);
                        drawable.draw(canvas2);
                    }
                    canvas2.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.T.invalidate();
                    }
                }
            }
        } else if (tybVar != null) {
            tybVar.b = true;
        }
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, TextureView textureView) {
        canvas.save();
        canvas.clipRect(f, f2, f + f3, f2 + f4);
        canvas.translate(f, f2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        int width = chatAttachAlertPhotoLayout.h0.getWidth();
        int height = chatAttachAlertPhotoLayout.h0.getHeight();
        if (width > 0 && height > 0) {
            float f5 = width;
            if (f5 != f3 || height != f4) {
                canvas.scale(f3 / f5, f4 / height);
            }
        }
        if (textureView != null) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            textureView.draw(canvas);
        } else {
            b92 b92Var = chatAttachAlertPhotoLayout.h0;
            b92Var.b = true;
            b92Var.draw(canvas);
            chatAttachAlertPhotoLayout.h0.b = false;
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        TextureView textureView;
        float f5 = f + f3;
        float f6 = f2 + f4;
        float M = an.M(16.0f);
        this.b.rewind();
        this.b.addRoundRect(f, f2, f5 + M, f6 + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        b92 b92Var = chatAttachAlertPhotoLayout.h0;
        boolean z3 = false;
        if (b92Var != null && b92Var.isInited() && !chatAttachAlertPhotoLayout.f0 && chatAttachAlertPhotoLayout.h0.getWidth() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && chatAttachAlertPhotoLayout.h0 != null) {
            this.e = chatAttachAlertPhotoLayout.d.P4;
        }
        if (z && z2) {
            textureView = h(canvas);
        } else {
            textureView = null;
        }
        TextureView textureView2 = textureView;
        if (z) {
            if (textureView2 != null) {
                z3 = true;
            }
        } else {
            z3 = z2;
        }
        Drawable drawable = this.a;
        if (drawable != null && !z3) {
            drawable.setBounds((int) f, (int) f2, (int) Math.ceil(f5), (int) Math.ceil(f6));
            this.a.draw(canvas);
        }
        if (z3) {
            j(canvas, f, f2, f3, f4, textureView2);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            int M2 = an.M(24.0f);
            int M3 = (int) ((f5 - an.M(7.0f)) - M2);
            int M4 = (int) (an.M(7.0f) + f2);
            drawable2.setBounds(M3, M4, M3 + M2, M2 + M4);
            drawable2.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean l() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (t42Var.K4 != null && chatAttachAlertPhotoLayout.h0 != null && !chatAttachAlertPhotoLayout.f0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !t42Var.j3 && !t42Var.Q) {
            if ((t42Var.K1 == chatAttachAlertPhotoLayout || t42Var.L1 == chatAttachAlertPhotoLayout) && ea5.f().a) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        if (bitmap != null) {
            this.a = new BitmapDrawable(chatAttachAlertPhotoLayout.getContext().getResources(), bitmap);
        } else {
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131231501).mutate();
        }
        q82 q82Var = chatAttachAlertPhotoLayout.T;
        if (q82Var != null) {
            q82Var.invalidate();
        }
    }
}
