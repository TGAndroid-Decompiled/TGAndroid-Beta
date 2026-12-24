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
public final class e72 extends mi9 implements vp5 {
    public Drawable a;
    public final Drawable c;
    public final s62 d;
    public final ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public e72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, s62 s62Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = s62Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230930).mutate();
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        i(null, this.d, erbVar, rectF);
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
        TextureView textureView = this.f.e0.getTextureView();
        if (canvas.isHardwareAccelerated() && l() && textureView != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            return textureView;
        }
        return null;
    }

    public final void i(Canvas canvas, RecyclerView recyclerView, erb erbVar, RectF rectF) {
        boolean z;
        int top;
        d72 d72Var;
        boolean z2;
        boolean z3;
        d72 d72Var2;
        Canvas canvas2 = canvas;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        q22 q22Var = chatAttachAlertPhotoLayout.Y0;
        boolean z4 = chatAttachAlertPhotoLayout.p0;
        boolean z5 = false;
        if (z4 && canvas2 != null && rectF != null) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (!z4 && !chatAttachAlertPhotoLayout.n0)) && chatAttachAlertPhotoLayout.S.e && !chatAttachAlertPhotoLayout.g1 && !chatAttachAlertPhotoLayout.h1) {
            if (chatAttachAlertPhotoLayout.C0()) {
                if (erbVar != null) {
                    erbVar.b = true;
                    return;
                }
                return;
            }
            cj9 N = recyclerView.N(0);
            if (N != null) {
                top = N.a.getTop();
            } else {
                N = recyclerView.N(chatAttachAlertPhotoLayout.X0);
                if (N != null) {
                    top = (N.a.getTop() - q22Var.b) - chatAttachAlertPhotoLayout.W0;
                } else if (erbVar != null) {
                    erbVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int i = top;
            int left = N.a.getLeft();
            int i2 = chatAttachAlertPhotoLayout.W0;
            int i3 = left + i2;
            int i4 = (i2 << 1) + i + q22Var.b;
            if (erbVar != null) {
                erbVar.a(left);
                erbVar.a(i);
                erbVar.a(i3);
                erbVar.a(i4);
            }
            if (rectF == null || rectF.intersects(left, i, i3, i4)) {
                Drawable drawable = this.c;
                if (erbVar != null) {
                    if (this.a != null && ((d72Var2 = chatAttachAlertPhotoLayout.e0) == null || !d72Var2.isInited() || chatAttachAlertPhotoLayout.c0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    erbVar.b(z2);
                    if (chatAttachAlertPhotoLayout.e0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    erbVar.b(z3);
                    if (drawable != null) {
                        z5 = true;
                    }
                    erbVar.b(z5);
                }
                if (canvas2 != null) {
                    float M = bm.M(16.0f);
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
                    if (drawable2 != null && ((d72Var = chatAttachAlertPhotoLayout.e0) == null || !d72Var.isInited() || chatAttachAlertPhotoLayout.c0)) {
                        this.a.setBounds(left, i, i3, i4);
                        this.a.draw(canvas2);
                    }
                    d72 d72Var3 = chatAttachAlertPhotoLayout.e0;
                    if (d72Var3 != null) {
                        if (rectF != null) {
                            this.e = chatAttachAlertPhotoLayout.d.M4;
                            if (d72Var3.isInited() && !chatAttachAlertPhotoLayout.c0) {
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
                        int M2 = bm.M(24.0f);
                        int x = j47.x(7.0f, i3, M2);
                        int M3 = bm.M(7.0f) + i;
                        drawable.setBounds(x, M3, x + M2, M2 + M3);
                        drawable.draw(canvas2);
                    }
                    canvas2.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.Q.invalidate();
                    }
                }
            }
        } else if (erbVar != null) {
            erbVar.b = true;
        }
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, TextureView textureView) {
        canvas.save();
        canvas.clipRect(f, f2, f + f3, f2 + f4);
        canvas.translate(f, f2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        int width = chatAttachAlertPhotoLayout.e0.getWidth();
        int height = chatAttachAlertPhotoLayout.e0.getHeight();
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
            d72 d72Var = chatAttachAlertPhotoLayout.e0;
            d72Var.b = true;
            d72Var.draw(canvas);
            chatAttachAlertPhotoLayout.e0.b = false;
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        TextureView textureView;
        float f5 = f + f3;
        float f6 = f2 + f4;
        float M = bm.M(16.0f);
        this.b.rewind();
        this.b.addRoundRect(f, f2, f5 + M, f6 + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        d72 d72Var = chatAttachAlertPhotoLayout.e0;
        boolean z3 = false;
        if (d72Var != null && d72Var.isInited() && !chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.e0.getWidth() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && chatAttachAlertPhotoLayout.e0 != null) {
            this.e = chatAttachAlertPhotoLayout.d.M4;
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
            int M2 = bm.M(24.0f);
            int M3 = (int) ((f5 - bm.M(7.0f)) - M2);
            int M4 = (int) (bm.M(7.0f) + f2);
            drawable2.setBounds(M3, M4, M3 + M2, M2 + M4);
            drawable2.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean l() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        if (u22Var.H4 != null && chatAttachAlertPhotoLayout.e0 != null && !chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0 && !u22Var.g3 && !u22Var.N) {
            if ((u22Var.H1 == chatAttachAlertPhotoLayout || u22Var.I1 == chatAttachAlertPhotoLayout) && x45.f().a) {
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
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131231500).mutate();
        }
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        if (s62Var != null) {
            s62Var.invalidate();
        }
    }
}
