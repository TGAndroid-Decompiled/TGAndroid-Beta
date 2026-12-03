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
public final class d72 extends yc9 implements sm5 {
    public Drawable a;
    public final Drawable c;
    public final s62 d;
    public final ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public d72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, s62 s62Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = s62Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230930).mutate();
    }

    @Override
    public final void a(mkb mkbVar, RectF rectF) {
        h(null, this.d, mkbVar, rectF);
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        h(canvas, this.d, null, rectF);
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        h(canvas, recyclerView, null, null);
    }

    public final void h(Canvas canvas, RecyclerView recyclerView, mkb mkbVar, RectF rectF) {
        boolean z;
        int top;
        c72 c72Var;
        boolean z2;
        boolean z3;
        boolean z4;
        c72 c72Var2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        boolean z5 = chatAttachAlertPhotoLayout.p0;
        if (z5 && canvas != null && rectF != null) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (!z5 && !chatAttachAlertPhotoLayout.n0)) && chatAttachAlertPhotoLayout.S.e && !chatAttachAlertPhotoLayout.a1 && !chatAttachAlertPhotoLayout.b1) {
            od9 L = recyclerView.L(0);
            if (L != null) {
                top = L.a.getTop();
            } else {
                L = recyclerView.L(chatAttachAlertPhotoLayout.Y0);
                if (L != null) {
                    top = (L.a.getTop() - ol.M(2.0f)) - chatAttachAlertPhotoLayout.W0;
                } else if (mkbVar != null) {
                    mkbVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int left = L.a.getLeft();
            int i = chatAttachAlertPhotoLayout.W0;
            int i2 = left + i;
            int M = ol.M(2.0f) + (i << 1) + top;
            if (mkbVar != null) {
                mkbVar.a(left);
                mkbVar.a(top);
                mkbVar.a(i2);
                mkbVar.a(M);
            }
            if (rectF == null || rectF.intersects(left, top, i2, M)) {
                Drawable drawable = this.c;
                if (mkbVar != null) {
                    if (this.a != null && ((c72Var2 = chatAttachAlertPhotoLayout.e0) == null || !c72Var2.isInited() || chatAttachAlertPhotoLayout.c0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mkbVar.b(z2);
                    if (chatAttachAlertPhotoLayout.e0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mkbVar.b(z3);
                    if (drawable != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    mkbVar.b(z4);
                }
                if (canvas != null) {
                    float M2 = ol.M(16.0f);
                    this.b.rewind();
                    float f = left;
                    float f2 = top;
                    this.b.addRoundRect(f, f2, i2 + M2, M + M2, M2, M2, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.b);
                    Drawable drawable2 = this.a;
                    if (z) {
                        if (drawable2 != null) {
                            drawable2.setBounds(left, top, i2, M);
                            this.a.draw(canvas);
                        }
                        canvas.restore();
                        return;
                    }
                    if (drawable2 != null && ((c72Var = chatAttachAlertPhotoLayout.e0) == null || !c72Var.isInited() || chatAttachAlertPhotoLayout.c0)) {
                        this.a.setBounds(left, top, i2, M);
                        this.a.draw(canvas);
                    }
                    c72 c72Var3 = chatAttachAlertPhotoLayout.e0;
                    if (c72Var3 != null) {
                        if (rectF != null) {
                            this.e = chatAttachAlertPhotoLayout.d.M4;
                            if (c72Var3.isInited() && !chatAttachAlertPhotoLayout.c0) {
                                TextureView textureView = chatAttachAlertPhotoLayout.e0.getTextureView();
                                if (canvas.isHardwareAccelerated() && i() && textureView != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                                    canvas.save();
                                    canvas.clipRect(left, top, i2, M);
                                    canvas.translate(textureView.getLeft() + left, textureView.getTop() + top);
                                    textureView.draw(canvas);
                                    canvas.restore();
                                } else {
                                    Drawable drawable3 = this.a;
                                    if (drawable3 != null) {
                                        drawable3.setBounds(left, top, i2, M);
                                        this.a.draw(canvas);
                                    }
                                }
                            }
                        } else {
                            c72Var3.b = true;
                            canvas.save();
                            canvas.clipRect(left, top, i2, M);
                            canvas.translate(f, f2);
                            chatAttachAlertPhotoLayout.e0.draw(canvas);
                            canvas.restore();
                            chatAttachAlertPhotoLayout.e0.b = false;
                        }
                    }
                    if (drawable != null) {
                        int M3 = ol.M(24.0f);
                        int x = my6.x(7.0f, i2, M3);
                        int M4 = ol.M(7.0f) + top;
                        drawable.setBounds(x, M4, x + M3, M3 + M4);
                        drawable.draw(canvas);
                    }
                    canvas.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.Q.invalidate();
                    }
                }
            }
        } else if (mkbVar != null) {
            mkbVar.b = true;
        }
    }

    public final boolean i() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (w22Var.H4 != null && chatAttachAlertPhotoLayout.e0 != null && !chatAttachAlertPhotoLayout.c0 && !chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0 && !w22Var.g3 && !w22Var.N) {
            if ((w22Var.H1 == chatAttachAlertPhotoLayout || w22Var.I1 == chatAttachAlertPhotoLayout) && d25.f().a) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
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
        s62 s62Var = chatAttachAlertPhotoLayout.Q;
        if (s62Var != null) {
            s62Var.invalidate();
        }
    }
}
