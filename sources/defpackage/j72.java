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
public final class j72 extends pg9 implements ip5 {
    public Drawable a;
    public final Drawable c;
    public final x20 d;
    public final ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public j72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, x20 x20Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = x20Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230930).mutate();
    }

    @Override
    public final void a(vob vobVar, RectF rectF) {
        i(null, this.d, vobVar, rectF);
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

    public final void i(Canvas canvas, RecyclerView recyclerView, vob vobVar, RectF rectF) {
        boolean z;
        int top;
        i72 i72Var;
        boolean z2;
        boolean z3;
        i72 i72Var2;
        Canvas canvas2 = canvas;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        x22 x22Var = chatAttachAlertPhotoLayout.Y0;
        boolean z4 = chatAttachAlertPhotoLayout.p0;
        boolean z5 = false;
        if (z4 && canvas2 != null && rectF != null) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (!z4 && !chatAttachAlertPhotoLayout.n0)) && chatAttachAlertPhotoLayout.S.e && !chatAttachAlertPhotoLayout.m1 && !chatAttachAlertPhotoLayout.n1) {
            if (chatAttachAlertPhotoLayout.D0()) {
                if (vobVar != null) {
                    vobVar.b = true;
                    return;
                }
                return;
            }
            fh9 M = recyclerView.M(0);
            if (M != null) {
                top = M.a.getTop();
            } else {
                M = recyclerView.M(chatAttachAlertPhotoLayout.X0);
                if (M != null) {
                    top = (M.a.getTop() - x22Var.b) - chatAttachAlertPhotoLayout.W0;
                } else if (vobVar != null) {
                    vobVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int i = top;
            int left = M.a.getLeft();
            int i2 = chatAttachAlertPhotoLayout.W0;
            int i3 = left + i2;
            int i4 = (i2 << 1) + i + x22Var.b;
            if (vobVar != null) {
                vobVar.a(left);
                vobVar.a(i);
                vobVar.a(i3);
                vobVar.a(i4);
            }
            if (rectF == null || rectF.intersects(left, i, i3, i4)) {
                Drawable drawable = this.c;
                if (vobVar != null) {
                    if (this.a != null && ((i72Var2 = chatAttachAlertPhotoLayout.e0) == null || !i72Var2.isInited() || chatAttachAlertPhotoLayout.c0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vobVar.b(z2);
                    if (chatAttachAlertPhotoLayout.e0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vobVar.b(z3);
                    if (drawable != null) {
                        z5 = true;
                    }
                    vobVar.b(z5);
                }
                if (canvas2 != null) {
                    float M2 = bm.M(16.0f);
                    this.b.rewind();
                    float f = left;
                    float f2 = i;
                    this.b.addRoundRect(f, f2, i3 + M2, i4 + M2, M2, M2, Path.Direction.CW);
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
                    if (drawable2 != null && ((i72Var = chatAttachAlertPhotoLayout.e0) == null || !i72Var.isInited() || chatAttachAlertPhotoLayout.c0)) {
                        this.a.setBounds(left, i, i3, i4);
                        this.a.draw(canvas2);
                    }
                    i72 i72Var3 = chatAttachAlertPhotoLayout.e0;
                    if (i72Var3 != null) {
                        if (rectF != null) {
                            this.e = chatAttachAlertPhotoLayout.d.M4;
                            if (i72Var3.isInited() && !chatAttachAlertPhotoLayout.c0) {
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
                        int M3 = bm.M(24.0f);
                        int x = e37.x(7.0f, i3, M3);
                        int M4 = bm.M(7.0f) + i;
                        drawable.setBounds(x, M4, x + M3, M3 + M4);
                        drawable.draw(canvas2);
                    }
                    canvas2.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.Q.invalidate();
                    }
                }
            }
        } else if (vobVar != null) {
            vobVar.b = true;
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
            i72 i72Var = chatAttachAlertPhotoLayout.e0;
            i72Var.b = true;
            i72Var.draw(canvas);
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
        i72 i72Var = chatAttachAlertPhotoLayout.e0;
        boolean z3 = false;
        if (i72Var != null && i72Var.isInited() && !chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.e0.getWidth() > 0) {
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
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (b32Var.H4 != null && chatAttachAlertPhotoLayout.e0 != null && !chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0 && !b32Var.g3 && !b32Var.N) {
            if ((b32Var.H1 == chatAttachAlertPhotoLayout || b32Var.I1 == chatAttachAlertPhotoLayout) && m45.f().a) {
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
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131231498).mutate();
        }
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (x20Var != null) {
            x20Var.invalidate();
        }
    }
}
